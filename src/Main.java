import dao.PlayerDAO;
import dao.NationalDAO;
import entity.Player;
import entity.National;

public class Main {
    public static void main(String[] args) {

        PlayerDAO playerDAO = new PlayerDAO();
        NationalDAO nationalDAO = new NationalDAO();

        // ===== TEST NATIONAL =====
        National n1 = new National(0, "Vietnam");
        nationalDAO.insertNational(n1);

        // ===== TEST PLAYER =====
        Player p1 = new Player(0, 1, "Nam", 1000, 5);
        playerDAO.insertPlayer(p1);

        // ===== DISPLAY ALL =====
        System.out.println("=== All Players ===");
        playerDAO.displayAll();

        // ===== FIND BY NAME =====
        System.out.println("=== Find Player ===");
        playerDAO.findByName("Nam");

        // ===== TOP 10 =====
        System.out.println("=== Top 10 ===");
        playerDAO.displayTop10();

    }
}