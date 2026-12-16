import java.util.ArrayList;

public class Member {
    private int id;
    private String name;
    private String email;
    private ArrayList<Book> borrowedBooks;

    public Member(int id, String name, String email){
        this.id = id;
        this.name = name;
        this.email = email;
        this.borrowedBooks = new ArrayList<>();
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getEmail(){
        return email;
    }
    public ArrayList<Book> getBorrowedBooks(){
        return new ArrayList<>(borrowedBooks);
    }

    public void borrowBook(Book book) {
        if (book.borrowBook(this)) {
            borrowedBooks.add(book);
        }
    }
    public void returnBook(Book book) {
        if (borrowedBooks.contains(book)) {
            if (book.returnBook(this)) {
                borrowedBooks.remove(book);
            }
        } else {
            System.out.println("Acest membru nu a imprumutat aceasta carte!");
        }
    }
    public void displayBorrowedBooks(){
        if(borrowedBooks.isEmpty()){
            System.out.println("Membrul nu are carti imprumutate.");
        } else {
            for(Book book : borrowedBooks){
                System.out.println(book);
            }
        }
    }
}
