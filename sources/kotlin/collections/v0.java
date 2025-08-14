package kotlin.collections;

public final class v0 {
    public static final void a(int i10, int i11) {
        boolean z10;
        String str;
        if (i10 <= 0 || i11 <= 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            if (i10 != i11) {
                str = "Both size " + i10 + " and step " + i11 + " must be greater than zero.";
            } else {
                str = "size " + i10 + " must be greater than zero.";
            }
            throw new IllegalArgumentException(str.toString());
        }
    }
}
