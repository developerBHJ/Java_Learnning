package Object;

import java.util.Random;

public class Role {

    private String name;
    private int blood;

    public Role(){

    }

    public Role(String name,int blood){
        this.name = name;
        this.blood = blood;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBlood(int blood) {
        this.blood = blood;
    }

    public int getBlood() {
        return blood;
    }

    public String getName() {
        return name;
    }

    public void attack(Role role){
        Random random = new Random();
        // 每次造成随机伤害
        int hurt = random.nextInt(30) + 1;
        // 剩余血量
        int rmainBlood = role.getBlood() - hurt;
        // 血量小宇0置为0
        rmainBlood = Math.max(rmainBlood, 0);
        // 重置角色的血量
        role.setBlood(rmainBlood);

        System.out.println(this.getName() + "对" + role.getName() + "发动了攻击!" + "造成了" + hurt + "伤害;" + role.getName() + "还剩" + rmainBlood + "滴血");
    }
}
