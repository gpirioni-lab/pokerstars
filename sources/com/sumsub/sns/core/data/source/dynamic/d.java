package com.sumsub.sns.core.data.source.dynamic;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.r;

@Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u0007*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0003\u0007\f\u0005B\t\b\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0005\u0010\u0004J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006R\u0011\u0010\u000b\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0013\u0010\r\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\f\u0010\u0004\u0001\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/core/data/source/dynamic/d;", "T", "", "e", "()Ljava/lang/Object;", "d", "", "a", "", "b", "()Z", "hasValue", "c", "latestValue", "<init>", "()V", "Lcom/sumsub/sns/core/data/source/dynamic/d$c;", "Lcom/sumsub/sns/core/data/source/dynamic/d$d;", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public abstract class d<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f34467a = new a((DefaultConstructorMarker) null);

    @Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\"\u0004\b\u0001\u0010\u00022\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0001\u0010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00018\u00012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0005\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/sumsub/sns/core/data/source/dynamic/d$a;", "", "T", "value", "Lcom/sumsub/sns/core/data/source/dynamic/d$d;", "a", "(Ljava/lang/Object;)Lcom/sumsub/sns/core/data/source/dynamic/d$d;", "lastValue", "", "throwable", "Lcom/sumsub/sns/core/data/source/dynamic/d$c;", "(Ljava/lang/Object;Ljava/lang/Throwable;)Lcom/sumsub/sns/core/data/source/dynamic/d$c;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final <T> C0578d<T> a(T t10) {
            return new C0578d<>(t10);
        }

        @NotNull
        public final <T> c<T> a(T t10, @NotNull Throwable th2) {
            return new c<>(th2, t10);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\r\b\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u0019\u0012\u0006\u0010\u0010\u001a\u00020\u000b\u0012\b\u0010\u0015\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0004\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0006\u001a\u00020\u0005HÖ\u0001J\u0013\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007HÖ\u0003R\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0015\u001a\u0004\u0018\u00018\u00018\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/sumsub/sns/core/data/source/dynamic/d$c;", "T", "Lcom/sumsub/sns/core/data/source/dynamic/d;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "b", "Ljava/lang/Throwable;", "i", "()Ljava/lang/Throwable;", "throwable", "c", "Ljava/lang/Object;", "h", "()Ljava/lang/Object;", "lastValue", "<init>", "(Ljava/lang/Throwable;Ljava/lang/Object;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class c<T> extends d<T> {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final Throwable f34468b;

        /* renamed from: c  reason: collision with root package name */
        private final T f34469c;

        public c(@NotNull Throwable th2, T t10) {
            super((DefaultConstructorMarker) null);
            this.f34468b = th2;
            this.f34469c = t10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.a(this.f34468b, cVar.f34468b) && Intrinsics.a(this.f34469c, cVar.f34469c);
        }

        public final T h() {
            return this.f34469c;
        }

        public int hashCode() {
            int hashCode = this.f34468b.hashCode() * 31;
            T t10 = this.f34469c;
            return hashCode + (t10 == null ? 0 : t10.hashCode());
        }

        @NotNull
        public final Throwable i() {
            return this.f34468b;
        }

        @NotNull
        public String toString() {
            return "Failure(throwable=" + this.f34468b + ", lastValue=" + this.f34469c + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u0011\u0012\b\u0010\u000f\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0004\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0006\u001a\u00020\u0005HÖ\u0001J\u0013\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007HÖ\u0003R\u0019\u0010\u000f\u001a\u0004\u0018\u00018\u00018\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/core/data/source/dynamic/d$d;", "T", "Lcom/sumsub/sns/core/data/source/dynamic/d;", "", "toString", "", "hashCode", "", "other", "", "equals", "b", "Ljava/lang/Object;", "g", "()Ljava/lang/Object;", "value", "<init>", "(Ljava/lang/Object;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.core.data.source.dynamic.d$d  reason: collision with other inner class name */
    public static final class C0578d<T> extends d<T> {

        /* renamed from: b  reason: collision with root package name */
        private final T f34470b;

        public C0578d(T t10) {
            super((DefaultConstructorMarker) null);
            this.f34470b = t10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0578d) && Intrinsics.a(this.f34470b, ((C0578d) obj).f34470b);
        }

        public final T g() {
            return this.f34470b;
        }

        public int hashCode() {
            T t10 = this.f34470b;
            if (t10 == null) {
                return 0;
            }
            return t10.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(value=" + this.f34470b + ')';
        }
    }

    private d() {
    }

    public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final Throwable a() {
        c cVar = this instanceof c ? (c) this : null;
        if (cVar != null) {
            return cVar.i();
        }
        return null;
    }

    public final boolean b() {
        return c() != null;
    }

    public final T c() {
        if (this instanceof C0578d) {
            return ((C0578d) this).g();
        }
        if (this instanceof c) {
            return ((c) this).h();
        }
        throw new r();
    }

    public final T d() {
        C0578d dVar = this instanceof C0578d ? (C0578d) this : null;
        if (dVar != null) {
            return dVar.g();
        }
        return null;
    }

    public final T e() {
        if (!(this instanceof c)) {
            T c10 = c();
            if (c10 != null) {
                return c10;
            }
            throw new IllegalStateException("Required value was null.".toString());
        }
        throw ((c) this).i();
    }
}
