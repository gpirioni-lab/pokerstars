package lg;

public enum m {
    TLSv1_1,
    TLSv1_2;

    public String toString() {
        return name().replace("_", ".");
    }
}
