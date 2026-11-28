/*
 * Trabalho Bimestral - Elicitação e Programação (ENSOF2BN3)
 * Aluno: Sergio Neto Ferreira da Silva - RA: 0026967
 * Contém as 36 classes (Ex01 a Ex36). Cada classe possui seu próprio main.
 */
package SergioNetoFerreiraDaSilva;

import java.util.Scanner;

// ==================== Exercício 01 ====================
class SNFSilva_IF_Ex01_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        int idade = 20;

        // >= inclui o 18: quem tem exatamente 18 anos já é maior de idade
        if (idade >= 18) {
            System.out.println("Maior de idade.");
        } else {
            System.out.println("Menor de idade.");
        }
    }
}

// ==================== Exercício 02 ====================
class SNFSilva_IF_Ex02_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        int numero = 15;

        // Três caminhos, pois o zero não é positivo nem negativo
        if (numero > 0) {
            System.out.println("O número " + numero + " é positivo.");
        } else if (numero < 0) {
            System.out.println("O número " + numero + " é negativo.");
        } else {
            System.out.println("O número é zero.");
        }
    }
}

// ==================== Exercício 03 ====================
class SNFSilva_IF_Ex03_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        double nota = 7.5; // double, pois a nota pode ter casas decimais

        // "igual ou superior a 7" = >=
        if (nota >= 7) {
            System.out.println("Nota " + nota + ": Aluno APROVADO.");
        } else {
            System.out.println("Nota " + nota + ": Aluno REPROVADO.");
        }
    }
}

// ==================== Exercício 04 ====================
class SNFSilva_IF_Ex04_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        int numero = 14;

        // % devolve o resto da divisão. Par = resto 0 ao dividir por 2
        if (numero % 2 == 0) {
            System.out.println(numero + " é PAR.");
        } else {
            System.out.println(numero + " é ÍMPAR.");
        }
    }
}

// ==================== Exercício 05 ====================
class SNFSilva_IF_Ex05_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        int idade = 17;

        if (idade < 16) {
            System.out.println("Não pode votar.");
        } else if (idade >= 18 && idade <= 69) {
            // && exige que as duas condições sejam verdadeiras
            System.out.println("Voto obrigatório.");
        } else {
            // sobram 16-17 anos e 70 ou mais
            System.out.println("Voto facultativo.");
        }
    }
}

// ==================== Exercício 06 ====================
class SNFSilva_IF_Ex06_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        String senhaCadastrada = "java123";
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite a senha: ");
        String senhaDigitada = leitor.nextLine();

        // Em String, compara-se o conteúdo com .equals(), nunca com ==
        if (senhaDigitada.equals(senhaCadastrada)) {
            System.out.println("Acesso liberado!");
        } else {
            System.out.println("Senha incorreta.");
        }

        leitor.close();
    }
}

// ==================== Exercício 07 ====================
class SNFSilva_IF_Ex07_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        int dia = 3;

        switch (dia) {
            case 1:
                System.out.println("Domingo");
                break;
            case 2:
                System.out.println("Segunda-feira");
                break;
            case 3:
                System.out.println("Terça-feira");
                break;
            case 4:
                System.out.println("Quarta-feira");
                break;
            case 5:
                System.out.println("Quinta-feira");
                break;
            case 6:
                System.out.println("Sexta-feira");
                break;
            case 7:
                System.out.println("Sábado");
                break;
            default:
                // qualquer valor fora de 1 a 7 cai aqui
                System.out.println("Dia inválido. Digite de 1 a 7.");
        }
    }
}

// ==================== Exercício 08 ====================
class SNFSilva_IF_Ex08_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        int mes = 10;
        String nomeMes; // guardamos o texto e imprimimos uma vez só no final

        switch (mes) {
            case 1:  nomeMes = "Janeiro";   break;
            case 2:  nomeMes = "Fevereiro"; break;
            case 3:  nomeMes = "Março";     break;
            case 4:  nomeMes = "Abril";     break;
            case 5:  nomeMes = "Maio";      break;
            case 6:  nomeMes = "Junho";     break;
            case 7:  nomeMes = "Julho";     break;
            case 8:  nomeMes = "Agosto";    break;
            case 9:  nomeMes = "Setembro";  break;
            case 10: nomeMes = "Outubro";   break;
            case 11: nomeMes = "Novembro";  break;
            case 12: nomeMes = "Dezembro";  break;
            default: nomeMes = "Mês inválido";
        }

        System.out.println("Mês " + mes + ": " + nomeMes);
    }
}

