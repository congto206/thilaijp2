import DAO.NationalDAO;
import DAO.PlayerDAO;
import MODEL.National;
import MODEL.Player;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PlayerDAO dao = new PlayerDAO();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Add Player");
            System.out.println("2. Delete Player");
            System.out.println("3. Show All Players");
            System.out.println("4. Find Player by Name");
            System.out.println("5. Show Top 10 Players");
            System.out.println("6. Add National");
            System.out.println("7. Delete National");

            System.out.println("0. Exit");
            System.out.print("Choose: ");
            while (!scanner.hasNextInt()) {
                System.out.println("⚠️ Invalid input. Please enter a number:");
                scanner.next(); // bỏ dữ liệu sai
            }
            int choice = scanner.nextInt();
            scanner.nextLine(); // tiêu thụ ký tự Enter


            try {
                switch (choice) {
                    case 1:
                        System.out.print("Name: ");
                        String name = scanner.next();
                        System.out.print("Score: ");
                        int score = scanner.nextInt();
                        System.out.print("Level: ");
                        int level = scanner.nextInt();
                        System.out.print("NationalId: ");
                        int nationId = scanner.nextInt();
                        dao.insertPlayer(new Player(name, score, level, nationId));
                        break;
                    case 2:
                        System.out.print("Enter PlayerId to delete: ");
                        dao.deletePlayer(scanner.nextInt());
                        break;
                    case 3:
                        dao.displayAll();
                        break;
                    case 4:
                        System.out.print("Enter name to search: ");
                        dao.searchByName(scanner.next());
                        break;
                    case 5:
                        dao.displayTop10();
                        break;
                    case 6:
                        System.out.print("Enter national name: ");
                        scanner.nextLine(); // consume newline
                        String nationalName = scanner.nextLine();
                        new NationalDAO().insertNational(new National(nationalName));
                        break;
                    case 7:
                        System.out.print("Enter national ID to delete: ");
                        int nid = scanner.nextInt();
                        new NationalDAO().deleteNational(nid);
                        break;

                    case 0:
                        return;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}