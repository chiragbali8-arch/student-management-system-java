import java.util.*;
// Student Class
class Student{
int Id;
String Name;
int Clas;
char Section;
int RollNo;
// Constructor 
Student(int Id, String Name,  int Clas , char Section,int RollNo){
    this.Id=Id;
    this.Name=Name;
    this.Clas=Clas;
    this .Section=Section;
    this.RollNo=RollNo;
}
public int getId(){
    return Id;

}
public String getName(){
    return Name;

}
public int getClas(){
    return Clas;
}
public char getSection(){
    return Section;
}
public int getRollNo(){
    return RollNo;

}
// setters 
public void  setId(int Id){
    this.Id=Id;
}
public void setName(String Name){
    this.Name=Name;
}
public void setClas(int Clas){
    this.Clas=Clas;
}
public void setRollNo(int RollNo){
    this.RollNo=RollNo;
}
public void setSection(char Section){
    this.Section=Section;
}
 //override
 public String toString(){
    return "Id:"+Id+"| Name: "+Name+"| Class: "+Clas+"|Section:"+Section+"|RollNo: "+RollNo;  
 }

}
// Student Management System
public class StudentManagement{
    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        int choice;
       //user choice
           do{
            System.out.println("                                         Student Management System                                                  ");
             System.out.println("\n \t \t \t \t \t \t  Menu \t \t \t \t \t \t ");
            System.out.println("\t \t \t \t \t \t 1. Add Student");
             System.out.println("\t \t \t \t \t \t 2. Display Students");
              System.out.println("\t \t \t \t \t \t 3. Search Studet By Id");
               System.out.println("\t \t \t \t \t \t 4. Update Student");
               System.out.println("\t \t \t \t \t \t 5. Delete Student");
               System.out.println("\t \t \t \t \t \t 6. Exit");
                choice=sc.nextInt();
                switch (choice) {
                    case 1: addStudent();
                        break;
                        case 2: displayStudent();
                        break;
                        case 3: searchById();
                        break;
                        case 4: updateStudent();
                        break;
                        case 5: deletStudent();
                        break;
                        case 6: System.out.println(" Exit ");
                        break; 
                
                    default:
                        System.out.println("Invalid Choice");
                        break;
                }
            }
               while(choice!=6);
             
        }
        //Add Student
           public static void addStudent(){
            System.out.println("Enter Student Id");
            int Id=sc.nextInt();
            System.out.println("Enter Student Name.");
            sc.nextLine();// consume a new line 
            String Name=sc.nextLine();
            System.out.println("Enter class. ");
            int Clas=sc.nextInt();
            System.out.println("Enter section");
            char Section =sc.next().charAt(0);
               System.out.println("Enter RollNo.");
               int RollNo=sc.nextInt();
            students.add(new Student(Id,Name,Clas,Section,RollNo));
               System.out.println("Student added successfully.");

           }
           // display Student 
           public static void displayStudent(){
                if(students.isEmpty()){
                    System.out.println("No student found in system.");
                }
                else{
                    System.out.println("                                       Student List                                               ");
                    for(Student s: students){
                        System.out.println(s);
                    }
                }
            }
                // Search student by id 
                public static void searchById(){
                    System.out.println("Enter student id");
                    int id=sc.nextInt();
                    boolean found=false;
                    for(Student s:students){
                        if(s.getId()==id){
                            System.out.println("Student Found"+s);
                            found= true;
                            break;
                        }
                    }
                    if(!found){
                            System.out.println("Student not found.");
                        }
                }
                // update tudent
                public static void updateStudent() {
                    System.out.println("Enter student id which you want to update:");
                    int id=sc.nextInt();
                    boolean found=false;
                    for(Student s: students){
                        if(s.getId()==id){
                            found=true;
                            System.out.println("Enter new student id");
                            int newId=sc.nextInt();
                            sc.nextLine();
                            System.out.println("Enter new Name");
                            String newName=sc.nextLine();
                            System.out.println("Enter new class");
                            int newClas=sc.nextInt();

                            System.out.println("Enter new section");
                            char newSection=sc.next().charAt(0);
                            System.out.println("Enter new rollno");
                            int newRollNo=sc.nextInt();
                            s.setId(newId);
                            s.setClas(newClas);
                            s.setName(newName);
                            s.setSection(newSection);
                            s.setRollNo(newRollNo);
                            System.out.println("Student updated successfully.");
                        }
                    }
                    if(!found){
                        System.out.println("Studnet not found");
                    }
        
                }
                public static void deletStudent(){
                    System.out.println("Enter student id to delete");
                    int id=sc.nextInt();
                    boolean remove=false;
                    for(Student s: students){
                        if(s.getId()==id){
                            students.remove(s);
                            System.out.println("Student deleted successfully");
                            remove=true;
                            break;
                        }
                    }
                    if(!remove){
                        System.out.println("Student id is invalid.");
                    }
                }

           }


    

