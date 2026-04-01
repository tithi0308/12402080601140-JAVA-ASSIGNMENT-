class OuterClass {

    int x = 10;

    class MemberInner {
        void display() {
            System.out.println("Member Inner Class: Value of x = " + x);
        }
    }

    void showLocalInner() {

        class LocalInner {
            void display() {
                System.out.println("Local Inner Class inside method");
            }
        }

        LocalInner obj = new LocalInner();
        obj.display();
    }
}

public class assque7 {

    public static void main(String[] args) {

        OuterClass outer = new OuterClass();

        OuterClass.MemberInner memberObj = outer.new MemberInner();
        memberObj.display();

        outer.showLocalInner();

        Runnable r = new Runnable() {
            public void run() {
                System.out.println("Anonymous Inner Class executed");
            }
        };

        r.run();
    }
}
