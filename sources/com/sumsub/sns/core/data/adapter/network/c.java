package com.sumsub.sns.core.data.adapter.network;

import com.sumsub.sns.core.common.t0;
import com.sumsub.sns.core.data.model.SNSException;
import java.io.IOException;
import kotlin.Metadata;
import okhttp3.Request;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.b;
import retrofit2.d;
import retrofit2.f;
import retrofit2.u;

@Metadata(bv = {}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0004B1\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00028\u00010\u0015\u0012\u0006\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ\u0016\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\u001c\u0010\f\u001a\u0016\u0012\f\u0012\n \u000b*\u0004\u0018\u00018\u00008\u0000\u0012\u0004\u0012\u00028\u00010\u0000H\u0016J\b\u0010\r\u001a\u00020\tH\u0016J\b\u0010\u000e\u001a\u00020\u0007H\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013R \u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00028\u00010\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/sumsub/sns/core/data/adapter/network/c;", "", "S", "E", "Lretrofit2/b;", "Lretrofit2/d;", "callback", "", "enqueue", "", "isExecuted", "kotlin.jvm.PlatformType", "a", "isCanceled", "cancel", "Lretrofit2/u;", "execute", "Lokhttp3/Request;", "request", "Lretrofit2/b;", "delegate", "Lretrofit2/f;", "Lokhttp3/ResponseBody;", "b", "Lretrofit2/f;", "errorConverter", "Lcom/sumsub/sns/core/common/t0;", "c", "Lcom/sumsub/sns/core/common/t0;", "errors", "<init>", "(Lretrofit2/b;Lretrofit2/f;Lcom/sumsub/sns/core/common/t0;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class c<S, E> implements b<S> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final b<S> f33598a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final f<ResponseBody, E> f33599b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final t0 f33600c;

    @Metadata(bv = {}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0007\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016J\u001e\u0010\n\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"com/sumsub/sns/core/data/adapter/network/c$a", "Lretrofit2/d;", "Lretrofit2/b;", "call", "Lretrofit2/u;", "response", "", "onResponse", "", "throwable", "onFailure", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements d<S> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d<S> f33601a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c<S, E> f33602b;

        a(d<S> dVar, c<S, E> cVar) {
            this.f33601a = dVar;
            this.f33602b = cVar;
        }

        public void onFailure(@NotNull b<S> bVar, @NotNull Throwable th2) {
            Throwable th3;
            if (th2 instanceof IOException) {
                th3 = new SNSException.Network(th2);
            } else {
                th3 = new SNSException.Unknown(th2);
            }
            this.f33601a.onFailure(this.f33602b, th3);
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v7, resolved type: com.sumsub.sns.core.data.model.SNSException$Unknown} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v18, resolved type: com.sumsub.sns.core.data.model.SNSException$Api} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: com.sumsub.sns.core.data.model.SNSException$Api} */
        /* JADX WARNING: type inference failed for: r10v6, types: [java.lang.Throwable] */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x00b2, code lost:
            if (r11 == null) goto L_0x00b4;
         */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:13:0x004e  */
        /* JADX WARNING: Removed duplicated region for block: B:15:0x0051  */
        /* JADX WARNING: Removed duplicated region for block: B:16:0x0056  */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x0068  */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x009a  */
        /* JADX WARNING: Removed duplicated region for block: B:33:0x00e9  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onResponse(@org.jetbrains.annotations.NotNull retrofit2.b<S> r10, @org.jetbrains.annotations.NotNull retrofit2.u<S> r11) {
            /*
                r9 = this;
                java.lang.Object r0 = r11.a()
                okhttp3.ResponseBody r1 = r11.d()
                boolean r2 = r11.f()
                if (r2 == 0) goto L_0x001f
                retrofit2.d<S> r10 = r9.f33601a
                com.sumsub.sns.core.data.adapter.network.c<S, E> r1 = r9.f33602b
                okhttp3.Headers r11 = r11.e()
                retrofit2.u r11 = retrofit2.u.j(r0, r11)
                r10.onResponse(r1, r11)
                goto L_0x00fa
            L_0x001f:
                r11 = 0
                if (r1 != 0) goto L_0x0023
                goto L_0x003a
            L_0x0023:
                long r2 = r1.contentLength()
                r4 = 0
                int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r0 != 0) goto L_0x002e
                goto L_0x003a
            L_0x002e:
                com.sumsub.sns.core.data.adapter.network.c<S, E> r0 = r9.f33602b     // Catch:{ Exception -> 0x0039 }
                retrofit2.f r0 = r0.f33599b     // Catch:{ Exception -> 0x0039 }
                java.lang.Object r0 = r0.convert(r1)     // Catch:{ Exception -> 0x0039 }
                goto L_0x003b
            L_0x0039:
            L_0x003a:
                r0 = r11
            L_0x003b:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = " url="
                r1.append(r2)
                okhttp3.Request r10 = r10.request()
                boolean r2 = r10 instanceof okhttp3.Request
                if (r2 == 0) goto L_0x004e
                goto L_0x004f
            L_0x004e:
                r10 = r11
            L_0x004f:
                if (r10 == 0) goto L_0x0056
                okhttp3.HttpUrl r10 = r10.url()
                goto L_0x0057
            L_0x0056:
                r10 = r11
            L_0x0057:
                r1.append(r10)
                java.lang.String r10 = r1.toString()
                java.lang.String r1 = "resources/serviceLogger/"
                r2 = 0
                r3 = 2
                boolean r1 = kotlin.text.s.W(r10, r1, r2, r3, r11)
                if (r1 != 0) goto L_0x0096
                com.sumsub.log.a r1 = com.sumsub.log.a.f32454a
                com.sumsub.log.LoggerType[] r3 = new com.sumsub.log.LoggerType[r3]
                com.sumsub.log.LoggerType r4 = com.sumsub.log.LoggerType.SDK_CLIENT
                r3[r2] = r4
                com.sumsub.log.LoggerType r2 = com.sumsub.log.LoggerType.KIBANA
                r4 = 1
                r3[r4] = r2
                java.util.List r2 = kotlin.collections.r.m(r3)
                com.sumsub.log.logger.Logger r3 = r1.c(r2)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "failure on "
                r1.append(r2)
                r1.append(r10)
                java.lang.String r5 = r1.toString()
                r6 = 0
                r7 = 4
                r8 = 0
                java.lang.String r4 = "ApiResponseCall"
                wg.a.d(r3, r4, r5, r6, r7, r8)
            L_0x0096:
                boolean r10 = r0 instanceof com.sumsub.sns.core.data.model.remote.response.b
                if (r10 == 0) goto L_0x00e9
                com.sumsub.sns.core.data.model.remote.response.b r0 = (com.sumsub.sns.core.data.model.remote.response.b) r0
                java.lang.String r10 = r0.n()
                if (r10 == 0) goto L_0x00b4
                com.sumsub.sns.core.data.adapter.network.c<S, E> r1 = r9.f33602b
                com.sumsub.sns.core.common.t0 r1 = r1.f33600c
                java.lang.CharSequence r10 = r1.a(r10)
                if (r10 == 0) goto L_0x00b2
                java.lang.String r11 = r10.toString()
            L_0x00b2:
                if (r11 != 0) goto L_0x00d1
            L_0x00b4:
                com.sumsub.sns.core.data.adapter.network.c<S, E> r10 = r9.f33602b
                com.sumsub.sns.core.common.t0 r10 = r10.f33600c
                java.lang.Integer r11 = r0.l()
                java.lang.String r11 = java.lang.String.valueOf(r11)
                java.lang.CharSequence r10 = r10.a(r11)
                if (r10 == 0) goto L_0x00cd
                java.lang.String r11 = r10.toString()
                goto L_0x00d1
            L_0x00cd:
                java.lang.String r11 = r0.j()
            L_0x00d1:
                r2 = r11
                com.sumsub.sns.core.data.model.SNSException$Api r10 = new com.sumsub.sns.core.data.model.SNSException$Api
                java.lang.Integer r3 = r0.f()
                java.lang.String r4 = r0.h()
                java.lang.Integer r5 = r0.l()
                java.lang.String r6 = r0.n()
                r1 = r10
                r1.<init>(r2, r3, r4, r5, r6)
                goto L_0x00f3
            L_0x00e9:
                com.sumsub.sns.core.data.model.SNSException$Unknown r10 = new com.sumsub.sns.core.data.model.SNSException$Unknown
                java.lang.Exception r11 = new java.lang.Exception
                r11.<init>()
                r10.<init>(r11)
            L_0x00f3:
                retrofit2.d<S> r11 = r9.f33601a
                com.sumsub.sns.core.data.adapter.network.c<S, E> r0 = r9.f33602b
                r11.onFailure(r0, r10)
            L_0x00fa:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.adapter.network.c.a.onResponse(retrofit2.b, retrofit2.u):void");
        }
    }

    public c(@NotNull b<S> bVar, @NotNull f<ResponseBody, E> fVar, @NotNull t0 t0Var) {
        this.f33598a = bVar;
        this.f33599b = fVar;
        this.f33600c = t0Var;
    }

    public void cancel() {
        this.f33598a.cancel();
    }

    public void enqueue(@NotNull d<S> dVar) {
        this.f33598a.enqueue(new a(dVar, this));
    }

    @NotNull
    public u<S> execute() {
        throw new UnsupportedOperationException("ApiResponseCall doesn't support execute");
    }

    public boolean isCanceled() {
        return this.f33598a.isCanceled();
    }

    public boolean isExecuted() {
        return this.f33598a.isExecuted();
    }

    @NotNull
    public Request request() {
        return this.f33598a.request();
    }

    @NotNull
    /* renamed from: a */
    public c<S, E> clone() {
        return new c<>(this.f33598a.clone(), this.f33599b, this.f33600c);
    }
}
