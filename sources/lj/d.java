package lj;

import androidx.annotation.Nullable;

public class d {

    /* renamed from: a  reason: collision with root package name */
    public final a f39284a;

    /* renamed from: b  reason: collision with root package name */
    public final a f39285b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final float f39286a;

        /* renamed from: b  reason: collision with root package name */
        public final String f39287b;

        public a(float f10, @Nullable String str) {
            this.f39286a = f10;
            this.f39287b = str;
        }

        public String toString() {
            return "Dimension{value=" + this.f39286a + ", unit='" + this.f39287b + '\'' + '}';
        }
    }

    public d(@Nullable a aVar, @Nullable a aVar2) {
        this.f39284a = aVar;
        this.f39285b = aVar2;
    }

    public String toString() {
        return "ImageSize{width=" + this.f39284a + ", height=" + this.f39285b + '}';
    }
}
