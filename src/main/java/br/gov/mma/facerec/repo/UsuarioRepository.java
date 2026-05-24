package br.gov.mma.facerec.repo;

import br.gov.mma.facerec.db.ConnectionFactory;
import br.gov.mma.facerec.model.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioRepository {

    public Usuario save(String nome) {
        String sql = "INSERT INTO usuarios (nome, face_label, ativo) VALUES (?, ?, true)";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            int label = nextLabel();
            ps.setString(1, nome);
            ps.setInt(2, label);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    Usuario u = new Usuario();
                    u.setId(rs.getLong(1));
                    u.setNome(nome);
                    u.setFaceLabel(label);
                    u.setAtivo(true);
                    return u;
                }
            }
            throw new SQLException("Falha ao gerar usuario");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Usuario> findAll() {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT id, nome, face_label, ativo FROM usuarios ORDER BY id";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Usuario u = new Usuario();
                u.setId(rs.getLong("id"));
                u.setNome(rs.getString("nome"));
                u.setFaceLabel(rs.getInt("face_label"));
                u.setAtivo(rs.getBoolean("ativo"));
                usuarios.add(u);
            }
            return usuarios;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Usuario findByLabel(int label) {
        String sql = "SELECT id, nome, face_label, ativo FROM usuarios WHERE face_label = ?";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, label);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Usuario u = new Usuario();
                    u.setId(rs.getLong("id"));
                    u.setNome(rs.getString("nome"));
                    u.setFaceLabel(rs.getInt("face_label"));
                    u.setAtivo(rs.getBoolean("ativo"));
                    return u;
                }
            }
            return null;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void registerFaceImage(Long usuarioId, String caminhoImagem) {
        String sql = "INSERT INTO faces_cadastradas (usuario_id, caminho_imagem) VALUES (?, ?)";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, usuarioId);
            ps.setString(2, caminhoImagem);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void registerRecognition(Long usuarioId, String nome, double confianca, String resultado) {
        String sql = "INSERT INTO acessos_reconhecimento (usuario_id, nome_identificado, confianca, resultado) VALUES (?, ?, ?, ?)";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (usuarioId == null) ps.setNull(1, Types.BIGINT); else ps.setLong(1, usuarioId);
            ps.setString(2, nome);
            ps.setDouble(3, confianca);
            ps.setString(4, resultado);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    public void deleteById(Long id) {
        String sql = "DELETE FROM usuarios WHERE id = ?";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private int nextLabel() {
        String sql = "SELECT COALESCE(MAX(face_label), 0) + 1 AS next_label FROM usuarios";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            rs.next();
            return rs.getInt("next_label");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
