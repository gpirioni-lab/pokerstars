package bb;

import cb.f;
import com.liveperson.infra.g;
import gb.g3;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import lb.t;
import org.jetbrains.annotations.NotNull;
import sa.j0;
import sa.p0;
import sa.z;
import u7.c;
import x8.o;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004H\u0002J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010\n\u001a\u00020\tH\u0016R\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00068\u0002XD¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00068\u0002XD¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00068\u0002XD¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u00068\u0002XD¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00068\u0002XD¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R\u0014\u0010\u001a\u001a\u00020\u00068\u0002XD¢\u0006\u0006\n\u0004\b\b\u0010\u0012R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0012¨\u0006\u001f"}, d2 = {"Lbb/q0;", "Lbb/e;", "Ljava/util/ArrayList;", "Lgb/g3;", "Lkotlin/collections/ArrayList;", "g", "", "text", "i", "", "execute", "Lsa/j0;", "c", "Lsa/j0;", "h", "()Lsa/j0;", "controller", "d", "Ljava/lang/String;", "TAG", "e", "OPEN_CONVERSATION_ERROR", "f", "PARTICIPANTS_CHANGE_FIELD", "TYPE_ADD", "TYPE_REMOVE", "CONSUMER", "j", "conversationId", "<init>", "(Lsa/j0;)V", "messaging_release"}, k = 1, mv = {1, 6, 0})
public final class q0 extends e {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final j0 f20511c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final String f20512d = "UpdateConversationFieldTask";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final String f20513e = "Failed to update conversation field, response: Consumer step up failed.  User already has open conversation";
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final String f20514f = "ParticipantsChange";
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final String f20515g = "ADD";
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final String f20516h = "REMOVE";
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final String f20517i = "CONSUMER";

    /* renamed from: j  reason: collision with root package name */
    private String f20518j;

    @Metadata(bv = {}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\t"}, d2 = {"bb/q0$a", "Lcom/liveperson/infra/g;", "", "", "value", "", "a", "exception", "onError", "messaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class a implements g<String, Throwable> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ q0 f20519a;

        a(q0 q0Var) {
            this.f20519a = q0Var;
        }

        /* renamed from: a */
        public void onSuccess(String str) {
            c cVar = c.f17176a;
            String e10 = this.f20519a.f20512d;
            cVar.a(e10, "Successfully updated conversation fields: " + str);
            gb.c c10 = this.f20519a.h().f28011b.c(this.f20519a.f20451a);
            if (c10 != null) {
                c10.s(false);
            }
            this.f20519a.f20445b.a();
        }

        public void onError(Throwable th2) {
            String str;
            c.f17176a.d(this.f20519a.f20512d, r7.a.ERR_00000164, "Failed to update conversation field, response: " + th2);
            gb.c c10 = this.f20519a.h().f28011b.c(this.f20519a.f20451a);
            boolean z10 = false;
            if (c10 != null) {
                c10.s(false);
            }
            String str2 = null;
            if (th2 != null) {
                str = th2.getMessage();
            } else {
                str = null;
            }
            if (str == null || str.length() == 0) {
                z10 = true;
            }
            if (!z10) {
                q0 q0Var = this.f20519a;
                if (th2 != null) {
                    str2 = th2.getMessage();
                }
                String f10 = q0Var.i(str2);
                q0 q0Var2 = this.f20519a;
                if (Intrinsics.a(f10, q0Var2.i(q0Var2.f20513e))) {
                    f fVar = this.f20519a.h().f28010a;
                    if (fVar != null) {
                        fVar.w(this.f20519a.f20451a, z.STEP_UP_FAILURE, th2);
                    }
                    this.f20519a.f20445b.a();
                    return;
                }
            }
            this.f20519a.f20445b.b(p0.UPDATE_CONVERSATION_FIELD, th2);
        }
    }

