package com.sumsub.log.cacher;

import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ln.c1;
import ln.i;
import ln.m0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \u001a*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u0005B\u001d\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0010\u0017\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u0005\u001a\u00020\u0004H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0005\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\tR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000bR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\"\u0010\u0016\u001a\u00020\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0005\u0010\u0014\"\u0004\b\u0005\u0010\u0015\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, d2 = {"Lcom/sumsub/log/cacher/e;", "T", "Lcom/sumsub/log/cacher/b;", "Lcom/sumsub/log/cacher/c;", "", "a", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "value", "", "(Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/log/cacher/a;", "Lcom/sumsub/log/cacher/a;", "sink", "Ljava/io/File;", "b", "Ljava/io/File;", "cacheDir", "", "c", "Ljava/lang/String;", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "tagSuffix", "rootCacheDir", "<init>", "(Lcom/sumsub/log/cacher/a;Ljava/io/File;)V", "d", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class e<T> implements b, c<T> {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f32469d = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final a<T> f32470a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public File f32471b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private String f32472c = "";

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/sumsub/log/cacher/e$a;", "", "", "LOGTAG", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H@"}, d2 = {"T", "Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.log.cacher.SinkWrapper$processDir$2", f = "SinkCache.kt", l = {66}, m = "invokeSuspend")
    static final class b extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f32473a;

        /* renamed from: b  reason: collision with root package name */
        Object f32474b;

        /* renamed from: c  reason: collision with root package name */
        Object f32475c;

        /* renamed from: d  reason: collision with root package name */
        Object f32476d;

        /* renamed from: e  reason: collision with root package name */
        Object f32477e;

        /* renamed from: f  reason: collision with root package name */
        int f32478f;

        /* renamed from: g  reason: collision with root package name */
        int f32479g;

        /* renamed from: h  reason: collision with root package name */
        int f32480h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ e<T> f32481i;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(e<T> eVar, d<? super b> dVar) {
            super(2, dVar);
            this.f32481i = eVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((b) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new b(this.f32481i, dVar);
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v33, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v15, resolved type: java.io.File} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v34, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v13, resolved type: java.io.File[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v35, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v10, resolved type: com.sumsub.log.cacher.e<T>} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v37, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v13, resolved type: kotlin.jvm.internal.k0} */
        /* JADX WARNING: type inference failed for: r3v0 */
        /* JADX WARNING: type inference failed for: r3v3 */
        /* JADX WARNING: type inference failed for: r3v8, types: [kotlin.jvm.internal.DefaultConstructorMarker, java.util.Random] */
        /* JADX WARNING: Can't wrap try/catch for region: R(8:34|35|36|37|39|40|(1:42)|43) */
        /* JADX WARNING: Code restructure failed: missing block: B:59:0x021b, code lost:
            r0 = e;
         */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x010b A[SYNTHETIC, Splitter:B:34:0x010b] */
        /* JADX WARNING: Removed duplicated region for block: B:53:0x0199 A[SYNTHETIC, Splitter:B:53:0x0199] */
        /* JADX WARNING: Removed duplicated region for block: B:55:0x01d3 A[Catch:{ Exception -> 0x020f }] */
        /* JADX WARNING: Removed duplicated region for block: B:63:0x0254 A[Catch:{ all -> 0x02d1 }] */
        /* JADX WARNING: Removed duplicated region for block: B:64:0x0256 A[Catch:{ all -> 0x02d1 }] */
        /* JADX WARNING: Removed duplicated region for block: B:66:0x0259 A[Catch:{ all -> 0x02d1 }] */
        /* JADX WARNING: Removed duplicated region for block: B:67:0x025a A[Catch:{ all -> 0x02d1 }] */
        /* JADX WARNING: Removed duplicated region for block: B:69:0x025d A[Catch:{ all -> 0x02d1 }] */
        /* JADX WARNING: Removed duplicated region for block: B:72:0x027d A[Catch:{ all -> 0x02d1 }] */
        /* JADX WARNING: Removed duplicated region for block: B:75:0x0282 A[Catch:{ all -> 0x02d1 }] */
        /* JADX WARNING: Removed duplicated region for block: B:80:0x02ac  */
        /* JADX WARNING: Removed duplicated region for block: B:88:0x02d9  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r29) {
            /*
                r28 = this;
                r1 = r28
                java.lang.Object r2 = vk.d.f()
                int r0 = r1.f32480h
                r3 = 0
                r5 = 1
                java.lang.String r6 = "SinkWrapper"
                if (r0 == 0) goto L_0x0043
                if (r0 != r5) goto L_0x003b
                int r7 = r1.f32479g
                int r8 = r1.f32478f
                java.lang.Object r0 = r1.f32477e
                r9 = r0
                java.io.File r9 = (java.io.File) r9
                java.lang.Object r0 = r1.f32476d
                r10 = r0
                java.io.File[] r10 = (java.io.File[]) r10
                java.lang.Object r0 = r1.f32475c
                r11 = r0
                com.sumsub.log.cacher.e r11 = (com.sumsub.log.cacher.e) r11
                java.lang.Object r0 = r1.f32474b
                r12 = r0
                java.io.File r12 = (java.io.File) r12
                java.lang.Object r0 = r1.f32473a
                r13 = r0
                kotlin.jvm.internal.k0 r13 = (kotlin.jvm.internal.k0) r13
                sk.u.b(r29)     // Catch:{ Exception -> 0x0036 }
                r0 = r29
                r3 = r12
                r12 = r1
                goto L_0x018f
            L_0x0036:
                r0 = move-exception
                r3 = r12
                r12 = r1
                goto L_0x0210
            L_0x003b:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r2)
                throw r0
            L_0x0043:
                sk.u.b(r29)
                kotlin.jvm.internal.k0 r13 = new kotlin.jvm.internal.k0
                r13.<init>()
                com.sumsub.log.cacher.e<T> r0 = r1.f32481i     // Catch:{ all -> 0x02d3 }
                java.io.File r0 = r0.f32471b     // Catch:{ all -> 0x02d3 }
                if (r0 == 0) goto L_0x0283
                com.sumsub.log.cacher.e<T> r7 = r1.f32481i     // Catch:{ all -> 0x02d3 }
                boolean r8 = r0.isDirectory()     // Catch:{ all -> 0x02d3 }
                if (r8 != 0) goto L_0x00bc
                com.sumsub.log.a r2 = com.sumsub.log.a.f32454a     // Catch:{ all -> 0x02d3 }
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x02d3 }
                r3.<init>()     // Catch:{ all -> 0x02d3 }
                r3.append(r6)     // Catch:{ all -> 0x02d3 }
                java.lang.String r4 = r7.a()     // Catch:{ all -> 0x02d3 }
                r3.append(r4)     // Catch:{ all -> 0x02d3 }
                java.lang.String r15 = r3.toString()     // Catch:{ all -> 0x02d3 }
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x02d3 }
                r3.<init>()     // Catch:{ all -> 0x02d3 }
                java.lang.String r4 = "Cache directory "
                r3.append(r4)     // Catch:{ all -> 0x02d3 }
                java.lang.String r0 = r0.getAbsolutePath()     // Catch:{ all -> 0x02d3 }
                r3.append(r0)     // Catch:{ all -> 0x02d3 }
                java.lang.String r0 = " is not a directory"
                r3.append(r0)     // Catch:{ all -> 0x02d3 }
                java.lang.String r16 = r3.toString()     // Catch:{ all -> 0x02d3 }
                r17 = 0
                r18 = 4
                r19 = 0
                r14 = r2
                wg.a.b(r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x02d3 }
                kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x02d3 }
                int r3 = r13.f39146a
                if (r3 <= 0) goto L_0x00bb
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                r3.append(r6)
                com.sumsub.log.cacher.e<T> r4 = r1.f32481i
                java.lang.String r4 = r4.a()
                r3.append(r4)
                java.lang.String r15 = r3.toString()
                r17 = 0
                r18 = 4
                r19 = 0
                java.lang.String r16 = "Done processing cache"
                r14 = r2
                wg.a.c(r14, r15, r16, r17, r18, r19)
            L_0x00bb:
                return r0
            L_0x00bc:
                java.io.File[] r8 = r0.listFiles()     // Catch:{ all -> 0x02d3 }
                if (r8 == 0) goto L_0x00c4
                int r9 = r8.length     // Catch:{ all -> 0x02d3 }
                goto L_0x00c5
            L_0x00c4:
                r9 = 0
            L_0x00c5:
                r13.f39146a = r9     // Catch:{ all -> 0x02d3 }
                if (r9 <= 0) goto L_0x00ff
                com.sumsub.log.a r14 = com.sumsub.log.a.f32454a     // Catch:{ all -> 0x02d3 }
                java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x02d3 }
                r9.<init>()     // Catch:{ all -> 0x02d3 }
                r9.append(r6)     // Catch:{ all -> 0x02d3 }
                java.lang.String r10 = r7.a()     // Catch:{ all -> 0x02d3 }
                r9.append(r10)     // Catch:{ all -> 0x02d3 }
                java.lang.String r15 = r9.toString()     // Catch:{ all -> 0x02d3 }
                java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x02d3 }
                r9.<init>()     // Catch:{ all -> 0x02d3 }
                java.lang.String r10 = "Processing cache ("
                r9.append(r10)     // Catch:{ all -> 0x02d3 }
                int r10 = r13.f39146a     // Catch:{ all -> 0x02d3 }
                r9.append(r10)     // Catch:{ all -> 0x02d3 }
                java.lang.String r10 = " files) ... "
                r9.append(r10)     // Catch:{ all -> 0x02d3 }
                java.lang.String r16 = r9.toString()     // Catch:{ all -> 0x02d3 }
                r17 = 0
                r18 = 4
                r19 = 0
                wg.a.c(r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x02d3 }
            L_0x00ff:
                if (r8 == 0) goto L_0x027f
                int r9 = r8.length     // Catch:{ all -> 0x02d3 }
                r12 = r1
                r10 = r9
                r11 = 0
                r9 = r8
                r8 = r7
                r7 = r2
                r2 = r0
            L_0x0109:
                if (r11 >= r10) goto L_0x027d
                r14 = r9[r11]     // Catch:{ all -> 0x02d1 }
                com.sumsub.log.utils.a r0 = new com.sumsub.log.utils.a     // Catch:{ Exception -> 0x021b }
                r15 = 2
                r0.<init>(r14, r3, r15, r3)     // Catch:{ Exception -> 0x021b }
                byte[] r0 = r0.b()     // Catch:{ Exception -> 0x021b }
                if (r0 != 0) goto L_0x0165
                com.sumsub.log.a r0 = com.sumsub.log.a.f32454a     // Catch:{ Exception -> 0x021b }
                java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x021b }
                r15.<init>()     // Catch:{ Exception -> 0x021b }
                r15.append(r6)     // Catch:{ Exception -> 0x021b }
                java.lang.String r3 = r8.a()     // Catch:{ Exception -> 0x021b }
                r15.append(r3)     // Catch:{ Exception -> 0x021b }
                java.lang.String r16 = r15.toString()     // Catch:{ Exception -> 0x021b }
                java.lang.String r17 = "Can't restore cache value"
                r18 = 0
                r19 = 4
                r20 = 0
                r15 = r0
                com.sumsub.log.b.c(r15, r16, r17, r18, r19, r20)     // Catch:{ Exception -> 0x021b }
                r14.delete()     // Catch:{ Exception -> 0x021b }
                kotlin.Unit r2 = kotlin.Unit.f39065a     // Catch:{ Exception -> 0x021b }
                int r3 = r13.f39146a
                if (r3 <= 0) goto L_0x0164
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                r3.append(r6)
                com.sumsub.log.cacher.e<T> r4 = r12.f32481i
                java.lang.String r4 = r4.a()
                r3.append(r4)
                java.lang.String r16 = r3.toString()
                r18 = 0
                r19 = 4
                r20 = 0
                java.lang.String r17 = "Done processing cache"
                r15 = r0
                wg.a.c(r15, r16, r17, r18, r19, r20)
            L_0x0164:
                return r2
            L_0x0165:
                com.sumsub.log.cacher.a r3 = r8.f32470a     // Catch:{ Exception -> 0x021b }
                java.io.ByteArrayInputStream r15 = new java.io.ByteArrayInputStream     // Catch:{ Exception -> 0x021b }
                r15.<init>(r0)     // Catch:{ Exception -> 0x021b }
                r12.f32473a = r13     // Catch:{ Exception -> 0x021b }
                r12.f32474b = r2     // Catch:{ Exception -> 0x021b }
                r12.f32475c = r8     // Catch:{ Exception -> 0x021b }
                r12.f32476d = r9     // Catch:{ Exception -> 0x021b }
                r12.f32477e = r14     // Catch:{ Exception -> 0x021b }
                r12.f32478f = r11     // Catch:{ Exception -> 0x021b }
                r12.f32479g = r10     // Catch:{ Exception -> 0x021b }
                r12.f32480h = r5     // Catch:{ Exception -> 0x021b }
                java.lang.Object r0 = r3.a(r15, r12)     // Catch:{ Exception -> 0x021b }
                if (r0 != r7) goto L_0x0185
                return r7
            L_0x0185:
                r3 = r2
                r2 = r7
                r7 = r10
                r10 = r9
                r9 = r14
                r27 = r11
                r11 = r8
                r8 = r27
            L_0x018f:
                java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ Exception -> 0x020f }
                boolean r0 = r0.booleanValue()     // Catch:{ Exception -> 0x020f }
                java.lang.String r14 = "File "
                if (r0 == 0) goto L_0x01d3
                com.sumsub.log.a r15 = com.sumsub.log.a.f32454a     // Catch:{ Exception -> 0x020f }
                java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x020f }
                r0.<init>()     // Catch:{ Exception -> 0x020f }
                r0.append(r6)     // Catch:{ Exception -> 0x020f }
                java.lang.String r4 = r11.a()     // Catch:{ Exception -> 0x020f }
                r0.append(r4)     // Catch:{ Exception -> 0x020f }
                java.lang.String r16 = r0.toString()     // Catch:{ Exception -> 0x020f }
                java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x020f }
                r0.<init>()     // Catch:{ Exception -> 0x020f }
                r0.append(r14)     // Catch:{ Exception -> 0x020f }
                java.lang.String r4 = r9.getName()     // Catch:{ Exception -> 0x020f }
                r0.append(r4)     // Catch:{ Exception -> 0x020f }
                java.lang.String r4 = " is processed. Deleting..."
                r0.append(r4)     // Catch:{ Exception -> 0x020f }
                java.lang.String r17 = r0.toString()     // Catch:{ Exception -> 0x020f }
                r18 = 0
                r19 = 4
                r20 = 0
                wg.a.c(r15, r16, r17, r18, r19, r20)     // Catch:{ Exception -> 0x020f }
                r9.delete()     // Catch:{ Exception -> 0x020f }
                goto L_0x0209
            L_0x01d3:
                com.sumsub.log.a r21 = com.sumsub.log.a.f32454a     // Catch:{ Exception -> 0x020f }
                java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x020f }
                r0.<init>()     // Catch:{ Exception -> 0x020f }
                r0.append(r6)     // Catch:{ Exception -> 0x020f }
                java.lang.String r4 = r11.a()     // Catch:{ Exception -> 0x020f }
                r0.append(r4)     // Catch:{ Exception -> 0x020f }
                java.lang.String r22 = r0.toString()     // Catch:{ Exception -> 0x020f }
                java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x020f }
                r0.<init>()     // Catch:{ Exception -> 0x020f }
                r0.append(r14)     // Catch:{ Exception -> 0x020f }
                java.lang.String r4 = r9.getName()     // Catch:{ Exception -> 0x020f }
                r0.append(r4)     // Catch:{ Exception -> 0x020f }
                java.lang.String r4 = " is not sent. Keep it."
                r0.append(r4)     // Catch:{ Exception -> 0x020f }
                java.lang.String r23 = r0.toString()     // Catch:{ Exception -> 0x020f }
                r24 = 0
                r25 = 4
                r26 = 0
                wg.a.c(r21, r22, r23, r24, r25, r26)     // Catch:{ Exception -> 0x020f }
            L_0x0209:
                r9 = r10
                r10 = r7
                r7 = r2
                r2 = r3
                goto L_0x0276
            L_0x020f:
                r0 = move-exception
            L_0x0210:
                r14 = r9
                r9 = r10
                r10 = r7
                r7 = r2
                r2 = r3
                r27 = r11
                r11 = r8
                r8 = r27
                goto L_0x021c
            L_0x021b:
                r0 = move-exception
            L_0x021c:
                r14.delete()     // Catch:{ all -> 0x02d1 }
                com.sumsub.log.a r15 = com.sumsub.log.a.f32454a     // Catch:{ all -> 0x02d1 }
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x02d1 }
                r3.<init>()     // Catch:{ all -> 0x02d1 }
                r3.append(r6)     // Catch:{ all -> 0x02d1 }
                java.lang.String r4 = r8.a()     // Catch:{ all -> 0x02d1 }
                r3.append(r4)     // Catch:{ all -> 0x02d1 }
                java.lang.String r16 = r3.toString()     // Catch:{ all -> 0x02d1 }
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x02d1 }
                r3.<init>()     // Catch:{ all -> 0x02d1 }
                java.lang.String r4 = "Exception while processing "
                r3.append(r4)     // Catch:{ all -> 0x02d1 }
                java.lang.String r4 = r14.getName()     // Catch:{ all -> 0x02d1 }
                r3.append(r4)     // Catch:{ all -> 0x02d1 }
                java.lang.String r4 = ": "
                r3.append(r4)     // Catch:{ all -> 0x02d1 }
                java.lang.String r4 = android.util.Log.getStackTraceString(r0)     // Catch:{ all -> 0x02d1 }
                int r14 = r4.length()     // Catch:{ all -> 0x02d1 }
                if (r14 <= 0) goto L_0x0256
                r14 = 1
                goto L_0x0257
            L_0x0256:
                r14 = 0
            L_0x0257:
                if (r14 == 0) goto L_0x025a
                goto L_0x025b
            L_0x025a:
                r4 = 0
            L_0x025b:
                if (r4 != 0) goto L_0x0261
                java.lang.String r4 = r0.toString()     // Catch:{ all -> 0x02d1 }
            L_0x0261:
                r3.append(r4)     // Catch:{ all -> 0x02d1 }
                java.lang.String r17 = r3.toString()     // Catch:{ all -> 0x02d1 }
                r18 = 0
                r19 = 4
                r20 = 0
                com.sumsub.log.b.b(r15, r16, r17, r18, r19, r20)     // Catch:{ all -> 0x02d1 }
                r27 = r11
                r11 = r8
                r8 = r27
            L_0x0276:
                int r0 = r8 + 1
                r8 = r11
                r3 = 0
                r11 = r0
                goto L_0x0109
            L_0x027d:
                r0 = r2
                goto L_0x0280
            L_0x027f:
                r12 = r1
            L_0x0280:
                if (r0 != 0) goto L_0x02a8
                goto L_0x0284
            L_0x0283:
                r12 = r1
            L_0x0284:
                com.sumsub.log.a r14 = com.sumsub.log.a.f32454a     // Catch:{ all -> 0x02d1 }
                java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x02d1 }
                r0.<init>()     // Catch:{ all -> 0x02d1 }
                r0.append(r6)     // Catch:{ all -> 0x02d1 }
                com.sumsub.log.cacher.e<T> r2 = r12.f32481i     // Catch:{ all -> 0x02d1 }
                java.lang.String r2 = r2.a()     // Catch:{ all -> 0x02d1 }
                r0.append(r2)     // Catch:{ all -> 0x02d1 }
                java.lang.String r15 = r0.toString()     // Catch:{ all -> 0x02d1 }
                java.lang.String r16 = "Cache directory is null"
                r17 = 0
                r18 = 4
                r19 = 0
                wg.a.b(r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x02d1 }
                kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x02d1 }
            L_0x02a8:
                int r0 = r13.f39146a
                if (r0 <= 0) goto L_0x02ce
                com.sumsub.log.a r13 = com.sumsub.log.a.f32454a
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                r0.append(r6)
                com.sumsub.log.cacher.e<T> r2 = r12.f32481i
                java.lang.String r2 = r2.a()
                r0.append(r2)
                java.lang.String r14 = r0.toString()
                r16 = 0
                r17 = 4
                r18 = 0
                java.lang.String r15 = "Done processing cache"
                wg.a.c(r13, r14, r15, r16, r17, r18)
            L_0x02ce:
                kotlin.Unit r0 = kotlin.Unit.f39065a
                return r0
            L_0x02d1:
                r0 = move-exception
                goto L_0x02d5
            L_0x02d3:
                r0 = move-exception
                r12 = r1
            L_0x02d5:
                int r2 = r13.f39146a
                if (r2 <= 0) goto L_0x02fb
                com.sumsub.log.a r13 = com.sumsub.log.a.f32454a
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                r2.append(r6)
                com.sumsub.log.cacher.e<T> r3 = r12.f32481i
                java.lang.String r3 = r3.a()
                r2.append(r3)
                java.lang.String r14 = r2.toString()
                r16 = 0
                r17 = 4
                r18 = 0
                java.lang.String r15 = "Done processing cache"
                wg.a.c(r13, r14, r15, r16, r17, r18)
            L_0x02fb:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.log.cacher.e.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.sumsub.log.cacher.SinkWrapper", f = "SinkCache.kt", l = {88, 92}, m = "send")
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f32482a;

        /* renamed from: b  reason: collision with root package name */
        Object f32483b;

        /* renamed from: c  reason: collision with root package name */
        Object f32484c;

        /* renamed from: d  reason: collision with root package name */
        Object f32485d;

        /* renamed from: e  reason: collision with root package name */
        /* synthetic */ Object f32486e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ e<T> f32487f;

        /* renamed from: g  reason: collision with root package name */
        int f32488g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(e<T> eVar, d<? super c> dVar) {
            super(dVar);
            this.f32487f = eVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f32486e = obj;
            this.f32488g |= Integer.MIN_VALUE;
            return this.f32487f.a(null, this);
        }
    }

    public e(@NotNull a<T> aVar, @NotNull File file) {
        this.f32470a = aVar;
        String valueOf = String.valueOf(aVar.getClass().getName().hashCode());
        try {
            File file2 = new File(file, valueOf);
            file2.mkdirs();
            this.f32471b = file2;
        } catch (Exception e10) {
            com.sumsub.log.a.f32454a.e("SinkWrapper" + this.f32472c, "Can't open cache directory " + valueOf, e10);
        }
    }

    @NotNull
    public final String a() {
        return this.f32472c;
    }

    public final void a(@NotNull String str) {
        this.f32472c = str;
    }

    public Object a(@NotNull d<? super Unit> dVar) {
        Object g10 = i.g(c1.b(), new b(this, (d<? super b>) null), dVar);
        return g10 == d.f() ? g10 : Unit.f39065a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v6, resolved type: java.io.ByteArrayOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v23, resolved type: java.io.ByteArrayOutputStream} */
    /* JADX WARNING: type inference failed for: r0v8, types: [java.io.OutputStream, java.io.ByteArrayOutputStream] */
    /* JADX WARNING: type inference failed for: r0v15 */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0101, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0102, code lost:
        r5 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:?, code lost:
        al.c.a(r4, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0106, code lost:
        throw r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0107, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0108, code lost:
        r5 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x010a, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x010b, code lost:
        r5 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x010d, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x010e, code lost:
        r5 = r3;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:35:0x00de, B:42:0x0100] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00e7 A[Catch:{ all -> 0x0101, FileNotFoundException -> 0x010d, IOException -> 0x010a, Exception -> 0x0107 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(T r19, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super java.lang.Boolean> r20) {
        /*
            r18 = this;
            r1 = r18
            r0 = r19
            r2 = r20
            boolean r3 = r2 instanceof com.sumsub.log.cacher.e.c
            if (r3 == 0) goto L_0x0019
            r3 = r2
            com.sumsub.log.cacher.e$c r3 = (com.sumsub.log.cacher.e.c) r3
            int r4 = r3.f32488g
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.f32488g = r4
            goto L_0x001e
        L_0x0019:
            com.sumsub.log.cacher.e$c r3 = new com.sumsub.log.cacher.e$c
            r3.<init>(r1, r2)
        L_0x001e:
            java.lang.Object r2 = r3.f32486e
            java.lang.Object r4 = vk.d.f()
            int r5 = r3.f32488g
            r6 = 0
            java.lang.String r7 = "Can't cache value"
            r8 = 2
            r9 = 1
            java.lang.String r10 = "SinkWrapper"
            if (r5 == 0) goto L_0x005c
            if (r5 == r9) goto L_0x0052
            if (r5 != r8) goto L_0x004a
            java.lang.Object r0 = r3.f32485d
            java.io.ByteArrayOutputStream r0 = (java.io.ByteArrayOutputStream) r0
            java.lang.Object r4 = r3.f32484c
            java.io.Closeable r4 = (java.io.Closeable) r4
            java.lang.Object r5 = r3.f32483b
            java.lang.Object r3 = r3.f32482a
            com.sumsub.log.cacher.e r3 = (com.sumsub.log.cacher.e) r3
            sk.u.b(r2)     // Catch:{ all -> 0x0046 }
            goto L_0x00d6
        L_0x0046:
            r0 = move-exception
        L_0x0047:
            r2 = r0
            goto L_0x0100
        L_0x004a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0052:
            java.lang.Object r0 = r3.f32483b
            java.lang.Object r5 = r3.f32482a
            com.sumsub.log.cacher.e r5 = (com.sumsub.log.cacher.e) r5
            sk.u.b(r2)
            goto L_0x0096
        L_0x005c:
            sk.u.b(r2)
            com.sumsub.log.a r2 = com.sumsub.log.a.f32454a
            com.sumsub.log.LoggerType[] r5 = new com.sumsub.log.LoggerType[r9]
            com.sumsub.log.LoggerType r11 = com.sumsub.log.LoggerType.LOG_CAT
            r5[r6] = r11
            com.sumsub.log.logger.Logger r12 = r2.a((com.sumsub.log.LoggerType[]) r5)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r10)
            java.lang.String r5 = r1.f32472c
            r2.append(r5)
            java.lang.String r13 = r2.toString()
            r15 = 0
            r16 = 4
            r17 = 0
            java.lang.String r14 = "sending ..."
            wg.a.d(r12, r13, r14, r15, r16, r17)
            com.sumsub.log.cacher.a<T> r2 = r1.f32470a
            r3.f32482a = r1
            r3.f32483b = r0
            r3.f32488g = r9
            java.lang.Object r2 = r2.a(r0, r3)
            if (r2 != r4) goto L_0x0095
            return r4
        L_0x0095:
            r5 = r1
        L_0x0096:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L_0x0157
            com.sumsub.log.a r11 = com.sumsub.log.a.f32454a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r10)
            java.lang.String r12 = r5.f32472c
            r2.append(r12)
            java.lang.String r12 = r2.toString()
            r14 = 0
            r15 = 4
            r16 = 0
            java.lang.String r13 = "Wrapped sink couldn't send value - caching"
            wg.a.c(r11, r12, r13, r14, r15, r16)
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream     // Catch:{ FileNotFoundException -> 0x0140, IOException -> 0x0128, Exception -> 0x0110 }
            r2.<init>()     // Catch:{ FileNotFoundException -> 0x0140, IOException -> 0x0128, Exception -> 0x0110 }
            com.sumsub.log.cacher.a<T> r11 = r5.f32470a     // Catch:{ all -> 0x00fb }
            r3.f32482a = r5     // Catch:{ all -> 0x00fb }
            r3.f32483b = r0     // Catch:{ all -> 0x00fb }
            r3.f32484c = r2     // Catch:{ all -> 0x00fb }
            r3.f32485d = r2     // Catch:{ all -> 0x00fb }
            r3.f32488g = r8     // Catch:{ all -> 0x00fb }
            java.lang.Object r3 = r11.a(r0, r2, r3)     // Catch:{ all -> 0x00fb }
            if (r3 != r4) goto L_0x00d2
            return r4
        L_0x00d2:
            r4 = r2
            r3 = r5
            r5 = r0
            r0 = r4
        L_0x00d6:
            r0.flush()     // Catch:{ all -> 0x0046 }
            byte[] r0 = r0.toByteArray()     // Catch:{ all -> 0x0046 }
            r2 = 0
            al.c.a(r4, r2)     // Catch:{ FileNotFoundException -> 0x010d, IOException -> 0x010a, Exception -> 0x0107 }
            java.io.File r4 = new java.io.File     // Catch:{ FileNotFoundException -> 0x010d, IOException -> 0x010a, Exception -> 0x0107 }
            java.io.File r11 = r3.f32471b     // Catch:{ FileNotFoundException -> 0x010d, IOException -> 0x010a, Exception -> 0x0107 }
            if (r5 == 0) goto L_0x00eb
            int r6 = r5.hashCode()     // Catch:{ FileNotFoundException -> 0x010d, IOException -> 0x010a, Exception -> 0x0107 }
        L_0x00eb:
            java.lang.String r5 = java.lang.String.valueOf(r6)     // Catch:{ FileNotFoundException -> 0x010d, IOException -> 0x010a, Exception -> 0x0107 }
            r4.<init>(r11, r5)     // Catch:{ FileNotFoundException -> 0x010d, IOException -> 0x010a, Exception -> 0x0107 }
            com.sumsub.log.utils.a r5 = new com.sumsub.log.utils.a     // Catch:{ FileNotFoundException -> 0x010d, IOException -> 0x010a, Exception -> 0x0107 }
            r5.<init>(r4, r2, r8, r2)     // Catch:{ FileNotFoundException -> 0x010d, IOException -> 0x010a, Exception -> 0x0107 }
            r5.a((byte[]) r0)     // Catch:{ FileNotFoundException -> 0x010d, IOException -> 0x010a, Exception -> 0x0107 }
            goto L_0x0157
        L_0x00fb:
            r0 = move-exception
            r4 = r2
            r3 = r5
            goto L_0x0047
        L_0x0100:
            throw r2     // Catch:{ all -> 0x0101 }
        L_0x0101:
            r0 = move-exception
            r5 = r0
            al.c.a(r4, r2)     // Catch:{ FileNotFoundException -> 0x010d, IOException -> 0x010a, Exception -> 0x0107 }
            throw r5     // Catch:{ FileNotFoundException -> 0x010d, IOException -> 0x010a, Exception -> 0x0107 }
        L_0x0107:
            r0 = move-exception
            r5 = r3
            goto L_0x0111
        L_0x010a:
            r0 = move-exception
            r5 = r3
            goto L_0x0129
        L_0x010d:
            r0 = move-exception
            r5 = r3
            goto L_0x0141
        L_0x0110:
            r0 = move-exception
        L_0x0111:
            com.sumsub.log.a r2 = com.sumsub.log.a.f32454a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r10)
            java.lang.String r4 = r5.f32472c
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.e(r3, r7, r0)
            goto L_0x0157
        L_0x0128:
            r0 = move-exception
        L_0x0129:
            com.sumsub.log.a r2 = com.sumsub.log.a.f32454a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r10)
            java.lang.String r4 = r5.f32472c
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.sumsub.log.b.b(r2, r3, r7, r0)
            goto L_0x0157
        L_0x0140:
            r0 = move-exception
        L_0x0141:
            com.sumsub.log.a r2 = com.sumsub.log.a.f32454a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r10)
            java.lang.String r4 = r5.f32472c
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.sumsub.log.b.b(r2, r3, r7, r0)
        L_0x0157:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.b.a(r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.log.cacher.e.a(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
    }
}
