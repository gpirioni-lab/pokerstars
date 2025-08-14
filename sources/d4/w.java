package d4;

import android.graphics.Bitmap;
import android.view.View;
import androidx.collection.g;
import coil.memory.ViewTargetRequestDelegate;
import f4.i;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import k4.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.c1;
import ln.m0;
import ln.o0;
import ln.r1;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b0\u00101J\b\u0010\u0003\u001a\u00020\u0002H\u0003J\u001c\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J\u0012\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007J\u0010\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0007J\b\u0010\u0010\u001a\u00020\u000bH\u0007J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0017J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0017R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R(\u0010\u001b\u001a\u0004\u0018\u00010\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006@BX\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR(\u0010\u001f\u001a\u0004\u0018\u00010\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\r8\u0006@BX\u000e¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR$\u0010&\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0018\u0010'\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001cR\u0016\u0010*\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010)R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010)R \u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060,8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00062"}, d2 = {"Ld4/w;", "Landroid/view/View$OnAttachStateChangeListener;", "Ljava/util/UUID;", "c", "", "tag", "Landroid/graphics/Bitmap;", "bitmap", "d", "Lcoil/memory/ViewTargetRequestDelegate;", "request", "", "e", "Lln/y1;", "job", "f", "a", "Landroid/view/View;", "v", "onViewAttachedToWindow", "onViewDetachedFromWindow", "Lcoil/memory/ViewTargetRequestDelegate;", "currentRequest", "<set-?>", "b", "Ljava/util/UUID;", "()Ljava/util/UUID;", "currentRequestId", "Lln/y1;", "getCurrentRequestJob", "()Lln/y1;", "currentRequestJob", "Lf4/i$a;", "Lf4/i$a;", "getMetadata", "()Lf4/i$a;", "g", "(Lf4/i$a;)V", "metadata", "pendingClear", "", "Z", "isRestart", "skipAttach", "Landroidx/collection/g;", "h", "Landroidx/collection/g;", "bitmaps", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class w implements View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    private ViewTargetRequestDelegate f10964a;

    /* renamed from: b  reason: collision with root package name */
    private volatile UUID f10965b;

    /* renamed from: c  reason: collision with root package name */
    private volatile y1 f10966c;

    /* renamed from: d  reason: collision with root package name */
    private volatile i.a f10967d;

    /* renamed from: e  reason: collision with root package name */
    private volatile y1 f10968e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f10969f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f10970g = true;

    /* renamed from: h  reason: collision with root package name */
    private final g<Object, Bitmap> f10971h = new g<>();

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lln/m0;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
    @f(c = "coil.memory.ViewTargetRequestManager$clearCurrentRequest$1", f = "ViewTargetRequestManager.kt", l = {}, m = "invokeSuspend")
    static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        private m0 f10972q;

        /* renamed from: r  reason: collision with root package name */
        int f10973r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ w f10974s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(w wVar, d dVar) {
            super(2, dVar);
            this.f10974s = wVar;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            a aVar = new a(this.f10974s, dVar);
            aVar.f10972q = (m0) obj;
            return aVar;
        }

        public final Object invoke(Object obj, Object obj2) {
            return ((a) create(obj, (d) obj2)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f10973r == 0) {
                u.b(obj);
                this.f10974s.e((ViewTargetRequestDelegate) null);
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final UUID c() {
        UUID uuid = this.f10965b;
        if (uuid == null || !this.f10969f || !e.j()) {
            return UUID.randomUUID();
        }
        return uuid;
    }

    public final void a() {
        this.f10965b = null;
        this.f10966c = null;
        y1 y1Var = this.f10968e;
        if (y1Var != null) {
            y1.a.a(y1Var, (CancellationException) null, 1, (Object) null);
        }
        this.f10968e = k.d(r1.f43825a, c1.c().b1(), (o0) null, new a(this, (d) null), 2, (Object) null);
    }

    public final UUID b() {
        return this.f10965b;
    }

    public final Bitmap d(@NotNull Object obj, Bitmap bitmap) {
        if (bitmap != null) {
            return this.f10971h.put(obj, bitmap);
        }
        return this.f10971h.remove(obj);
    }

    public final void e(ViewTargetRequestDelegate viewTargetRequestDelegate) {
        if (this.f10969f) {
            this.f10969f = false;
        } else {
            y1 y1Var = this.f10968e;
            if (y1Var != null) {
                y1.a.a(y1Var, (CancellationException) null, 1, (Object) null);
            }
            this.f10968e = null;
        }
        ViewTargetRequestDelegate viewTargetRequestDelegate2 = this.f10964a;
        if (viewTargetRequestDelegate2 != null) {
            viewTargetRequestDelegate2.b();
        }
        this.f10964a = viewTargetRequestDelegate;
        this.f10970g = true;
    }

    @NotNull
    public final UUID f(@NotNull y1 y1Var) {
        UUID c10 = c();
        this.f10965b = c10;
        this.f10966c = y1Var;
        return c10;
    }

    public final void g(i.a aVar) {
        this.f10967d = aVar;
    }

    public void onViewAttachedToWindow(@NotNull View view) {
        if (this.f10970g) {
            this.f10970g = false;
            return;
        }
        ViewTargetRequestDelegate viewTargetRequestDelegate = this.f10964a;
        if (viewTargetRequestDelegate != null) {
            this.f10969f = true;
            viewTargetRequestDelegate.c();
        }
    }

    public void onViewDetachedFromWindow(@NotNull View view) {
        this.f10970g = false;
        ViewTargetRequestDelegate viewTargetRequestDelegate = this.f10964a;
        if (viewTargetRequestDelegate != null) {
            viewTargetRequestDelegate.b();
        }
    }
}
