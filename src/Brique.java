import java.awt.Color;
import java.awt.Graphics;

public class Brique extends Sprite {
    /** Couleur selon la dureté restante (index = dureté). */
    private static final Color[] COULEURS = {
            Color.GREEN, Color.GREEN, Color.CYAN, Color.BLUE, new Color(0, 0, 128)
    };

    private int durete;

    public Brique(int x, int y, int largeur, int hauteur, int durete) {
        super(x, y, largeur, hauteur);
        this.durete = durete;
    }

    /** Encaisse un coup ; renvoie vrai si la brique est détruite. */
    public boolean toucher() {
        return --durete <= 0;
    }

    @Override
    public void paint(Graphics g) {
        g.setColor(COULEURS[Math.min(durete, COULEURS.length - 1)]);
        g.fillRect(x, y, width, height);
    }
}
