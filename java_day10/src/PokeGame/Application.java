package PokeGame;
import javax.swing.*;


public class Application extends JFrame {

    public void configGame(){
        initJFrame();
        new GameJFrame();
//        if (AppHandle.INSTANCE.hasLogin()){
//            new GameJFrame();
//        }else {
//            new LoginJFrame();
//        }
    }

    public void initJFrame(){
        this.setSize(680,480);
        this.setTitle("斗地主游戏");
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setAlwaysOnTop(true);// 置顶
        this.setLayout(null);// 取消内部默认布局
    }
}

