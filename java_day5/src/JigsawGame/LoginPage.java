package JigsawGame;
import javax.swing.*;

public class LoginPage extends JFrame {

    public LoginPage(){
    }

    public LoginPage(int width, int height){
        this.setSize(width,height);
        this.setTitle("登录");
        this.setDefaultCloseOperation(HIDE_ON_CLOSE);
    }

    public void showLoginPage(boolean show){
        this.setVisible(show);
    }
}
