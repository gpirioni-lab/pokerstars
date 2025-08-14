package bb;

import android.os.Bundle;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lb.r;
import org.jetbrains.annotations.NotNull;
import s9.a0;
import sa.j0;
import u7.c;
import x8.o;

@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0018\u0010\u0019J8\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0010\u001a\u00020\fR2\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u0011j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n`\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R2\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u0011j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n`\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014¨\u0006\u001b"}, d2 = {"Lbb/f0;", "", "Lsa/j0;", "controller", "", "brandID", "conversationId", "dialogId", "", "fromSeq", "", "updateUI", "", "d", "g", "h", "e", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "a", "Ljava/util/HashMap;", "subscribedDialogs", "b", "subscribedDialogUIUpdate", "<init>", "()V", "c", "messaging_release"}, k = 1, mv = {1, 6, 0})
public final class f0 {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f20452c = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final String f20453d = "TASK_SUCCESS";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final String f20454e = "TASK_ERROR_MESSAGE";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final String f20455f = "MESSAGE_EVENT_COMPLETED";
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private HashMap<String, Boolean> f20456a = new HashMap<>();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private HashMap<String, Boolean> f20457b = new HashMap<>();

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R \u0010\u0006\u001a\u00020\u00028\u0006XD¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR \u0010\f\u001a\u00020\u00028\u0006XD¢\u0006\u0012\n\u0004\b\f\u0010\u0007\u0012\u0004\b\u000e\u0010\u000b\u001a\u0004\b\r\u0010\tR \u0010\u000f\u001a\u00020\u00028\u0006XD¢\u0006\u0012\n\u0004\b\u000f\u0010\u0007\u0012\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0010\u0010\t¨\u0006\u0013"}, d2 = {"Lbb/f0$a;", "", "", "conversationId", "", "d", "SUCCESS", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "getSUCCESS$annotations", "()V", "ERROR_MESSAGE", "a", "getERROR_MESSAGE$annotations", "MESSAGE_EVENT_COMPLETED", "b", "getMESSAGE_EVENT_COMPLETED$annotations", "<init>", "messaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a() {
            return f0.f20454e;
        }

        @NotNull
        public final String b() {
            return f0.f20455f;
        }

        @NotNull
        public final String c() {
            return f0.f20453d;
        }

        public final void d(@NotNull String str) {
            Bundle bundle = new Bundle();
            a aVar = f0.f20452c;
            bundle.putBoolean(aVar.c(), false);
            a0.b(aVar.b() + str, bundle);
        }
    }

    @NotNull
    public static final String f() {
        return f20452c.a();
    }

    public final void d(@NotNull j0 j0Var, @NotNull String str, @NotNull String str2, @NotNull String str3, int i10, boolean z10) {
        if (i10 == -1) {
            i10 = 0;
        }
        String g10 = j0Var.f28011b.g(str);
        if (g10 == null) {
            c cVar = c.f17176a;
            cVar.p("SubscriptionManager", "The brand (wih ID: " + str + ") has no connection URL!");
        } else if (!this.f20456a.containsKey(str3)) {
            c cVar2 = c.f17176a;
            cVar2.p("SubscriptionManager", "Adding subscription for dialogId: " + str3 + " from seq: " + i10);
            this.f20456a.put(str3, Boolean.TRUE);
            this.f20457b.put(str3, Boolean.valueOf(z10));
            r rVar = new r(g10, str2, str3, Integer.valueOf(i10));
            rVar.a(new h0(rVar, j0Var, str3));
            o.c().j(rVar);
        } else {
            c cVar3 = c.f17176a;
            cVar3.p("SubscriptionManager", "Already added subscription for dialogId: " + str3 + " Subscription already exists!");
        }
    }

    public final void e() {
        this.f20456a.clear();
    }

    public final boolean g(@NotNull String str) {
        Boolean bool = this.f20456a.get(str);
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        if (Intrinsics.a(bool, Boolean.TRUE)) {
            c cVar = c.f17176a;
            cVar.p("SubscriptionManager", "onReceivedEvent! sending intent notification received for dialogId: " + str);
            Bundle bundle = new Bundle();
            bundle.putBoolean(f20453d, true);
            a0.b(f20455f + str, bundle);
            this.f20456a.put(str, Boolean.FALSE);
        }
        return bool.booleanValue();
    }

    public final boolean h(@NotNull String str) {
        Boolean bool = this.f20457b.get(str);
        this.f20457b.put(str, Boolean.TRUE);
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        return bool.booleanValue();
    }
}
