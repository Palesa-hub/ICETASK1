//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    String[] labels = {"NIKE", "ADIDAS", "REEBOK"};
    String[] quarters = {"Q1", "Q2", "Q3", "Q4"};
    int[][] sales = {{100, 150, 70}, {88, 92, 103}, {75, 45, 90}, {65, 95, 175}};

    int[] total = new int[3];
    int[] minimum = new int[3];
    int[] maximum = new int[3];
    double[] average = new double[3];

    for (int j = 0; j < 3; j++) {
        minimum[j] = sales[0][j];
        maximum[j] = sales[0][j];
    }

    for (int j = 0; j < 3; j++) {
        for (int i = 0; i < 4; i++) {
        total[j] += sales[i][j];


        if (sales[i][j] < minimum[j]) {
            minimum[j] = sales[i][j];
        }
        if (sales[i][j] > maximum[j]) {
            maximum[j] = sales[i][j];
        }
    }
    average[j] = (double) total[j] / 4;
}

    System.out.println("============================================================");
    System.out.println("\t\tULTIMATE SHOE SALES");
    System.out.println("============================================================");
    System.out.printf("%-10s%-10s%-10s%-10s%n", "QUARTER", "NIKE", "ADIDAS", "REEBOK");

    for (int i = 0; i < 4; i++) {

        System.out.printf("%-10s", quarters[i]);

        for (int j = 0; j < 3; j++) {
            System.out.printf("%-10d", sales[i][j]);
        }
        System.out.println();
    }
    System.out.println("======================================================");
    System.out.printf("%-10s%-10d%-10d%-10d%n", "TOTAL:", total[0], total[1], total[2]);
    System.out.printf("%-10s%-10.1f%-10.1f%-10.1f%n", "AVERAGE:", average[0], average[1], average[2]);
    System.out.printf("%-10s%-10d%-10d%-10d%n", "MIN:", minimum[0], minimum[1], minimum[2]);
    System.out.printf("%-10s%-10d%-10d%-10d%n", "MAX:", maximum[0], maximum[1], maximum[2]);
    System.out.println("=======================================================");
}
