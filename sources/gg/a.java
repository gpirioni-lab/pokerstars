package gg;

public enum a {
    Single(1),
    DefaultGroup(10),
    HeavyGroup(25);
    
    private int code;

    private a(int i10) {
        this.code = i10;
    }

    public int getCode() {
        return this.code;
    }
}
