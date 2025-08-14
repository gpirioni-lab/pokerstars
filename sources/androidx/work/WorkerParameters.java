package androidx.work;

import android.net.Network;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import t3.c;

public final class WorkerParameters {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private UUID f7324a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private e f7325b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private Set<String> f7326c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private a f7327d;

    /* renamed from: e  reason: collision with root package name */
    private int f7328e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    private Executor f7329f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    private c f7330g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    private b0 f7331h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    private u f7332i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    private i f7333j;

    /* renamed from: k  reason: collision with root package name */
    private int f7334k;

    public static class a {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        public List<String> f7335a = Collections.emptyList();
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        public List<Uri> f7336b = Collections.emptyList();
        @RequiresApi
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        public Network f7337c;
    }

    public WorkerParameters(@NonNull UUID uuid, @NonNull e eVar, @NonNull Collection<String> collection, @NonNull a aVar, int i10, int i11, @NonNull Executor executor, @NonNull c cVar, @NonNull b0 b0Var, @NonNull u uVar, @NonNull i iVar) {
        this.f7324a = uuid;
        this.f7325b = eVar;
        this.f7326c = new HashSet(collection);
        this.f7327d = aVar;
        this.f7328e = i10;
        this.f7334k = i11;
        this.f7329f = executor;
        this.f7330g = cVar;
        this.f7331h = b0Var;
        this.f7332i = uVar;
        this.f7333j = iVar;
    }

    @NonNull
    public Executor a() {
        return this.f7329f;
    }

    @NonNull
    public i b() {
        return this.f7333j;
    }

    @NonNull
    public UUID c() {
        return this.f7324a;
    }

    @NonNull
    public e d() {
        return this.f7325b;
    }

    @RequiresApi
    @Nullable
    public Network e() {
        return this.f7327d.f7337c;
    }

    @NonNull
    public u f() {
        return this.f7332i;
    }

    public int g() {
        return this.f7328e;
    }

    @NonNull
    public Set<String> h() {
        return this.f7326c;
    }

    @NonNull
    public c i() {
        return this.f7330g;
    }

    @RequiresApi
    @NonNull
    public List<String> j() {
        return this.f7327d.f7335a;
    }

    @RequiresApi
    @NonNull
    public List<Uri> k() {
        return this.f7327d.f7336b;
    }

    @NonNull
    public b0 l() {
        return this.f7331h;
    }
}
