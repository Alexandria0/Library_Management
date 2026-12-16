
public class Book {
    private int id;
    private String title;
    private String author;
    private int year_publication;
    private boolean borrowed;
    private Member borrowedBy;

    public Book(int id, String title, String author, int year_publication, boolean borrowed){
        this.id = id;
        this.title = title;
        this.author = author;
        this.year_publication = year_publication;
        this.borrowed = borrowed;
        this.borrowedBy = null;
    }
    public Book(int id, String title, String author, int year_publication) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year_publication = year_publication;
        this.borrowed = false;
        this.borrowedBy = null;
    }
    public int getId(){
        return this.id;
    }
    public String getTitle(){
        return this.title;
    }
    public String getAuthor(){
        return this.author;
    }
    public int getYear_publication(){
        return this.year_publication;
    }
    public boolean isBorrowed(){
        return this.borrowed;
    }
    public Member getBorrowedBy() {
        return borrowedBy;
    }
    public void setTitle(String title){
        this.title = title;
    }
    public void setAuthor(String author){
        this.author = author;
    }
    public void setYear_publication(int year_publication){
        this.year_publication = year_publication;
    }

    public boolean borrowBook(Member member) {
        if (this.borrowed) {
            System.out.println("Cartea este deja imprumutata!");
            return false;
        }

        this.borrowed = true;
        this.borrowedBy = member;

        System.out.println("Cartea a fost imprumutata!");
        return true;
    }
    public boolean returnBook(Member member) {
        if (!this.borrowed) {
            System.out.println("Cartea nu este imprumutata!");
            return false;
        }

        if (this.borrowedBy != member) {
            System.out.println("Aceasta carte apartine altui imprumut!");
            return false;
        }

        this.borrowed = false;
        this.borrowedBy = null;

        System.out.println("Cartea a fost returnata!");
        return true;
    }
    @Override
    public String toString(){
        return this.title + " " + this.author + " " + this.year_publication + " " + this.borrowed;
    }
}
