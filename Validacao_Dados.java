/*3. Validação de Dados de Cadastro (Estrutura de Repetição com Validação)

    1.	Para o Nome, só aceitar a entrada se ele tiver mais de 5 caracteres. Caso contrário, deve exibir uma mensagem
de erro e continuar pedindo o nome até que seja válido.
2.	Para a Idade, só aceitar a entrada se for um valor entre 16 e 99 anos (inclusive). Caso contrário, deve exibir
uma mensagem de erro e continuar pedindo a idade até que seja válida.
3.	Quando ambos os dados estiverem válidos, exibir a mensagem de cadastro concluído. */

import java.util.Scanner;

public class Validacao_Dados {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String nome;
        int idade;

        do {
            System.out.print("Digite o nome do aluno: ");
            nome = scanner.nextLine();
            if (nome.length() <= 5) {
                System.out.println("Erro: Nome válido deve conter mais de 5 caracteres: ");
            }
        } while (nome.length() <= 5);

        do {
            System.out.println("Digite a idade do aluno: ");
            idade = Integer.parseInt(scanner.nextLine());

            if (idade < 16 || idade > 99) {
                System.out.println("Erro! Idade deve ser entre 16 e 99 anos.");
            }
        } while (idade < 16 || idade > 99);

        System.out.println("Cadastro concluído!");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);

        scanner.close();
    }
}
