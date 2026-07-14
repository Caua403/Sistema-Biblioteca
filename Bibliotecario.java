import java.util.ArrayList;
import java.util.Scanner;

public class Bibliotecario {
    Scanner sc = new Scanner(System.in);
    ArrayList<Livro> livros = new ArrayList<>();
    ArrayList<Dvd> dvds = new ArrayList<>();
    ArrayList<Revista> revistas = new ArrayList<>();

    public void cadastrarLivro(){
        Livro livro = new Livro();
        System.out.println("Digite o título do livro:");
        String titulo = sc.nextLine();
         System.out.println();
        livro.setTitulo(titulo);
        livro.setEstado(true);
        livros.add(livro);
    }

    public void cadastrarDvd(){
        Dvd dvd = new Dvd();
        System.out.println("Digite o título do dvd:");
        String titulo = sc.nextLine();
         System.out.println();
        dvd.setTitulo(titulo);
        dvd.setEstado(true);
        dvds.add(dvd);
    }

    

    public void cadastrarRevista(){
        Revista revista = new Revista();
        System.out.println("Digite o título da revista:");
        String titulo = sc.nextLine();
         System.out.println();
        revista.setTitulo(titulo);
        revista.setEstado(true);
        revistas.add(revista);
    }

    public void emprestarLivro(){
        System.out.println("Digite o id do livro que deseja:");
        int idSolicitado = sc.nextInt();
        sc.nextLine();
         System.out.println();
        for(Livro livro : livros){
            if(livro.getId() == idSolicitado){
                if(livro.isEstado()){
                    System.out.println("Livro " + livro.getTitulo() + " foi emprestado com sucesso!");
                    livro.setEstado(false);
                } else{
                    System.out.println("Livro não disponível");
                }
                 return;       
           }

        }
        System.out.println("Livro não encontrado.");
    }  

    public void emprestarDvd(){
        System.out.println("Digite o id do DVD que deseja:");
        int idSolicitado = sc.nextInt();
        sc.nextLine();
         System.out.println();
        for(Dvd dvd : dvds){
            if(dvd.getId() == idSolicitado){
                if(dvd.isEstado()){
                    System.out.println("O DVD " + dvd.getTitulo() + " foi mprestado com sucesso!");
                    dvd.setEstado(false);
                } else{
                    System.out.println("DVD não disponível");
                }
                 return;        
           }
        }
        System.out.println("DVD não encontrado.");
    }

    public void emprestarRevista(){
        System.out.println("Digite o id da revista que deseja:");
        int idSolicitado = sc.nextInt();
        sc.nextLine();
        System.out.println();
        for(Revista revista : revistas){
            if(revista.getId() == idSolicitado){
                if(revista.isEstado()){
                    System.out.println("Revista " + revista.getTitulo() + " foi emprestada com sucesso!");
                    revista.setEstado(false);
                } else{
                    System.out.println("Revista não disponível");
                }  
                 return;      
           }
        }
        System.out.println("Revista não encontrada.");
    }

    public void listarLivros(){
        if(livros.isEmpty()){
            System.out.println("A lista está vazia.");
             System.out.println();
        } else{
           for(Livro livro: livros){
            System.out.println(livro.getId() + " - " + livro.getTitulo());
             System.out.println();
           }
        }
    }

    public void listarRevistas(){
        if(revistas.isEmpty()){
            System.out.println("A lista está vazia.");
             System.out.println();
        } else{
            for(Revista revista : revistas){
                System.out.println(revista.getId() + " - " + revista.getTitulo());
                 System.out.println();
            }
        }
    }

    public void listarDVDs(){
        if(dvds.isEmpty()){
            System.out.println("A lista está vazia.");
             System.out.println();
        } else{
            for(Dvd dvd : dvds){
                System.out.println(dvd.getId() + " - " + dvd.getTitulo());
                 System.out.println();
            }
        }
    }
    public static void menu(){
    System.out.println("Digite 1 para cadastro de livro");
    System.out.println("Digite 2 para cadastro de revista");
    System.out.println("Digite 3 para cadastro de dvd");
    System.out.println("Digite 4 para empréstimo de livro");
    System.out.println("Digite 5 para empréstimo de revista");
    System.out.println("Digite 6 para empréstimo de dvd");
    System.out.println("Digite 7 para listar os livros");
    System.out.println("Digite 8 para listar as revistas");
    System.out.println("Digite 9 para listar os dvds");
    System.out.println("Digite 0 para sair.");
}
}
