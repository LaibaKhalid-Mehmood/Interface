public class Print implements Book{

    int price;
    String name;
    String edition;
    String author;

    Print(int price, String name, String edition, String author) {
        this.price = price;
        this.name = name;
        this.edition = edition;
        this.author = author;
    }

    @Override
    public String display(){
        return "Details of the Book";
    }

    @Override
    public String toString() {
        return "Price:" +price + " " + " Name:" + name + " " + " Edition:" + edition + " " + " Author:" + author;
    }




}
