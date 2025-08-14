package vb;

import android.content.Context;
import android.content.UriMatcher;
import android.net.Uri;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import sk.i;
import ub.a;

@Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\f\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002\u001a\u001c\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000\u001a\u001c\u0010\t\u001a\u00020\b*\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000\u001a\u0019\u0010\u000b\u001a\u00020\u0003\"\u0004\b\u0000\u0010\n*\u00028\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u0018\u0010\u000f\u001a\u00020\u0003*\u00020\u00008BX\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\"\u0018\u0010\u0011\u001a\u00020\u0003*\u00020\u00008@X\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000e\"\u0018\u0010\u0015\u001a\u00020\u0012*\u00020\u00008@X\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Landroid/content/Context;", "Landroid/net/Uri;", "b", "", "key", "type", "a", "Landroid/content/SharedPreferences;", "Landroid/database/MatrixCursor;", "c", "T", "g", "(Ljava/lang/Object;)Ljava/lang/String;", "e", "(Landroid/content/Context;)Ljava/lang/String;", "welcomeMessageProviderAuthority", "d", "welcomeMessageMimeType", "Landroid/content/UriMatcher;", "f", "(Landroid/content/Context;)Landroid/content/UriMatcher;", "welcomeMessageUriMatcher", "messaging_release"}, k = 2, mv = {1, 6, 0})
public final class c {
    @NotNull
    public static final Uri a(@NotNull Context context, @NotNull String str, @NotNull String str2) {
        return b(context).buildUpon().appendPath(str).appendPath(str2).build();
    }

    private static final Uri b(Context context) {
        return Uri.parse("content://" + e(context));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0080, code lost:
        r1.add(r6, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0083, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0084, code lost:
        ub.a.a("Unsupported type: " + r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x009d, code lost:
        throw new sk.i();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final android.database.MatrixCursor c(@org.jetbrains.annotations.NotNull android.content.SharedPreferences r5, @org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull java.lang.String r7) {
        /*
            android.database.MatrixCursor r0 = new android.database.MatrixCursor
            r1 = 1
            java.lang.String[] r1 = new java.lang.String[r1]
            r2 = 0
            r1[r2] = r6
            r0.<init>(r1)
            android.database.MatrixCursor$RowBuilder r1 = r0.newRow()
            int r3 = r7.hashCode()
            java.lang.String r4 = ""
            switch(r3) {
                case -891985903: goto L_0x0070;
                case 3327612: goto L_0x005d;
                case 3575610: goto L_0x0050;
                case 64711720: goto L_0x003f;
                case 97526364: goto L_0x002c;
                case 1958052158: goto L_0x001a;
                default: goto L_0x0018;
            }
        L_0x0018:
            goto L_0x0084
        L_0x001a:
            java.lang.String r2 = "integer"
            boolean r2 = r7.equals(r2)
            if (r2 == 0) goto L_0x0084
            r7 = -1
            int r5 = r5.getInt(r6, r7)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            goto L_0x0080
        L_0x002c:
            java.lang.String r2 = "float"
            boolean r2 = r7.equals(r2)
            if (r2 == 0) goto L_0x0084
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r5 = r5.getFloat(r6, r7)
            java.lang.Float r4 = java.lang.Float.valueOf(r5)
            goto L_0x0080
        L_0x003f:
            java.lang.String r3 = "boolean"
            boolean r3 = r7.equals(r3)
            if (r3 == 0) goto L_0x0084
            boolean r5 = r5.getBoolean(r6, r2)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r5)
            goto L_0x0080
        L_0x0050:
            java.lang.String r2 = "type"
            boolean r2 = r7.equals(r2)
            if (r2 == 0) goto L_0x0084
            java.util.Map r4 = r5.getAll()
            goto L_0x0080
        L_0x005d:
            java.lang.String r2 = "long"
            boolean r2 = r7.equals(r2)
            if (r2 == 0) goto L_0x0084
            r2 = -1
            long r2 = r5.getLong(r6, r2)
            java.lang.Long r4 = java.lang.Long.valueOf(r2)
            goto L_0x0080
        L_0x0070:
            java.lang.String r2 = "string"
            boolean r2 = r7.equals(r2)
            if (r2 == 0) goto L_0x0084
            java.lang.String r5 = r5.getString(r6, r4)
            if (r5 != 0) goto L_0x007f
            goto L_0x0080
        L_0x007f:
            r4 = r5
        L_0x0080:
            r1.add(r6, r4)
            return r0
        L_0x0084:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Unsupported type: "
            r5.append(r6)
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            ub.a.a(r5)
            sk.i r5 = new sk.i
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vb.c.c(android.content.SharedPreferences, java.lang.String, java.lang.String):android.database.MatrixCursor");
    }

    @NotNull
    public static final String d(@NotNull Context context) {
        return "vnd.android.cursor.item/vnd." + e(context) + ".item";
    }

    private static final String e(Context context) {
        return "com.liveperson.wm." + context.getPackageName();
    }

    @NotNull
    public static final UriMatcher f(@NotNull Context context) {
        UriMatcher uriMatcher = new UriMatcher(-1);
        uriMatcher.addURI(e(context), "*/*", 65536);
        return uriMatcher;
    }

    @NotNull
    public static final <T> String g(T t10) {
        if (t10 instanceof String) {
            return "string";
        }
        if (t10 instanceof Integer) {
            return "integer";
        }
        if (t10 instanceof Long) {
            return "long";
        }
        if (t10 instanceof Boolean) {
            return "boolean";
        }
        if (t10 instanceof Float) {
            return "float";
        }
        a.b(t10);
        throw new i();
    }
}
