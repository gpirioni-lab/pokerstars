package androidx.work.impl.model;

import androidx.privacysandbox.ads.adservices.topics.d;
import androidx.work.e;
import androidx.work.p;
import androidx.work.t;
import androidx.work.y;
import com.urbanairship.remotedata.RemoteData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r3.s;

@Metadata(bv = {}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b.\b\b\u0018\u0000 M2\u00020\u0001:\u0003(*\u0006BÍ\u0001\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0003\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0007\u0012\b\b\u0002\u0010!\u001a\u00020 \u0012\b\b\u0002\u0010\"\u001a\u00020\u0018\u0012\b\b\u0002\u0010#\u001a\u00020\u0018¢\u0006\u0004\bG\u0010HB\u0019\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010I\u001a\u00020\t¢\u0006\u0004\bG\u0010JB\u0019\b\u0016\u0012\u0006\u0010K\u001a\u00020\t\u0012\u0006\u0010&\u001a\u00020\u0000¢\u0006\u0004\bG\u0010LJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0002J\u0006\u0010\b\u001a\u00020\u0007J\b\u0010\n\u001a\u00020\tH\u0016JÓ\u0001\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0003\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u001c\u001a\u00020\u00022\b\b\u0002\u0010\u001d\u001a\u00020\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0002\u0010\u001f\u001a\u00020\u00072\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010\"\u001a\u00020\u00182\b\b\u0002\u0010#\u001a\u00020\u0018HÆ\u0001J\t\u0010%\u001a\u00020\u0018HÖ\u0001J\u0013\u0010'\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0014\u0010\u000b\u001a\u00020\t8\u0006X\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\r\u001a\u00020\f8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010\u000e\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010)R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b$\u0010)R\u0016\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010\u0012\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b.\u0010-R\u0016\u0010\u0013\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\u0014\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\b\u00100R\u0016\u0010\u0015\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b1\u00100R\u0016\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0005\u00104R\u0016\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b7\u00100R\u0016\u0010\u001c\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b8\u00100R\u0016\u0010\u001d\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b9\u00100R\u0016\u0010\u001e\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b:\u00100R\u0016\u0010\u001f\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010!\u001a\u00020 8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\"\u0010\"\u001a\u00020\u00188\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b?\u00104\u001a\u0004\b/\u0010@\"\u0004\bA\u0010BR\u001a\u0010#\u001a\u00020\u00188\u0006X\u0004¢\u0006\f\n\u0004\bC\u00104\u001a\u0004\b.\u0010@R\u0011\u0010E\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b2\u0010DR\u0011\u0010F\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b1\u0010D¨\u0006N"}, d2 = {"Landroidx/work/impl/model/a;", "", "", "backoffDelayDuration", "", "k", "c", "", "h", "", "toString", "id", "Landroidx/work/y$a;", "state", "workerClassName", "inputMergerClassName", "Landroidx/work/e;", "input", "output", "initialDelay", "intervalDuration", "flexDuration", "Landroidx/work/c;", "constraints", "", "runAttemptCount", "Landroidx/work/a;", "backoffPolicy", "lastEnqueueTime", "minimumRetentionDuration", "scheduleRequestedAt", "expedited", "Landroidx/work/t;", "outOfQuotaPolicy", "periodCount", "generation", "d", "hashCode", "other", "equals", "a", "Ljava/lang/String;", "b", "Landroidx/work/y$a;", "e", "Landroidx/work/e;", "f", "g", "J", "i", "j", "Landroidx/work/c;", "I", "l", "Landroidx/work/a;", "m", "n", "o", "p", "q", "Z", "r", "Landroidx/work/t;", "s", "()I", "setPeriodCount", "(I)V", "t", "()Z", "isPeriodic", "isBackedOff", "<init>", "(Ljava/lang/String;Landroidx/work/y$a;Ljava/lang/String;Ljava/lang/String;Landroidx/work/e;Landroidx/work/e;JJJLandroidx/work/c;ILandroidx/work/a;JJJJZLandroidx/work/t;II)V", "workerClassName_", "(Ljava/lang/String;Ljava/lang/String;)V", "newId", "(Ljava/lang/String;Landroidx/work/impl/model/a;)V", "u", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    public static final C0112a f7606u = new C0112a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private static final String f7607v = p.i("WorkSpec");
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    public static final j0.a<List<c>, List<y>> f7608w = new s();
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final String f7609a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public y.a f7610b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public String f7611c;

    /* renamed from: d  reason: collision with root package name */
    public String f7612d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public e f7613e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public e f7614f;

    /* renamed from: g  reason: collision with root package name */
    public long f7615g;

    /* renamed from: h  reason: collision with root package name */
    public long f7616h;

    /* renamed from: i  reason: collision with root package name */
    public long f7617i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public androidx.work.c f7618j;

    /* renamed from: k  reason: collision with root package name */
    public int f7619k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public androidx.work.a f7620l;

    /* renamed from: m  reason: collision with root package name */
    public long f7621m;

    /* renamed from: n  reason: collision with root package name */
    public long f7622n;

    /* renamed from: o  reason: collision with root package name */
    public long f7623o;

    /* renamed from: p  reason: collision with root package name */
    public long f7624p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f7625q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public t f7626r;

    /* renamed from: s  reason: collision with root package name */
    private int f7627s;

    /* renamed from: t  reason: collision with root package name */
    private final int f7628t;

    @Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R,\u0010\f\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\t0\b8\u0006X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Landroidx/work/impl/model/a$a;", "", "", "SCHEDULE_NOT_REQUESTED_YET", "J", "", "TAG", "Ljava/lang/String;", "Lj0/a;", "", "Landroidx/work/impl/model/a$c;", "Landroidx/work/y;", "WORK_INFO_MAPPER", "Lj0/a;", "<init>", "()V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: androidx.work.impl.model.a$a  reason: collision with other inner class name */
    public static final class C0112a {
        private C0112a() {
        }

        public /* synthetic */ C0112a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0016\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0016\u0010\u000f\u001a\u00020\f8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Landroidx/work/impl/model/a$b;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "id", "Landroidx/work/y$a;", "b", "Landroidx/work/y$a;", "state", "<init>", "(Ljava/lang/String;Landroidx/work/y$a;)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public String f7629a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public y.a f7630b;

        public b(@NotNull String str, @NotNull y.a aVar) {
            this.f7629a = str;
            this.f7630b = aVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.a(this.f7629a, bVar.f7629a) && this.f7630b == bVar.f7630b;
        }

        public int hashCode() {
            return (this.f7629a.hashCode() * 31) + this.f7630b.hashCode();
        }

        @NotNull
        public String toString() {
            return "IdAndState(id=" + this.f7629a + ", state=" + this.f7630b + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\b\f\b\b\u0018\u00002\u00020\u0001J\u0006\u0010\u0003\u001a\u00020\u0002J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0010\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010'\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010*\u001a\u00020\u00068\u0006X\u0004¢\u0006\f\n\u0004\b(\u0010\"\u001a\u0004\b)\u0010$R(\u00102\u001a\b\u0012\u0004\u0012\u00020\u00040+8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R(\u00106\u001a\b\u0012\u0004\u0012\u00020\u00190+8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b3\u0010-\u001a\u0004\b4\u0010/\"\u0004\b5\u00101¨\u00067"}, d2 = {"Landroidx/work/impl/model/a$c;", "", "Landroidx/work/y;", "a", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "id", "Landroidx/work/y$a;", "b", "Landroidx/work/y$a;", "getState", "()Landroidx/work/y$a;", "setState", "(Landroidx/work/y$a;)V", "state", "Landroidx/work/e;", "c", "Landroidx/work/e;", "getOutput", "()Landroidx/work/e;", "setOutput", "(Landroidx/work/e;)V", "output", "d", "I", "getRunAttemptCount", "()I", "setRunAttemptCount", "(I)V", "runAttemptCount", "e", "getGeneration", "generation", "", "f", "Ljava/util/List;", "getTags", "()Ljava/util/List;", "setTags", "(Ljava/util/List;)V", "tags", "g", "getProgress", "setProgress", "progress", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class c {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private String f7631a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private y.a f7632b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private e f7633c;

        /* renamed from: d  reason: collision with root package name */
        private int f7634d;

        /* renamed from: e  reason: collision with root package name */
        private final int f7635e;
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        private List<String> f7636f;
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        private List<e> f7637g;

        @NotNull
        public final y a() {
            e eVar;
            if (!this.f7637g.isEmpty()) {
                eVar = this.f7637g.get(0);
            } else {
                eVar = e.f7398c;
            }
            return new y(UUID.fromString(this.f7631a), this.f7632b, this.f7633c, this.f7636f, eVar, this.f7634d, this.f7635e);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.a(this.f7631a, cVar.f7631a) && this.f7632b == cVar.f7632b && Intrinsics.a(this.f7633c, cVar.f7633c) && this.f7634d == cVar.f7634d && this.f7635e == cVar.f7635e && Intrinsics.a(this.f7636f, cVar.f7636f) && Intrinsics.a(this.f7637g, cVar.f7637g);
        }

        public int hashCode() {
            return (((((((((((this.f7631a.hashCode() * 31) + this.f7632b.hashCode()) * 31) + this.f7633c.hashCode()) * 31) + this.f7634d) * 31) + this.f7635e) * 31) + this.f7636f.hashCode()) * 31) + this.f7637g.hashCode();
        }

        @NotNull
        public String toString() {
            return "WorkInfoPojo(id=" + this.f7631a + ", state=" + this.f7632b + ", output=" + this.f7633c + ", runAttemptCount=" + this.f7634d + ", generation=" + this.f7635e + ", tags=" + this.f7636f + ", progress=" + this.f7637g + ')';
        }
    }

    public a(@NotNull String str, @NotNull y.a aVar, @NotNull String str2, String str3, @NotNull e eVar, @NotNull e eVar2, long j10, long j11, long j12, @NotNull androidx.work.c cVar, int i10, @NotNull androidx.work.a aVar2, long j13, long j14, long j15, long j16, boolean z10, @NotNull t tVar, int i11, int i12) {
        this.f7609a = str;
        this.f7610b = aVar;
        this.f7611c = str2;
        this.f7612d = str3;
        this.f7613e = eVar;
        this.f7614f = eVar2;
        this.f7615g = j10;
        this.f7616h = j11;
        this.f7617i = j12;
        this.f7618j = cVar;
        this.f7619k = i10;
        this.f7620l = aVar2;
        this.f7621m = j13;
        this.f7622n = j14;
        this.f7623o = j15;
        this.f7624p = j16;
        this.f7625q = z10;
        this.f7626r = tVar;
        this.f7627s = i11;
        this.f7628t = i12;
    }

    /* access modifiers changed from: private */
    public static final List b(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(s.u(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((c) it.next()).a());
        }
        return arrayList;
    }

    public static /* synthetic */ a e(a aVar, String str, y.a aVar2, String str2, String str3, e eVar, e eVar2, long j10, long j11, long j12, androidx.work.c cVar, int i10, androidx.work.a aVar3, long j13, long j14, long j15, long j16, boolean z10, t tVar, int i11, int i12, int i13, Object obj) {
        a aVar4 = aVar;
        int i14 = i13;
        return aVar.d((i14 & 1) != 0 ? aVar4.f7609a : str, (i14 & 2) != 0 ? aVar4.f7610b : aVar2, (i14 & 4) != 0 ? aVar4.f7611c : str2, (i14 & 8) != 0 ? aVar4.f7612d : str3, (i14 & 16) != 0 ? aVar4.f7613e : eVar, (i14 & 32) != 0 ? aVar4.f7614f : eVar2, (i14 & 64) != 0 ? aVar4.f7615g : j10, (i14 & 128) != 0 ? aVar4.f7616h : j11, (i14 & 256) != 0 ? aVar4.f7617i : j12, (i14 & 512) != 0 ? aVar4.f7618j : cVar, (i14 & 1024) != 0 ? aVar4.f7619k : i10, (i14 & 2048) != 0 ? aVar4.f7620l : aVar3, (i14 & 4096) != 0 ? aVar4.f7621m : j13, (i14 & 8192) != 0 ? aVar4.f7622n : j14, (i14 & 16384) != 0 ? aVar4.f7623o : j15, (i14 & 32768) != 0 ? aVar4.f7624p : j16, (i14 & 65536) != 0 ? aVar4.f7625q : z10, (131072 & i14) != 0 ? aVar4.f7626r : tVar, (i14 & 262144) != 0 ? aVar4.f7627s : i11, (i14 & 524288) != 0 ? aVar4.f7628t : i12);
    }

    public final long c() {
        long j10;
        boolean z10 = false;
        if (i()) {
            if (this.f7620l == androidx.work.a.LINEAR) {
                z10 = true;
            }
            if (z10) {
                j10 = this.f7621m * ((long) this.f7619k);
            } else {
                j10 = (long) Math.scalb((float) this.f7621m, this.f7619k - 1);
            }
            return this.f7622n + m.h(j10, 18000000);
        }
        long j11 = 0;
        if (j()) {
            int i10 = this.f7627s;
            long j12 = this.f7622n;
            if (i10 == 0) {
                j12 += this.f7615g;
            }
            long j13 = this.f7617i;
            long j14 = this.f7616h;
            if (j13 != j14) {
                z10 = true;
            }
            if (z10) {
                if (i10 == 0) {
                    j11 = ((long) -1) * j13;
                }
                j12 += j14;
            } else if (i10 != 0) {
                j11 = j14;
            }
            return j12 + j11;
        }
        long j15 = this.f7622n;
        if (j15 == 0) {
            j15 = System.currentTimeMillis();
        }
        return this.f7615g + j15;
    }

    @NotNull
    public final a d(@NotNull String str, @NotNull y.a aVar, @NotNull String str2, String str3, @NotNull e eVar, @NotNull e eVar2, long j10, long j11, long j12, @NotNull androidx.work.c cVar, int i10, @NotNull androidx.work.a aVar2, long j13, long j14, long j15, long j16, boolean z10, @NotNull t tVar, int i11, int i12) {
        return new a(str, aVar, str2, str3, eVar, eVar2, j10, j11, j12, cVar, i10, aVar2, j13, j14, j15, j16, z10, tVar, i11, i12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.a(this.f7609a, aVar.f7609a) && this.f7610b == aVar.f7610b && Intrinsics.a(this.f7611c, aVar.f7611c) && Intrinsics.a(this.f7612d, aVar.f7612d) && Intrinsics.a(this.f7613e, aVar.f7613e) && Intrinsics.a(this.f7614f, aVar.f7614f) && this.f7615g == aVar.f7615g && this.f7616h == aVar.f7616h && this.f7617i == aVar.f7617i && Intrinsics.a(this.f7618j, aVar.f7618j) && this.f7619k == aVar.f7619k && this.f7620l == aVar.f7620l && this.f7621m == aVar.f7621m && this.f7622n == aVar.f7622n && this.f7623o == aVar.f7623o && this.f7624p == aVar.f7624p && this.f7625q == aVar.f7625q && this.f7626r == aVar.f7626r && this.f7627s == aVar.f7627s && this.f7628t == aVar.f7628t;
    }

    public final int f() {
        return this.f7628t;
    }

    public final int g() {
        return this.f7627s;
    }

    public final boolean h() {
        return !Intrinsics.a(androidx.work.c.f7377j, this.f7618j);
    }

    public int hashCode() {
        int hashCode = ((((this.f7609a.hashCode() * 31) + this.f7610b.hashCode()) * 31) + this.f7611c.hashCode()) * 31;
        String str = this.f7612d;
        int hashCode2 = (((((((((((((((((((((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f7613e.hashCode()) * 31) + this.f7614f.hashCode()) * 31) + d.a(this.f7615g)) * 31) + d.a(this.f7616h)) * 31) + d.a(this.f7617i)) * 31) + this.f7618j.hashCode()) * 31) + this.f7619k) * 31) + this.f7620l.hashCode()) * 31) + d.a(this.f7621m)) * 31) + d.a(this.f7622n)) * 31) + d.a(this.f7623o)) * 31) + d.a(this.f7624p)) * 31;
        boolean z10 = this.f7625q;
        if (z10) {
            z10 = true;
        }
        return ((((((hashCode2 + (z10 ? 1 : 0)) * 31) + this.f7626r.hashCode()) * 31) + this.f7627s) * 31) + this.f7628t;
    }

    public final boolean i() {
        return this.f7610b == y.a.ENQUEUED && this.f7619k > 0;
    }

    public final boolean j() {
        return this.f7616h != 0;
    }

    public final void k(long j10) {
        if (j10 > 18000000) {
            p.e().k(f7607v, "Backoff delay duration exceeds maximum value");
        }
        if (j10 < RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS) {
            p.e().k(f7607v, "Backoff delay duration less than minimum value");
        }
        this.f7621m = m.l(j10, RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS, 18000000);
    }

    @NotNull
    public String toString() {
        return "{WorkSpec: " + this.f7609a + '}';
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ a(java.lang.String r31, androidx.work.y.a r32, java.lang.String r33, java.lang.String r34, androidx.work.e r35, androidx.work.e r36, long r37, long r39, long r41, androidx.work.c r43, int r44, androidx.work.a r45, long r46, long r48, long r50, long r52, boolean r54, androidx.work.t r55, int r56, int r57, int r58, kotlin.jvm.internal.DefaultConstructorMarker r59) {
        /*
            r30 = this;
            r0 = r58
            r1 = r0 & 2
            if (r1 == 0) goto L_0x000a
            androidx.work.y$a r1 = androidx.work.y.a.ENQUEUED
            r4 = r1
            goto L_0x000c
        L_0x000a:
            r4 = r32
        L_0x000c:
            r1 = r0 & 8
            if (r1 == 0) goto L_0x0013
            r1 = 0
            r6 = r1
            goto L_0x0015
        L_0x0013:
            r6 = r34
        L_0x0015:
            r1 = r0 & 16
            if (r1 == 0) goto L_0x001d
            androidx.work.e r1 = androidx.work.e.f7398c
            r7 = r1
            goto L_0x001f
        L_0x001d:
            r7 = r35
        L_0x001f:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x0027
            androidx.work.e r1 = androidx.work.e.f7398c
            r8 = r1
            goto L_0x0029
        L_0x0027:
            r8 = r36
        L_0x0029:
            r1 = r0 & 64
            r2 = 0
            if (r1 == 0) goto L_0x0031
            r9 = r2
            goto L_0x0033
        L_0x0031:
            r9 = r37
        L_0x0033:
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L_0x0039
            r11 = r2
            goto L_0x003b
        L_0x0039:
            r11 = r39
        L_0x003b:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x0041
            r13 = r2
            goto L_0x0043
        L_0x0041:
            r13 = r41
        L_0x0043:
            r1 = r0 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L_0x004b
            androidx.work.c r1 = androidx.work.c.f7377j
            r15 = r1
            goto L_0x004d
        L_0x004b:
            r15 = r43
        L_0x004d:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            r5 = 0
            if (r1 == 0) goto L_0x0055
            r16 = 0
            goto L_0x0057
        L_0x0055:
            r16 = r44
        L_0x0057:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L_0x0060
            androidx.work.a r1 = androidx.work.a.EXPONENTIAL
            r17 = r1
            goto L_0x0062
        L_0x0060:
            r17 = r45
        L_0x0062:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L_0x0069
            r18 = 30000(0x7530, double:1.4822E-319)
            goto L_0x006b
        L_0x0069:
            r18 = r46
        L_0x006b:
            r1 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r1 == 0) goto L_0x0072
            r20 = r2
            goto L_0x0074
        L_0x0072:
            r20 = r48
        L_0x0074:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L_0x007b
            r22 = r2
            goto L_0x007d
        L_0x007b:
            r22 = r50
        L_0x007d:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0088
            r1 = -1
            r24 = r1
            goto L_0x008a
        L_0x0088:
            r24 = r52
        L_0x008a:
            r1 = 65536(0x10000, float:9.18355E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0092
            r26 = 0
            goto L_0x0094
        L_0x0092:
            r26 = r54
        L_0x0094:
            r1 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x009e
            androidx.work.t r1 = androidx.work.t.RUN_AS_NON_EXPEDITED_WORK_REQUEST
            r27 = r1
            goto L_0x00a0
        L_0x009e:
            r27 = r55
        L_0x00a0:
            r1 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00a8
            r28 = 0
            goto L_0x00aa
        L_0x00a8:
            r28 = r56
        L_0x00aa:
            r1 = 524288(0x80000, float:7.34684E-40)
            r0 = r0 & r1
            if (r0 == 0) goto L_0x00b2
            r29 = 0
            goto L_0x00b4
        L_0x00b2:
            r29 = r57
        L_0x00b4:
            r2 = r30
            r3 = r31
            r5 = r33
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r11, r13, r15, r16, r17, r18, r20, r22, r24, r26, r27, r28, r29)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.model.a.<init>(java.lang.String, androidx.work.y$a, java.lang.String, java.lang.String, androidx.work.e, androidx.work.e, long, long, long, androidx.work.c, int, androidx.work.a, long, long, long, long, boolean, androidx.work.t, int, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public a(@NotNull String str, @NotNull String str2) {
        this(str, (y.a) null, str2, (String) null, (e) null, (e) null, 0, 0, 0, (androidx.work.c) null, 0, (androidx.work.a) null, 0, 0, 0, 0, false, (t) null, 0, 0, 1048570, (DefaultConstructorMarker) null);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public a(@org.jetbrains.annotations.NotNull java.lang.String r33, @org.jetbrains.annotations.NotNull androidx.work.impl.model.a r34) {
        /*
            r32 = this;
            r0 = r34
            r1 = r32
            r2 = r33
            java.lang.String r4 = r0.f7611c
            androidx.work.y$a r3 = r0.f7610b
            java.lang.String r5 = r0.f7612d
            androidx.work.e r7 = new androidx.work.e
            r6 = r7
            androidx.work.e r8 = r0.f7613e
            r7.<init>((androidx.work.e) r8)
            androidx.work.e r8 = new androidx.work.e
            r7 = r8
            androidx.work.e r9 = r0.f7614f
            r8.<init>((androidx.work.e) r9)
            long r8 = r0.f7615g
            long r10 = r0.f7616h
            long r12 = r0.f7617i
            androidx.work.c r15 = new androidx.work.c
            r14 = r15
            r31 = r1
            androidx.work.c r1 = r0.f7618j
            r15.<init>(r1)
            int r15 = r0.f7619k
            androidx.work.a r1 = r0.f7620l
            r16 = r1
            long r1 = r0.f7621m
            r17 = r1
            long r1 = r0.f7622n
            r19 = r1
            long r1 = r0.f7623o
            r21 = r1
            long r1 = r0.f7624p
            r23 = r1
            boolean r1 = r0.f7625q
            r25 = r1
            androidx.work.t r1 = r0.f7626r
            r26 = r1
            int r0 = r0.f7627s
            r27 = r0
            r28 = 0
            r29 = 524288(0x80000, float:7.34684E-40)
            r30 = 0
            r2 = r33
            r1 = r31
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r10, r12, r14, r15, r16, r17, r19, r21, r23, r25, r26, r27, r28, r29, r30)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.model.a.<init>(java.lang.String, androidx.work.impl.model.a):void");
    }
}