// ==================== Exercício 09 ====================
class SNFSilva_IF_Ex09_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        Scanner leitor = new Scanner(System.in);

        System.out.println("===== MENU =====");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Consultar");
        System.out.println("3 - Sair");
        System.out.print("Escolha uma opção: ");
        int opcao = leitor.nextInt();

        switch (opcao) {
            case 1:
                System.out.println("Você escolheu: CADASTRAR.");
                break;
            case 2:
                System.out.println("Você escolheu: CONSULTAR.");
                break;
            case 3:
                System.out.println("Saindo do sistema...");
                break;
            default:
                System.out.println("Opção inválida!");
        }

        leitor.close();
    }
}

// ==================== Exercício 10 ====================
class SNFSilva_IF_Ex10_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite o turno (M = Matutino, V = Vespertino, N = Noturno): ");
        // pega o primeiro caractere digitado e converte para maiúscula
        char turno = Character.toUpperCase(leitor.next().charAt(0));

        switch (turno) {
            case 'M':
                System.out.println("Turno matutino (manhã).");
                break;
            case 'V':
                System.out.println("Turno vespertino (tarde).");
                break;
            case 'N':
                System.out.println("Turno noturno (noite).");
                break;
            default:
                System.out.println("Turno inválido!");
        }

        leitor.close();
    }
}

// ==================== Exercício 11 ====================
class SNFSilva_IF_Ex11_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        double n1 = leitor.nextDouble();
        System.out.print("Digite o segundo número: ");
        double n2 = leitor.nextDouble();
        System.out.print("Escolha a operação (+ - * /): ");
        char operacao = leitor.next().charAt(0);

        switch (operacao) {
            case '+':
                System.out.println(n1 + " + " + n2 + " = " + (n1 + n2));
                break;
            case '-':
                System.out.println(n1 + " - " + n2 + " = " + (n1 - n2));
                break;
            case '*':
                System.out.println(n1 + " * " + n2 + " = " + (n1 * n2));
                break;
            case '/':
                // não existe divisão por zero, então testamos antes
                if (n2 != 0) {
                    System.out.println(n1 + " / " + n2 + " = " + (n1 / n2));
                } else {
                    System.out.println("Erro: divisão por zero.");
                }
                break;
            default:
                System.out.println("Operação inválida!");
        }

        leitor.close();
    }
}

// ==================== Exercício 12 ====================
class SNFSilva_IF_Ex12_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        char conceito = 'B';

        switch (conceito) {
            case 'A':
                System.out.println("Conceito A: Excelente.");
                break;
            case 'B':
                System.out.println("Conceito B: Bom.");
                break;
            case 'C':
                System.out.println("Conceito C: Regular.");
                break;
            case 'D':
                System.out.println("Conceito D: Insuficiente.");
                break;
            default:
                System.out.println("Conceito inválido.");
        }
    }
}

// ==================== Exercício 13 ====================
class SNFSilva_IF_Ex13_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        int contador = 1; // 1) inicialização

        while (contador <= 10) { // 2) condição: <= para incluir o 10
            System.out.println(contador);
            contador++; // 3) atualização: soma 1 a cada volta
        }
    }
}

// ==================== Exercício 14 ====================
class SNFSilva_IF_Ex14_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        int numero = 2; // começa no primeiro par

        while (numero <= 20) {
            System.out.println(numero);
            numero += 2; // pula de 2 em 2, então só passam os pares
        }
    }
}

// ==================== Exercício 15 ====================
class SNFSilva_IF_Ex15_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        int contador = 10; // começa no maior valor

        while (contador >= 1) { // enquanto for maior ou igual a 1
            System.out.println(contador);
            contador--; // diminui 1 a cada volta
        }

        System.out.println("Fim da contagem!");
    }
}

