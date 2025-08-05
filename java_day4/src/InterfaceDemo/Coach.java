package InterfaceDemo;

public abstract class Coach extends Person{

    public abstract void teach();

    public Coach(){}

    public Coach(String name,int age,int gender){
        super(name,age,gender);
    }
}
