package br.com.fecaf.model;

public class Anime {
    private Long id;
    private String titulo;
    private String genero;
    private int episodios;
    private double avaliacao;
    private int anoLancamento;
    private String estudio;
    private String status;
    private String imagemUrl; // 🆕 novo atributo

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public int getEpisodios() { return episodios; }
    public void setEpisodios(int episodios) { this.episodios = episodios; }

    public double getAvaliacao() { return avaliacao; }
    public void setAvaliacao(double avaliacao) { this.avaliacao = avaliacao; }

    public int getAnoLancamento() { return anoLancamento; }
    public void setAnoLancamento(int anoLancamento) { this.anoLancamento = anoLancamento; }

    public String getEstudio() { return estudio; }
    public void setEstudio(String estudio) { this.estudio = estudio; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getImagemUrl() { return imagemUrl; }
    public void setImagemUrl(String imagemUrl) { this.imagemUrl = imagemUrl; }

    @Override
    public String toString() {
        return "Anime{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", genero='" + genero + '\'' +
                ", episodios=" + episodios +
                ", avaliacao=" + avaliacao +
                ", anoLancamento=" + anoLancamento +
                ", estudio='" + estudio + '\'' +
                ", status='" + status + '\'' +
                ", imagemUrl='" + imagemUrl + '\'' +
                '}';
    }
}
