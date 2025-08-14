package androidx.work;

import android.os.Build;
import androidx.work.a0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00062\u00020\u0001:\u0002\u0007\bB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\t"}, d2 = {"Landroidx/work/r;", "Landroidx/work/a0;", "Landroidx/work/r$a;", "builder", "<init>", "(Landroidx/work/r$a;)V", "e", "a", "b", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class r extends a0 {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final b f7732e = new b((DefaultConstructorMarker) null);

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u000e\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0010¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00008PX\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\r"}, d2 = {"Landroidx/work/r$a;", "Landroidx/work/a0$a;", "Landroidx/work/r;", "n", "()Landroidx/work/r;", "o", "()Landroidx/work/r$a;", "thisObject", "Ljava/lang/Class;", "Landroidx/work/o;", "workerClass", "<init>", "(Ljava/lang/Class;)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends a0.a<a, r> {
        public a(@NotNull Class<? extends o> cls) {
            super(cls);
            h().f7612d = OverwritingInputMerger.class.getName();
        }

        @NotNull
        /* renamed from: n */
        public r c() {
            boolean z10;
            if (!d() || Build.VERSION.SDK_INT < 23 || !h().f7618j.h()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return new r(this);
            }
            throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job".toString());
        }

        @NotNull
        /* renamed from: o */
        public a g() {
            return this;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002H\u0007¨\u0006\t"}, d2 = {"Landroidx/work/r$b;", "", "Ljava/lang/Class;", "Landroidx/work/o;", "workerClass", "Landroidx/work/r;", "a", "<init>", "()V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final r a(@NotNull Class<? extends o> cls) {
            return (r) new a(cls).b();
        }
    }

    public r(@NotNull a aVar) {
        super(aVar.e(), aVar.h(), aVar.f());
    }

    @NotNull
    public static final r e(@NotNull Class<? extends o> cls) {
        return f7732e.a(cls);
    }
}
