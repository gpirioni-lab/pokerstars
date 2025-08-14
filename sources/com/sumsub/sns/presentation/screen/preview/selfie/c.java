package com.sumsub.sns.presentation.screen.preview.selfie;

import androidx.lifecycle.n0;
import androidx.lifecycle.v0;
import com.sumsub.log.LoggerType;
import com.sumsub.sns.core.common.o;
import com.sumsub.sns.core.common.x;
import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.data.model.VideoRequiredType;
import com.sumsub.sns.core.data.model.g;
import com.sumsub.sns.core.data.model.n;
import com.sumsub.sns.core.domain.model.a;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.domain.n;
import com.sumsub.sns.presentation.screen.preview.b;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ln.m0;
import ln.o0;
import ln.y1;
import on.l0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004\u0007789B7\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010!\u001a\u00020\u001e\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u0010%\u001a\u00020\"\u0012\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0014\u0010\u0007\u001a\u00020\u00032\n\u0010\n\u001a\u00060\bj\u0002`\tH\u0002J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002J\b\u0010\r\u001a\u00020\u0003H\u0014J'\u0010\u0007\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0010J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0013\u001a\u00020\u0002H\u0014J\b\u0010\u0014\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\u001a\u0010\u0007\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001c\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0&8\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001c8BX\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+\u0002\u0004\n\u0002\b\u0019¨\u0006:"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/selfie/c;", "Lcom/sumsub/sns/presentation/screen/preview/b;", "Lcom/sumsub/sns/presentation/screen/preview/selfie/c$d;", "", "k", "", "any", "a", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "Lcom/sumsub/sns/core/data/model/g;", "applicant", "onPrepared", "Lcom/sumsub/sns/core/data/model/e;", "config", "(Lcom/sumsub/sns/core/data/model/g;Lcom/sumsub/sns/core/data/model/e;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "show", "i", "h", "", "rotation", "Lcom/sumsub/sns/core/data/model/n;", "error", "onHandleError", "Ljava/io/File;", "file", "", "phrase", "Landroidx/lifecycle/n0;", "m", "Landroidx/lifecycle/n0;", "savedStateHandle", "Lcom/sumsub/sns/domain/n;", "n", "Lcom/sumsub/sns/domain/n;", "uploadDocumentVideoSelfieUseCase", "Lon/l0;", "o", "Lon/l0;", "videoSelfie", "j", "()Ljava/lang/String;", "Lcom/sumsub/sns/core/data/model/Document;", "document", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "Lcom/sumsub/sns/core/domain/a;", "countriesUseCase", "<init>", "(Lcom/sumsub/sns/core/data/model/Document;Landroidx/lifecycle/n0;Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/dynamic/b;Lcom/sumsub/sns/domain/n;Lcom/sumsub/sns/core/domain/a;)V", "p", "b", "c", "d", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class c extends com.sumsub.sns.presentation.screen.preview.b<d> {
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public static final a f35937p = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final n0 f35938m;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public final n f35939n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final l0<File> f35940o;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/selfie/c$a;", "", "", "KEY_FILE", "Ljava/lang/String;", "KEY_PHRASE", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/selfie/c$b;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/presentation/screen/preview/selfie/c$c;", "a", "Lcom/sumsub/sns/presentation/screen/preview/selfie/c$c;", "b", "()Lcom/sumsub/sns/presentation/screen/preview/selfie/c$c;", "params", "<init>", "(Lcom/sumsub/sns/presentation/screen/preview/selfie/c$c;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements SNSViewModel.SNSViewModelEvent {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final C0631c f35941a;

        public b(@NotNull C0631c cVar) {
            this.f35941a = cVar;
        }

        @NotNull
        public final C0631c b() {
            return this.f35941a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.a(this.f35941a, ((b) obj).f35941a);
        }

        public int hashCode() {
            return this.f35941a.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShowSelfiePicker(params=" + this.f35941a + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/selfie/c$c;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "idDocSetType", "b", "d", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.presentation.screen.preview.selfie.c$c  reason: collision with other inner class name */
    public static final class C0631c {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f35942a;

        /* renamed from: b  reason: collision with root package name */
        private final String f35943b;

        public C0631c(@NotNull String str, String str2) {
            this.f35942a = str;
            this.f35943b = str2;
        }

        @NotNull
        public final String c() {
            return this.f35942a;
        }

        public final String d() {
            return this.f35943b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0631c)) {
                return false;
            }
            C0631c cVar = (C0631c) obj;
            return Intrinsics.a(this.f35942a, cVar.f35942a) && Intrinsics.a(this.f35943b, cVar.f35943b);
        }

        public int hashCode() {
            int hashCode = this.f35942a.hashCode() * 31;
            String str = this.f35943b;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "VideoParams(idDocSetType=" + this.f35942a + ", type=" + this.f35943b + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0016\b\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b$\u0010%JO\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0012\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/selfie/c$d;", "Lcom/sumsub/sns/presentation/screen/preview/b$d;", "Ljava/io/File;", "videoFile", "", "title", "subtitle", "buttonPositive", "buttonNegative", "", "showContent", "a", "", "toString", "", "hashCode", "", "other", "equals", "Ljava/io/File;", "l", "()Ljava/io/File;", "b", "Ljava/lang/CharSequence;", "k", "()Ljava/lang/CharSequence;", "c", "j", "d", "h", "e", "g", "f", "Z", "i", "()Z", "<init>", "(Ljava/io/File;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class d extends b.d {

        /* renamed from: a  reason: collision with root package name */
        private final File f35944a;

        /* renamed from: b  reason: collision with root package name */
        private final CharSequence f35945b;

        /* renamed from: c  reason: collision with root package name */
        private final CharSequence f35946c;

        /* renamed from: d  reason: collision with root package name */
        private final CharSequence f35947d;

        /* renamed from: e  reason: collision with root package name */
        private final CharSequence f35948e;

        /* renamed from: f  reason: collision with root package name */
        private final boolean f35949f;

        public d() {
            this((File) null, (CharSequence) null, (CharSequence) null, (CharSequence) null, (CharSequence) null, false, 63, (DefaultConstructorMarker) null);
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ d(java.io.File r5, java.lang.CharSequence r6, java.lang.CharSequence r7, java.lang.CharSequence r8, java.lang.CharSequence r9, boolean r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
            /*
                r4 = this;
                r12 = r11 & 1
                r0 = 0
                if (r12 == 0) goto L_0x0007
                r12 = r0
                goto L_0x0008
            L_0x0007:
                r12 = r5
            L_0x0008:
                r5 = r11 & 2
                if (r5 == 0) goto L_0x000e
                r1 = r0
                goto L_0x000f
            L_0x000e:
                r1 = r6
            L_0x000f:
                r5 = r11 & 4
                if (r5 == 0) goto L_0x0015
                r2 = r0
                goto L_0x0016
            L_0x0015:
                r2 = r7
            L_0x0016:
                r5 = r11 & 8
                if (r5 == 0) goto L_0x001c
                r3 = r0
                goto L_0x001d
            L_0x001c:
                r3 = r8
            L_0x001d:
                r5 = r11 & 16
                if (r5 == 0) goto L_0x0022
                goto L_0x0023
            L_0x0022:
                r0 = r9
            L_0x0023:
                r5 = r11 & 32
                if (r5 == 0) goto L_0x002a
                r10 = 0
                r11 = 0
                goto L_0x002b
            L_0x002a:
                r11 = r10
            L_0x002b:
                r5 = r4
                r6 = r12
                r7 = r1
                r8 = r2
                r9 = r3
                r10 = r0
                r5.<init>(r6, r7, r8, r9, r10, r11)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.selfie.c.d.<init>(java.io.File, java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }

        public static /* synthetic */ d a(d dVar, File file, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                file = dVar.f35944a;
            }
            if ((i10 & 2) != 0) {
                charSequence = dVar.f35945b;
            }
            CharSequence charSequence5 = charSequence;
            if ((i10 & 4) != 0) {
                charSequence2 = dVar.f35946c;
            }
            CharSequence charSequence6 = charSequence2;
            if ((i10 & 8) != 0) {
                charSequence3 = dVar.f35947d;
            }
            CharSequence charSequence7 = charSequence3;
            if ((i10 & 16) != 0) {
                charSequence4 = dVar.f35948e;
            }
            CharSequence charSequence8 = charSequence4;
            if ((i10 & 32) != 0) {
                z10 = dVar.f35949f;
            }
            return dVar.a(file, charSequence5, charSequence6, charSequence7, charSequence8, z10);
        }

        @NotNull
        public final d a(File file, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, boolean z10) {
            return new d(file, charSequence, charSequence2, charSequence3, charSequence4, z10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.a(this.f35944a, dVar.f35944a) && Intrinsics.a(this.f35945b, dVar.f35945b) && Intrinsics.a(this.f35946c, dVar.f35946c) && Intrinsics.a(this.f35947d, dVar.f35947d) && Intrinsics.a(this.f35948e, dVar.f35948e) && this.f35949f == dVar.f35949f;
        }

        public final CharSequence g() {
            return this.f35948e;
        }

        public final CharSequence h() {
            return this.f35947d;
        }

        public int hashCode() {
            File file = this.f35944a;
            int i10 = 0;
            int hashCode = (file == null ? 0 : file.hashCode()) * 31;
            CharSequence charSequence = this.f35945b;
            int hashCode2 = (hashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
            CharSequence charSequence2 = this.f35946c;
            int hashCode3 = (hashCode2 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
            CharSequence charSequence3 = this.f35947d;
            int hashCode4 = (hashCode3 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31;
            CharSequence charSequence4 = this.f35948e;
            if (charSequence4 != null) {
                i10 = charSequence4.hashCode();
            }
            int i11 = (hashCode4 + i10) * 31;
            boolean z10 = this.f35949f;
            if (z10) {
                z10 = true;
            }
            return i11 + (z10 ? 1 : 0);
        }

        public final boolean i() {
            return this.f35949f;
        }

        public final CharSequence j() {
            return this.f35946c;
        }

        public final CharSequence k() {
            return this.f35945b;
        }

        public final File l() {
            return this.f35944a;
        }

        @NotNull
        public String toString() {
            return "ViewState(videoFile=" + this.f35944a + ", title=" + this.f35945b + ", subtitle=" + this.f35946c + ", buttonPositive=" + this.f35947d + ", buttonNegative=" + this.f35948e + ", showContent=" + this.f35949f + ')';
        }

        public d(File file, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, boolean z10) {
            this.f35944a = file;
            this.f35945b = charSequence;
            this.f35946c = charSequence2;
            this.f35947d = charSequence3;
            this.f35948e = charSequence4;
            this.f35949f = z10;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H@"}, d2 = {"Ljava/io/File;", "file", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.selfie.SNSPreviewSelfieViewModel$onPrepared$1", f = "SNSPreviewSelfieViewModel.kt", l = {}, m = "invokeSuspend")
    static final class e extends l implements Function2<File, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35950a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f35951b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c f35952c;

        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/selfie/c$d;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.selfie.SNSPreviewSelfieViewModel$onPrepared$1$1", f = "SNSPreviewSelfieViewModel.kt", l = {}, m = "invokeSuspend")
        static final class a extends l implements Function2<d, kotlin.coroutines.d<? super d>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f35953a;

            /* renamed from: b  reason: collision with root package name */
            /* synthetic */ Object f35954b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ File f35955c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(File file, kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
                this.f35955c = file;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull d dVar, kotlin.coroutines.d<? super d> dVar2) {
                return ((a) create(dVar, dVar2)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                a aVar = new a(this.f35955c, dVar);
                aVar.f35954b = obj;
                return aVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object unused = d.f();
                if (this.f35953a == 0) {
                    u.b(obj);
                    return d.a((d) this.f35954b, this.f35955c, (CharSequence) null, (CharSequence) null, (CharSequence) null, (CharSequence) null, false, 62, (Object) null);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(c cVar, kotlin.coroutines.d<? super e> dVar) {
            super(2, dVar);
            this.f35952c = cVar;
        }

        /* renamed from: a */
        public final Object invoke(File file, kotlin.coroutines.d<? super Unit> dVar) {
            return ((e) create(file, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            e eVar = new e(this.f35952c, dVar);
            eVar.f35951b = obj;
            return eVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f35950a == 0) {
                u.b(obj);
                SNSViewModel.updateState$default(this.f35952c, false, new a((File) this.f35951b, (kotlin.coroutines.d<? super a>) null), 1, (Object) null);
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/selfie/c$d;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.selfie.SNSPreviewSelfieViewModel$onPrepared$2", f = "SNSPreviewSelfieViewModel.kt", l = {58, 59, 60, 61}, m = "invokeSuspend")
    static final class f extends l implements Function2<d, kotlin.coroutines.d<? super d>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f35956a;

        /* renamed from: b  reason: collision with root package name */
        Object f35957b;

        /* renamed from: c  reason: collision with root package name */
        Object f35958c;

        /* renamed from: d  reason: collision with root package name */
        int f35959d;

        /* renamed from: e  reason: collision with root package name */
        /* synthetic */ Object f35960e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ c f35961f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(c cVar, kotlin.coroutines.d<? super f> dVar) {
            super(2, dVar);
            this.f35961f = cVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull d dVar, kotlin.coroutines.d<? super d> dVar2) {
            return ((f) create(dVar, dVar2)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            f fVar = new f(this.f35961f, dVar);
            fVar.f35960e = obj;
            return fVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:19:0x0083 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x0084  */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x009c A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x009d  */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x00b7 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:28:0x00b8  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r10.f35959d
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L_0x0058
                if (r1 == r5) goto L_0x0050
                if (r1 == r4) goto L_0x0044
                if (r1 == r3) goto L_0x0034
                if (r1 != r2) goto L_0x002c
                java.lang.Object r0 = r10.f35958c
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                java.lang.Object r1 = r10.f35957b
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                java.lang.Object r2 = r10.f35956a
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                java.lang.Object r3 = r10.f35960e
                com.sumsub.sns.presentation.screen.preview.selfie.c$d r3 = (com.sumsub.sns.presentation.screen.preview.selfie.c.d) r3
                sk.u.b(r11)
                r4 = r0
                r0 = r3
            L_0x0029:
                r3 = r1
                goto L_0x00be
            L_0x002c:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L_0x0034:
                java.lang.Object r1 = r10.f35957b
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                java.lang.Object r3 = r10.f35956a
                java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                java.lang.Object r4 = r10.f35960e
                com.sumsub.sns.presentation.screen.preview.selfie.c$d r4 = (com.sumsub.sns.presentation.screen.preview.selfie.c.d) r4
                sk.u.b(r11)
                goto L_0x00a1
            L_0x0044:
                java.lang.Object r1 = r10.f35956a
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                java.lang.Object r4 = r10.f35960e
                com.sumsub.sns.presentation.screen.preview.selfie.c$d r4 = (com.sumsub.sns.presentation.screen.preview.selfie.c.d) r4
                sk.u.b(r11)
                goto L_0x0088
            L_0x0050:
                java.lang.Object r1 = r10.f35960e
                com.sumsub.sns.presentation.screen.preview.selfie.c$d r1 = (com.sumsub.sns.presentation.screen.preview.selfie.c.d) r1
                sk.u.b(r11)
                goto L_0x0071
            L_0x0058:
                sk.u.b(r11)
                java.lang.Object r11 = r10.f35960e
                com.sumsub.sns.presentation.screen.preview.selfie.c$d r11 = (com.sumsub.sns.presentation.screen.preview.selfie.c.d) r11
                com.sumsub.sns.presentation.screen.preview.selfie.c r1 = r10.f35961f
                r10.f35960e = r11
                r10.f35959d = r5
                java.lang.String r5 = "sns_preview_video_title"
                java.lang.Object r1 = r1.getString(r5, r10)
                if (r1 != r0) goto L_0x006e
                return r0
            L_0x006e:
                r9 = r1
                r1 = r11
                r11 = r9
            L_0x0071:
                java.lang.CharSequence r11 = (java.lang.CharSequence) r11
                com.sumsub.sns.presentation.screen.preview.selfie.c r5 = r10.f35961f
                r10.f35960e = r1
                r10.f35956a = r11
                r10.f35959d = r4
                java.lang.String r4 = "sns_preview_video_subtitle"
                java.lang.Object r4 = r5.getString(r4, r10)
                if (r4 != r0) goto L_0x0084
                return r0
            L_0x0084:
                r9 = r1
                r1 = r11
                r11 = r4
                r4 = r9
            L_0x0088:
                java.lang.CharSequence r11 = (java.lang.CharSequence) r11
                com.sumsub.sns.presentation.screen.preview.selfie.c r5 = r10.f35961f
                r10.f35960e = r4
                r10.f35956a = r1
                r10.f35957b = r11
                r10.f35959d = r3
                java.lang.String r3 = "sns_preview_video_action_accept"
                java.lang.Object r3 = r5.getString(r3, r10)
                if (r3 != r0) goto L_0x009d
                return r0
            L_0x009d:
                r9 = r1
                r1 = r11
                r11 = r3
                r3 = r9
            L_0x00a1:
                java.lang.CharSequence r11 = (java.lang.CharSequence) r11
                com.sumsub.sns.presentation.screen.preview.selfie.c r5 = r10.f35961f
                r10.f35960e = r4
                r10.f35956a = r3
                r10.f35957b = r1
                r10.f35958c = r11
                r10.f35959d = r2
                java.lang.String r2 = "sns_preview_video_action_retake"
                java.lang.Object r2 = r5.getString(r2, r10)
                if (r2 != r0) goto L_0x00b8
                return r0
            L_0x00b8:
                r0 = r4
                r4 = r11
                r11 = r2
                r2 = r3
                goto L_0x0029
            L_0x00be:
                r5 = r11
                java.lang.CharSequence r5 = (java.lang.CharSequence) r5
                r1 = 0
                r6 = 0
                r7 = 33
                r8 = 0
                com.sumsub.sns.presentation.screen.preview.selfie.c$d r11 = com.sumsub.sns.presentation.screen.preview.selfie.c.d.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.selfie.c.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.selfie.SNSPreviewSelfieViewModel$onTakeAnotherDataClicked$1", f = "SNSPreviewSelfieViewModel.kt", l = {79}, m = "invokeSuspend")
    static final class g extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f35962a;

        /* renamed from: b  reason: collision with root package name */
        int f35963b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c f35964c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(c cVar, kotlin.coroutines.d<? super g> dVar) {
            super(2, dVar);
            this.f35964c = cVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((g) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new g(this.f35964c, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            c cVar;
            Object f10 = d.f();
            int i10 = this.f35963b;
            if (i10 == 0) {
                u.b(obj);
                c cVar2 = this.f35964c;
                com.sumsub.sns.core.data.source.dynamic.b a10 = cVar2.d();
                this.f35962a = cVar2;
                this.f35963b = 1;
                Object c10 = ih.a.c(a10, (String) null, false, this, 3, (Object) null);
                if (c10 == f10) {
                    return f10;
                }
                cVar = cVar2;
                obj = c10;
            } else if (i10 == 1) {
                cVar = (c) this.f35962a;
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cVar.a((com.sumsub.sns.core.data.model.g) ((com.sumsub.sns.core.data.source.dynamic.d) obj).d());
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/selfie/c$d;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.selfie.SNSPreviewSelfieViewModel$showContent$1", f = "SNSPreviewSelfieViewModel.kt", l = {}, m = "invokeSuspend")
    static final class h extends l implements Function2<d, kotlin.coroutines.d<? super d>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35965a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f35966b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f35967c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(boolean z10, kotlin.coroutines.d<? super h> dVar) {
            super(2, dVar);
            this.f35967c = z10;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull d dVar, kotlin.coroutines.d<? super d> dVar2) {
            return ((h) create(dVar, dVar2)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            h hVar = new h(this.f35967c, dVar);
            hVar.f35966b = obj;
            return hVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f35965a == 0) {
                u.b(obj);
                return d.a((d) this.f35966b, (File) null, (CharSequence) null, (CharSequence) null, (CharSequence) null, (CharSequence) null, this.f35967c, 31, (Object) null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.selfie.SNSPreviewSelfieViewModel$uploadDataOrMoveToStatusScreen$1", f = "SNSPreviewSelfieViewModel.kt", l = {108}, m = "invokeSuspend")
    static final class i extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35968a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f35969b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ File f35970c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(c cVar, File file, kotlin.coroutines.d<? super i> dVar) {
            super(2, dVar);
            this.f35969b = cVar;
            this.f35970c = file;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((i) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new i(this.f35969b, this.f35970c, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f35968a;
            if (i10 == 0) {
                u.b(obj);
                n d10 = this.f35969b.f35939n;
                n.a aVar = new n.a(this.f35969b.e(), this.f35970c, this.f35969b.j());
                this.f35968a = 1;
                obj = d10.b(aVar, this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            com.sumsub.sns.core.domain.model.a aVar2 = (com.sumsub.sns.core.domain.model.a) obj;
            c cVar = this.f35969b;
            if (aVar2.b()) {
                cVar.a(((a.b) aVar2).d());
            } else if (aVar2.a()) {
                cVar.a((Exception) ((a.C0581a) aVar2).d());
            }
            return Unit.f39065a;
        }
    }

    public c(@NotNull Document document, @NotNull n0 n0Var, @NotNull com.sumsub.sns.core.data.source.common.a aVar, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar, @NotNull n nVar, @NotNull com.sumsub.sns.core.domain.a aVar2) {
        super(document, n0Var, aVar, bVar, aVar2);
        this.f35938m = n0Var;
        this.f35939n = nVar;
        this.f35940o = n0Var.f("KEY_FILE", null);
        a.a("SumSubPreviewSelfie", "Preview Selfie is created", (Throwable) null, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public final String j() {
        return (String) this.f35938m.e("KEY_PHRASE");
    }

    private final void k() {
        boolean z10;
        File value = this.f35940o.getValue();
        if (value != null) {
            String j10 = j();
            if (j10 == null || j10.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                showProgress(true);
                a.a("SumSubPreviewSelfie", "Uploading video selfie fallback. File - " + value.getAbsolutePath() + ", Phrase - " + j(), (Throwable) null, 4, (Object) null);
                y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new i(this, value, (kotlin.coroutines.d<? super i>) null), 3, (Object) null);
                return;
            }
        }
        SNSViewModel.finish$default(this, o.a.f33519a, (Object) null, (Long) null, 6, (Object) null);
    }

    public void h() {
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new g(this, (kotlin.coroutines.d<? super g>) null), 3, (Object) null);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: i */
    public d getDefaultState() {
        return new d((File) null, (CharSequence) null, (CharSequence) null, (CharSequence) null, (CharSequence) null, false, 63, (DefaultConstructorMarker) null);
    }

    public void onHandleError(@NotNull com.sumsub.sns.core.data.model.n nVar) {
        a.a("SumSubPreviewSelfie", "Preview selfie error handling... " + nVar, (Throwable) null, 4, (Object) null);
        if (nVar instanceof n.c) {
            k();
        } else {
            super.onHandleError(nVar);
        }
    }

    /* access modifiers changed from: protected */
    public void onPrepared() {
        x.b(this.f35940o, v0.a(this), new e(this, (kotlin.coroutines.d<? super e>) null));
        SNSViewModel.updateState$default(this, false, new f(this, (kotlin.coroutines.d<? super f>) null), 1, (Object) null);
        onLoad();
    }

    /* access modifiers changed from: protected */
    public Object a(com.sumsub.sns.core.data.model.g gVar, com.sumsub.sns.core.data.model.e eVar, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        if (this.f35938m.e("KEY_FILE") == null) {
            a(gVar);
        } else {
            showProgress(false);
            a(true);
        }
        return Unit.f39065a;
    }

    public void a(boolean z10) {
        SNSViewModel.updateState$default(this, false, new h(z10, (kotlin.coroutines.d<? super h>) null), 1, (Object) null);
    }

    public void a(int i10) {
        k();
    }

    public final void a(File file, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("onHandleVideoSelfie. File - ");
        sb2.append(file != null ? file.getAbsolutePath() : null);
        sb2.append(", Phrase size - ");
        sb2.append(str != null ? Integer.valueOf(str.length()) : null);
        a.a("SumSubPreviewSelfie", sb2.toString(), (Throwable) null, 4, (Object) null);
        if (file != null) {
            if (!(str == null || str.length() == 0)) {
                this.f35938m.j("KEY_FILE", file);
                this.f35938m.j("KEY_PHRASE", str);
                showProgress(false);
                a(true);
                return;
            }
        }
        if (this.f35940o.getValue() == null) {
            SNSViewModel.finish$default(this, o.a.f33519a, (Object) null, (Long) null, 6, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void a(Object obj) {
        a.a("SumSubPreviewSelfie", "Video Selfie uploaded successful. Document is " + e().getType(), (Throwable) null, 4, (Object) null);
        a(e());
    }

    /* access modifiers changed from: private */
    public final void a(Exception exc) {
        a.a("SumSubPreviewSelfie", "An error while uploading video selfie", exc);
        showProgress(false);
        SNSViewModel.throwError$default(this, exc, (Object) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void a(com.sumsub.sns.core.data.model.g gVar) {
        if (gVar == null) {
            a.a("SumSubPreviewSelfie", "applicant null!", (Throwable) null, 4, (Object) null);
            wg.a.b(com.sumsub.log.a.f32454a.a(LoggerType.KIBANA), "SumSubPreviewSelfie", "applicant null!", (Throwable) null, 4, (Object) null);
            return;
        }
        g.c.a a10 = gVar.a(e().getType());
        a.a("SumSubPreviewSelfie", "showPicker: docSet=" + a10, (Throwable) null, 4, (Object) null);
        if (Intrinsics.a(a10 != null ? a10.r() : null, VideoRequiredType.Enabled.getValue())) {
            a.a("SumSubPreviewSelfie", "showPicker: show video selfie", (Throwable) null, 4, (Object) null);
            fireEvent(new b(new C0631c(e().getType().c(), f())));
        }
    }
}
