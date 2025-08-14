package mb;

import android.content.ContentValues;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.liveperson.infra.i;
import f7.c;
import f7.h;
import gb.e3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0001\u0017B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002J \u0010\n\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0002J \u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0017J\b\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, d2 = {"Lmb/a;", "Lo7/a;", "Lnb/a;", "", "targetId", "brandId", "Lgb/e3;", "M", "", "requestId", "L", "H", "", "g", "", "t", "Lya/a;", "b", "Lya/a;", "conversationsCacheProvider", "<init>", "(Lya/a;)V", "c", "a", "messaging_release"}, k = 1, mv = {1, 6, 0})
public final class a extends o7.a implements nb.a {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final C0390a f27047c = new C0390a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ya.a f27048b;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lmb/a$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "messaging_release"}, k = 1, mv = {1, 6, 0})
    /* renamed from: mb.a$a  reason: collision with other inner class name */
    public static final class C0390a {
        private C0390a() {
        }

        public /* synthetic */ C0390a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public a(@NotNull ya.a aVar) {
        super("conversations");
        this.f27048b = aVar;
    }

    private final e3 L(String str, String str2, long j10) {
        e3 e3Var = new e3(str, str2);
        e3Var.q("OFFLINE_CONVERSATION");
        e3Var.w(c.OFFLINE);
        e3Var.r(h.NORMAL);
        e3Var.t(j10);
        e3Var.x(-1);
        e3Var.v(System.currentTimeMillis());
        ContentValues contentValues = new ContentValues();
        contentValues.put(i.KEY_BRAND_ID, e3Var.a());
        contentValues.put("target_id", e3Var.k());
        contentValues.put("conversation_id", e3Var.c());
        contentValues.put(RemoteConfigConstants.ResponseFieldKey.STATE, Integer.valueOf(e3Var.i().ordinal()));
        contentValues.put("ttr_type", Integer.valueOf(e3Var.d().ordinal()));
        contentValues.put("unread_msg_count", -1);
        contentValues.put("start_timestamp", Long.valueOf(e3Var.h()));
        contentValues.put("request_id", Long.valueOf(e3Var.g()));
        K().b(contentValues);
        return e3Var;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0048, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
        al.c.a(r10, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x004c, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final gb.e3 M(java.lang.String r9, java.lang.String r10) {
        /*
            r8 = this;
            java.lang.String r2 = "conversation_id = ? AND target_id = ? AND brand_id = ? AND state = ?"
            r0 = 4
            java.lang.String[] r3 = new java.lang.String[r0]
            r0 = 0
            java.lang.String r1 = "OFFLINE_CONVERSATION"
            r3[r0] = r1
            r0 = 1
            r3[r0] = r9
            r9 = 2
            r3[r9] = r10
            f7.c r9 = f7.c.OFFLINE
            int r9 = r9.ordinal()
            java.lang.String r9 = java.lang.String.valueOf(r9)
            r10 = 3
            r3[r10] = r9
            r9 = 0
            sk.t$a r10 = sk.t.f39789b     // Catch:{ all -> 0x0053 }
            o7.b r0 = r8.K()     // Catch:{ all -> 0x0053 }
            r1 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            java.lang.String r7 = "1"
            android.database.Cursor r10 = r0.j(r1, r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x0053 }
            if (r10 == 0) goto L_0x004d
            boolean r0 = r10.moveToFirst()     // Catch:{ all -> 0x0046 }
            if (r0 == 0) goto L_0x0038
            r0 = r10
            goto L_0x0039
        L_0x0038:
            r0 = r9
        L_0x0039:
            if (r0 == 0) goto L_0x0041
            gb.e3 r1 = new gb.e3     // Catch:{ all -> 0x0046 }
            r1.<init>((android.database.Cursor) r0)     // Catch:{ all -> 0x0046 }
            goto L_0x0042
        L_0x0041:
            r1 = r9
        L_0x0042:
            al.c.a(r10, r9)     // Catch:{ all -> 0x0053 }
            goto L_0x004e
        L_0x0046:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x0048 }
        L_0x0048:
            r1 = move-exception
            al.c.a(r10, r0)     // Catch:{ all -> 0x0053 }
            throw r1     // Catch:{ all -> 0x0053 }
        L_0x004d:
            r1 = r9
        L_0x004e:
            java.lang.Object r10 = sk.t.b(r1)     // Catch:{ all -> 0x0053 }
            goto L_0x005e
        L_0x0053:
            r10 = move-exception
            sk.t$a r0 = sk.t.f39789b
            java.lang.Object r10 = sk.u.a(r10)
            java.lang.Object r10 = sk.t.b(r10)
        L_0x005e:
            java.lang.Throwable r0 = sk.t.e(r10)
            if (r0 == 0) goto L_0x006d
            u7.c r1 = u7.c.f17176a
            java.lang.String r2 = "OfflineConversationRepositoryImpl"
            java.lang.String r3 = "Failed to query offline conversation"
            r1.b(r2, r3, r0)
        L_0x006d:
            boolean r0 = sk.t.g(r10)
            if (r0 == 0) goto L_0x0074
            goto L_0x0075
        L_0x0074:
            r9 = r10
        L_0x0075:
            gb.e3 r9 = (gb.e3) r9
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: mb.a.M(java.lang.String, java.lang.String):gb.e3");
    }

    @NotNull
    public e3 H(@NotNull String str, @NotNull String str2, long j10) {
        e3 p10 = this.f27048b.p("OFFLINE_CONVERSATION");
        if (p10 == null && (p10 = M(str, str2)) == null) {
            p10 = L(str, str2, j10);
        }
        this.f27048b.j(p10);
        return p10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0021, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:?, code lost:
        al.c.a(r0, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0025, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int g() {
        /*
            r7 = this;
            java.lang.String r2 = "conversation_id != ? AND conversation_id != ?"
            java.lang.String r0 = "TEMP_CONVERSATION"
            java.lang.String r1 = "OFFLINE_CONVERSATION"
            java.lang.String[] r3 = new java.lang.String[]{r0, r1}
            o7.b r0 = r7.K()     // Catch:{ Exception -> 0x0026 }
            r1 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            android.database.Cursor r0 = r0.i(r1, r2, r3, r4, r5, r6)     // Catch:{ Exception -> 0x0026 }
            r1 = 0
            int r2 = r0.getCount()     // Catch:{ all -> 0x001f }
            al.c.a(r0, r1)     // Catch:{ Exception -> 0x0026 }
            return r2
        L_0x001f:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0021 }
        L_0x0021:
            r2 = move-exception
            al.c.a(r0, r1)     // Catch:{ Exception -> 0x0026 }
            throw r2     // Catch:{ Exception -> 0x0026 }
        L_0x0026:
            r0 = move-exception
            u7.c r1 = u7.c.f17176a
            java.lang.String r2 = "OfflineConversationRepositoryImpl"
            java.lang.String r3 = "Error occurred while getting real conversation count"
            r1.b(r2, r3, r0)
            r0 = -1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: mb.a.g():int");
    }

    public void t(@NotNull String str) {
        K().m("conversation_id = ? AND target_id = ?", new String[]{"OFFLINE_CONVERSATION", str});
        this.f27048b.o(str, "OFFLINE_CONVERSATION");
        u7.c.f17176a.a("OfflineConversationRepositoryImpl", "Finished removing offline conversation");
    }
}
