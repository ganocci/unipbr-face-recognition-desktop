package br.gov.mma.facerec.ui;

import br.gov.mma.facerec.config.AppConfig;
import br.gov.mma.facerec.model.Usuario;
import br.gov.mma.facerec.service.FaceRecognitionService;
import br.gov.mma.facerec.service.UsuarioService;
import br.gov.mma.facerec.util.OpenCvUtils;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import org.bytedeco.javacv.Frame;
import org.bytedeco.javacv.Java2DFrameConverter;
import org.bytedeco.javacv.OpenCVFrameConverter;
import org.bytedeco.javacv.OpenCVFrameGrabber;
import org.bytedeco.opencv.opencv_core.Mat;
import org.bytedeco.opencv.opencv_core.Rect;

public class MainFrame extends JFrame {

    private final UsuarioService usuarioService = new UsuarioService();
    private final FaceRecognitionService faceService = new FaceRecognitionService();

    private final JComboBox<Usuario> cmbUsuarios = new JComboBox<>();
    private final JTextField txtNome = new JTextField(18);

    private final JLabel lblCamera = new JLabel();
    private final JLabel lblStatus = new JLabel("Sistema pronto.");
    private final JLabel lblTitulo = new JLabel(AppConfig.ORGANIZATION_NAME + " | Reconhecimento Facial");
    private final JLabel lblSubtitulo = new JLabel("Cadastro de usuários, captura facial e identificação por webcam");

    private OpenCVFrameGrabber grabber;
    private volatile boolean cameraRunning = false;
    private Mat latestFrame;

    public MainFrame() {
        setTitle(AppConfig.ORGANIZATION_NAME + " - Reconhecimento Facial");
        setSize(1180, 760);
        setMinimumSize(new Dimension(1080, 700));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        buildUi();
        loadUsers();
    }