    public q0(@NotNull j0 j0Var) {
        this.f20511c = j0Var;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x003c A[Catch:{ Exception -> 0x009d }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x004a A[ADDED_TO_REGION, Catch:{ Exception -> 0x009d }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.util.ArrayList<gb.g3> g() {
        /*
            r8 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            sa.j0 r1 = r8.f20511c     // Catch:{ Exception -> 0x009d }
            gb.c3 r1 = r1.f28015f     // Catch:{ Exception -> 0x009d }
            r2 = 0
            if (r1 == 0) goto L_0x0011
            java.lang.String r1 = r1.X()     // Catch:{ Exception -> 0x009d }
            goto L_0x0012
        L_0x0011:
            r1 = r2
        L_0x0012:
            sa.j0 r3 = r8.f20511c     // Catch:{ Exception -> 0x009d }
            gb.c3 r3 = r3.f28015f     // Catch:{ Exception -> 0x009d }
            if (r3 == 0) goto L_0x001f
            java.lang.String r4 = r8.f20451a     // Catch:{ Exception -> 0x009d }
            java.lang.String r3 = r3.T(r4)     // Catch:{ Exception -> 0x009d }
            goto L_0x0020
        L_0x001f:
            r3 = r2
        L_0x0020:
            sa.j0 r4 = r8.f20511c     // Catch:{ Exception -> 0x009d }
            gb.b0 r4 = r4.f28013d     // Catch:{ Exception -> 0x009d }
            if (r4 == 0) goto L_0x002c
            java.lang.String r2 = r8.f20451a     // Catch:{ Exception -> 0x009d }
            java.lang.String r2 = r4.G0(r2)     // Catch:{ Exception -> 0x009d }
        L_0x002c:
            r4 = 0
            r5 = 1
            if (r1 == 0) goto L_0x0039
            int r6 = r1.length()     // Catch:{ Exception -> 0x009d }
            if (r6 != 0) goto L_0x0037
            goto L_0x0039
        L_0x0037:
            r6 = 0
            goto L_0x003a
        L_0x0039:
            r6 = 1
        L_0x003a:
            if (r6 != 0) goto L_0x0074
            if (r3 == 0) goto L_0x0047
            int r6 = r3.length()     // Catch:{ Exception -> 0x009d }
            if (r6 != 0) goto L_0x0045
            goto L_0x0047
        L_0x0045:
            r6 = 0
            goto L_0x0048
        L_0x0047:
            r6 = 1
        L_0x0048:
            if (r6 != 0) goto L_0x0074
            if (r2 == 0) goto L_0x0052
            int r6 = r2.length()     // Catch:{ Exception -> 0x009d }
            if (r6 != 0) goto L_0x0053
        L_0x0052:
            r4 = 1
        L_0x0053:
            if (r4 != 0) goto L_0x0074
            r8.f20518j = r2     // Catch:{ Exception -> 0x009d }
            gb.g3 r2 = new gb.g3     // Catch:{ Exception -> 0x009d }
            java.lang.String r4 = r8.f20514f     // Catch:{ Exception -> 0x009d }
            java.lang.String r5 = r8.f20516h     // Catch:{ Exception -> 0x009d }
            java.lang.String r6 = r8.f20517i     // Catch:{ Exception -> 0x009d }
            r2.<init>(r4, r5, r1, r6)     // Catch:{ Exception -> 0x009d }
            r0.add(r2)     // Catch:{ Exception -> 0x009d }
            gb.g3 r1 = new gb.g3     // Catch:{ Exception -> 0x009d }
            java.lang.String r2 = r8.f20514f     // Catch:{ Exception -> 0x009d }
            java.lang.String r4 = r8.f20515g     // Catch:{ Exception -> 0x009d }
            java.lang.String r5 = r8.f20517i     // Catch:{ Exception -> 0x009d }
            r1.<init>(r2, r4, r3, r5)     // Catch:{ Exception -> 0x009d }
            r0.add(r1)     // Catch:{ Exception -> 0x009d }
            goto L_0x00b6
        L_0x0074:
            u7.c r4 = u7.c.f17176a     // Catch:{ Exception -> 0x009d }
            java.lang.String r5 = r8.f20512d     // Catch:{ Exception -> 0x009d }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x009d }
            r6.<init>()     // Catch:{ Exception -> 0x009d }
            java.lang.String r7 = "Missing data to form ConversationField. oldConsumerId: "
            r6.append(r7)     // Catch:{ Exception -> 0x009d }
            r6.append(r1)     // Catch:{ Exception -> 0x009d }
            java.lang.String r1 = ", newConsumerId: "
            r6.append(r1)     // Catch:{ Exception -> 0x009d }
            r6.append(r3)     // Catch:{ Exception -> 0x009d }
            java.lang.String r1 = ", cachedConversationId: "
            r6.append(r1)     // Catch:{ Exception -> 0x009d }
            r6.append(r2)     // Catch:{ Exception -> 0x009d }
            java.lang.String r1 = r6.toString()     // Catch:{ Exception -> 0x009d }
            r4.p(r5, r1)     // Catch:{ Exception -> 0x009d }
            goto L_0x00b6
        L_0x009d:
            r1 = move-exception
            u7.c r2 = u7.c.f17176a
            java.lang.String r3 = r8.f20512d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Failed to get data to form ConversationField. "
            r4.append(r5)
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            r2.p(r3, r1)
        L_0x00b6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: bb.q0.g():java.util.ArrayList");
    }

    /* access modifiers changed from: private */
    public final String i(String str) {
        boolean z10;
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return "";
        }
        return new Regex("\\s").replace(str, "");
    }

    public void execute() {
        Boolean bool;
        boolean z10;
        gb.c c10 = this.f20511c.f28011b.c(this.f20451a);
        if (c10 != null) {
            bool = Boolean.valueOf(c10.m());
        } else {
            bool = null;
        }
        if (Intrinsics.a(bool, Boolean.FALSE)) {
            this.f20445b.a();
            return;
        }
        c cVar = c.f17176a;
        cVar.i(this.f20512d, "Step up is enabled. Send request to update conversation participants");
        ArrayList<g3> g10 = g();
        String g11 = this.f20511c.f28011b.g(this.f20451a);
        boolean z11 = true;
        if (!g10.isEmpty()) {
            if (g11 == null || g11.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                String str = this.f20518j;
                if (!(str == null || str.length() == 0)) {
                    z11 = false;
                }
                if (!z11) {
                    t tVar = new t(g11, this.f20518j, g10);
                    tVar.n(new a(this));
                    cVar.a(this.f20512d, "Updating conversation participants");
                    o.c().j(tVar);
                    return;
                }
            }
        }
        String str2 = this.f20512d;
        cVar.p(str2, "Cannot update conversation field. conversationFieldList size: " + g10.size() + ", socketUrl: " + g11 + ", conversationId: " + this.f20518j);
        f fVar = this.f20511c.f28010a;
        if (fVar != null) {
            fVar.w(this.f20451a, z.STEP_UP_FAILURE, new Exception("Failed to update conversation field. Missing data."));
        }
        this.f20445b.a();
    }

    @NotNull
    public final j0 h() {
        return this.f20511c;
    }
}
