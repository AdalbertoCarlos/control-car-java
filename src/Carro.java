public class Carro {

    // Constantes
    private static final int VELOCIDADE_MAXIMA = 120;
    private static final int LIMITE_VELOCIDADE_CURVA = 40;
    private static final int LIMITE_MARCHA = 6;
    private static final int INTERVALO_MARCHA = 20;

    // Atributos
    private boolean ligado = false;
    private int velocidade = 0;
    private int marcha = 0;

    public void ligar() {

        if (!ligado) {
            ligado = true;
            System.out.println("Veículo ligado com sucesso.");
        } else {
            System.out.println("O veículo já se encontra ligado.");
        }
    }

    public void desligar() {

        if (ligado && marcha == 0 && velocidade == 0) {
            ligado = false;
            System.out.println("Veículo desligado com sucesso.");

        } else if (!ligado) {
            System.out.println("O veículo já se encontra desligado.");

        } else if (velocidade > 0) {
            System.out.println("Pare o veículo antes de desligá-lo.");

        } else if (marcha > 0) {
            System.out.println("Coloque o veículo em ponto morto antes de desligá-lo.");
        }
    }

    public void acelerar() {

        int limiteVelocidade = marcha * INTERVALO_MARCHA;

        if (ligado) {

            if (marcha == 0) {
                System.out.println("Engate uma marcha antes de acelerar.");

            } else if (velocidade >= VELOCIDADE_MAXIMA) {
                System.out.println("Velocidade máxima atingida.");

            } else if (velocidade >= limiteVelocidade) {
                System.out.println("Limite da marcha atingido. Engate a próxima marcha.");

            } else {
                velocidade++;
                verificarVelocidade();
            }

        } else {
            System.out.println("Ligue o veículo antes de acelerar.");
        }
    }

    public void desacelerar() {

        int limiteVelocidade = (marcha - 1) * INTERVALO_MARCHA;

        if (ligado) {

            if (velocidade <= 0) {
                System.out.println("O veículo já está parado.");

            } else if (velocidade <= limiteVelocidade) {
                System.out.println("Reduza a marcha antes de desacelerar.");

            } else {
                velocidade--;
                verificarVelocidade();
            }

        } else {
            System.out.println("Ligue o veículo antes de desacelerar.");
        }
    }

    public void trocarMarcha(int novaMarcha) {

        if (ligado) {

            if (novaMarcha >= 0 && novaMarcha <= LIMITE_MARCHA) {

                int diferencaMarcha = novaMarcha - marcha;

                if (diferencaMarcha == 1 &&
                        velocidade == marcha * INTERVALO_MARCHA) {

                    marcha++;
                    System.out.println("Marcha alterada para: " + marcha);

                } else if (diferencaMarcha == -1 &&
                        velocidade == novaMarcha * INTERVALO_MARCHA) {

                    marcha--;
                    System.out.println("Marcha alterada para: " + marcha);

                } else if (diferencaMarcha == 0) {
                    System.out.println("O veículo já está nessa marcha.");

                } else if (diferencaMarcha > 1 || diferencaMarcha < -1) {
                    System.out.println("Não é permitido pular marchas.");

                } else if (diferencaMarcha == 1) {
                    System.out.println("Aumente a velocidade antes de trocar a marcha.");

                } else if (diferencaMarcha == -1) {
                    System.out.println("Reduza a velocidade antes de trocar a marcha.");
                }

            } else {
                System.out.println("Selecione uma marcha entre 0 e " + LIMITE_MARCHA + ".");
            }

        } else {
            System.out.println("Ligue o veículo antes de trocar a marcha.");
        }
    }

    public void verificarVelocidade() {

        if (ligado) {
            System.out.printf("Velocidade: %d km/h%nMarcha: %d%n",
                    velocidade, marcha);

        } else {
            System.out.println("O veículo está desligado.");
        }
    }

    public void virarDireita() {
        virarCarro("direita");
    }

    public void virarEsquerda() {
        virarCarro("esquerda");
    }

    private void virarCarro(String lado) {

        if (ligado && velocidade >= 1 &&
                velocidade <= LIMITE_VELOCIDADE_CURVA) {

            System.out.println("Virando à " + lado + ".");

        } else if (!ligado) {
            System.out.println("Ligue o veículo antes de virar.");

        } else if (velocidade == 0) {
            System.out.println("O veículo precisa estar em movimento.");

        } else if (velocidade > LIMITE_VELOCIDADE_CURVA) {
            System.out.println("Reduza a velocidade para virar.");
        }
    }
}