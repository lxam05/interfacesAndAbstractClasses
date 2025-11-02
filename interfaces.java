public class interfaces {
    public static void main(String[] args){


        Calculatable c1 = new StringCalculatable("one two three four five");
        System.out.println(c1.getValue());
        Calculatable c2 = new StringCalculatable("-143423");
        c2.negate();
        System.out.println(c2.negate());
    }
}

interface Calculatable {

    public int getValue();
    public int negate();

}

interface Calculator{
    public Calculatable calculate(Calculatable[] numArr);
}

class SimpleCalculatable implements Calculatable{

    private int creator;

    SimpleCalculatable(int creator) {
        this.creator = creator;
    }

    public int getValue(){
        return creator;
    }

    public int negate() {
        return creator;
    }
}

class StringCalculatable implements Calculatable{

    String arr;
    int value = 0;
    String[] sarr;
    int len;

    StringCalculatable(String arr) {
        this.arr = arr;

        sarr = arr.split(" ");
        len = sarr.length;
    }

    public int getValue(){
            for(int i = 0; i < len; i++){
                value *= 10;
                switch (sarr[i]) {
                    case "zero": value += 0; break;
                    case "one": value += 1; break;
                    case "two": value += 2; break;
                    case "three": value += 3; break;
                    case "four": value += 4; break;
                    case "five": value += 5; break;
                    case "six": value += 6; break;
                    case "seven": value += 7; break;
                    case "eight": value += 8; break;
                    case "nine": value += 9; break;
                    default:break;
                }
            }

        return value;
    }

    public int negate(){
        value = Integer.parseInt(arr);
        return -value;
    }
}
