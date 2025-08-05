package PokeGame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.*;

public class GameJFrame extends JFrame implements MouseListener {
    // 牌盒
   static final private ArrayList<Pocker> pockers = new ArrayList<>();
   static final private String[] suit = {"♥️", "♦️", "♠️", "♣️"};
   static final private String[] rank = {"Ace","Two","Three","Four","Five","Six","Seven","Eight","Nine","Ten","Jack","Queen","King"};
   static {
       pockers.add(new Pocker("🃏","BlackJocker"));
       pockers.add(new Pocker("🃏","RedJocker"));
       for (String rank:rank){
           for (String suit: suit){
               pockers.add(new Pocker(suit,rank));
           }
       }
   }

    // 0:底牌，1:玩家1的牌，2:玩家2的牌，3:玩家3的牌
    private final HashMap<Integer, ArrayList<Pocker>> playerPockers = new HashMap<>();

   JButton reSartButton = new JButton();
   JButton refreshButton = new JButton();
   JLabel user1 = new JLabel();
   JLabel user1Pockers = new JLabel();
   JLabel user2 = new JLabel();
   JLabel user2Pockers = new JLabel();
   JLabel user3 = new JLabel();
   JLabel user3Pockers = new JLabel();
   JLabel landlordName = new JLabel();
   JLabel landlordPockers = new JLabel();

    public GameJFrame(){
        initJFrame();
        initViews();
    }

    public void reStart(){
        // 洗牌
        Collections.shuffle(pockers);
        playerPockers.clear();
        for (int i = 0; i < pockers.toArray().length; i ++){
            Pocker pocker = pockers.get(i);
            if (i < 3){
                savePockers(0,pocker);
            }else {
                int type = i % 3;
                if (type == 0){// 玩家3
                    savePockers(3,pocker);
                }else if (type == 1){ //玩家1
                    savePockers(1,pocker);
                }else { //玩家2
                    savePockers(2,pocker);
                }
            }
        }
        updatePlayerPockers();
    }

    public void initJFrame(){
        this.setSize(1000,668);
        this.setTitle("斗地主游戏 v1.0.0");
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setAlwaysOnTop(true);// 置顶
        this.setLayout(null);
        this.setVisible(true);// 取消内部默认布局
    }

    public void initViews(){

        reSartButton.setText("重新开始");
        reSartButton.setFont(new Font(null,Font.BOLD,16));
        reSartButton.setForeground(Color.green);
        reSartButton.setBounds(300,20,100,50);
        this.getContentPane().add(reSartButton);
        reSartButton.addMouseListener(this);

        refreshButton.setText("洗牌");
        refreshButton.setFont(new Font(null,Font.BOLD,16));
        refreshButton.setForeground(Color.red);
        refreshButton.setBounds(600,20,100,50);
        this.getContentPane().add(refreshButton);
        refreshButton.addMouseListener(this);

        landlordName.setText("底牌");
        landlordName.setFont(new Font(null,Font.BOLD,16));
        landlordName.setForeground(Color.red);
        landlordName.setBounds(480,300,100,30);
        this.getContentPane().add(landlordName);

        landlordPockers.setFont(new Font(null,Font.BOLD,16));
        landlordPockers.setText("");
        landlordPockers.setBounds(400,260,250,50);
        this.getContentPane().add(landlordPockers);

        user1.setText(AppHandle.INSTANCE.getUser().getUserName());
        user1.setFont(new Font(null,Font.BOLD,16));
        user1.setForeground(Color.white);
        user1.setBounds(500,550,100,30);
        this.getContentPane().add(user1);
        user1Pockers.setBounds(300,500,550,50);
        this.getContentPane().add(user1Pockers);
        user1Pockers.setFont(new Font(null,Font.BOLD,16));
        user1Pockers.setText("");


        user2.setText(AppHandle.INSTANCE.getRandomUser().getUserName());
        user2.setFont(new Font(null,Font.BOLD,16));
        user2.setForeground(Color.white);
        user2.setBounds(30,320,60,30);
        this.getContentPane().add(user2);
        user2Pockers.setBounds(120,60,100,500);
        this.getContentPane().add(user2Pockers);
        user2Pockers.setFont(new Font(null,Font.BOLD,16));
        user2Pockers.setText("");

        user3.setText(AppHandle.INSTANCE.getRandomUser().getUserName());
        user3.setFont(new Font(null,Font.BOLD,16));
        user3.setForeground(Color.white);
        user3.setBounds(900,320,60,30);
        this.getContentPane().add(user3);
        user3Pockers.setBounds(800,60,100,500);
        this.getContentPane().add(user3Pockers);
        user3Pockers.setFont(new Font(null,Font.BOLD,16));
        user3Pockers.setText("");

        JLabel background = new JLabel();
        ImageIcon originImage = new ImageIcon("/Users/bhj/IdeaProjects/java_day10/src/Images/icon_login_bg.png");
        Image scaledImage = originImage.getImage().getScaledInstance(1000,668,Image.SCALE_SMOOTH);
        background.setIcon(new ImageIcon(scaledImage));
        background.setBounds(0,0,1000,668);
        background.setHorizontalAlignment(JLabel.CENTER);
        background.setVerticalAlignment(JLabel.CENTER);
        this.getContentPane().add(background);
    }

    private void savePockers(Integer type,Pocker pocker){
        if (playerPockers.containsKey(type)){
            ArrayList<Pocker> list = playerPockers.get(type);
            list.add(pocker);
            System.out.println(list);
            Comparator<Pocker> comparator = (value1, value2) -> value2.compareTo(value1);
            TreeMap<Pocker,Integer> sortedList = new TreeMap<>(comparator);
            list.forEach(element -> sortedList.put(element,(Integer)(element.getValue())));
            ArrayList<Pocker> tempList = new ArrayList<>(sortedList.keySet());
            System.out.println(sortedList);
            playerPockers.replace(type,tempList);
        }else {
            ArrayList<Pocker> list = new ArrayList<>();
            list.add(pocker);
            playerPockers.put(type,list);
        }
    }

    private String getPockers(Integer type){
        ArrayList<Pocker> tempList = playerPockers.get(type);
        StringBuilder result = new StringBuilder();
        if (type == 2 || type == 3){
            result.append("<html>");
            tempList.forEach(element -> result.append(element.toString()).append("<br>"));
            result.append("</html>");
        }else {
            tempList.forEach(element -> result.append(element.toString()).append(";"));
        }
        return result.toString();
    }

    private void updatePlayerPockers(){
        landlordPockers.setText(getPockers(0));
        user1Pockers.setText(getPockers(1));
        user2Pockers.setText(getPockers(2));
        user3Pockers.setText(getPockers(3));
    }


    @Override
    public void mouseClicked(MouseEvent e) {
        Object obj = e.getSource();
        if (obj == refreshButton){
            Collections.shuffle(pockers);
        }else if (obj == reSartButton){
            reStart();
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}
