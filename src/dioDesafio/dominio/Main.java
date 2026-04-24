package dioDesafio.dominio;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        Curso curso1 = new Curso();

        curso1.setTitulo("curso java");
        curso1.setDescricao("descricao do curso 1");
        curso1.setCargaHoraria(8);

        Curso curso2 = new Curso();
        curso2.setTitulo("curso JavaPOO");
        curso2.setDescricao("descricao do curso 2");
        curso2.setCargaHoraria(10);

        Mentoria mentoria = new Mentoria();

        mentoria.setTitulo("Mentoria ");
        mentoria.setDescricao("descricao da mentoria");
        mentoria.setData(LocalDate.now());                          // colocar a data do momento da criacao

        
        // dessa forma, é necessário estar fazendo porquê não foi definido um construtor nas classes Curso e Mentoria (Somente para teste e visualização)
        System.out.println(curso1);
        System.out.println(curso2);

        System.out.println(mentoria);

    }
  
}
