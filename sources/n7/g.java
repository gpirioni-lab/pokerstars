package n7;

import android.content.ContentValues;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import s9.m;

@Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000\u001a\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003¨\u0006\u0007"}, d2 = {"Landroid/content/ContentValues;", "messageValues", "a", "Lq7/c;", "command", "", "b", "infra_release"}, k = 2, mv = {1, 6, 0})
public final class g {
    public static final ContentValues a(@NotNull ContentValues contentValues) {
        m a10 = f.f17122g.a();
        contentValues.put("encryptVer", Integer.valueOf(a10.ordinal()));
        String asString = contentValues.getAsString("text");
        if (asString != null) {
            contentValues.put("text", e.b(a10, asString));
        }
        String asString2 = contentValues.getAsString(TtmlNode.TAG_METADATA);
        if (asString2 != null) {
            contentValues.put(TtmlNode.TAG_METADATA, e.b(a10, asString2));
        }
        return contentValues;
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [q7.b] */
    /* JADX WARNING: type inference failed for: r1v6, types: [q7.d] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void b(@org.jetbrains.annotations.NotNull q7.c r3) {
        /*
            int r0 = r3.b()
            r1 = 0
            if (r0 == 0) goto L_0x003f
            r2 = 1
            if (r0 == r2) goto L_0x002c
            r2 = 2
            if (r0 == r2) goto L_0x000e
            goto L_0x0051
        L_0x000e:
            boolean r0 = r3 instanceof q7.a
            if (r0 == 0) goto L_0x0015
            r1 = r3
            q7.a r1 = (q7.a) r1
        L_0x0015:
            if (r1 == 0) goto L_0x0020
            android.content.ContentValues r3 = r1.g()
            if (r3 == 0) goto L_0x0020
            a(r3)
        L_0x0020:
            if (r1 == 0) goto L_0x0051
            android.content.ContentValues r3 = r1.h()
            if (r3 == 0) goto L_0x0051
            a(r3)
            goto L_0x0051
        L_0x002c:
            boolean r0 = r3 instanceof q7.d
            if (r0 == 0) goto L_0x0033
            r1 = r3
            q7.d r1 = (q7.d) r1
        L_0x0033:
            if (r1 == 0) goto L_0x0051
            android.content.ContentValues r3 = r1.a()
            if (r3 == 0) goto L_0x0051
            a(r3)
            goto L_0x0051
        L_0x003f:
            boolean r0 = r3 instanceof q7.b
            if (r0 == 0) goto L_0x0046
            r1 = r3
            q7.b r1 = (q7.b) r1
        L_0x0046:
            if (r1 == 0) goto L_0x0051
            android.content.ContentValues r3 = r1.a()
            if (r3 == 0) goto L_0x0051
            a(r3)
        L_0x0051:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n7.g.b(q7.c):void");
    }
}
