package androidx.work;

import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.work.impl.utils.futures.c;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

public abstract class o {
    @NonNull
    private Context mAppContext;
    private volatile boolean mStopped;
    private boolean mUsed;
    @NonNull
    private WorkerParameters mWorkerParams;

    public static abstract class a {

        /* renamed from: androidx.work.o$a$a  reason: collision with other inner class name */
        public static final class C0115a extends a {

            /* renamed from: a  reason: collision with root package name */
            private final e f7726a;

            public C0115a() {
                this(e.f7398c);
            }

            @NonNull
            public e e() {
                return this.f7726a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C0115a.class != obj.getClass()) {
                    return false;
                }
                return this.f7726a.equals(((C0115a) obj).f7726a);
            }

            public int hashCode() {
                return (C0115a.class.getName().hashCode() * 31) + this.f7726a.hashCode();
            }

            @NonNull
            public String toString() {
                return "Failure {mOutputData=" + this.f7726a + '}';
            }

            public C0115a(@NonNull e eVar) {
                this.f7726a = eVar;
            }
        }

        public static final class b extends a {
            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return obj != null && b.class == obj.getClass();
            }

            public int hashCode() {
                return b.class.getName().hashCode();
            }

            @NonNull
            public String toString() {
                return "Retry";
            }
        }

        public static final class c extends a {

            /* renamed from: a  reason: collision with root package name */
            private final e f7727a;

            public c() {
                this(e.f7398c);
            }

            @NonNull
            public e e() {
                return this.f7727a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || c.class != obj.getClass()) {
                    return false;
                }
                return this.f7727a.equals(((c) obj).f7727a);
            }

            public int hashCode() {
                return (c.class.getName().hashCode() * 31) + this.f7727a.hashCode();
            }

            @NonNull
            public String toString() {
                return "Success {mOutputData=" + this.f7727a + '}';
            }

            public c(@NonNull e eVar) {
                this.f7727a = eVar;
            }
        }

        a() {
        }

        @NonNull
        public static a a() {
            return new C0115a();
        }

        @NonNull
        public static a b() {
            return new b();
        }

        @NonNull
        public static a c() {
            return new c();
        }

        @NonNull
        public static a d(@NonNull e eVar) {
            return new c(eVar);
        }
    }

    public o(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        } else if (workerParameters != null) {
            this.mAppContext = context;
            this.mWorkerParams = workerParameters;
        } else {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
    }

    @NonNull
    public final Context getApplicationContext() {
        return this.mAppContext;
    }

    @NonNull
    public Executor getBackgroundExecutor() {
        return this.mWorkerParams.a();
    }

    @NonNull
    public ListenableFuture<h> getForegroundInfoAsync() {
        c s10 = c.s();
        s10.p(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return s10;
    }

    @NonNull
    public final UUID getId() {
        return this.mWorkerParams.c();
    }

    @NonNull
    public final e getInputData() {
        return this.mWorkerParams.d();
    }

    @RequiresApi
    @Nullable
    public final Network getNetwork() {
        return this.mWorkerParams.e();
    }

    public final int getRunAttemptCount() {
        return this.mWorkerParams.g();
    }

    @NonNull
    public final Set<String> getTags() {
        return this.mWorkerParams.h();
    }

    @NonNull
    public t3.c getTaskExecutor() {
        return this.mWorkerParams.i();
    }

    @RequiresApi
    @NonNull
    public final List<String> getTriggeredContentAuthorities() {
        return this.mWorkerParams.j();
    }

    @RequiresApi
    @NonNull
    public final List<Uri> getTriggeredContentUris() {
        return this.mWorkerParams.k();
    }

    @NonNull
    public b0 getWorkerFactory() {
        return this.mWorkerParams.l();
    }

    public final boolean isStopped() {
        return this.mStopped;
    }

    public final boolean isUsed() {
        return this.mUsed;
    }

    public void onStopped() {
    }

    @NonNull
    public final ListenableFuture<Void> setForegroundAsync(@NonNull h hVar) {
        return this.mWorkerParams.b().a(getApplicationContext(), getId(), hVar);
    }

    @NonNull
    public ListenableFuture<Void> setProgressAsync(@NonNull e eVar) {
        return this.mWorkerParams.f().a(getApplicationContext(), getId(), eVar);
    }

    public final void setUsed() {
        this.mUsed = true;
    }

    @NonNull
    public abstract ListenableFuture<a> startWork();

    public final void stop() {
        this.mStopped = true;
        onStopped();
    }
}
