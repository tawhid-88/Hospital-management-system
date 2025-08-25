import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;

public class StadiumButton extends JButton {

    public StadiumButton(String text) {
        super(text);
        setUI(new StadiumButtonUI());


    }
}
