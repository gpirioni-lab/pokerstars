package com.liveperson.infra.messaging_ui.uicomponents.list;

import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.recyclerview.widget.RecyclerView;
import b8.g0;
import com.urbanairship.remotedata.RemoteData;
import f8.a0;
import f8.b0;
import f8.c0;
import f8.d0;
import f8.e0;
import f8.o;
import f8.q;
import f8.r;
import f8.s;
import f8.t;
import f8.u;
import f8.v;
import f8.w;
import f8.x;
import f8.z;
import g8.a;
import gb.a4;
import gb.d4;
import gb.n3;
import gb.o3;
import gb.r2;
import gb.u3;
import gb.v2;
import gb.x3;
import gb.z0;
import gb.z3;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import mb.i;
import n8.b;
import o7.e;
import sa.j0;
import sa.n0;
import y7.p;
import y7.y;

public class n implements a.C0259a {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public v2 f18287a;

    /* renamed from: b  reason: collision with root package name */
    private final n3 f18288b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public f f18289c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public String f18290d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public WeakReference<ChatMessageListRecyclerView> f18291e;

    /* renamed from: f  reason: collision with root package name */
    private g0 f18292f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public ArrayList<x3> f18293g = new ArrayList<>();

    /* renamed from: h  reason: collision with root package name */
    private x3 f18294h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public x3 f18295i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public d4 f18296j;

    /* renamed from: k  reason: collision with root package name */
    private Map<String, String> f18297k = new HashMap();

    /* renamed from: l  reason: collision with root package name */
    private boolean f18298l = false;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public boolean f18299m = false;

    /* renamed from: n  reason: collision with root package name */
    private boolean f18300n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f18301o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public int f18302p = 0;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public int f18303q = -1;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public e f18304r = new e();

    /* renamed from: s  reason: collision with root package name */
    private boolean f18305s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public boolean f18306t = true;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public boolean f18307u = false;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public boolean f18308v = false;

    /* renamed from: w  reason: collision with root package name */
    private final g8.a f18309w;

    class a implements r2.f {

        /* renamed from: com.liveperson.infra.messaging_ui.uicomponents.list.n$a$a  reason: collision with other inner class name */
        class C0254a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ x3 f18311a;

            C0254a(x3 x3Var) {
                this.f18311a = x3Var;
            }

            public void run() {
                int i10;
                if (this.f18311a.j().h() != -4 || (!n.this.e2() && !n.this.d2())) {
                    this.f18311a.j();
                    if (n.this.f18293g.isEmpty()) {
                        i10 = 1;
                    } else {
                        i10 = this.f18311a.l((x3) n.this.f18293g.get(n.this.f18293g.size() - 1));
                    }
                    if (i10 == 1) {
                        int size = n.this.f18293g.size();
                        u7.c cVar = u7.c.f17176a;
                        cVar.a("MessagesAsListLoader_MERGER", "On new Message - 1 message after our current data set. " + size + " - " + n.this.f18293g.size());
                        int B0 = n.this.H0(this.f18311a, size, true, 0);
                        if (B0 == 0 && n.this.f18303q > -1 && this.f18311a.j().v(n.this.f18287a.x(n.this.f18290d))) {
                            cVar.a("MessagesAsListLoader_MERGER", "On new Message - adding system message not from me. ignoring existed unread message indicator. ");
                        } else if (!n.this.D1(this.f18311a)) {
                            n.this.x1(1, false, B0, size, !n.this.H1(size));
                        }
                        if (this.f18311a.j().t() != z3.c.SYSTEM_RESOLVED) {
                            n8.b x10 = n.this.v1();
                            if (this.f18311a.j().h() == -4 && x10.a() == b.C0264b.EVERY_CONVERSATION) {
                                d4.m(n.this.f18290d, x10.c(n.this.f18306t));
                                n.this.f18287a.r();
                            }
                            n.this.T0(false);
                        } else if (n.this.f18296j != null) {
                            n.this.f18287a.r();
                            d4.a(n.this.f18290d);
                            d4 unused = n.this.f18296j = null;
                        }
                        n.this.J2();
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.f18311a);
                    n.this.g2(arrayList, true);
                }
            }
        }

        a() {
        }

        private void F(long j10, long j11, boolean z10) {
            n.this.g1(new g(this, j10, j11, z10));
        }

