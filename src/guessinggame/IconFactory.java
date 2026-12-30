package guessinggame;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public final class IconFactory {

    private IconFactory() {}

    public static ImageIcon appIcon() { return trophy(32); }

    public static ImageIcon trophy(int size) {
        BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        int s = size;
        g.setColor(new Color(218, 165, 32));
        g.fillRoundRect(s/4, s/6, s/2, s/2, 6, 6);
        g.fillArc(s/8, s/4, s/4, s/3, 90, 180);
        g.fillArc(s*5/8, s/4, s/4, s/3, -90, 180);
        g.setColor(new Color(184, 134, 11));
        g.fillRect(s*3/8, s*2/3, s/4, s/8);
        g.fillRoundRect(s/4, s*5/6, s/2, s/8, 4, 4);
        g.dispose();
        return new ImageIcon(img);
    }

    public static ImageIcon target(int size) {
        BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(Color.WHITE); g.fillOval(0, 0, size-1, size-1);
        g.setColor(new Color(178, 34, 34)); g.fillOval(size/6, size/6, size*2/3, size*2/3);
        g.setColor(Color.WHITE); g.fillOval(size/3, size/3, size/3, size/3);
        g.setColor(new Color(178, 34, 34)); g.fillOval(size*5/12, size*5/12, size/6, size/6);
        g.dispose();
        return new ImageIcon(img);
    }

    public static ImageIcon replay(int size) {
        BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        g.setStroke(new BasicStroke(Math.max(2f, size/8f)));
        g.setColor(Color.WHITE);
        g.drawArc(2, 2, size-4, size-4, 45, 270);
        int[] x = {size-2, size*3/4, size*3/4};
        int[] y = {size/4, 2, size/2};
        g.fillPolygon(x, y, 3);
        g.dispose();
        return new ImageIcon(img);
    }

    public static ImageIcon cross(int size) {
        BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(Color.WHITE);
        g.setStroke(new BasicStroke(Math.max(2f, size/6f)));
        g.drawLine(3, 3, size-3, size-3);
        g.drawLine(size-3, 3, 3, size-3);
        g.dispose();
        return new ImageIcon(img);
    }
}
