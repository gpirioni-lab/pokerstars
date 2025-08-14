package com.sumsub.sns.core.common;

import android.util.Log;
import com.sumsub.log.cacher.e;
import com.sumsub.log.logger.Logger;
import com.sumsub.sns.core.data.model.LogParams;
import com.sumsub.sns.core.data.model.LogType;
import com.sumsub.sns.core.data.model.SNSException;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ln.c1;
import ln.i;
import ln.m0;
import ln.n0;
import ln.o0;
import ln.q1;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001f2\u00020\u0001:\u0002\n\fB/\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u0015\u001a\u00020\u0004\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ*\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J*\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\"\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\"\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\"\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\"\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\"\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016R\"\u0010\u0015\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0012\u001a\u0004\b\u000f\u0010\u0013\"\u0004\b\n\u0010\u0014R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017¨\u0006 "}, d2 = {"Lcom/sumsub/sns/core/common/v;", "Lcom/sumsub/log/logger/Logger;", "", "severity", "", "tag", "message", "", "throwable", "", "a", "Lcom/sumsub/sns/core/data/model/LogParams;", "b", "e", "w", "d", "i", "v", "Ljava/lang/String;", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "applicantId", "Lcom/sumsub/log/cacher/e;", "Lcom/sumsub/log/cacher/e;", "sink", "Lcom/sumsub/sns/core/data/source/log/a;", "logRepository", "Ljava/io/File;", "cacheDir", "<init>", "(Lcom/sumsub/sns/core/data/source/log/a;Ljava/lang/String;Ljava/io/File;Lcom/sumsub/log/cacher/e;)V", "c", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class v implements Logger {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f33529c = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final m0 f33530e = n0.a(q1.b(Executors.newSingleThreadExecutor()));
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private String f33531a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final e<LogParams> f33532b;

    @Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/sumsub/sns/core/common/v$a;", "", "", "CLIENT_ERROR_LOWER", "I", "CLIENT_ERROR_UPPER", "Lln/m0;", "LogSendScope", "Lln/m0;", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ#\u0010\t\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u000eJ\u001b\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0003H@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/core/common/v$b;", "Lcom/sumsub/log/cacher/a;", "Lcom/sumsub/sns/core/data/model/LogParams;", "Ljava/io/InputStream;", "inputStream", "b", "(Ljava/io/InputStream;Lkotlin/coroutines/d;)Ljava/lang/Object;", "value", "", "a", "(Lcom/sumsub/sns/core/data/model/LogParams;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Ljava/io/OutputStream;", "outputStream", "", "(Lcom/sumsub/sns/core/data/model/LogParams;Ljava/io/OutputStream;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/log/a;", "Lcom/sumsub/sns/core/data/source/log/a;", "logRepository", "Lzn/a;", "Lzn/a;", "json", "<init>", "(Lcom/sumsub/sns/core/data/source/log/a;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    private static final class b implements com.sumsub.log.cacher.a<LogParams> {
        /* access modifiers changed from: private */
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final com.sumsub.sns.core.data.source.log.a f33533a;
        /* access modifiers changed from: private */
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public final zn.a f33534b = u.a();

        @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @f(c = "com.sumsub.sns.core.common.KibanaLogger$KibanaSink$prepareForCache$2", f = "KibanaLogger.kt", l = {}, m = "invokeSuspend")
        static final class a extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f33535a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ OutputStream f33536b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ b f33537c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ LogParams f33538d;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(OutputStream outputStream, b bVar, LogParams logParams, kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
                this.f33536b = outputStream;
                this.f33537c = bVar;
                this.f33538d = logParams;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
                return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new a(this.f33536b, this.f33537c, this.f33538d, dVar);
            }

            /* JADX WARNING: Code restructure failed: missing block: B:10:0x0039, code lost:
                r1 = move-exception;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:11:0x003a, code lost:
                al.c.a(r6, r0);
             */
            /* JADX WARNING: Code restructure failed: missing block: B:12:0x003d, code lost:
                throw r1;
             */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Object unused = vk.d.f()
                    int r0 = r5.f33535a
                    if (r0 != 0) goto L_0x003e
                    sk.u.b(r6)
                    java.io.OutputStreamWriter r6 = new java.io.OutputStreamWriter
                    java.io.OutputStream r0 = r5.f33536b
                    r6.<init>(r0)
                    com.sumsub.sns.core.common.v$b r0 = r5.f33537c
                    com.sumsub.sns.core.data.model.LogParams r1 = r5.f33538d
                    r2 = 0
                    zn.a r0 = r0.f33534b     // Catch:{ all -> 0x0037 }
                    bo.d r3 = r0.a()     // Catch:{ all -> 0x0037 }
                    java.lang.Class<com.sumsub.sns.core.data.model.LogParams> r4 = com.sumsub.sns.core.data.model.LogParams.class
                    kotlin.reflect.p r4 = kotlin.jvm.internal.n0.n(r4)     // Catch:{ all -> 0x0037 }
                    wn.c r3 = wn.n.c(r3, r4)     // Catch:{ all -> 0x0037 }
                    java.lang.String r0 = r0.c(r3, r1)     // Catch:{ all -> 0x0037 }
                    r6.write(r0)     // Catch:{ all -> 0x0037 }
                    kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0037 }
                    al.c.a(r6, r2)
                    kotlin.Unit r6 = kotlin.Unit.f39065a
                    return r6
                L_0x0037:
                    r0 = move-exception
                    throw r0     // Catch:{ all -> 0x0039 }
                L_0x0039:
                    r1 = move-exception
                    al.c.a(r6, r0)
                    throw r1
                L_0x003e:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r0)
                    throw r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.common.v.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        @f(c = "com.sumsub.sns.core.common.KibanaLogger$KibanaSink", f = "KibanaLogger.kt", l = {134, 134}, m = "resendFromCache")
        /* renamed from: com.sumsub.sns.core.common.v$b$b  reason: collision with other inner class name */
        static final class C0539b extends kotlin.coroutines.jvm.internal.d {

            /* renamed from: a  reason: collision with root package name */
            Object f33539a;

            /* renamed from: b  reason: collision with root package name */
            /* synthetic */ Object f33540b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ b f33541c;

            /* renamed from: d  reason: collision with root package name */
            int f33542d;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0539b(b bVar, kotlin.coroutines.d<? super C0539b> dVar) {
                super(dVar);
                this.f33541c = bVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                this.f33540b = obj;
                this.f33542d |= Integer.MIN_VALUE;
                return this.f33541c.a((InputStream) null, (kotlin.coroutines.d<? super Boolean>) this);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "Lcom/sumsub/sns/core/data/model/LogParams;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @f(c = "com.sumsub.sns.core.common.KibanaLogger$KibanaSink$restoreParams$2", f = "KibanaLogger.kt", l = {}, m = "invokeSuspend")
        static final class c extends l implements Function2<m0, kotlin.coroutines.d<? super LogParams>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f33543a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ InputStream f33544b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ b f33545c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c(InputStream inputStream, b bVar, kotlin.coroutines.d<? super c> dVar) {
                super(2, dVar);
                this.f33544b = inputStream;
                this.f33545c = bVar;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super LogParams> dVar) {
                return ((c) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new c(this.f33544b, this.f33545c, dVar);
            }

            /* JADX WARNING: Code restructure failed: missing block: B:14:0x0043, code lost:
                r1 = move-exception;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:15:0x0044, code lost:
                al.c.a(r6, r0);
             */
            /* JADX WARNING: Code restructure failed: missing block: B:16:0x0047, code lost:
                throw r1;
             */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Object unused = vk.d.f()
                    int r0 = r5.f33543a
                    if (r0 != 0) goto L_0x0048
                    sk.u.b(r6)
                    java.io.InputStreamReader r6 = new java.io.InputStreamReader
                    java.io.InputStream r0 = r5.f33544b
                    r6.<init>(r0)
                    com.sumsub.sns.core.common.v$b r0 = r5.f33545c
                    r1 = 0
                    zn.a r0 = r0.f33534b     // Catch:{ Exception -> 0x0033 }
                    java.lang.String r2 = al.m.f(r6)     // Catch:{ Exception -> 0x0033 }
                    bo.d r3 = r0.a()     // Catch:{ Exception -> 0x0033 }
                    java.lang.Class<com.sumsub.sns.core.data.model.LogParams> r4 = com.sumsub.sns.core.data.model.LogParams.class
                    kotlin.reflect.p r4 = kotlin.jvm.internal.n0.n(r4)     // Catch:{ Exception -> 0x0033 }
                    wn.c r3 = wn.n.c(r3, r4)     // Catch:{ Exception -> 0x0033 }
                    java.lang.Object r0 = r0.b(r3, r2)     // Catch:{ Exception -> 0x0033 }
                    com.sumsub.sns.core.data.model.LogParams r0 = (com.sumsub.sns.core.data.model.LogParams) r0     // Catch:{ Exception -> 0x0033 }
                    goto L_0x003e
                L_0x0031:
                    r0 = move-exception
                    goto L_0x0042
                L_0x0033:
                    r0 = move-exception
                    com.sumsub.log.a r2 = com.sumsub.log.a.f32454a     // Catch:{ all -> 0x0031 }
                    java.lang.String r3 = "KibanaLogger"
                    java.lang.String r4 = "Can't restore params"
                    r2.e(r3, r4, r0)     // Catch:{ all -> 0x0031 }
                    r0 = r1
                L_0x003e:
                    al.c.a(r6, r1)
                    return r0
                L_0x0042:
                    throw r0     // Catch:{ all -> 0x0043 }
                L_0x0043:
                    r1 = move-exception
                    al.c.a(r6, r0)
                    throw r1
                L_0x0048:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r0)
                    throw r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.common.v.b.c.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @f(c = "com.sumsub.sns.core.common.KibanaLogger$KibanaSink$send$2", f = "KibanaLogger.kt", l = {98}, m = "invokeSuspend")
        static final class d extends l implements Function2<m0, kotlin.coroutines.d<? super Boolean>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f33546a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ b f33547b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ LogParams f33548c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            d(b bVar, LogParams logParams, kotlin.coroutines.d<? super d> dVar) {
                super(2, dVar);
                this.f33547b = bVar;
                this.f33548c = logParams;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Boolean> dVar) {
                return ((d) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new d(this.f33547b, this.f33548c, dVar);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                int i10;
                int i11;
                Object f10 = d.f();
                int i12 = this.f33546a;
                boolean z10 = false;
                if (i12 == 0) {
                    u.b(obj);
                    com.sumsub.sns.core.data.source.log.a b10 = this.f33547b.f33533a;
                    LogType logType = LogType.Warn;
                    LogParams logParams = this.f33548c;
                    this.f33546a = 1;
                    if (b10.a(logType, logParams, this) == f10) {
                        return f10;
                    }
                } else if (i12 == 1) {
                    try {
                        u.b(obj);
                    } catch (SNSException.Api e10) {
                        Integer code = e10.getCode();
                        if (code != null) {
                            i10 = code.intValue();
                        } else {
                            i10 = 0;
                        }
                        if (i10 >= 400) {
                            Integer code2 = e10.getCode();
                            if (code2 != null) {
                                i11 = code2.intValue();
                            } else {
                                i11 = 0;
                            }
                            if (i11 <= 499) {
                                wg.a.c(com.sumsub.log.a.f32454a, "KibanaLogger", "Unauthorized, drop packet", (Throwable) null, 4, (Object) null);
                            }
                        }
                        com.sumsub.log.a.f32454a.e("KibanaLogger", "Failed to send logs", e10);
                    } catch (Exception e11) {
                        com.sumsub.log.a.f32454a.e("KibanaLogger", "Failed to send logs", e11);
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = true;
                return kotlin.coroutines.jvm.internal.b.a(z10);
            }
        }

        public b(@NotNull com.sumsub.sns.core.data.source.log.a aVar) {
            this.f33533a = aVar;
        }

        private final Object b(InputStream inputStream, kotlin.coroutines.d<? super LogParams> dVar) {
            return i.g(c1.b(), new c(inputStream, this, (kotlin.coroutines.d<? super c>) null), dVar);
        }

        public Object a(@NotNull LogParams logParams, @NotNull kotlin.coroutines.d<? super Boolean> dVar) {
            return i.g(c1.b(), new d(this, logParams, (kotlin.coroutines.d<? super d>) null), dVar);
        }

        public Object a(@NotNull LogParams logParams, @NotNull OutputStream outputStream, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
            Object g10 = i.g(c1.b(), new a(outputStream, this, logParams, (kotlin.coroutines.d<? super a>) null), dVar);
            return g10 == d.f() ? g10 : Unit.f39065a;
        }

        /* JADX WARNING: Removed duplicated region for block: B:14:0x003c  */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x004f  */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x0062  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Object a(@org.jetbrains.annotations.NotNull java.io.InputStream r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super java.lang.Boolean> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof com.sumsub.sns.core.common.v.b.C0539b
                if (r0 == 0) goto L_0x0013
                r0 = r7
                com.sumsub.sns.core.common.v$b$b r0 = (com.sumsub.sns.core.common.v.b.C0539b) r0
                int r1 = r0.f33542d
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.f33542d = r1
                goto L_0x0018
            L_0x0013:
                com.sumsub.sns.core.common.v$b$b r0 = new com.sumsub.sns.core.common.v$b$b
                r0.<init>(r5, r7)
            L_0x0018:
                java.lang.Object r7 = r0.f33540b
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.f33542d
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L_0x003c
                if (r2 == r4) goto L_0x0034
                if (r2 != r3) goto L_0x002c
                sk.u.b(r7)
                goto L_0x005b
            L_0x002c:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L_0x0034:
                java.lang.Object r6 = r0.f33539a
                com.sumsub.sns.core.common.v$b r6 = (com.sumsub.sns.core.common.v.b) r6
                sk.u.b(r7)
                goto L_0x004b
            L_0x003c:
                sk.u.b(r7)
                r0.f33539a = r5
                r0.f33542d = r4
                java.lang.Object r7 = r5.b(r6, r0)
                if (r7 != r1) goto L_0x004a
                return r1
            L_0x004a:
                r6 = r5
            L_0x004b:
                com.sumsub.sns.core.data.model.LogParams r7 = (com.sumsub.sns.core.data.model.LogParams) r7
                if (r7 == 0) goto L_0x0062
                r2 = 0
                r0.f33539a = r2
                r0.f33542d = r3
                java.lang.Object r7 = r6.a((com.sumsub.sns.core.data.model.LogParams) r7, (kotlin.coroutines.d<? super java.lang.Boolean>) r0)
                if (r7 != r1) goto L_0x005b
                return r1
            L_0x005b:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r6 = r7.booleanValue()
                goto L_0x0063
            L_0x0062:
                r6 = 0
            L_0x0063:
                java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.b.a(r6)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.common.v.b.a(java.io.InputStream, kotlin.coroutines.d):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.core.common.KibanaLogger$log$1", f = "KibanaLogger.kt", l = {67}, m = "invokeSuspend")
    static final class c extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33549a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ v f33550b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f33551c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f33552d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f33553e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Throwable f33554f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(v vVar, int i10, String str, String str2, Throwable th2, d<? super c> dVar) {
            super(2, dVar);
            this.f33550b = vVar;
            this.f33551c = i10;
            this.f33552d = str;
            this.f33553e = str2;
            this.f33554f = th2;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((c) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new c(this.f33550b, this.f33551c, this.f33552d, this.f33553e, this.f33554f, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f33549a;
            if (i10 == 0) {
                u.b(obj);
                e a10 = this.f33550b.f33532b;
                LogParams a11 = this.f33550b.b(this.f33551c, this.f33552d, this.f33553e, this.f33554f);
                this.f33549a = 1;
                if (a10.a(a11, this) == f10) {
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

    public v(@NotNull com.sumsub.sns.core.data.source.log.a aVar, @NotNull String str, @NotNull File file, @NotNull e<LogParams> eVar) {
        this.f33531a = str;
        this.f33532b = eVar;
    }

    /* access modifiers changed from: private */
    public final LogParams b(int i10, String str, String str2, Throwable th2) {
        String str3;
        String str4 = this.f33531a;
        String str5 = com.sumsub.log.b.a().get(Integer.valueOf(i10)) + '/' + str2;
        if (th2 == null || (str3 = Log.getStackTraceString(th2)) == null) {
            str3 = "";
        }
        return new LogParams((String) null, str, (String) null, "KibanaLogger.kt", str4, str5, (String) null, str3, 65, (DefaultConstructorMarker) null);
    }

    public void d(@NotNull String str, @NotNull String str2, Throwable th2) {
        a(3, str, str2, th2);
    }

    public void e(@NotNull String str, @NotNull String str2, Throwable th2) {
        a(6, str, str2, th2);
    }

    public void i(@NotNull String str, @NotNull String str2, Throwable th2) {
        a(4, str, str2, th2);
    }

    public void v(@NotNull String str, @NotNull String str2, Throwable th2) {
        a(2, str, str2, th2);
    }

    public void w(@NotNull String str, @NotNull String str2, Throwable th2) {
        a(5, str, str2, th2);
    }

    public final void a(@NotNull String str) {
        this.f33531a = str;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ v(com.sumsub.sns.core.data.source.log.a r1, java.lang.String r2, java.io.File r3, com.sumsub.log.cacher.e r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
        /*
            r0 = this;
            r5 = r5 & 8
            if (r5 == 0) goto L_0x0018
            com.sumsub.log.cacher.e r4 = new com.sumsub.log.cacher.e
            com.sumsub.sns.core.common.v$b r5 = new com.sumsub.sns.core.common.v$b
            r5.<init>(r1)
            r4.<init>(r5, r3)
            java.lang.String r5 = "_KibanaLogger"
            r4.a((java.lang.String) r5)
            com.sumsub.log.cacher.d r5 = com.sumsub.log.cacher.d.f32462a
            r5.a(r4)
        L_0x0018:
            r0.<init>(r1, r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.common.v.<init>(com.sumsub.sns.core.data.source.log.a, java.lang.String, java.io.File, com.sumsub.log.cacher.e, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    private final void a(int i10, String str, String str2, Throwable th2) {
        y1 unused = k.d(f33530e, (CoroutineContext) null, (o0) null, new c(this, i10, str, str2, th2, (d<? super c>) null), 3, (Object) null);
    }
}
