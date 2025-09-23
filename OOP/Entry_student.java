package OOP;

public class Entry_student {
    public static void main(String[] args) {
        Students[]  sd = new Students[3];
        sd[0] = new Students("Nam",012);
        sd[1] = new Students("Nm",02);
        sd[2] = new Students("am",2);
    for (int i = 0; i < 3; i ++){
        sd[i].display();
    }
    }
}
