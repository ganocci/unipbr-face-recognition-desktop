package br.gov.mma.facerec.db;

import br.gov.mma.facerec.config.AppConfig;
import br.gov.mma.facerec.util.OpenCvUtils;
import java.sql.Connection;
import java.sql.Statement;

public class DatabaseInitializer {

    public static void initialize() {
        try {
            OpenCvUtils.ensureDir("data");
            OpenCvUtils.ensureDir(AppConfig.FACE_DATA_DIR);
            createTablesIfNeeded();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao inicializar o banco SQLite", e);
        }
    }

    private static void createTablesIfNeeded() throws Exception {
        try (Connection connection = ConnectionFactory.getConnection();
             Statement statement = connection.createStatement()) {

            statement.executeUpdate("""
                CREATE TABLE IF NOT EXISTS usuarios (
                    id INTEGER PRIMARY KEY,
                    nome TEXT NOT NULL,
                    face_label INTEGER NOT NULL UNIQUE,
                    ativo INTEGER NOT NULL DEFAULT 1,
                    criado_em TEXT DEFAULT CURRENT_TIMESTAMP
                )
            """);

            statement.executeUpdate("""
                CREATE TABLE IF NOT EXISTS faces_cadastradas (
                    id INTEGER PRIMARY KEY,
                    usuario_id INTEGER NOT NULL,
                    caminho_imagem TEXT NOT NULL,
                    criada_em TEXT DEFAULT CURRENT_TIMESTAMP,
                    FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE CASCADE
                )
            """);

            statement.executeUpdate("""
                CREATE TABLE IF NOT EXISTS acessos_reconhecimento (
                    id INTEGER PRIMARY KEY,
                    usuario_id INTEGER NULL,
                    nome_identificado TEXT,
                    confianca REAL,
                    resultado TEXT NOT NULL,
                    criado_em TEXT DEFAULT CURRENT_TIMESTAMP,
                    FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE SET NULL
                )
            """);
        }
    }
}
