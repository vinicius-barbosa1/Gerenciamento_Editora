import java.util.Objects;

public class Revista extends Publicacao {
    private int edicao;
    private String mesPublicacao;

    public Revista(String titulo, String autor, int anoPublicacao, int edicao, String mesPublicacao){
        super(titulo, autor, anoPublicacao);
        setEdicao(edicao);
        setMesPublicacao(mesPublicacao);
    }

    public int getEdicao() {
        return edicao;
    }

    public void setEdicao(int edicao) {
        if(edicao <= 0){
            System.err.println("A edição tem que ser maior que zero!");
            return;
        }else{
            this.edicao = edicao;
        }
    }

    public String getMesPublicacao() {
        return mesPublicacao;
    }

    public void setMesPublicacao(String mesPublicacao) {
        if(mesPublicacao == null || mesPublicacao.trim().isEmpty()){
            System.err.println("O mês de pulicação tem que ser escrito! ex: Janeiro");
            return;
        }else{
            this.mesPublicacao = mesPublicacao;
            return;
        }
    }

    @Override
    public String toString() {
        return "Revista{" +
                "edicao=" + edicao +
                ", mesPublicacao='" + mesPublicacao + '\'' +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", anoPublicacao=" + anoPublicacao +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) return false;
        if (!super.equals(obj)) return false;
        Revista revista = (Revista) obj;
        return edicao == revista.edicao && Objects.equals(mesPublicacao, revista.mesPublicacao);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), edicao, mesPublicacao);
    }
}
