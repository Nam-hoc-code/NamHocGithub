package OOP;

public class Students {
    String name;
    int age;

    public Students(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
	
//     public Students(String name, int age){
//         this.name = name;
//         this.age = age;
//     }
//     public void display(){
//         System.out.println("Name: " + name);
//         System.out.println("Age: " + age);
//     }
// }

// public class Entry {
// 	public static void main(String[] args) {
// 		Student[] students = new Student[3];
		
// 		Students[0] = new Student("Tuan",24);
//         Students[1] = new Student("Cuong",25);
//         Students[2] = new Student("Duc",24);
		
// 		for (int i = 0; i < 3; i++) {
// 			students[i].display();
// 		}
// 	}
// }
