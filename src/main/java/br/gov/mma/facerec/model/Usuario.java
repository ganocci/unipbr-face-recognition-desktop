package br.gov.mma.facerec.model;

public class Usuario {
    private Long id;
    private String nome;
    private Integer faceLabel;
    private Boolean ativo;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public Integer getFaceLabel() { return faceLabel; }
    public void setFaceLabel(Integer faceLabel) { this.faceLabel = faceLabel; }
    public Boolean getAtivo() { return ativo; }
    public void setAtivo(Boolean ativo) { this.ativo = ativo; }

    @Override
    public String toString() { return nome; }
}
