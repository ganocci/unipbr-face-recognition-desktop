package br.gov.mma.facerec.config;

public final class AppConfig {
    private AppConfig() {}

    public static final String ORGANIZATION_NAME = "unip.br";
    public static final String DB_FILE = "data/unipbr-face.db";
    public static final String DB_URL_DATABASE = "jdbc:sqlite:" + DB_FILE;

    public static final String FACE_DATA_DIR = "data/faces";
    public static final String MODEL_FILE = "data/lbph-model.yml";
    public static final String CASCADE_RESOURCE = "/cascades/haarcascade_frontalface_alt.xml";
    public static final int FACE_WIDTH = 160;
    public static final int FACE_HEIGHT = 160;
    public static final int IMAGES_PER_USER = 15;
}
