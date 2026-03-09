public class LabDemo {

    public static void main(String[] args) {

       
        Date dt1 = new Date(19, 3, 2026);
        Date dt2 = new Date(1, 3, 2026);


        Lab lab1 = new Lab(); 
        Lab lab2 = new Lab("AI Lab"); 
        Lab lab3 = new Lab("FAST", "Computer Science", "B"); 
        Lab lab4 = new Lab("LUMS", "Data science", "A", "Programming Lab", 40, dt1);

     
        Lab lab5 = new Lab(lab4);


        Lab lab6 = new Lab("LUMS", "AI Department", "C", "AI Research Lab", 30, dt2);
        lab4.bookComputers(10);
        lab4.bookComputers(5);
        lab6.bookComputers(15);

       
        lab4.cancelBooking(3);
        lab6.cancelBooking(5);


        if (lab4.equals(lab5)) {
            System.out.println("Lab4 and Lab5 are equal.");
        } else {
            System.out.println("Lab4 and Lab5 are different.");
        }

        if (lab4.equals(lab6)) {
            System.out.println("Lab4 and Lab6 are equal.");
        } else {
            System.out.println("Lab4 and Lab6 are different.");
        }

     
        System.out.println(lab1);
        System.out.println(lab2);
        System.out.println(lab3);
        System.out.println(lab4);
        System.out.println(lab5);
        System.out.println(lab6);
        System.out.println("Total Labs Created: " + Lab.getTotalLabs());
    }
}


