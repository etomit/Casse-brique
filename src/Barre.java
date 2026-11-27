import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.KeyEvent;

public class Barre extends Sprite {
    private static final int VITESSE = 10;

    public Barre(int x, int y, int largeur, int hauteur) {
        super(x, y, largeur, hauteur);
    }

    public void gererDeplacement(int keyCode) {
        if (keyCode == KeyEvent.VK_LEFT && x - VITESSE >= 0) {
            x -= VITESSE;
        } else if (keyCode == KeyEvent.VK_RIGHT && x + VITESSE <= CasseBriqueJeu.LARGEUR - width) {
            x += VITESSE;
        }
    }

    @Override
    public void paint(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillRect(x, y, width, height);
    }
}
