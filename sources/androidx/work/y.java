package androidx.work;

import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public final class y {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private UUID f7737a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private a f7738b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private e f7739c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private Set<String> f7740d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private e f7741e;

    /* renamed from: f  reason: collision with root package name */
    private int f7742f;

    /* renamed from: g  reason: collision with root package name */
    private final int f7743g;

    public enum a {
        ENQUEUED,
        RUNNING,
        SUCCEEDED,
        FAILED,
        BLOCKED,
        CANCELLED;

        public boolean isFinished() {
            return this == SUCCEEDED || this == FAILED || this == CANCELLED;
        }
    }

    public y(@NonNull UUID uuid, @NonNull a aVar, @NonNull e eVar, @NonNull List<String> list, @NonNull e eVar2, int i10, int i11) {
        this.f7737a = uuid;
        this.f7738b = aVar;
        this.f7739c = eVar;
        this.f7740d = new HashSet(list);
        this.f7741e = eVar2;
        this.f7742f = i10;
        this.f7743g = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y.class != obj.getClass()) {
            return false;
        }
        y yVar = (y) obj;
        if (this.f7742f == yVar.f7742f && this.f7743g == yVar.f7743g && this.f7737a.equals(yVar.f7737a) && this.f7738b == yVar.f7738b && this.f7739c.equals(yVar.f7739c) && this.f7740d.equals(yVar.f7740d)) {
            return this.f7741e.equals(yVar.f7741e);
        }
        return false;
    }

    public int hashCode() {
        return (((((((((((this.f7737a.hashCode() * 31) + this.f7738b.hashCode()) * 31) + this.f7739c.hashCode()) * 31) + this.f7740d.hashCode()) * 31) + this.f7741e.hashCode()) * 31) + this.f7742f) * 31) + this.f7743g;
    }

    public String toString() {
        return "WorkInfo{mId='" + this.f7737a + '\'' + ", mState=" + this.f7738b + ", mOutputData=" + this.f7739c + ", mTags=" + this.f7740d + ", mProgress=" + this.f7741e + '}';
    }
}
