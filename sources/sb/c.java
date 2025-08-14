package sb;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import n8.b;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;
import sa.j0;
import sb.a;
import x7.e;
import x7.g;

@Metadata(bv = {}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00052\u00020\u0001:\u0002\u0006\u0007BA\b\u0002\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0010\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u0013\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013¢\u0006\u0004\b \u0010!J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\f\u001a\u00020\u0004R\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000eR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019R\u001e\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001c0\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lsb/c;", "", "", "brandId", "", "g", "a", "b", "Ln8/b$b;", "e", "Ln8/b;", "d", "c", "Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "responseSender", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "defaultWelcomeMessageProvider", "", "timeOutProvider", "Ljava/util/concurrent/ScheduledExecutorService;", "Ljava/util/concurrent/ScheduledExecutorService;", "requestsExecutor", "", "Ljava/util/concurrent/ScheduledFuture;", "f", "Ljava/util/List;", "pendingRequests", "<init>", "(Landroid/content/SharedPreferences;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "messaging_release"}, k = 1, mv = {1, 6, 0})
public final class c {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final a f28103g = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final SharedPreferences f28104a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Function1<String, Unit> f28105b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Function0<n8.b> f28106c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Function0<Long> f28107d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final ScheduledExecutorService f28108e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final List<ScheduledFuture<?>> f28109f;

    @Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007R\u0018\u0010\f\u001a\u00020\u0004*\u00020\u00068BX\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u000e¨\u0006\u0015"}, d2 = {"Lsb/c$a;", "", "", "content", "Ln8/b;", "c", "Lsa/j0;", "messaging", "Lsb/c;", "e", "d", "(Lsa/j0;)Ln8/b;", "defaultWelcomeMessage", "JSON_KEY_WELCOME_MESSAGE_ACTIONS", "Ljava/lang/String;", "JSON_KEY_WELCOME_MESSAGE_CONTENT", "JSON_KEY_WELCOME_MESSAGE_FREQUENCY", "KEY_DYNAMIC_WELCOME_MESSAGE", "KEY_DYNAMIC_WELCOME_MESSAGE_FREQUENCY", "<init>", "()V", "messaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {

        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
        /* renamed from: sb.c$a$a  reason: collision with other inner class name */
        static final class C0425a extends t implements Function1<String, Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ Context f28110l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0425a(Context context) {
                super(1);
                this.f28110l = context;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return Unit.f39065a;
            }

            public final void invoke(@NotNull String str) {
                a.C0424a aVar = a.f28101b;
                Context context = this.f28110l;
                a.C0424a.e(aVar, context, "welcome.message.response" + str, (String) null, 2, (Object) null);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ln8/b;", "b", "()Ln8/b;"}, k = 3, mv = {1, 6, 0})
        static final class b extends t implements Function0<n8.b> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ j0 f28111l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(j0 j0Var) {
                super(0);
                this.f28111l = j0Var;
            }

            @NotNull
            /* renamed from: b */
            public final n8.b invoke() {
                return c.f28103g.d(this.f28111l);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "b", "()Ljava/lang/Long;"}, k = 3, mv = {1, 6, 0})
        /* renamed from: sb.c$a$c  reason: collision with other inner class name */
        static final class C0426c extends t implements Function0<Long> {

            /* renamed from: l  reason: collision with root package name */
            public static final C0426c f28112l = new C0426c();

            C0426c() {
                super(0);
            }

            @NotNull
            /* renamed from: b */
            public final Long invoke() {
                return Long.valueOf((long) m7.b.g(e.lp_welcome_message_delay_in_seconds));
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final n8.b c(String str) {
            List<n8.e> list;
            JSONObject jSONObject = new JSONObject(str);
            n8.b bVar = new n8.b(jSONObject.optString("content"));
            bVar.f(b.C0264b.fromOrdinal(jSONObject.optInt("frequency", b.C0264b.FIRST_TIME_CONVERSATION.ordinal())));
            JSONArray optJSONArray = jSONObject.optJSONArray("actions");
            if (optJSONArray == null || (list = d.d(optJSONArray)) == null) {
                list = r.j();
            }
            bVar.g(list);
            return bVar;
        }

        /* access modifiers changed from: private */
        public final n8.b d(j0 j0Var) {
            boolean z10;
            n8.b e10 = j0Var.E().e();
            String d10 = e10.d();
            if (d10 == null || r.E(d10)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                return e10;
            }
            return new n8.b(j0Var.A().getString(g.lp_first_message));
        }

        @NotNull
        public final c e(@NotNull j0 j0Var) {
            Context A = j0Var.A();
            return new c(d.b(A), new C0425a(A), new b(j0Var), C0426c.f28112l, (DefaultConstructorMarker) null);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lsb/c$b;", "Ljava/lang/Runnable;", "", "run", "", "a", "Ljava/lang/String;", "brandId", "Lkotlin/Function1;", "b", "Lkotlin/jvm/functions/Function1;", "intentSender", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "messaging_release"}, k = 1, mv = {1, 6, 0})
    private static final class b implements Runnable {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f28113a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final Function1<String, Unit> f28114b;

        public b(@NotNull String str, @NotNull Function1<? super String, Unit> function1) {
            this.f28113a = str;
            this.f28114b = function1;
        }

        public void run() {
            this.f28114b.invoke(this.f28113a);
        }
    }

    private c(SharedPreferences sharedPreferences, Function1<? super String, Unit> function1, Function0<n8.b> function0, Function0<Long> function02) {
        this.f28104a = sharedPreferences;
        this.f28105b = function1;
        this.f28106c = function0;
        this.f28107d = function02;
        this.f28108e = Executors.newSingleThreadScheduledExecutor();
        this.f28109f = new ArrayList();
    }

    public /* synthetic */ c(SharedPreferences sharedPreferences, Function1 function1, Function0 function0, Function0 function02, DefaultConstructorMarker defaultConstructorMarker) {
        this(sharedPreferences, function1, function0, function02);
    }

    @NotNull
    public static final c f(@NotNull j0 j0Var) {
        return f28103g.e(j0Var);
    }

    public final synchronized void a() {
        for (ScheduledFuture scheduledFuture : this.f28109f) {
            if (!scheduledFuture.isCancelled() && !scheduledFuture.isDone()) {
                scheduledFuture.cancel(true);
            }
        }
        this.f28109f.clear();
    }

    public final void b() {
        this.f28104a.edit().clear().commit();
    }

    public final void c() {
        this.f28108e.shutdown();
    }

    @NotNull
    public final n8.b d(@NotNull String str) {
        boolean z10;
        SharedPreferences sharedPreferences = this.f28104a;
        String string = sharedPreferences.getString("welcome.message" + str, "");
        boolean z11 = false;
        if (string == null || r.E(string)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return this.f28106c.invoke();
        }
        n8.b a10 = f28103g.c(string);
        String d10 = a10.d();
        if (d10 == null || r.E(d10)) {
            z11 = true;
        }
        if (z11) {
            a10 = null;
        }
        if (a10 == null) {
            return this.f28106c.invoke();
        }
        return a10;
    }

    @NotNull
    public final b.C0264b e(@NotNull String str) {
        n8.b invoke = this.f28106c.invoke();
        SharedPreferences sharedPreferences = this.f28104a;
        int i10 = sharedPreferences.getInt("welcome.message.frequency" + str, -1);
        boolean z10 = false;
        if (i10 >= 0 && i10 < 2) {
            z10 = true;
        }
        if (z10) {
            return b.C0264b.fromOrdinal(i10);
        }
        return invoke.a();
    }

    public final synchronized void g(@NotNull String str) {
        long longValue = this.f28107d.invoke().longValue();
        b bVar = new b(str, this.f28105b);
        if (longValue <= 0) {
            this.f28108e.execute(bVar);
        } else {
            this.f28109f.add(this.f28108e.schedule(bVar, longValue, TimeUnit.SECONDS));
        }
    }
}
