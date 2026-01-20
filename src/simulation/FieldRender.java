package simulation;

import entities.Entity;

public class FieldRender {
    private Field field;
    private int n, m;
    
    // ANSI цвета для красивого вывода
    private static final String RESET = "\u001B[0m";
    private static final String GREEN_BG = "\u001B[42m";
    private static final String BLUE_BG = "\u001B[44m";
    private static final String GRAY_BG = "\u001B[47m";
    private static final String YELLOW_BG = "\u001B[43m";
    private static final String RED_BG = "\u001B[41m";
    private static final String WHITE = "\u001B[37m";

    public FieldRender(Field field, int n, int m) {
        this.field = field;
        this.n = n;
        this.m = m;
    }

    public void printField() {
        clearConsole();
        printTopBorder();
        
        for (int y = m - 1; y >= 0; y--) {
            printRow(y);
        }
        
        printBottomBorder();
        printLegend();
    }
    
    private void printTopBorder() {
        System.out.print("╔");
        for (int x = 0; x < n; x++) {
            System.out.print("══");
        }
        System.out.println("╗");
    }
    
    private void printBottomBorder() {
        System.out.print("╚");
        for (int x = 0; x < n; x++) {
            System.out.print("══");
        }
        System.out.println("╝");
    }
    
    private void printRow(int y) {
        System.out.print("║");
        for (int x = 0; x < n; x++) {
            Point point = new Point(x, y);
            Entity entity = field.getEntity(point);
            
            if (entity == null) {
                // Пустая клетка
                System.out.print(GREEN_BG + "  " + RESET);
            } else {
                // Клетка с сущностью
                String icon = entity.getIcon();
                String color = getColorForEntity(entity);
                System.out.print(color + icon + RESET);
            }
        }
        System.out.println("║");
    }
    
    private String getColorForEntity(Entity entity) {
        String name = entity.getName().toLowerCase();
        
        if (name.contains("wolf") || name.contains("волк") || name.contains("predator")) {
            return RED_BG;
        } else if (name.contains("rabbit") || name.contains("кролик") || name.contains("herbivore")) {
            return YELLOW_BG;
        } else if (name.contains("rock") || name.contains("камень")) {
            return GRAY_BG;
        } else if (name.contains("tree") || name.contains("дерево")) {
            return BLUE_BG;
        } else if (name.contains("grass") || name.contains("трава")) {
            return GREEN_BG;
        }
        
        return RESET;
    }
    
    private void printLegend() {
        System.out.println("\n📊 Легенда:");
        System.out.println(RED_BG + WHITE + " 🐺 " + RESET + " - Хищник (Волк)");
        System.out.println(YELLOW_BG + WHITE + " 🐰 " + RESET + " - Травоядное (Кролик)");
        System.out.println(GRAY_BG + WHITE + " \uD83D\uDDFF " + RESET + " - Камень");
        System.out.println(BLUE_BG + WHITE + " 🌲 " + RESET + " - Дерево");
        System.out.println(GREEN_BG + "  " + RESET + " - Пустая клетка");
    }
    
    private void clearConsole() {
        // Для Windows
        try {
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        } catch (Exception e) {
            // Если не получилось - просто выводим переносы строк
            System.out.print("\033[H\033[2J");
            System.out.flush();
        }
    }
    
    public void printFieldSimple() {
        // Простой вариант без цветов для терминалов без поддержки ANSI
        System.out.println("\n" + "=".repeat(n * 2 + 2));
        
        for (int y = m - 1; y >= 0; y--) {
            System.out.print("|");
            for (int x = 0; x < n; x++) {
                Point point = new Point(x, y);
                Entity entity = field.getEntity(point);
                
                if (entity == null) {
                    System.out.print("  ");
                } else {
                    System.out.print(entity.getIcon() + " ");
                }
            }
            System.out.println("|");
        }
        
        System.out.println("=".repeat(n * 2 + 2));
    }
}
