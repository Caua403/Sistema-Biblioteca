
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Bibliotecario bib = new Bibliotecario();
        Scanner sc = new Scanner(System.in);

        bib.menu();
        int opcao = sc.nextInt();
        while(opcao < 0 || opcao > 9){
          System.out.println("Digite uma opção de 0 a 9.");
          opcao = sc.nextInt();
        }
        while(opcao != 0){
            switch (opcao) {
                case 1:
                  System.out.println("Quantos livros serão cadastrados? (É possível cadastrar somente 3 livros por vez.). Ou digite 0 para sair.");
                  int qntdLivros = sc.nextInt();
                  if(qntdLivros == 0){
                        break;
                    }
                  while(qntdLivros > 3 || qntdLivros <= 0){
                    System.out.println("Não é possível cadastrar " + qntdLivros + " livros de uma vez. Tente novamente ou digite 0 para sair:");
                    qntdLivros = sc.nextInt();
                    if(qntdLivros == 0){
                        break;
                    }
                  } for(int i = 1; i <= qntdLivros; i++){
                    bib.cadastrarLivro();
                  }
                  break;
                case 2:
                    System.out.println("Quantas revistas serão cadastradas? (É possível cadastrar somente 3 revistas por vez.). Ou digite 0 para sair.");
                  int qntdRevistas = sc.nextInt();
                  if(qntdRevistas == 0){
                        break;
                    }
                  while(qntdRevistas > 3 || qntdRevistas < 0){
                    System.out.println("Não é possível cadastrar " + qntdRevistas + " revistas de uma vez. Tente novamente ou digite 0 para sair:");
                    qntdRevistas = sc.nextInt();
                    if(qntdRevistas == 0){
                        break;
                    }
                  } for(int i = 1; i <= qntdRevistas; i++){
                    bib.cadastrarRevista();
                  }
                  break;
                case 3:
                    System.out.println("Quantos dvds serão cadastrados? (É possível cadastrar somente 3 dvds por vez.). Ou digite 0 para sair.");
                  int qntdDvds = sc.nextInt();
                  if(qntdDvds == 0){
                        break;
                    }
                  while(qntdDvds > 3 || qntdDvds < 0){
                    System.out.println("Não é possível cadastrar " + qntdDvds + " dvds de uma vez. Tente novamente ou digite 0 para sair:");
                    qntdDvds = sc.nextInt();
                    if(qntdDvds == 0){
                        break;
                    }
                  } for(int i = 1; i <= qntdDvds; i++){
                    bib.cadastrarDvd();
                  }
                    break;
                case 4:
                  bib.emprestarLivro();  
                    break;
                case 5:
                  bib.emprestarRevista();
                    break;
                case 6:
                  bib.emprestarDvd();
                    break;
                case 7:
                  bib.listarLivros();
                    break;
                case 8:
                  bib.listarRevistas();
                    break;
                case 9:
                  bib.listarDVDs();
                    break;
            }
            bib.menu();
            opcao = sc.nextInt();
            while(opcao < 0 || opcao > 9){
              System.out.println("Digite uma opção de 0 a 9.");
              opcao = sc.nextInt();
        }
        }
    }
}
