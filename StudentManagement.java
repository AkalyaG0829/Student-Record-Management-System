import java.util.Scanner;
class Student 
{
    int roll;
    String name;
    float mark;       
    String dep;      
    int year;
    Student next;

    Student(int roll,String name,float mark,String dep,int year) 
    {
        this.roll=roll;
        this.name=name;
        this.mark=mark;
        this.dep=dep;
        this.year=year;
        this.next=null;
    }
}

class StudentLinkedList 
{
    private Student head;

    // Insert at end
    public void insertStudent(int roll,String name,float mark,String dep,int year)
    {
        Student newStudent=new Student(roll,name,mark,dep,year);
        if(head==null) 
        {
            head=newStudent;
            return;
        }
        Student temp=head;
        while(temp.next!=null) temp=temp.next;
        temp.next=newStudent;
    }

    // Delete by roll
    public void deleteStudent(int roll)
    {
        Student temp=head,prev=null;

        if(temp!=null && temp.roll==roll) 
        {
            head=temp.next;
            System.out.println("Student with roll " + roll + " deleted.");
            return;
        }

        while(temp!=null && temp.roll!=roll) 
        {
            prev=temp;
            temp=temp.next;
        }

        if(temp==null) 
        {
            System.out.println("Student not found!");
            return;
        }

        prev.next=temp.next;
        System.out.println("Student with roll " + roll + " deleted.");
    }

    // Search by roll
    public void searchStudent(int roll) {
        Student temp=head;
        while(temp!=null)
        {
            if (temp.roll==roll) 
            {
                System.out.println("Found: Roll=" + temp.roll + 
                                   ", Name=" + temp.name + 
                                   ", Mark=" + temp.mark + 
                                   ", Dep=" + temp.dep + 
                                   ", Year=" + temp.year);
                return;
            }
            temp=temp.next;
        }
        System.out.println("Student not found!");
    }

    // Display all
    public void displayStudents() 
    {
        Student temp=head;
        if(temp==null)
        {
            System.out.println("No records found.");
            return;
        }
        System.out.println("\n--- Student Records ---");
        while(temp!=null) 
        {
            System.out.println("Roll: " + temp.roll + 
                               " | Name: " + temp.name + 
                               " | Mark: " + temp.mark + 
                               " | Dep: " + temp.dep + 
                               " | Year: " + temp.year);
            temp=temp.next;
        }
    }
}

public class StudentManagement 
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        StudentLinkedList list=new StudentLinkedList();
        int choice,roll,year;
        String name,dep;
        float mark;

        while(true)
        {
            System.out.println("\n1. Add Student\n2. Delete Student\n3. Search Student\n4. Display All\n5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch(choice)
            {
                case 1:
                    System.out.print("Enter Roll, Name, Mark, Dep, Year: ");
                    roll=sc.nextInt();
                    name=sc.next();
                    mark=sc.nextFloat();
                    dep=sc.next();
                    year=sc.nextInt();
                    list.insertStudent(roll,name,mark,dep,year);
                    break;
                case 2:
                    System.out.print("Enter Roll to delete: ");
                    roll=sc.nextInt();
                    list.deleteStudent(roll);
                    break;
                case 3:
                    System.out.print("Enter Roll to search: ");
                    roll=sc.nextInt();
                    list.searchStudent(roll);
                    break;
                case 4:
                    list.displayStudents();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}