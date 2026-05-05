public class Demo {
    static void main(String[] args) {

        // We can't instantiate interface
        Book book=new Print(2000, "Java", "2nd", "Laiba");
        System.out.println(book.display());
        System.out.println(book.toString());

    }
}
