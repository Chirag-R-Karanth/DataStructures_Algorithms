import java.util.*;

public class generics {

    public static void main(String args[]) {
        //newest obj1 = new newest();
        newest.hello();
    }
}

class newest {

    public static void hello() {
        ArrayList<String> list = new ArrayList<>();
        list.add("Hello");
        System.out.println(list.get(0));
    }
}
