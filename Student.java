  public class Student{
    private String NAME;
    private final String ID;
    private static int year;
    private double gpa;
    private final static String UVNAME = "Addis Ababa University";
    private final static double PASSING = 1.75;
    private final static double MAX= 4.0;
    private final static double MIN= 0.0;
    private static int totalStudents =0;
    Student(String name, String id, double myGpa){
        NAME =name;
        ID = id;
        gpa= myGpa;
        totalStudents++;
    }

    static int getStudentCount() {
        return totalStudents;
    }
    void displayStudentInfo(){
       System.out.println("NAME: " + NAME);
       System.out.println("ID: " + ID);
       System.out.println("Year: " + year);
       System.out.println("Gpa: " + gpa);
       System.out.println("UNIVERSITY Name: " + UVNAME);
}

    boolean passingStatus(){
        boolean pass = true;
        if (gpa < PASSING){
             pass = false;

            }
             
            return pass;
    }

    public static void main(String[] args){
     Student s1= new Student("ayantu", "789",3.9);
     Student s2= new Student("abebe", "689", 3.7);
    
     s1.displayStudentInfo();
     s2.displayStudentInfo();
     boolean status1 = s1.passingStatus();
     boolean status2 = s2.passingStatus();

     if (status1 == true)
{
    System.out.println(s1.NAME + " passed ");
}
if (status2 == true)
{
    System.out.println(s2.NAME + " passed ");
}



    }

   
}

