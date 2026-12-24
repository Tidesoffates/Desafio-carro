public class Carro {
    private boolean ignicao;
    private int marcha;
    private int velocidade;

    public int getVelocidade() {
        return this.velocidade;// Retorna o valor que esta gravado dentro da private int velocidade - Para consulta
    }

    public void desacelerar() {
        if (ignicao == false) {
            System.out.println("O carro está desligado");
        } else if (marcha == 0) {
            System.out.println("Não é possivel desacelerar no Neutro");
        } else if (velocidade <= (this.marcha - 1) * 20) { // reduz o valor da marcha e multiplica por 20 para chegar ao valor do piso da marcha
            System.out.println("Velocidade minima da marcha atingida, troque de Marcha!");
        } else {
            velocidade -= 1;
        }
    }

    public void acelerar() {
        if (ignicao == false) {
            System.out.println("O carro está desligado");
        } else if (marcha == 0) {
            System.out.println("Não é possivel acelerar no Neutro");
        } else if (this.marcha == 6 && velocidade == 120) { // Retira a mensagem para trocar de marcha quando o veiculo atinge os 120km/h e a marcha maxima
            System.out.println("Veiculo na velocidade maxima!");
        } else if (velocidade >= 0 && velocidade == this.marcha * 20) {// multiplica a marcha por 20 para chegar ao valor considerado o teto da marcha atual e parar de incrementar km/s
            System.out.println("Velocidade Maxima da marcha atingida, troque de Marcha!");
        } else {
            velocidade += 1;
        }
    }

    public boolean estaLigado() {// nenhuma informação entreparenteses porque o metodo só vai realizar uma consulta
        return this.ignicao;
    }

    public void ignicao(boolean girar) {
        if (girar == true) {
            this.ignicao = true;
        } else if (marcha == 0 && velocidade == 0) {
            this.ignicao = false;
        } else {
            System.out.println("Não é possivel desligar o carro em movimento!");
        }
    }

    public void marcha(int marcha) {
        if (this.ignicao == false) {
            System.out.println("O carro esta desligado.");
        } else if (marcha == 0 && this.velocidade == 0) { // Se a marcha for 0 e a velocidade for 0
            this.marcha = marcha; // Marcha digitada é atribuida na private int marcha
            System.out.println("Carro esta no Neutro");
        } else if (marcha == 1 && this.velocidade >= 0 && this.velocidade <= 20) {// se a marcha for 1 e velocidade for maior ou igual a 0 e menor ou igual a 20
            this.marcha = marcha;
            System.out.println("Carro engatou a primeira marcha");
        } else if (marcha == 2 && this.velocidade >= 20 && this.velocidade <= 40) { // se a marcha for 2 e velocidade for maior ou igual a 20 e menor ou igual a 40
            this.marcha = marcha;
            System.out.println("Carro engatou a segunda marcha");
        } else if (marcha == 3 && this.velocidade >= 40 && this.velocidade <= 60) {// se a marcha for 3 e velocidade for maior ou igual a 40 e menor ou igual a 60
            this.marcha = marcha;
            System.out.println("Carro engatou a terceira marcha");
        } else if (marcha == 4 && this.velocidade >= 60 && this.velocidade <= 80) {// se a marcha for 4 e velocidade for maior ou igual a 60 e menor ou igual a 80
            this.marcha = marcha;
            System.out.println("Carro engatou a quarta marcha");
        } else if (marcha == 5 && this.velocidade >= 80 && this.velocidade <= 100) {// se a marcha for 5 e velocidade for maior ou igual a 80 e menor ou igual a 100
            this.marcha = marcha;
            System.out.println("Carro engatou a quinta marcha");
        } else if (marcha == 6 && this.velocidade >= 100 && this.velocidade <= 120) {// se a marcha for 6 e velocidade for maior ou igual a 100 e menor ou igual a 120
            this.marcha = marcha;
            System.out.println("Carro engatou a sexta marcha");
        } else {
            System.out.println("Marcha inexistente ou velocidade inadequada para essa marcha");
        }
    }

    public void Virar(String direcao) {
        if (this.ignicao == false) {
            System.out.println("Carro esta desligado");
        } else if (this.velocidade < 1 || this.velocidade > 40) { // Requisito de velocidade para conseguir manobrar
            System.out.println("Só é possivel virar o veiculo com a velocidade entre 1km/h e 40km/h");
        } else {
            System.out.println("Virando para a " + direcao);
        }
    }
}