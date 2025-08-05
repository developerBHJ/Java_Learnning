package loginAndRegister;

public class User {
    private String userName;
    private String password;
    private String personId;
    private String phoneNum;

    public User(){}

    public User(String userName,String password, String personId,String phoneNum){
        this.userName = userName;
        this.password = password;
        this.personId = personId;
        this.phoneNum = phoneNum;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserName() {
        return userName;
    }

    public void setPersonId(String personId) {
        this.personId = personId;
    }

    public String getPersonId() {
        return personId;
    }

    public void setPhoneNum(String phoneNum) {
        this.phoneNum = phoneNum;
    }

    public String getPhoneNum() {
        return phoneNum;
    }
}
