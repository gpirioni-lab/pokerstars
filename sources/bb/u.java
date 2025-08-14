package bb;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liveperson.api.response.model.k;
import com.liveperson.api.response.model.q;
import com.liveperson.infra.o;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import gb.a4;
import gb.e3;
import gb.f3;
import gb.n3;
import gb.o3;
import gb.t3;
import gb.z0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import sa.j0;
import sa.p0;
import sa.q0;
import w7.a;

public class u {

    /* renamed from: i  reason: collision with root package name */
    private static Map<String, e3> f20526i = new HashMap();
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public static final Map<String, q0> f20527j = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    protected final j0 f20528a;

    /* renamed from: b  reason: collision with root package name */
    private n3 f20529b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public t3 f20530c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public Set<String> f20531d = new HashSet();
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public int f20532e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final HashMap<String, o> f20533f = new HashMap<>();
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final Map<Integer, Boolean> f20534g = new ConcurrentHashMap();

    /* renamed from: h  reason: collision with root package name */
    private final int f20535h = 2;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        o f20536a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f20537b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ BlockingQueue f20538c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ boolean f20539d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f20540e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ boolean f20541f;

        /* renamed from: bb.u$a$a  reason: collision with other inner class name */
        class C0276a implements com.liveperson.infra.g<Void, Exception> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ ArrayList f20543a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ SparseIntArray f20544b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ i f20545c;

            C0276a(ArrayList arrayList, SparseIntArray sparseIntArray, i iVar) {
                this.f20543a = arrayList;
                this.f20544b = sparseIntArray;
                this.f20545c = iVar;
            }

            private void a() {
                this.f20543a.remove(this);
                if (this.f20543a.isEmpty() && this.f20544b.size() == 0) {
                    a.this.e(this.f20545c, false);
                }
            }

            /* renamed from: b */
            public void onError(Exception exc) {
                u7.c.f17176a.q("FetchConversationManager", "Failed adding resolve message.", exc);
                a();
            }

