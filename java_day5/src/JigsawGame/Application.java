package JigsawGame;
import javax.swing.*;

/// 游戏主界面
public class Application extends JFrame {

    public Application(){}

    public Application(int width,int height){
        this.setSize(width,height);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setTitle("拼图单机版v1.0.0");
        confignMenuBar();
    }

    public void start(){
        this.setVisible(true);
    }

    public void close(){

    }

    private void confignMenuBar(){
        JMenuBar jMenuBar = new JMenuBar();
        JMenu menu = new JMenu("功能");
        JMenuItem replayItem = new JMenuItem("重新游戏");
        JMenuItem reLoginItem = new JMenuItem("重新登录");
        JMenuItem closeItem = new JMenuItem("关闭游戏");
        JMenuItem accountItem = new JMenuItem("公众号");

        menu.add(replayItem);
        menu.add(reLoginItem);
        menu.add(closeItem);
        menu.add(accountItem);
        jMenuBar.add(menu);

        JMenu aboutMenu = new JMenu("关于我们");
        jMenuBar.add(aboutMenu);

        this.setJMenuBar(jMenuBar);
    }
}
