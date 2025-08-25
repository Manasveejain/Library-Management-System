package  college;
import java.util.Scanner;

public  class Students {
    Scanner input = new Scanner(System.in);
    Student [] theStudents = new Student[50];
    public  static  int count =0;
    //Method 1
    // add students
    public  void addStudents(Student s)
    {
        for( int i=0; i<count ; i++)
        {
            if(s.regNum.equalsIgnoreCase(theStudents[i].regNum))
            {
                System.out.println("Student of Reg no."+s.regNum+"is Already Registered.");
                return;
            }
        }
        if( count<= 50)
        {
            theStudents[count]=s;
            count++;
        }
    }

    //Method 2
    //displaying all students
    public  void showAllStudents()
    {
        System.out.println("Student Name\t\tReg No.");
        for(int i=0; i< count ;i++)
        {
            System.out.println(theStudents[i].studentName+"\t\t"+theStudents[i].regNum);

        }
    }

    //Method 3
    // to check student
    public int isStudent()
    {
        System.out.println("Enter Reg Number");
        String regNum = input.nextLine();
        for( int i=0 ; i<count ; i++)
        {
            if(theStudents[i].regNum.equalsIgnoreCase(regNum))
                return i;
        }
        System.out.println("Student is not Registered");
        System.out.println("Get Registered First");
        return -1;
    }

    //Method 4
    // to check out books
    public void checkOutBooks(books book)
    {
         int studentIndex = this.isStudent();
         if(studentIndex!= -1)
         {
             System.out.println("Checking out");
             book.showAllBooks();
             book b= book.checkOutBook();
             System.out.println("Checking out");
             if(b!= null) {
                 if (theStudents[studentIndex].bookCount <= 3) {
                     System.out.println("Adding book");
                     theStudents[studentIndex].borrowedBooks[theStudents[studentIndex].bookCount] = b;
                     theStudents[studentIndex].bookCount++;
                     return;
                 } else {
                     System.out.println("Student can not Borrow more than 3 Books.");
                     return;
                 }
             }
             System.out.println("Book is not Available");
         }
    }

    //Method 5
    // to add book
    public  void checkInBook(books book)
    {
        int studentIndex = this.isStudent();
        if(studentIndex!= -1){
            System.out.println("Sno.\t\tBook Name\t\tAuthors name");
            Student s = theStudents[studentIndex];

            for( int i=0 ; i<s.bookCount;i++)
            {
                System.out.println(
                        s.borrowedBooks[i].Sno+"\t\t\t"+
                                s.borrowedBooks[i].bookName+"\t\t\t"+
                                s.borrowedBooks[i].authorsName);
            }
            System.out.println("Enter serial number of Book to be checked in");
            int sNO = input.nextInt();
            for( int i=0 ;i< count;i++)
            {
                if(sNO==s.borrowedBooks[i].Sno)
                {
                    book.checkInBook(s.borrowedBooks[i]);
                    s.borrowedBooks[i]=null;
                    return;
                }
            }
            System.out.println("Book of Serial no."+sNO+"not Found");
        }
    }
}





















