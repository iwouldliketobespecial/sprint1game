import java.util.Scanner;
import java.util.Random;

public class Main {
    public static Person person;

    public static void main(String[] args) {

        String castle = "\uD83C\uDFF0"; // 🏰
        int sizeBoard = 5;

        person = new Person(sizeBoard);
        int step = 0;

        String[][] board = new String[sizeBoard][sizeBoard];
        for (int y = 0; y < sizeBoard; y++) {
            for (int x = 0; x < sizeBoard; x++) {
                board[y][x] = "  ";
            }
        }

        int countMonster = 7;
        Random r = new Random();

        Monster[] arrMonster = new Monster[countMonster + 1];
        int count = 0;

        while (count <= countMonster) {
            Monster test;
            int type = r.nextInt(3); // 0, 1, 2

            if (type == 0) {
                test = new Monster(sizeBoard);        // 🧟
            } else if (type == 1) {
                test = new SmallMonster(sizeBoard);   // 👻
            } else {
                test = new BigMonster(sizeBoard);     // 🧛
            }

            if (board[test.getY()][test.getX()].equals("  ")) {
                board[test.getY()][test.getX()] = test.getImage();
                arrMonster[count] = test;
                count++;
            }
        }

        int castleX = r.nextInt(sizeBoard);
        int castleY = 0;
        board[castleY][castleX] = castle;

        System.out.println("Ты готов начать играть в игру? (Напиши: ДА или НЕТ): ");
        Scanner sc = new Scanner(System.in);
        String answer = sc.nextLine();

        switch (answer) {
            case "ДА":
                System.out.println("Выбери сложность игры (от 1 до 5):");
                int difficultGame = sc.nextInt();
                System.out.println("Выбранная сложность: " + difficultGame);

                while (true) {
                    board[person.getY() - 1][person.getX() - 1] = person.getImage();
                    outputBoard(board, person.getLive());

                    System.out.println("Введите куда будет ходить персонаж (ход возможен только по вертикали и горизонтали на одну клетку);");
                    System.out.println("Координаты персонажа - (x: " + person.getX() + ", y: " + person.getY() + ")");

                    int x = sc.nextInt();
                    int y = sc.nextInt();

                    if (person.moveCorrect(x, y)) {
                        String next = board[y - 1][x - 1];

                        if (next.equals("  ")) {
                            board[person.getY() - 1][person.getX() - 1] = "  ";
                            person.move(x, y);
                            step++;
                            System.out.println("Ход корректный; Новые координаты: " + person.getX() + ", " + person.getY() +
                                    "\nХод номер: " + step);

                        } else if (next.equals(castle)) {
                            System.out.println("Вы прошли игру! \uD83C\uDFC6");
                            break;

                        } else {
                            for (Monster monster : arrMonster) {
                                if (monster.conflictPerson(x, y)) {
                                    if (monster.taskMonster(difficultGame)) {
                                        board[person.getY() - 1][person.getX() - 1] = "  ";
                                        person.move(x, y);
                                        step++;
                                        board[y - 1][x - 1] = "  ";
                                    } else {
                                        person.downLive();
                                        System.out.println("Осталось жизней: " + person.getLive());

                                        if (person.getLive() == 0) {
                                            System.out.println("Последний шанс \u2728");
                                            Random rand = new Random();
                                            int x2 = rand.nextInt(100);
                                            int y2 = rand.nextInt(100);
                                            int trueAnswer = x2 + y2;
                                            System.out.println("Реши пример: " + x2 + " + " + y2 + " = ?");
                                            int ans = sc.nextInt();
                                            if (trueAnswer == ans) {
                                                System.out.println("Верно! Ты победил монстра \uD83D\uDDE1\uFE0F");
                                                person.increaseLive();
                                            } else {
                                                System.out.println("Ты проиграл эту битву! \uD83D\uDC80");
                                                person.downLive();
                                            }
                                        }

                                        if (person.getLive() <= 0) {
                                            System.out.println("Игра окончена! \uD83E\uDEA6");
                                            break;
                                        }
                                    }
                                    break;
                                }
                            }
                        }
                    } else {
                        System.out.println("Некорректный ход");
                    }
                }
                break;

            case "НЕТ":
                System.out.println("Жаль, приходи еще!");
                break;

            default:
                System.out.println("Данные введены некорректно");
        }
    }

    static void outputBoard(String[][] board, int live) {
        String leftBlock = " | ";
        String rightBlock = " |";
        String wall = " + —— + —— + —— + —— + —— + ";

        for (String[] raw : board) {
            System.out.println(wall);
            System.out.print(leftBlock);
            for (int i = 0; i < raw.length; i++) {
                System.out.print(raw[i]);
                if (i < raw.length - 1) {
                    System.out.print(" | ");
                }
            }
            System.out.println(rightBlock);
        }
        System.out.println(wall);

        System.out.println("Количество жизней: " + live + "\n");
    }
}