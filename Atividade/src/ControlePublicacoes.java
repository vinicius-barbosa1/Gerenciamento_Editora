import java.util.ArrayList;

public class ControlePublicacoes {
    private ArrayList<Publicacao> listaPublicacao;

    public ControlePublicacoes(){
        listaPublicacao = new ArrayList<>();
    }

    public void adicionarPublicacao(Publicacao p) {
//
//        for (Publicacao pub : listaPublicacao) {
//            if (pub.getAutor().equals(autor) && pub.getTitulo().equals(titulo) && pub.getAnoPublicacao() == anoPub) {
//                System.err.println("Impossível adicionar duas publicações iguais!");
//                return false;
//            } else {
//                String tipo = tipoPub.toLowerCase();
//                if (!tipo.equals("livro") && !tipo.equals("revista")) {
//                    System.out.println("A publicação tem que ser do tipo: livro ou revista!");
//                    return false;
//                }else{
//                    Publicacao publicacao = new Publicacao(titulo, autor, anoPub);
//                    listaPublicacao.add(publicacao);
//                }
//            }
//        }
//        return false;
        listaPublicacao.add(p);
        System.out.println("Publicação: " + p.getTitulo() + " adicionada com sucesso!");
    }

    public void listarPublicacao(){
        for(Publicacao pub : listaPublicacao){
            System.out.println(pub);
        }
    }
}
