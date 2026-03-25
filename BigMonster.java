import java.util.Random;
import java.util.Scanner;

class BigMonster extends Monster {
    private String image = "\uD83E\uDDDB"; // 🧛
    private Random r = new Random();

    BigMonster(int sizeBoard) {
        super(sizeBoard);
    }

    @Override
    public String getImage() {
        return image;
    }

    @Override
    public boolean taskMonster(int difficultGame) {
        if (difficultGame == 1) {
            return super.taskMonster(0);
        } else {
            int x = r.nextInt(10 * (difficultGame - 1), 10 * difficultGame);
            int y = r.nextInt(10 * (difficultGame - 1), 10 * difficultGame);
            int z = r.nextInt(100 * (difficultGame - 1), 100 * difficultGame);
            int trueAnswer = x * y - z;
            System.out.println("Реши пример: " + x + " * " + y + " - " + z + " = ?");
            Scanner sc = new Scanner(System.in);
            int ans = sc.nextInt();
            if (trueAnswer == ans) {
                System.out.println("Верно! Ты победил большого монстра \uD83D\uDDE1\uFE0F");
                return true;
            }
            System.out.println("Ты проиграл эту битву! \uD83D\uDC80");
            return false;
        }
    }
}