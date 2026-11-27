import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public class CasseBriqueJeu extends JFrame {
    /** Dimensions de la zone de jeu (intérieur de la fenêtre). */
    public static final int LARGEUR = 500;
    public static final int HAUTEUR = 500;
    private static final int DELAI_MS = 10; // ~100 images/s

    private final Balle balle = new Balle(250, 400, 20, 20);
    private final Barre barre = new Barre(200, 450, 100, 20);
    private final List<Brique> briques = new ArrayList<>();
    private final JPanel panel;
    private final Timer boucle;
    private boolean victoire = false;

    public CasseBriqueJeu() {
        initialiserBriques();

        panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                balle.paint(g);
                barre.paint(g);
                for (Brique brique : briques) {
                    brique.paint(g);
                }
                if (victoire) {
                    g.setColor(Color.BLACK);
                    g.drawString("Victoire!", 220, 250);
                }
            }
        };
        panel.setPreferredSize(new Dimension(LARGEUR, HAUTEUR));
        panel.setFocusable(true);
        panel.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                barre.gererDeplacement(e.getKeyCode());
            }
        });

        setTitle("Casse-Briques");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        add(panel);
        pack();
        setLocationRelativeTo(null);

        // Le Timer Swing s'exécute sur le thread graphique : pas d'accès concurrent
        // à la liste des briques entre la logique du jeu et l'affichage.
        boucle = new Timer(DELAI_MS, e -> tick());
    }

    private void tick() {
        balle.deplacer();
        gestionCollisionBarre();
        gestionCollisionBrique();
        gestionBalleHorsLimite();
        if (briques.isEmpty()) {
            victoire = true;
            boucle.stop();
        }
        panel.repaint();
    }

    private void initialiserBriques() {
        int nombreDeBriques = 10;
        int nombreDeLignes = 4;
        int espaceEntreBriques = 5;
        int espaceEntreLignes = 10;
        int largeurBrique = (LARGEUR - (nombreDeBriques - 1) * espaceEntreBriques) / nombreDeBriques;
        int hauteurBrique = 15;

        // Ligne du bas la plus dure (4 coups), ligne du haut la plus fragile (1 coup)
        for (int j = 0; j < nombreDeLignes; j++) {
            int yBrique = (nombreDeLignes - j) * (hauteurBrique + espaceEntreBriques + espaceEntreLignes);
            for (int i = 0; i < nombreDeBriques; i++) {
                int xBrique = i * (largeurBrique + espaceEntreBriques);
                briques.add(new Brique(xBrique, yBrique, largeurBrique, hauteurBrique, nombreDeLignes - j));
            }
        }
    }

    private void gestionCollisionBarre() {
        // Ne rebondir que si la balle descend, sinon elle reste « collée » dans la barre
        if (balle.descend() && balle.collision(barre)) {
            balle.inverserAngle();
        }
    }

    private void gestionCollisionBrique() {
        boolean touche = false;
        Iterator<Brique> it = briques.iterator();
        while (it.hasNext()) {
            Brique brique = it.next();
            if (balle.collision(brique)) {
                touche = true;
                if (brique.toucher()) {
                    it.remove();
                }
            }
        }
        // Un seul rebond même si deux briques sont touchées en même temps
        if (touche) {
            balle.inverserAngle();
        }
    }

    private void gestionBalleHorsLimite() {
        if (balle.getY() >= HAUTEUR) {
            // Balle perdue : la replacer au-dessus de la barre
            balle.setX(barre.getX() + barre.getWidth() / 2 - balle.getWidth() / 2);
            balle.setY(barre.getY() - balle.getHeight());
        }
    }

    public void demarrer() {
        setVisible(true);
        boucle.start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CasseBriqueJeu().demarrer());
    }
}
