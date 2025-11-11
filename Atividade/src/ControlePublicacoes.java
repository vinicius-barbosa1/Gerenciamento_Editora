import java.util.ArrayList;

public class ControlePublicacoes {
    private ArrayList<Publicacao> listaPublicacao;

    public ControlePublicacoes(){
        listaPublicacao = new ArrayList<>();
    }

    public void adicionarPublicacao(Publicacao p) {
        listaPublicacao.add(p);
        System.out.println("Publicação: " + p.getTitulo() + " adicionada com sucesso!");
    }


    public void removerPublicacao(String titulo, String autor){
        if(listaPublicacao.isEmpty()){
            System.out.println("A lista está vazia!");
            return;
        }
        for (Publicacao publicacao : listaPublicacao) {
            if (publicacao.getTitulo().equalsIgnoreCase(titulo) && publicacao.getAutor().equalsIgnoreCase(autor)) {
                System.out.println("Publicação " + publicacao.getTitulo() + " removida!");
                listaPublicacao.remove(publicacao);
                return;
            }
        }
        System.out.println("Publicação não encontrada!");
    }

    public void buscarPublicacao(String titulo, String autor){
        if(listaPublicacao.isEmpty()){
            System.out.println("A lista está vazia!");
            return;
        }
        for(Publicacao publicacao : listaPublicacao){
            if (publicacao.getTitulo().equalsIgnoreCase(titulo) && publicacao.getAutor().equalsIgnoreCase(autor)) {
                System.out.println("Publicação encontrada!");
                System.out.println(publicacao);
                return;
            }
        }
        System.out.println("Publicação não encontrada!");
    }

    public void listarPublicacao(){
        for(Publicacao pub : listaPublicacao){
            System.out.println(pub);
        }
    }
}