// ==================== Exercício 16 ====================
class SNFSilva_IF_Ex16_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        int numero = 1;
        int soma = 0; // acumulador: começa em 0 para não alterar a soma

        while (numero <= 100) {
            soma = soma + numero; // acumula o valor atual
            numero++;
        }

        System.out.println("A soma de 1 a 100 é: " + soma);
    }
}

// ==================== Exercício 17 ====================
class SNFSilva_IF_Ex17_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite um número para ver a tabuada: ");
        int numero = leitor.nextInt();

        int multiplicador = 1;

        while (multiplicador <= 10) {
            System.out.println(numero + " x " + multiplicador + " = " + (numero * multiplicador));
            multiplicador++;
        }

        leitor.close();
    }
}

// ==================== Exercício 18 ====================
class SNFSilva_IF_Ex18_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        String senhaCorreta = "java123";
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite a senha: ");
        String senhaDigitada = leitor.nextLine(); // primeira leitura, antes do laço

        // ! inverte o resultado: o laço roda enquanto a senha NÃO for igual
        while (!senhaDigitada.equals(senhaCorreta)) {
            System.out.println("Senha incorreta. Tente novamente.");
            System.out.print("Digite a senha: ");
            senhaDigitada = leitor.nextLine(); // atualização: lê de novo
        }

        System.out.println("Acesso liberado!");
        leitor.close();
    }
}

// ==================== Exercício 19 ====================
class SNFSilva_IF_Ex19_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        int contador = 1;

        do {
            System.out.println(contador);
            contador++;
        } while (contador <= 10); // testa só depois de imprimir
    }
}

// ==================== Exercício 20 ====================
class SNFSilva_IF_Ex20_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        int numero = 1; // primeiro ímpar

        do {
            System.out.println(numero);
            numero += 2; // de 2 em 2: 1, 3, 5, ...
        } while (numero <= 19);
    }
}

// ==================== Exercício 21 ====================
class SNFSilva_IF_Ex21_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        int contador = 5;

        do {
            System.out.println(contador);
            contador--;
        } while (contador >= 1);

        System.out.println("Fim da contagem!");
    }
}

// ==================== Exercício 22 ====================
class SNFSilva_IF_Ex22_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite um número para ver a tabuada: ");
        int numero = leitor.nextInt();

        int multiplicador = 1;

        do {
            System.out.println(numero + " x " + multiplicador + " = " + (numero * multiplicador));
            multiplicador++;
        } while (multiplicador <= 10);

        leitor.close();
    }
}

// ==================== Exercício 23 ====================
class SNFSilva_IF_Ex23_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        Scanner leitor = new Scanner(System.in);
        int opcao; // declarada FORA do laço para a condição final enxergá-la

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Consultar");
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = leitor.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Você escolheu: CADASTRAR.");
                    break;
                case 2:
                    System.out.println("Você escolheu: CONSULTAR.");
                    break;
                case 3:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 3); // repete até digitar 3

        leitor.close();
    }
}

// ==================== Exercício 24 ====================
class SNFSilva_IF_Ex24_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        Scanner leitor = new Scanner(System.in);
        int numero;

        do {
            System.out.print("Digite um número positivo: ");
            numero = leitor.nextInt();

            if (numero <= 0) { // zero também não é positivo
                System.out.println("Valor inválido! O número deve ser maior que zero.");
            }
        } while (numero <= 0); // repete enquanto for inválido

        System.out.println("Número válido digitado: " + numero);
        leitor.close();
    }
}

// ==================== Exercício 25 ====================
class SNFSilva_IF_Ex25_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        // inicialização; condição; atualização, tudo na mesma linha
        for (int i = 1; i <= 100; i++) {
            System.out.println(i);
        }
    }
}

// ==================== Exercício 26 ====================
class SNFSilva_IF_Ex26_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        // começa no 1 e soma 2 a cada volta: 1, 3, 5, ... 49
        for (int i = 1; i <= 50; i += 2) {
            System.out.println(i);
        }
    }
}

