package InterfaceDemo;

public interface English {

    public abstract void speakingEnglish();

    // 接口中的默认方法，public可以省略，但是default不能省略
    public default void speakingSpanish(){
        System.out.println("会说西班牙语");
    };

    // 接口中的静态方法，public可以省略，但是static不能省略
    public static void spaekingChinesse(){
        System.out.println("会说中文");
    };
}
