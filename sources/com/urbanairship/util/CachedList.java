package com.urbanairship.util;

import androidx.privacysandbox.ads.adservices.topics.d;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0004B\u0011\u0012\b\b\u0002\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u001d\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR \u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00120\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/urbanairship/util/CachedList;", "T", "", "", "a", "value", "", "expiresInMilliseconds", "append", "(Ljava/lang/Object;J)V", "Lcom/urbanairship/util/Clock;", "Lcom/urbanairship/util/Clock;", "clock", "Ljava/util/concurrent/locks/ReentrantLock;", "b", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "", "Lcom/urbanairship/util/CachedList$a;", "c", "Ljava/util/List;", "entries", "", "getValues", "()Ljava/util/List;", "values", "<init>", "(Lcom/urbanairship/util/Clock;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class CachedList<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Clock f38002a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ReentrantLock f38003b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final List<a<T>> f38004c;

    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\b\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u000e\u001a\u00028\u0001\u0012\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010\u0004\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0006\u001a\u00020\u0005HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÖ\u0003R\u0017\u0010\u000e\u001a\u00028\u00018\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0012\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\n\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/urbanairship/util/CachedList$a;", "T", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "value", "", "J", "()J", "expiration", "<init>", "(Ljava/lang/Object;J)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    private static final class a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final T f38005a;

        /* renamed from: b  reason: collision with root package name */
        private final long f38006b;

        public a(T t10, long j10) {
            this.f38005a = t10;
            this.f38006b = j10;
        }

        public final long a() {
            return this.f38006b;
        }

        public final T b() {
            return this.f38005a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f38005a, aVar.f38005a) && this.f38006b == aVar.f38006b;
        }

        public int hashCode() {
            T t10 = this.f38005a;
            return ((t10 == null ? 0 : t10.hashCode()) * 31) + d.a(this.f38006b);
        }

        @NotNull
        public String toString() {
            return "Entry(value=" + this.f38005a + ", expiration=" + this.f38006b + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lcom/urbanairship/util/CachedList$a;", "entry", "", "a", "(Lcom/urbanairship/util/CachedList$a;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
    static final class b extends t implements Function1<a<T>, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ long f38007l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(long j10) {
            super(1);
            this.f38007l = j10;
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(@NotNull a<T> aVar) {
            return Boolean.valueOf(this.f38007l >= aVar.a());
        }
    }

    public CachedList() {
        this((Clock) null, 1, (DefaultConstructorMarker) null);
    }

    public CachedList(@NotNull Clock clock) {
        this.f38002a = clock;
        this.f38003b = new ReentrantLock();
        this.f38004c = new ArrayList();
    }

    private final void a() {
        boolean unused = w.E(this.f38004c, new b(this.f38002a.currentTimeMillis()));
    }

    public final void append(T t10, long j10) {
        a aVar = new a(t10, this.f38002a.currentTimeMillis() + j10);
        ReentrantLock reentrantLock = this.f38003b;
        reentrantLock.lock();
        try {
            a();
            this.f38004c.add(aVar);
        } finally {
            reentrantLock.unlock();
        }
    }

    @NotNull
    public final List<T> getValues() {
        ReentrantLock reentrantLock = this.f38003b;
        reentrantLock.lock();
        try {
            a();
            List<a<T>> list = this.f38004c;
            ArrayList arrayList = new ArrayList(s.u(list, 10));
            for (a b10 : list) {
                arrayList.add(b10.b());
            }
            return arrayList;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CachedList(Clock clock, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Clock.DEFAULT_CLOCK : clock);
    }
}
