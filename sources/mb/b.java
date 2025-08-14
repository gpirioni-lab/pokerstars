package mb;

import android.content.ContentValues;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.liveperson.api.response.model.k;
import com.liveperson.infra.i;
import f7.f;
import f7.g;
import f7.h;
import gb.o3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import u7.c;

@Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 \u001b2\u00020\u00012\u00020\u0002:\u0001\u001cB\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\"\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0003J(\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0003J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0007H\u0003J(\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u0003H\u0016R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00078VX\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, d2 = {"Lmb/b;", "Lo7/a;", "Lnb/b;", "", "targetId", "brandId", "conversationId", "Lgb/o3;", "N", "", "requestId", "L", "dialog", "", "M", "F", "z", "v", "Lya/b;", "b", "Lya/b;", "dialogsCacheProvider", "C", "()Lgb/o3;", "cachedActiveDialog", "<init>", "(Lya/b;)V", "c", "a", "messaging_release"}, k = 1, mv = {1, 6, 0})
public final class b extends o7.a implements nb.b {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f27049c = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ya.b f27050b;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lmb/b$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "messaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public b(@NotNull ya.b bVar) {
        super("dialogs");
        this.f27050b = bVar;
    }

    private final o3 L(String str, String str2, String str3, long j10) {
        o3 o3Var = new o3(str, str2);
        o3Var.B(str3);
        o3Var.D("OFFLINE_DIALOG");
        o3Var.z(k.a.MESSAGING);
        o3Var.E(g.MAIN);
        o3Var.K(f.OFFLINE);
        o3Var.C(h.NORMAL);
        o3Var.L(-1);
        o3Var.H(j10);
        o3Var.J(System.currentTimeMillis());
        M(o3Var);
        c cVar = c.f17176a;
        cVar.a("OfflineDialogRepositoryImpl", "Created offline dialog with id: " + o3Var.g());
        return o3Var;
    }

    private final void M(o3 o3Var) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("dialog_id", o3Var.g());
        contentValues.put(i.KEY_BRAND_ID, o3Var.b());
        contentValues.put("target_id", o3Var.q());
        contentValues.put("conversation_id", o3Var.e());
        contentValues.put(RemoteConfigConstants.ResponseFieldKey.STATE, Integer.valueOf(o3Var.o().ordinal()));
        contentValues.put("ttr_type", Integer.valueOf(o3Var.f().ordinal()));
        contentValues.put("dialog_type", o3Var.h().name());
        contentValues.put("channel_type", o3Var.c().name());
        contentValues.put("unread_msg_count", -1);
        contentValues.put("start_timestamp", Long.valueOf(o3Var.n()));
        contentValues.put("request_id", Long.valueOf(o3Var.m()));
        K().b(contentValues);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0046, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
        al.c.a(r10, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x004a, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final gb.o3 N(java.lang.String r9, java.lang.String r10, java.lang.String r11) {
        /*
            r8 = this;
            java.lang.String r2 = "conversation_id = ? AND target_id = ? AND brand_id = ? AND state = ?"
            r0 = 4
            java.lang.String[] r3 = new java.lang.String[r0]
            r0 = 0
            r3[r0] = r11
            r11 = 1
            r3[r11] = r9
            r9 = 2
            r3[r9] = r10
            f7.f r9 = f7.f.OFFLINE
            int r9 = r9.ordinal()
            java.lang.String r9 = java.lang.String.valueOf(r9)
            r10 = 3
            r3[r10] = r9
            r9 = 0
            sk.t$a r10 = sk.t.f39789b     // Catch:{ all -> 0x0051 }
            o7.b r0 = r8.K()     // Catch:{ all -> 0x0051 }
            r1 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            java.lang.String r7 = "1"
            android.database.Cursor r10 = r0.j(r1, r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x0051 }
            if (r10 == 0) goto L_0x004b
            boolean r11 = r10.moveToFirst()     // Catch:{ all -> 0x0044 }
            if (r11 == 0) goto L_0x0036
            r11 = r10
            goto L_0x0037
        L_0x0036:
            r11 = r9
        L_0x0037:
            if (r11 == 0) goto L_0x003f
            gb.o3 r0 = new gb.o3     // Catch:{ all -> 0x0044 }
            r0.<init>((android.database.Cursor) r11)     // Catch:{ all -> 0x0044 }
            goto L_0x0040
        L_0x003f:
            r0 = r9
        L_0x0040:
            al.c.a(r10, r9)     // Catch:{ all -> 0x0051 }
            goto L_0x004c
        L_0x0044:
            r11 = move-exception
            throw r11     // Catch:{ all -> 0x0046 }
        L_0x0046:
            r0 = move-exception
            al.c.a(r10, r11)     // Catch:{ all -> 0x0051 }
            throw r0     // Catch:{ all -> 0x0051 }
        L_0x004b:
            r0 = r9
        L_0x004c:
            java.lang.Object r10 = sk.t.b(r0)     // Catch:{ all -> 0x0051 }
            goto L_0x005c
        L_0x0051:
            r10 = move-exception
            sk.t$a r11 = sk.t.f39789b
            java.lang.Object r10 = sk.u.a(r10)
            java.lang.Object r10 = sk.t.b(r10)
        L_0x005c:
            java.lang.Throwable r11 = sk.t.e(r10)
            if (r11 == 0) goto L_0x006b
            u7.c r0 = u7.c.f17176a
            java.lang.String r1 = "OfflineDialogRepositoryImpl"
            java.lang.String r2 = "Failed to query for offline dialog"
            r0.b(r1, r2, r11)
        L_0x006b:
            boolean r11 = sk.t.g(r10)
            if (r11 == 0) goto L_0x0072
            goto L_0x0073
        L_0x0072:
            r9 = r10
        L_0x0073:
            gb.o3 r9 = (gb.o3) r9
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: mb.b.N(java.lang.String, java.lang.String, java.lang.String):gb.o3");
    }

    public o3 C() {
        return this.f27050b.u();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0024, code lost:
        if (r2 != null) goto L_0x0031;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public gb.o3 F(@org.jetbrains.annotations.NotNull java.lang.String r4, @org.jetbrains.annotations.NotNull java.lang.String r5, @org.jetbrains.annotations.NotNull java.lang.String r6, long r7) {
        /*
            r3 = this;
            ya.b r0 = r3.f27050b
            java.lang.String r1 = "OFFLINE_DIALOG"
            gb.o3 r0 = r0.f(r1)
            if (r0 == 0) goto L_0x0027
            java.lang.String r1 = r0.q()
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r1, r4)
            r2 = 0
            if (r1 == 0) goto L_0x0016
            goto L_0x0017
        L_0x0016:
            r0 = r2
        L_0x0017:
            if (r0 == 0) goto L_0x0027
            java.lang.String r1 = r0.b()
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r1, r5)
            if (r1 == 0) goto L_0x0024
            r2 = r0
        L_0x0024:
            if (r2 == 0) goto L_0x0027
            goto L_0x0031
        L_0x0027:
            gb.o3 r2 = r3.N(r4, r5, r6)
            if (r2 != 0) goto L_0x0031
            gb.o3 r2 = r3.L(r4, r5, r6, r7)
        L_0x0031:
            ya.b r4 = r3.f27050b
            r4.q(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: mb.b.F(java.lang.String, java.lang.String, java.lang.String, long):gb.o3");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x004a, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
        al.c.a(r0, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x004e, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public gb.o3 v(@org.jetbrains.annotations.NotNull java.lang.String r9) {
        /*
            r8 = this;
            java.lang.String r2 = "brand_id = ? AND state = ? AND dialog_id != ? AND dialog_id != ?"
            r0 = 4
            java.lang.String[] r3 = new java.lang.String[r0]
            r0 = 0
            r3[r0] = r9
            f7.f r9 = f7.f.OPEN
            int r9 = r9.ordinal()
            java.lang.String r9 = java.lang.String.valueOf(r9)
            r0 = 1
            r3[r0] = r9
            r9 = 2
            java.lang.String r0 = "TEMP_DIALOG"
            r3[r9] = r0
            r9 = 3
            java.lang.String r0 = "OFFLINE_DIALOG"
            r3[r9] = r0
            r9 = 0
            sk.t$a r0 = sk.t.f39789b     // Catch:{ all -> 0x0055 }
            o7.b r0 = r8.K()     // Catch:{ all -> 0x0055 }
            r1 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            java.lang.String r7 = "1"
            android.database.Cursor r0 = r0.j(r1, r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x0055 }
            if (r0 == 0) goto L_0x004f
            boolean r1 = r0.moveToFirst()     // Catch:{ all -> 0x0048 }
            if (r1 == 0) goto L_0x003a
            r1 = r0
            goto L_0x003b
        L_0x003a:
            r1 = r9
        L_0x003b:
            if (r1 == 0) goto L_0x0043
            gb.o3 r2 = new gb.o3     // Catch:{ all -> 0x0048 }
            r2.<init>((android.database.Cursor) r1)     // Catch:{ all -> 0x0048 }
            goto L_0x0044
        L_0x0043:
            r2 = r9
        L_0x0044:
            al.c.a(r0, r9)     // Catch:{ all -> 0x0055 }
            goto L_0x0050
        L_0x0048:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x004a }
        L_0x004a:
            r2 = move-exception
            al.c.a(r0, r1)     // Catch:{ all -> 0x0055 }
            throw r2     // Catch:{ all -> 0x0055 }
        L_0x004f:
            r2 = r9
        L_0x0050:
            java.lang.Object r0 = sk.t.b(r2)     // Catch:{ all -> 0x0055 }
            goto L_0x0060
        L_0x0055:
            r0 = move-exception
            sk.t$a r1 = sk.t.f39789b
            java.lang.Object r0 = sk.u.a(r0)
            java.lang.Object r0 = sk.t.b(r0)
        L_0x0060:
            boolean r1 = sk.t.g(r0)
            if (r1 == 0) goto L_0x0067
            goto L_0x0068
        L_0x0067:
            r9 = r0
        L_0x0068:
            gb.o3 r9 = (gb.o3) r9
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: mb.b.v(java.lang.String):gb.o3");
    }

    public void z(@NotNull String str) {
        K().m("target_id = ? AND dialog_id = ?", new String[]{str, "OFFLINE_DIALOG"});
        this.f27050b.k(str, "OFFLINE_DIALOG");
        c.f17176a.a("OfflineDialogRepositoryImpl", "Finished removing offline dialog");
    }
}
