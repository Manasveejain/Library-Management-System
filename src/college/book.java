package college;
import  java.util.*;
public class book {
    public int Sno;
    public String bookName;
    public String authorsName;
    public int bookQty;
    public int bookQtyCopy;
    Scanner input = new Scanner(System.in);

    public book() {

        System.out.println("Enter serial no. of Book: ");
        this.Sno = input.nextInt();
        input.nextLine();
        System.out.println("Enter Book name: ");
        this.bookName = input.nextLine();

        System.out.println("Enter Author's Name: ");
        this.authorsName = input.nextLine();

        System.out.println("Enter Quantity of Books: ");
        this.bookQty = input.nextInt();
        bookQtyCopy = this.bookQty;
    }
}


