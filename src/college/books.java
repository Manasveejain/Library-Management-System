package college;
import java.awt.desktop.SystemEventListener;
import java.util.*;
public class books {
    book[] theBooks = new book[50];
    public static int count;
    Scanner input = new Scanner(System.in);

    //Method 1
    // to compare books
    public int compareBookObjects(book b1, book b2) {
        if (b1.bookName.equalsIgnoreCase(b2.bookName)) {
            System.out.println("Book of this name already exists");
            return 0;
        }

        if (b1.Sno == b2.Sno) {
            System.out.println("Book of this Sno. already exists.");
            return 0;
        }
        return 1;
    }
    // Method 2
    // to add Books
    public void addBook(book b) {
        for (int i = 0; i < count; i++) {
            if (this.compareBookObjects(b, this.theBooks[i]) == 0)
                return;

        }
        if (count < 50) {
            theBooks[count] = b;
            count++;
        } else {
            System.out.println("No Space to Add more books");
        }
    }
    //Method 3
    // to search book by serial number
    public void searchBySno() {
        System.out.println("\t\t\t\tSEARCH BY SERIAL NUMBER\n");

        int sNo;
        System.out.println("Enter the serial no. of Book");
        sNo = input.nextInt();

        int flag = 0;

        System.out.println("Sno.\t\tName\t\tAuthor\t\tAvailable Qty\t\tTotal Qty");

        for (int i = 0; i < count; i++) {
            if (sNo == theBooks[i].Sno) {
                System.out.println(theBooks[i].Sno + "\t\t"
                        + theBooks[i].bookName + "\t\t" + theBooks[i].authorsName + "\t\t" +
                        theBooks[i].bookQtyCopy + "\t\t" + theBooks[i].bookQty);
                flag++;
                return;
            }
        }
        if (flag == 0)
            System.out.println("No Book for Serial No" + sNo + "Found");

    }
    //Method 4
    // to search by author name
    public void searchByAuthorName() {
        System.out.println("\t\t\t\tSEARCH BY AUTHOR'S NAME\n");
        input.nextLine();
        System.out.println("Enter Author's Name:");
        String authorName = input.nextLine();

        int flag = 0;
        System.out.println("Sno.\t\tName\t\tAuthor\t\tAvailable Qty\t\tTotal Qty");
        for (int i = 0; i < count; i++) {
            if (authorName.equalsIgnoreCase(theBooks[i].authorsName)) {
                System.out.println(theBooks[i].Sno + "\t\t"
                        + theBooks[i].bookName + "\t\t" + theBooks[i].authorsName + "\t\t" +
                        theBooks[i].bookQtyCopy + "\t\t" + theBooks[i].bookQty);
                flag++;
            }
        }
        if (flag == 0)
            System.out.println("No Books of" + authorName + "Found");

    }
    //Method 5
    // to show all books
    public void showAllBooks() {
        System.out.println("\t\t\t\tSHOWING ALL BOOKS\n");

        System.out.println("Sno.\t\tName\t\tAuthor\t\tAvailable Qty\t\tTotal Qty");
        for (int i = 0; i < count; i++) {
            System.out.println(theBooks[i].Sno + "\t\t"
                    + theBooks[i].bookName + "\t\t" +
                    theBooks[i].authorsName + "\t\t" +
                    theBooks[i].bookQtyCopy + "\t\t" +
                    theBooks[i].bookQty);
        }
    }
    // Method 6
    // to edit book
    public void upgradeBookQty()
    {
        System.out.println("\t\t\t\tUPGRADE QUANTITY OF A BOOK\n");
        System.out.println("Enter serial no. of Book");
        int sNo = input.nextInt();

        for( int i=0;i< count ;i++)
        {
            if(sNo == theBooks[i].Sno)
            {
                System.out.println("Enter no. of Books to Added:");
                int addingQty= input.nextInt();
                theBooks[i].bookQty+= addingQty;
                theBooks[i].bookQty+=addingQty;

                return;
            }
        }
    }
    //Method 7
    // to create menu
    public void dispMenu()
    {
        System.out.println(
                "----------------------------------------------------------------------------------------------------------");
        System.out.println("Press 0 to Exit Application.");
        System.out.println("Press 1 to Add new Book.");
        System.out.println("Press 2 to Upgrade Quantity of a book");
        System.out.println("Press 3 to search a Book");
        System.out.println("Press 4 to show all Books");
        System.out.println("Press 5 to Register student");
        System.out.println("Press 6 to show all register student");
        System.out.println("Press 7 to check out Book");
        System.out.println("Press 8 to check in Book");
        System.out.println(
                "-------------------------------------------------------------------------------------------------------");


    }
    public int isAvailable(int sNo)
    {
        for(int i=0 ; i<count ; i++)
        {
            if(sNo == theBooks[i].Sno)
            {
                if( theBooks[i].bookQtyCopy>0)
                {
                    System.out.println("Book is Available.");
                            return i;
                }
                System.out.println("Book is Unavailable");
                return -1;
            }
        }
        System.out.println("No Books of serial number"+ "Available in college.book.Library");
        return -1;
    }
    public book checkOutBook()
    {
        System.out.println("Enter serial No of Book to be Checked Out.");
        int sNO = input.nextInt();

        int bookIndex= isAvailable(sNO);
            if(bookIndex!=-1)
            {
                theBooks[bookIndex].bookQtyCopy--;
                return theBooks[bookIndex];
            }
        return  null;
    }
    public  void checkInBook(book b)
    {
        for( int i=0; i< count; i++)
        {
            if(b.equals(theBooks[i]))
            {
                theBooks[i].bookQtyCopy++;
                return;
            }
        }
    }
}