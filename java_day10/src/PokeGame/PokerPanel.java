package PokeGame;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class PokerPanel extends JPanel {
    private final List<PokerCard> handCards = new ArrayList<>();

    public PokerPanel(){
        // 负间距实现层叠效果
        setLayout(new FlowLayout(FlowLayout.LEFT, -20, 0));
        setBackground(new Color(240, 240, 200));
    }

    public void updateCards(List<Pocker> cards) {
        this.removeAll();
        for(Pocker card : cards) {
            PokerCard pc = new PokerCard(card);
            pc.addActionListener(e -> selectCard(pc));
            this.add(pc);
        }
        revalidate();
        repaint();
    }

    private void selectCard(PokerCard card) {
        // 处理选牌逻辑
//        System.out.println(handCards);
    }
}

class PokerCard extends JButton {
    public PokerCard(Pocker cardInfo) {
//        setIcon(new ImageIcon("cards/" + cardInfo + ".png"));
        setText(cardInfo.getSuit() + cardInfo.getRank());
        System.out.println(cardInfo.getSuit() + cardInfo.getRank());
        setForeground(Color.red);
        setHorizontalAlignment(SwingConstants.LEFT);
        setVerticalAlignment(SwingConstants.TOP);
        setPreferredSize(new Dimension(this.getWidth() / 17, 100));
    }
}
