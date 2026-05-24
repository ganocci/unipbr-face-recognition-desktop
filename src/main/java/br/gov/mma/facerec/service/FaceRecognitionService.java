package br.gov.mma.facerec.service;

import br.gov.mma.facerec.config.AppConfig;
import br.gov.mma.facerec.model.Usuario;
import br.gov.mma.facerec.repo.UsuarioRepository;
import br.gov.mma.facerec.util.OpenCvUtils;
import br.gov.mma.facerec.util.ResourceUtils;
import java.io.File;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;
import org.bytedeco.opencv.opencv_core.Mat;
import org.bytedeco.opencv.opencv_core.MatVector;
import org.bytedeco.opencv.opencv_core.Rect;
import org.bytedeco.opencv.opencv_core.RectVector;
import org.bytedeco.opencv.opencv_core.Scalar;
import org.bytedeco.opencv.opencv_face.LBPHFaceRecognizer;
import org.bytedeco.opencv.opencv_objdetect.CascadeClassifier;
import static org.bytedeco.opencv.global.opencv_imgproc.rectangle;

public class FaceRecognitionService {

    private final CascadeClassifier faceCascade;
    private final UsuarioRepository usuarioRepository = new UsuarioRepository();
    private LBPHFaceRecognizer recognizer;

    public FaceRecognitionService() {
        OpenCvUtils.ensureDir(AppConfig.FACE_DATA_DIR);
        String cascadePath = ResourceUtils.extractResourceToTempFile(AppConfig.CASCADE_RESOURCE, ".xml");
        faceCascade = new CascadeClassifier(cascadePath);
        if (faceCascade.empty()) {
            throw new IllegalStateException("Não foi possível carregar o classificador facial Haar Cascade.");
        }
        recognizer = LBPHFaceRecognizer.create();
        File model = new File(AppConfig.MODEL_FILE);
        if (model.exists()) {
            recognizer.read(AppConfig.MODEL_FILE);
        }
    }

    public Rect detectLargestFace(Mat frame) {
        RectVector faces = new RectVector();
        faceCascade.detectMultiScale(frame, faces);
        if (faces.empty()) {
            return null;
        }
        Rect largest = faces.get(0);
        for (long i = 1; i < faces.size(); i++) {
            Rect current = faces.get(i);
            if ((current.width() * current.height()) > (largest.width() * largest.height())) {
                largest = current;
            }
        }
        return largest;
    }

    public void drawFace(Mat frame, Rect rect) {
        rectangle(frame, rect, new Scalar(0, 255, 0, 0), 2, 8, 0);
    }

    public void captureTrainingImages(Usuario usuario, List<Mat> faces) {
        String userDir = AppConfig.FACE_DATA_DIR + "/user-" + usuario.getId();
        OpenCvUtils.ensureDir(userDir);
        int index = 1;
        for (Mat face : faces) {
            String path = userDir + "/face-" + index + ".png";
            OpenCvUtils.saveImage(path, face);
            usuarioRepository.registerFaceImage(usuario.getId(), path);
            index++;
        }
    }

    public void trainModel() {
        File root = new File(AppConfig.FACE_DATA_DIR);
        File[] userDirs = root.listFiles(File::isDirectory);
        if (userDirs == null || userDirs.length == 0) {
            throw new RuntimeException("Nenhuma face cadastrada para treinamento");
        }

        List<File> imageFiles = new ArrayList<>();
        List<Integer> labels = new ArrayList<>();
        for (Usuario usuario : usuarioRepository.findAll()) {
            File dir = new File(AppConfig.FACE_DATA_DIR + "/user-" + usuario.getId());
            File[] imgs = dir.listFiles((d, name) -> name.endsWith(".png"));
            if (imgs != null) {
                for (File img : imgs) {
                    imageFiles.add(img);
                    labels.add(usuario.getFaceLabel());
                }
            }
        }

        if (imageFiles.isEmpty()) {
            throw new RuntimeException("Sem imagens suficientes para treinamento");
        }

        MatVector images = new MatVector(imageFiles.size());
        Mat labelsMat = new Mat(imageFiles.size(), 1, org.bytedeco.opencv.global.opencv_core.CV_32SC1);
        IntBuffer labelsBuffer = labelsMat.createBuffer();

        for (int i = 0; i < imageFiles.size(); i++) {
            Mat img = org.bytedeco.opencv.global.opencv_imgcodecs.imread(imageFiles.get(i).getAbsolutePath(), org.bytedeco.opencv.global.opencv_imgcodecs.IMREAD_GRAYSCALE);
            images.put(i, img);
            labelsBuffer.put(i, labels.get(i));
        }

        recognizer = LBPHFaceRecognizer.create();
        recognizer.train(images, labelsMat);
        recognizer.save(AppConfig.MODEL_FILE);
    }

    public RecognitionResult recognize(Mat preparedFace) {
        File model = new File(AppConfig.MODEL_FILE);
        if (!model.exists()) {
            return new RecognitionResult(null, "Modelo ainda nao treinado", 999.0, false);
        }

        int[] predictedLabel = new int[1];
        double[] confidence = new double[1];
        recognizer.predict(preparedFace, predictedLabel, confidence);

        Usuario usuario = usuarioRepository.findByLabel(predictedLabel[0]);
        boolean recognized = usuario != null && confidence[0] < 80.0;

        if (recognized) {
            usuarioRepository.registerRecognition(usuario.getId(), usuario.getNome(), confidence[0], "RECONHECIDO");
            return new RecognitionResult(usuario, "Usuario identificado: " + usuario.getNome(), confidence[0], true);
        }

        usuarioRepository.registerRecognition(null, "Desconhecido", confidence[0], "NAO_RECONHECIDO");
        return new RecognitionResult(null, "Rosto nao reconhecido", confidence[0], false);
    }

    public record RecognitionResult(Usuario usuario, String mensagem, double confianca, boolean reconhecido) {}
}
