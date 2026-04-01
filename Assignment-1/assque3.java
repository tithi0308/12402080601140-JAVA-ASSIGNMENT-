public class assque3 {

    public static void main(String[] args) {

        int num = 10;
        Integer obj = num;

        System.out.println("Primitive value: " + num);
        System.out.println("Wrapper Object value: " + obj);

        int value = obj;
        System.out.println("Unboxed value: " + value);

        System.out.println();

        String str = "Hello";
        str = str + " Java";

        System.out.println("String after concatenation: " + str);

        System.out.println();

        StringBuffer sb = new StringBuffer("Hello");
        sb.append(" Java");

        System.out.println("StringBuffer after append: " + sb);

        System.out.println();

        System.out.println("Length of StringBuffer: " + sb.length());
        System.out.println("Capacity of StringBuffer: " + sb.capacity());

        System.out.println();

        System.out.println("Difference:");
        System.out.println("String is immutable");
        System.out.println("StringBuffer is mutable");
    }
}
