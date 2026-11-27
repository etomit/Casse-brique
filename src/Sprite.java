import java.awt.Graphics;

/** Élément rectangulaire affichable (balle, barre, brique). */
public abstract class Sprite {
    protected int x, y;
    protected final int width, height;

    protected Sprite(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public abstract void paint(Graphics g);

    /** Vrai si les deux rectangles se touchent (bords inclus). */
    public boolean collision(Sprite autre) {
        return x + width >= autre.x
                && x <= autre.x + autre.width
                && y + height >= autre.y
                && y <= autre.y + autre.height;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }

    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }
}
