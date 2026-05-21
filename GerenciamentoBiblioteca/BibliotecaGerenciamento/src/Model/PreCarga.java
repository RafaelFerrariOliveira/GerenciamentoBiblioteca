package Model;

public class PreCarga {

    public static void carregarDados(
            Biblioteca biblioteca
    ) {

        Livro livro1 =
                new Livro(
                        1,
                        "Java POO",
                        "Rafael Felipe",
                        "Programação",
                        2025,
                        10
                );

        Livro livro2 =
                new Livro(
                        2,
                        "Clean Code",
                        "Robert Martin",
                        "Programação",
                        2008,
                        5
                );

        Livro livro3 =
                new Livro(
                        3,
                        "Senhor dos Anéis",
                        "Tolkien",
                        "Fantasia",
                        1954,
                        3
                );

        Livro livro4 =
                new Livro(
                        4,
                        "Banco de Dados",
                        "Carlos Silva",
                        "Tecnologia",
                        2020,
                        7
                );

        Livro livro5 =
                new Livro(
                        5,
                        "Estrutura de Dados",
                        "João Pedro",
                        "Programação",
                        2022,
                        4
                );

        biblioteca.adicionarLivro(
                livro1
        );

        biblioteca.adicionarLivro(
                livro2
        );

        biblioteca.adicionarLivro(
                livro3
        );

        biblioteca.adicionarLivro(
                livro4
        );

        biblioteca.adicionarLivro(
                livro5
        );

    }
}