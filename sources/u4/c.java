package u4;

public enum c {
    JSON(".json"),
    ZIP(".zip");
    
    public final String extension;

    private c(String str) {
        this.extension = str;
    }

    public String tempExtension() {
        return ".temp" + this.extension;
    }

    public String toString() {
        return this.extension;
    }
}
