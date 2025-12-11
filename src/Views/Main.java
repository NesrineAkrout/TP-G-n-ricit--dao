package Views;
import model.User;
import model.Product;
import DAO.UserDAO;
import DAO.ProductDAO;

public class Main {

    public static void main(String[] args) {

    	UserDAO userdao = new UserDAO();
    	ProductDAO productdao = new ProductDAO();

        // Users
    	userdao.add(new User(1, "Nesrine", "nes@example.com"));
    	userdao.add(new User(2, "Ali", "ali@gmail.com"));

        System.out.println("Liste des utilisateurs :");
        userdao.getAll().forEach(System.out::println);

        // Update
        userdao.update(new User(1, "Nesrine A.", "nesrine@gmail.com"));

        System.out.println("\nAprès modification :");
        userdao.getAll().forEach(System.out::println);

        // Products
        productdao.add(new Product(100, "Laptop Dell", 2500));
        productdao.add(new Product(101, "iPhone", 3500));

        System.out.println("\nListe des produits :");
        productdao.getAll().forEach(System.out::println);

        productdao.delete(101);
        System.out.println("\nAprès suppression produit :");
        productdao.getAll().forEach(System.out::println);
    }
}

