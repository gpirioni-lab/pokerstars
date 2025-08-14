package androidx.biometric;

import androidx.annotation.Nullable;
import java.util.Arrays;

class d {

    /* renamed from: a  reason: collision with root package name */
    private final int f1570a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final CharSequence f1571b;

    d(int i10, @Nullable CharSequence charSequence) {
        this.f1570a = i10;
        this.f1571b = charSequence;
    }

    @Nullable
    private static String a(@Nullable CharSequence charSequence) {
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    private boolean d(@Nullable CharSequence charSequence) {
        String a10 = a(this.f1571b);
        String a11 = a(charSequence);
        if ((a10 != null || a11 != null) && (a10 == null || !a10.equals(a11))) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public int b() {
        return this.f1570a;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public CharSequence c() {
        return this.f1571b;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f1570a != dVar.f1570a || !d(dVar.f1571b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f1570a), a(this.f1571b)});
    }
}
