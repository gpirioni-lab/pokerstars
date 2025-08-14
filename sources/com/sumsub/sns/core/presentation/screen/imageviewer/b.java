package com.sumsub.sns.core.presentation.screen.imageviewer;

import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.lifecycle.v0;
import cl.n;
import com.sumsub.log.LoggerType;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ln.m0;
import ln.m2;
import ln.o0;
import ln.y1;
import on.g;
import on.h;
import on.h0;
import on.l0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0004\bB!\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005R&\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0016X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\u0004\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/sumsub/sns/core/presentation/screen/imageviewer/b;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel;", "Lcom/sumsub/sns/core/presentation/screen/imageviewer/b$b;", "Landroid/os/Bundle;", "a", "Landroid/os/Bundle;", "args", "Lon/l0;", "b", "Lon/l0;", "()Lon/l0;", "getViewState$annotations", "()V", "viewState", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "<init>", "(Landroid/os/Bundle;Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/dynamic/b;)V", "c", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class b extends SNSViewModel<C0583b> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f34601c = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final Bundle f34602a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final l0<C0583b> f34603b = h.O(h.f(h.z(new c(this, (kotlin.coroutines.d<? super c>) null)), new d(this, (kotlin.coroutines.d<? super d>) null)), v0.a(this), h0.a.b(h0.f44413a, 0, 0, 3, (Object) null), new C0583b((Bitmap) null, (File) null, 0, 7, (DefaultConstructorMarker) null));

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/presentation/screen/imageviewer/b$a;", "", "", "MAX_PHOTO_DIMENSION", "I", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H@"}, d2 = {"Lon/g;", "Lcom/sumsub/sns/core/presentation/screen/imageviewer/b$b;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.core.presentation.screen.imageviewer.SNSImageViewerViewModel$viewState$1", f = "SNSImageViewerViewModel.kt", l = {46, 52, 58}, m = "invokeSuspend")
    static final class c extends l implements Function2<g<? super C0583b>, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f34607a;

        /* renamed from: b  reason: collision with root package name */
        int f34608b;

        /* renamed from: c  reason: collision with root package name */
        int f34609c;

        /* renamed from: d  reason: collision with root package name */
        private /* synthetic */ Object f34610d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ b f34611e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(b bVar, kotlin.coroutines.d<? super c> dVar) {
            super(2, dVar);
            this.f34611e = bVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull g<? super C0583b> gVar, kotlin.coroutines.d<? super Unit> dVar) {
            return ((c) create(gVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            c cVar = new c(this.f34611e, dVar);
            cVar.f34610d = obj;
            return cVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:42:0x00d1 A[RETURN] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r14.f34609c
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L_0x003d
                if (r1 == r4) goto L_0x002e
                if (r1 == r3) goto L_0x001f
                if (r1 != r2) goto L_0x0017
                sk.u.b(r15)
                goto L_0x00d2
            L_0x0017:
                java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r15.<init>(r0)
                throw r15
            L_0x001f:
                int r1 = r14.f34608b
                java.lang.Object r3 = r14.f34607a
                java.io.File r3 = (java.io.File) r3
                java.lang.Object r4 = r14.f34610d
                on.g r4 = (on.g) r4
                sk.u.b(r15)
                goto L_0x00bd
            L_0x002e:
                int r1 = r14.f34608b
                java.lang.Object r3 = r14.f34607a
                java.io.File r3 = (java.io.File) r3
                java.lang.Object r4 = r14.f34610d
                on.g r4 = (on.g) r4
                sk.u.b(r15)
                goto L_0x00a0
            L_0x003d:
                sk.u.b(r15)
                java.lang.Object r15 = r14.f34610d
                on.g r15 = (on.g) r15
                com.sumsub.sns.core.presentation.screen.imageviewer.b r1 = r14.f34611e
                android.os.Bundle r1 = r1.f34602a
                if (r1 == 0) goto L_0x0053
                java.lang.String r6 = "file"
                java.io.Serializable r1 = r1.getSerializable(r6)
                goto L_0x0054
            L_0x0053:
                r1 = r5
            L_0x0054:
                boolean r6 = r1 instanceof java.io.File
                if (r6 == 0) goto L_0x005b
                java.io.File r1 = (java.io.File) r1
                goto L_0x005c
            L_0x005b:
                r1 = r5
            L_0x005c:
                if (r1 == 0) goto L_0x0063
                java.lang.String r6 = com.sumsub.sns.core.common.j0.a(r1)
                goto L_0x0064
            L_0x0063:
                r6 = r5
            L_0x0064:
                com.sumsub.sns.core.presentation.screen.imageviewer.b r7 = r14.f34611e
                android.os.Bundle r7 = r7.f34602a
                r8 = 0
                if (r7 == 0) goto L_0x0074
                java.lang.String r9 = "rotation"
                int r7 = r7.getInt(r9, r8)
                goto L_0x0075
            L_0x0074:
                r7 = 0
            L_0x0075:
                if (r1 != 0) goto L_0x0083
                com.sumsub.sns.core.presentation.screen.imageviewer.b$b r1 = new com.sumsub.sns.core.presentation.screen.imageviewer.b$b
                r9 = 0
                r10 = 0
                r11 = 0
                r12 = 7
                r13 = 0
                r8 = r1
                r8.<init>(r9, r10, r11, r12, r13)
                goto L_0x00c5
            L_0x0083:
                java.lang.String r8 = "application/pdf"
                boolean r6 = kotlin.jvm.internal.Intrinsics.a(r6, r8)
                r8 = 1920(0x780, float:2.69E-42)
                if (r6 == 0) goto L_0x00aa
                r14.f34610d = r15
                r14.f34607a = r1
                r14.f34608b = r7
                r14.f34609c = r4
                java.lang.Object r3 = com.sumsub.sns.core.common.j0.b((java.io.File) r1, (int) r8, (kotlin.coroutines.d<? super android.graphics.Bitmap>) r14)
                if (r3 != r0) goto L_0x009c
                return r0
            L_0x009c:
                r4 = r15
                r15 = r3
                r3 = r1
                r1 = r7
            L_0x00a0:
                android.graphics.Bitmap r15 = (android.graphics.Bitmap) r15
                com.sumsub.sns.core.presentation.screen.imageviewer.b$b r6 = new com.sumsub.sns.core.presentation.screen.imageviewer.b$b
                r6.<init>(r15, r3, r1)
            L_0x00a7:
                r15 = r4
                r1 = r6
                goto L_0x00c5
            L_0x00aa:
                r14.f34610d = r15
                r14.f34607a = r1
                r14.f34608b = r7
                r14.f34609c = r3
                java.lang.Object r3 = com.sumsub.sns.core.common.j0.a((java.io.File) r1, (int) r8, (kotlin.coroutines.d<? super android.graphics.Bitmap>) r14)
                if (r3 != r0) goto L_0x00b9
                return r0
            L_0x00b9:
                r4 = r15
                r15 = r3
                r3 = r1
                r1 = r7
            L_0x00bd:
                android.graphics.Bitmap r15 = (android.graphics.Bitmap) r15
                com.sumsub.sns.core.presentation.screen.imageviewer.b$b r6 = new com.sumsub.sns.core.presentation.screen.imageviewer.b$b
                r6.<init>(r15, r3, r1)
                goto L_0x00a7
            L_0x00c5:
                r14.f34610d = r5
                r14.f34607a = r5
                r14.f34609c = r2
                java.lang.Object r15 = r15.emit(r1, r14)
                if (r15 != r0) goto L_0x00d2
                return r0
            L_0x00d2:
                kotlin.Unit r15 = kotlin.Unit.f39065a
                return r15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.screen.imageviewer.b.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H@"}, d2 = {"Lon/g;", "Lcom/sumsub/sns/core/presentation/screen/imageviewer/b$b;", "", "e", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.core.presentation.screen.imageviewer.SNSImageViewerViewModel$viewState$2", f = "SNSImageViewerViewModel.kt", l = {}, m = "invokeSuspend")
    static final class d extends l implements n<g<? super C0583b>, Throwable, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34612a;

        /* renamed from: b  reason: collision with root package name */
        private /* synthetic */ Object f34613b;

        /* renamed from: c  reason: collision with root package name */
        /* synthetic */ Object f34614c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ b f34615d;

        @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @f(c = "com.sumsub.sns.core.presentation.screen.imageviewer.SNSImageViewerViewModel$viewState$2$1", f = "SNSImageViewerViewModel.kt", l = {}, m = "invokeSuspend")
        static final class a extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f34616a;

            /* renamed from: b  reason: collision with root package name */
            private /* synthetic */ Object f34617b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ Throwable f34618c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(Throwable th2, kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
                this.f34618c = th2;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
                return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                a aVar = new a(this.f34618c, dVar);
                aVar.f34617b = obj;
                return aVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object unused = d.f();
                if (this.f34616a == 0) {
                    u.b(obj);
                    com.sumsub.log.a.f32454a.a(LoggerType.KIBANA).e(com.sumsub.log.c.a((m0) this.f34617b), "Can't decode file", this.f34618c);
                    return Unit.f39065a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(b bVar, kotlin.coroutines.d<? super d> dVar) {
            super(3, dVar);
            this.f34615d = bVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull g<? super C0583b> gVar, @NotNull Throwable th2, kotlin.coroutines.d<? super Unit> dVar) {
            d dVar2 = new d(this.f34615d, dVar);
            dVar2.f34613b = gVar;
            dVar2.f34614c = th2;
            return dVar2.invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f34612a == 0) {
                u.b(obj);
                Throwable th2 = (Throwable) this.f34614c;
                SNSViewModel.throwError$default(this.f34615d, th2, (Object) null, 2, (Object) null);
                com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                String a10 = com.sumsub.log.c.a((g) this.f34613b);
                String message = th2.getMessage();
                if (message == null) {
                    message = "";
                }
                aVar.e(a10, message, th2);
                y1 unused2 = k.d(v0.a(this.f34615d), m2.f43810a, (o0) null, new a(th2, (kotlin.coroutines.d<? super a>) null), 2, (Object) null);
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public b(Bundle bundle, @NotNull com.sumsub.sns.core.data.source.common.a aVar, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar) {
        super(aVar, bVar);
        this.f34602a = bundle;
    }

    @NotNull
    /* renamed from: a */
    public l0<C0583b> getViewState() {
        return this.f34603b;
    }

    @Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u001a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/sumsub/sns/core/presentation/screen/imageviewer/b$b;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "", "toString", "", "hashCode", "", "other", "", "equals", "Landroid/graphics/Bitmap;", "a", "Landroid/graphics/Bitmap;", "d", "()Landroid/graphics/Bitmap;", "bitmap", "Ljava/io/File;", "b", "Ljava/io/File;", "e", "()Ljava/io/File;", "bitmapFile", "c", "I", "f", "()I", "rotation", "<init>", "(Landroid/graphics/Bitmap;Ljava/io/File;I)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.core.presentation.screen.imageviewer.b$b  reason: collision with other inner class name */
    public static final class C0583b implements SNSViewModel.SNSViewModelState {

        /* renamed from: a  reason: collision with root package name */
        private final Bitmap f34604a;

        /* renamed from: b  reason: collision with root package name */
        private final File f34605b;

        /* renamed from: c  reason: collision with root package name */
        private final int f34606c;

        public C0583b() {
            this((Bitmap) null, (File) null, 0, 7, (DefaultConstructorMarker) null);
        }

        public C0583b(Bitmap bitmap, File file, int i10) {
            this.f34604a = bitmap;
            this.f34605b = file;
            this.f34606c = i10;
        }

        public final Bitmap d() {
            return this.f34604a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0583b)) {
                return false;
            }
            C0583b bVar = (C0583b) obj;
            return Intrinsics.a(this.f34604a, bVar.f34604a) && Intrinsics.a(this.f34605b, bVar.f34605b) && this.f34606c == bVar.f34606c;
        }

        public final int f() {
            return this.f34606c;
        }

        public int hashCode() {
            Bitmap bitmap = this.f34604a;
            int i10 = 0;
            int hashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
            File file = this.f34605b;
            if (file != null) {
                i10 = file.hashCode();
            }
            return ((hashCode + i10) * 31) + this.f34606c;
        }

        @NotNull
        public String toString() {
            return "ViewState(bitmap=" + this.f34604a + ", bitmapFile=" + this.f34605b + ", rotation=" + this.f34606c + ')';
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ C0583b(Bitmap bitmap, File file, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : bitmap, (i11 & 2) != 0 ? null : file, (i11 & 4) != 0 ? 0 : i10);
        }
    }
}
