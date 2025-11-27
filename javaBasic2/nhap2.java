package javaBasic2;

public class nhap2 {
    public static void main(String[] args) throws InterruptedException {
        // StringBuilder sb = new StringBuilder();
        // StringBuffer sb = new StringBuffer();

        // Runnable task = () -> {
        //     for (int i = 0; i < 1000; i++) {
        //         sb.append("A"); // Nhiều thread cùng sửa dữ liệu
        //     }
        // };

        // Thread t1 = new Thread(task);
        // Thread t2 = new Thread(task);

        // t1.start();
        // t2.start();

        // t1.join();
        // t2.join();
        
        // System.out.println("Length = " + sb.length()); // Kết quả thường không đủ 2000!


        // String str = "Nam";

        // System.out.println(str.chars());

        String Str_1 = new String("Nam");
        String Str_2 = new String("Nam");

        // String Str_3 = "abc";
        // String Str_4 = "abc";
        // Str_3 = Str_3 + "def";
        // System.out.println();
        // // System.out.println();

        // System.out.println(Str_1 == Str_2);
        // System.out.println(Str_1.equals(Str_2));

        System.out.println(Str_1.charAt(1) ); 

        // StringBuffer StrB_1 = new StringBuffer("Nam");
        // StringBuffer StrB_2 = new StringBuffer("Nam");

        // System.out.println(StrB_1 == StrB_2);
        // System.out.println(StrB_1.equals(StrB_2));
    }
}
