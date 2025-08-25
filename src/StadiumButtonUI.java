import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class StadiumButtonUI extends BasicButtonUI {

    @Override
    public void installUI(JComponent c) {
        super.installUI(c);
        // Cast to AbstractButton for specific button functionalities
        AbstractButton button = (AbstractButton) c;
        // Make sure the button does not paint its own content area, borders, or focus
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setOpaque(false); // Ensure transparency
        button.setRolloverEnabled(true); // Enable rollover effects
    }

    @Override
    public void paint(Graphics g, JComponent c) {
        // Cast to AbstractButton
        AbstractButton button = (AbstractButton) c;
        // Create a Graphics2D object for advanced rendering
        Graphics2D g2 = (Graphics2D) g.create();

        try {
            // Enable antialiasing for smooth edges
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // Determine the button's state to set appropriate background color
            ButtonModel model = button.getModel();
            Color backgroundColor;
            if (model.isPressed()) {
                backgroundColor = button.getBackground().darker();
            } else if (model.isRollover()) {
                backgroundColor = button.getBackground().brighter();
            } else {
                backgroundColor = button.getBackground();
            }
            g2.setColor(backgroundColor);

            // Define the stadium shape using RoundRectangle2D
            int width = button.getWidth();
            int height = button.getHeight();
            int arcSize = height; // Arc size equal to height for stadium shape

            Shape stadium = new RoundRectangle2D.Double(0, 0, width, height, arcSize, arcSize);

            // Fill the stadium shape
            g2.fill(stadium);

            // Draw the button's text and icon
            paintButtonContent(g2, button);
        } finally {
            // Dispose of the Graphics2D object to free resources
            g2.dispose();
        }
    }

    /**
     * Paints the button's text and icon centered within the stadium shape.
     */
    private void paintButtonContent(Graphics2D g2, AbstractButton button) {
        // Set text color and font
        g2.setColor(button.getForeground());
        g2.setFont(button.getFont());

        // Retrieve font metrics for text positioning
        FontMetrics fm = g2.getFontMetrics();

        // Get the button's text and icon
        String text = button.getText();
        Icon icon = button.getIcon();

        // Calculate dimensions of text and icon
        int textWidth = text != null ? fm.stringWidth(text) : 0;
        int textHeight = fm.getHeight();
        int iconWidth = icon != null ? icon.getIconWidth() : 0;
        int iconHeight = icon != null ? icon.getIconHeight() : 0;
        int iconTextGap = (icon != null && text != null && !text.isEmpty()) ? button.getIconTextGap() : 0;
        int totalWidth = textWidth + iconWidth + iconTextGap;
        int totalHeight = Math.max(textHeight, iconHeight);

        // Calculate starting positions to center the content
        int x = (button.getWidth() - totalWidth) / 2;
        int yText = (button.getHeight() - textHeight) / 2 + fm.getAscent();
        int yIcon = (button.getHeight() - iconHeight) / 2;

        // Draw the icon if present
        if (icon != null) {
            icon.paintIcon(button, g2, x, yIcon);
            x += iconWidth + iconTextGap;
        }

        // Draw the text if present
        if (text != null && !text.isEmpty()) {
            g2.drawString(text, x, yText);
        }
    }

    /**
     * Overrides the contains method to ensure only the stadium shape is clickable.
     */
    @Override
    public boolean contains(JComponent c, int x, int y) {
        AbstractButton button = (AbstractButton) c;
        int width = button.getWidth();
        int height = button.getHeight();
        int arcSize = height;
        Shape stadium = new RoundRectangle2D.Double(0, 0, width, height, arcSize, arcSize);
        return stadium.contains(x, y);
    }

    // Prevent default pressed effect by overriding paintButtonPressed
    @Override
    public void paintButtonPressed(Graphics g, AbstractButton b) {
        // Optional: Implement a custom pressed effect if desired
        // For now, do nothing to prevent default effect
    }

    // Prevent painting of focus indicators
    @Override
    protected void paintFocus(Graphics g, AbstractButton b, Rectangle viewRect, Rectangle textRect, Rectangle iconRect) {
        // Do not paint focus rectangle
    }

    /**
     * Overrides the update method to prevent default background painting.
     */
    @Override
    public void update(Graphics g, JComponent c) {
        // Directly call paint without clearing the background
        paint(g, c);
    }
}

