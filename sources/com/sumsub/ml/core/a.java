package com.sumsub.ml.core;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00032\u00020\u0001:\u0003\u0003\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0003\u001a\u00020\u0002H&\u0001\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/sumsub/ml/core/a;", "", "Ljava/nio/ByteBuffer;", "a", "<init>", "()V", "b", "c", "Lcom/sumsub/ml/core/a$a;", "Lcom/sumsub/ml/core/a$c;", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public abstract class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b f32523a = new b((DefaultConstructorMarker) null);

    @Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0011\u001a\u00020\f\u0012\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003R\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/sumsub/ml/core/a$a;", "Lcom/sumsub/ml/core/a;", "Ljava/nio/ByteBuffer;", "a", "", "toString", "", "hashCode", "", "other", "", "equals", "Landroid/content/Context;", "c", "Landroid/content/Context;", "d", "()Landroid/content/Context;", "context", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "path", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.ml.core.a$a  reason: collision with other inner class name */
    public static final class C0503a extends a {
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final Context f32524c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final String f32525d;

        public C0503a(@NotNull Context context, @NotNull String str) {
            super((DefaultConstructorMarker) null);
            this.f32524c = context;
            this.f32525d = str;
        }

        @NotNull
        public ByteBuffer a() {
            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
            wg.a.a(aVar, "MlModel", "Loading MlModel " + this.f32525d + " from assets", (Throwable) null, 4, (Object) null);
            AssetFileDescriptor openFd = this.f32524c.getAssets().openFd(this.f32525d);
            return new FileInputStream(openFd.getFileDescriptor()).getChannel().map(FileChannel.MapMode.READ_ONLY, openFd.getStartOffset(), openFd.getDeclaredLength());
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0503a)) {
                return false;
            }
            C0503a aVar = (C0503a) obj;
            return Intrinsics.a(this.f32524c, aVar.f32524c) && Intrinsics.a(this.f32525d, aVar.f32525d);
        }

        public int hashCode() {
            return (this.f32524c.hashCode() * 31) + this.f32525d.hashCode();
        }

        @NotNull
        public String toString() {
            return "Assets(context=" + this.f32524c + ", path=" + this.f32525d + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/sumsub/ml/core/a$b;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0011\u001a\u00020\f\u0012\u0006\u0010\u0017\u001a\u00020\u0012\u0012\u0006\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003R\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/sumsub/ml/core/a$c;", "Lcom/sumsub/ml/core/a;", "Ljava/nio/ByteBuffer;", "a", "", "toString", "", "hashCode", "", "other", "", "equals", "Landroid/content/Context;", "c", "Landroid/content/Context;", "e", "()Landroid/content/Context;", "context", "Lokhttp3/OkHttpClient;", "d", "Lokhttp3/OkHttpClient;", "f", "()Lokhttp3/OkHttpClient;", "okHttpClient", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "url", "<init>", "(Landroid/content/Context;Lokhttp3/OkHttpClient;Ljava/lang/String;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends a {
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final Context f32526c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final OkHttpClient f32527d;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private final String f32528e;

        public c(@NotNull Context context, @NotNull OkHttpClient okHttpClient, @NotNull String str) {
            super((DefaultConstructorMarker) null);
            this.f32526c = context;
            this.f32527d = okHttpClient;
            this.f32528e = str;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:20:0x009b, code lost:
            r1 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x009c, code lost:
            al.c.a(r7, r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x009f, code lost:
            throw r1;
         */
        @org.jetbrains.annotations.NotNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.nio.ByteBuffer a() {
            /*
                r9 = this;
                com.sumsub.log.a r6 = com.sumsub.log.a.f32454a
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "Loading model "
                r0.append(r1)
                java.lang.String r1 = r9.f32528e
                r0.append(r1)
                java.lang.String r2 = r0.toString()
                java.lang.String r1 = "MlModel"
                r3 = 0
                r4 = 4
                r5 = 0
                r0 = r6
                wg.a.a(r0, r1, r2, r3, r4, r5)
                okhttp3.Request$Builder r0 = new okhttp3.Request$Builder
                r0.<init>()
                java.lang.String r1 = r9.f32528e
                okhttp3.Request$Builder r0 = r0.url((java.lang.String) r1)
                com.sumsub.ml.badphotos.b$a r1 = com.sumsub.ml.badphotos.b.f32510i
                com.sumsub.ml.badphotos.b r1 = r1.a()
                boolean r1 = r1.i()
                if (r1 != 0) goto L_0x003b
                okhttp3.CacheControl r1 = okhttp3.CacheControl.FORCE_NETWORK
                okhttp3.Request$Builder r0 = r0.cacheControl(r1)
            L_0x003b:
                okhttp3.Request r0 = r0.build()
                okhttp3.OkHttpClient r1 = r9.f32527d
                okhttp3.Call r0 = r1.newCall(r0)
                okhttp3.Response r7 = com.google.firebase.perf.network.FirebasePerfOkHttpClient.execute(r0)
                r8 = 0
                boolean r0 = r7.isSuccessful()     // Catch:{ all -> 0x0099 }
                if (r0 == 0) goto L_0x0082
                okhttp3.Response r0 = r7.cacheResponse()     // Catch:{ all -> 0x0099 }
                if (r0 == 0) goto L_0x0062
                java.lang.String r1 = "MlModel"
                java.lang.String r2 = "Got MlModel from cache"
                r3 = 0
                r4 = 4
                r5 = 0
                r0 = r6
                wg.a.a(r0, r1, r2, r3, r4, r5)     // Catch:{ all -> 0x0099 }
                goto L_0x006d
            L_0x0062:
                java.lang.String r1 = "MlModel"
                java.lang.String r2 = "Got MlModel from the server"
                r3 = 0
                r4 = 4
                r5 = 0
                r0 = r6
                wg.a.a(r0, r1, r2, r3, r4, r5)     // Catch:{ all -> 0x0099 }
            L_0x006d:
                okhttp3.ResponseBody r0 = r7.body()     // Catch:{ all -> 0x0099 }
                byte[] r0 = r0.bytes()     // Catch:{ all -> 0x0099 }
                int r1 = r0.length     // Catch:{ all -> 0x0099 }
                java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocateDirect(r1)     // Catch:{ all -> 0x0099 }
                java.nio.ByteBuffer r0 = r1.put(r0)     // Catch:{ all -> 0x0099 }
                al.c.a(r7, r8)
                return r0
            L_0x0082:
                java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x0099 }
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0099 }
                r1.<init>()     // Catch:{ all -> 0x0099 }
                java.lang.String r2 = "Unexpected code "
                r1.append(r2)     // Catch:{ all -> 0x0099 }
                r1.append(r7)     // Catch:{ all -> 0x0099 }
                java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0099 }
                r0.<init>(r1)     // Catch:{ all -> 0x0099 }
                throw r0     // Catch:{ all -> 0x0099 }
            L_0x0099:
                r0 = move-exception
                throw r0     // Catch:{ all -> 0x009b }
            L_0x009b:
                r1 = move-exception
                al.c.a(r7, r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.ml.core.a.c.a():java.nio.ByteBuffer");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.a(this.f32526c, cVar.f32526c) && Intrinsics.a(this.f32527d, cVar.f32527d) && Intrinsics.a(this.f32528e, cVar.f32528e);
        }

        public int hashCode() {
            return (((this.f32526c.hashCode() * 31) + this.f32527d.hashCode()) * 31) + this.f32528e.hashCode();
        }

        @NotNull
        public String toString() {
            return "Remote(context=" + this.f32526c + ", okHttpClient=" + this.f32527d + ", url=" + this.f32528e + ')';
        }
    }

    private a() {
    }

    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract ByteBuffer a();
}
