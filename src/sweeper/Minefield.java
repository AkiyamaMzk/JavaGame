package sweeper;

import java.util.Random;

public class Minefield {
    private int rows;
    private int cols;
    private int mineNums;
    private boolean[] isMine;
    private int[] adjacentMines;//每个格子的数字
    private int firstButton=-1;

    public int getFirstButton() {
        return firstButton;
    }

    public Minefield(int rows, int cols, int mineNums) {
        this.rows=rows;
        this.cols=cols;
        this.mineNums=mineNums;
        isMine=new boolean[rows*cols];
        adjacentMines=new int[rows*cols];
        generateMines();  // 生成地雷
        calculateAdjacentMines();  // 计算周围的地雷数量
    }
    public Minefield(){
        this(12,16,40);
    }
    public void generateMines(){
        Random random=new Random();
        int mineCount=0;
        while (mineCount<mineNums){
            int randomIndex=random.nextInt(rows * cols);
            if(!isMine[randomIndex]) {
                isMine[randomIndex]=true;
                mineCount++;
            }
        }
    }
    public void calculateAdjacentMines() {
        for (int i = 0; i < rows * cols; i++) {
            if (isMine[i]) {
                continue;
            }
            int row = i / cols;
            int col = i % cols;
            int mineCount = 0;

            for (int r = -1; r <= 1; r++) {
                for (int c = -1; c <= 1; c++) {
                    int newRow = row + r;
                    int newCol = col + c;
                    if (newRow >= 0 && newRow < rows && newCol >= 0 && newCol < cols) {
                        int newIndex = newRow * cols + newCol;
                        if (isMine[newIndex]) {
                            mineCount++;
                        }
                    }
                }
            }
            adjacentMines[i] = mineCount;
            if (firstButton==-1&&mineCount==0&&i>rows*cols/3) firstButton=i;
        }
    }

    public int getAdjacentMines(int index) {
        return adjacentMines[index];
    }
    public boolean isMine(int index) {
        return isMine[index];
    }
}
