import java.util.Random;
import java.util.Scanner;

class SmallMonster extends Monster {
    private String image = "\uD83D\uDC7B"; // 👻

    SmallMonster(int sizeBoard) {
        super(sizeBoard);
    }

    @Override
    public String getImage() {
        return image;
    }

    @Override
    public boolean taskMonster(int difficultGame) {
        System.out.println("\nМини-игра камень, ножницы, бумага 🎮");

        int playerWins = 0;
        int monsterWins = 0;
        Random rand = new Random();
        Scanner sc = new Scanner(System.in);

        String[] emoji = {"🪨", "✂️", "📄"};
        String[] names = {"камень", "ножницы", "бумага"};

        System.out.println("До двух побед. Поехали!\n");

        while (playerWins < 2 && monsterWins < 2) {
            System.out.print("Выбери (1 - 🪨 камень, 2 - ✂️ ножницы, 3 - 📄 бумага): ");
            int player = sc.nextInt();
            int monster = rand.nextInt(3) + 1;

            System.out.println("Ты: " + emoji[player-1] + " " + names[player-1] +
                    ", Монстр: " + emoji[monster-1] + " " + names[monster-1]);

            if (player == monster) {
                System.out.println("Пока что ничья!");
            } else if (
                    (player == 1 && monster == 2) ||
                            (player == 2 && monster == 3) ||
                            (player == 3 && monster == 1)
            ) {
                System.out.println("Ты выиграл раунд!");
                playerWins++;
            } else {
                System.out.println("Маленький монстр выиграл раунд!");
                monsterWins++;
            }

            System.out.println("Счёт: Ты " + playerWins + " : " + monsterWins + " Монстр\n");
        }

        if (playerWins >= 2) {
            System.out.println("Ты победил, маленький монстр повержен! 🏆");
            return true;
        } else {
            System.out.println("Ты проиграл, маленький монстр атакует. 💀 ");
            Main.person.downLive();
            System.out.println("Осталось жизней: " + Main.person.getLive());
            return false;
        }
    }
}