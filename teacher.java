public class teacher {
    private String name;
    private int id;
    private String subject;

    private static int idCounter = 1;

    public teacher(String name, String subject) {
        this.name = name;
        this.subject = subject;
        this.id = idCounter++;  
    }

    public void displayDetails() {
        System.out.println("Teacher ID   : " + id);
        System.out.println("Name         : " + name);
        System.out.println("Subject      : " + subject);
        System.out.println("---------------------------");
    }

   
    public static void main(String[] args) {
        teacher t1 = new teacher("Sreehitha", "Mathematics");
        teacher t2 = new teacher("Likitha", "Science");
        teacher t3 = new teacher("maha", "English");
        teacher t4 = new teacher("Amulya","Social");

        t1.displayDetails();
        t2.displayDetails();
        t3.displayDetails();
        t4.displayDetails();
    }
}

