package danielebulgaru.ES6L2_SPRING.entities;

public class BlogPost {
    private Long id;
    private String categoria;
    private String titolo;
    private String cover;
    private String contenuto;
    private int tempoDiLettura;

    public BlogPost() {}

    public BlogPost(Long id, String categoria, String titolo, String contenuto, int tempoDiLettura) {
        this.id = id;
        this.categoria = categoria;
        this.titolo = titolo;
        this.contenuto = contenuto;
        this.tempoDiLettura = tempoDiLettura;
        // Generazione automatica della cover dal server
        this.cover = "https://picsum.photos/200/300";
    }

    // GETTER E SETTER
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public String getTitolo() { return titolo; }
    public void setTitolo(String titolo) { this.titolo = titolo; }
    public String getCover() { return cover; }
    public void setCover(String cover) { this.cover = cover; }
    public String getContenuto() { return contenuto; }
    public void setContenuto(String contenuto) { this.contenuto = contenuto; }
    public int getTempoDiLettura() { return tempoDiLettura; }
    public void setTempoDiLettura(int tempoDiLettura) { this.tempoDiLettura = tempoDiLettura; }
}
