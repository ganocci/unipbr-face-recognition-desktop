package br.gov.mma.facerec.util;

import static org.bytedeco.opencv.global.opencv_imgcodecs.imwrite;
import static org.bytedeco.opencv.global.opencv_imgproc.COLOR_BGR2GRAY;
import static org.bytedeco.opencv.global.opencv_imgproc.INTER_LINEAR;
import static org.bytedeco.opencv.global.opencv_imgproc.cvtColor;
import static org.bytedeco.opencv.global.opencv_imgproc.resize;

import br.gov.mma.facerec.config.AppConfig;
import java.io.File;
import org.bytedeco.opencv.opencv_core.Mat;
import org.bytedeco.opencv.opencv_core.Rect;
import org.bytedeco.opencv.opencv_core.Size;

public class OpenCvUtils {
    public static Mat cropAndPrepareFace(Mat frame, Rect faceRect) {
        Mat face = new Mat(frame, faceRect).clone();
        Mat gray = new Mat();
        cvtColor(face, gray, COLOR_BGR2GRAY);
        Mat resized = new Mat();
        resize(gray, resized, new Size(AppConfig.FACE_WIDTH, AppConfig.FACE_HEIGHT), 0, 0, INTER_LINEAR);
        return resized;
    }

    public static void ensureDir(String dir) {
        new File(dir).mkdirs();
    }

    public static void saveImage(String path, Mat image) {
        imwrite(path, image);
    }
}
