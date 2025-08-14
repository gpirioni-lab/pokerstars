package com.plaid.internal;

import com.plaid.internal.m9;
import java.io.IOException;
import okhttp3.Request;
import okhttp3.ResponseBody;
import okio.d0;
import org.jetbrains.annotations.NotNull;
import retrofit2.b;
import retrofit2.d;
import retrofit2.f;
import retrofit2.u;

public final class n3<S, E> implements b<m9<? extends S, ? extends E>> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final b<S> f22880a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final f<ResponseBody, E> f22881b;

    public static final class a implements d<S> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ d<m9<S, E>> f22882a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ n3<S, E> f22883b;

        public a(d<m9<S, E>> dVar, n3<S, E> n3Var) {
            this.f22882a = dVar;
            this.f22883b = n3Var;
        }

        public void onFailure(@NotNull b<S> bVar, @NotNull Throwable th2) {
            Object obj;
            if (th2 instanceof IOException) {
                obj = new m9.b((IOException) th2);
            } else {
                obj = new m9.d(th2);
            }
            this.f22882a.onResponse(this.f22883b, u.i(obj));
        }

        /* JADX WARNING: Removed duplicated region for block: B:13:0x0052  */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x0063  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onResponse(@org.jetbrains.annotations.NotNull retrofit2.b<S> r7, @org.jetbrains.annotations.NotNull retrofit2.u<S> r8) {
            /*
                r6 = this;
                java.lang.Object r7 = r8.a()
                int r0 = r8.b()
                okhttp3.ResponseBody r1 = r8.d()
                boolean r8 = r8.f()
                r2 = 0
                if (r8 == 0) goto L_0x0037
                if (r7 == 0) goto L_0x0026
                retrofit2.d<com.plaid.internal.m9<S, E>> r8 = r6.f22882a
                com.plaid.internal.n3<S, E> r0 = r6.f22883b
                com.plaid.internal.m9$c r1 = new com.plaid.internal.m9$c
                r1.<init>(r7)
                retrofit2.u r7 = retrofit2.u.i(r1)
                r8.onResponse(r0, r7)
                goto L_0x0073
            L_0x0026:
                retrofit2.d<com.plaid.internal.m9<S, E>> r7 = r6.f22882a
                com.plaid.internal.n3<S, E> r8 = r6.f22883b
                com.plaid.internal.m9$d r0 = new com.plaid.internal.m9$d
                r0.<init>(r2)
                retrofit2.u r0 = retrofit2.u.i(r0)
                r7.onResponse(r8, r0)
                goto L_0x0073
            L_0x0037:
                if (r1 != 0) goto L_0x003a
                goto L_0x004f
            L_0x003a:
                long r7 = r1.contentLength()
                r3 = 0
                int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
                if (r5 != 0) goto L_0x0045
                goto L_0x004f
            L_0x0045:
                com.plaid.internal.n3<S, E> r7 = r6.f22883b     // Catch:{ Exception -> 0x004e }
                retrofit2.f<okhttp3.ResponseBody, E> r7 = r7.f22881b     // Catch:{ Exception -> 0x004e }
                java.lang.Object r7 = r7.convert(r1)     // Catch:{ Exception -> 0x004e }
                goto L_0x0050
            L_0x004e:
            L_0x004f:
                r7 = r2
            L_0x0050:
                if (r7 == 0) goto L_0x0063
                retrofit2.d<com.plaid.internal.m9<S, E>> r8 = r6.f22882a
                com.plaid.internal.n3<S, E> r1 = r6.f22883b
                com.plaid.internal.m9$a r2 = new com.plaid.internal.m9$a
                r2.<init>(r7, r0)
                retrofit2.u r7 = retrofit2.u.i(r2)
                r8.onResponse(r1, r7)
                goto L_0x0073
            L_0x0063:
                retrofit2.d<com.plaid.internal.m9<S, E>> r7 = r6.f22882a
                com.plaid.internal.n3<S, E> r8 = r6.f22883b
                com.plaid.internal.m9$d r0 = new com.plaid.internal.m9$d
                r0.<init>(r2)
                retrofit2.u r0 = retrofit2.u.i(r0)
                r7.onResponse(r8, r0)
            L_0x0073:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.n3.a.onResponse(retrofit2.b, retrofit2.u):void");
        }
    }

    public n3(@NotNull b<S> bVar, @NotNull f<ResponseBody, E> fVar) {
        this.f22880a = bVar;
        this.f22881b = fVar;
    }

    @NotNull
    /* renamed from: a */
    public n3<S, E> clone() {
        return new n3<>(this.f22880a.clone(), this.f22881b);
    }

    public void cancel() {
        this.f22880a.cancel();
    }

    public void enqueue(@NotNull d<m9<S, E>> dVar) {
        this.f22880a.enqueue(new a(dVar, this));
    }

    @NotNull
    public u<m9<S, E>> execute() {
        throw new UnsupportedOperationException("NetworkResponseCall doesn't support execute");
    }

    public boolean isCanceled() {
        return this.f22880a.isCanceled();
    }

    public boolean isExecuted() {
        return this.f22880a.isExecuted();
    }

    @NotNull
    public Request request() {
        return this.f22880a.request();
    }

    @NotNull
    public d0 timeout() {
        return this.f22880a.timeout();
    }

    public Object clone() {
        return new n3(this.f22880a.clone(), this.f22881b);
    }
}
