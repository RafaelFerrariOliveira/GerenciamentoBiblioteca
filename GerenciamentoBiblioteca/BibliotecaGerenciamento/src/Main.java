import Controller.LivroController;
import Controller.RelatorioController;
import Exception.BibliotecaException;
import Model.Biblioteca;
import Model.Livro;
import Model.PreCarga;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner =
                new Scanner(System.in);

        Biblioteca biblioteca =
                new Biblioteca(new ArrayList<>());

        LivroController livroController =
                new LivroController(biblioteca);

        RelatorioController relatorioController =
                new RelatorioController(biblioteca);

        int opcao;

        do {

            System.out.println(
                    "\n===== SISTEMA BIBLIOTECA ====="
            );

            System.out.println(
                    "1 - Cadastrar Livro"
            );

            System.out.println(
                    "2 - Listar Livros"
            );

            System.out.println(
                    "3 - Buscar Livro por ID"
            );

            System.out.println(
                    "4 - Buscar Livro por Título"
            );

            System.out.println(
                    "5 - Gerar Relatório"
            );

            System.out.println(
                    "6 - Pré-carga"
            );

            System.out.println(
                    "0 - Sair"
            );

            System.out.print(
                    "Escolha: "
            );

            opcao = scanner.nextInt();

            scanner.nextLine();

            switch (opcao) {

                // =========================
                // CADASTRAR LIVRO
                // =========================

                case 1:

                    System.out.print(
                            "ID: "
                    );

                    int id =
                            scanner.nextInt();

                    scanner.nextLine();

                    System.out.print(
                            "Título: "
                    );

                    String titulo =
                            scanner.nextLine();

                    System.out.print(
                            "Autor: "
                    );

                    String autor =
                            scanner.nextLine();

                    System.out.print(
                            "Categoria: "
                    );

                    String categoria =
                            scanner.nextLine();

                    System.out.print(
                            "Ano publicação: "
                    );

                    int ano =
                            scanner.nextInt();

                    System.out.print(
                            "Exemplares disponíveis: "
                    );

                    int exemplares =
                            scanner.nextInt();

                    Livro livro =
                            new Livro(
                                    id,
                                    titulo,
                                    autor,
                                    categoria,
                                    ano,
                                    exemplares
                            );

                    livroController
                            .cadastrarLivro(
                                    livro
                            );

                    System.out.println(
                            "\nLivro cadastrado."
                    );

                    break;
                    

                case 2:

                    System.out.println(
                            "\n===== LIVROS ====="
                    );

                    for (
                            Livro l :
                            livroController
                                    .listarLivros()
                    ) {

                        System.out.println(l);
                    }

                    break;


                case 3:

                    System.out.print(
                            "Digite o ID: "
                    );

                    int buscarId =
                            scanner.nextInt();

                    try {

                        Livro livroEncontrado =
                                livroController
                                        .buscarLivroPorId(
                                                buscarId
                                        );

                        System.out.println(
                                "\nLivro encontrado:"
                        );

                        System.out.println(
                                livroEncontrado
                        );

                    } catch (
                            BibliotecaException e
                    ) {

                        System.out.println(
                                e.getMessage()
                        );
                    }

                    break;


                case 4:

                    System.out.print(
                            "Digite o título: "
                    );

                    String buscaTitulo =
                            scanner.nextLine();

                    try {

                        ArrayList<Livro>
                                encontrados =
                                livroController
                                        .buscarLivroPorTitulo(
                                                buscaTitulo
                                        );

                        System.out.println(
                                "\nLivros encontrados:"
                        );

                        for (
                                Livro l :
                                encontrados
                        ) {

                            System.out.println(l);
                        }

                    } catch (
                            BibliotecaException e
                    ) {

                        System.out.println(
                                e.getMessage()
                        );
                    }

                    break;


                case 5:

                    System.out.println(
                            relatorioController
                                    .gerarRelatorio()
                    );

                    break;

                case 6:

                    PreCarga.carregarDados(
                            biblioteca
                    );

                    break;


                case 0:

                    System.out.println(
                            "\nSistema encerrado."
                    );

                    break;

                default:

                    System.out.println(
                            "\nOpção inválida."
                    );
            }

        } while (opcao != 0);

        scanner.close();
    }
}