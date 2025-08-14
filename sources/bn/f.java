package bn;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public class f implements n {

    /* renamed from: d  reason: collision with root package name */
    private static final String f41415d = s.k1(f.class.getCanonicalName(), ".", "");

    /* renamed from: e  reason: collision with root package name */
    public static final n f41416e = new a("NO_LOCKS", C0740f.f41425a, e.f41414b);

    /* renamed from: a  reason: collision with root package name */
    protected final k f41417a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final C0740f f41418b;

    /* renamed from: c  reason: collision with root package name */
    private final String f41419c;

    static class a extends f {
        a(String str, C0740f fVar, k kVar) {
            super(str, fVar, kVar, (a) null);
        }

        private static /* synthetic */ void j(int i10) {
            String str = i10 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[(i10 != 1 ? 3 : 2)];
            if (i10 != 1) {
                objArr[0] = "source";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
            }
            if (i10 != 1) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
            } else {
                objArr[1] = "recursionDetectedDefault";
            }
            if (i10 != 1) {
                objArr[2] = "recursionDetectedDefault";
            }
            String format = String.format(str, objArr);
            throw (i10 != 1 ? new IllegalArgumentException(format) : new IllegalStateException(format));
        }

        /* access modifiers changed from: protected */
        @NotNull
        public <K, V> o<V> p(@NotNull String str, K k10) {
            if (str == null) {
                j(0);
            }
            o<V> a10 = o.a();
            if (a10 == null) {
                j(1);
            }
            return a10;
        }
    }

    class b extends j<T> {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Object f41420d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(f fVar, Function0 function0, Object obj) {
            super(fVar, function0);
            this.f41420d = obj;
        }

        private static /* synthetic */ void a(int i10) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", new Object[]{"kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$4", "recursionDetected"}));
        }

        /* access modifiers changed from: protected */
        @NotNull
        public o<T> c(boolean z10) {
            o<T> d10 = o.d(this.f41420d);
            if (d10 == null) {
                a(0);
            }
            return d10;
        }
    }

    class c extends k<T> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Function1 f41422e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Function1 f41423f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(f fVar, Function0 function0, Function1 function1, Function1 function12) {
            super(fVar, function0);
            this.f41422e = function1;
            this.f41423f = function12;
        }

        private static /* synthetic */ void a(int i10) {
            String str = i10 != 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 != 2 ? 2 : 3)];
            if (i10 != 2) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
            } else {
                objArr[0] = "value";
            }
            if (i10 != 2) {
                objArr[1] = "recursionDetected";
            } else {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
            }
            if (i10 == 2) {
                objArr[2] = "doPostCompute";
            }
            String format = String.format(str, objArr);
            throw (i10 != 2 ? new IllegalStateException(format) : new IllegalArgumentException(format));
        }

        /* access modifiers changed from: protected */
        @NotNull
        public o<T> c(boolean z10) {
            Function1 function1 = this.f41422e;
            if (function1 == null) {
                o<T> c10 = super.c(z10);
                if (c10 == null) {
                    a(0);
                }
                return c10;
            }
            o<T> d10 = o.d(function1.invoke(Boolean.valueOf(z10)));
            if (d10 == null) {
                a(1);
            }
            return d10;
        }

        /* access modifiers changed from: protected */
        public void e(@NotNull T t10) {
            if (t10 == null) {
                a(2);
            }
            this.f41423f.invoke(t10);
        }
    }

    private static class d<K, V> extends e<K, V> implements a<K, V> {
        /* synthetic */ d(f fVar, ConcurrentMap concurrentMap, a aVar) {
            this(fVar, concurrentMap);
        }

        private static /* synthetic */ void b(int i10) {
            String str = i10 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[(i10 != 3 ? 3 : 2)];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 == 2) {
                objArr[0] = "computation";
            } else if (i10 != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            }
            if (i10 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            } else {
                objArr[1] = "computeIfAbsent";
            }
            if (i10 == 2) {
                objArr[2] = "computeIfAbsent";
            } else if (i10 != 3) {
                objArr[2] = "<init>";
            }
            String format = String.format(str, objArr);
            throw (i10 != 3 ? new IllegalArgumentException(format) : new IllegalStateException(format));
        }

        @NotNull
        public V a(K k10, @NotNull Function0<? extends V> function0) {
            if (function0 == null) {
                b(2);
            }
            V a10 = super.a(k10, function0);
            if (a10 == null) {
                b(3);
            }
            return a10;
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        private d(@NotNull f fVar, @NotNull ConcurrentMap<g<K, V>, Object> concurrentMap) {
            super(fVar, concurrentMap, (a) null);
            if (fVar == null) {
                b(0);
            }
            if (concurrentMap == null) {
                b(1);
            }
        }
    }

    private static class e<K, V> extends l<g<K, V>, V> implements b<K, V> {

        class a implements Function1<g<K, V>, V> {
            a() {
            }

            /* renamed from: a */
            public V invoke(g<K, V> gVar) {
                return gVar.f41427b.invoke();
            }
        }

        /* synthetic */ e(f fVar, ConcurrentMap concurrentMap, a aVar) {
            this(fVar, concurrentMap);
        }

        private static /* synthetic */ void b(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "computation";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNullableValuesBasedOnMemoizedFunction";
            if (i10 != 2) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "computeIfAbsent";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        public V a(K k10, @NotNull Function0<? extends V> function0) {
            if (function0 == null) {
                b(2);
            }
            return invoke(new g(k10, function0));
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        private e(@NotNull f fVar, @NotNull ConcurrentMap<g<K, V>, Object> concurrentMap) {
            super(fVar, concurrentMap, new a());
            if (fVar == null) {
                b(0);
            }
            if (concurrentMap == null) {
                b(1);
            }
        }
    }

    /* renamed from: bn.f$f  reason: collision with other inner class name */
    public interface C0740f {

        /* renamed from: a  reason: collision with root package name */
        public static final C0740f f41425a = new a();

        /* renamed from: bn.f$f$a */
        static class a implements C0740f {
            a() {
            }

            private static /* synthetic */ void b(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", new Object[]{"throwable", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$ExceptionHandlingStrategy$1", "handleException"}));
            }

            @NotNull
            public RuntimeException a(@NotNull Throwable th2) {
                if (th2 == null) {
                    b(0);
                }
                throw jn.d.b(th2);
            }
        }

        @NotNull
        RuntimeException a(@NotNull Throwable th2);
    }

    private static class g<K, V> {

        /* renamed from: a  reason: collision with root package name */
        private final K f41426a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final Function0<? extends V> f41427b;

        public g(K k10, Function0<? extends V> function0) {
            this.f41426a = k10;
            this.f41427b = function0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass() || !this.f41426a.equals(((g) obj).f41426a)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return this.f41426a.hashCode();
        }
    }

    private static class h<T> implements j<T> {

        /* renamed from: a  reason: collision with root package name */
        private final f f41428a;

        /* renamed from: b  reason: collision with root package name */
        private final Function0<? extends T> f41429b;

        /* renamed from: c  reason: collision with root package name */
        private volatile Object f41430c;

        public h(@NotNull f fVar, @NotNull Function0<? extends T> function0) {
            if (fVar == null) {
                a(0);
            }
            if (function0 == null) {
                a(1);
            }
            this.f41430c = n.NOT_COMPUTED;
            this.f41428a = fVar;
            this.f41429b = function0;
        }

        private static /* synthetic */ void a(int i10) {
            String str = (i10 == 2 || i10 == 3) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[((i10 == 2 || i10 == 3) ? 2 : 3)];
            if (i10 == 1) {
                objArr[0] = "computable";
            } else if (i10 == 2 || i10 == 3) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[0] = "storageManager";
            }
            if (i10 == 2) {
                objArr[1] = "recursionDetected";
            } else if (i10 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[1] = "renderDebugInformation";
            }
            if (!(i10 == 2 || i10 == 3)) {
                objArr[2] = "<init>";
            }
            String format = String.format(str, objArr);
            throw ((i10 == 2 || i10 == 3) ? new IllegalStateException(format) : new IllegalArgumentException(format));
        }

        /* access modifiers changed from: protected */
        public void b(T t10) {
        }

        /* access modifiers changed from: protected */
        @NotNull
        public o<T> c(boolean z10) {
            o<T> p10 = this.f41428a.p("in a lazy value", null);
            if (p10 == null) {
                a(2);
            }
            return p10;
        }

        public T invoke() {
            T invoke;
            Object obj = this.f41430c;
            if (!(obj instanceof n)) {
                return jn.h.f(obj);
            }
            this.f41428a.f41417a.lock();
            try {
                Object obj2 = this.f41430c;
                if (!(obj2 instanceof n)) {
                    invoke = jn.h.f(obj2);
                } else {
                    n nVar = n.COMPUTING;
                    if (obj2 == nVar) {
                        this.f41430c = n.RECURSION_WAS_DETECTED;
                        o c10 = c(true);
                        if (!c10.c()) {
                            invoke = c10.b();
                        }
                    }
                    if (obj2 == n.RECURSION_WAS_DETECTED) {
                        o c11 = c(false);
                        if (!c11.c()) {
                            invoke = c11.b();
                        }
                    }
                    this.f41430c = nVar;
                    invoke = this.f41429b.invoke();
                    b(invoke);
                    this.f41430c = invoke;
                }
                this.f41428a.f41417a.unlock();
                return invoke;
            } catch (Throwable th2) {
                this.f41428a.f41417a.unlock();
                throw th2;
            }
        }

        public boolean p() {
            return (this.f41430c == n.NOT_COMPUTED || this.f41430c == n.COMPUTING) ? false : true;
        }
    }

    private static abstract class i<T> extends h<T> {

        /* renamed from: d  reason: collision with root package name */
        private volatile l<T> f41431d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public i(@NotNull f fVar, @NotNull Function0<? extends T> function0) {
            super(fVar, function0);
            if (fVar == null) {
                a(0);
            }
            if (function0 == null) {
                a(1);
            }
            this.f41431d = null;
        }

        private static /* synthetic */ void a(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "computable";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValueWithPostCompute";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        /* access modifiers changed from: protected */
        public final void b(T t10) {
            this.f41431d = new l<>(t10);
            try {
                e(t10);
            } finally {
                this.f41431d = null;
            }
        }

        /* access modifiers changed from: protected */
        public abstract void e(T t10);

        public T invoke() {
            l<T> lVar = this.f41431d;
            if (lVar == null || !lVar.b()) {
                return super.invoke();
            }
            return lVar.a();
        }
    }

    private static class j<T> extends h<T> implements i<T> {
        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public j(@NotNull f fVar, @NotNull Function0<? extends T> function0) {
            super(fVar, function0);
            if (fVar == null) {
                a(0);
            }
            if (function0 == null) {
                a(1);
            }
        }

        private static /* synthetic */ void a(int i10) {
            String str = i10 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[(i10 != 2 ? 3 : 2)];
            if (i10 == 1) {
                objArr[0] = "computable";
            } else if (i10 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            }
            if (i10 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            } else {
                objArr[1] = "invoke";
            }
            if (i10 != 2) {
                objArr[2] = "<init>";
            }
            String format = String.format(str, objArr);
            throw (i10 != 2 ? new IllegalArgumentException(format) : new IllegalStateException(format));
        }

        @NotNull
        public T invoke() {
            T invoke = super.invoke();
            if (invoke == null) {
                a(2);
            }
            return invoke;
        }
    }

    private static abstract class k<T> extends i<T> implements i<T> {
        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public k(@NotNull f fVar, @NotNull Function0<? extends T> function0) {
            super(fVar, function0);
            if (fVar == null) {
                a(0);
            }
            if (function0 == null) {
                a(1);
            }
        }

        private static /* synthetic */ void a(int i10) {
            String str = i10 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[(i10 != 2 ? 3 : 2)];
            if (i10 == 1) {
                objArr[0] = "computable";
            } else if (i10 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            }
            if (i10 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            } else {
                objArr[1] = "invoke";
            }
            if (i10 != 2) {
                objArr[2] = "<init>";
            }
            String format = String.format(str, objArr);
            throw (i10 != 2 ? new IllegalArgumentException(format) : new IllegalStateException(format));
        }

        @NotNull
        public T invoke() {
            T invoke = super.invoke();
            if (invoke == null) {
                a(2);
            }
            return invoke;
        }
    }

    private static class l<K, V> implements h<K, V> {

        /* renamed from: a  reason: collision with root package name */
        private final f f41432a;

        /* renamed from: b  reason: collision with root package name */
        private final ConcurrentMap<K, Object> f41433b;

        /* renamed from: c  reason: collision with root package name */
        private final Function1<? super K, ? extends V> f41434c;

        public l(@NotNull f fVar, @NotNull ConcurrentMap<K, Object> concurrentMap, @NotNull Function1<? super K, ? extends V> function1) {
            if (fVar == null) {
                b(0);
            }
            if (concurrentMap == null) {
                b(1);
            }
            if (function1 == null) {
                b(2);
            }
            this.f41432a = fVar;
            this.f41433b = concurrentMap;
            this.f41434c = function1;
        }

        private static /* synthetic */ void b(int i10) {
            String str = (i10 == 3 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[((i10 == 3 || i10 == 4) ? 2 : 3)];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 == 2) {
                objArr[0] = "compute";
            } else if (i10 == 3 || i10 == 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[0] = "storageManager";
            }
            if (i10 == 3) {
                objArr[1] = "recursionDetected";
            } else if (i10 != 4) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[1] = "raceCondition";
            }
            if (!(i10 == 3 || i10 == 4)) {
                objArr[2] = "<init>";
            }
            String format = String.format(str, objArr);
            throw ((i10 == 3 || i10 == 4) ? new IllegalStateException(format) : new IllegalArgumentException(format));
        }

        @NotNull
        private AssertionError c(K k10, Object obj) {
            AssertionError assertionError = (AssertionError) f.q(new AssertionError("Race condition detected on input " + k10 + ". Old value is " + obj + " under " + this.f41432a));
            if (assertionError == null) {
                b(4);
            }
            return assertionError;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public o<V> e(K k10, boolean z10) {
            o<V> p10 = this.f41432a.p("", k10);
            if (p10 == null) {
                b(3);
            }
            return p10;
        }

        public V invoke(K k10) {
            V d10;
            Object obj = this.f41433b.get(k10);
            if (obj != null && obj != n.COMPUTING) {
                return jn.h.d(obj);
            }
            this.f41432a.f41417a.lock();
            try {
                Object obj2 = this.f41433b.get(k10);
                n nVar = n.COMPUTING;
                if (obj2 == nVar) {
                    obj2 = n.RECURSION_WAS_DETECTED;
                    o e10 = e(k10, true);
                    if (!e10.c()) {
                        d10 = e10.b();
                        this.f41432a.f41417a.unlock();
                        return d10;
                    }
                }
                if (obj2 == n.RECURSION_WAS_DETECTED) {
                    o e11 = e(k10, false);
                    if (!e11.c()) {
                        d10 = e11.b();
                        this.f41432a.f41417a.unlock();
                        return d10;
                    }
                }
                if (obj2 != null) {
                    d10 = jn.h.d(obj2);
                    this.f41432a.f41417a.unlock();
                    return d10;
                }
                this.f41433b.put(k10, nVar);
                V invoke = this.f41434c.invoke(k10);
                Object put = this.f41433b.put(k10, jn.h.b(invoke));
                if (put == nVar) {
                    this.f41432a.f41417a.unlock();
                    return invoke;
                }
                throw c(k10, put);
            } catch (Throwable th2) {
                this.f41432a.f41417a.unlock();
                throw th2;
            }
        }

        public boolean u(K k10) {
            Object obj = this.f41433b.get(k10);
            if (obj == null || obj == n.COMPUTING) {
                return false;
            }
            return true;
        }
    }

    private static class m<K, V> extends l<K, V> implements g<K, V> {
        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public m(@NotNull f fVar, @NotNull ConcurrentMap<K, Object> concurrentMap, @NotNull Function1<? super K, ? extends V> function1) {
            super(fVar, concurrentMap, function1);
            if (fVar == null) {
                b(0);
            }
            if (concurrentMap == null) {
                b(1);
            }
            if (function1 == null) {
                b(2);
            }
        }

        private static /* synthetic */ void b(int i10) {
            String str = i10 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[(i10 != 3 ? 3 : 2)];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 == 2) {
                objArr[0] = "compute";
            } else if (i10 != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
            }
            if (i10 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
            } else {
                objArr[1] = "invoke";
            }
            if (i10 != 3) {
                objArr[2] = "<init>";
            }
            String format = String.format(str, objArr);
            throw (i10 != 3 ? new IllegalArgumentException(format) : new IllegalStateException(format));
        }

        @NotNull
        public V invoke(K k10) {
            V invoke = super.invoke(k10);
            if (invoke == null) {
                b(3);
            }
            return invoke;
        }
    }

    private enum n {
        NOT_COMPUTED,
        COMPUTING,
        RECURSION_WAS_DETECTED
    }

    private static class o<T> {

        /* renamed from: a  reason: collision with root package name */
        private final T f41435a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f41436b;

        private o(T t10, boolean z10) {
            this.f41435a = t10;
            this.f41436b = z10;
        }

        @NotNull
        public static <T> o<T> a() {
            return new o<>((Object) null, true);
        }

        @NotNull
        public static <T> o<T> d(T t10) {
            return new o<>(t10, false);
        }

        public T b() {
            return this.f41435a;
        }

        public boolean c() {
            return this.f41436b;
        }

        public String toString() {
            return c() ? "FALL_THROUGH" : String.valueOf(this.f41435a);
        }
    }

    /* synthetic */ f(String str, C0740f fVar, k kVar, a aVar) {
        this(str, fVar, kVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:43:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00a9  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00b9  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00be  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static /* synthetic */ void j(int r13) {
        /*
            r0 = 37
            r1 = 20
            r2 = 13
            r3 = 10
            if (r13 == r3) goto L_0x0013
            if (r13 == r2) goto L_0x0013
            if (r13 == r1) goto L_0x0013
            if (r13 == r0) goto L_0x0013
            java.lang.String r4 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto L_0x0015
        L_0x0013:
            java.lang.String r4 = "@NotNull method %s.%s must not return null"
        L_0x0015:
            r5 = 3
            r6 = 2
            if (r13 == r3) goto L_0x0021
            if (r13 == r2) goto L_0x0021
            if (r13 == r1) goto L_0x0021
            if (r13 == r0) goto L_0x0021
            r7 = 3
            goto L_0x0022
        L_0x0021:
            r7 = 2
        L_0x0022:
            java.lang.Object[] r7 = new java.lang.Object[r7]
            java.lang.String r8 = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager"
            java.lang.String r9 = "compute"
            r10 = 1
            r11 = 0
            if (r13 == r10) goto L_0x0065
            if (r13 == r5) goto L_0x0065
            r5 = 5
            if (r13 == r5) goto L_0x0065
            r5 = 6
            if (r13 == r5) goto L_0x0060
            switch(r13) {
                case 8: goto L_0x0065;
                case 9: goto L_0x005d;
                case 10: goto L_0x005a;
                case 11: goto L_0x005d;
                case 12: goto L_0x0055;
                case 13: goto L_0x005a;
                case 14: goto L_0x005d;
                case 15: goto L_0x0050;
                case 16: goto L_0x005d;
                case 17: goto L_0x0055;
                case 18: goto L_0x0050;
                case 19: goto L_0x005d;
                case 20: goto L_0x005a;
                case 21: goto L_0x005d;
                case 22: goto L_0x0050;
                case 23: goto L_0x004b;
                case 24: goto L_0x004b;
                case 25: goto L_0x0055;
                case 26: goto L_0x004b;
                case 27: goto L_0x0055;
                case 28: goto L_0x004b;
                case 29: goto L_0x0046;
                case 30: goto L_0x004b;
                case 31: goto L_0x004b;
                case 32: goto L_0x004b;
                case 33: goto L_0x0046;
                case 34: goto L_0x004b;
                case 35: goto L_0x0041;
                case 36: goto L_0x003c;
                case 37: goto L_0x005a;
                default: goto L_0x0037;
            }
        L_0x0037:
            java.lang.String r5 = "debugText"
            r7[r11] = r5
            goto L_0x0069
        L_0x003c:
            java.lang.String r5 = "throwable"
            r7[r11] = r5
            goto L_0x0069
        L_0x0041:
            java.lang.String r5 = "source"
            r7[r11] = r5
            goto L_0x0069
        L_0x0046:
            java.lang.String r5 = "postCompute"
            r7[r11] = r5
            goto L_0x0069
        L_0x004b:
            java.lang.String r5 = "computable"
            r7[r11] = r5
            goto L_0x0069
        L_0x0050:
            java.lang.String r5 = "map"
            r7[r11] = r5
            goto L_0x0069
        L_0x0055:
            java.lang.String r5 = "onRecursiveCall"
            r7[r11] = r5
            goto L_0x0069
        L_0x005a:
            r7[r11] = r8
            goto L_0x0069
        L_0x005d:
            r7[r11] = r9
            goto L_0x0069
        L_0x0060:
            java.lang.String r5 = "lock"
            r7[r11] = r5
            goto L_0x0069
        L_0x0065:
            java.lang.String r5 = "exceptionHandlingStrategy"
            r7[r11] = r5
        L_0x0069:
            java.lang.String r5 = "sanitizeStackTrace"
            java.lang.String r11 = "createMemoizedFunctionWithNullableValues"
            java.lang.String r12 = "createMemoizedFunction"
            if (r13 == r3) goto L_0x0080
            if (r13 == r2) goto L_0x0080
            if (r13 == r1) goto L_0x007d
            if (r13 == r0) goto L_0x007a
            r7[r10] = r8
            goto L_0x0082
        L_0x007a:
            r7[r10] = r5
            goto L_0x0082
        L_0x007d:
            r7[r10] = r11
            goto L_0x0082
        L_0x0080:
            r7[r10] = r12
        L_0x0082:
            switch(r13) {
                case 4: goto L_0x00be;
                case 5: goto L_0x00be;
                case 6: goto L_0x00be;
                case 7: goto L_0x00b9;
                case 8: goto L_0x00b9;
                case 9: goto L_0x00b6;
                case 10: goto L_0x00c2;
                case 11: goto L_0x00b6;
                case 12: goto L_0x00b6;
                case 13: goto L_0x00c2;
                case 14: goto L_0x00b6;
                case 15: goto L_0x00b6;
                case 16: goto L_0x00b6;
                case 17: goto L_0x00b6;
                case 18: goto L_0x00b6;
                case 19: goto L_0x00b3;
                case 20: goto L_0x00c2;
                case 21: goto L_0x00b3;
                case 22: goto L_0x00b3;
                case 23: goto L_0x00ae;
                case 24: goto L_0x00ae;
                case 25: goto L_0x00ae;
                case 26: goto L_0x00a9;
                case 27: goto L_0x00a9;
                case 28: goto L_0x00a4;
                case 29: goto L_0x00a4;
                case 30: goto L_0x009f;
                case 31: goto L_0x009a;
                case 32: goto L_0x0095;
                case 33: goto L_0x0095;
                case 34: goto L_0x0092;
                case 35: goto L_0x008d;
                case 36: goto L_0x008a;
                case 37: goto L_0x00c2;
                default: goto L_0x0085;
            }
        L_0x0085:
            java.lang.String r5 = "createWithExceptionHandling"
            r7[r6] = r5
            goto L_0x00c2
        L_0x008a:
            r7[r6] = r5
            goto L_0x00c2
        L_0x008d:
            java.lang.String r5 = "recursionDetectedDefault"
            r7[r6] = r5
            goto L_0x00c2
        L_0x0092:
            r7[r6] = r9
            goto L_0x00c2
        L_0x0095:
            java.lang.String r5 = "createNullableLazyValueWithPostCompute"
            r7[r6] = r5
            goto L_0x00c2
        L_0x009a:
            java.lang.String r5 = "createRecursionTolerantNullableLazyValue"
            r7[r6] = r5
            goto L_0x00c2
        L_0x009f:
            java.lang.String r5 = "createNullableLazyValue"
            r7[r6] = r5
            goto L_0x00c2
        L_0x00a4:
            java.lang.String r5 = "createLazyValueWithPostCompute"
            r7[r6] = r5
            goto L_0x00c2
        L_0x00a9:
            java.lang.String r5 = "createRecursionTolerantLazyValue"
            r7[r6] = r5
            goto L_0x00c2
        L_0x00ae:
            java.lang.String r5 = "createLazyValue"
            r7[r6] = r5
            goto L_0x00c2
        L_0x00b3:
            r7[r6] = r11
            goto L_0x00c2
        L_0x00b6:
            r7[r6] = r12
            goto L_0x00c2
        L_0x00b9:
            java.lang.String r5 = "replaceExceptionHandling"
            r7[r6] = r5
            goto L_0x00c2
        L_0x00be:
            java.lang.String r5 = "<init>"
            r7[r6] = r5
        L_0x00c2:
            java.lang.String r4 = java.lang.String.format(r4, r7)
            if (r13 == r3) goto L_0x00d4
            if (r13 == r2) goto L_0x00d4
            if (r13 == r1) goto L_0x00d4
            if (r13 == r0) goto L_0x00d4
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            r13.<init>(r4)
            goto L_0x00d9
        L_0x00d4:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            r13.<init>(r4)
        L_0x00d9:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: bn.f.j(int):void");
    }

    @NotNull
    private static <K> ConcurrentMap<K, Object> m() {
        return new ConcurrentHashMap(3, 1.0f, 2);
    }

    /* access modifiers changed from: private */
    @NotNull
    public static <T extends Throwable> T q(@NotNull T t10) {
        if (t10 == null) {
            j(36);
        }
        StackTraceElement[] stackTrace = t10.getStackTrace();
        int length = stackTrace.length;
        int i10 = -1;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                break;
            } else if (!stackTrace[i11].getClassName().startsWith(f41415d)) {
                i10 = i11;
                break;
            } else {
                i11++;
            }
        }
        List subList = Arrays.asList(stackTrace).subList(i10, length);
        t10.setStackTrace((StackTraceElement[]) subList.toArray(new StackTraceElement[subList.size()]));
        return t10;
    }

    @NotNull
    public <K, V> a<K, V> a() {
        return new d(this, m(), (a) null);
    }

    @NotNull
    public <T> i<T> b(@NotNull Function0<? extends T> function0, @NotNull T t10) {
        if (function0 == null) {
            j(26);
        }
        if (t10 == null) {
            j(27);
        }
        return new b(this, function0, t10);
    }

    @NotNull
    public <T> i<T> c(@NotNull Function0<? extends T> function0) {
        if (function0 == null) {
            j(23);
        }
        return new j(this, function0);
    }

    public <T> T d(@NotNull Function0<? extends T> function0) {
        if (function0 == null) {
            j(34);
        }
        this.f41417a.lock();
        try {
            T invoke = function0.invoke();
            this.f41417a.unlock();
            return invoke;
        } catch (Throwable th2) {
            this.f41417a.unlock();
            throw th2;
        }
    }

    @NotNull
    public <T> j<T> e(@NotNull Function0<? extends T> function0) {
        if (function0 == null) {
            j(30);
        }
        return new h(this, function0);
    }

    @NotNull
    public <T> i<T> f(@NotNull Function0<? extends T> function0, Function1<? super Boolean, ? extends T> function1, @NotNull Function1<? super T, Unit> function12) {
        if (function0 == null) {
            j(28);
        }
        if (function12 == null) {
            j(29);
        }
        return new c(this, function0, function1, function12);
    }

    @NotNull
    public <K, V> h<K, V> g(@NotNull Function1<? super K, ? extends V> function1) {
        if (function1 == null) {
            j(19);
        }
        h<K, V> o10 = o(function1, m());
        if (o10 == null) {
            j(20);
        }
        return o10;
    }

    @NotNull
    public <K, V> b<K, V> h() {
        return new e(this, m(), (a) null);
    }

    @NotNull
    public <K, V> g<K, V> i(@NotNull Function1<? super K, ? extends V> function1) {
        if (function1 == null) {
            j(9);
        }
        g<K, V> n10 = n(function1, m());
        if (n10 == null) {
            j(10);
        }
        return n10;
    }

    @NotNull
    public <K, V> g<K, V> n(@NotNull Function1<? super K, ? extends V> function1, @NotNull ConcurrentMap<K, Object> concurrentMap) {
        if (function1 == null) {
            j(14);
        }
        if (concurrentMap == null) {
            j(15);
        }
        return new m(this, concurrentMap, function1);
    }

    @NotNull
    public <K, V> h<K, V> o(@NotNull Function1<? super K, ? extends V> function1, @NotNull ConcurrentMap<K, Object> concurrentMap) {
        if (function1 == null) {
            j(21);
        }
        if (concurrentMap == null) {
            j(22);
        }
        return new l(this, concurrentMap, function1);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public <K, V> o<V> p(@NotNull String str, K k10) {
        String str2;
        if (str == null) {
            j(35);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Recursion detected ");
        sb2.append(str);
        if (k10 == null) {
            str2 = "";
        } else {
            str2 = "on input: " + k10;
        }
        sb2.append(str2);
        sb2.append(" under ");
        sb2.append(this);
        throw ((AssertionError) q(new AssertionError(sb2.toString())));
    }

    public String toString() {
        return getClass().getSimpleName() + StyleConstants.SpecialSymbols.STYLE_REFERENCE_PREFIX + Integer.toHexString(hashCode()) + " (" + this.f41419c + ")";
    }

    private f(@NotNull String str, @NotNull C0740f fVar, @NotNull k kVar) {
        if (str == null) {
            j(4);
        }
        if (fVar == null) {
            j(5);
        }
        if (kVar == null) {
            j(6);
        }
        this.f41417a = kVar;
        this.f41418b = fVar;
        this.f41419c = str;
    }

    public f(String str) {
        this(str, (Runnable) null, (Function1<InterruptedException, Unit>) null);
    }

    public f(String str, Runnable runnable, Function1<InterruptedException, Unit> function1) {
        this(str, C0740f.f41425a, (k) k.f41437a.a(runnable, function1));
    }
}
