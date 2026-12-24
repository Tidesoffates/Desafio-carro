import java.util.Scanner;

public class novoCarro {
    public static void main(String[] args) {

        var scanner = new Scanner(System.in);
        System.out.println("Bora fazer um teste Drive");
        var carro = new Carro();
        var comando = 0;

        while (comando != 9) { // Continua o loop até o usuário digitar 9

            System.out.println("Digite a ação que você quer realizar");
            System.out.println(
                    " 1 - Ligar o Veiculo. \n 2 - Desligar o Veiculo \n 3 - Acelerar \n 4 - Diminiuir a Velocidade \n 5 - Virar a Esquerda/Direita \n 6 - Verificar a Velocidade \n 7 - Trocar a Marcha \n 9 - Se atirar fora do carro");
            comando = scanner.nextInt();

            switch (comando) {
                case 1: { // Girando a chave para ligar o carro
                    System.out.println("Girar a chave? S/N");
                    var girar = scanner.next();// scanner.next sem o Line para que o programa ignore o enter do ultimo scanner.nextInt
                    if ("S".equalsIgnoreCase(girar)) {// verifica se o usuário digitou o "S" e ignora se é maiusculo ou minusculo

                        carro.ignicao(true);
                        System.out.println("Ligando o carro...");
                    } else if ("N".equalsIgnoreCase(girar)) { // verifica se o usuário digitou o "N" e ignora se é maiusculo ou minusculo
                        System.out.println("Nada acontece...");
                    } else {
                        System.out.println("você digitou uma opção invalida, nada será realizado!");
                    }
                    break;
                }
                case 2: {
                    carro.ignicao(false);
                    if (carro.estaLigado() == false) {
                        System.out.println("Carro desligado");
                    }
                    break;
                }
                case 3: {
                    System.out.println("Quantos km/h você quer aumentar? ");
                    var kilometros = scanner.nextInt();
                    var contador = 0; // Aumento acumulativo de velocidade

                    // loop para realizar o acrescimo de velocidade de acordo com o numero escolhido.
                    while (contador < kilometros) {

                        // variavel velocidadeAntes recebe o valor que esta localizado em Velocidade dentro da classe Carro
                        var velocidadeAntes = carro.getVelocidade();
                        carro.acelerar();
                        if (carro.getVelocidade() == velocidadeAntes) {
                            break;
                        }
                        // soma 1 contador até se igualar a velocidade solicitada em kilometros.
                        contador += 1;
                        // acompanhar o acrescimoo da velocidade
                        System.out.println("Sua velocidade atual é de " + carro.getVelocidade() + "km/h");
                    }
                    break;
                }
                case 4: {
                    System.out.println("Quantos km/h você quer reduzir?");
                    var kilometros = scanner.nextInt();
                    var contador = 0;

                    // loop para realizar o decréscimo de velocidade de acordo com o numero escolhido.
                    while (contador < kilometros) {

                        // variavel velocidadeAntes recebe o valor que esta localizado em Velocidade dentro da classe Carro
                        var velocidadeAntes = carro.getVelocidade();
                        carro.desacelerar();
                        if (carro.getVelocidade() == velocidadeAntes) {
                            break;
                        }
                        // soma 1 ao contador a cada redução feita
                        contador += 1;
                        // acompanhar o decréscimo da velocidade
                        System.out.println("Sua velocidade atual é de " + carro.getVelocidade() + "km/h");
                    }
                    break;
                }
                case 5: {
                    System.out.println("Você deseja virar para esquerda ou direita?");
                    var Virar = scanner.next(); // recebe a String virar
                    if ("Esquerda".equalsIgnoreCase(Virar)) { // Aceita "Esquerda" com letra maiuscula ou minuscula de acordo com o que for digitado na variavel "virar"
                        carro.Virar("Esquerda");// Envia o resultado da variavel virar para a Classe Carro e metodo "Virar"
                    } else if ("Direita".equalsIgnoreCase(Virar)) { // Aceita "Direita" com letra maiuscula ou minuscula de acordo com o que for digitado na variavel "virar"
                        carro.Virar("Direita");// Envia o resultado da variavel virar para a Classe Carro e metodo "Virar"
                    } else {
                        System.out.println("Opção Invalida");
                    }
                    break;
                }
                case 6: {
                    System.out.println("Sua velocidade atual é de " + carro.getVelocidade() + "km/h");
                    break;
                }
                case 7: {
                    System.out.println(
                            " 0 - Marcha 0 (Neutro) \n 1 - Primeira Marcha \n 2 - Segunda Marcha \n 3 - Terceira Marcha \n 4 - Quarta Marcha \n 5 - Quinta Marcha \n 6 - Sexta Marcha");
                    var marchaAtual = scanner.nextInt();
                    carro.marcha(marchaAtual);
                    break;
                }

                case 9: {
                    if (carro.getVelocidade() > 0) {
                        System.out.println("ADEUS MUNDO CRUEL");
                    } else {
                        System.out.println("Cansei de dirigir");
                    }
                    break;
                }
                default:
                    System.out.println("Opção Invalida");
            }
        }
    }
}