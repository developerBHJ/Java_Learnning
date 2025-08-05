package PokeGame;

import java.util.ArrayList;
import java.util.Random;

enum AppHandle{

    INSTANCE;
    private User user;

    static final ArrayList<User> users = new ArrayList<>();

    static {
        users.add(new  User("玩家1号","123456"));
        users.add(new  User("玩家2号","123456"));
        users.add(new  User("玩家3号","123456"));
    }

    public User getUser() {
        return user;
    }

    public void saveUser(User user){
        this.user = user;
    }

    public boolean hasLogin(){
        return this.user != null;
    }

    /// 随机获取用户
    public User getRandomUser(){
        Random random = new Random();
        return users.get(random.nextInt(users.toArray().length));
    }
}