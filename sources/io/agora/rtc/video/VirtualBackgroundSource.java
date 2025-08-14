package io.agora.rtc.video;

public class VirtualBackgroundSource {
    public static final int BACKGROUND_COLOR = 1;
    public static final int BACKGROUND_IMG = 2;
    public int backgroundSourceType;
    public int color;
    public String source;

    public VirtualBackgroundSource(int i10, int i11, String str) {
        this.backgroundSourceType = i10;
        this.color = i11;
        this.source = str;
    }

    public VirtualBackgroundSource() {
        this.backgroundSourceType = 1;
        this.color = FlexItem.MAX_SIZE;
        this.source = "";
    }
}
