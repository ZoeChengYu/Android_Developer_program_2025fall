public class sep1104 {
    public static void main(String[] args) {
        int rest;
        int[][] index={{1,1,1,1,1,1,1,1,1},{1,1,0,0,0,0,0,0,1},{1,0,1,0,0,0,0,1,1},{1,0,0,1,0,0,1,1,1},{1,1,1,1,1,1,1,1,1},{1,0,0,1,0,0,1,1,1},{1,0,1,0,0,0,0,1,1},{1,1,0,0,0,0,0,0,1},{1,1,1,1,1,1,1,1,1}};
        for(int j=1;j<10;j++) {
            for (int k = 1; k < 10; k++) {
                if (index[j-1][k-1]==1) {
                    rest = j * k;
                    if (k == 1) {
                        System.out.printf("%dx%d=%1d ", j, k, rest);
                    } else {
                        System.out.printf("%dx%d=%2d ", j, k, rest);
                    }
                } else {
                    if (k == 1) {
                        System.out.printf("      ");
                    } else {
                        System.out.printf("       ");
                    }
                }
            }
            System.out.println();
        }
    }
}
