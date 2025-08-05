package PokeGame;

public class Pocker implements Comparable<Pocker>{
    /// 花色
    private final String suit;
    /// 数值
    private final String rank;

    public String getSuit() {
        return suit;
    }

    public String getRank() {
        return rank;
    }

    public Pocker(String suit, String rank){
        this.suit = suit;
        this.rank = rank;
    }

    public String toString(){
        return suit + rank;
    }

    // {"Ace","Two","Three","Four","Five","Six","Seven","Eight","Nine","Ten","Jack","Queen","King"}
    public int getValue(){
        int value = 0;
        if (rank.equals("RedJocker")){
            value = 99;
        }else if (rank.equals("BlackJocker")){
            value = 80;
        }else if (rank.equals("Two")){
            value = 60;
        }else if (rank.equals("Ace")){
            value = 50;
        }else if (rank.equals("King")){
            value = 13;
        }else if (rank.equals("Queen")){
            value = 12;
        }else if (rank.equals("Jack")){
            value = 11;
        }else if (rank.equals("Ten")){
            value = 10;
        }else if (rank.equals("Nine")){
            value = 9;
        }else if (rank.equals("Eight")){
            value = 8;
        }else if (rank.equals("Seven")){
            value = 7;
        }else if (rank.equals("Six")){
            value = 6;
        }else if (rank.equals("Five")){
            value = 5;
        }else if (rank.equals("Four")){
            value = 4;
        }else if (rank.equals("Three")){
            value = 3;
        }
        return value;
    }

    @Override
    public int compareTo(Pocker o) {
        int index = this.getValue() - o.getValue();
        index = index == 0 ? this.getSuit().compareTo(o.getSuit()) : index;
        return index;
    }
}
