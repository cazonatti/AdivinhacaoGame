

import javax.swing.JOptionPane;
import java.util.Random;

public class AdivinhacaoGame {

    public static void main(String[] args) {
        Random gerador = new Random();
        int NumeroSecreto = gerador.nextInt(10) + 1;
        int palpite = 0;
        JOptionPane.showMessageDialog(null, "Seja bem-vindo ao jogo, agora tente adivinhar o numero");

        while (palpite != NumeroSecreto) {

            String entrada = JOptionPane.showInputDialog("Digite seu palpite");
            palpite = Integer.parseInt(entrada);
            if (palpite < NumeroSecreto) {
                JOptionPane.showMessageDialog(null, "QUAASEE, TENTE NOVAMENTE!");

            } else if (palpite > NumeroSecreto) {
                JOptionPane.showMessageDialog(null, "Vou te ajudar, tente um numero mais baixo");
//fazer um commit pra resolver esse bug de ficar indo p outro user
            } else {
                JOptionPane.showMessageDialog(null, "PARABENS! VC ACERTOU");

            }
        }
    }
}
