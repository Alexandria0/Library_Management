import java.util.ArrayList;
import java.util.Iterator;

public class Library {
    private ArrayList<Book> books;
    private ArrayList<Member> members;

    public Library(){
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    public void addBook(Book book){
        for(Book existing : books){
            if(existing.getId() == book.getId()){
                System.out.println("Cartea exista deja, (nu folosim același id)");
                return;
            }
        }
        books.add(book);
    }
    public void removeBook(int id) {
        Iterator<Book> iterator = books.iterator();

        while (iterator.hasNext()) {
            Book deleteBook = iterator.next();

            if (deleteBook.getId() == id) {

                if (deleteBook.isBorrowed()) {
                    System.out.println("Nu putem sterge cartea! Este imprumutata.");
                    return;
                }

                iterator.remove();
                System.out.println("Cartea a fost stearsa!");
                return;
            }
        }

        System.out.println("Cartea nu a fost gasita!");
    }
    public Book findBooksById(int id){
        for(Book find : books){
            if(find.getId() == id){
                return find;
            }
        }
        return null;
    }
    public void displayAllBooks(){
        for(Book find : books){
            System.out.println(find);
        }
    }
    public void updateBook(int id, String newTitle, String newAuthor){
        for(Book update : books){
            if(update.getId() == id){
                update.setTitle(newTitle);
                update.setAuthor(newAuthor);
                System.out.println("Cartea a fost modificata");
                return;
            }
        }
        System.out.println("Cartea nu a fost găsită");
    }
    public Member findMemberById(int id) {
        for (Member member : members) {
            if (member.getId() == id) {
                return member;
            }
        }

        return null;
    }
    public void borrowBook(int bookId, int memberId) {
        Book book = findBooksById(bookId);
        Member member = findMemberById(memberId);

        if (book == null) {
            System.out.println("Cartea nu a fost gasita!");
            return;
        }

        if (member == null) {
            System.out.println("Membrul nu a fost gasit!");
            return;
        }

        member.borrowBook(book);
    }
    public void returnBook(int bookId, int memberId) {
        Book book = findBooksById(bookId);
        Member member = findMemberById(memberId);

        if (book == null) {
            System.out.println("Cartea nu a fost gasita!");
            return;
        }

        if (member == null) {
            System.out.println("Membrul nu a fost gasit!");
            return;
        }

        member.returnBook(book);
    }
    public void addMember(Member member) {
        for (Member existing : members) {
            if (existing.getId() == member.getId()) {
                System.out.println("Membrul exista deja!");
                return;
            }
        }

        members.add(member);
    }
}
