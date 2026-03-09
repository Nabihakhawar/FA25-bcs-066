public class Lab {

    private static int counter = 0;
    private static final String ID_PREFIX = "LAB";

    private String id;
    private String universityName;
    private String departmentName;
    private String sectionName;
    private String labName;
    private int totalComputers;
    private int bookedComputers;
    private Date labDate;

    
    public Lab(){
        this("Unknown University","Unknown Dept","A","Basic Lab",20,new Date(1,1,2025));
    }

   
    public Lab(String labName){
        this("Unknown University","Unknown Dept","A",labName,20,new Date(1,1,2025));
    }

   
    public Lab(String universityName,String departmentName,String sectionName){
        this(universityName,departmentName,sectionName,"Computer Lab",25,new Date(1,1,2025));
    }

   
    public Lab(String universityName,String departmentName,String sectionName,
               String labName,int totalComputers,Date labDate){

        this.universityName = universityName;
        this.departmentName = departmentName;
        this.sectionName = sectionName;
        this.labName = labName;
        this.totalComputers = totalComputers;
        this.labDate = new Date(labDate);

        bookedComputers = 0;

        counter++;
        id = generateID();
    }


    public Lab(Lab other){

        this.universityName = other.universityName;
        this.departmentName = other.departmentName;
        this.sectionName = other.sectionName;
        this.labName = other.labName;
        this.totalComputers = other.totalComputers;
        this.bookedComputers = other.bookedComputers;
        this.labDate = new Date(other.labDate);

        counter++;
        id = generateID();
    }

    private String generateID(){
        return ID_PREFIX + counter;
    }

    public static int getTotalLabs(){
        return counter;
    }


    public void bookComputers(int count){

        if(bookedComputers + count <= totalComputers){
            bookedComputers += count;
            System.out.println(count + " computers booked.");
        }
        else{
            System.out.println("Not enough computers available.");
        }
    }


    public void cancelBooking(int count){

        if(count <= bookedComputers){
            bookedComputers -= count;
            System.out.println(count + " booking cancelled.");
        }
        else{
            System.out.println("Invalid cancellation.");
        }
    }

    public int availableComputers(){
        return totalComputers - bookedComputers;
    }


    public boolean equals(Lab other){

        if(this.labName.equals(other.labName) &&
           this.sectionName.equals(other.sectionName))
            return true;

        return false;
    }
@Override
public String toString() {
return String.format(
        "\nLab ID: %s\nUniversity: %s\nDepartment: %s\nSection: %s\nLab Name: %s\nTotal Computers: %d\nBooked Computers: %d\nAvailable Computers: %d\nLabDate:%s\n-----------------",                
        id,universityName,departmentName,sectionName,labName,totalComputers,bookedComputers,availableComputers(),labDate);
}
       
    
}