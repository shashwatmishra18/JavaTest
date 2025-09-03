package OOPs;
//creation of class//
public class Lec4 {
    public static void main(String[] args) {
        Student st1;//refrence
        Student st2 =new Student();  //creating an object//
        st2.Name="Shashwat";
        st2.age=20;

        st2.printName();
        st2.printAge();

    }

    //class contains attributes ==properties==state==developers//
    static class Student {
        String Name;//by default null//
        long roll_No;
        int age;
        int[] aMarks = new int[22];//array//
        String section = "D";

        //methods in java are nothing but functions in c//
        void checkResult() {
            System.out.println("result not available");
        }
        void printName(){
            System.out.println(Name);
        }
        void printAge(){
            System.out.println(age);
        }

    }


}