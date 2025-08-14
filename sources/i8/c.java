package i8;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\u0018\u0000 \r2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002J\u0006\u0010\u000b\u001a\u00020\nR\"\u0010\u0011\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0014\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R(\u0010\u0019\u001a\u0004\u0018\u00010\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@BX\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R(\u0010\u001b\u001a\u0004\u0018\u00010\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@BX\u000e¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018¨\u0006\u001e"}, d2 = {"Li8/c;", "", "", "string", "", "", "b", "message", "", "a", "", "g", "I", "e", "()I", "i", "(I)V", "start", "c", "h", "end", "<set-?>", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "title", "d", "link", "<init>", "()V", "messaging_ui_release"}, k = 1, mv = {1, 6, 0})
public final class c {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f18526e = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private int f18527a = -1;

    /* renamed from: b  reason: collision with root package name */
    private int f18528b = -1;

    /* renamed from: c  reason: collision with root package name */
    private String f18529c;

    /* renamed from: d  reason: collision with root package name */
    private String f18530d;

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u0007¨\u0006\r"}, d2 = {"Li8/c$a;", "", "", "BRACKET_CHARACTER_LENGTH", "I", "", "EMPTY_STRING", "Ljava/lang/String;", "HTTPS_STRING", "HTTP_STRING", "MIDDLE_BRACKETS", "<init>", "()V", "messaging_ui_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final List<Integer> b(String str) {
        ArrayList arrayList = new ArrayList();
        int i10 = 5;
        while (i10 <= (str.length() - 5) - 2) {
            int i11 = i10 + 2;
            if (Intrinsics.a("](", str.substring(i10, i11))) {
                arrayList.add(Integer.valueOf(i10));
                i10 = i11;
            } else {
                i10++;
            }
        }
        return arrayList;
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x001e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(@org.jetbrains.annotations.NotNull java.lang.String r7) {
        /*
            r6 = this;
            int r0 = r6.f18527a
            int r1 = r6.f18528b
            java.lang.String r7 = r7.substring(r0, r1)
            java.util.List r0 = r6.b(r7)
            int r1 = r7.length()
            r2 = 5
            int r1 = r1 - r2
            r3 = 1
            int r1 = r1 - r3
            java.util.Iterator r0 = r0.iterator()
        L_0x0018:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x004f
            java.lang.Object r4 = r0.next()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.String r5 = r7.substring(r2, r4)
            r6.f18529c = r5
            int r4 = r4 + 2
            java.lang.String r4 = r7.substring(r4, r1)
            r6.f18530d = r4
            if (r4 != 0) goto L_0x003d
            java.lang.String r7 = ""
            r6.f18530d = r7
            goto L_0x004f
        L_0x003d:
            java.lang.String r5 = "http://"
            boolean r4 = kotlin.text.r.P(r4, r5, r3)
            if (r4 != 0) goto L_0x004f
            java.lang.String r4 = r6.f18530d
            java.lang.String r5 = "https://"
            boolean r4 = kotlin.text.r.P(r4, r5, r3)
            if (r4 == 0) goto L_0x0018
        L_0x004f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i8.c.a(java.lang.String):void");
    }

    public final int c() {
        return this.f18528b;
    }

    public final String d() {
        return this.f18530d;
    }

    public final int e() {
        return this.f18527a;
    }

    public final String f() {
        return this.f18529c;
    }

    public final boolean g() {
        int i10 = this.f18527a;
        return i10 != -1 && this.f18528b > i10 && !TextUtils.isEmpty(this.f18529c) && !TextUtils.isEmpty(this.f18530d);
    }

    public final void h(int i10) {
        this.f18528b = i10;
    }

    public final void i(int i10) {
        this.f18527a = i10;
    }
}
