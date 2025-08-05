package JigsawGame;
import javax.swing.*;

public class Register extends JFrame {



    public Register(){

    }

    public Register(int width, int height){
        this.setSize(width,height);
        this.setTitle("注册");
        this.setDefaultCloseOperation(HIDE_ON_CLOSE);
    }

    public void showRegister(boolean show){
        this.setVisible(show);
    }
}
