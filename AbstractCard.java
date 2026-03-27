import javax.swing.*;
import java.awt.*;

public abstract class AbstractCard extends JButton {

    protected String symbol;
    protected boolean flipped = false;

    public AbstractCard(String symbol) {
        this.symbol = symbol;
        setFont(new Font("Segoe UI Emoji", Font.PLAIN, 30));
        setText("?");
        setFocusPainted(false);
    }

    public String getSymbol() {
        return symbol;
    }

    public boolean isFlipped() {
        return flipped;
    }

    public void flip() {
        setText(symbol);
        flipped = true;
    }

    public void hideCard() {
        setText("?");
        flipped = false;
    }
}