            /* renamed from: c */
            public void onSuccess(Void voidR) {
                a();
            }
        }

        a(int i10, BlockingQueue blockingQueue, boolean z10, String str, boolean z11) {
            this.f20537b = i10;
            this.f20538c = blockingQueue;
            this.f20539d = z10;
            this.f20540e = str;
            this.f20541f = z11;
        }

        private void c(i iVar, com.liveperson.infra.g<Void, Exception> gVar) {
            boolean z10;
            f3 f3Var = iVar.f20568d;
            u7.c cVar = u7.c.f17176a;
            cVar.a("FetchConversationManager", "Adding resolve message to " + f3Var.f25605a + " index = " + iVar.f20565a + " numConversationToUpdateUI = " + u.this.f20532e);
            Iterator<o3> it = z0.A0(f3Var).iterator();
            while (it.hasNext()) {
                o3 next = it.next();
                if (next.o() == f7.f.CLOSE) {
                    t3 j10 = u.this.f20530c;
                    String str = f3Var.f25607c;
                    String c10 = f3Var.c();
                    f7.b d10 = next.d();
                    if (iVar.f20565a >= u.this.f20532e) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    j10.e(str, next, c10, d10, z10, gVar);
                }
            }
        }

        private boolean d(f3 f3Var) {
            if (f3Var.f25609e == f7.c.CLOSE) {
                return true;
            }
            Iterator<o3> it = z0.A0(f3Var).iterator();
            while (it.hasNext()) {
                if (it.next().o() == f7.f.CLOSE) {
                    return true;
                }
            }
            return false;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void g(BlockingQueue blockingQueue, Context context, Intent intent) {
            if (!intent.getBooleanExtra("BROADCAST_KEY_SOCKET_READY_EXTRA", false)) {
                o oVar = this.f20536a;
                if (oVar != null) {
                    oVar.f();
                }
                blockingQueue.add(new i(-1, -1, (f3) null, false));
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void h(String str, Context context, Intent intent) {
            o oVar = (o) u.this.f20533f.get(str);
            if (oVar != null) {
                oVar.f();
            }
        }

        private void i() {
            this.f20536a = new o.b().b("BROADCAST_KEY_SOCKET_READY_ACTION").c(new t(this, this.f20538c));
        }

        /* access modifiers changed from: protected */
        public void e(i iVar, boolean z10) {
            if (u.this.f20528a.f28010a.i(this.f20540e) != null && !u.this.f20528a.f28010a.i(this.f20540e).z() && u.this.f20528a.f28010a.p(this.f20540e)) {
                u.this.f20528a.f28010a.i(this.f20540e).U(true);
            }
            u.this.K(iVar, z10);
            u7.c.f17176a.a("FetchConversationManager", "Finished fetching messages from history ! ");
        }

        /* access modifiers changed from: protected */
        public boolean f(SparseIntArray sparseIntArray) {
            if (sparseIntArray.get(this.f20537b - 1, -1) == 0) {
                int i10 = 0;
                while (i10 < this.f20537b && sparseIntArray.get(i10, -1) == 0) {
                    if (i10 == this.f20537b - 1) {
                        return true;
                    }
                    i10++;
                }
                return false;
            }
            return false;
        }

        /* JADX WARNING: type inference failed for: r4v24, types: [java.lang.NullPointerException] */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:100:0x023e  */
        /* JADX WARNING: Removed duplicated region for block: B:79:0x01ca  */
        /* JADX WARNING: Removed duplicated region for block: B:82:0x01d9  */
        /* JADX WARNING: Removed duplicated region for block: B:83:0x01db  */
        /* JADX WARNING: Removed duplicated region for block: B:86:0x01e5  */
        /* JADX WARNING: Removed duplicated region for block: B:87:0x01ed  */
        /* JADX WARNING: Removed duplicated region for block: B:92:0x0218  */
        /* JADX WARNING: Removed duplicated region for block: B:99:0x0234  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r17 = this;
                r1 = r17
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                r3 = 0
                r17.i()     // Catch:{ Exception -> 0x019c, all -> 0x0197 }
                android.util.SparseIntArray r0 = new android.util.SparseIntArray     // Catch:{ Exception -> 0x019c, all -> 0x0197 }
                int r6 = r1.f20537b     // Catch:{ Exception -> 0x019c, all -> 0x0197 }
                r0.<init>(r6)     // Catch:{ Exception -> 0x019c, all -> 0x0197 }
                r6 = r3
                r7 = 0
                r8 = 0
            L_0x0015:
                if (r7 != 0) goto L_0x0140
                boolean r9 = com.liveperson.infra.l.a()     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                if (r9 == 0) goto L_0x012f
                java.util.concurrent.BlockingQueue r9 = r1.f20538c     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                r10 = 5
                java.util.concurrent.TimeUnit r12 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                java.lang.Object r9 = r9.poll(r10, r12)     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                bb.u$i r9 = (bb.u.i) r9     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                if (r9 == 0) goto L_0x00a8
                gb.f3 r10 = r9.f20568d     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                if (r10 == 0) goto L_0x0085
                com.liveperson.api.response.model.i[] r10 = r10.f25612h     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                if (r10 == 0) goto L_0x0085
                int r11 = r10.length     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                r12 = 0
            L_0x0035:
                if (r12 >= r11) goto L_0x0085
                r13 = r10[r12]     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                java.lang.String r13 = r13.f18020d     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                bb.u r14 = bb.u.this     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                java.util.HashMap r14 = r14.f20533f     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                monitor-enter(r14)     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                bb.u r15 = bb.u.this     // Catch:{ all -> 0x0082 }
                java.util.HashMap r15 = r15.f20533f     // Catch:{ all -> 0x0082 }
                java.lang.Object r15 = r15.get(r13)     // Catch:{ all -> 0x0082 }
                if (r15 != 0) goto L_0x007e
                com.liveperson.infra.o$b r15 = new com.liveperson.infra.o$b     // Catch:{ all -> 0x0082 }
                r15.<init>()     // Catch:{ all -> 0x0082 }
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0082 }
                r4.<init>()     // Catch:{ all -> 0x0082 }
                bb.f0$a r16 = bb.f0.f20452c     // Catch:{ all -> 0x0082 }
                java.lang.String r5 = r16.b()     // Catch:{ all -> 0x0082 }
                r4.append(r5)     // Catch:{ all -> 0x0082 }
                r4.append(r13)     // Catch:{ all -> 0x0082 }
                java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x0082 }
                com.liveperson.infra.o$b r4 = r15.b(r4)     // Catch:{ all -> 0x0082 }
                bb.s r5 = new bb.s     // Catch:{ all -> 0x0082 }
                r5.<init>(r1, r13)     // Catch:{ all -> 0x0082 }
                com.liveperson.infra.o r4 = r4.c(r5)     // Catch:{ all -> 0x0082 }
                bb.u r5 = bb.u.this     // Catch:{ all -> 0x0082 }
                java.util.HashMap r5 = r5.f20533f     // Catch:{ all -> 0x0082 }
                r5.put(r13, r4)     // Catch:{ all -> 0x0082 }
            L_0x007e:
                monitor-exit(r14)     // Catch:{ all -> 0x0082 }
                int r12 = r12 + 1
                goto L_0x0035
            L_0x0082:
                r0 = move-exception
                monitor-exit(r14)     // Catch:{ all -> 0x0082 }
                throw r0     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
            L_0x0085:
                u7.c r4 = u7.c.f17176a     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                java.lang.String r5 = "FetchConversationManager"
                java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                r10.<init>()     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                java.lang.String r11 = "waitFetchConversationFinished: didDialogGetMessages == "
                r10.append(r11)     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                bb.u r11 = bb.u.this     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                java.util.HashMap r11 = r11.f20533f     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                int r11 = r11.size()     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                r10.append(r11)     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                java.lang.String r10 = r10.toString()     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                r4.a(r5, r10)     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                r6 = r9
            L_0x00a8:
                if (r9 == 0) goto L_0x0111
                int r4 = r9.f20565a     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                r5 = -1
                if (r4 != r5) goto L_0x00b0
                goto L_0x0111
            L_0x00b0:
                int r4 = r0.get(r4)     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                int r5 = r9.f20566b     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                int r4 = r4 + r5
                boolean r5 = r9.f20567c     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                int r10 = r9.f20565a     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                r0.put(r10, r4)     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                u7.c r10 = u7.c.f17176a     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                java.lang.String r11 = "FetchConversationManager"
                java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                r12.<init>()     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                java.lang.String r13 = "query maps requests "
                r12.append(r13)     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                r12.append(r0)     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                java.lang.String r13 = " new value = "
                r12.append(r13)     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                r12.append(r4)     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                java.lang.String r13 = " addResolveMessage = "
                r12.append(r13)     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                boolean r13 = r1.f20539d     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                r12.append(r13)     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                java.lang.String r13 = " success = "
                r12.append(r13)     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                r12.append(r5)     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                java.lang.String r12 = r12.toString()     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                r10.a(r11, r12)     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                if (r4 != 0) goto L_0x0015
                gb.f3 r4 = r9.f20568d     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                if (r5 == 0) goto L_0x010b
                boolean r5 = r1.f20539d     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                if (r5 == 0) goto L_0x010b
                boolean r4 = r1.d(r4)     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                if (r4 == 0) goto L_0x010b
                bb.u$a$a r4 = new bb.u$a$a     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                r4.<init>(r2, r0, r6)     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                r2.add(r4)     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                r1.c(r9, r4)     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
            L_0x010b:
                boolean r7 = r1.f(r0)     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                goto L_0x0015
            L_0x0111:
                u7.c r4 = u7.c.f17176a     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                java.lang.String r5 = "FetchConversationManager"
                java.lang.String r7 = "Fetching history thread was interrupted or timeout expired"
                r4.p(r5, r7)     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                java.lang.NullPointerException r4 = new java.lang.NullPointerException     // Catch:{ Exception -> 0x0129, all -> 0x0124 }
                r4.<init>()     // Catch:{ Exception -> 0x0129, all -> 0x0124 }
                r3 = r4
                r7 = 1
                r8 = 1
                goto L_0x0015
            L_0x0124:
                r0 = move-exception
                r5 = 1
                r8 = 1
                goto L_0x01f6
            L_0x0129:
                r0 = move-exception
                r4 = r3
                r3 = r6
                r8 = 1
                goto L_0x019f
            L_0x012f:
                u7.c r0 = u7.c.f17176a     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                java.lang.String r4 = "FetchConversationManager"
                java.lang.String r5 = "Can't fetch history from server. no network. "
                r0.a(r4, r5)     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                java.lang.String r4 = "Can't fetch history from server.  no network."
                r0.<init>(r4)     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                throw r0     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
            L_0x0140:
                r0.clear()     // Catch:{ Exception -> 0x0193, all -> 0x0190 }
                bb.u r0 = bb.u.this
                java.util.Map r0 = r0.f20534g
                java.util.concurrent.BlockingQueue r4 = r1.f20538c
                int r4 = r4.hashCode()
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                java.lang.Boolean r5 = java.lang.Boolean.TRUE
                r0.put(r4, r5)
                bb.u r0 = bb.u.this
                java.util.Set r0 = r0.f20531d
                r0.clear()
                com.liveperson.infra.o r0 = r1.f20536a
                if (r0 == 0) goto L_0x0168
                r0.f()
            L_0x0168:
                bb.u r0 = bb.u.this
                sa.j0 r0 = r0.f20528a
                gb.b0 r0 = r0.f28013d
                java.lang.String r4 = r1.f20540e
                boolean r5 = r1.f20541f
                if (r5 == 0) goto L_0x0178
                if (r3 == 0) goto L_0x0178
                r3 = 1
                goto L_0x0179
            L_0x0178:
                r3 = 0
            L_0x0179:
                r0.H1(r4, r3)
                boolean r0 = r2.isEmpty()
                if (r0 != 0) goto L_0x018c
                u7.c r0 = u7.c.f17176a
                java.lang.String r2 = "FetchConversationManager"
                java.lang.String r3 = "Finished fetching messages from history but we are still waiting for Resolve messages to be added to DB..."
                r0.a(r2, r3)
                goto L_0x01f1
            L_0x018c:
                r1.e(r6, r8)
                goto L_0x01f1
            L_0x0190:
                r0 = move-exception
                r5 = 1
                goto L_0x01f6
            L_0x0193:
                r0 = move-exception
                r4 = r3
                r3 = r6
                goto L_0x019f
            L_0x0197:
                r0 = move-exception
                r6 = r3
                r5 = 1
                r8 = 0
                goto L_0x01f6
            L_0x019c:
                r0 = move-exception
                r4 = r3
                r8 = 0
            L_0x019f:
                u7.c r5 = u7.c.f17176a     // Catch:{ all -> 0x01f2 }
                java.lang.String r6 = "FetchConversationManager"
                java.lang.String r7 = "Failed fetching messages from history: "
                r5.q(r6, r7, r0)     // Catch:{ all -> 0x01f2 }
                bb.u r0 = bb.u.this
                java.util.Map r0 = r0.f20534g
                java.util.concurrent.BlockingQueue r4 = r1.f20538c
                int r4 = r4.hashCode()
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                java.lang.Boolean r6 = java.lang.Boolean.TRUE
                r0.put(r4, r6)
                bb.u r0 = bb.u.this
                java.util.Set r0 = r0.f20531d
                r0.clear()
                com.liveperson.infra.o r0 = r1.f20536a
                if (r0 == 0) goto L_0x01cd
                r0.f()
            L_0x01cd:
                bb.u r0 = bb.u.this
                sa.j0 r0 = r0.f20528a
                gb.b0 r0 = r0.f28013d
                java.lang.String r4 = r1.f20540e
                boolean r6 = r1.f20541f
                if (r6 == 0) goto L_0x01db
                r6 = 1
                goto L_0x01dc
            L_0x01db:
                r6 = 0
            L_0x01dc:
                r0.H1(r4, r6)
                boolean r0 = r2.isEmpty()
                if (r0 != 0) goto L_0x01ed
                java.lang.String r0 = "FetchConversationManager"
                java.lang.String r2 = "Finished fetching messages from history but we are still waiting for Resolve messages to be added to DB..."
                r5.a(r0, r2)
                goto L_0x01f1
            L_0x01ed:
                r5 = 1
                r1.e(r3, r5)
            L_0x01f1:
                return
            L_0x01f2:
                r0 = move-exception
                r5 = 1
                r6 = r3
                r3 = r4
            L_0x01f6:
                bb.u r4 = bb.u.this
                java.util.Map r4 = r4.f20534g
                java.util.concurrent.BlockingQueue r7 = r1.f20538c
                int r7 = r7.hashCode()
                java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
                java.lang.Boolean r9 = java.lang.Boolean.TRUE
                r4.put(r7, r9)
                bb.u r4 = bb.u.this
                java.util.Set r4 = r4.f20531d
                r4.clear()
                com.liveperson.infra.o r4 = r1.f20536a
                if (r4 == 0) goto L_0x021b
                r4.f()
            L_0x021b:
                bb.u r4 = bb.u.this
                sa.j0 r4 = r4.f20528a
                gb.b0 r4 = r4.f28013d
                java.lang.String r7 = r1.f20540e
                boolean r9 = r1.f20541f
                if (r9 == 0) goto L_0x022a
                if (r3 == 0) goto L_0x022a
                goto L_0x022b
            L_0x022a:
                r5 = 0
            L_0x022b:
                r4.H1(r7, r5)
                boolean r2 = r2.isEmpty()
                if (r2 != 0) goto L_0x023e
                u7.c r2 = u7.c.f17176a
                java.lang.String r3 = "FetchConversationManager"
                java.lang.String r4 = "Finished fetching messages from history but we are still waiting for Resolve messages to be added to DB..."
                r2.a(r3, r4)
                goto L_0x0241
            L_0x023e:
                r1.e(r6, r8)
            L_0x0241:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: bb.u.a.run():void");
        }
    }

    class b implements d {
        b() {
        }

        public void a() {
            u.this.f20528a.f28012c.d3(true);
        }

        public void b(p0 p0Var, Throwable th2) {
            u.this.f20528a.f28012c.d3(true);
        }
    }

    class c implements com.liveperson.infra.g<a4, Exception> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f20548a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ BlockingQueue f20549b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ f3 f20550c;

        c(int i10, BlockingQueue blockingQueue, f3 f3Var) {
            this.f20548a = i10;
            this.f20549b = blockingQueue;
            this.f20550c = f3Var;
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("FetchConversationManager", "onError Bringing user data for conversation index: " + this.f20548a);
            u.this.o(this.f20549b, this.f20548a, this.f20550c, -1, true);
        }

        /* renamed from: b */
        public void onSuccess(a4 a4Var) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("FetchConversationManager", "onSuccess Bringing user data for conversation index: " + this.f20548a);
            u.this.o(this.f20549b, this.f20548a, this.f20550c, -1, true);
        }
    }

    class d implements d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ z8.c f20552a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ o3 f20553b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ BlockingQueue f20554c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f20555d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ f3 f20556e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ za.a f20557f;

        d(z8.c cVar, o3 o3Var, BlockingQueue blockingQueue, int i10, f3 f3Var, za.a aVar) {
            this.f20552a = cVar;
            this.f20553b = o3Var;
            this.f20554c = blockingQueue;
            this.f20555d = i10;
            this.f20556e = f3Var;
            this.f20557f = aVar;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void d(o3 o3Var, BlockingQueue blockingQueue, int i10, f3 f3Var, za.a aVar, Throwable th2) {
            u.f20527j.put(o3Var.g(), q0.FAILURE);
            u.this.o(blockingQueue, i10, f3Var, -1, false);
        }

        public void a() {
            z8.c cVar = this.f20552a;
            if (cVar != null) {
                cVar.c();
            }
            u.f20527j.put(this.f20553b.g(), q0.SUCCESS);
            u.this.o(this.f20554c, this.f20555d, this.f20556e, -1, true);
            f3 f3Var = this.f20556e;
            if (f3Var.f25622r == g.INCA) {
                u.this.f20528a.f28013d.x1(f3Var.f25606b, f3Var.f25605a);
            }
        }

        public void b(p0 p0Var, Throwable th2) {
            z8.c cVar = this.f20552a;
            if (cVar != null) {
                cVar.b();
            }
            if (s8.d.b(th2)) {
                u.this.I(this.f20557f, th2, new v(this, this.f20553b, this.f20554c, this.f20555d, this.f20556e));
                return;
            }
            u.f20527j.put(this.f20553b.g(), q0.FAILURE);
            u.this.o(this.f20554c, this.f20555d, this.f20556e, -1, false);
        }
    }

    class e implements l7.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ w7.a f20559a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ za.a f20560b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ h f20561c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Throwable f20562d;

        e(w7.a aVar, za.a aVar2, h hVar, Throwable th2) {
            this.f20559a = aVar;
            this.f20560b = aVar2;
            this.f20561c = hVar;
            this.f20562d = th2;
        }

        public void a(@NonNull a.C0243a aVar, @NonNull a.C0243a aVar2, @Nullable n8.a aVar3, @Nullable n8.a aVar4) {
            boolean z10;
            boolean equals = aVar.equals(a.C0243a.AUTH_IN_PROGRESS) & aVar2.equals(a.C0243a.AUTHENTICATED);
            boolean z11 = false;
            if (w7.a.g(aVar3) != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z12 = equals & z10;
            if (w7.a.g(aVar4) != null) {
                z11 = true;
            }
            boolean z13 = z12 & z11 & (!TextUtils.equals(w7.a.g(aVar3), w7.a.g(aVar4)));
            boolean equals2 = aVar2.equals(a.C0243a.AUTH_FAILED);
            if (z13) {
                this.f20559a.t(this);
                this.f20560b.execute();
            } else if (equals2) {
                this.f20559a.t(this);
                this.f20561c.a(this.f20560b, this.f20562d);
            }
        }
    }

    static /* synthetic */ class f {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f20564a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                f7.c[] r0 = f7.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f20564a = r0
                f7.c r1 = f7.c.CLOSE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f20564a     // Catch:{ NoSuchFieldError -> 0x001d }
                f7.c r1 = f7.c.OPEN     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: bb.u.f.<clinit>():void");
        }
    }

    public enum g {
        UMS,
        INCA
    }

    private interface h {
        void a(za.a aVar, Throwable th2);
    }

    private class i {

        /* renamed from: a  reason: collision with root package name */
        int f20565a;

        /* renamed from: b  reason: collision with root package name */
        int f20566b;

        /* renamed from: c  reason: collision with root package name */
        boolean f20567c;

        /* renamed from: d  reason: collision with root package name */
        f3 f20568d;

        public i(int i10, int i11, f3 f3Var, boolean z10) {
            this.f20565a = i10;
            this.f20566b = i11;
            this.f20568d = f3Var;
            this.f20567c = z10;
        }
    }

    public u(j0 j0Var) {
        this.f20528a = j0Var;
        y();
    }

    private boolean A(f3 f3Var, List<f3> list) {
        if (f3Var == null) {
            return true;
        }
        if (list == null) {
            return false;
        }
        for (f3 f3Var2 : list) {
            if (f3Var2.f25605a.equals(f3Var.f25605a)) {
                return true;
            }
        }
        u7.c cVar = u7.c.f17176a;
        cVar.i("FetchConversationManager", "isConversationPresentInHistory: UMS conversation " + f3Var.f25605a + " is missing from INCA conversations list. Fetch it from UMS.");
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(f3 f3Var, boolean z10, g gVar, BlockingQueue blockingQueue, int i10, e3 e3Var) {
        Iterator<o3> it = z0.A0(f3Var).iterator();
        while (it.hasNext()) {
            o3 next = it.next();
            this.f20528a.f28014e.J1(f3Var, next, false).d();
            if (z10) {
                if (e3Var != null) {
                    u7.c cVar = u7.c.f17176a;
                    cVar.a("FetchConversationManager", "Sending request to query unread messages... newer than sequence: " + e3Var.f() + " source = " + gVar);
                    F(f3Var, next, blockingQueue, i10, gVar);
                } else {
                    n(blockingQueue, i10, f3Var, 0);
                }
            }
        }
        J(f3Var, z10, blockingQueue, i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(String str) {
        u7.c.f17176a.a("FetchConversationManager", "Finished updating conversations in DB. waiting for query messages responses (if there is))");
        if (this.f20528a.f28010a.i(str) != null) {
            this.f20528a.f28010a.i(str).U(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D(e3 e3Var, ArrayList arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            f20526i.put(e3Var.c(), e3Var);
            u7.c cVar = u7.c.f17176a;
            r7.a aVar = r7.a.ERR_00000064;
            cVar.d("FetchConversationManager", aVar, "refreshConversation: Missing dialogs for conversation ID:" + e3Var.c());
            throw new RuntimeException("refreshConversation: Missing dialogs for conversation ID:" + e3Var.c());
        }
        u7.c cVar2 = u7.c.f17176a;
        cVar2.a("FetchConversationManager", "refreshConversation: dialogs found in database. Re-fetch conversation: " + e3Var.c());
        t(e3Var, arrayList, true, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit E() {
        this.f20528a.f28021l.onTokenExpired();
        return null;
    }

    /* JADX WARNING: type inference failed for: r14v2, types: [za.a, com.liveperson.infra.c] */
    /* JADX WARNING: type inference failed for: r1v7, types: [ib.j] */
    /* JADX WARNING: type inference failed for: r1v8, types: [za.k] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void F(gb.f3 r10, gb.o3 r11, java.util.concurrent.BlockingQueue<bb.u.i> r12, int r13, bb.u.g r14) {
        /*
            r9 = this;
            bb.u$g r0 = bb.u.g.UMS
            boolean r0 = r14.equals(r0)
            if (r0 == 0) goto L_0x0032
            za.k r14 = new za.k
            sa.j0 r2 = r9.f20528a
            java.lang.String r3 = r10.f25606b
            java.lang.String r4 = r10.f25605a
            java.lang.String r5 = r11.g()
            int r6 = r11.j()
            r7 = 0
            r1 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7)
            sa.j0 r0 = r9.f20528a
            gb.b0 r0 = r0.f28013d
            java.lang.String r1 = r10.f25606b
            java.lang.String r2 = r10.f25605a
            r0.j0(r1, r2)
            z8.b r0 = z8.b.f18967a
            z8.f r1 = z8.f.UMS_GET_CONV_MESSAGES
            z8.c r0 = r0.a(r1)
        L_0x0030:
            r3 = r0
            goto L_0x005e
        L_0x0032:
            java.lang.String r0 = r10.f25605a
            java.lang.String r1 = "TEMP_CONVERSATION"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L_0x0074
            java.lang.String r0 = r11.g()
            java.lang.String r1 = "TEMP_DIALOG"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0049
            goto L_0x0074
        L_0x0049:
            r10.f25622r = r14
            ib.j r14 = new ib.j
            sa.j0 r2 = r9.f20528a
            java.lang.String r3 = r10.f25606b
            java.lang.String r4 = r10.f25605a
            java.lang.String r5 = r11.g()
            r6 = 0
            r1 = r14
            r1.<init>(r2, r3, r4, r5, r6)
            r0 = 0
            goto L_0x0030
        L_0x005e:
            bb.u$d r0 = new bb.u$d
            r1 = r0
            r2 = r9
            r4 = r11
            r5 = r12
            r6 = r13
            r7 = r10
            r8 = r14
            r1.<init>(r3, r4, r5, r6, r7, r8)
            r14.a(r0)
            r11 = 1
            r9.n(r12, r13, r10, r11)
            r14.execute()
        L_0x0074:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: bb.u.F(gb.f3, gb.o3, java.util.concurrent.BlockingQueue, int, bb.u$g):void");
    }

    /* access modifiers changed from: private */
    public void I(za.a aVar, Throwable th2, h hVar) {
        w7.a consumerManager = com.liveperson.infra.i.instance.getConsumerManager();
        e eVar = new e(consumerManager, aVar, hVar, th2);
        consumerManager.l((s8.a) th2, new r(this));
        consumerManager.s(eVar);
    }

    private void J(f3 f3Var, boolean z10, BlockingQueue<i> blockingQueue, int i10) {
        for (String w10 : f3Var.f25611g.f18049g) {
            w(f3Var, w10, q.b.AGENT, z10, blockingQueue, i10);
        }
        for (String w11 : f3Var.f25611g.f18047e) {
            w(f3Var, w11, q.b.CONTROLLER, z10, blockingQueue, i10);
        }
    }

    /* access modifiers changed from: private */
    public void K(i iVar, boolean z10) {
        if (z10) {
            synchronized (this.f20533f) {
                for (String next : this.f20533f.keySet()) {
                    o oVar = this.f20533f.get(next);
                    if (oVar != null) {
                        if (oVar.d()) {
                            u7.c cVar = u7.c.f17176a;
                            cVar.a("FetchConversationManager", "updateFetchHistoryListener: dialog ID has no messages: " + next);
                            x(iVar, next, new b());
                        }
                        oVar.f();
                    }
                }
                this.f20533f.clear();
            }
            return;
        }
        this.f20528a.f28012c.d3(true);
    }

    private void L(String str, int i10, BlockingQueue<i> blockingQueue, boolean z10, boolean z11) {
        new Thread(new a(i10, blockingQueue, z10, str, z11)).start();
    }

    private void n(BlockingQueue<i> blockingQueue, int i10, f3 f3Var, int i11) {
        try {
            u7.c cVar = u7.c.f17176a;
            cVar.a("FetchConversationManager", StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX + i10 + " Adding " + i11 + " to queue");
            p(blockingQueue, new i(i10, i11, f3Var, true));
        } catch (InterruptedException e10) {
            u7.c cVar2 = u7.c.f17176a;
            r7.a aVar = r7.a.ERR_00000067;
            cVar2.e("FetchConversationManager", aVar, StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX + i10 + " Problem adding to query messages queue", e10);
        }
    }

    /* access modifiers changed from: private */
    public void o(BlockingQueue<i> blockingQueue, int i10, f3 f3Var, int i11, boolean z10) {
        try {
            u7.c cVar = u7.c.f17176a;
            cVar.a("FetchConversationManager", StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX + i10 + " Adding " + i11 + " to queue");
            p(blockingQueue, new i(i10, i11, f3Var, z10));
        } catch (InterruptedException e10) {
            u7.c cVar2 = u7.c.f17176a;
            r7.a aVar = r7.a.ERR_00000068;
            cVar2.e("FetchConversationManager", aVar, StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX + i10 + " Problem adding to query messages queue", e10);
        }
    }

    private void p(BlockingQueue<i> blockingQueue, i iVar) throws InterruptedException {
        q(blockingQueue);
        while (!blockingQueue.offer(iVar, 500, TimeUnit.MILLISECONDS)) {
            q(blockingQueue);
        }
    }

    private void q(BlockingQueue<i> blockingQueue) throws InterruptedException {
        Boolean bool = this.f20534g.get(Integer.valueOf(blockingQueue.hashCode()));
        if (bool == null || bool.booleanValue()) {
            throw new InterruptedException("Query session was already finished");
        }
    }

    public static void r() {
        u7.c.f17176a.a("FetchConversationManager", "clearDialogRequestStatusMap");
        f20527j.clear();
    }

    private void t(e3 e3Var, ArrayList<o3> arrayList, boolean z10, boolean z11) {
        g gVar;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(arrayList.size());
        ArrayList arrayList2 = new ArrayList();
        synchronized (this) {
            Iterator<o3> it = arrayList.iterator();
            while (it.hasNext()) {
                o3 next = it.next();
                if (!(next == null || next.g() == null)) {
                    Map<String, q0> map = f20527j;
                    q0 q0Var = map.get(next.g());
                    q0 q0Var2 = q0.STARTED;
                    if (q0Var == q0Var2) {
                        u7.c cVar = u7.c.f17176a;
                        cVar.i("FetchConversationManager", "fetchConversation: Ignore request for dialogId: : " + next.g());
                    } else if (next.c() == k.a.MESSAGING) {
                        arrayList2.add(next);
                        map.put(next.g(), q0Var2);
                    } else {
                        this.f20528a.f28014e.T1(next, 0);
                    }
                }
            }
        }
        this.f20534g.put(Integer.valueOf(arrayBlockingQueue.hashCode()), Boolean.FALSE);
        L(e3Var.a(), 1, arrayBlockingQueue, z11, false);
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            o3 o3Var = (o3) it2.next();
            if (o3Var != null) {
                String a10 = o3Var.a();
                this.f20532e = 1;
                f3 f3Var = new f3(e3Var.a(), e3Var, (ArrayList<o3>) arrayList2);
                if (e3Var.n()) {
                    gVar = g.UMS;
                } else {
                    gVar = g.INCA;
                }
                g gVar2 = gVar;
                u7.c cVar2 = u7.c.f17176a;
                cVar2.i("FetchConversationManager", "Fetching dialog for " + e3Var.c() + " sending request to query unread messages via " + gVar2.name());
                F(f3Var, o3Var, arrayBlockingQueue, 0, gVar2);
                this.f20529b.G(e3Var.k(), new String[]{a10}, q.b.AGENT, o3Var.e(), false, z10);
            } else {
                e3 e3Var2 = e3Var;
                u7.c cVar3 = u7.c.f17176a;
                r7.a aVar = r7.a.ERR_00000065;
                cVar3.d("FetchConversationManager", aVar, "fetchConversation: Missing open dialog in conversation: " + e3Var.c());
            }
        }
    }

    private void u(f3 f3Var, boolean z10, BlockingQueue<i> blockingQueue, int i10, g gVar) {
        f3 f3Var2 = f3Var;
        int i11 = f.f20564a[f3Var2.f25609e.ordinal()];
        if (i11 == 1) {
            this.f20528a.f28013d.O1(f3Var2, false).g(new p(this, f3Var, z10, gVar, blockingQueue, i10)).c();
        } else if (i11 == 2) {
            this.f20528a.f28013d.t0(f3Var2);
            ArrayList<o3> A0 = z0.A0(f3Var);
            o3 J0 = z0.J0(A0);
            Iterator<o3> it = A0.iterator();
            while (it.hasNext()) {
                this.f20528a.f28014e.w0(it.next());
            }
            this.f20528a.f28014e.F1(J0);
            this.f20529b.I(f3Var2.f25620p, this.f20529b.j(f3Var2.f25606b, f3Var2.f25617m, f3Var2.f25618n, f3Var2.f25621q), f3Var2.f25606b);
            if (J0 != null) {
                u7.c cVar = u7.c.f17176a;
                cVar.a("FetchConversationManager", "We have a new Current Dialog! " + J0.g() + ". Sending request to query messages and update assigned agent details");
            }
            J(f3Var, z10, blockingQueue, i10);
            if (z10) {
                F(f3Var, J0, blockingQueue, i10, gVar);
            }
        }
    }

    private void w(f3 f3Var, String str, q.b bVar, boolean z10, BlockingQueue<i> blockingQueue, int i10) {
        f3 f3Var2 = f3Var;
        String str2 = str;
        BlockingQueue<i> blockingQueue2 = blockingQueue;
        int i11 = i10;
        if (!this.f20531d.contains(str2)) {
            this.f20531d.add(str2);
            c cVar = null;
            if (z10) {
                u7.c cVar2 = u7.c.f17176a;
                cVar2.a("FetchConversationManager", "Bringing user data for conversation index: " + i11 + " agent: " + str2);
                n(blockingQueue2, i11, f3Var2, 1);
                cVar = new c(i11, blockingQueue2, f3Var2);
            }
            this.f20529b.H(f3Var2.f25607c, new String[]{str2}, bVar, (String) null, false, true, cVar);
        }
    }

    private void x(i iVar, String str, d dVar) {
        if (iVar != null && iVar.f20568d != null) {
            u7.c.f17176a.k("FetchConversationManager", u7.b.DIALOGS, "QueryRequest timed out - ERR_00000066");
            j0 j0Var = this.f20528a;
            f3 f3Var = iVar.f20568d;
            r0 r0Var = new r0(j0Var, f3Var.f25606b, f3Var.f25605a, str, true);
            r0Var.a(dVar);
            r0Var.execute();
        }
    }

    private boolean z(List<f3> list) {
        return list == null || list.size() == 0;
    }

    public void G(e3 e3Var) {
        ArrayList<o3> G0 = this.f20528a.f28014e.G0(e3Var.c());
        if (G0.size() == 0) {
            u7.c.f17176a.a("FetchConversationManager", "refreshConversation: dialogs not found in memory, checking database...");
            this.f20528a.f28014e.o1(e3Var.c()).g(new q(this, e3Var)).c();
            return;
        }
        u7.c cVar = u7.c.f17176a;
        cVar.a("FetchConversationManager", "refreshConversation: dialogs found in memory. Re-fetch conversation: " + e3Var.c());
        t(e3Var, G0, true, false);
    }

    public void H(String str) {
        Map<String, e3> map;
        e3 e3Var;
        if (str != null && (map = f20526i) != null && (e3Var = map.get(str)) != null) {
            f20526i.remove(str);
            G(e3Var);
        }
    }

    public void s(e3 e3Var, ArrayList<o3> arrayList) {
        if (!this.f20528a.f28010a.p(e3Var.a())) {
            u7.c cVar = u7.c.f17176a;
            cVar.i("FetchConversationManager", "Brand is not connected. can't fetch dialog for " + e3Var.c());
            this.f20528a.f28012c.d3(false);
            return;
        }
        t(e3Var, arrayList, false, true);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v6, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: boolean} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void v(java.lang.String r12, java.util.List<gb.f3> r13, java.util.List<gb.f3> r14) {
        /*
            r11 = this;
            boolean r0 = r11.z(r13)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0036
            boolean r0 = r11.z(r14)
            if (r0 == 0) goto L_0x0036
            sa.j0 r13 = r11.f20528a
            cb.f r0 = r13.f28010a
            monitor-enter(r0)
            gb.e r13 = r0.i(r12)     // Catch:{ all -> 0x0033 }
            if (r13 == 0) goto L_0x002a
            boolean r14 = com.liveperson.infra.l.a()     // Catch:{ all -> 0x0033 }
            r13.U(r14)     // Catch:{ all -> 0x0033 }
            sa.j0 r13 = r11.f20528a     // Catch:{ all -> 0x0033 }
            gb.b0 r13 = r13.f28013d     // Catch:{ all -> 0x0033 }
            if (r14 != 0) goto L_0x0027
            r1 = 1
        L_0x0027:
            r13.H1(r12, r1)     // Catch:{ all -> 0x0033 }
        L_0x002a:
            monitor-exit(r0)     // Catch:{ all -> 0x0033 }
            sa.j0 r12 = r11.f20528a
            gb.r2 r12 = r12.f28012c
            r12.d3(r2)
            return
        L_0x0033:
            r12 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0033 }
            throw r12
        L_0x0036:
            boolean r0 = r11.z(r13)
            if (r0 == 0) goto L_0x003e
            r0 = 0
            goto L_0x0042
        L_0x003e:
            int r0 = r13.size()
        L_0x0042:
            boolean r3 = r11.z(r14)
            if (r3 == 0) goto L_0x004a
            r3 = 0
            goto L_0x004e
        L_0x004a:
            int r3 = r14.size()
        L_0x004e:
            int r0 = r0 + r3
            r3 = 2
            if (r0 >= r3) goto L_0x0053
            goto L_0x0054
        L_0x0053:
            r0 = 2
        L_0x0054:
            r11.f20532e = r0
            if (r0 <= 0) goto L_0x0124
            java.util.concurrent.ArrayBlockingQueue r10 = new java.util.concurrent.ArrayBlockingQueue
            int r3 = r0 * 2
            r10.<init>(r3)
            java.util.Map<java.lang.Integer, java.lang.Boolean> r3 = r11.f20534g
            int r4 = r10.hashCode()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r3.put(r4, r5)
            r8 = 1
            r9 = 1
            r4 = r11
            r5 = r12
            r6 = r0
            r7 = r10
            r4.L(r5, r6, r7, r8, r9)
            if (r13 == 0) goto L_0x00d6
            java.util.Iterator r12 = r13.iterator()
            r13 = 0
        L_0x007e:
            boolean r3 = r12.hasNext()
            if (r3 == 0) goto L_0x00d7
            java.lang.Object r3 = r12.next()
            r4 = r3
            gb.f3 r4 = (gb.f3) r4
            f7.c r3 = r4.f25609e
            f7.c r5 = f7.c.CLOSE
            if (r3 != r5) goto L_0x00a6
            boolean r3 = r11.A(r4, r14)
            if (r3 == 0) goto L_0x00a6
            sa.j0 r3 = r11.f20528a
            gb.b0 r3 = r3.f28013d
            long r5 = r4.f25615k
            bb.u$g r3 = r3.I0(r5)
            bb.u$g r5 = bb.u.g.INCA
            if (r3 != r5) goto L_0x00a6
            goto L_0x007e
        L_0x00a6:
            if (r13 >= r0) goto L_0x00aa
            r5 = 1
            goto L_0x00ab
        L_0x00aa:
            r5 = 0
        L_0x00ab:
            u7.c r3 = u7.c.f17176a
            java.lang.String r6 = "FetchConversationManager"
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "Saving conversation #"
            r7.append(r8)
            r7.append(r13)
            java.lang.String r8 = " source: UMS. bringing messages: "
            r7.append(r8)
            r7.append(r5)
            java.lang.String r7 = r7.toString()
            r3.a(r6, r7)
            bb.u$g r8 = bb.u.g.UMS
            r3 = r11
            r6 = r10
            r7 = r13
            r3.u(r4, r5, r6, r7, r8)
            int r13 = r13 + 1
            goto L_0x007e
        L_0x00d6:
            r13 = 0
        L_0x00d7:
            if (r14 == 0) goto L_0x011a
            java.util.Iterator r12 = r14.iterator()
        L_0x00dd:
            boolean r14 = r12.hasNext()
            if (r14 == 0) goto L_0x011a
            java.lang.Object r14 = r12.next()
            r4 = r14
            gb.f3 r4 = (gb.f3) r4
            if (r13 >= r0) goto L_0x00ee
            r5 = 1
            goto L_0x00ef
        L_0x00ee:
            r5 = 0
        L_0x00ef:
            u7.c r14 = u7.c.f17176a
            java.lang.String r3 = "FetchConversationManager"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "Saving conversation #"
            r6.append(r7)
            r6.append(r13)
            java.lang.String r7 = " source: INCA. bringing messages: "
            r6.append(r7)
            r6.append(r5)
            java.lang.String r6 = r6.toString()
            r14.a(r3, r6)
            bb.u$g r8 = bb.u.g.INCA
            r3 = r11
            r6 = r10
            r7 = r13
            r3.u(r4, r5, r6, r7, r8)
            int r13 = r13 + 1
            goto L_0x00dd
        L_0x011a:
            u7.c r12 = u7.c.f17176a
            java.lang.String r13 = "FetchConversationManager"
            java.lang.String r14 = "Finished updating conversations in DB. waiting for query messages responses (if there is))"
            r12.a(r13, r14)
            goto L_0x0171
        L_0x0124:
            java.util.Iterator r13 = r13.iterator()
        L_0x0128:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto L_0x0141
            java.lang.Object r0 = r13.next()
            r4 = r0
            gb.f3 r4 = (gb.f3) r4
            r5 = 0
            r6 = 0
            bb.u$g r8 = bb.u.g.UMS
            r3 = r11
            r7 = r1
            r3.u(r4, r5, r6, r7, r8)
            int r1 = r1 + 1
            goto L_0x0128
        L_0x0141:
            java.util.Iterator r13 = r14.iterator()
        L_0x0145:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L_0x015d
            java.lang.Object r14 = r13.next()
            r4 = r14
            gb.f3 r4 = (gb.f3) r4
            r5 = 0
            r6 = 0
            bb.u$g r8 = bb.u.g.INCA
            r3 = r11
            r7 = r1
            r3.u(r4, r5, r6, r7, r8)
            int r1 = r1 + r2
            goto L_0x0145
        L_0x015d:
            sa.j0 r13 = r11.f20528a
            gb.r2 r13 = r13.f28012c
            o7.e r13 = r13.u3()
            bb.o r14 = new bb.o
            r14.<init>(r11, r12)
            o7.e r12 = r13.i(r14)
            r12.c()
        L_0x0171:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: bb.u.v(java.lang.String, java.util.List, java.util.List):void");
    }

    /* access modifiers changed from: protected */
    public void y() {
        this.f20529b = new n3(this.f20528a);
        this.f20530c = new t3(this.f20528a);
    }
}