    private void buildUi() {
        JPanel root = new JPanel(new BorderLayout(16, 16));
        root.setBorder(new EmptyBorder(18, 18, 18, 18));
        root.setBackground(new Color(245, 247, 250));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 28));
        lblTitulo.setForeground(new Color(23, 37, 84));

        lblSubtitulo.setFont(new Font("SansSerif", Font.PLAIN, 15));
        lblSubtitulo.setForeground(new Color(71, 85, 105));

        JPanel titleBlock = new JPanel();
        titleBlock.setOpaque(false);
        titleBlock.setLayout(new BoxLayout(titleBlock, BoxLayout.Y_AXIS));
        titleBlock.add(lblTitulo);
        titleBlock.add(Box.createVerticalStrut(4));
        titleBlock.add(lblSubtitulo);

        header.add(titleBlock, BorderLayout.WEST);

        JPanel content = new JPanel(new BorderLayout(18, 18));
        content.setOpaque(false);

        JPanel sidePanel = new JPanel();
        sidePanel.setLayout(new BoxLayout(sidePanel, BoxLayout.Y_AXIS));
        sidePanel.setBorder(new EmptyBorder(18, 18, 18, 18));
        sidePanel.setBackground(Color.WHITE);
        sidePanel.setPreferredSize(new Dimension(330, 600));

        JLabel lblCadastro = sectionTitle("Cadastro do usuário");
        sidePanel.add(lblCadastro);
        sidePanel.add(Box.createVerticalStrut(10));

        JLabel lblNome = new JLabel("Nome do usuário");
        lblNome.setAlignmentX(LEFT_ALIGNMENT);
        sidePanel.add(lblNome);
        sidePanel.add(Box.createVerticalStrut(6));

        txtNome.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        txtNome.setAlignmentX(LEFT_ALIGNMENT);
        sidePanel.add(txtNome);
        sidePanel.add(Box.createVerticalStrut(10));

        JButton btnCadastrar = primaryButton("Cadastrar usuário");
        sidePanel.add(btnCadastrar);
        sidePanel.add(Box.createVerticalStrut(14));

        JButton btnExcluir = dangerButton("Excluir usuário");
        sidePanel.add(btnExcluir);
        sidePanel.add(Box.createVerticalStrut(20));

        JLabel lblSelecao = sectionTitle("Reconhecimento facial");
        sidePanel.add(lblSelecao);
        sidePanel.add(Box.createVerticalStrut(10));

        JLabel lblUsuario = new JLabel("Usuário cadastrado");
        lblUsuario.setAlignmentX(LEFT_ALIGNMENT);
        sidePanel.add(lblUsuario);
        sidePanel.add(Box.createVerticalStrut(6));

        cmbUsuarios.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        cmbUsuarios.setAlignmentX(LEFT_ALIGNMENT);
        sidePanel.add(cmbUsuarios);
        sidePanel.add(Box.createVerticalStrut(12));

        JButton btnAbrirCamera = secondaryButton("Abrir webcam");
        JButton btnCapturarFaces = secondaryButton("Capturar rostos");
        JButton btnTreinar = secondaryButton("Treinar modelo");
        JButton btnReconhecer = primaryButton("Reconhecer usuário");

        sidePanel.add(btnAbrirCamera);
        sidePanel.add(Box.createVerticalStrut(10));
        sidePanel.add(btnCapturarFaces);
        sidePanel.add(Box.createVerticalStrut(10));
        sidePanel.add(btnTreinar);
        sidePanel.add(Box.createVerticalStrut(10));
        sidePanel.add(btnReconhecer);
        sidePanel.add(Box.createVerticalGlue());

        JPanel cameraCard = new JPanel(new BorderLayout(12, 12));
        cameraCard.setBackground(Color.WHITE);
        cameraCard.setBorder(new EmptyBorder(18, 18, 18, 18));

        JLabel cameraTitle = sectionTitle("Câmera e identificação");
        cameraCard.add(cameraTitle, BorderLayout.NORTH);

        lblCamera.setHorizontalAlignment(SwingConstants.CENTER);
        lblCamera.setOpaque(true);
        lblCamera.setBackground(new Color(226, 232, 240));
        lblCamera.setPreferredSize(new Dimension(760, 540));
        lblCamera.setText("A webcam será exibida aqui");
        lblCamera.setBorder(BorderFactory.createLineBorder(new Color(203, 213, 225)));

        cameraCard.add(new JScrollPane(lblCamera), BorderLayout.CENTER);

        JPanel statusCard = new JPanel(new BorderLayout());
        statusCard.setBackground(new Color(239, 246, 255));
        statusCard.setBorder(new EmptyBorder(12, 14, 12, 14));

        lblStatus.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblStatus.setForeground(new Color(30, 41, 59));
        statusCard.add(lblStatus, BorderLayout.CENTER);

        cameraCard.add(statusCard, BorderLayout.SOUTH);

        content.add(sidePanel, BorderLayout.WEST);
        content.add(cameraCard, BorderLayout.CENTER);

        root.add(header, BorderLayout.NORTH);
        root.add(content, BorderLayout.CENTER);

        setContentPane(root);

        btnCadastrar.addActionListener(e -> cadastrarUsuario());
        btnExcluir.addActionListener(e -> excluirUsuario());
        btnAbrirCamera.addActionListener(e -> abrirCamera());
        btnCapturarFaces.addActionListener(e -> capturarFacesUsuario());
        btnTreinar.addActionListener(e -> treinarModelo());
        btnReconhecer.addActionListener(e -> reconhecerUsuario());
    }

    private JLabel sectionTitle(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 17));
        label.setForeground(new Color(15, 23, 42));
        label.setAlignmentX(LEFT_ALIGNMENT);
        return label;
    }

    private JButton primaryButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setBackground(new Color(37, 99, 235));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setAlignmentX(LEFT_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        button.setPreferredSize(new Dimension(220, 42));
        return button;
    }

    private JButton secondaryButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.PLAIN, 14));
        button.setBackground(new Color(241, 245, 249));
        button.setForeground(new Color(15, 23, 42));
        button.setFocusPainted(false);
        button.setAlignmentX(LEFT_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        button.setPreferredSize(new Dimension(220, 42));
        return button;
    }

    private JButton dangerButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setBackground(new Color(220, 38, 38));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setAlignmentX(LEFT_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        button.setPreferredSize(new Dimension(220, 42));
        return button;
    }

    private void cadastrarUsuario() {
        try {
            Usuario usuario = usuarioService.cadastrar(txtNome.getText());
            txtNome.setText("");
            loadUsers();
            cmbUsuarios.setSelectedItem(usuario);
            lblStatus.setText("Usuário cadastrado com sucesso: " + usuario.getNome());
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void excluirUsuario() {
        Usuario usuario = (Usuario) cmbUsuarios.getSelectedItem();

        if (usuario == null) {
            lblStatus.setText("Selecione um usuário para excluir.");
            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente excluir o usuário \"" + usuario.getNome() + "\"?",
                "Confirmar exclusão",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirmacao == JOptionPane.YES_OPTION) {
            try {
                usuarioService.excluir(usuario.getId());
                loadUsers();
                lblStatus.setText("Usuário excluído com sucesso.");
            } catch (Exception ex) {
                showError(ex);
            }
        } else {
            lblStatus.setText("Exclusão cancelada.");
        }
    }

    private void loadUsers() {
        cmbUsuarios.removeAllItems();
        for (Usuario u : usuarioService.listar()) {
            cmbUsuarios.addItem(u);
        }
    }

    private void abrirCamera() {
        if (cameraRunning) {
            lblStatus.setText("A webcam já está aberta.");
            return;
        }

        try {
            grabber = new OpenCVFrameGrabber(0);
            grabber.start();
            cameraRunning = true;

            Thread thread = new Thread(() -> {
                Java2DFrameConverter converter = new Java2DFrameConverter();
                OpenCVFrameConverter.ToMat toMat = new OpenCVFrameConverter.ToMat();

                while (cameraRunning) {
                    try {
                        Frame frame = grabber.grab();
                        if (frame == null) {
                            continue;
                        }

                        latestFrame = toMat.convert(frame).clone();
                        Image image = converter.getBufferedImage(frame)
                                .getScaledInstance(lblCamera.getWidth(), lblCamera.getHeight(), Image.SCALE_FAST);

                        SwingUtilities.invokeLater(() -> {
                            lblCamera.setText("");
                            lblCamera.setIcon(new ImageIcon(image));
                        });
                    } catch (Exception ex) {
                        SwingUtilities.invokeLater(() ->
                                lblStatus.setText("Erro na webcam: " + ex.getMessage()));
                    }
                }
            });

            thread.setDaemon(true);
            thread.start();
            lblStatus.setText("Webcam aberta com sucesso.");
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void capturarFacesUsuario() {
        Usuario usuario = (Usuario) cmbUsuarios.getSelectedItem();

        if (usuario == null) {
            lblStatus.setText("Selecione um usuário antes de capturar os rostos.");
            return;
        }

        if (latestFrame == null) {
            lblStatus.setText("Abra a webcam antes de capturar os rostos.");
            return;
        }

        try {
            List<Mat> captured = new ArrayList<>();

            for (int i = 0; i < AppConfig.IMAGES_PER_USER; i++) {
                Thread.sleep(250);

                if (latestFrame == null) {
                    continue;
                }

                Rect face = faceService.detectLargestFace(latestFrame);
                if (face != null) {
                    Mat prepared = OpenCvUtils.cropAndPrepareFace(latestFrame, face);
                    captured.add(prepared);
                    lblStatus.setText("Capturando amostras faciais: " + captured.size() + "/" + AppConfig.IMAGES_PER_USER);
                }
            }

            if (captured.isEmpty()) {
                lblStatus.setText("Nenhum rosto detectado para cadastro.");
                return;
            }

            faceService.captureTrainingImages(usuario, captured);
            lblStatus.setText("Rostos cadastrados para " + usuario.getNome() + ": " + captured.size() + " imagens.");
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void treinarModelo() {
        try {
            faceService.trainModel();
            lblStatus.setText("Modelo facial treinado com sucesso.");
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void reconhecerUsuario() {
        if (latestFrame == null) {
            lblStatus.setText("Abra a webcam antes de reconhecer o usuário.");
            return;
        }

        try {
            Rect face = faceService.detectLargestFace(latestFrame);

            if (face == null) {
                lblStatus.setText("Nenhum rosto detectado na imagem atual.");
                return;
            }

            Mat prepared = OpenCvUtils.cropAndPrepareFace(latestFrame, face);
            FaceRecognitionService.RecognitionResult result = faceService.recognize(prepared);

            lblStatus.setText(result.mensagem() + " | confiança: " + String.format("%.2f", result.confianca()));
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void showError(Exception ex) {
        lblStatus.setText("Erro: " + ex.getMessage());
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
    }
}