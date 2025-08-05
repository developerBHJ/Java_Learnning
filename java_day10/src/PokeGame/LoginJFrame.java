package PokeGame;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.Arrays;

public class LoginJFrame extends JFrame implements MouseListener {
    JButton loginButton = new JButton();
    JButton registerButton = new JButton();
    JTextField userNameField = new JTextField();
    JPasswordField passwordField = new JPasswordField();
    JTextField codeField = new JTextField();

    /// 随机验证码
    JLabel rightCode = new JLabel();

    public LoginJFrame(){
        initJFrame();
        initView();
        this.setVisible(true);
    }

    public void initJFrame(){
        this.setSize(500,334);
        this.setTitle("斗地主游戏v1.0.0登录");
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setAlwaysOnTop(true);// 置顶
        this.setLayout(null);// 取消内部默认布局
    }

    public void initView(){
        Font userNameFont = new Font(null, Font.BOLD,16);
        JLabel userLabel = new JLabel("用户名：");
        userLabel.setForeground(Color.white);
        userLabel.setFont(userNameFont);
        userLabel.setBounds(140,55,80,22);
        this.getContentPane().add(userLabel);

        userNameField.setBounds(223,46,200,30);
        this.getContentPane().add(userNameField);

        Font passwordFont = new Font(null, Font.BOLD,16);
        JLabel passwordLabel = new JLabel("密码：");
        passwordLabel.setForeground(Color.white);
        passwordLabel.setFont(passwordFont);
        passwordLabel.setBounds(197,95,80,22);
        this.getContentPane().add(passwordLabel);

        passwordField.setBounds(263,87,160,30);
        this.getContentPane().add(passwordField);

        Font codeFont = new Font(null, Font.BOLD,16);
        JLabel codeLabel = new JLabel("验证码：");
        codeLabel.setForeground(Color.white);
        codeLabel.setFont(codeFont);
        codeLabel.setBounds(215,142,80,22);
        this.getContentPane().add(codeLabel);

        codeField.setBounds(291,133,100,30);
        this.getContentPane().add(codeField);

        String codeStr = CodeUtil.getCode(4);
        Font rightCodeFont = new Font(null,Font.BOLD,16);
        rightCode.setForeground(Color.red);
        rightCode.setFont(rightCodeFont);
        rightCode.setText(codeStr);
        // 绑定鼠标事件
        rightCode.addMouseListener(this);
        rightCode.setBounds(400,133,100,30);
        this.getContentPane().add(rightCode);


        loginButton.setBounds(123,200,100,30);
        this.getContentPane().add(loginButton);
        loginButton.setText("登录");
        loginButton.setFont(new Font(null,Font.BOLD,16));
        loginButton.setForeground(Color.green);
        // 去除边框
//        loginButton.setBorderPainted(false);
        // 去除背景
//        loginButton.setContentAreaFilled(false);
        // 添加点击事件
        loginButton.addMouseListener(this);

        registerButton.setBounds(260,200,100,30);
        this.getContentPane().add(registerButton);
        registerButton.setText("注册");
        registerButton.setFont(new Font(null,Font.BOLD,16));
        registerButton.setForeground(Color.red);
        // 去除边框
//        registerButton.setBorderPainted(false);
        // 去除背景
//        registerButton.setContentAreaFilled(false);
        // 添加点击事件
        registerButton.addMouseListener(this);


        JLabel background = new JLabel();
        ImageIcon originImage = new ImageIcon("/Users/bhj/IdeaProjects/java_day10/src/Images/icon_login_bg.png");
        Image scaledImage = originImage.getImage().getScaledInstance(500,334,Image.SCALE_SMOOTH);
        background.setIcon(new ImageIcon(scaledImage));
        background.setBounds(0,0,500,334);
        background.setHorizontalAlignment(JLabel.CENTER);
        background.setVerticalAlignment(JLabel.CENTER);
        this.getContentPane().add(background);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        Object object = e.getSource();
        if (object == rightCode){
            String newCde = CodeUtil.getCode(4);
            rightCode.setText(newCde);
        }else if (object == loginButton){
            String userName = userNameField.getText();
            String password = Arrays.toString(passwordField.getPassword());
            String code = codeField.getText();
            if (!userName.isEmpty() && !password.isEmpty() && !code.isEmpty()){
                User user = new User(userName,password);
                AppHandle.INSTANCE.saveUser(user);
                this.setVisible(false);
                new GameJFrame();
            }
        }else if (object == registerButton){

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
