package ao;

import java.util.Arrays;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0007\n\u0002\u0010\u0019\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0002J\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0002J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0005H\u0016J\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0017\u001a\u00020\u0007H\u0016J\b\u0010\u0018\u001a\u00020\u0005H\u0016R\u0016\u0010\u001b\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001c¨\u0006 "}, d2 = {"Lao/h0;", "Lao/p0;", "", "firstEscapedChar", "currentSize", "", "string", "", "d", "expected", "e", "oldSize", "additional", "f", "", "value", "writeLong", "", "char", "a", "text", "c", "b", "g", "toString", "", "[C", "array", "I", "size", "<init>", "()V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
public final class h0 implements p0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private char[] f41191a = i.f41193a.b();

    /* renamed from: b  reason: collision with root package name */
    private int f41192b;

    private final void d(int i10, int i11, String str) {
        int i12;
        int length = str.length();
        while (i10 < length) {
            int f10 = f(i11, 2);
            char charAt = str.charAt(i10);
            if (charAt < w0.a().length) {
                byte b10 = w0.a()[charAt];
                if (b10 == 0) {
                    i12 = f10 + 1;
                    this.f41191a[f10] = (char) charAt;
                } else {
                    if (b10 == 1) {
                        String str2 = w0.b()[charAt];
                        int f11 = f(f10, str2.length());
                        str2.getChars(0, str2.length(), this.f41191a, f11);
                        i11 = f11 + str2.length();
                        this.f41192b = i11;
                    } else {
                        char[] cArr = this.f41191a;
                        cArr[f10] = '\\';
                        cArr[f10 + 1] = (char) b10;
                        i11 = f10 + 2;
                        this.f41192b = i11;
                    }
                    i10++;
                }
            } else {
                i12 = f10 + 1;
                this.f41191a[f10] = (char) charAt;
            }
            i11 = i12;
            i10++;
        }
        int f12 = f(i11, 1);
        this.f41191a[f12] = '\"';
        this.f41192b = f12 + 1;
    }

    private final void e(int i10) {
        f(this.f41192b, i10);
    }

    private final int f(int i10, int i11) {
        int i12 = i11 + i10;
        char[] cArr = this.f41191a;
        if (cArr.length <= i12) {
            this.f41191a = Arrays.copyOf(cArr, m.d(i12, i10 * 2));
        }
        return i10;
    }

    public void a(char c10) {
        e(1);
        char[] cArr = this.f41191a;
        int i10 = this.f41192b;
        this.f41192b = i10 + 1;
        cArr[i10] = c10;
    }

    public void b(@NotNull String str) {
        e(str.length() + 2);
        char[] cArr = this.f41191a;
        int i10 = this.f41192b;
        int i11 = i10 + 1;
        cArr[i10] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i11);
        int i12 = length + i11;
        int i13 = i11;
        while (i13 < i12) {
            char c10 = cArr[i13];
            if (c10 >= w0.a().length || w0.a()[c10] == 0) {
                i13++;
            } else {
                d(i13 - i11, i13, str);
                return;
            }
        }
        cArr[i12] = '\"';
        this.f41192b = i12 + 1;
    }

    public void c(@NotNull String str) {
        int length = str.length();
        if (length != 0) {
            e(length);
            str.getChars(0, str.length(), this.f41191a, this.f41192b);
            this.f41192b += length;
        }
    }

    public void g() {
        i.f41193a.a(this.f41191a);
    }

    @NotNull
    public String toString() {
        return new String(this.f41191a, 0, this.f41192b);
    }

    public void writeLong(long j10) {
        c(String.valueOf(j10));
    }
}
