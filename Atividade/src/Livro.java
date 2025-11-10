import java.util.Objects;

public class Livro extends Publicacao{
    private String isbn;
    private int numPaginas;

    public Livro(String titulo, String autor, int anoPublicacao, String isbn, int numPaginas){
        super(titulo, autor, anoPublicacao);
        setIsbn(isbn);
        setNumPaginas(numPaginas);
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getNumPaginas() {
        return numPaginas;
    }

    public void setNumPaginas(int numPaginas) {
        if (numPaginas <= 0) {
            System.err.println("Não existe livro sem páginas!");
            return;
        } else {
            this.numPaginas = numPaginas;
            return;
        }
    }

    @Override
    public String toString() {
        return "Livro{" +
                "isbn='" + isbn + '\'' +
                ", numPaginas=" + numPaginas +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", anoPublicacao=" + anoPublicacao +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) return false;
        if (!super.equals(obj)) return false;
        Livro livro = (Livro) obj;
        return numPaginas == livro.numPaginas && Objects.equals(isbn, livro.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), isbn, numPaginas);
    }
}
