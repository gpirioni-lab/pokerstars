package io.agora.rtc.video;

public class WatermarkOptions {
    public Rectangle positionInLandscapeMode = new Rectangle();
    public Rectangle positionInPortraitMode = new Rectangle();
    public boolean visibleInPreview = true;

    public static class Rectangle {
        public int height;
        public int width;

        /* renamed from: x  reason: collision with root package name */
        public int f38870x;

        /* renamed from: y  reason: collision with root package name */
        public int f38871y;

        public Rectangle() {
            this.f38870x = 0;
            this.f38871y = 0;
            this.width = 0;
            this.height = 0;
        }

        public Rectangle(int i10, int i11, int i12, int i13) {
            this.f38870x = i10;
            this.f38871y = i11;
            this.width = i12;
            this.height = i13;
        }
    }
}
