package simulation;

import entities.Entity;
import entities.creatures.Creature;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.Scanner;

public class Simulation {
    private Field field;
    private FieldRender fieldRenderer;
    private int n, m;
    private int movesCount = 0;
    private boolean isRunning = false;

    public void nextTurn() {

    }

    public void startSimulation(int n, int m) {
        initActions();
        isRunning = true;

        while (isRunning) {
            System.out.println("Ход номер: " + movesCount);
            fieldRenderer.printField();
            turnActions();
            movesCount++;
            try {
                Thread.sleep(2000); // пауза 1 секунда (1000 мс)
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void pauseSimulation() {
        isRunning = false;
    }

    // Actions

    public void initField(int n, int m) {
        Field field = new Field(n, m);
        this.n = n;
        this.m = m;
        this.field = field;
    }

    public void initActions() {
        movesCount = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите длину и ширину поля через пробел:");
        String rawInput = sc.nextLine();
        List<Integer> nums = validateInput(rawInput);
        while (nums == null) {
            System.out.println("Введите длину и ширину поля через пробел:");
            rawInput = sc.nextLine();
            nums = validateInput(rawInput);
        }

        initField(nums.getFirst(), nums.getLast());

        this.fieldRenderer = new FieldRender(this.field, n, m);
    }

    public List<Integer> validateInput(String rawInput) {
        try {
            String[] nums = rawInput.trim().split("\\s+"); // один или больше пробелов
            if (nums.length < 2) {
                System.out.println("Введите два числа через пробел!");
                return null;
            }

            int n = Integer.parseInt(nums[0]);
            int m = Integer.parseInt(nums[1]);

            if (n <= 0 || m <= 0) {
                System.out.println("Введите числа которые больше 0");
                return null;
            }

            List<Integer> res = new ArrayList<>();
            res.add(n);
            res.add(m);
            return res;

        } catch (NumberFormatException e) {
            System.out.println("Ошибка при вводе чисел!");
            return null;
        }
    }

    public void turnActions() {
        Map<Point, Creature> creatures = field.getCreaturesWithPoints();
        for (Point point : creatures.keySet()) {
            creatures.get(point).makeMove(field, point);
        }
    }
}
