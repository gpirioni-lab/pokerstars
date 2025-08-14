package com.sumsub.sns.core.common;

import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.m;
import androidx.lifecycle.v;
import androidx.lifecycle.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ln.m0;
import ln.o0;
import ln.y1;
import on.g;
import on.h;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aL\u0010\t\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001aL\u0010\f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001aP\u0010\t\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u000f\u001a\u00020\u000e2&\b\u0002\u0010\b\u001a \b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0004ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0010\u001aL\u0010\f\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u000f\u001a\u00020\u000e2\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u0010\u001a*\u0010\t\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00112\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0012\u001aL\u0010\t\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\"\u0010\u0013\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0014\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, d2 = {"T", "Lon/f;", "Landroidx/lifecycle/v;", "owner", "Lkotlin/Function2;", "Lkotlin/coroutines/d;", "", "", "collector", "a", "(Lon/f;Landroidx/lifecycle/v;Lkotlin/jvm/functions/Function2;)V", "Lln/y1;", "b", "(Lon/f;Landroidx/lifecycle/v;Lkotlin/jvm/functions/Function2;)Lln/y1;", "Lln/m0;", "scope", "(Lon/f;Lln/m0;Lkotlin/jvm/functions/Function2;)V", "Lon/x;", "Lkotlin/Function1;", "update", "(Lon/x;Lln/m0;Lkotlin/jvm/functions/Function2;)V", "idensic-mobile-sdk-internal-core_release"}, k = 2, mv = {1, 7, 1})
public final class x {

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H@"}, d2 = {"T", "Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.common.LifecycleExtensionsKt$collectEvents$1", f = "LifecycleExtensions.kt", l = {17}, m = "invokeSuspend")
    static final class a extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33556a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ v f33557b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ on.f<T> f33558c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Function2<T, kotlin.coroutines.d<? super Unit>, Object> f33559d;

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H@"}, d2 = {"T", "Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.common.LifecycleExtensionsKt$collectEvents$1$1", f = "LifecycleExtensions.kt", l = {18}, m = "invokeSuspend")
        /* renamed from: com.sumsub.sns.core.common.x$a$a  reason: collision with other inner class name */
        static final class C0540a extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f33560a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ on.f<T> f33561b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ Function2<T, kotlin.coroutines.d<? super Unit>, Object> f33562c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0540a(on.f<? extends T> fVar, Function2<? super T, ? super kotlin.coroutines.d<? super Unit>, ? extends Object> function2, kotlin.coroutines.d<? super C0540a> dVar) {
                super(2, dVar);
                this.f33561b = fVar;
                this.f33562c = function2;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
                return ((C0540a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new C0540a(this.f33561b, this.f33562c, dVar);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f33560a;
                if (i10 == 0) {
                    u.b(obj);
                    on.f<T> fVar = this.f33561b;
                    e eVar = new e(this.f33562c);
                    this.f33560a = 1;
                    if (fVar.collect(eVar, this) == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(v vVar, on.f<? extends T> fVar, Function2<? super T, ? super kotlin.coroutines.d<? super Unit>, ? extends Object> function2, kotlin.coroutines.d<? super a> dVar) {
            super(2, dVar);
            this.f33557b = vVar;
            this.f33558c = fVar;
            this.f33559d = function2;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new a(this.f33557b, this.f33558c, this.f33559d, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f33556a;
            if (i10 == 0) {
                u.b(obj);
                m lifecycle = this.f33557b.getLifecycle();
                m.b bVar = m.b.STARTED;
                C0540a aVar = new C0540a(this.f33558c, this.f33559d, (kotlin.coroutines.d<? super C0540a>) null);
                this.f33556a = 1;
                if (RepeatOnLifecycleKt.a(lifecycle, bVar, aVar, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H@"}, d2 = {"T", "Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.common.LifecycleExtensionsKt$collectIn$1", f = "LifecycleExtensions.kt", l = {33, 34}, m = "invokeSuspend")
    static final class b extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33563a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Function2<T, kotlin.coroutines.d<? super Unit>, Object> f33564b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ on.f<T> f33565c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(Function2<? super T, ? super kotlin.coroutines.d<? super Unit>, ? extends Object> function2, on.f<? extends T> fVar, kotlin.coroutines.d<? super b> dVar) {
            super(2, dVar);
            this.f33564b = function2;
            this.f33565c = fVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((b) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new b(this.f33564b, this.f33565c, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f33563a;
            if (i10 == 0) {
                u.b(obj);
                Function2<T, kotlin.coroutines.d<? super Unit>, Object> function2 = this.f33564b;
                if (function2 == null) {
                    on.f<T> fVar = this.f33565c;
                    this.f33563a = 1;
                    if (h.h(fVar, this) == f10) {
                        return f10;
                    }
                } else {
                    on.f<T> fVar2 = this.f33565c;
                    e eVar = new e(function2);
                    this.f33563a = 2;
                    if (fVar2.collect(eVar, this) == f10) {
                        return f10;
                    }
                }
            } else if (i10 == 1 || i10 == 2) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H@"}, d2 = {"T", "Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.common.LifecycleExtensionsKt$collectLatestIn$1", f = "LifecycleExtensions.kt", l = {40}, m = "invokeSuspend")
    static final class c extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33566a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ on.f<T> f33567b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Function2<T, kotlin.coroutines.d<? super Unit>, Object> f33568c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(on.f<? extends T> fVar, Function2<? super T, ? super kotlin.coroutines.d<? super Unit>, ? extends Object> function2, kotlin.coroutines.d<? super c> dVar) {
            super(2, dVar);
            this.f33567b = fVar;
            this.f33568c = function2;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((c) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new c(this.f33567b, this.f33568c, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f33566a;
            if (i10 == 0) {
                u.b(obj);
                on.f<T> fVar = this.f33567b;
                Function2<T, kotlin.coroutines.d<? super Unit>, Object> function2 = this.f33568c;
                this.f33566a = 1;
                if (h.i(fVar, function2, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H@"}, d2 = {"T", "Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.common.LifecycleExtensionsKt$collectState$1", f = "LifecycleExtensions.kt", l = {25}, m = "invokeSuspend")
    static final class d extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33569a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ v f33570b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ on.f<T> f33571c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Function2<T, kotlin.coroutines.d<? super Unit>, Object> f33572d;

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H@"}, d2 = {"T", "Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.common.LifecycleExtensionsKt$collectState$1$1", f = "LifecycleExtensions.kt", l = {26}, m = "invokeSuspend")
        static final class a extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f33573a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ on.f<T> f33574b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ Function2<T, kotlin.coroutines.d<? super Unit>, Object> f33575c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(on.f<? extends T> fVar, Function2<? super T, ? super kotlin.coroutines.d<? super Unit>, ? extends Object> function2, kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
                this.f33574b = fVar;
                this.f33575c = function2;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
                return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new a(this.f33574b, this.f33575c, dVar);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f33573a;
                if (i10 == 0) {
                    u.b(obj);
                    on.f<T> fVar = this.f33574b;
                    Function2<T, kotlin.coroutines.d<? super Unit>, Object> function2 = this.f33575c;
                    this.f33573a = 1;
                    if (h.i(fVar, function2, this) == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(v vVar, on.f<? extends T> fVar, Function2<? super T, ? super kotlin.coroutines.d<? super Unit>, ? extends Object> function2, kotlin.coroutines.d<? super d> dVar) {
            super(2, dVar);
            this.f33570b = vVar;
            this.f33571c = fVar;
            this.f33572d = function2;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((d) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new d(this.f33570b, this.f33571c, this.f33572d, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f33569a;
            if (i10 == 0) {
                u.b(obj);
                m lifecycle = this.f33570b.getLifecycle();
                m.b bVar = m.b.STARTED;
                a aVar = new a(this.f33571c, this.f33572d, (kotlin.coroutines.d<? super a>) null);
                this.f33569a = 1;
                if (RepeatOnLifecycleKt.a(lifecycle, bVar, aVar, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    static final class e implements g, kotlin.jvm.internal.m {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function2<Object, kotlin.coroutines.d<Object>, Object> f33576a;

        e(Function2<Object, ? super kotlin.coroutines.d<Object>, ? extends Object> function2) {
            this.f33576a = function2;
        }

        public final /* synthetic */ Object emit(Object obj, kotlin.coroutines.d dVar) {
            Object invoke = this.f33576a.invoke(obj, dVar);
            return invoke == d.f() ? invoke : Unit.f39065a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof g) || !(obj instanceof kotlin.jvm.internal.m)) {
                return false;
            }
            return Intrinsics.a(getFunctionDelegate(), ((kotlin.jvm.internal.m) obj).getFunctionDelegate());
        }

        @NotNull
        public final sk.g<?> getFunctionDelegate() {
            return this.f33576a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H@"}, d2 = {"T", "Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.common.LifecycleExtensionsKt$updateStateIn$1", f = "LifecycleExtensions.kt", l = {50}, m = "invokeSuspend")
    static final class f extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f33577a;

        /* renamed from: b  reason: collision with root package name */
        int f33578b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ on.x<T> f33579c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Function2<T, kotlin.coroutines.d<? super T>, Object> f33580d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(on.x<T> xVar, Function2<? super T, ? super kotlin.coroutines.d<? super T>, ? extends Object> function2, kotlin.coroutines.d<? super f> dVar) {
            super(2, dVar);
            this.f33579c = xVar;
            this.f33580d = function2;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((f) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new f(this.f33579c, this.f33580d, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            on.x<T> xVar;
            Object f10 = d.f();
            int i10 = this.f33578b;
            if (i10 == 0) {
                u.b(obj);
                on.x<T> xVar2 = this.f33579c;
                Function2<T, kotlin.coroutines.d<? super T>, Object> function2 = this.f33580d;
                T value = xVar2.getValue();
                this.f33577a = xVar2;
                this.f33578b = 1;
                Object invoke = function2.invoke(value, this);
                if (invoke == f10) {
                    return f10;
                }
                xVar = xVar2;
                obj = invoke;
            } else if (i10 == 1) {
                xVar = (on.x) this.f33577a;
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xVar.setValue(obj);
            return Unit.f39065a;
        }
    }

    public static final <T> void a(@NotNull on.f<? extends T> fVar, @NotNull v vVar, @NotNull Function2<? super T, ? super kotlin.coroutines.d<? super Unit>, ? extends Object> function2) {
        y1 unused = k.d(w.a(vVar), (CoroutineContext) null, (o0) null, new a(vVar, fVar, function2, (kotlin.coroutines.d<? super a>) null), 3, (Object) null);
    }

    @NotNull
    public static final <T> y1 b(@NotNull on.f<? extends T> fVar, @NotNull v vVar, @NotNull Function2<? super T, ? super kotlin.coroutines.d<? super Unit>, ? extends Object> function2) {
        return k.d(w.a(vVar), (CoroutineContext) null, (o0) null, new d(vVar, fVar, function2, (kotlin.coroutines.d<? super d>) null), 3, (Object) null);
    }

    public static /* synthetic */ void a(on.f fVar, m0 m0Var, Function2 function2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function2 = null;
        }
        a(fVar, m0Var, function2);
    }

    public static final <T> void b(@NotNull on.f<? extends T> fVar, @NotNull m0 m0Var, @NotNull Function2<? super T, ? super kotlin.coroutines.d<? super Unit>, ? extends Object> function2) {
        y1 unused = k.d(m0Var, (CoroutineContext) null, (o0) null, new c(fVar, function2, (kotlin.coroutines.d<? super c>) null), 3, (Object) null);
    }

    public static final <T> void a(@NotNull on.f<? extends T> fVar, @NotNull m0 m0Var, Function2<? super T, ? super kotlin.coroutines.d<? super Unit>, ? extends Object> function2) {
        y1 unused = k.d(m0Var, (CoroutineContext) null, (o0) null, new b(function2, fVar, (kotlin.coroutines.d<? super b>) null), 3, (Object) null);
    }

    public static final <T> void a(@NotNull on.x<T> xVar, @NotNull Function1<? super T, ? extends T> function1) {
        xVar.setValue(function1.invoke(xVar.getValue()));
    }

    public static final <T> void a(@NotNull on.x<T> xVar, @NotNull m0 m0Var, @NotNull Function2<? super T, ? super kotlin.coroutines.d<? super T>, ? extends Object> function2) {
        y1 unused = k.d(m0Var, (CoroutineContext) null, (o0) null, new f(xVar, function2, (kotlin.coroutines.d<? super f>) null), 3, (Object) null);
    }
}
