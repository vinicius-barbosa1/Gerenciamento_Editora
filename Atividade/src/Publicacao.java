import java.time.LocalDateTime;
import java.time.Year;
import java.util.Date;
import java.util.Objects;

public class Publicacao {
    protected String titulo;
    protected String autor;
    protected int anoPublicacao;

    public Publicacao(String titulo, String autor){
        this.titulo = titulo;
        this.autor = autor;
    }
    public Publicacao(String titulo, String autor, int anoPublicacao){
        this(titulo, autor);
        setAnoPublicacao(anoPublicacao);
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        int anoAtual = Year.now().getValue();
        int anoMaximo = anoAtual + 1;
        if(anoPublicacao > anoMaximo){
            System.err.println("Não foi possível atualizar o ano de publicação para: " + anoPublicacao);
            return;
        }else{
            this.anoPublicacao = anoPublicacao;
            return;
        }
    }
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    @Override
    public String toString() {
        return "Publicacao{" +
                "titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", anoPublicacao=" + anoPublicacao +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) return false;
        Publicacao that = (Publicacao) obj;
        return anoPublicacao == that.anoPublicacao && Objects.equals(titulo, that.titulo) && Objects.equals(autor, that.autor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(titulo, autor, anoPublicacao);
    }
}
