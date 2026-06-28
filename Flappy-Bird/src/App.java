import javax.swing.*;

public class App {
    public static void main(String[] args) throws Exception {
        
        // int LarguraBorda = 360;
        // int AlturaBorda = 640;

        JFrame janela = new JFrame("Flappy Bird");
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setResizable(false);

        FlappyBird flappybird = new FlappyBird();
        janela.add(flappybird);
        janela.pack();

        janela.setLocationRelativeTo(null);
        janela.setVisible(true);

        // janela.setVisible(true);
        // janela.setSize(LarguraBorda, AlturaBorda);
        // janela.setLocationRelativeTo(null);
        
        // FlappyBird flappybird = new FlappyBird();
        // janela.add(flappybird);
        // janela.pack();
        // janela.setVisible(true);

    }
}
