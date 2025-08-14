package mb;

import android.content.ContentValues;
import android.text.TextUtils;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.liveperson.infra.i;
import gb.z3;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ob.c;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 02\u00020\u00012\u00020\u0002:\u0002\u0016!B'\u0012\u0006\u0010#\u001a\u00020 \u0012\u0006\u0010&\u001a\u00020$\u0012\u0006\u0010)\u001a\u00020'\u0012\u0006\u0010-\u001a\u00020*¢\u0006\u0004\b.\u0010/J-\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002J$\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0016J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0003H\u0016J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0003H\u0016J\u0010\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0003H\u0016J\b\u0010\u0019\u001a\u00020\u0011H\u0016J\u0010\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u001e\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0016J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0018\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0016J\u0018\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0016J\u0010\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0003H\u0016R\u0014\u0010#\u001a\u00020 8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010%R\u0014\u0010)\u001a\u00020'8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u00061"}, d2 = {"Lmb/d;", "Lo7/a;", "Lnb/d;", "", "brandId", "rowIds", "state", "", "M", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;", "L", "", "eventIds", "", "Lgb/x3;", "d", "eventId", "", "y", "", "B", "dialogId", "a", "actualDialogId", "n", "J", "c", "D", "G", "s", "h", "w", "Lw7/b;", "b", "Lw7/b;", "preferenceManager", "Lob/a;", "Lob/a;", "fileMessageProvider", "Lob/c;", "Lob/c;", "fileUploadProgressProvider", "Lmb/d$b;", "e", "Lmb/d$b;", "offlineMessagesListener", "<init>", "(Lw7/b;Lob/a;Lob/c;Lmb/d$b;)V", "f", "messaging_release"}, k = 1, mv = {1, 6, 0})
public final class d extends o7.a implements nb.d {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f27055f = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final w7.b f27056b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final ob.a f27057c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final c f27058d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final b f27059e;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lmb/d$a;", "", "", "KEY_OFFLINE_MESSAGES_EVENTS", "Ljava/lang/String;", "TAG", "<init>", "()V", "messaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&¨\u0006\n"}, d2 = {"Lmb/d$b;", "", "", "firstTimestamp", "lastTimestamp", "", "a", "", "eventId", "b", "messaging_release"}, k = 1, mv = {1, 6, 0})
    public interface b {
        void a(long j10, long j11);

        void b(@NotNull String str);
    }

    public d(@NotNull w7.b bVar, @NotNull ob.a aVar, @NotNull c cVar, @NotNull b bVar2) {
        super("messages");
        this.f27056b = bVar;
        this.f27057c = aVar;
        this.f27058d = cVar;
        this.f27059e = bVar2;
    }

