public class sep1105 {
    public static void main(String[] args) {
        int [][] mux=new int [10][];
        for(int i=0;i<10;i++){
            mux[i]=new int [i+1];
        }
        int unit=0;
        for(int i=0;i<mux.length;i++){
            for (int j=0;j<mux[i].length;j++){
                mux[i][j]=++unit;
                System.out.printf("ary(%d,%d)=%2d ",i,j,mux[i][j]);
            }
            System.out.println();
        }

    }
}
