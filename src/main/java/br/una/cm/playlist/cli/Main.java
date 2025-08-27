package br.una.cm.playlist.cli;

import br.una.cm.playlist.entities.Musica;
import br.una.cm.playlist.entities.PlayList;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        int option = 99;
        Scanner input = new Scanner(System.in);
        PlayList playList = new PlayList();
        String titulo;
        String artista;
        double duracao;

        do {
            System.out.println(">>| BOAS VINDAS AO UNA MUSIC PLAYER <<|\n\n");

            System.out.println("1. Adicionar música");
            System.out.println("2. Remover música pelo título");
            System.out.println("3. Listar todas as músicas");
            System.out.println("4. Duração da playlist");
            System.out.println("0. SAIR");

            System.out.println();
            System.out.print("Digite a opção escolhida:>>\t");

            try {

                option = input.nextInt();
                // Skip the newline character
                input.skip("\\R"); // \\R matches any Unicode newline sequence

                switch (option) {

                    case 1:
                        System.out.println();
                        System.out.println("Adicionar nova música");
                        System.out.print("\n\tTítulo: ");
                        titulo = input.nextLine();
                        System.out.print("\n\tArtista: ");
                        artista = input.nextLine();
                        System.out.print("\n\tDuração em minutos: ");
                        duracao = input.nextDouble();
                        playList.adicionarMusica(new Musica(titulo, artista, duracao));
                        System.out.println();
                        break;

                    case 2:
                        System.out.println("Remover música pelo título");
                        System.out.print("\tInforme o título: ");
                        titulo = input.nextLine();
                        System.out.println();
                        playList.removerMusica(titulo);
                        break;

                    case 3:
                        Musica[] musicas = playList.listarMusicas();

                        if (musicas != null) {
                            System.out.println("Lista de músicas:");
                            for (Musica musicaLocal : musicas) {
                                System.out.println("\t" + musicaLocal.toString());
                            }
                        } else {
                            System.out.println("A lista está vazia!!");
                        }
                        break;

                    case 4:
                        System.out.println("Duração total: " + playList.duracaoTotal() + "minutos");
                        break;
                    case 0:
                        System.out.println("Até mais!!");
                        break;

                    default:
                        System.out.println("Opção inválida, tente novamente");
                        option = 99;
                        break;


                }
            } catch (InputMismatchException e) {
                System.out.println("O valor informado é inválido, você deve fornecer valores numéricos.");
                System.out.println("Tente novamente");
                option = 0;
            }


        } while (option != 0);
    }
}
