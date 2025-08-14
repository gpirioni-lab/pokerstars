package ug;

public enum c {
    OFF(0),
    ERROR(1),
    DEBUG(2),
    VERBOSE(3);
    
    private int level;

    private c(int i10) {
        this.level = i10;
    }

    public int getLevel() {
        return this.level;
    }
}
