import java.awt.Color;
import java.awt.Graphics;

public class Balle extends Sprite {
    private static final double VITESSE = 5;

    private double angle = Math.toRadians(45); // angle initial : vers le bas à droite

    public Balle(int x, int y, int largeur, int hauteur) {
        super(x, y, largeur, hauteur);
    }

    /** Avance d'un pas et rebondit sur les bords gauche, droit et haut. */
    public void deplacer() {
        x += (int) (VITESSE * Math.cos(angle));
        y += (int) (VITESSE * Math.sin(angle));

        if (x <= 0 || x >= CasseBriqueJeu.LARGEUR - width) {
            angle = Math.PI - angle;
        }
        if (y <= 0) {
            angle = -angle;
        }
    }

    public void inverserAngle() {
        angle = -angle;
    }

    public boolean descend() {
        return Math.sin(angle) > 0;
    }

    @Override
    public void paint(Graphics g) {
        g.setColor(Color.BLUE);
        g.fillOval(x, y, width, height);
    }
}
