package pl.library.entity;

public abstract class BorrowerType {

    private int maxBorrows;

    public BorrowerType(int maxBorrows) {
        this.maxBorrows = maxBorrows;
    }

    public int getMaxBorrows() {
        return maxBorrows;
    }
}