        private void G() {
            u7.c.f17176a.a("MessagesAsListLoader", "checkLoadMoreAfterQuery");
            boolean unused = n.this.f18299m = false;
            n nVar = n.this;
            nVar.n2(nVar.f18289c.x());
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void H(long j10, long j11, boolean z10) {
            long f02 = n.this.i1();
            long g02 = n.this.l1();
            u7.c cVar = u7.c.f17176a;
            cVar.a("MessagesAsListLoader", "Got query results: currentOldestMsgTime = " + f02 + " oldestMsgTime = " + j10 + " newestMsgTime = " + j11);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Order. Remote oldest ");
            sb2.append(j10);
            cVar.a("MessagesAsListLoader", sb2.toString());
            cVar.a("MessagesAsListLoader", "Order. Remote newest " + j11);
            cVar.a("MessagesAsListLoader", "Order. Current oldest " + f02);
            cVar.a("MessagesAsListLoader", "Order. Current newest " + g02);
            if (j11 <= f02) {
                cVar.a("MessagesAsListLoader", "Got query results that are from history");
                n.this.C2();
                G();
            } else if (j10 < f02) {
                cVar.a("MessagesAsListLoader", "Got query results that *starts before our range time* and ending after our newest message or within dataSet range.");
                R(f02, j11, false);
                n.this.C2();
                n.this.f18304r.t();
                G();
            } else {
                n.this.f18304r.t();
                if (j11 > g02) {
                    cVar.a("MessagesAsListLoader", "Got query results that are *new or starts in our range time* and ending after our newest message.");
                    R(j10, j11, z10);
                    return;
                }
                cVar.a("MessagesAsListLoader", "Got query results that are *new or starts in our range time* and ending within dataSet range.");
                R(j10, j11, z10);
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void I(boolean z10, ArrayList arrayList) {
            if (z10) {
                n.this.P0(arrayList);
            } else {
                n.this.R2(arrayList);
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void J() {
            n.this.f18304r.t();
            n.this.C2();
            u7.c.f17176a.a("MessagesAsListLoader_LOAD", "onHistoryFetched - checking load more from db.");
            boolean unused = n.this.f18299m = false;
            n nVar = n.this;
            nVar.f2(nVar.f18289c.x());
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void K() {
            u7.c.f17176a.a("MessagesAsListLoader_LOAD", "onHistoryFetchedFailed - resetting loading/ marking as failed");
            boolean unused = n.this.f18299m = true;
            n.this.C2();
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void L(x3 x3Var, r2.f.a aVar, n8.b bVar) {
            if (x3Var.j().h() != -4 || !n.this.b2()) {
                n.this.W0(x3Var, bVar, aVar);
            } else {
                aVar.b();
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void M(String str, u3 u3Var, long j10) {
            x3 j02 = n.this.m1(str);
            if (j02 != null) {
                j02.o(u3Var);
                j02.j().w(j10);
                n.this.f18289c.n(n.this.f18293g.indexOf(j02), new Bundle());
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void N(ArrayList arrayList) {
            n.this.g2(arrayList, false);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void O(String str) {
            n.this.w2(str);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void P(int i10) {
            ChatMessageListRecyclerView chatMessageListRecyclerView = (ChatMessageListRecyclerView) n.this.f18291e.get();
            if (chatMessageListRecyclerView != null) {
                Toast.makeText(chatMessageListRecyclerView.getContext(), i10, 0).show();
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void Q(String str, long j10) {
            n.this.B2(str, j10);
        }

        private void R(long j10, long j11, boolean z10) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("MessagesAsListLoader", "loadCurrentOrNewMessages - containsNewMessages = " + z10 + " from: " + j10 + ", to : " + j11);
            n.this.f18287a.E(r2.g.TargetId, n.this.f18290d, -1, j11, j10).g(new d(this, z10)).c();
        }

        public void a(long j10, long j11) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("MessagesAsListLoader", "onUpdateMessages oldestMsgTime = " + j10 + " newestMsgTime = " + j11);
            F(j10, j11, false);
        }

        public void b(String str) {
            n.this.g1(new h(this, str));
        }

        public int c() {
            return n.this.f18289c.c();
        }

        public void d(@NonNull x3 x3Var, @NonNull n8.b bVar, @NonNull r2.f.a aVar) {
            n.this.g1(new e(this, x3Var, aVar, bVar));
        }

        public void e(long j10, long j11) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("MessagesAsListLoader", "onQueryMessagesResult oldestMsgTime = " + j10 + " newestMsgTime = " + j11);
            F(j10, j11, true);
        }

        public void f(String str) {
            if (str.equals(n.this.f18290d)) {
                boolean b10 = m7.b.b(p.lp_hide_welcome_message_on_clear_history);
                u7.c cVar = u7.c.f17176a;
                cVar.a("MessagesAsListLoader", "removeAllClosedConversations -> hideWelcomeMsg = " + b10);
                n.this.q2(b10 ^ true);
                R(-1, -1, false);
            }
        }

        public void g(String str, x3 x3Var) {
            n.this.U2(str, x3Var);
        }

        public void h(ArrayList<x3> arrayList) {
            String str;
            u7.c cVar = u7.c.f17176a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("initMessages num of items:");
            if (arrayList == null) {
                str = "null";
            } else {
                str = "size = " + arrayList.size();
            }
            sb2.append(str);
            cVar.a("MessagesAsListLoader", sb2.toString());
            boolean unused = n.this.f18308v = false;
            if (n0.b().a().f28010a.p(n.this.f18290d)) {
                n.this.k2();
            }
            n.this.R0(arrayList);
            if (arrayList != null && !arrayList.isEmpty()) {
                n.this.f18287a.b(n.this.f18290d);
            }
        }

        public void i() {
            n.this.G0();
        }

        public void j(String str, long j10, u3 u3Var) {
            n.this.g1(new m(this, str, u3Var, j10));
        }

        public void k(a4 a4Var) {
            n.this.p2(a4Var.i(), a4Var.a());
        }

        public void l(boolean z10) {
            j0 a10 = n0.b().a();
            if (z10) {
                u7.c cVar = u7.c.f17176a;
                cVar.a("MessagesAsListLoader_LOAD", "onExConversationHandled - emptyNotification. removing loading new messages indicator ");
                if (!n.this.F1(a10) || (!n.this.f18293g.isEmpty() && !n.this.d1())) {
                    if (a10.f28010a.q(n.this.f18290d) && !n.this.f18307u && !n.this.f18308v && n.this.M2(a10) && (n.this.f18293g.isEmpty() || n.this.d1())) {
                        n.this.C2();
                        n.this.G0();
                        cVar.a("MessagesAsListLoader_LOAD", "onExConversationHandled. no data! add welcome msg");
                    } else if (n.this.L2(a10)) {
                        boolean unused = n.this.o2();
                    }
                } else if (n.this.N2(a10)) {
                    n.this.C2();
                } else {
                    n.this.G2();
                }
            } else {
                u7.c.f17176a.a("MessagesAsListLoader_LOAD", "onExConversationHandled - not emptyNotification. removing loading new messages indicator ");
            }
            n.this.f18304r.t();
        }

        public void m(List<x3> list) {
            if (!list.isEmpty()) {
                n.this.I0(new ArrayList(list));
            }
        }

        public void n(x3 x3Var) {
            n.this.S2(x3Var);
        }

        public void o() {
            n.this.g1(new l(this));
        }

        public void p(int i10) {
            n.this.g1(new j(this, i10));
        }

        public void q() {
            n.this.g1(new i(this));
        }

        public void r(x3 x3Var) {
            if (x3Var != null) {
                u7.c.f17176a.a("MessagesAsListLoader", "onUpdateMessage");
                ArrayList arrayList = new ArrayList();
                arrayList.add(x3Var);
                n.this.g1(new f(this, arrayList));
            }
        }

        public void s(String str) {
            if (str.equals(n.this.f18290d)) {
                n.this.q2(false);
                R(-1, -1, false);
            }
        }

        public void t(String str, long j10) {
            n.this.g1(new k(this, str, j10));
        }

        public void u(x3 x3Var) {
            if (x3Var != null) {
                n.this.g1(new C0254a(x3Var));
            }
        }
    }

    class b implements e.a<ArrayList<x3>> {
        b() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void d(boolean z10) {
            if (!z10) {
                n.this.A1();
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void e(boolean z10) {
            if (!z10) {
                n.this.A1();
            }
        }

        /* access modifiers changed from: private */
        /* JADX WARNING: Code restructure failed: missing block: B:3:0x0020, code lost:
            if (com.liveperson.infra.messaging_ui.uicomponents.list.n.s0(r0, (gb.x3) com.liveperson.infra.messaging_ui.uicomponents.list.n.r0(r0).get(0)) == gb.z3.c.LOADING) goto L_0x0022;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ void f(boolean r5) {
            /*
                r4 = this;
                com.liveperson.infra.messaging_ui.uicomponents.list.n r0 = com.liveperson.infra.messaging_ui.uicomponents.list.n.this
                java.util.ArrayList r0 = r0.f18293g
                boolean r0 = r0.isEmpty()
                r1 = 0
                r2 = 1
                if (r0 != 0) goto L_0x0022
                com.liveperson.infra.messaging_ui.uicomponents.list.n r0 = com.liveperson.infra.messaging_ui.uicomponents.list.n.this
                java.util.ArrayList r3 = r0.f18293g
                java.lang.Object r3 = r3.get(r1)
                gb.x3 r3 = (gb.x3) r3
                gb.z3$c r0 = r0.o1(r3)
                gb.z3$c r3 = gb.z3.c.LOADING
                if (r0 != r3) goto L_0x0023
            L_0x0022:
                r1 = 1
            L_0x0023:
                r5 = r5 ^ r2
                r5 = r5 & r1
                if (r5 == 0) goto L_0x002c
                com.liveperson.infra.messaging_ui.uicomponents.list.n r5 = com.liveperson.infra.messaging_ui.uicomponents.list.n.this
                r5.A1()
            L_0x002c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.liveperson.infra.messaging_ui.uicomponents.list.n.b.f(boolean):void");
        }

        /* renamed from: g */
        public void onResult(ArrayList<x3> arrayList) {
            o3 o3Var;
            boolean z10;
            n.this.f18304r.s();
            if (arrayList != null && !arrayList.isEmpty()) {
                u7.c cVar = u7.c.f17176a;
                cVar.a("MessagesAsListLoader", "loadMessages : " + arrayList.size() + " messages to load!");
                n.this.R0(arrayList);
            } else if (!n0.b().a().f28010a.p(n.this.f18290d)) {
                u7.c.f17176a.a("MessagesAsListLoader", "onScroll - no more messages to load, but we are not connected!!");
                n.this.l2();
            } else if (n0.b().a().f28010a.i(n.this.f18290d) == null || !n0.b().a().f28010a.i(n.this.f18290d).w()) {
                boolean Q0 = n0.b().a().f28013d.Q0(n.this.f18290d);
                u7.c cVar2 = u7.c.f17176a;
                cVar2.a("MessagesAsListLoader", "onScroll - no more messages to load!");
                if (n0.b().a().f28014e.n0(n.this.f18290d)) {
                    cVar2.a("MessagesAsListLoader_LOAD", "More conversation to fetch - showing loading history..");
                    n.this.f18304r.v();
                    try {
                        o3Var = n0.b().a().f28014e.C0(n.this.f18290d).d();
                    } catch (Throwable th2) {
                        u7.c.f17176a.o("MessagesAsListLoader_LOAD", "Could not load previous dialog", th2);
                        o3Var = null;
                    }
                    if (o3Var == null) {
                        n.this.f1(new o(this, Q0));
                        return;
                    }
                    o3 u10 = n0.b().a().f28014e.u();
                    if (u10 == null || !TextUtils.equals(u10.e(), o3Var.e())) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (z10) {
                        n.this.g1(new p(this, Q0));
                        return;
                    }
                    return;
                }
                n.this.f1(new q(this, Q0));
            } else {
                u7.c.f17176a.a("MessagesAsListLoader", "onScroll - no more messages to load, connected but never got the first ExConversationsNotification. waiting...");
            }
        }
    }

    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ArrayList f18314a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f18315b;

        c(ArrayList arrayList, boolean z10) {
            this.f18314a = arrayList;
            this.f18315b = z10;
        }

        public void run() {
            int i10;
            u7.c cVar = u7.c.f17176a;
            cVar.a("MessagesAsListLoader", "MessagesAsListLoader addOldMultiItem: " + n.this.f18291e.hashCode());
            boolean unused = n.this.f18307u = false;
            ArrayList arrayList = (ArrayList) n.this.t2(this.f18314a);
            if (!arrayList.isEmpty()) {
                boolean isEmpty = n.this.f18293g.isEmpty();
                if (isEmpty) {
                    i10 = 1;
                } else {
                    i10 = ((x3) n.this.f18293g.get(0)).l((x3) arrayList.get(arrayList.size() - 1));
                }
                if (i10 == 1) {
                    n.this.M0(0, arrayList, "addOldMultiItem");
                    cVar.a("MessagesAsListLoader_MERGER", "On history loaded - all before our current data set. 0 - " + arrayList.size());
                    int w02 = n.this.b1(arrayList);
                    if (w02 <= 0 || ((!isEmpty && n.this.f18303q == -1) || !this.f18315b)) {
                        n.this.f18289c.B(0, arrayList.size(), isEmpty);
                        n.this.h2(arrayList.size(), arrayList.size());
                    } else {
                        boolean z10 = !n.this.H1(arrayList.size());
                        n.this.f18289c.B(0, arrayList.size(), isEmpty);
                        n.this.x1(arrayList.size(), true, w02, arrayList.size() - w02, z10);
                    }
                    if (!n.this.e2() && !n.this.c2() && n0.b().a().Z(n.this.f18290d)) {
                        n.this.V0();
                    }
                } else {
                    n.this.g2(arrayList, true);
                }
                n.this.T0(isEmpty);
                n.this.J2();
            }
        }
    }

    class d implements Runnable {
        d() {
        }

        public void run() {
            u7.c cVar = u7.c.f17176a;
            cVar.a("MessagesAsListLoader", "removeUnreadMessages (in post): indexNumOfUnreadAgentMessage = " + n.this.f18303q);
            if (n.this.f18303q == -1) {
                cVar.a("MessagesAsListLoader", "removeUnreadMessages (in post): indexNumOfUnreadAgentMessage already is -1");
                return;
            }
            int indexOf = n.this.f18293g.indexOf(n.this.f18295i);
            if (indexOf > -1) {
                n.this.u2(indexOf, "removeUnreadMessages");
                n.this.f18289c.t(indexOf);
                int unused = n.this.f18303q = -1;
                x3 unused2 = n.this.f18295i = null;
                int unused3 = n.this.f18302p = 0;
                cVar.a("MessagesAsListLoader_MERGER", "Removing unread message");
                n.this.i2();
            }
        }
    }

    public class e {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public int f18318a = -1;

        /* renamed from: b  reason: collision with root package name */
        private int f18319b = -1;

        /* renamed from: c  reason: collision with root package name */
        private ArrayDeque<x3> f18320c = new ArrayDeque<>();
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public ArrayDeque<x3> f18321d = new ArrayDeque<>();
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public Runnable f18322e = null;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public Runnable f18323f = null;

        private class a implements Runnable {
            private a() {
            }

            public void run() {
                long j10;
                ChatMessageListRecyclerView chatMessageListRecyclerView = (ChatMessageListRecyclerView) n.this.f18291e.get();
                if (chatMessageListRecyclerView != null && e.this.f18318a == -1 && e.this.f18322e == this) {
                    u7.c cVar = u7.c.f17176a;
                    cVar.a("MessagesAsListLoader_LOAD", "show loading for NewMessages- first phase. timers expired.");
                    if (n.this.f18293g.isEmpty()) {
                        j10 = System.currentTimeMillis();
                    } else {
                        j10 = ((x3) n.this.f18293g.get(n.this.f18293g.size() - 1)).j().i() + 1;
                    }
                    x3 h10 = x3.h(chatMessageListRecyclerView.getContext(), j10, false);
                    e.this.f18321d.add(h10);
                    e eVar = e.this;
                    int unused = eVar.f18318a = n.this.f18293g.size();
                    if (e.this.f18318a > 1 || !m7.b.b(p.f18957s)) {
                        e eVar2 = e.this;
                        n.this.K0(h10, eVar2.f18318a, "showLoadingForNewMessages");
                        n.this.Y0(chatMessageListRecyclerView, y.lp_accessibility_loading_messages);
                        n.this.f18289c.C(e.this.f18318a, 1, 0);
                        e eVar3 = e.this;
                        Runnable unused2 = eVar3.f18323f = new b(eVar3, (a) null);
                        cVar.a("MessagesAsListLoader_LOAD", "show loading for NewMessages- setting timer for 10 second.");
                        chatMessageListRecyclerView.postDelayed(e.this.f18323f, RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS);
                    }
                }
            }

            /* synthetic */ a(e eVar, a aVar) {
                this();
            }
        }

        private class b implements Runnable {
            private b() {
            }

            public void run() {
                ChatMessageListRecyclerView chatMessageListRecyclerView = (ChatMessageListRecyclerView) n.this.f18291e.get();
                if (chatMessageListRecyclerView != null && e.this.f18318a != -1 && e.this.f18323f == this) {
                    if (e.this.f18318a < 1 || e.this.f18318a >= n.this.f18293g.size()) {
                        u7.c cVar = u7.c.f17176a;
                        r7.a aVar = r7.a.ERR_000000FB;
                        cVar.d("MessagesAsListLoader", aVar, "IndexOutOfBoundsException at: " + e.this.f18318a + " when getting item. Data set size: " + n.this.f18293g.size());
                        return;
                    }
                    u7.c.f17176a.a("MessagesAsListLoader_LOAD", "show loading for NewMessages- second phase. showing text with loading. timers expired.");
                    x3 h10 = x3.h(chatMessageListRecyclerView.getContext(), ((x3) n.this.f18293g.get(e.this.f18318a)).j().i(), true);
                    e.this.f18321d.remove();
                    e.this.f18321d.add(h10);
                    n.this.f18293g.set(e.this.f18318a, h10);
                    n.this.Y0(chatMessageListRecyclerView, y.lp_accessibility_still_loading_messages);
                    n.this.f18289c.n(e.this.f18318a, x3.i(chatMessageListRecyclerView.getContext()));
                    Runnable unused = e.this.f18323f = null;
                }
            }

            /* synthetic */ b(e eVar, a aVar) {
                this();
            }
        }

        public e() {
        }

        private void o(int i10) {
            ChatMessageListRecyclerView chatMessageListRecyclerView = (ChatMessageListRecyclerView) n.this.f18291e.get();
            u7.c cVar = u7.c.f17176a;
            cVar.a("MessagesAsListLoader_LOAD", "remove loading for history activeHistoryLoadings.size() = " + this.f18320c.size());
            this.f18320c.poll();
            n.this.u2(i10, "forceRemoveLoadingHistory");
            if (chatMessageListRecyclerView != null) {
                n.this.Y0(chatMessageListRecyclerView, y.lp_accessibility_loaded_messages);
            }
            n.this.f18289c.t(i10);
            this.f18319b = -1;
            n.this.h2(0, -1);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void p() {
            u7.c cVar = u7.c.f17176a;
            cVar.a("MessagesAsListLoader_LOAD", "remove loading for history =  indexLoadingHistory = " + this.f18319b);
            int size = n.this.f18293g.size();
            int i10 = this.f18319b;
            if ((size > i10 && i10 > -1) || this.f18320c.size() > 0) {
                cVar.a("MessagesAsListLoader_LOAD", "remove loading for history");
                int indexOf = n.this.f18293g.indexOf(this.f18320c.peek());
                if (indexOf == -1) {
                    if (!n.this.f18293g.isEmpty()) {
                        n nVar = n.this;
                        if (nVar.o1((x3) nVar.f18293g.get(0)) == z3.c.LOADING) {
                            indexOf = 0;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                o(indexOf);
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void q(ChatMessageListRecyclerView chatMessageListRecyclerView) {
            if (this.f18318a > -1) {
                u7.c.f17176a.a("MessagesAsListLoader_LOAD", "remove loading for NewMessages");
                this.f18321d.remove();
                n.this.u2(this.f18318a, "removeLoadingForNewMessages");
                if (chatMessageListRecyclerView != null) {
                    n.this.Y0(chatMessageListRecyclerView, y.lp_accessibility_loaded_messages);
                }
                n.this.f18289c.t(this.f18318a);
                this.f18318a = -1;
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void r() {
            long j10;
            ChatMessageListRecyclerView chatMessageListRecyclerView = (ChatMessageListRecyclerView) n.this.f18291e.get();
            if (this.f18319b == -1 && chatMessageListRecyclerView != null) {
                u7.c.f17176a.a("MessagesAsListLoader_LOAD", "show loading for history");
                if (n.this.f18293g.isEmpty()) {
                    j10 = System.currentTimeMillis();
                } else {
                    j10 = ((x3) n.this.f18293g.get(0)).j().i() - 1;
                }
                x3 g10 = x3.g(j10, chatMessageListRecyclerView.getContext().getString(y.U0));
                this.f18320c.add(g10);
                if (n.this.f18293g.size() > 1 || !m7.b.b(p.f18957s)) {
                    this.f18319b = 0;
                    n.this.K0(g10, 0, "showLoadingForHistory");
                    n.this.f18289c.C(this.f18319b, 1, 0);
                }
                n.this.h2(0, 1);
                n.this.Y0(chatMessageListRecyclerView, y.lp_accessibility_still_loading_messages);
            }
        }

        /* access modifiers changed from: private */
        public void s() {
            n.this.g1(new d0(this));
        }

        /* access modifiers changed from: private */
        public void t() {
            ChatMessageListRecyclerView chatMessageListRecyclerView = (ChatMessageListRecyclerView) n.this.f18291e.get();
            if (this.f18322e != null) {
                u7.c.f17176a.a("MessagesAsListLoader_LOAD", "cancelling loading for NewMessages- before timer expired.");
                if (chatMessageListRecyclerView != null) {
                    chatMessageListRecyclerView.removeCallbacks(this.f18322e);
                }
                this.f18322e = null;
            }
            if (this.f18323f != null) {
                u7.c cVar = u7.c.f17176a;
                cVar.a("MessagesAsListLoader_LOAD", "cancelling loading for NewMessages- before timer expired.");
                if (chatMessageListRecyclerView != null) {
                    chatMessageListRecyclerView.removeCallbacks(this.f18323f);
                }
                if (n.this.f18293g.size() == this.f18318a) {
                    cVar.p("MessagesAsListLoader", "Prevented issue LE-94391");
                }
                this.f18323f = null;
            }
            n.this.g1(new c0(this, chatMessageListRecyclerView));
        }

        /* access modifiers changed from: private */
        public void u() {
            Iterator it = n.this.f18293g.iterator();
            while (it.hasNext()) {
                x3 x3Var = (x3) it.next();
                if (x3Var.j().t() == z3.c.LOADING) {
                    this.f18319b = n.this.f18293g.indexOf(x3Var);
                    return;
                }
            }
        }

        /* access modifiers changed from: private */
        public void v() {
            n.this.r2();
            n.this.g1(new e0(this));
        }

        /* access modifiers changed from: private */
        public void w() {
            n.this.r2();
            if (!m7.b.b(p.f18957s)) {
                ChatMessageListRecyclerView chatMessageListRecyclerView = (ChatMessageListRecyclerView) n.this.f18291e.get();
                if (this.f18322e == null && this.f18320c.isEmpty() && chatMessageListRecyclerView != null) {
                    this.f18322e = new a(this, (a) null);
                    u7.c.f17176a.a("MessagesAsListLoader_LOAD", "show loading for NewMessages- setting timer for 1 second.");
                    chatMessageListRecyclerView.postDelayed(this.f18322e, 1000);
                }
            }
        }
    }

    public interface f {
        void B(int i10, int i11, boolean z10);

        void C(int i10, int i11, int i12);

        int D();

        int c();

        void d(int i10);

        void e(x3 x3Var);

        void f(int i10, int i11);

        void g(int i10, x3 x3Var);

        void j(int i10, int i11);

        void l(int i10, x3 x3Var);

        void m(int i10, String str, int i11);

        void n(int i10, Bundle bundle);

        void s();

        void t(int i10);

        void u(int i10, int i11);

        int x();

        void z(int i10);
    }

    private interface g {
        void a(x3 x3Var);
    }

    public n(ChatMessageListRecyclerView chatMessageListRecyclerView, f fVar, String str) {
        this.f18291e = new WeakReference<>(chatMessageListRecyclerView);
        this.f18287a = n0.b().a().f28012c;
        this.f18289c = fVar;
        this.f18290d = str;
        this.f18305s = m7.b.b(p.unread_indicator_bubble_enable);
        this.f18288b = new n3(n0.b().a());
        this.f18309w = new g8.a(chatMessageListRecyclerView.getContext());
    }

    /* access modifiers changed from: private */
    public void A1() {
        u7.c.f17176a.a("MessagesAsListLoader", "finished fetching all history for this conversation");
        this.f18299m = true;
        G0();
        C2();
    }

    private void A2() {
        if (d2()) {
            u7.c.f17176a.a("MessagesAsListLoader", "removeWelcomeMessage: Removing welcome message quick replies");
            u2(this.f18293g.size() - 1, "removeWelcomeMessage");
            this.f18289c.t(this.f18293g.size());
        }
        if (e2()) {
            u7.c.f17176a.a("MessagesAsListLoader", "removeWelcomeMessage: Removing welcome message");
            u2(this.f18293g.size() - 1, "removeWelcomeMessage");
            this.f18289c.t(this.f18293g.size());
            this.f18288b.k();
        }
        J2();
    }

    private void B1() {
        int indexOf = this.f18293g.indexOf(this.f18294h);
        if (indexOf > -1) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("MessagesAsListLoader", "removing QuickReplies from index: " + indexOf);
            u2(indexOf, "hideQuickRepliesMessage");
            this.f18289c.t(indexOf);
            if (O2(this.f18294h.j())) {
                cVar.a("MessagesAsListLoader", "Should not clear quick replies message from memory");
            } else {
                this.f18294h = null;
            }
        }
    }

    /* access modifiers changed from: private */
    public void B2(String str, long j10) {
        g1(new t(this, str, j10));
    }

    /* access modifiers changed from: private */
    public void C2() {
        D2();
        this.f18304r.s();
    }

    /* access modifiers changed from: private */
    public boolean D1(x3 x3Var) {
        z3 j10 = x3Var.j();
        if (j10 == null || (!j10.t().equals(z3.c.CONTROLLER_SYSTEM) && !j10.t().equals(z3.c.COBROWSE))) {
            return false;
        }
        return true;
    }

    private void D2() {
        if (this.f18298l) {
            u7.c.f17176a.a("MessagesAsListLoader_LOAD", "Resetting history loading");
            this.f18298l = false;
        }
    }

    private boolean E1() {
        ArrayList<x3> arrayList = this.f18293g;
        for (int size = arrayList.size() - 1; size > 0; size--) {
            z3.c t10 = arrayList.get(size).j().t();
            if (t10 != z3.c.LOADING && (z3.c.isAgent(t10) || z3.c.isConsumer(t10))) {
                return false;
            }
        }
        return true;
    }

    private void E2(x3 x3Var, @Nullable g gVar) {
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18291e.get();
        if (chatMessageListRecyclerView != null && x3Var.j().t() == z3.c.SYSTEM_RESOLVED) {
            n0.b().a().f28014e.n1(x3Var.j().b()).h(new b(this, x3Var, chatMessageListRecyclerView, gVar)).c();
        }
    }

    /* access modifiers changed from: private */
    public boolean F1(j0 j0Var) {
        boolean f10 = j0Var.E().f();
        boolean q10 = j0Var.f28010a.q(this.f18290d);
        u7.c cVar = u7.c.f17176a;
        cVar.a("MessagesAsListLoader_LOAD", "isFinishedUpdatingWithFilter - filterOn = " + f10 + ", updated = " + q10);
        if (!f10 || !q10) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public void G0() {
        if (!n0.b().a().C(this.f18290d) || !m7.b.b(p.lp_hide_welcome_message_on_clear_history)) {
            j0 a10 = n0.b().a();
            com.liveperson.infra.d E = a10.E();
            n8.b v12 = v1();
            if (E.f() && v12.a() != b.C0264b.EVERY_CONVERSATION) {
                u7.c.f17176a.a("MessagesAsListLoader_LOAD", "No more messages to fetch. filter is on. not showing first message");
                if (this.f18293g.isEmpty() || d1()) {
                    G2();
                }
            } else if (a10.Z(this.f18290d) && (d1() || this.f18293g.isEmpty())) {
                u7.c.f17176a.a("MessagesAsListLoader_LOAD", "No more messages to fetch. showing first message");
                this.f18288b.A(this.f18290d, v12);
            }
            J2();
            return;
        }
        u7.c.f17176a.a("MessagesAsListLoader_LOAD", "not add first message after cleared history");
    }

    private boolean G1(int i10) {
        return i10 >= 0 && i10 <= this.f18293g.size();
    }

    /* access modifiers changed from: private */
    public void G2() {
        u7.c.f17176a.a("MessagesAsListLoader_LOAD", "empty state!");
        C2();
        D2();
        g1(new f8.n(this));
    }

    /* access modifiers changed from: private */
    public int H0(x3 x3Var, int i10, boolean z10, int i11) {
        c cVar;
        if (z3.c.isAgent(x3Var.j().t())) {
            u7.c cVar2 = u7.c.f17176a;
            cVar2.a("MessagesAsListLoader_MERGER", "add agent item at position " + i10);
            K0(x3Var, i10, "addItem");
            this.f18289c.g(i10, x3Var);
            if (!z10) {
                return i11;
            }
            if (x3Var.j().s() == z3.b.READ) {
                cVar2.a("MessagesAsListLoader_MERGER", "DO NOT Increase tempAgentMsgCount- cause message status is already read. ");
                return i11;
            }
            int i12 = i11 + 1;
            cVar2.a("MessagesAsListLoader_MERGER", "Increasing tempAgentMsgCount = " + i12 + " element.status = " + x3Var.j().s());
            return i12;
        }
        u7.c cVar3 = u7.c.f17176a;
        cVar3.a("MessagesAsListLoader_MERGER", "add item at position " + i10);
        if (x3Var.j().t() == z3.c.SYSTEM_RESOLVED) {
            cVar = new c(this);
        } else {
            cVar = null;
        }
        L0(x3Var, i10, "addItem", cVar);
        if (z3.c.isSystem(x3Var.j().t())) {
            this.f18289c.l(i10, x3Var);
        } else if (z3.c.isConsumer(x3Var.j().t())) {
            this.f18289c.z(i10);
        }
        if (!z10 || i11 <= 0) {
            return i11;
        }
        cVar3.a("MessagesAsListLoader_MERGER", "resetting tempAgentMsgCount = " + 0);
        return 0;
    }

    /* access modifiers changed from: private */
    public void I0(ArrayList<x3> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            u7.c.f17176a.a("MessagesAsListLoader", "MessagesAsListLoader addOldMultiItem no messages.");
            return;
        }
        r2();
        C2();
        this.f18307u = true;
        g1(new b0(this, arrayList));
    }

    private void J0() {
        if (!this.f18287a.e()) {
            this.f18308v = true;
            this.f18287a.l(new a(), r2.g.TargetId, this.f18290d);
        }
    }

    /* access modifiers changed from: private */
    public synchronized void J2() {
        this.f18309w.h(this.f18293g, this);
    }

    /* access modifiers changed from: private */
    public void K0(x3 x3Var, int i10, String str) {
        L0(x3Var, i10, str, (g) null);
    }

    private boolean K1() {
        return n0.b().a().f28011b.p(this.f18290d);
    }

    private boolean K2(x3 x3Var) {
        z3.c t10 = x3Var.j().t();
        int h10 = x3Var.j().h();
        if ((t10 == z3.c.AGENT || t10 == z3.c.AGENT_STRUCTURED_CONTENT || t10 == z3.c.AGENT_QUICK_REPLIES || t10 == z3.c.AGENT_URL || h10 == -4) && h10 == this.f18296j.f()) {
            return true;
        }
        return false;
    }

    private void L0(x3 x3Var, int i10, String str, @Nullable g gVar) {
        E2(x3Var, gVar);
        if (G1(i10)) {
            String str2 = this.f18297k.get(x3Var.j().g());
            if (str2 != null) {
                x3Var.m(str2);
            }
            this.f18293g.add(i10, x3Var);
            return;
        }
        u7.c cVar = u7.c.f17176a;
        r7.a aVar = r7.a.ERR_00000106;
        cVar.d("MessagesAsListLoader", aVar, "IndexOutOfBoundsException at: " + i10 + " when adding an item. Data set size: " + this.f18293g.size() + ". Method name: " + str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(x3 x3Var) {
        this.f18289c.e(x3Var);
    }

    /* access modifiers changed from: private */
    public boolean L2(j0 j0Var) {
        if (w1() != b.C0264b.EVERY_CONVERSATION || !j0Var.Z(this.f18290d) || e2()) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public void M0(int i10, List<x3> list, String str) {
        for (x3 next : list) {
            String str2 = this.f18297k.get(next.j().g());
            if (str2 != null) {
                next.m(str2);
            }
            E2(next, (g) null);
        }
        if (G1(i10)) {
            this.f18293g.addAll(i10, list);
            return;
        }
        u7.c cVar = u7.c.f17176a;
        r7.a aVar = r7.a.ERR_00000107;
        cVar.d("MessagesAsListLoader", aVar, "IndexOutOfBoundsException at: " + i10 + " when adding items. Data set size: " + this.f18293g.size() + ". Method name: " + str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(ArrayList arrayList) {
        this.f18307u = false;
        if (this.f18293g.isEmpty()) {
            O0(arrayList, false, false);
            return;
        }
        x3 x3Var = this.f18293g.get(0);
        ArrayList<x3> arrayList2 = this.f18293g;
        int l10 = x3Var.l((x3) arrayList.get(arrayList.size() - 1));
        int l11 = ((x3) arrayList.get(0)).l(arrayList2.get(arrayList2.size() - 1));
        if (l10 == 1) {
            Q0(arrayList, false);
        } else if (l11 == 1) {
            O0(arrayList, false, false);
        } else {
            R2(arrayList);
        }
    }

    /* access modifiers changed from: private */
    public boolean M2(j0 j0Var) {
        if (w1() != b.C0264b.FIRST_TIME_CONVERSATION || !j0Var.Z(this.f18290d) || e2()) {
            return false;
        }
        return true;
    }

    private void N0(List<x3> list, boolean z10) {
        O0(list, z10, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(ArrayList arrayList) {
        int i10;
        if (this.f18293g.isEmpty()) {
            i10 = 1;
        } else {
            ArrayList<x3> arrayList2 = this.f18293g;
            i10 = ((x3) arrayList.get(0)).l(arrayList2.get(arrayList2.size() - 1));
        }
        if (i10 == 1) {
            N0(arrayList, true);
        } else {
            g2(arrayList, true);
        }
    }

    /* access modifiers changed from: private */
    public boolean N2(j0 j0Var) {
        if (j0Var.E().d() != com.liveperson.infra.n.OPEN || w1() != b.C0264b.EVERY_CONVERSATION || !j0Var.Z(this.f18290d) || e2()) {
            return false;
        }
        return true;
    }

    private void O0(List<x3> list, boolean z10, boolean z11) {
        int i10;
        ArrayList arrayList = (ArrayList) t2(list);
        if (!arrayList.isEmpty()) {
            int size = this.f18293g.size();
            M0(this.f18293g.size(), arrayList, "addNewMessagesToList");
            boolean z12 = false;
            if (z11) {
                i10 = b1(arrayList);
            } else {
                i10 = 0;
            }
            u7.c cVar = u7.c.f17176a;
            cVar.a("MessagesAsListLoader_MERGER", "On new Message - all after our current data set. " + size + " - " + this.f18293g.size() + " tempUnreadAgentMessages = " + i10);
            boolean H1 = H1(size) ^ true;
            int size2 = this.f18293g.size() - arrayList.size();
            x3 x3Var = (x3) arrayList.get(0);
            if (arrayList.size() != 1 || !z3.c.isAgent(x3Var.j().t())) {
                this.f18289c.C(size2, arrayList.size(), i10);
            } else {
                this.f18289c.g(size2, x3Var);
            }
            if (size != 0 && this.f18293g.get(size - 1).j().t() == z3.c.AGENT_QUICK_REPLIES) {
                size--;
            }
            int i11 = size;
            cVar.c("MessagesAsListLoader", u7.b.QUICK_REPLIES, "addNewMessagesToList: adding QuickReplies message to view");
            T0(false);
            if (c2()) {
                this.f18289c.s();
            }
            if (list.size() == 1 && list.get(0).j().t() == z3.c.CONTROLLER_SYSTEM) {
                z12 = true;
            }
            if (i10 != 0 || !z12) {
                x1(arrayList.size(), z10, i10, i11, H1);
            }
            J2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O1(ArrayList arrayList, boolean z10) {
        this.f18307u = false;
        g2(arrayList, z10);
    }

    private boolean O2(z3 z3Var) {
        j0 a10;
        i P;
        z0 z0Var;
        o3 u10;
        if (z3Var != null && (a10 = n0.b().a()) != null && (P = a10.P()) != null && (z0Var = a10.f28014e) != null && (u10 = z0Var.u()) != null && !P.i() && P.e() && P.G() && u10.h() == f7.g.POST_SURVEY && z3Var.b().equals(u10.g())) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public void P0(ArrayList<x3> arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("MessagesAsListLoader", "addNewMultiItem num of items:" + arrayList.size());
            g1(new q(this, arrayList));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1() {
        if (H1(this.f18293g.size() - 1)) {
            z2();
        }
        s2();
        A2();
        c1();
    }

    private void Q0(ArrayList<x3> arrayList, boolean z10) {
        if (arrayList == null || arrayList.isEmpty()) {
            u7.c.f17176a.a("MessagesAsListLoader", "MessagesAsListLoader addOldMultiItem no messages.");
            return;
        }
        r2();
        C2();
        this.f18307u = true;
        g1(new u(this, arrayList, z10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            this.f18297k.put(str2, str);
            RecyclerView recyclerView = this.f18291e.get();
            if (recyclerView != null) {
                RecyclerView.h adapter = recyclerView.getAdapter();
                for (int i10 = 0; i10 < this.f18293g.size(); i10++) {
                    x3 x3Var = this.f18293g.get(i10);
                    if (TextUtils.equals(x3Var.j().g(), str2)) {
                        x3Var.m(str);
                        Bundle bundle = new Bundle();
                        bundle.putString("EXTRA_AGENT_AVATAR", str);
                        if (adapter != null) {
                            adapter.notifyItemChanged(i10, bundle);
                        }
                    }
                }
            }
        }
    }

    private void Q2(int i10, z3 z3Var, boolean z10) {
        z3 j10 = this.f18293g.get(i10).j();
        if (j10.h() == -4) {
            if (TextUtils.equals(j10.e(), z3Var.e())) {
                j10.k(z3Var.b());
                j10.q(z3Var.i());
            } else if (z10) {
                j10.m(z3Var.e());
                j10.k(z3Var.b());
                j10.q(z3Var.i());
                new Bundle().putString("EXTRA_MESSAGE_TEXT", z3Var.e());
                this.f18289c.n(i10, new Bundle());
            }
            int i11 = i10 + 1;
            if (i11 <= this.f18293g.size() - 1) {
                z3 j11 = this.f18293g.get(i11).j();
                if (j11.t() == z3.c.AGENT_QUICK_REPLIES) {
                    j11.q(z3Var.i() + 1);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void R0(ArrayList<x3> arrayList) {
        S0(arrayList, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(boolean z10) {
        int size = this.f18293g.size();
        this.f18293g.clear();
        this.f18309w.b();
        this.f18303q = -1;
        this.f18302p = 0;
        this.f18289c.u(0, size);
        if (z10) {
            G0();
        }
    }

    /* access modifiers changed from: private */
    public void R2(ArrayList<x3> arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("MessagesAsListLoader", "updateMessages num of items:" + arrayList.size());
            g1(new f8.p(this, arrayList));
        }
    }

    private void S0(ArrayList<x3> arrayList, boolean z10) {
        if (arrayList == null || arrayList.isEmpty()) {
            u7.c.f17176a.a("MessagesAsListLoader", "MessagesAsListLoader addOldMultiItem no messages.");
            return;
        }
        r2();
        C2();
        this.f18307u = true;
        g1(new c(arrayList, z10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1() {
        u7.c.f17176a.a("MessagesAsListLoader_LOAD", "removing empty state!");
        g0 g0Var = this.f18292f;
        if (g0Var != null) {
            g0Var.l0();
        }
    }

    /* access modifiers changed from: private */
    public void S2(x3 x3Var) {
        g1(new o(this, x3Var));
    }

    /* access modifiers changed from: private */
    public void T0(boolean z10) {
        String str;
        d4 i10 = this.f18287a.i(this.f18290d);
        this.f18296j = i10;
        if (i10 == null || !i10.h()) {
            u7.c.f17176a.c("MessagesAsListLoader", u7.b.QUICK_REPLIES, "addQuickRepliesMessage: QuickReplies is null or not valid. Hiding current QR message");
            B1();
            return;
        }
        j0 a10 = n0.b().a();
        int i11 = 1;
        int size = this.f18293g.size() - 1;
        while (size >= 0) {
            x3 x3Var = this.f18293g.get(size);
            z3.c t10 = x3Var.j().t();
            if (K2(x3Var) && this.f18296j.g()) {
                int i12 = size + 1;
                int indexOf = this.f18293g.indexOf(this.f18294h);
                if (indexOf > -1) {
                    u7.c.f17176a.a("MessagesAsListLoader", "removing QuickReplies from index: " + indexOf);
                    u2(indexOf, "addQuickRepliesMessage");
                    this.f18289c.t(indexOf);
                    this.f18294h = null;
                    i12--;
                } else {
                    i11 = 2;
                }
                o3 u10 = a10.f28014e.u();
                if (u10 == null || u10.h() == f7.g.POST_SURVEY) {
                    str = x3Var.j().b();
                } else {
                    str = "";
                }
                if (d2() || e2()) {
                    d4.m(this.f18290d, v1().c(this.f18306t));
                    this.f18287a.r();
                    this.f18296j = this.f18287a.i(this.f18290d);
                }
                u7.c.f17176a.a("MessagesAsListLoader", "addQuickRepliesMessage: generate and add QuickReplies message to dateSet");
                x3 b10 = x3.b(this.f18296j.e(), x3Var.j().i(), str);
                this.f18294h = b10;
                K0(b10, i12, "addQuickRepliesMessage");
                if (z10) {
                    this.f18289c.B(0, this.f18293g.size(), z10);
                    return;
                } else {
                    this.f18289c.C(size, i11, 0);
                    return;
                }
            } else if (t10 == z3.c.AGENT_QUICK_REPLIES) {
                u7.c.f17176a.a("MessagesAsListLoader", "addQuickRepliesMessage: last message is QuickReplies. Leave it as is.");
                return;
            } else if (t10 == z3.c.SYSTEM_MASKED || t10 == z3.c.CONTROLLER_SYSTEM || t10 == z3.c.SYSTEM_RESOLVED) {
                u7.c.f17176a.a("MessagesAsListLoader", "addQuickRepliesMessage: last message is system, continue to the previous one");
                size--;
            } else if (z3.c.isAgent(t10)) {
                C1();
                return;
            } else {
                u7.c.f17176a.a("MessagesAsListLoader", "addQuickRepliesMessage: last message is not agent nor system. Not adding quick replies and removing any displayed one");
                if (this.f18296j.f() != -4 || z3.c.isConsumer(t10)) {
                    C1();
                    return;
                }
                return;
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(String str, ArrayList arrayList) {
        if (arrayList.size() == 0) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("MessagesAsListLoader", "No open dialogs found for conversation ID: " + str);
        } else if (arrayList.size() != 1) {
            u7.c cVar2 = u7.c.f17176a;
            r7.a aVar = r7.a.ERR_000000FA;
            cVar2.d("MessagesAsListLoader", aVar, "There are more than one open dialogs (" + arrayList.size() + ") of conversation! Conversation ID: " + str);
            e1();
        } else if (((o3) arrayList.get(0)).e().equals(str)) {
            e1();
        }
    }

    private void T2(int i10, boolean z10) {
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18291e.get();
        if (chatMessageListRecyclerView != null) {
            this.f18302p += i10;
            int i11 = this.f18303q;
            if (i11 < 0 || i11 >= this.f18293g.size()) {
                u7.c.f17176a.d("MessagesAsListLoader", r7.a.ERR_00000104, "IndexOutOfBoundsException at: " + this.f18303q + " when getting indexNumOfUnreadAgentMessage. Data set size: " + this.f18293g.size());
                return;
            }
            int size = this.f18293g.size();
            int i12 = this.f18303q;
            int i13 = 0;
            if (size - (this.f18302p + i12) > 1) {
                int i14 = 0;
                while (i12 < this.f18293g.size()) {
                    if (this.f18293g.get(i12).j().t().equals(z3.c.UNREAD_INDICATOR)) {
                        u7.c.f17176a.a("MessagesAsListLoader", "updateUnreadMessage: removing unread banner at position: " + i12);
                        u2(i12, "updateUnreadMessage");
                        this.f18289c.t(i12);
                        i14 = 1;
                    } else if (D1(this.f18293g.get(i12))) {
                        i13++;
                    }
                    i12++;
                }
                int size2 = this.f18293g.size() - this.f18302p;
                this.f18303q = size2;
                if (!z10) {
                    this.f18303q = size2 - i13;
                }
                if (c2()) {
                    this.f18303q--;
                }
                i13 = i14;
            }
            x3 c10 = x3.c(chatMessageListRecyclerView.getContext(), this.f18302p, this.f18293g.get(this.f18303q).j().i());
            this.f18295i = c10;
            if (i13 == 0) {
                this.f18293g.set(this.f18303q, c10);
                this.f18289c.n(this.f18303q, x3.k(this.f18295i));
                u7.c.f17176a.a("MessagesAsListLoader_MERGER", "updating already existed unread message at position - " + this.f18303q + " with new value: " + this.f18302p);
            } else {
                K0(c10, this.f18303q, "addUnreadMessage");
                this.f18289c.j(this.f18303q, this.f18302p);
                u7.c.f17176a.a("MessagesAsListLoader_MERGER", "Adding new unread message at position - " + this.f18303q + " with value: " + this.f18302p);
            }
            i2();
        }
    }

    private void U0(int i10, int i11) {
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18291e.get();
        if (chatMessageListRecyclerView != null) {
            this.f18302p = i10;
            this.f18303q = i11;
            if (i11 < 0 || i11 >= this.f18293g.size()) {
                u7.c cVar = u7.c.f17176a;
                r7.a aVar = r7.a.ERR_00000105;
                cVar.d("MessagesAsListLoader", aVar, "IndexOutOfBoundsException at: " + this.f18303q + " when getting indexNumOfUnreadAgentMessage. Data set size: " + this.f18293g.size());
                return;
            }
            x3 c10 = x3.c(chatMessageListRecyclerView.getContext(), this.f18302p, this.f18293g.get(this.f18303q).j().i());
            this.f18295i = c10;
            K0(c10, this.f18303q, "addUnreadMessage");
            this.f18289c.j(this.f18303q, this.f18302p);
            u7.c cVar2 = u7.c.f17176a;
            cVar2.a("MessagesAsListLoader_MERGER", "Creating new unread message at position - " + this.f18303q + " with new value: " + this.f18302p);
            i2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(String str, o3 o3Var) {
        if (o3Var == null) {
            u7.c.f17176a.e("MessagesAsListLoader", r7.a.ERR_000000F9, "Error: No active dialog", new RuntimeException());
            e1();
        } else if (o3Var.g().equals(str)) {
            e1();
        }
    }

    /* access modifiers changed from: private */
    public void U2(String str, x3 x3Var) {
        g1(new r(this, str, x3Var.j()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1(String str, long j10) {
        int p12;
        if (this.f18291e.get() != null && (p12 = p1(str)) != -1) {
            x3 remove = this.f18293g.remove(p12);
            z3 j11 = remove.j();
            ArrayList arrayList = new ArrayList();
            if (j11.h() == -4) {
                j11.q(j10);
                x3 j12 = j1(p12);
                if (j12 != null) {
                    z3 j13 = j12.j();
                    if (j13.t().equals(z3.c.AGENT_QUICK_REPLIES)) {
                        j13.q(j10 + 1);
                    }
                }
                this.f18289c.t(p12);
                arrayList.add(remove);
            } else if (z3.c.isConsumerMaskedMessage(j11.t())) {
                j11.q(j10);
                x3 remove2 = this.f18293g.remove(p12);
                remove2.j().q(j10 + 1);
                this.f18289c.t(p12);
                this.f18289c.t(p12);
                arrayList.add(remove);
                arrayList.add(remove2);
            } else if (j10 > j11.i()) {
                j11.q(j10);
                this.f18289c.t(p12);
                arrayList.add(remove);
            } else {
                this.f18293g.add(p12, remove);
                return;
            }
            g2(arrayList, false);
        }
    }

    /* access modifiers changed from: private */
    public void V2() {
        if (d2()) {
            x3 k12 = k1();
            d4.m(this.f18290d, v1().c(this.f18306t));
            this.f18287a.r();
            d4 i10 = this.f18287a.i(this.f18290d);
            this.f18296j = i10;
            this.f18294h = x3.b(i10.e(), k12.j().i(), k12.j().b());
            ArrayList<x3> arrayList = this.f18293g;
            arrayList.set(arrayList.size() - 1, this.f18294h);
            this.f18289c.n(this.f18293g.size() - 1, (Bundle) null);
        }
    }

    /* access modifiers changed from: private */
    public void W0(x3 x3Var, n8.b bVar, r2.f.a aVar) {
        int i10;
        int i11;
        if (x3Var.j().s() != z3.b.OFFLINE || d2() || e2()) {
            int size = this.f18293g.size() - 1;
            while (true) {
                if (i10 <= 0) {
                    i10 = 0;
                    break;
                }
                z3 j10 = this.f18293g.get(i10).j();
                if (j10.t().equals(z3.c.LOADING) || j10.t().equals(z3.c.DATE_HEADER)) {
                    size = i10 - 1;
                } else if (j10.t().equals(z3.c.AGENT_QUICK_REPLIES)) {
                    i10--;
                    if (this.f18293g.get(i10).j().h() == -4) {
                        i11 = 2;
                    } else {
                        return;
                    }
                } else if (j10.h() == -4) {
                    i11 = 1;
                } else {
                    i10++;
                }
            }
            i11 = 0;
            for (int i12 = 0; i12 < i11; i12++) {
                this.f18293g.remove(i10);
                this.f18289c.t(i10);
            }
            if (bVar.a() == b.C0264b.EVERY_CONVERSATION) {
                X0(i10, x3Var, bVar);
                aVar.a(true);
            } else if (E1()) {
                x3 j12 = j1(i10);
                if (j12 != null && j12.j().t().equals(z3.c.DATE_HEADER)) {
                    i10++;
                }
                X0(i10, x3Var, bVar);
                aVar.a(true);
            } else {
                aVar.a(false);
            }
        } else {
            X0(this.f18293g.size(), x3Var, bVar);
            aVar.a(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W1(x3 x3Var, ChatMessageListRecyclerView chatMessageListRecyclerView, g gVar, o3 o3Var) {
        String str;
        if (o3Var != null) {
            f7.b d10 = o3Var.d();
            String e10 = x3Var.j().e();
            if (d10 == f7.b.CONSUMER) {
                e10 = r1(chatMessageListRecyclerView.getContext().getString(y.lp_conversation_ended_by_you), x3Var.j().i(), (String) null);
            } else if (d10 == f7.b.AGENT) {
                if (!TextUtils.isEmpty(x3Var.e())) {
                    str = chatMessageListRecyclerView.getContext().getString(y.lp_conversation_ended_by_agent_with_name);
                } else {
                    str = chatMessageListRecyclerView.getContext().getString(y.lp_conversation_ended_by_agent_no_name);
                }
                e10 = r1(str, x3Var.j().i(), x3Var.e());
            }
            x3Var.j().m(e10);
            for (int i10 = 0; i10 < this.f18293g.size(); i10++) {
                if (this.f18293g.get(i10).j().t() == z3.c.SYSTEM_RESOLVED) {
                    this.f18289c.n(i10, (Bundle) null);
                }
            }
            if (gVar != null) {
                gVar.a(x3Var);
            }
        }
    }

    private void X0(int i10, x3 x3Var, n8.b bVar) {
        H0(x3Var, i10, true, 0);
        d4.m(this.f18290d, bVar.c(this.f18306t));
        this.f18287a.r();
        T0(false);
        J2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X1() {
        g0 g0Var = this.f18292f;
        if (g0Var != null) {
            g0Var.Y();
        }
    }

    /* access modifiers changed from: private */
    public void Y0(@NonNull ChatMessageListRecyclerView chatMessageListRecyclerView, int i10) {
        Z0(chatMessageListRecyclerView, chatMessageListRecyclerView.getResources().getString(i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y1(ArrayList arrayList) {
        g2(arrayList, false);
    }

    private void Z0(@NonNull ChatMessageListRecyclerView chatMessageListRecyclerView, CharSequence charSequence) {
        z7.a announcer = chatMessageListRecyclerView.getAnnouncer();
        if (announcer != null) {
            announcer.p(charSequence);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z1(x3 x3Var) {
        int size = this.f18293g.size() - 1;
        while (size > 0) {
            z3 j10 = this.f18293g.get(size).j();
            if (!j10.b().equals("KEY_WELCOME_DIALOG_ID") || j10.h() != -4) {
                size--;
            } else {
                Q2(size, x3Var.j(), true);
                return;
            }
        }
    }

    private void a1(int i10) {
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18291e.get();
        if (chatMessageListRecyclerView != null) {
            if (this.f18302p == 0) {
                u7.c.f17176a.a("MessagesAsListLoader", "changeUnreadMessagePosition: numOfUnreadAgentMessages = 0");
                return;
            }
            u2(this.f18303q, "changeUnreadMessagePosition");
            int i11 = i10 - 1;
            if (i11 < 0 || i11 >= this.f18293g.size()) {
                u7.c.f17176a.d("MessagesAsListLoader", r7.a.ERR_00000102, "IndexOutOfBoundsException at: " + i11 + " when getting firstUnreadAgentItemPosition. Data set size: " + this.f18293g.size());
                return;
            }
            x3 c10 = x3.c(chatMessageListRecyclerView.getContext(), this.f18302p, this.f18293g.get(i11).j().i());
            this.f18295i = c10;
            K0(c10, i11, "changeUnreadMessagePosition");
            this.f18289c.f(this.f18303q, i11);
            u7.c.f17176a.a("MessagesAsListLoader_MERGER", "moving already existed message from position - " + this.f18303q + " to position: " + i11 + " with new value: " + this.f18302p);
            this.f18303q = i11;
            this.f18289c.n(i11, x3.k(this.f18295i));
            i2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a2(String str, z3 z3Var) {
        int i10 = 0;
        while (i10 < this.f18293g.size() && !TextUtils.equals(this.f18293g.get(i10).j().b(), str)) {
            i10++;
        }
        int i11 = i10 - 1;
        if (i11 >= 0) {
            Q2(i11, z3Var, false);
            return;
        }
        int i12 = i10 - 2;
        if (i12 >= 0) {
            Q2(i12, z3Var, false);
        }
    }

    /* access modifiers changed from: private */
    public int b1(List<x3> list) {
        boolean z10;
        String x10 = this.f18287a.x(this.f18290d);
        while (true) {
            int i10 = 0;
            for (x3 next : list) {
                if (z3.c.isAgent(next.j().t())) {
                    boolean isReceivedMessageNotRead = next.j().s().isReceivedMessageNotRead();
                    if (next.j().h() != -5) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (isReceivedMessageNotRead && z10) {
                        i10++;
                        u7.c cVar = u7.c.f17176a;
                        cVar.a("MessagesAsListLoader_MERGER", "checkIfAllMessagesAreFromAgent, item is NOT read. counter set to " + i10);
                    } else if (next.j().v(x10)) {
                        u7.c.f17176a.a("MessagesAsListLoader_MERGER", "checkIfAllMessagesAreFromAgent, isSystemMessageFromAgent. keeping counter");
                    }
                } else if (next.j().t() != z3.c.CONTROLLER_SYSTEM) {
                }
            }
            return i10;
        }
    }

    /* access modifiers changed from: private */
    public boolean b2() {
        if (!this.f18293g.isEmpty()) {
            ArrayList<x3> arrayList = this.f18293g;
            if (arrayList.get(arrayList.size() - 1).j().h() == -5) {
                return true;
            }
            return false;
        }
        u7.c.f17176a.a("MessagesAsListLoader", "lastMessageOutboundCampaignMessage: false");
        return false;
    }

    private void c1() {
        if (K1()) {
            q2(false);
        }
    }

    /* access modifiers changed from: private */
    public boolean c2() {
        return I1(k1());
    }

    /* access modifiers changed from: private */
    public boolean d1() {
        if (this.f18293g.size() != 1) {
            return false;
        }
        z3 j10 = j1(0).j();
        if (j10.t() == z3.c.LOADING || j10.t() == z3.c.DATE_HEADER) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public boolean d2() {
        if (this.f18293g.size() <= 1) {
            return false;
        }
        ArrayList<x3> arrayList = this.f18293g;
        z3 j10 = arrayList.get(arrayList.size() - 2).j();
        if (k1().j().t() == z3.c.AGENT_QUICK_REPLIES && j10.h() == -4) {
            return true;
        }
        return false;
    }

    private void e1() {
        if (w1() != b.C0264b.EVERY_CONVERSATION) {
            if (this.f18296j != null) {
                d4.a(this.f18290d);
                this.f18287a.r();
                this.f18296j = null;
            }
            B1();
        }
    }

    /* access modifiers changed from: private */
    public boolean e2() {
        return k1() != null && k1().j().h() == -4;
    }

    /* access modifiers changed from: private */
    public void f1(Runnable runnable) {
        if (n0.b().a().d0()) {
            u7.c.f17176a.a("MessagesAsListLoader_LOAD", "Still fetching history...");
        } else {
            g1(runnable);
        }
    }

    /* access modifiers changed from: private */
    public void f2(int i10) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("MessagesAsListLoader_LOAD", "loadAccordingToUI " + i10);
        if (i10 < 10) {
            cVar.a("MessagesAsListLoader_LOAD", "loadAccordingToUI - need to load more items");
            this.f18298l = true;
            long i12 = i1();
            this.f18304r.v();
            this.f18287a.E(r2.g.TargetId, this.f18290d, this.f18289c.c(), i12 - 1, -1).g(new b()).c();
        }
    }

    /* access modifiers changed from: private */
    public void g1(Runnable runnable) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
            return;
        }
        RecyclerView recyclerView = this.f18291e.get();
        if (recyclerView == null) {
            u7.c.f17176a.a("MessagesAsListLoader", "Can not execute runnable, reference to recycle view was cleared");
        } else {
            recyclerView.post(runnable);
        }
    }

    /* access modifiers changed from: private */
    public void g2(ArrayList<x3> arrayList, boolean z10) {
        if (arrayList != null && !arrayList.isEmpty()) {
            boolean isEmpty = this.f18293g.isEmpty();
            if (isEmpty) {
                N0(arrayList, z10);
                u7.c cVar = u7.c.f17176a;
                cVar.a("MessagesAsListLoader_MERGER", "On history loaded for the first time. 0 - " + arrayList.size());
                this.f18289c.B(0, arrayList.size(), isEmpty);
                return;
            }
            int size = this.f18293g.size();
            int q12 = q1(arrayList.get(0));
            u7.c cVar2 = u7.c.f17176a;
            cVar2.a("MessagesAsListLoader_MERGER", "getPositionMergeStarts = " + q12);
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            int i13 = -1;
            while (i10 < arrayList.size()) {
                if (q12 == this.f18293g.size()) {
                    N0(new ArrayList(arrayList.subList(i10, arrayList.size())), z10);
                    return;
                } else if (q12 < 0 || q12 >= this.f18293g.size()) {
                    u7.c cVar3 = u7.c.f17176a;
                    r7.a aVar = r7.a.ERR_000000FE;
                    cVar3.d("MessagesAsListLoader", aVar, "IndexOutOfBoundsException at: " + q12 + " when getting index1. Data set size: " + this.f18293g.size());
                    return;
                } else {
                    x3 x3Var = this.f18293g.get(q12);
                    int l10 = x3Var.l(arrayList.get(i10));
                    if (l10 == 0) {
                        Bundle p10 = this.f18293g.get(q12).p(arrayList.get(i10));
                        i10++;
                        if (p10 != null && !p10.isEmpty()) {
                            this.f18289c.n(q12, p10);
                        }
                        if (i10 == arrayList.size() && this.f18294h != null) {
                            T0(false);
                        }
                    } else if (!(l10 != 1 || x3Var.j().t() == z3.c.UNREAD_INDICATOR || x3Var.j().t() == z3.c.AGENT_IS_TYPING_INDICATOR)) {
                        int i14 = i10 + 1;
                        i12 = H0(arrayList.get(i10), q12, z10, i12);
                        if (i12 == 0) {
                            i13 = -1;
                        } else if (i12 == 1 && i13 == -1) {
                            i13 = q12;
                        }
                        i11++;
                        h2(q12, 1);
                        i10 = i14;
                    }
                    q12++;
                }
            }
            if (z10 && i11 > 0) {
                if (arrayList.size() == 1 && arrayList.get(0).j().t() == z3.c.CONTROLLER_SYSTEM) {
                    u7.c.f17176a.i("MessagesAsListLoader", "Skipping unread messages count changes to prevent unread messages banner disappearing when controller messages received.");
                } else {
                    x1(i11, z10, i12, i13, true ^ H1(size));
                }
            }
            J2();
        }
    }

    /* access modifiers changed from: private */
    public void h2(int i10, int i11) {
        int i12 = this.f18303q;
        if (i12 >= i10) {
            this.f18303q = i12 + i11;
            u7.c cVar = u7.c.f17176a;
            cVar.a("MessagesAsListLoader_MERGER", "move Index Unread Message by: " + i11 + " new value: " + this.f18303q);
        }
    }

    /* access modifiers changed from: private */
    public long i1() {
        int size = this.f18293g.size();
        for (int i10 = 0; i10 < size; i10++) {
            x3 x3Var = this.f18293g.get(i10);
            z3.c o12 = o1(this.f18293g.get(i10));
            if (!o12.equals(z3.c.SYSTEM_RESOLVED) && !((((o12.equals(z3.c.DATE_HEADER) | o12.equals(z3.c.LOADING)) | o12.equals(z3.c.UNREAD_INDICATOR)) | o12.equals(z3.c.AGENT_IS_TYPING_INDICATOR)) | o12.equals(z3.c.SYSTEM_DIALOG_RESOLVED))) {
                return n1(x3Var);
            }
        }
        return 0;
    }

    /* access modifiers changed from: private */
    public void i2() {
        String str;
        int i10;
        if (this.f18302p != -1) {
            int size = this.f18293g.size() - 1;
            while (size >= 0 && this.f18293g.get(size).j().v(this.f18287a.x(this.f18290d))) {
                size--;
            }
            if (size < 0) {
                u7.c.f17176a.d("MessagesAsListLoader", r7.a.ERR_00000103, "IndexOutOfBoundsException at: " + size + " when getting lastAgentMessagePosition. Data set size: " + this.f18293g.size());
                return;
            }
            x3 x3Var = this.f18293g.get(size);
            if (x3Var.j().t() == z3.c.AGENT_MARKDOWN_HYPERLINK) {
                str = i8.a.f18524a.c(x3Var.j().e());
            } else if (x3Var.j().t() == z3.c.COBROWSE) {
                str = this.f18293g.get(size - 1).j().r();
            } else if (x3Var.j().t() != z3.c.AGENT_QUICK_REPLIES || size - 1 <= 0) {
                str = x3Var.j().r();
            } else {
                str = this.f18293g.get(i10).j().r();
            }
        } else {
            str = null;
        }
        this.f18300n = false;
        this.f18289c.m(this.f18302p, str, this.f18303q);
    }

    /* access modifiers changed from: private */
    public long l1() {
        return s1(this.f18293g.size() - 1);
    }

    /* access modifiers changed from: private */
    public x3 m1(String str) {
        Iterator<x3> it = this.f18293g.iterator();
        while (it.hasNext()) {
            x3 next = it.next();
            z3 j10 = next.j();
            if (j10 != null && Objects.equals(j10.c(), str)) {
                return next;
            }
        }
        return null;
    }

    private long n1(@Nullable x3 x3Var) {
        if (x3Var == null) {
            return 0;
        }
        return x3Var.j().i();
    }

    /* access modifiers changed from: private */
    public z3.c o1(@Nullable x3 x3Var) {
        if (x3Var == null) {
            return z3.c.DATE_HEADER;
        }
        return x3Var.j().t();
    }

    /* access modifiers changed from: private */
    public boolean o2() {
        boolean z10;
        j0 a10 = n0.b().a();
        if (!a10.Z(this.f18290d) || !a10.b(this.f18290d)) {
            z10 = false;
        } else {
            d4.m(this.f18290d, v1().c(this.f18306t));
            this.f18287a.r();
            this.f18296j = null;
            this.f18288b.h(this.f18290d);
            z10 = true;
        }
        u7.c cVar = u7.c.f17176a;
        cVar.a("MessagesAsListLoader", "performAddWelcomeMessage().added = " + z10);
        return z10;
    }

    private int p1(String str) {
        for (int size = this.f18293g.size() - 1; size > 0; size--) {
            if (this.f18293g.get(size).j().c().equals(str)) {
                return size;
            }
        }
        return -1;
    }

    /* access modifiers changed from: private */
    public void p2(String str, String str2) {
        g1(new s(this, str2, str));
    }

    /* access modifiers changed from: private */
    public void q2(boolean z10) {
        g1(new w(this, z10));
    }

    private String r1(String str, long j10, String str2) {
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18291e.get();
        if (chatMessageListRecyclerView == null) {
            return "";
        }
        String format = s9.g.b(chatMessageListRecyclerView.getContext().getString(y.lp_date_time_format), 3, 3).format(new Date(j10));
        if (!TextUtils.isEmpty(str2)) {
            return String.format(str, new Object[]{str2, format});
        }
        return String.format(str, new Object[]{format});
    }

    /* access modifiers changed from: private */
    public void r2() {
        g1(new f8.y(this));
    }

    /* access modifiers changed from: private */
    public n8.b v1() {
        j0 a10 = n0.b().a();
        sb.c R = a10.R();
        if (R == null) {
            return a10.E().e();
        }
        return R.d(this.f18290d);
    }

    private b.C0264b w1() {
        j0 a10 = n0.b().a();
        sb.c R = a10.R();
        if (R == null) {
            return a10.E().e().a();
        }
        return R.e(this.f18290d);
    }

    /* access modifiers changed from: private */
    public void w2(String str) {
        f fVar;
        ListIterator<x3> listIterator = this.f18293g.listIterator();
        int i10 = 0;
        while (true) {
            if (!listIterator.hasNext()) {
                i10 = -1;
                break;
            } else if (listIterator.next().j().c().equals(str)) {
                listIterator.remove();
                break;
            } else {
                i10++;
            }
        }
        if (i10 != -1 && (fVar = this.f18289c) != null) {
            fVar.t(i10);
        }
    }

    /* access modifiers changed from: private */
    public void x1(int i10, boolean z10, int i11, int i12, boolean z11) {
        if (this.f18305s) {
            boolean z12 = this.f18300n;
            if (z12 && this.f18303q > -1) {
                this.f18300n = false;
                this.f18302p = 0;
                if (this.f18301o) {
                    a1(this.f18293g.size() - i10);
                } else {
                    z2();
                }
            }
            int i13 = this.f18303q;
            if (i13 <= -1) {
                if (i11 == 1 && ((!z11 || this.f18293g.size() == 2) && z10)) {
                    boolean c22 = c2();
                    int size = ((this.f18293g.size() - 1) - (c22 ? 1 : 0)) - i11;
                    x3 j12 = j1(size);
                    if (j12 == null || !z3.c.isSystemResolved(j12.j().t())) {
                        u7.c.f17176a.d("MessagesAsListLoader", r7.a.ERR_00000100, "recyclerView data set is empty");
                    } else {
                        u7.c.f17176a.a("MessagesAsListLoader", "exNotification after resolve so is not counted as unread");
                        this.f18289c.C(size + 1, c22 + i11, 0);
                        return;
                    }
                }
                u7.c cVar = u7.c.f17176a;
                cVar.a("MessagesAsListLoader_MERGER", "No unread message exists checking if need to create one tempAgentMsgCount= " + i11 + " newMsgCount= " + i10 + " isUINotFocusOnLastItem = " + z11 + " newMessagesFromQuery = " + z10);
                if (i11 <= 0) {
                    return;
                }
                if (!z10 && !z11) {
                    return;
                }
                if (i12 < this.f18293g.size()) {
                    U0(i11, i12);
                    return;
                }
                r7.a aVar = r7.a.ERR_00000101;
                cVar.d("MessagesAsListLoader", aVar, "Preventing an 'index out of bounds exception': index " + i12 + ", size " + this.f18293g.size());
            } else if (i13 < i12) {
                u7.c cVar2 = u7.c.f17176a;
                cVar2.a("MessagesAsListLoader_MERGER", "handle unread messages. adding new agent messages after exists unread message : " + i11 + ". positionOfFirstAgentItemInserted = " + i12);
                if (i11 == i10) {
                    T2(i11, z12);
                } else if (i11 > 0) {
                    this.f18302p = i11;
                    a1(this.f18293g.size() - i11);
                } else if (i11 == 0) {
                    z2();
                }
            } else {
                u7.c cVar3 = u7.c.f17176a;
                cVar3.a("MessagesAsListLoader_MERGER", "handle unread messages. adding new agent messages *before* exists unread message : " + i11 + ". positionOfFirstAgentItemInserted = " + i12);
                if (i11 > 0) {
                    T2(i11, z12);
                    a1(i12);
                } else if (i11 == 0) {
                    int size2 = (this.f18293g.size() - 1) - this.f18302p;
                    cVar3.a("MessagesAsListLoader", "we want to check if we have a system resolved in spot:" + size2);
                    if (size2 < 0 || size2 >= this.f18293g.size()) {
                        r7.a aVar2 = r7.a.ERR_000000FF;
                        cVar3.d("MessagesAsListLoader", aVar2, "IndexOutOfBoundsException at: " + size2 + " when getting positionOfCheck. Data set size: " + this.f18293g.size());
                    } else if (this.f18293g.get(size2).j().t().equals(z3.c.SYSTEM_RESOLVED)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("we do have the system resolved at ");
                        sb2.append(size2);
                        sb2.append(". So, we move the unreadIndicator to sequence ");
                        int i14 = size2 + 1;
                        sb2.append(i14);
                        cVar3.a("MessagesAsListLoader", sb2.toString());
                        a1(i14);
                    }
                }
            }
        }
    }

    private void z2() {
        u7.c cVar = u7.c.f17176a;
        cVar.a("MessagesAsListLoader", "removeUnreadMessages: indexNumOfUnreadAgentMessage = " + this.f18303q);
        if (this.f18303q != -1) {
            g1(new d());
        }
    }

    public void C1() {
        int indexOf = this.f18293g.indexOf(this.f18294h);
        if (this.f18296j != null && indexOf > -1) {
            this.f18296j.l(O2(this.f18294h.j()));
        }
        B1();
    }

    public void F2(g0 g0Var) {
        this.f18292f = g0Var;
    }

    public boolean H1(int i10) {
        int x10 = this.f18289c.x();
        int D = this.f18289c.D();
        u7.c cVar = u7.c.f17176a;
        cVar.a("MessagesAsListLoader_MERGER", "isItemAtPositionVisible - firstVisibleItemPosition: " + x10 + " , lastVisibleItemPosition: " + D + " itemPosition: " + i10);
        if (D + 2 <= i10 || x10 + 1 >= i10) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public void H2(boolean z10) {
        this.f18300n = z10;
    }

    public boolean I1(x3 x3Var) {
        return x3Var != null && x3Var.j().t() == z3.c.AGENT_QUICK_REPLIES;
    }

    /* access modifiers changed from: package-private */
    public void I2(boolean z10) {
        this.f18301o = z10;
    }

    public boolean J1() {
        return this.f18301o;
    }

    public int P2() {
        return this.f18293g.size();
    }

    public boolean V0() {
        if (w1() == b.C0264b.EVERY_CONVERSATION) {
            return o2();
        }
        return false;
    }

    public void a(int i10, int i11) {
        if (i10 < this.f18293g.size() - 1 && i10 > 0) {
            x3 x3Var = this.f18293g.get(i10);
            if (o1(x3Var) == z3.c.DATE_HEADER) {
                this.f18293g.remove(i10);
                if (G1(i11)) {
                    this.f18293g.add(i11, x3Var);
                    this.f18289c.f(i10, i11);
                }
            }
        }
    }

    public void b(int i10, @NonNull x3 x3Var) {
        if (G1(i10)) {
            this.f18293g.add(i10, x3Var);
            this.f18289c.d(i10);
        }
    }

    public synchronized String h1(String str) {
        String str2;
        String str3;
        str2 = this.f18297k.get(str);
        if (TextUtils.isEmpty(str2)) {
            a4 I = this.f18287a.I(str);
            if (I == null) {
                str3 = "";
            } else {
                str3 = I.a();
            }
            str2 = str3;
        }
        return str2;
    }

    @Nullable
    public x3 j1(int i10) {
        if (i10 >= 0 && i10 < this.f18293g.size()) {
            return this.f18293g.get(i10);
        }
        u7.c cVar = u7.c.f17176a;
        r7.a aVar = r7.a.ERR_000000FC;
        cVar.d("MessagesAsListLoader", aVar, "IndexOutOfBoundsException at: " + i10 + " when getting item. Data set size: " + this.f18293g.size());
        return null;
    }

    public void j2() {
        g1(new x(this));
    }

    public x3 k1() {
        if (this.f18293g.isEmpty()) {
            return null;
        }
        return this.f18293g.get(this.f18293g.size() - 1);
    }

    public void k2() {
        this.f18306t = true;
        this.f18299m = false;
        u7.c cVar = u7.c.f17176a;
        cVar.a("MessagesAsListLoader_LOAD", "onConnectionAvailable");
        j0 a10 = n0.b().a();
        if (this.f18293g.isEmpty()) {
            if (!F1(a10) || this.f18307u || this.f18308v) {
                if (!a10.f28010a.q(this.f18290d) || this.f18307u || this.f18308v || !M2(a10)) {
                    cVar.a("MessagesAsListLoader_LOAD", "no data! showing history loading til we know whats our status");
                    this.f18304r.v();
                    return;
                }
                C2();
                o2();
            } else if (N2(a10)) {
                C2();
                V0();
            } else {
                G2();
            }
        } else if (!a10.f28010a.q(this.f18290d)) {
            cVar.a("MessagesAsListLoader_LOAD", "data exists! showing new messages loading til we gets an update");
            this.f18304r.w();
            cVar.a("MessagesAsListLoader_LOAD", "data exists! checking if we need to load history according to ui position.");
            n2(this.f18289c.x());
            g1(new v(this));
        } else {
            cVar.a("MessagesAsListLoader_LOAD", "data exists! already updated. ");
        }
    }

    public void l2() {
        u7.c.f17176a.a("MessagesAsListLoader_LOAD", "onConnectionLost - removing loading old messages indicator");
        this.f18306t = false;
        this.f18299m = true;
        this.f18304r.u();
        C2();
        this.f18304r.t();
        g1(new v(this));
    }

    public void m2() {
        J0();
    }

    public void n2(int i10) {
        if (!this.f18299m && !this.f18298l) {
            r2();
            f2(i10);
        }
    }

    public int q1(x3 x3Var) {
        int size = this.f18293g.size() - 1;
        int i10 = 0;
        while (i10 < size) {
            int i11 = (i10 + size) / 2;
            int l10 = x3Var.l(this.f18293g.get(i11));
            if (l10 == 1) {
                i10 = i11 + 1;
            } else if (l10 == -1) {
                size = i11;
            } else if (l10 == 0) {
                u7.c cVar = u7.c.f17176a;
                cVar.a("MessagesAsListLoader", "The same! returning position middle = " + i11);
                return i11;
            }
        }
        u7.c cVar2 = u7.c.f17176a;
        cVar2.a("MessagesAsListLoader", "Returning start = " + i10);
        return i10;
    }

    @VisibleForTesting
    public long s1(int i10) {
        int size = this.f18293g.size();
        if (i10 < 0 || i10 >= size) {
            return 0;
        }
        return n1(this.f18293g.get(i10));
    }

    public void s2() {
        if (b2()) {
            u7.c.f17176a.a("MessagesAsListLoader", "removeFirstOutboundMessage: Removing outbound welcome message");
            u2(this.f18293g.size() - 1, "removeFirstOutboundMessage");
            this.f18289c.t(this.f18293g.size());
            J2();
        }
    }

    /* access modifiers changed from: package-private */
    public int t1(int i10) {
        Iterator<x3> it = this.f18293g.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next().j().h() >= 0) {
                i11++;
                continue;
            }
            if (i11 > i10) {
                break;
            }
        }
        return i11;
    }

    public List<x3> t2(List<x3> list) {
        boolean z10 = !m7.b.b(p.enable_conversation_resolved_message);
        boolean z11 = !m7.b.b(p.enable_conversation_resolved_separator);
        boolean z12 = !m7.b.b(p.lp_enable_conversation_resolved_separator_on_auto_close);
        if (z11 && z10) {
            ArrayList arrayList = new ArrayList(list.size());
            for (x3 next : list) {
                if (!z3.c.isSystemResolved(next.j().t())) {
                    arrayList.add(next);
                }
            }
            return arrayList;
        } else if (!z12) {
            return list;
        } else {
            ArrayList arrayList2 = new ArrayList(list.size());
            for (x3 next2 : list) {
                if (next2.j().h() != -8) {
                    arrayList2.add(next2);
                }
            }
            return arrayList2;
        }
    }

    public int u1() {
        return this.f18303q;
    }

    public void u2(int i10, String str) {
        if (i10 >= this.f18293g.size() || i10 < 0) {
            u7.c cVar = u7.c.f17176a;
            r7.a aVar = r7.a.ERR_00000108;
            cVar.d("MessagesAsListLoader", aVar, "IndexOutOfBoundsException at: " + i10 + " when removing item. Data set size: " + this.f18293g.size() + ". Method name: " + str);
            return;
        }
        x3 remove = this.f18293g.remove(i10);
    }

    public void v2() {
        if (this.f18287a.e()) {
            this.f18287a.A();
        }
    }

    public void x2(String str) {
        n0.b().a().f28014e.p1(str).h(new z(this, str)).c();
    }

    public boolean y1() {
        int x10 = this.f18289c.x();
        int D = this.f18289c.D();
        if (x10 <= -1 || D <= -1) {
            return false;
        }
        return true;
    }

    public void y2(String str) {
        n0.b().a().f28014e.m1(this.f18290d).h(new a0(this, str)).c();
    }

    public void z1(String str) {
        u7.c.f17176a.a("MessagesAsListLoader", "hideCoBrowsMessage: Check If needs to remove coBrowse message from view");
        int size = this.f18293g.size();
        while (true) {
            size--;
            if (size < 0) {
                size = -1;
                break;
            }
            z3 j10 = this.f18293g.get(size).j();
            if (j10.t().equals(z3.c.COBROWSE) && j10.e().equals(str)) {
                break;
            }
        }
        if (size > -1) {
            u7.c.f17176a.a("MessagesAsListLoader", "hideCoBrowsMessage: removing coBrowse message from view");
            u2(size, "hideCoBrowsMessage");
            this.f18289c.t(size);
            this.f18287a.m();
            int i10 = this.f18303q;
            if (size < i10) {
                this.f18303q = i10 - 1;
            }
        }
    }
}