    private final String L(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("_id");
        sb2.append(" in (select m.");
        sb2.append("_id");
        sb2.append(" from ");
        sb2.append("messages");
        sb2.append(" m , ");
        sb2.append("dialogs");
        sb2.append(" c ");
        sb2.append("where (");
        sb2.append("m.");
        sb2.append("status");
        sb2.append("=");
        sb2.append(z3.b.OFFLINE.ordinal());
        sb2.append(") and c.");
        sb2.append(i.KEY_BRAND_ID);
        sb2.append("=?");
        sb2.append(" and c.");
        sb2.append(RemoteConfigConstants.ResponseFieldKey.STATE);
        sb2.append("=?");
        sb2.append(" and m.");
        sb2.append("dialogId");
        sb2.append("= c.");
        sb2.append("dialog_id");
        if (!TextUtils.isEmpty(str)) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("OfflineMessagesRepositoryImpl", "resendAllPendingMessages: There is upload images in progress, ignore these messages rowId: " + str);
            sb2.append(" and m.");
            sb2.append("_id");
            sb2.append(" not in (?)");
        }
        sb2.append(")");
        String sb3 = sb2.toString();
        u7.c cVar2 = u7.c.f17176a;
        cVar2.a("OfflineMessagesRepositoryImpl", "getPendingMessagesQuery: where clause: " + sb3);
        return sb3;
    }

    private final String[] M(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2)) {
            return new String[]{str, str3, str2};
        }
        return new String[]{str, str3};
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0078, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:?, code lost:
        al.c.a(r12, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x007c, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean B(@org.jetbrains.annotations.NotNull java.lang.String r12) {
        /*
            r11 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "JOIN dialogs ON "
            r0.append(r1)
            java.lang.String r1 = "dialogs.dialog_id"
            r0.append(r1)
            java.lang.String r1 = " = "
            r0.append(r1)
            java.lang.String r1 = "messages.dialogId"
            r0.append(r1)
            java.lang.String r3 = r0.toString()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "messages.dialogId = ? "
            r0.append(r1)
            java.lang.String r1 = "AND messages.serverSequence != ? "
            r0.append(r1)
            r0.append(r1)
            java.lang.String r1 = "AND messages.status = ? "
            r0.append(r1)
            java.lang.String r1 = "AND dialogs.brand_id = ?"
            r0.append(r1)
            java.lang.String r5 = r0.toString()
            r0 = 5
            java.lang.String[] r6 = new java.lang.String[r0]
            java.lang.String r0 = "OFFLINE_DIALOG"
            r1 = 0
            r6[r1] = r0
            r0 = 1
            java.lang.String r2 = "-4"
            r6[r0] = r2
            r0 = 2
            java.lang.String r2 = "-5"
            r6[r0] = r2
            gb.z3$b r0 = gb.z3.b.OFFLINE
            int r0 = r0.ordinal()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r2 = 3
            r6[r2] = r0
            r0 = 4
            r6[r0] = r12
            o7.b r2 = r11.K()     // Catch:{ Exception -> 0x007d }
            r4 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            java.lang.String r10 = "1"
            android.database.Cursor r12 = r2.h(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch:{ Exception -> 0x007d }
            r0 = 0
            boolean r2 = r12.moveToFirst()     // Catch:{ all -> 0x0076 }
            al.c.a(r12, r0)     // Catch:{ Exception -> 0x007d }
            return r2
        L_0x0076:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x0078 }
        L_0x0078:
            r2 = move-exception
            al.c.a(r12, r0)     // Catch:{ Exception -> 0x007d }
            throw r2     // Catch:{ Exception -> 0x007d }
        L_0x007d:
            r12 = move-exception
            u7.c r0 = u7.c.f17176a
            java.lang.String r2 = "OfflineMessagesRepositoryImpl"
            java.lang.String r3 = "areOfflineMessagesExists"
            r0.b(r2, r3, r12)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: mb.d.B(java.lang.String):boolean");
    }

    public void D(@NotNull String str, @NotNull Set<String> set) {
        this.f27056b.o("OFFLINE_MESSAGES_EVENTS", str, set);
    }

    @NotNull
    public Set<String> G(@NotNull String str) {
        return this.f27056b.h("OFFLINE_MESSAGES_EVENTS", str, new HashSet());
    }

    public void J() {
        if (K().m("timeStamp = ? AND serverSequence = ? AND eventId = ?", new String[]{"9223372036854775805", "-4", "KEY_WELCOME_DIALOG_ID-wm"}) > 0) {
            this.f27059e.b("KEY_WELCOME_DIALOG_ID-wm");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0046, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:?, code lost:
        al.c.a(r11, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x004a, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean a(@org.jetbrains.annotations.NotNull java.lang.String r11) {
        /*
            r10 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "(dialogId = ? OR dialogId = ? )"
            r0.append(r1)
            java.lang.String r1 = " AND "
            r0.append(r1)
            java.lang.String r1 = "(serverSequence = ? OR serverSequence = ? )"
            r0.append(r1)
            java.lang.String r4 = r0.toString()
            r0 = 4
            java.lang.String[] r5 = new java.lang.String[r0]
            java.lang.String r0 = "KEY_WELCOME_DIALOG_ID"
            r1 = 0
            r5[r1] = r0
            r0 = 1
            r5[r0] = r11
            r11 = 2
            java.lang.String r0 = "-4"
            r5[r11] = r0
            r11 = 3
            java.lang.String r0 = "-5"
            r5[r11] = r0
            o7.b r2 = r10.K()     // Catch:{ Exception -> 0x004b }
            r3 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            java.lang.String r9 = "1"
            android.database.Cursor r11 = r2.j(r3, r4, r5, r6, r7, r8, r9)     // Catch:{ Exception -> 0x004b }
            r0 = 0
            boolean r2 = r11.moveToFirst()     // Catch:{ all -> 0x0044 }
            al.c.a(r11, r0)     // Catch:{ Exception -> 0x004b }
            return r2
        L_0x0044:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x0046 }
        L_0x0046:
            r2 = move-exception
            al.c.a(r11, r0)     // Catch:{ Exception -> 0x004b }
            throw r2     // Catch:{ Exception -> 0x004b }
        L_0x004b:
            r11 = move-exception
            u7.c r0 = u7.c.f17176a
            java.lang.String r2 = "OfflineMessagesRepositoryImpl"
            java.lang.String r3 = "isOfflineWelcomeMessageExists"
            r0.b(r2, r3, r11)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: mb.d.a(java.lang.String):boolean");
    }

    public void c(@NotNull String str) {
        Set<String> G = G(str);
        if (!G.isEmpty()) {
            K().m("eventId in (?)", new String[]{rb.a.a(G, ",")});
        }
        D(str, new HashSet());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0078, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        al.c.a(r0, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x007c, code lost:
        throw r1;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<gb.x3> d(@org.jetbrains.annotations.NotNull java.lang.String r10, @org.jetbrains.annotations.NotNull java.util.Set<java.lang.String> r11) {
        /*
            r9 = this;
            ob.c r0 = r9.f27058d
            java.lang.String r0 = r0.a()
            f7.f r1 = f7.f.OPEN
            int r1 = r1.ordinal()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String[] r5 = r9.M(r10, r0, r1)
            java.lang.String r4 = r9.L(r0)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            o7.b r2 = r9.K()     // Catch:{ Exception -> 0x007d }
            r3 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r0 = r2.i(r3, r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x007d }
            r1 = 0
            if (r0 == 0) goto L_0x0070
            boolean r2 = r0.moveToFirst()     // Catch:{ all -> 0x0076 }
            if (r2 == 0) goto L_0x0070
        L_0x0032:
            gb.z3 r2 = gb.r2.M1(r0)     // Catch:{ all -> 0x0076 }
            gb.z3$c r3 = r2.t()     // Catch:{ all -> 0x0076 }
            boolean r3 = gb.z3.c.isConsumer(r3)     // Catch:{ all -> 0x0076 }
            if (r3 != 0) goto L_0x0041
            goto L_0x006a
        L_0x0041:
            java.lang.String r3 = r2.c()     // Catch:{ all -> 0x0076 }
            boolean r3 = r11.contains(r3)     // Catch:{ all -> 0x0076 }
            if (r3 == 0) goto L_0x004c
            goto L_0x006a
        L_0x004c:
            gb.z3$c r3 = r2.t()     // Catch:{ all -> 0x0076 }
            boolean r3 = gb.z3.c.isConsumerFile(r3)     // Catch:{ all -> 0x0076 }
            if (r3 == 0) goto L_0x0061
            ob.a r3 = r9.f27057c     // Catch:{ all -> 0x0076 }
            long r4 = r2.d()     // Catch:{ all -> 0x0076 }
            gb.u3 r3 = r3.a(r4)     // Catch:{ all -> 0x0076 }
            goto L_0x0062
        L_0x0061:
            r3 = r1
        L_0x0062:
            gb.x3 r4 = new gb.x3     // Catch:{ all -> 0x0076 }
            r4.<init>(r2, r1, r3)     // Catch:{ all -> 0x0076 }
            r10.add(r4)     // Catch:{ all -> 0x0076 }
        L_0x006a:
            boolean r2 = r0.moveToNext()     // Catch:{ all -> 0x0076 }
            if (r2 != 0) goto L_0x0032
        L_0x0070:
            kotlin.Unit r11 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0076 }
            al.c.a(r0, r1)     // Catch:{ Exception -> 0x007d }
            goto L_0x0087
        L_0x0076:
            r11 = move-exception
            throw r11     // Catch:{ all -> 0x0078 }
        L_0x0078:
            r1 = move-exception
            al.c.a(r0, r11)     // Catch:{ Exception -> 0x007d }
            throw r1     // Catch:{ Exception -> 0x007d }
        L_0x007d:
            r11 = move-exception
            u7.c r0 = u7.c.f17176a
            java.lang.String r1 = "OfflineMessagesRepositoryImpl"
            java.lang.String r2 = "Failed to query offline messages"
            r0.b(r1, r2, r11)
        L_0x0087:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: mb.d.d(java.lang.String, java.util.Set):java.util.List");
    }

    public boolean h(@NotNull String str, @NotNull String str2) {
        return G(str).contains(str2);
    }

    public void n(@NotNull String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("dialogId", str);
        if (K().p(contentValues, "dialogId =? ", new String[]{"OFFLINE_DIALOG"}) > 0) {
            w(str);
        }
    }

    public void s(@NotNull String str, @NotNull String str2) {
        Set W0 = z.W0(G(str));
        W0.remove(str2);
        D(str, W0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0039, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x003a, code lost:
        al.c.a(r10, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x003d, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void w(@org.jetbrains.annotations.NotNull java.lang.String r10) {
        /*
            r9 = this;
            o7.b r0 = r9.K()
            java.lang.String r1 = "MIN(timeStamp)"
            java.lang.String r2 = "MAX(timeStamp)"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            r7 = 1
            java.lang.String[] r3 = new java.lang.String[r7]
            r8 = 0
            r3[r8] = r10
            java.lang.String r2 = "dialogId = ?"
            r4 = 0
            r5 = 0
            r6 = 0
            android.database.Cursor r10 = r0.i(r1, r2, r3, r4, r5, r6)
            if (r10 == 0) goto L_0x003e
            r0 = 0
            boolean r1 = r10.moveToFirst()     // Catch:{ all -> 0x0037 }
            if (r1 == 0) goto L_0x0031
            long r1 = r10.getLong(r8)     // Catch:{ all -> 0x0037 }
            long r3 = r10.getLong(r7)     // Catch:{ all -> 0x0037 }
            mb.d$b r5 = r9.f27059e     // Catch:{ all -> 0x0037 }
            r5.a(r1, r3)     // Catch:{ all -> 0x0037 }
        L_0x0031:
            kotlin.Unit r1 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0037 }
            al.c.a(r10, r0)
            goto L_0x003e
        L_0x0037:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x0039 }
        L_0x0039:
            r1 = move-exception
            al.c.a(r10, r0)
            throw r1
        L_0x003e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: mb.d.w(java.lang.String):void");
    }

    public void y(@NotNull String str) {
        K().m("eventId = ?", new String[]{str});
        this.f27059e.b(str);
    }
}
