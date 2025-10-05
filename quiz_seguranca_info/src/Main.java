import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Cabeçalho do quiz
        System.out.println("=====================================");
        System.out.println("Centro Unversitário Alfredo Nasser");
        System.out.println("Disciplina: Algoritmos e Programação II");
        System.out.println("Discente: Manuelle de Oliveira");
        System.out.println("Olá, seja bem-vindo ao Quiz sobre Segurança da Informação! Escolha as respostas com atenção.");
        System.out.println("Digite o número da questão (1 a 15) ou 0 para sair.");
        System.out.println("=====================================");
        System.out.println();

        List<Questao> listaQuestoes = new ArrayList<>();

        Questao q1 = new Questao();
        q1.pergunta = "O que é criptografia?";
        q1.opcaoA = "A) Um tipo de vírus";
        q1.opcaoB = "B) Um jeito de proteger dados";
        q1.opcaoC = "C) Um programa antivírus";
        q1.opcaoD = "D) Um ataque hacker";
        q1.opcaoE = "E) Um tipo de rede";
        q1.correta = "B";
        listaQuestoes.add(q1);

        Questao q2 = new Questao();
        q2.pergunta = "Qual é um exemplo de ataque de engenharia social?";
        q2.opcaoA = "A) Vírus";
        q2.opcaoB = "B) Backup";
        q2.opcaoC = "C) Firewall";
        q2.opcaoD = "D) Criptografia";
        q2.opcaoE = "E) Phishing";
        q2.correta = "E";
        listaQuestoes.add(q2);

        Questao q3 = new Questao();
        q3.pergunta = "O que faz um firewall?";
        q3.opcaoA = "A) Aumenta a velocidade da internet";
        q3.opcaoB = "B) Faz backups";
        q3.opcaoC = "C) Cria senhas";
        q3.opcaoD = "D) Bloqueia acessos não autorizados";
        q3.opcaoE = "E) Instala programas";
        q3.correta = "D";
        listaQuestoes.add(q3);

        Questao q4 = new Questao();
        q4.pergunta = "O que significa HTTPS?";
        q4.opcaoA = "A) Protocolo de Transferência Segura";
        q4.opcaoB = "B) Sistema de Texto Rápido";
        q4.opcaoC = "C) Protocolo de Rede Simples";
        q4.opcaoD = "D) Hipertexto Padrão";
        q4.opcaoE = "E) Sistema de Segurança";
        q4.correta = "A";
        listaQuestoes.add(q4);

        Questao q5 = new Questao();
        q5.pergunta = "O que é uma senha forte?";
        q5.opcaoA = "A) Uma senha com seu nome";
        q5.opcaoB = "B) Uma senha que contém letras, números e símbolos misturados";
        q5.opcaoC = "C) Uma senha com 1234";
        q5.opcaoD = "D) Sua data de nascimento";
        q5.opcaoE = "E) Uma palavra simples";
        q5.correta = "B";
        listaQuestoes.add(q5);

        Questao q6 = new Questao();
        q6.pergunta = "Qual é o risco de usar Wi-Fi público?";
        q6.opcaoA = "A) Roubo de dados";
        q6.opcaoB = "B) Internet lenta";
        q6.opcaoC = "C) Bateria fraca";
        q6.opcaoD = "D) Falta de sinal";
        q6.opcaoE = "E) Custo alto";
        q6.correta = "A";
        listaQuestoes.add(q6);

        Questao q7 = new Questao();
        q7.pergunta = "Para que serve um antivírus?";
        q7.opcaoA = "A) Criar senhas";
        q7.opcaoB = "B) Fazer backups";
        q7.opcaoC = "C) Aumentar a velocidade";
        q7.opcaoD = "D) Remover malwares";
        q7.opcaoE = "E) Bloquear redes";
        q7.correta = "D";
        listaQuestoes.add(q7);

        Questao q8 = new Questao();
        q8.pergunta = "O que é autenticação de dois fatores?";
        q8.opcaoA = "A) Usar duas senhas";
        q8.opcaoB = "B) Dois antivírus";
        q8.opcaoC = "C) Utilizar dois metódos para validação, como senha e um código no celular";
        q8.opcaoD = "D) Dois firewalls";
        q8.opcaoE = "E) Dois backups";
        q8.correta = "C";
        listaQuestoes.add(q8);

        Questao q9 = new Questao();
        q9.pergunta = "Qual é um exemplo de malware?";
        q9.opcaoA = "A) Navegador";
        q9.opcaoB = "B) Editor de texto";
        q9.opcaoC = "C) Cavalo de Troia";
        q9.opcaoD = "D) Antivírus";
        q9.opcaoE = "E) Sistema operacional";
        q9.correta = "C";
        listaQuestoes.add(q9);

        Questao q10 = new Questao();
        q10.pergunta = "O que é um certificado digital?";
        q10.opcaoA = "A) Um documento que prova identidade online";
        q10.opcaoB = "B) Um tipo de vírus";
        q10.opcaoC = "C) Um programa de backup";
        q10.opcaoD = "D) Um ataque hacker";
        q10.opcaoE = "E) Um tipo de rede";
        q10.correta = "A";
        listaQuestoes.add(q10);

        Questao q11 = new Questao();
        q11.pergunta = "Para que serve uma VPN?";
        q11.opcaoA = "A) Aumentar a velocidade da internet";
        q11.opcaoB = "B) Criar conexão segura em redes públicas";
        q11.opcaoC = "C) Bloquear sites";
        q11.opcaoD = "D) Fazer backups";
        q11.opcaoE = "E) Criar malwares";
        q11.correta = "B";
        listaQuestoes.add(q11);

        Questao q12 = new Questao();
        q12.pergunta = "Qual é uma boa prática para backups?";
        q12.opcaoA = "A) Guardar tudo no mesmo lugar";
        q12.opcaoB = "B) Fazer backups em locais diferentes";
        q12.opcaoC = "C) Nunca fazer backups";
        q12.opcaoD = "D) Compartilhar backups online";
        q12.opcaoE = "E) Usar senhas fracas";
        q12.correta = "B";
        listaQuestoes.add(q12);

        Questao q13 = new Questao();
        q13.pergunta = "Qual característica da Segurança da Informação envolve agir rapidamente após um ataque?";
        q13.opcaoA = "A) Prevenção";
        q13.opcaoB = "B) Detecção";
        q13.opcaoC = "C) Resposta";
        q13.opcaoD = "D) Recuperação";
        q13.opcaoE = "E) Planejamento";
        q13.correta = "C";
        listaQuestoes.add(q13);

        Questao q14 = new Questao();
        q14.pergunta = "Qual é o objetivo principal da confidencialidade na Segurança da Informação?";
        q14.opcaoA = "A) Garantir que os dados estejam sempre disponíveis";
        q14.opcaoB = "B) Criar backups automáticos";
        q14.opcaoC = "C) Garantir que os dados sejam alterados rapidamente";
        q14.opcaoD = "D) Aumentar a velocidade dos sistemas";
        q14.opcaoE = "E) Proteger os dados contra acesso não autorizado";
        q14.correta = "E";
        listaQuestoes.add(q14);

        Questao q15 = new Questao();
        q15.pergunta = "O que a integridade na Segurança da Informação busca proteger?";
        q15.opcaoA = "A) O acesso irrestrito aos dados";
        q15.opcaoB = "B) A alteração não autorizada dos dados";
        q15.opcaoC = "C) A interrupção intencional do sistema";
        q15.opcaoD = "D) A velocidade de conexão à rede";
        q15.opcaoE = "E) A instalação de novos softwares";
        q15.correta = "B";
        listaQuestoes.add(q15);

        // Scanner para escolha do usuário
        Scanner scanner = new Scanner(System.in);
        int escolha;
        int acertos = 0;
        int totalRespondidas = 0;

        // Loop para escolher questões
        do {
            System.out.println("\nEscolha uma questão (1 a 15) ou 0 para sair: ");
            while (!scanner.hasNextInt()) {
                System.out.println("Digite um número válido! (0 a 15)");
                scanner.next(); // Limpa entrada inválida
            }
            escolha = scanner.nextInt();

            if (escolha == 0) {
                break; // Sai do loop se escolher 0
            } else if (escolha >= 1 && escolha <= 15) {
                // Ajusta o índice (lista começa em 0)
                int indice = escolha - 1;
                if (indice < listaQuestoes.size()) {
                    Questao questao = listaQuestoes.get(indice);
                    questao.escrevaQuestao(); // Mostra a questão escolhida
                    String resposta = questao.leiaResposta(); // Pega a resposta
                    if (questao.isCorreta(resposta)) {
                        acertos++;
                    }
                    totalRespondidas++;
                } else {
                    System.out.println("Questão inválida! Escolha entre 1 e 15.");
                }
            } else {
                System.out.println("Opção inválida! Escolha entre 0 e 15.");
            }
        } while (true);

        // Mostrar resultado
        if (totalRespondidas > 0) {
            double porcentagem = (acertos * 100.0) / totalRespondidas;
            System.out.println("\n=== Resultado ===");
            System.out.println("Você acertou: " + acertos + " de " + totalRespondidas);
            System.out.println("Porcentagem: " + String.format("%.2f", porcentagem) + "%");
        } else {
            System.out.println("\nNenhuma questão foi respondida!");
        }

        scanner.close(); // Fecha o Scanner
    }
}