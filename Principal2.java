package relacao;

public class Principal2 {
 public static void main(String[] args) {
     Livro livro = new Livro("O Senhor dos Anéis", "J. R. R. Collin");

     System.out.println("Título do livro: " + livro.getTitulo());
     System.out.println("Autor: " + livro.getAutor().getNome());
 }
}