// ==================== Exercício 27 ====================
class SNFSilva_IF_Ex27_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        // começa em 20, diminui 1 por volta, e vai até 0 (>= 0 inclui o zero)
        for (int i = 20; i >= 0; i--) {
            System.out.println(i);
        }

        System.out.println("Fim da contagem!");
    }
}

// ==================== Exercício 28 ====================
class SNFSilva_IF_Ex28_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite um número para ver a tabuada: ");
        int numero = leitor.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }

        leitor.close();
    }
}

// ==================== Exercício 29 ====================
class SNFSilva_IF_Ex29_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite um número inteiro não negativo: ");
        int numero = leitor.nextInt();

        if (numero < 0) {
            // fatorial não existe para números negativos
            System.out.println("Erro: o fatorial não é definido para números negativos.");
        } else {
            long fatorial = 1; // começa em 1 (elemento neutro da multiplicação)

            for (int i = 2; i <= numero; i++) {
                fatorial = fatorial * i; // acumula o produto
            }

            System.out.println(numero + "! = " + fatorial);
        }

        leitor.close();
    }
}

// ==================== Exercício 30 ====================
class SNFSilva_IF_Ex30_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        int soma = 0; // acumulador

        // começa no primeiro par (2) e pula de 2 em 2
        for (int i = 2; i <= 100; i += 2) {
            soma += i; // o mesmo que soma = soma + i
        }

        System.out.println("A soma dos pares de 1 a 100 é: " + soma);
    }
}

// ==================== Exercício 31 ====================
class SNFSilva_IF_Ex31_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        int[] numeros = {10, 20, 30, 40, 50}; // declara e inicializa de uma vez

        // numeros.length = 5, então i vai de 0 a 4
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Posição " + i + ": " + numeros[i]);
        }
    }
}

// ==================== Exercício 32 ====================
class SNFSilva_IF_Ex32_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        String[] nomes = {"Ana", "Bruno", "Carla", "Daniel", "Eduarda"};

        for (int i = 0; i < nomes.length; i++) {
            System.out.println("Nome " + (i + 1) + ": " + nomes[i]);
        }
    }
}

// ==================== Exercício 33 ====================
class SNFSilva_IF_Ex33_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        double[] notas = {8.5, 7.0, 6.5, 9.0, 5.5, 8.0};
        double soma = 0; // acumulador

        for (int i = 0; i < notas.length; i++) {
            soma += notas[i];
        }

        // média = soma dividida pela quantidade de notas
        double media = soma / notas.length;

        System.out.println("Soma das notas: " + soma);
        System.out.printf("Média: %.2f%n", media);
    }
}

// ==================== Exercício 34 ====================
class SNFSilva_IF_Ex34_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        int[] numeros = {23, 7, 56, 12, 41, 89, 3};

        int maior = numeros[0]; // supõe que o primeiro é o maior

        // começa em 1, pois a posição 0 já foi usada como ponto de partida
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > maior) {
                maior = numeros[i]; // achou um maior, atualiza
            }
        }

        System.out.println("O maior elemento é: " + maior);
    }
}

// ==================== Exercício 35 ====================
class SNFSilva_IF_Ex35_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        int[] numeros = {12, 7, 8, 21, 4, 15, 30, 9, 16, 5};
        int quantidadePares = 0; // contador

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) { // mesma lógica do Exercício 4
                quantidadePares++;
            }
        }

        System.out.println("Quantidade de números pares: " + quantidadePares);
    }
}

// ==================== Exercício 36 ====================
class SNFSilva_IF_Ex36_0026967 {
    public static void main(String[] args) {
        System.out.println("ALUNO: Sergio Neto Ferreira da Silva - RA: 0026967");

        int[] numeros = {10, 20, 30, 40, 50};

        System.out.println("Array original:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Posição " + i + ": " + numeros[i]);
        }

        // altera o terceiro elemento (índice 2, pois começa em 0)
        numeros[2] = 99;

        System.out.println("\nArray atualizado:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Posição " + i + ": " + numeros[i]);
        }
    }
}
