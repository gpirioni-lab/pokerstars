package com.sumsub.sns.presentation.screen.preview.photo;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Spanned;
import androidx.lifecycle.v0;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.sumsub.log.LoggerType;
import com.sumsub.ml.core.c;
import com.sumsub.sns.core.analytics.GlobalStatePayload;
import com.sumsub.sns.core.common.l0;
import com.sumsub.sns.core.common.o;
import com.sumsub.sns.core.data.listener.SNSEvent;
import com.sumsub.sns.core.data.listener.SNSEventHandler;
import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.data.model.IdentitySide;
import com.sumsub.sns.core.data.model.g;
import com.sumsub.sns.core.data.model.n;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.domain.m;
import com.sumsub.sns.presentation.screen.preview.b;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import ln.m0;
import ln.m2;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 q2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000b\f\u0005r!\u00110st\r\\aB[\u0012\u0006\u0010f\u001a\u00020e\u0012\u0006\u0010h\u001a\u00020g\u0012\u0006\u0010j\u001a\u00020i\u0012\u0006\u0010l\u001a\u00020k\u0012\u0006\u0010C\u001a\u00020@\u0012\u0006\u0010G\u001a\u00020D\u0012\u0006\u0010K\u001a\u00020H\u0012\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020;0L\u0012\u0006\u0010n\u001a\u00020m¢\u0006\u0004\bo\u0010pJ\b\u0010\u0003\u001a\u00020\u0002H\u0014J\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\b\u001a\u00020\u0007H\u0014J\b\u0010\t\u001a\u00020\u0007H\u0015J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016J\u0010\u0010\u0005\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0013\u0010\u0011\u001a\u00020\u0007H@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0006J\u0012\u0010\f\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J'\u0010\f\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u001bJ\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001cJ\u0010\u0010!\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001dH\u0014J&\u0010\f\u001a\u00020\u001d2\u0014\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\u0006\u0010 \u001a\u00020\u001dH\u0014J\u0006\u0010#\u001a\u00020\u0007J\b\u0010$\u001a\u00020\u0007H\u0016J\b\u0010%\u001a\u00020\u0007H\u0004J\u000e\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fJ\u001d\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010&\u001a\u00020\nH@ø\u0001\u0000¢\u0006\u0004\b\f\u0010'J\u0010\u0010\f\u001a\u00020\u00072\b\u0010)\u001a\u0004\u0018\u00010(J\u0018\u0010\f\u001a\u00020+2\u0006\u0010*\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0014J\b\u0010,\u001a\u00020\u0007H\u0002J\u0010\u0010\u0005\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010\u0005\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u001c\u0010\f\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u001d2\n\u00100\u001a\u00060.j\u0002`/H\u0002J\b\u00101\u001a\u00020\u0007H\u0002J\u0010\u0010\u0011\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001dH\u0002J#\u0010\f\u001a\u00020\u00072\u000e\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010302H@ø\u0001\u0000¢\u0006\u0004\b\f\u00105J\u0019\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001d02H@ø\u0001\u0000¢\u0006\u0004\b!\u0010\u0006J\u0010\u0010\f\u001a\u00020\u00072\u0006\u00107\u001a\u000206H\u0002J!\u0010\f\u001a\b\u0012\u0004\u0012\u00020;0:2\u0006\u00109\u001a\u000208H@ø\u0001\u0000¢\u0006\u0004\b\f\u0010<J\u0013\u0010\f\u001a\u00020=H@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u0006J!\u0010\f\u001a\u00020=2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020;0:H@ø\u0001\u0000¢\u0006\u0004\b\f\u0010>J\u0014\u0010\f\u001a\u00020\u00072\n\u0010?\u001a\u00060.j\u0002`/H\u0002R\u0014\u0010C\u001a\u00020@8\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010K\u001a\u00020H8\u0002X\u0004¢\u0006\u0006\n\u0004\bI\u0010JR \u0010N\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020;0L8\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u0010MR+\u0010T\u001a\u00020O2\u0006\u0010P\u001a\u00020O8D@DX\u0002¢\u0006\u0012\n\u0004\b$\u0010Q\u001a\u0004\bI\u0010R\"\u0004\b\f\u0010SR7\u0010W\u001a\b\u0012\u0004\u0012\u00020\u0012022\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u0012028D@DX\u0002¢\u0006\u0012\n\u0004\b#\u0010Q\u001a\u0004\bA\u0010U\"\u0004\b\f\u0010VR+\u0010Z\u001a\u00020\n2\u0006\u0010P\u001a\u00020\n8B@BX\u0002¢\u0006\u0012\n\u0004\b%\u0010Q\u001a\u0004\bE\u0010X\"\u0004\b!\u0010YR+\u0010_\u001a\u00020[2\u0006\u0010P\u001a\u00020[8B@BX\u0002¢\u0006\u0012\n\u0004\b,\u0010Q\u001a\u0004\b\\\u0010]\"\u0004\b\f\u0010^R+\u0010d\u001a\u00020\u000f2\u0006\u0010P\u001a\u00020\u000f8B@BX\u0002¢\u0006\u0012\n\u0004\b`\u0010Q\u001a\u0004\ba\u0010b\"\u0004\b!\u0010c\u0002\u0004\n\u0002\b\u0019¨\u0006u"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel;", "Lcom/sumsub/sns/presentation/screen/preview/b;", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$f;", "k", "", "b", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "onLoad", "onPrepared", "", "show", "a", "h", "hasBack", "", "rotation", "d", "Lcom/sumsub/sns/core/data/model/m;", "result", "Lcom/sumsub/sns/core/data/model/n;", "error", "onHandleError", "Lcom/sumsub/sns/core/data/model/g;", "applicant", "Lcom/sumsub/sns/core/data/model/e;", "config", "(Lcom/sumsub/sns/core/data/model/g;Lcom/sumsub/sns/core/data/model/e;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "", "", "l", "sourceKey", "c", "map", "r", "q", "s", "isRetake", "(ZLkotlin/coroutines/d;)Ljava/lang/Object;", "Landroid/os/Parcelable;", "payload", "retake", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$e;", "t", "message", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "p", "", "Lcom/sumsub/sns/core/data/model/remote/k;", "idDocs", "(Ljava/util/List;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/model/r;", "mrtd", "Landroid/graphics/Bitmap;", "bitmap", "Lcom/sumsub/ml/core/c$a;", "Lcom/sumsub/ml/badphotos/models/a;", "(Landroid/graphics/Bitmap;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$Content;", "(Lcom/sumsub/ml/core/c$a;Lkotlin/coroutines/d;)Ljava/lang/Object;", "exception", "Lcom/sumsub/sns/core/data/source/extensions/a;", "m", "Lcom/sumsub/sns/core/data/source/extensions/a;", "extensions", "Lcom/sumsub/sns/domain/m;", "n", "Lcom/sumsub/sns/domain/m;", "uploadDocumentImagesUseCase", "Lcom/sumsub/sns/core/common/l0;", "o", "Lcom/sumsub/sns/core/common/l0;", "rotationDetector", "Lcom/sumsub/ml/core/c;", "Lcom/sumsub/ml/core/c;", "badPhotoDetector", "Lcom/sumsub/sns/core/data/model/IdentitySide;", "<set-?>", "Lcom/sumsub/sns/core/presentation/screen/base/a;", "()Lcom/sumsub/sns/core/data/model/IdentitySide;", "(Lcom/sumsub/sns/core/data/model/IdentitySide;)V", "side", "()Ljava/util/List;", "(Ljava/util/List;)V", "results", "()Z", "(Z)V", "showPhotoPickerOnStart", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$a;", "i", "()Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$a;", "(Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$a;)V", "analyticsPayload", "u", "j", "()I", "(I)V", "blockedAttemptCounter", "Lcom/sumsub/sns/core/data/model/Document;", "document", "Landroidx/lifecycle/n0;", "savedStateHandle", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "Lcom/sumsub/sns/core/domain/a;", "countriesUseCase", "<init>", "(Lcom/sumsub/sns/core/data/model/Document;Landroidx/lifecycle/n0;Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/dynamic/b;Lcom/sumsub/sns/core/data/source/extensions/a;Lcom/sumsub/sns/domain/m;Lcom/sumsub/sns/core/common/l0;Lcom/sumsub/ml/core/c;Lcom/sumsub/sns/core/domain/a;)V", "v", "Content", "f", "g", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public abstract class SNSPreviewPhotoDocumentViewModel extends com.sumsub.sns.presentation.screen.preview.b<f> {
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    public static final b f35606v = new b((DefaultConstructorMarker) null);

    /* renamed from: w  reason: collision with root package name */
    static final /* synthetic */ kotlin.reflect.l<Object>[] f35607w;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public final com.sumsub.sns.core.data.source.extensions.a f35608m;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public final com.sumsub.sns.domain.m f35609n;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public final l0 f35610o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final com.sumsub.ml.core.c<Bitmap, com.sumsub.ml.badphotos.models.a> f35611p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final com.sumsub.sns.core.presentation.screen.base.a f35612q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final com.sumsub.sns.core.presentation.screen.base.a f35613r;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final com.sumsub.sns.core.presentation.screen.base.a f35614s;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private final com.sumsub.sns.core.presentation.screen.base.a f35615t;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final com.sumsub.sns.core.presentation.screen.base.a f35616u;

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$sendLog$1", f = "SNSPreviewPhotoDocumentViewModel.kt", l = {}, m = "invokeSuspend")
    static final class a0 extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35632a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f35633b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Exception f35634c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a0(String str, Exception exc, kotlin.coroutines.d<? super a0> dVar) {
            super(2, dVar);
            this.f35633b = str;
            this.f35634c = exc;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((a0) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new a0(this.f35633b, this.f35634c, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f35632a == 0) {
                sk.u.b(obj);
                com.sumsub.log.a.f32454a.a(LoggerType.KIBANA).e("SNSPreviewPhotoDocumentViewModel", this.f35633b, this.f35634c);
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$b;", "", "", "DEGREES", "I", "", "KEY_IDENTITY_SIDE", "Ljava/lang/String;", "KEY_RESULTS", "MAX_PHOTO_DIMENSION", "QUARTER_DEGREES", "TAG", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$f;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$setImageRotation$1", f = "SNSPreviewPhotoDocumentViewModel.kt", l = {}, m = "invokeSuspend")
    static final class b0 extends kotlin.coroutines.jvm.internal.l implements Function2<f, kotlin.coroutines.d<? super f>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35635a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f35636b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f35637c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b0(int i10, kotlin.coroutines.d<? super b0> dVar) {
            super(2, dVar);
            this.f35637c = i10;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull f fVar, kotlin.coroutines.d<? super f> dVar) {
            return ((b0) create(fVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            b0 b0Var = new b0(this.f35637c, dVar);
            b0Var.f35636b = obj;
            return b0Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f35635a == 0) {
                sk.u.b(obj);
                return f.a((f) this.f35636b, (Bitmap) null, (File) null, this.f35637c, (j) null, false, false, (Content) null, 123, (Object) null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$c;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/r;", "a", "Lcom/sumsub/sns/core/data/model/r;", "b", "()Lcom/sumsub/sns/core/data/model/r;", "document", "<init>", "(Lcom/sumsub/sns/core/data/model/r;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements SNSViewModel.SNSViewModelEvent {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final com.sumsub.sns.core.data.model.r f35638a;

        public c(@NotNull com.sumsub.sns.core.data.model.r rVar) {
            this.f35638a = rVar;
        }

        @NotNull
        public final com.sumsub.sns.core.data.model.r b() {
            return this.f35638a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.a(this.f35638a, ((c) obj).f35638a);
        }

        public int hashCode() {
            return this.f35638a.hashCode();
        }

        @NotNull
        public String toString() {
            return "MRTDDocumentAction(document=" + this.f35638a + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$f;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$showContent$1", f = "SNSPreviewPhotoDocumentViewModel.kt", l = {}, m = "invokeSuspend")
    static final class c0 extends kotlin.coroutines.jvm.internal.l implements Function2<f, kotlin.coroutines.d<? super f>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35639a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f35640b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f35641c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c0(boolean z10, kotlin.coroutines.d<? super c0> dVar) {
            super(2, dVar);
            this.f35641c = z10;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull f fVar, kotlin.coroutines.d<? super f> dVar) {
            return ((c0) create(fVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            c0 c0Var = new c0(this.f35641c, dVar);
            c0Var.f35640b = obj;
            return c0Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f35639a == 0) {
                sk.u.b(obj);
                return f.a((f) this.f35640b, (Bitmap) null, (File) null, 0, (j) null, false, this.f35641c, (Content) null, 95, (Object) null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$d;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "Landroid/os/Parcelable;", "<init>", "()V", "a", "b", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$d$a;", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$d$b;", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static abstract class d implements SNSViewModel.SNSViewModelEvent, Parcelable {

        @Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$d$a;", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$d;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$e;", "a", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$e;", "b", "()Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$e;", "pickerRequest", "<init>", "(Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$e;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
        public static final class a extends d {
            @NotNull
            public static final Parcelable.Creator<a> CREATOR = new C0618a();
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final e f35642a;

            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
            /* renamed from: com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$d$a$a  reason: collision with other inner class name */
            public static final class C0618a implements Parcelable.Creator<a> {
                @NotNull
                /* renamed from: a */
                public final a createFromParcel(@NotNull Parcel parcel) {
                    return new a(e.CREATOR.createFromParcel(parcel));
                }

                @NotNull
                /* renamed from: a */
                public final a[] newArray(int i10) {
                    return new a[i10];
                }
            }

            public a(@NotNull e eVar) {
                super((DefaultConstructorMarker) null);
                this.f35642a = eVar;
            }

            @NotNull
            public final e b() {
                return this.f35642a;
            }

            public int describeContents() {
                return 0;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.a(this.f35642a, ((a) obj).f35642a);
            }

            public int hashCode() {
                return this.f35642a.hashCode();
            }

            @NotNull
            public String toString() {
                return "PhotoPickerRequestAction(pickerRequest=" + this.f35642a + ')';
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                this.f35642a.writeToParcel(parcel, i10);
            }
        }

        @Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$d$b;", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$d;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$e;", "a", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$e;", "b", "()Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$e;", "pickerRequest", "<init>", "(Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$e;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
        public static final class b extends d {
            @NotNull
            public static final Parcelable.Creator<b> CREATOR = new a();
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final e f35643a;

            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
            public static final class a implements Parcelable.Creator<b> {
                @NotNull
                /* renamed from: a */
                public final b createFromParcel(@NotNull Parcel parcel) {
                    return new b(e.CREATOR.createFromParcel(parcel));
                }

                @NotNull
                /* renamed from: a */
                public final b[] newArray(int i10) {
                    return new b[i10];
                }
            }

            public b(@NotNull e eVar) {
                super((DefaultConstructorMarker) null);
                this.f35643a = eVar;
            }

            @NotNull
            public final e b() {
                return this.f35643a;
            }

            public int describeContents() {
                return 0;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.a(this.f35643a, ((b) obj).f35643a);
            }

            public int hashCode() {
                return this.f35643a.hashCode();
            }

            @NotNull
            public String toString() {
                return "SelfieRequestAction(pickerRequest=" + this.f35643a + ')';
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                this.f35643a.writeToParcel(parcel, i10);
            }
        }

        private d() {
        }

        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$showPhoto$1", f = "SNSPreviewPhotoDocumentViewModel.kt", l = {236, 249, 255, 261, 266, 276, 284}, m = "invokeSuspend")
    static final class d0 extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f35644a;

        /* renamed from: b  reason: collision with root package name */
        int f35645b;

        /* renamed from: c  reason: collision with root package name */
        int f35646c;

        /* renamed from: d  reason: collision with root package name */
        int f35647d;

        /* renamed from: e  reason: collision with root package name */
        int f35648e;

        /* renamed from: f  reason: collision with root package name */
        private /* synthetic */ Object f35649f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ com.sumsub.sns.core.data.model.m f35650g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ SNSPreviewPhotoDocumentViewModel f35651h;

        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$f;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$showPhoto$1$1", f = "SNSPreviewPhotoDocumentViewModel.kt", l = {}, m = "invokeSuspend")
        static final class a extends kotlin.coroutines.jvm.internal.l implements Function2<f, kotlin.coroutines.d<? super f>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f35652a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ f f35653b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(f fVar, kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
                this.f35653b = fVar;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull f fVar, kotlin.coroutines.d<? super f> dVar) {
                return ((a) create(fVar, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new a(this.f35653b, dVar);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object unused = d.f();
                if (this.f35652a == 0) {
                    sk.u.b(obj);
                    return f.a(this.f35653b, (Bitmap) null, (File) null, 0, (j) null, false, true, (Content) null, 95, (Object) null);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$showPhoto$1$state$bitmap$1", f = "SNSPreviewPhotoDocumentViewModel.kt", l = {}, m = "invokeSuspend")
        static final class b extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f35654a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Throwable f35655b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(Throwable th2, kotlin.coroutines.d<? super b> dVar) {
                super(2, dVar);
                this.f35655b = th2;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
                return ((b) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new b(this.f35655b, dVar);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object unused = d.f();
                if (this.f35654a == 0) {
                    sk.u.b(obj);
                    com.sumsub.log.a.f32454a.a(LoggerType.KIBANA).e("SNSPreviewPhotoDocumentViewModel", "Can't decode PDF", this.f35655b);
                    return Unit.f39065a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H@"}, d2 = {"Lcom/sumsub/ml/core/c$a;", "Lcom/sumsub/ml/badphotos/models/a;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$showPhoto$1$state$photoQualityCheck$1", f = "SNSPreviewPhotoDocumentViewModel.kt", l = {261}, m = "invokeSuspend")
        static final class c extends kotlin.coroutines.jvm.internal.l implements Function1<kotlin.coroutines.d<? super c.a<com.sumsub.ml.badphotos.models.a>>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f35656a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ SNSPreviewPhotoDocumentViewModel f35657b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ Bitmap f35658c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c(SNSPreviewPhotoDocumentViewModel sNSPreviewPhotoDocumentViewModel, Bitmap bitmap, kotlin.coroutines.d<? super c> dVar) {
                super(1, dVar);
                this.f35657b = sNSPreviewPhotoDocumentViewModel;
                this.f35658c = bitmap;
            }

            /* renamed from: a */
            public final Object invoke(kotlin.coroutines.d<? super c.a<com.sumsub.ml.badphotos.models.a>> dVar) {
                return ((c) create(dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(@NotNull kotlin.coroutines.d<?> dVar) {
                return new c(this.f35657b, this.f35658c, dVar);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f35656a;
                if (i10 == 0) {
                    sk.u.b(obj);
                    SNSPreviewPhotoDocumentViewModel sNSPreviewPhotoDocumentViewModel = this.f35657b;
                    Bitmap bitmap = this.f35658c;
                    this.f35656a = 1;
                    obj = sNSPreviewPhotoDocumentViewModel.a(bitmap, (kotlin.coroutines.d<? super c.a<com.sumsub.ml.badphotos.models.a>>) this);
                    if (obj == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    sk.u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return obj;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d0(com.sumsub.sns.core.data.model.m mVar, SNSPreviewPhotoDocumentViewModel sNSPreviewPhotoDocumentViewModel, kotlin.coroutines.d<? super d0> dVar) {
            super(2, dVar);
            this.f35650g = mVar;
            this.f35651h = sNSPreviewPhotoDocumentViewModel;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((d0) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            d0 d0Var = new d0(this.f35650g, this.f35651h, dVar);
            d0Var.f35649f = obj;
            return d0Var;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v42, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v22, resolved type: ln.m0} */
        /* JADX WARNING: Code restructure failed: missing block: B:100:0x0275, code lost:
            r13 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.f((android.graphics.Bitmap) null, r15, r16, (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.j) null, r18, r19, r20, 40, (kotlin.jvm.internal.DefaultConstructorMarker) null);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:33:0x00e7, code lost:
            r0 = (android.graphics.Bitmap) r0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:35:0x00eb, code lost:
            r4 = r0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:58:0x015e, code lost:
            r0 = (android.graphics.Bitmap) r0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:65:0x0172, code lost:
            r0 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:66:0x0173, code lost:
            if (r0 == null) goto L_0x023b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:67:0x0175, code lost:
            r1 = r8.f35651h;
            r4 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.d0.c(r1, r0, (kotlin.coroutines.d<? super com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.d0.c>) null);
            r8.f35649f = r0;
            r8.f35648e = 4;
            r1 = com.sumsub.sns.core.presentation.base.SNSViewModel.runWithProgressIndicator$default(r1, 0, r4, r23, 1, (java.lang.Object) null);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:68:0x018b, code lost:
            if (r1 != r9) goto L_0x018e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:69:0x018d, code lost:
            return r9;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:70:0x018e, code lost:
            r1 = (com.sumsub.ml.core.c.a) r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:71:0x01a1, code lost:
            if ((com.sumsub.ff.a.f32415a.j().g() | com.sumsub.sns.core.common.b0.f33428a.isDebug()) == false) goto L_0x01ad;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:72:0x01a3, code lost:
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.a(r8.f35651h, (com.sumsub.sns.core.presentation.base.SNSViewModel.SNSViewModelEvent) new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.i(r1));
         */
        /* JADX WARNING: Code restructure failed: missing block: B:73:0x01ad, code lost:
            r2 = com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.g(r8.f35651h);
            r8.f35649f = r0;
            r8.f35644a = r1;
            r8.f35648e = 5;
            r2 = r2.a(r0, r8);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:74:0x01be, code lost:
            if (r2 != r9) goto L_0x01c1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:75:0x01c0, code lost:
            return r9;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:76:0x01c1, code lost:
            r4 = r0;
            r0 = r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:77:0x01c3, code lost:
            r1 = ((java.lang.Number) r2).intValue();
            r2 = el.c.b(((float) r1) / ((float) 90)) * 90;
            wg.a.a(com.sumsub.log.a.f32454a, "SNSPreviewPhotoDocumentViewModel", "Face rotation: " + r1 + ' ' + r2, (java.lang.Throwable) null, 4, (java.lang.Object) null);
            r3 = r8.f35650g.h();
            r1 = r8.f35651h;
            r8.f35649f = r4;
            r8.f35644a = r3;
            r8.f35645b = r2;
            r8.f35646c = 1;
            r8.f35647d = 0;
            r8.f35648e = 6;
            r0 = com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.a(r1, r0, (kotlin.coroutines.d) r8);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:78:0x0213, code lost:
            if (r0 != r9) goto L_0x0216;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:79:0x0215, code lost:
            return r9;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:80:0x0216, code lost:
            r16 = r2;
            r15 = r3;
            r14 = r4;
            r1 = 0;
            r2 = 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:81:0x021c, code lost:
            r20 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content) r0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:82:0x0228, code lost:
            if (r2 == 0) goto L_0x022d;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:83:0x022a, code lost:
            r18 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:84:0x022d, code lost:
            r18 = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:85:0x022f, code lost:
            if (r1 == 0) goto L_0x0234;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:86:0x0231, code lost:
            r19 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:87:0x0234, code lost:
            r19 = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:88:0x0236, code lost:
            r13 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.f(r14, r15, r16, (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.j) null, r18, r19, r20, 40, (kotlin.jvm.internal.DefaultConstructorMarker) null);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:89:0x023b, code lost:
            r3 = r8.f35650g.h();
            r0 = r8.f35651h;
            r8.f35649f = r3;
            r8.f35645b = 0;
            r8.f35646c = 0;
            r8.f35647d = 0;
            r8.f35648e = 7;
            r0 = com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.a(r0, (kotlin.coroutines.d) r8);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:90:0x0252, code lost:
            if (r0 != r9) goto L_0x0255;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:91:0x0254, code lost:
            return r9;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:92:0x0255, code lost:
            r15 = r3;
            r1 = 0;
            r2 = 0;
            r16 = 0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:93:0x025a, code lost:
            r20 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content) r0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:94:0x0267, code lost:
            if (r2 == 0) goto L_0x026c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:95:0x0269, code lost:
            r18 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:96:0x026c, code lost:
            r18 = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:97:0x026e, code lost:
            if (r1 == 0) goto L_0x0273;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:98:0x0270, code lost:
            r19 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:99:0x0273, code lost:
            r19 = false;
         */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r24) {
            /*
                r23 = this;
                r8 = r23
                java.lang.Object r9 = vk.d.f()
                int r0 = r8.f35648e
                r10 = 1
                r11 = 0
                r12 = 0
                switch(r0) {
                    case 0: goto L_0x0094;
                    case 1: goto L_0x0087;
                    case 2: goto L_0x006c;
                    case 3: goto L_0x0062;
                    case 4: goto L_0x0057;
                    case 5: goto L_0x0047;
                    case 6: goto L_0x002c;
                    case 7: goto L_0x0016;
                    default: goto L_0x000e;
                }
            L_0x000e:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L_0x0016:
                int r0 = r8.f35647d
                int r1 = r8.f35646c
                int r2 = r8.f35645b
                java.lang.Object r3 = r8.f35649f
                java.io.File r3 = (java.io.File) r3
                sk.u.b(r24)
                r16 = r2
                r15 = r3
                r2 = r1
                r1 = r0
                r0 = r24
                goto L_0x025a
            L_0x002c:
                int r0 = r8.f35647d
                int r1 = r8.f35646c
                int r2 = r8.f35645b
                java.lang.Object r3 = r8.f35644a
                java.io.File r3 = (java.io.File) r3
                java.lang.Object r4 = r8.f35649f
                android.graphics.Bitmap r4 = (android.graphics.Bitmap) r4
                sk.u.b(r24)
                r16 = r2
                r15 = r3
                r14 = r4
                r2 = r1
                r1 = r0
                r0 = r24
                goto L_0x021c
            L_0x0047:
                java.lang.Object r0 = r8.f35644a
                com.sumsub.ml.core.c$a r0 = (com.sumsub.ml.core.c.a) r0
                java.lang.Object r1 = r8.f35649f
                android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
                sk.u.b(r24)
                r2 = r24
                r4 = r1
                goto L_0x01c3
            L_0x0057:
                java.lang.Object r0 = r8.f35649f
                android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
                sk.u.b(r24)
                r1 = r24
                goto L_0x018e
            L_0x0062:
                sk.u.b(r24)     // Catch:{ all -> 0x0069 }
                r0 = r24
                goto L_0x015e
            L_0x0069:
                r0 = move-exception
                goto L_0x0161
            L_0x006c:
                int r0 = r8.f35647d
                int r1 = r8.f35646c
                int r2 = r8.f35645b
                java.lang.Object r3 = r8.f35644a
                java.io.File r3 = (java.io.File) r3
                java.lang.Object r4 = r8.f35649f
                android.graphics.Bitmap r4 = (android.graphics.Bitmap) r4
                sk.u.b(r24)
                r16 = r2
                r15 = r3
                r14 = r4
                r2 = r1
                r1 = r0
                r0 = r24
                goto L_0x012c
            L_0x0087:
                java.lang.Object r0 = r8.f35649f
                r1 = r0
                ln.m0 r1 = (ln.m0) r1
                sk.u.b(r24)     // Catch:{ all -> 0x0092 }
                r0 = r24
                goto L_0x00e7
            L_0x0092:
                r0 = move-exception
                goto L_0x00ed
            L_0x0094:
                sk.u.b(r24)
                java.lang.Object r0 = r8.f35649f
                r1 = r0
                ln.m0 r1 = (ln.m0) r1
                com.sumsub.sns.core.data.model.m r0 = r8.f35650g
                java.io.File r0 = r0.h()
                if (r0 == 0) goto L_0x00a9
                java.lang.String r0 = com.sumsub.sns.core.common.j0.a(r0)
                goto L_0x00aa
            L_0x00a9:
                r0 = r11
            L_0x00aa:
                com.sumsub.sns.core.data.model.m r2 = r8.f35650g
                java.io.File r2 = r2.h()
                if (r2 != 0) goto L_0x00ca
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$f r0 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$f
                r14 = 0
                r15 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r20 = 0
                r21 = 111(0x6f, float:1.56E-43)
                r22 = 0
                r13 = r0
                r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22)
                goto L_0x0279
            L_0x00ca:
                java.lang.String r2 = "application/pdf"
                boolean r0 = kotlin.jvm.internal.Intrinsics.a(r0, r2)
                r2 = 1920(0x780, float:2.69E-42)
                if (r0 == 0) goto L_0x014c
                com.sumsub.sns.core.data.model.m r0 = r8.f35650g     // Catch:{ all -> 0x0092 }
                java.io.File r0 = r0.h()     // Catch:{ all -> 0x0092 }
                if (r0 == 0) goto L_0x00ea
                r8.f35649f = r1     // Catch:{ all -> 0x0092 }
                r8.f35648e = r10     // Catch:{ all -> 0x0092 }
                java.lang.Object r0 = com.sumsub.sns.core.common.j0.b((java.io.File) r0, (int) r2, (kotlin.coroutines.d<? super android.graphics.Bitmap>) r8)     // Catch:{ all -> 0x0092 }
                if (r0 != r9) goto L_0x00e7
                return r9
            L_0x00e7:
                android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0     // Catch:{ all -> 0x0092 }
                goto L_0x00eb
            L_0x00ea:
                r0 = r11
            L_0x00eb:
                r4 = r0
                goto L_0x010a
            L_0x00ed:
                com.sumsub.log.a r2 = com.sumsub.log.a.f32454a
                java.lang.String r3 = r0.getMessage()
                if (r3 != 0) goto L_0x00f7
                java.lang.String r3 = ""
            L_0x00f7:
                java.lang.String r4 = "SNSPreviewPhotoDocumentViewModel"
                r2.e(r4, r3, r0)
                ln.m2 r2 = ln.m2.f43810a
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$d0$b r4 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$d0$b
                r4.<init>(r0, r11)
                r3 = 0
                r5 = 2
                r6 = 0
                ln.y1 unused = ln.k.d(r1, r2, r3, r4, r5, r6)
                r4 = r11
            L_0x010a:
                com.sumsub.sns.core.data.model.m r0 = r8.f35650g
                java.io.File r3 = r0.h()
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r0 = r8.f35651h
                r8.f35649f = r4
                r8.f35644a = r3
                r8.f35645b = r12
                r8.f35646c = r12
                r8.f35647d = r12
                r1 = 2
                r8.f35648e = r1
                java.lang.Object r0 = r0.a((kotlin.coroutines.d<? super com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content>) r8)
                if (r0 != r9) goto L_0x0126
                return r9
            L_0x0126:
                r15 = r3
                r14 = r4
                r1 = 0
                r2 = 0
                r16 = 0
            L_0x012c:
                r17 = 0
                r20 = r0
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content r20 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content) r20
                r21 = 40
                r22 = 0
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$f r0 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$f
                if (r2 == 0) goto L_0x013d
                r18 = 1
                goto L_0x013f
            L_0x013d:
                r18 = 0
            L_0x013f:
                if (r1 == 0) goto L_0x0144
                r19 = 1
                goto L_0x0146
            L_0x0144:
                r19 = 0
            L_0x0146:
                r13 = r0
                r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22)
                goto L_0x0279
            L_0x014c:
                com.sumsub.sns.core.data.model.m r0 = r8.f35650g     // Catch:{ all -> 0x0069 }
                java.io.File r0 = r0.h()     // Catch:{ all -> 0x0069 }
                if (r0 == 0) goto L_0x0172
                r1 = 3
                r8.f35648e = r1     // Catch:{ all -> 0x0069 }
                java.lang.Object r0 = com.sumsub.sns.core.common.j0.a((java.io.File) r0, (int) r2, (kotlin.coroutines.d<? super android.graphics.Bitmap>) r8)     // Catch:{ all -> 0x0069 }
                if (r0 != r9) goto L_0x015e
                return r9
            L_0x015e:
                android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0     // Catch:{ all -> 0x0069 }
                goto L_0x0173
            L_0x0161:
                boolean r1 = r0 instanceof java.lang.Exception
                if (r1 == 0) goto L_0x0168
                java.lang.Exception r0 = (java.lang.Exception) r0
                goto L_0x0169
            L_0x0168:
                r0 = r11
            L_0x0169:
                if (r0 == 0) goto L_0x0172
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r1 = r8.f35651h
                java.lang.String r2 = "Can't decode image"
                r1.a((java.lang.String) r2, (java.lang.Exception) r0)
            L_0x0172:
                r0 = r11
            L_0x0173:
                if (r0 == 0) goto L_0x023b
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r1 = r8.f35651h
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$d0$c r4 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$d0$c
                r4.<init>(r1, r0, r11)
                r8.f35649f = r0
                r2 = 4
                r8.f35648e = r2
                r2 = 0
                r6 = 1
                r7 = 0
                r5 = r23
                java.lang.Object r1 = com.sumsub.sns.core.presentation.base.SNSViewModel.runWithProgressIndicator$default(r1, r2, r4, r5, r6, r7)
                if (r1 != r9) goto L_0x018e
                return r9
            L_0x018e:
                com.sumsub.ml.core.c$a r1 = (com.sumsub.ml.core.c.a) r1
                com.sumsub.ff.a r2 = com.sumsub.ff.a.f32415a
                com.sumsub.ff.core.a r2 = r2.j()
                boolean r2 = r2.g()
                com.sumsub.sns.core.common.b0 r3 = com.sumsub.sns.core.common.b0.f33428a
                boolean r3 = r3.isDebug()
                r2 = r2 | r3
                if (r2 == 0) goto L_0x01ad
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r2 = r8.f35651h
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$i r3 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$i
                r3.<init>(r1)
                r2.fireEvent(r3)
            L_0x01ad:
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r2 = r8.f35651h
                com.sumsub.sns.core.common.l0 r2 = r2.f35610o
                r8.f35649f = r0
                r8.f35644a = r1
                r3 = 5
                r8.f35648e = r3
                java.lang.Object r2 = r2.a(r0, r8)
                if (r2 != r9) goto L_0x01c1
                return r9
            L_0x01c1:
                r4 = r0
                r0 = r1
            L_0x01c3:
                java.lang.Number r2 = (java.lang.Number) r2
                int r1 = r2.intValue()
                float r2 = (float) r1
                r3 = 90
                float r5 = (float) r3
                float r2 = r2 / r5
                int r2 = el.c.b(r2)
                int r2 = r2 * 90
                com.sumsub.log.a r13 = com.sumsub.log.a.f32454a
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r5 = "Face rotation: "
                r3.append(r5)
                r3.append(r1)
                r1 = 32
                r3.append(r1)
                r3.append(r2)
                java.lang.String r15 = r3.toString()
                r16 = 0
                r17 = 4
                r18 = 0
                java.lang.String r14 = "SNSPreviewPhotoDocumentViewModel"
                wg.a.a(r13, r14, r15, r16, r17, r18)
                com.sumsub.sns.core.data.model.m r1 = r8.f35650g
                java.io.File r3 = r1.h()
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r1 = r8.f35651h
                r8.f35649f = r4
                r8.f35644a = r3
                r8.f35645b = r2
                r8.f35646c = r10
                r8.f35647d = r12
                r5 = 6
                r8.f35648e = r5
                java.lang.Object r0 = r1.a((com.sumsub.ml.core.c.a<com.sumsub.ml.badphotos.models.a>) r0, (kotlin.coroutines.d<? super com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content>) r8)
                if (r0 != r9) goto L_0x0216
                return r9
            L_0x0216:
                r16 = r2
                r15 = r3
                r14 = r4
                r1 = 0
                r2 = 1
            L_0x021c:
                r17 = 0
                r20 = r0
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content r20 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content) r20
                r21 = 40
                r22 = 0
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$f r0 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$f
                if (r2 == 0) goto L_0x022d
                r18 = 1
                goto L_0x022f
            L_0x022d:
                r18 = 0
            L_0x022f:
                if (r1 == 0) goto L_0x0234
                r19 = 1
                goto L_0x0236
            L_0x0234:
                r19 = 0
            L_0x0236:
                r13 = r0
                r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22)
                goto L_0x0279
            L_0x023b:
                com.sumsub.sns.core.data.model.m r0 = r8.f35650g
                java.io.File r3 = r0.h()
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r0 = r8.f35651h
                r8.f35649f = r3
                r8.f35645b = r12
                r8.f35646c = r12
                r8.f35647d = r12
                r1 = 7
                r8.f35648e = r1
                java.lang.Object r0 = r0.a((kotlin.coroutines.d<? super com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content>) r8)
                if (r0 != r9) goto L_0x0255
                return r9
            L_0x0255:
                r15 = r3
                r1 = 0
                r2 = 0
                r16 = 0
            L_0x025a:
                r17 = 0
                r14 = 0
                r20 = r0
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content r20 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content) r20
                r21 = 40
                r22 = 0
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$f r0 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$f
                if (r2 == 0) goto L_0x026c
                r18 = 1
                goto L_0x026e
            L_0x026c:
                r18 = 0
            L_0x026e:
                if (r1 == 0) goto L_0x0273
                r19 = 1
                goto L_0x0275
            L_0x0273:
                r19 = 0
            L_0x0275:
                r13 = r0
                r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22)
            L_0x0279:
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r1 = r8.f35651h
                r1.showProgress(r12)
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r1 = r8.f35651h
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$d0$a r2 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$d0$a
                r2.<init>(r0, r11)
                com.sumsub.sns.core.presentation.base.SNSViewModel.updateState$default(r1, r12, r2, r10, r11)
                kotlin.Unit r0 = kotlin.Unit.f39065a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.d0.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel", f = "SNSPreviewPhotoDocumentViewModel.kt", l = {599}, m = "showPhotoPicker")
    static final class e0 extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f35664a;

        /* renamed from: b  reason: collision with root package name */
        boolean f35665b;

        /* renamed from: c  reason: collision with root package name */
        /* synthetic */ Object f35666c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ SNSPreviewPhotoDocumentViewModel f35667d;

        /* renamed from: e  reason: collision with root package name */
        int f35668e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e0(SNSPreviewPhotoDocumentViewModel sNSPreviewPhotoDocumentViewModel, kotlin.coroutines.d<? super e0> dVar) {
            super(dVar);
            this.f35667d = sNSPreviewPhotoDocumentViewModel;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f35666c = obj;
            this.f35668e |= Integer.MIN_VALUE;
            return this.f35667d.a(false, (kotlin.coroutines.d<? super Unit>) this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001e\b\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b/\u00100JW\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001J\t\u0010\u0011\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\u0015\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b*\u0010(R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u00061"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$f;", "Lcom/sumsub/sns/presentation/screen/preview/b$d;", "Landroid/graphics/Bitmap;", "bitmap", "Ljava/io/File;", "bitmapFile", "", "degree", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$j;", "warning", "", "rotationAvailable", "showContent", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$Content;", "content", "a", "", "toString", "hashCode", "", "other", "equals", "Landroid/graphics/Bitmap;", "h", "()Landroid/graphics/Bitmap;", "b", "Ljava/io/File;", "i", "()Ljava/io/File;", "c", "I", "k", "()I", "d", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$j;", "n", "()Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$j;", "e", "Z", "l", "()Z", "f", "m", "g", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$Content;", "j", "()Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$Content;", "<init>", "(Landroid/graphics/Bitmap;Ljava/io/File;ILcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$j;ZZLcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$Content;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class f extends b.d {

        /* renamed from: a  reason: collision with root package name */
        private final Bitmap f35669a;

        /* renamed from: b  reason: collision with root package name */
        private final File f35670b;

        /* renamed from: c  reason: collision with root package name */
        private final int f35671c;

        /* renamed from: d  reason: collision with root package name */
        private final j f35672d;

        /* renamed from: e  reason: collision with root package name */
        private final boolean f35673e;

        /* renamed from: f  reason: collision with root package name */
        private final boolean f35674f;

        /* renamed from: g  reason: collision with root package name */
        private final Content f35675g;

        public f() {
            this((Bitmap) null, (File) null, 0, (j) null, false, false, (Content) null, 127, (DefaultConstructorMarker) null);
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ f(android.graphics.Bitmap r7, java.io.File r8, int r9, com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.j r10, boolean r11, boolean r12, com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
            /*
                r6 = this;
                r15 = r14 & 1
                r0 = 0
                if (r15 == 0) goto L_0x0007
                r15 = r0
                goto L_0x0008
            L_0x0007:
                r15 = r7
            L_0x0008:
                r7 = r14 & 2
                if (r7 == 0) goto L_0x000e
                r1 = r0
                goto L_0x000f
            L_0x000e:
                r1 = r8
            L_0x000f:
                r7 = r14 & 4
                r8 = 0
                if (r7 == 0) goto L_0x0016
                r2 = 0
                goto L_0x0017
            L_0x0016:
                r2 = r9
            L_0x0017:
                r7 = r14 & 8
                if (r7 == 0) goto L_0x001d
                r3 = r0
                goto L_0x001e
            L_0x001d:
                r3 = r10
            L_0x001e:
                r7 = r14 & 16
                if (r7 == 0) goto L_0x0024
                r4 = 0
                goto L_0x0025
            L_0x0024:
                r4 = r11
            L_0x0025:
                r7 = r14 & 32
                if (r7 == 0) goto L_0x002b
                r5 = 0
                goto L_0x002c
            L_0x002b:
                r5 = r12
            L_0x002c:
                r7 = r14 & 64
                if (r7 == 0) goto L_0x0032
                r14 = r0
                goto L_0x0033
            L_0x0032:
                r14 = r13
            L_0x0033:
                r7 = r6
                r8 = r15
                r9 = r1
                r10 = r2
                r11 = r3
                r12 = r4
                r13 = r5
                r7.<init>(r8, r9, r10, r11, r12, r13, r14)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.f.<init>(android.graphics.Bitmap, java.io.File, int, com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$j, boolean, boolean, com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }

        public static /* synthetic */ f a(f fVar, Bitmap bitmap, File file, int i10, j jVar, boolean z10, boolean z11, Content content, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                bitmap = fVar.f35669a;
            }
            if ((i11 & 2) != 0) {
                file = fVar.f35670b;
            }
            File file2 = file;
            if ((i11 & 4) != 0) {
                i10 = fVar.f35671c;
            }
            int i12 = i10;
            if ((i11 & 8) != 0) {
                jVar = fVar.f35672d;
            }
            j jVar2 = jVar;
            if ((i11 & 16) != 0) {
                z10 = fVar.f35673e;
            }
            boolean z12 = z10;
            if ((i11 & 32) != 0) {
                z11 = fVar.f35674f;
            }
            boolean z13 = z11;
            if ((i11 & 64) != 0) {
                content = fVar.f35675g;
            }
            return fVar.a(bitmap, file2, i12, jVar2, z12, z13, content);
        }

        @NotNull
        public final f a(Bitmap bitmap, File file, int i10, j jVar, boolean z10, boolean z11, Content content) {
            return new f(bitmap, file, i10, jVar, z10, z11, content);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return Intrinsics.a(this.f35669a, fVar.f35669a) && Intrinsics.a(this.f35670b, fVar.f35670b) && this.f35671c == fVar.f35671c && Intrinsics.a(this.f35672d, fVar.f35672d) && this.f35673e == fVar.f35673e && this.f35674f == fVar.f35674f && Intrinsics.a(this.f35675g, fVar.f35675g);
        }

        public final Bitmap h() {
            return this.f35669a;
        }

        public int hashCode() {
            Bitmap bitmap = this.f35669a;
            int i10 = 0;
            int hashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
            File file = this.f35670b;
            int hashCode2 = (((hashCode + (file == null ? 0 : file.hashCode())) * 31) + this.f35671c) * 31;
            j jVar = this.f35672d;
            int hashCode3 = (hashCode2 + (jVar == null ? 0 : jVar.hashCode())) * 31;
            boolean z10 = this.f35673e;
            boolean z11 = true;
            if (z10) {
                z10 = true;
            }
            int i11 = (hashCode3 + (z10 ? 1 : 0)) * 31;
            boolean z12 = this.f35674f;
            if (!z12) {
                z11 = z12;
            }
            int i12 = (i11 + (z11 ? 1 : 0)) * 31;
            Content content = this.f35675g;
            if (content != null) {
                i10 = content.hashCode();
            }
            return i12 + i10;
        }

        public final File i() {
            return this.f35670b;
        }

        public final Content j() {
            return this.f35675g;
        }

        public final int k() {
            return this.f35671c;
        }

        public final boolean l() {
            return this.f35673e;
        }

        public final boolean m() {
            return this.f35674f;
        }

        public final j n() {
            return this.f35672d;
        }

        @NotNull
        public String toString() {
            return "SNSPreviewPhotoDocumentViewState(bitmap=" + this.f35669a + ", bitmapFile=" + this.f35670b + ", degree=" + this.f35671c + ", warning=" + this.f35672d + ", rotationAvailable=" + this.f35673e + ", showContent=" + this.f35674f + ", content=" + this.f35675g + ')';
        }

        public f(Bitmap bitmap, File file, int i10, j jVar, boolean z10, boolean z11, Content content) {
            this.f35669a = bitmap;
            this.f35670b = file;
            this.f35671c = i10;
            this.f35672d = jVar;
            this.f35673e = z10;
            this.f35674f = z11;
            this.f35675g = content;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$f;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$showPhotoPicker$2", f = "SNSPreviewPhotoDocumentViewModel.kt", l = {}, m = "invokeSuspend")
    static final class f0 extends kotlin.coroutines.jvm.internal.l implements Function2<f, kotlin.coroutines.d<? super f>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35676a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f35677b;

        f0(kotlin.coroutines.d<? super f0> dVar) {
            super(2, dVar);
        }

        /* renamed from: a */
        public final Object invoke(@NotNull f fVar, kotlin.coroutines.d<? super f> dVar) {
            return ((f0) create(fVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            f0 f0Var = new f0(dVar);
            f0Var.f35677b = obj;
            return f0Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f35676a == 0) {
                sk.u.b(obj);
                return f.a((f) this.f35677b, (Bitmap) null, (File) null, 0, (j) null, false, false, (Content) null, 95, (Object) null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u000e\b\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0014\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$g;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "a", "Ljava/lang/CharSequence;", "f", "()Ljava/lang/CharSequence;", "message", "b", "e", "buttonPositive", "c", "d", "buttonNegative", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class g implements SNSViewModel.SNSViewModelEvent {

        /* renamed from: a  reason: collision with root package name */
        private final CharSequence f35678a;

        /* renamed from: b  reason: collision with root package name */
        private final CharSequence f35679b;

        /* renamed from: c  reason: collision with root package name */
        private final CharSequence f35680c;

        public g(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
            this.f35678a = charSequence;
            this.f35679b = charSequence2;
            this.f35680c = charSequence3;
        }

        public final CharSequence d() {
            return this.f35680c;
        }

        public final CharSequence e() {
            return this.f35679b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return Intrinsics.a(this.f35678a, gVar.f35678a) && Intrinsics.a(this.f35679b, gVar.f35679b) && Intrinsics.a(this.f35680c, gVar.f35680c);
        }

        public final CharSequence f() {
            return this.f35678a;
        }

        public int hashCode() {
            CharSequence charSequence = this.f35678a;
            int i10 = 0;
            int hashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
            CharSequence charSequence2 = this.f35679b;
            int hashCode2 = (hashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
            CharSequence charSequence3 = this.f35680c;
            if (charSequence3 != null) {
                i10 = charSequence3.hashCode();
            }
            return hashCode2 + i10;
        }

        @NotNull
        public String toString() {
            return "ShowAnotherSideAction(message=" + this.f35678a + ", buttonPositive=" + this.f35679b + ", buttonNegative=" + this.f35680c + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$h;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/core/domain/model/c;", "a", "Lcom/sumsub/sns/core/domain/model/c;", "c", "()Lcom/sumsub/sns/core/domain/model/c;", "introParams", "Landroid/os/Parcelable;", "b", "Landroid/os/Parcelable;", "d", "()Landroid/os/Parcelable;", "payload", "<init>", "(Lcom/sumsub/sns/core/domain/model/c;Landroid/os/Parcelable;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class h implements SNSViewModel.SNSViewModelEvent {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final com.sumsub.sns.core.domain.model.c f35681a;

        /* renamed from: b  reason: collision with root package name */
        private final Parcelable f35682b;

        public h(@NotNull com.sumsub.sns.core.domain.model.c cVar, Parcelable parcelable) {
            this.f35681a = cVar;
            this.f35682b = parcelable;
        }

        @NotNull
        public final com.sumsub.sns.core.domain.model.c c() {
            return this.f35681a;
        }

        public final Parcelable d() {
            return this.f35682b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return Intrinsics.a(this.f35681a, hVar.f35681a) && Intrinsics.a(this.f35682b, hVar.f35682b);
        }

        public int hashCode() {
            int hashCode = this.f35681a.hashCode() * 31;
            Parcelable parcelable = this.f35682b;
            return hashCode + (parcelable == null ? 0 : parcelable.hashCode());
        }

        @NotNull
        public String toString() {
            return "ShowInstructions(introParams=" + this.f35681a + ", payload=" + this.f35682b + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$i;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/ml/core/c$a;", "Lcom/sumsub/ml/badphotos/models/a;", "a", "Lcom/sumsub/ml/core/c$a;", "b", "()Lcom/sumsub/ml/core/c$a;", "debugPhotoQualityResult", "<init>", "(Lcom/sumsub/ml/core/c$a;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class i implements SNSViewModel.SNSViewModelEvent {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final c.a<com.sumsub.ml.badphotos.models.a> f35683a;

        public i(@NotNull c.a<com.sumsub.ml.badphotos.models.a> aVar) {
            this.f35683a = aVar;
        }

        @NotNull
        public final c.a<com.sumsub.ml.badphotos.models.a> b() {
            return this.f35683a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof i) && Intrinsics.a(this.f35683a, ((i) obj).f35683a);
        }

        public int hashCode() {
            return this.f35683a.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShowPhotoAnalyzeDebugInfoAction(debugPhotoQualityResult=" + this.f35683a + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0016\b\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u001c\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\rR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0013\u0010\rR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u001c\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$j;", "", "", "toString", "", "hashCode", "other", "", "equals", "", "a", "Ljava/lang/CharSequence;", "i", "()Ljava/lang/CharSequence;", "title", "b", "h", "message", "c", "f", "buttonPrimary", "d", "g", "buttonSecondary", "e", "Z", "j", "()Z", "isFatal", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class j {

        /* renamed from: a  reason: collision with root package name */
        private final CharSequence f35684a;

        /* renamed from: b  reason: collision with root package name */
        private final CharSequence f35685b;

        /* renamed from: c  reason: collision with root package name */
        private final CharSequence f35686c;

        /* renamed from: d  reason: collision with root package name */
        private final CharSequence f35687d;

        /* renamed from: e  reason: collision with root package name */
        private final boolean f35688e;

        public j(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, boolean z10) {
            this.f35684a = charSequence;
            this.f35685b = charSequence2;
            this.f35686c = charSequence3;
            this.f35687d = charSequence4;
            this.f35688e = z10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return Intrinsics.a(this.f35684a, jVar.f35684a) && Intrinsics.a(this.f35685b, jVar.f35685b) && Intrinsics.a(this.f35686c, jVar.f35686c) && Intrinsics.a(this.f35687d, jVar.f35687d) && this.f35688e == jVar.f35688e;
        }

        public final CharSequence f() {
            return this.f35686c;
        }

        public final CharSequence g() {
            return this.f35687d;
        }

        public final CharSequence h() {
            return this.f35685b;
        }

        public int hashCode() {
            CharSequence charSequence = this.f35684a;
            int i10 = 0;
            int hashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
            CharSequence charSequence2 = this.f35685b;
            int hashCode2 = (hashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
            CharSequence charSequence3 = this.f35686c;
            int hashCode3 = (hashCode2 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31;
            CharSequence charSequence4 = this.f35687d;
            if (charSequence4 != null) {
                i10 = charSequence4.hashCode();
            }
            int i11 = (hashCode3 + i10) * 31;
            boolean z10 = this.f35688e;
            if (z10) {
                z10 = true;
            }
            return i11 + (z10 ? 1 : 0);
        }

        public final CharSequence i() {
            return this.f35684a;
        }

        public final boolean j() {
            return this.f35688e;
        }

        @NotNull
        public String toString() {
            return "WarningResult(title=" + this.f35684a + ", message=" + this.f35685b + ", buttonPrimary=" + this.f35686c + ", buttonSecondary=" + this.f35687d + ", isFatal=" + this.f35688e + ')';
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class k {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f35689a;

        static {
            int[] iArr = new int[IdentitySide.values().length];
            iArr[IdentitySide.Front.ordinal()] = 1;
            iArr[IdentitySide.Back.ordinal()] = 2;
            f35689a = iArr;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel", f = "SNSPreviewPhotoDocumentViewModel.kt", l = {501}, m = "analyzePhoto")
    static final class l extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f35690a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f35691b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ SNSPreviewPhotoDocumentViewModel f35692c;

        /* renamed from: d  reason: collision with root package name */
        int f35693d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        l(SNSPreviewPhotoDocumentViewModel sNSPreviewPhotoDocumentViewModel, kotlin.coroutines.d<? super l> dVar) {
            super(dVar);
            this.f35692c = sNSPreviewPhotoDocumentViewModel;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f35691b = obj;
            this.f35693d |= Integer.MIN_VALUE;
            return this.f35692c.a((Bitmap) null, (kotlin.coroutines.d<? super c.a<com.sumsub.ml.badphotos.models.a>>) this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel", f = "SNSPreviewPhotoDocumentViewModel.kt", l = {522, 523, 526, 530}, m = "getContent")
    static final class m extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f35694a;

        /* renamed from: b  reason: collision with root package name */
        Object f35695b;

        /* renamed from: c  reason: collision with root package name */
        Object f35696c;

        /* renamed from: d  reason: collision with root package name */
        Object f35697d;

        /* renamed from: e  reason: collision with root package name */
        /* synthetic */ Object f35698e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ SNSPreviewPhotoDocumentViewModel f35699f;

        /* renamed from: g  reason: collision with root package name */
        int f35700g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        m(SNSPreviewPhotoDocumentViewModel sNSPreviewPhotoDocumentViewModel, kotlin.coroutines.d<? super m> dVar) {
            super(dVar);
            this.f35699f = sNSPreviewPhotoDocumentViewModel;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f35698e = obj;
            this.f35700g |= Integer.MIN_VALUE;
            return this.f35699f.a((kotlin.coroutines.d<? super Content>) this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel", f = "SNSPreviewPhotoDocumentViewModel.kt", l = {539, 540, 545, 551, 559, 563, 569}, m = "getContent")
    static final class n extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f35701a;

        /* renamed from: b  reason: collision with root package name */
        Object f35702b;

        /* renamed from: c  reason: collision with root package name */
        Object f35703c;

        /* renamed from: d  reason: collision with root package name */
        float f35704d;

        /* renamed from: e  reason: collision with root package name */
        /* synthetic */ Object f35705e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ SNSPreviewPhotoDocumentViewModel f35706f;

        /* renamed from: g  reason: collision with root package name */
        int f35707g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        n(SNSPreviewPhotoDocumentViewModel sNSPreviewPhotoDocumentViewModel, kotlin.coroutines.d<? super n> dVar) {
            super(dVar);
            this.f35706f = sNSPreviewPhotoDocumentViewModel;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f35705e = obj;
            this.f35707g |= Integer.MIN_VALUE;
            return this.f35706f.a((c.a<com.sumsub.ml.badphotos.models.a>) null, (kotlin.coroutines.d<? super Content>) this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$onDataIsReadableClicked$1", f = "SNSPreviewPhotoDocumentViewModel.kt", l = {149, 155}, m = "invokeSuspend")
    static final class o extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35708a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SNSPreviewPhotoDocumentViewModel f35709b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f35710c;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f35711a;

            static {
                int[] iArr = new int[IdentitySide.values().length];
                iArr[IdentitySide.Front.ordinal()] = 1;
                iArr[IdentitySide.Back.ordinal()] = 2;
                f35711a = iArr;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        o(SNSPreviewPhotoDocumentViewModel sNSPreviewPhotoDocumentViewModel, int i10, kotlin.coroutines.d<? super o> dVar) {
            super(2, dVar);
            this.f35709b = sNSPreviewPhotoDocumentViewModel;
            this.f35710c = i10;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((o) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new o(this.f35709b, this.f35710c, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            g.c.a aVar;
            boolean z10;
            Object f10 = d.f();
            int i10 = this.f35708a;
            if (i10 == 0) {
                sk.u.b(obj);
                SNSEventHandler eventHandler = com.sumsub.sns.core.common.b0.f33428a.getEventHandler();
                if (eventHandler != null) {
                    eventHandler.onEvent(new SNSEvent.PhotoAccepted(this.f35709b.e().getType().c()));
                }
                this.f35709b.b(this.f35710c);
                com.sumsub.sns.core.data.source.dynamic.b c10 = this.f35709b.d();
                this.f35708a = 1;
                obj = ih.a.c(c10, (String) null, false, this, 3, (Object) null);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                sk.u.b(obj);
            } else if (i10 == 2) {
                sk.u.b(obj);
                return Unit.f39065a;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            com.sumsub.sns.core.data.model.g gVar = (com.sumsub.sns.core.data.model.g) ((com.sumsub.sns.core.data.source.dynamic.d) obj).d();
            if (gVar != null) {
                aVar = gVar.a(this.f35709b.e().getType());
            } else {
                aVar = null;
            }
            boolean z11 = false;
            if (aVar == null || !aVar.u()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                if (aVar != null && aVar.t()) {
                    z11 = true;
                }
                if (!z11) {
                    int i11 = a.f35711a[this.f35709b.o().ordinal()];
                    if (i11 == 1) {
                        SNSPreviewPhotoDocumentViewModel sNSPreviewPhotoDocumentViewModel = this.f35709b;
                        this.f35708a = 2;
                        if (sNSPreviewPhotoDocumentViewModel.d((kotlin.coroutines.d<? super Unit>) this) == f10) {
                            return f10;
                        }
                    } else if (i11 == 2) {
                        this.f35709b.p();
                    }
                    return Unit.f39065a;
                }
            }
            this.f35709b.p();
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/sumsub/sns/core/data/model/m;", "it", "", "a", "(Lcom/sumsub/sns/core/data/model/m;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
    static final class p extends kotlin.jvm.internal.t implements Function1<com.sumsub.sns.core.data.model.m, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.sumsub.sns.core.data.model.m f35712a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        p(com.sumsub.sns.core.data.model.m mVar) {
            super(1);
            this.f35712a = mVar;
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(@NotNull com.sumsub.sns.core.data.model.m mVar) {
            return Boolean.valueOf(mVar.k() == this.f35712a.k());
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$onDocumentSideAnswerClicked$1", f = "SNSPreviewPhotoDocumentViewModel.kt", l = {132}, m = "invokeSuspend")
    static final class q extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35713a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SNSPreviewPhotoDocumentViewModel f35714b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        q(SNSPreviewPhotoDocumentViewModel sNSPreviewPhotoDocumentViewModel, kotlin.coroutines.d<? super q> dVar) {
            super(2, dVar);
            this.f35714b = sNSPreviewPhotoDocumentViewModel;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((q) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new q(this.f35714b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f35713a;
            if (i10 == 0) {
                sk.u.b(obj);
                SNSPreviewPhotoDocumentViewModel sNSPreviewPhotoDocumentViewModel = this.f35714b;
                this.f35713a = 1;
                if (sNSPreviewPhotoDocumentViewModel.a(false, (kotlin.coroutines.d<? super Unit>) this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                sk.u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel", f = "SNSPreviewPhotoDocumentViewModel.kt", l = {382, 469}, m = "onDocumentsUploadedSuccess")
    static final class r extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f35715a;

        /* renamed from: b  reason: collision with root package name */
        Object f35716b;

        /* renamed from: c  reason: collision with root package name */
        /* synthetic */ Object f35717c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ SNSPreviewPhotoDocumentViewModel f35718d;

        /* renamed from: e  reason: collision with root package name */
        int f35719e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        r(SNSPreviewPhotoDocumentViewModel sNSPreviewPhotoDocumentViewModel, kotlin.coroutines.d<? super r> dVar) {
            super(dVar);
            this.f35718d = sNSPreviewPhotoDocumentViewModel;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f35717c = obj;
            this.f35719e |= Integer.MIN_VALUE;
            return this.f35718d.a((List<com.sumsub.sns.core.data.model.remote.k>) null, (kotlin.coroutines.d<? super Unit>) this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$onDocumentsUploadedSuccess$2", f = "SNSPreviewPhotoDocumentViewModel.kt", l = {409, 433, 442, 444, 449}, m = "invokeSuspend")
    static final class s extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35720a;

        /* renamed from: b  reason: collision with root package name */
        Object f35721b;

        /* renamed from: c  reason: collision with root package name */
        Object f35722c;

        /* renamed from: d  reason: collision with root package name */
        Object f35723d;

        /* renamed from: e  reason: collision with root package name */
        Object f35724e;

        /* renamed from: f  reason: collision with root package name */
        int f35725f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ List<com.sumsub.sns.core.data.model.remote.k> f35726g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ SNSPreviewPhotoDocumentViewModel f35727h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ List<com.sumsub.sns.core.data.model.remote.k> f35728i;

        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$f;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$onDocumentsUploadedSuccess$2$1", f = "SNSPreviewPhotoDocumentViewModel.kt", l = {}, m = "invokeSuspend")
        static final class a extends kotlin.coroutines.jvm.internal.l implements Function2<f, kotlin.coroutines.d<? super f>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f35729a;

            /* renamed from: b  reason: collision with root package name */
            /* synthetic */ Object f35730b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ j f35731c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(j jVar, kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
                this.f35731c = jVar;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull f fVar, kotlin.coroutines.d<? super f> dVar) {
                return ((a) create(fVar, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                a aVar = new a(this.f35731c, dVar);
                aVar.f35730b = obj;
                return aVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object unused = d.f();
                if (this.f35729a == 0) {
                    sk.u.b(obj);
                    return f.a((f) this.f35730b, (Bitmap) null, (File) null, 0, this.f35731c, false, false, (Content) null, 103, (Object) null);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/text/Spanned;", "it", "", "a", "(Landroid/text/Spanned;)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 7, 1})
        static final class b extends kotlin.jvm.internal.t implements Function1<Spanned, CharSequence> {

            /* renamed from: a  reason: collision with root package name */
            public static final b f35732a = new b();

            b() {
                super(1);
            }

            @NotNull
            /* renamed from: a */
            public final CharSequence invoke(@NotNull Spanned spanned) {
                return spanned;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        s(List<com.sumsub.sns.core.data.model.remote.k> list, SNSPreviewPhotoDocumentViewModel sNSPreviewPhotoDocumentViewModel, List<com.sumsub.sns.core.data.model.remote.k> list2, kotlin.coroutines.d<? super s> dVar) {
            super(2, dVar);
            this.f35726g = list;
            this.f35727h = sNSPreviewPhotoDocumentViewModel;
            this.f35728i = list2;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((s) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new s(this.f35726g, this.f35727h, this.f35728i, dVar);
        }

        /* JADX WARNING: Removed duplicated region for block: B:100:0x0295  */
        /* JADX WARNING: Removed duplicated region for block: B:106:0x02b1  */
        /* JADX WARNING: Removed duplicated region for block: B:112:0x02ce  */
        /* JADX WARNING: Removed duplicated region for block: B:113:0x02d3  */
        /* JADX WARNING: Removed duplicated region for block: B:120:0x02f7  */
        /* JADX WARNING: Removed duplicated region for block: B:121:0x02f9  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r27) {
            /*
                r26 = this;
                r0 = r26
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.f35725f
                r3 = 5
                r4 = 4
                r5 = 3
                r6 = 2
                r8 = 1
                r9 = 0
                if (r2 == 0) goto L_0x007e
                if (r2 == r8) goto L_0x0076
                if (r2 == r6) goto L_0x005b
                if (r2 == r5) goto L_0x0049
                if (r2 == r4) goto L_0x0037
                if (r2 != r3) goto L_0x002f
                int r1 = r0.f35720a
                java.lang.Object r2 = r0.f35723d
                java.lang.String r2 = (java.lang.String) r2
                java.lang.Object r3 = r0.f35722c
                android.text.Spanned r3 = (android.text.Spanned) r3
                java.lang.Object r4 = r0.f35721b
                java.lang.String r4 = (java.lang.String) r4
                sk.u.b(r27)
                r6 = r27
                goto L_0x02ec
            L_0x002f:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L_0x0037:
                int r2 = r0.f35720a
                java.lang.Object r4 = r0.f35722c
                android.text.Spanned r4 = (android.text.Spanned) r4
                java.lang.Object r5 = r0.f35721b
                java.lang.String r5 = (java.lang.String) r5
                sk.u.b(r27)
                r6 = r4
                r4 = r27
                goto L_0x02c9
            L_0x0049:
                int r2 = r0.f35720a
                java.lang.Object r4 = r0.f35722c
                android.text.Spanned r4 = (android.text.Spanned) r4
                java.lang.Object r5 = r0.f35721b
                java.lang.String r5 = (java.lang.String) r5
                sk.u.b(r27)
                r6 = r4
                r4 = r27
                goto L_0x02ad
            L_0x005b:
                int r2 = r0.f35720a
                java.lang.Object r6 = r0.f35724e
                com.sumsub.sns.core.data.source.dynamic.b$c r6 = (com.sumsub.sns.core.data.source.dynamic.b.c) r6
                java.lang.Object r10 = r0.f35723d
                java.lang.String r10 = (java.lang.String) r10
                java.lang.Object r11 = r0.f35722c
                com.sumsub.sns.core.data.source.extensions.a r11 = (com.sumsub.sns.core.data.source.extensions.a) r11
                java.lang.Object r12 = r0.f35721b
                java.lang.String r12 = (java.lang.String) r12
                sk.u.b(r27)
                r7 = r6
                r3 = r12
                r6 = r27
                goto L_0x0289
            L_0x0076:
                int r2 = r0.f35720a
                sk.u.b(r27)
                r10 = r27
                goto L_0x00b8
            L_0x007e:
                sk.u.b(r27)
                java.util.List<com.sumsub.sns.core.data.model.remote.k> r2 = r0.f35726g
                boolean r10 = r2 instanceof java.util.Collection
                if (r10 == 0) goto L_0x008e
                boolean r10 = r2.isEmpty()
                if (r10 == 0) goto L_0x008e
                goto L_0x00aa
            L_0x008e:
                java.util.Iterator r2 = r2.iterator()
            L_0x0092:
                boolean r10 = r2.hasNext()
                if (r10 == 0) goto L_0x00aa
                java.lang.Object r10 = r2.next()
                com.sumsub.sns.core.data.model.remote.k r10 = (com.sumsub.sns.core.data.model.remote.k) r10
                if (r10 == 0) goto L_0x00a5
                boolean r10 = r10.w()
                goto L_0x00a6
            L_0x00a5:
                r10 = 0
            L_0x00a6:
                if (r10 == 0) goto L_0x0092
                r2 = 1
                goto L_0x00ab
            L_0x00aa:
                r2 = 0
            L_0x00ab:
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r10 = r0.f35727h
                r0.f35720a = r2
                r0.f35725f = r8
                java.lang.Object r10 = r10.c((kotlin.coroutines.d<? super java.util.List<java.lang.String>>) r0)
                if (r10 != r1) goto L_0x00b8
                return r1
            L_0x00b8:
                java.util.List r10 = (java.util.List) r10
                r11 = 10
                if (r2 == 0) goto L_0x015f
                java.util.List<com.sumsub.sns.core.data.model.remote.k> r12 = r0.f35726g
                java.util.ArrayList r13 = new java.util.ArrayList
                r13.<init>()
                java.util.Iterator r12 = r12.iterator()
            L_0x00c9:
                boolean r14 = r12.hasNext()
                if (r14 == 0) goto L_0x00e3
                java.lang.Object r14 = r12.next()
                com.sumsub.sns.core.data.model.remote.k r14 = (com.sumsub.sns.core.data.model.remote.k) r14
                if (r14 == 0) goto L_0x00dc
                java.util.List r14 = r14.j()
                goto L_0x00dd
            L_0x00dc:
                r14 = r9
            L_0x00dd:
                if (r14 == 0) goto L_0x00c9
                r13.add(r14)
                goto L_0x00c9
            L_0x00e3:
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r12 = r0.f35727h
                java.util.ArrayList r14 = new java.util.ArrayList
                r14.<init>()
                java.util.Iterator r13 = r13.iterator()
            L_0x00ee:
                boolean r15 = r13.hasNext()
                if (r15 == 0) goto L_0x0120
                java.lang.Object r15 = r13.next()
                java.util.List r15 = (java.util.List) r15
                java.util.ArrayList r7 = new java.util.ArrayList
                int r3 = kotlin.collections.s.u(r15, r11)
                r7.<init>(r3)
                java.util.Iterator r3 = r15.iterator()
            L_0x0107:
                boolean r15 = r3.hasNext()
                if (r15 == 0) goto L_0x011b
                java.lang.Object r15 = r3.next()
                java.lang.String r15 = (java.lang.String) r15
                java.lang.String r15 = r12.c((java.lang.String) r15)
                r7.add(r15)
                goto L_0x0107
            L_0x011b:
                boolean unused = kotlin.collections.w.z(r14, r7)
                r3 = 5
                goto L_0x00ee
            L_0x0120:
                java.util.Set r3 = kotlin.collections.z.X0(r14)
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r7 = r0.f35727h
                java.util.ArrayList r12 = new java.util.ArrayList
                int r13 = kotlin.collections.s.u(r3, r11)
                r12.<init>(r13)
                java.util.Iterator r3 = r3.iterator()
            L_0x0133:
                boolean r13 = r3.hasNext()
                if (r13 == 0) goto L_0x0159
                java.lang.Object r13 = r3.next()
                java.lang.String r13 = (java.lang.String) r13
                com.sumsub.sns.core.data.model.e r14 = r7.getConfig()
                if (r14 == 0) goto L_0x0155
                java.util.Map r14 = com.sumsub.sns.core.data.model.f.j(r14)
                if (r14 == 0) goto L_0x0155
                java.lang.Object r14 = r14.get(r13)
                java.lang.String r14 = (java.lang.String) r14
                if (r14 != 0) goto L_0x0154
                goto L_0x0155
            L_0x0154:
                r13 = r14
            L_0x0155:
                r12.add(r13)
                goto L_0x0133
            L_0x0159:
                java.util.List r3 = kotlin.collections.z.M0(r12, r8)
                goto L_0x01fd
            L_0x015f:
                java.util.List<com.sumsub.sns.core.data.model.remote.k> r3 = r0.f35726g
                java.util.ArrayList r7 = new java.util.ArrayList
                r7.<init>()
                java.util.Iterator r3 = r3.iterator()
            L_0x016a:
                boolean r12 = r3.hasNext()
                if (r12 == 0) goto L_0x0184
                java.lang.Object r12 = r3.next()
                com.sumsub.sns.core.data.model.remote.k r12 = (com.sumsub.sns.core.data.model.remote.k) r12
                if (r12 == 0) goto L_0x017d
                java.util.List r12 = r12.u()
                goto L_0x017e
            L_0x017d:
                r12 = r9
            L_0x017e:
                if (r12 == 0) goto L_0x016a
                r7.add(r12)
                goto L_0x016a
            L_0x0184:
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r3 = r0.f35727h
                java.util.ArrayList r12 = new java.util.ArrayList
                r12.<init>()
                java.util.Iterator r7 = r7.iterator()
            L_0x018f:
                boolean r13 = r7.hasNext()
                if (r13 == 0) goto L_0x01c0
                java.lang.Object r13 = r7.next()
                java.util.List r13 = (java.util.List) r13
                java.util.ArrayList r14 = new java.util.ArrayList
                int r15 = kotlin.collections.s.u(r13, r11)
                r14.<init>(r15)
                java.util.Iterator r13 = r13.iterator()
            L_0x01a8:
                boolean r15 = r13.hasNext()
                if (r15 == 0) goto L_0x01bc
                java.lang.Object r15 = r13.next()
                java.lang.String r15 = (java.lang.String) r15
                java.lang.String r15 = r3.d((java.lang.String) r15)
                r14.add(r15)
                goto L_0x01a8
            L_0x01bc:
                boolean unused = kotlin.collections.w.z(r12, r14)
                goto L_0x018f
            L_0x01c0:
                java.util.Set r3 = kotlin.collections.z.X0(r12)
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r7 = r0.f35727h
                java.util.ArrayList r12 = new java.util.ArrayList
                int r13 = kotlin.collections.s.u(r3, r11)
                r12.<init>(r13)
                java.util.Iterator r3 = r3.iterator()
            L_0x01d3:
                boolean r13 = r3.hasNext()
                if (r13 == 0) goto L_0x01f9
                java.lang.Object r13 = r3.next()
                java.lang.String r13 = (java.lang.String) r13
                com.sumsub.sns.core.data.model.e r14 = r7.getConfig()
                if (r14 == 0) goto L_0x01f5
                java.util.Map r14 = com.sumsub.sns.core.data.model.f.o(r14)
                if (r14 == 0) goto L_0x01f5
                java.lang.Object r14 = r14.get(r13)
                java.lang.String r14 = (java.lang.String) r14
                if (r14 != 0) goto L_0x01f4
                goto L_0x01f5
            L_0x01f4:
                r13 = r14
            L_0x01f5:
                r12.add(r13)
                goto L_0x01d3
            L_0x01f9:
                java.util.List r3 = kotlin.collections.z.M0(r12, r8)
            L_0x01fd:
                java.lang.Object r3 = kotlin.collections.z.t0(r3)
                java.lang.String r3 = (java.lang.String) r3
                java.lang.String r16 = r3.toString()
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r3 = r0.f35727h
                java.util.ArrayList r7 = new java.util.ArrayList
                int r11 = kotlin.collections.s.u(r10, r11)
                r7.<init>(r11)
                java.util.Iterator r10 = r10.iterator()
            L_0x0216:
                boolean r11 = r10.hasNext()
                if (r11 == 0) goto L_0x023a
                java.lang.Object r11 = r10.next()
                java.lang.String r11 = (java.lang.String) r11
                com.sumsub.sns.core.data.source.extensions.a r12 = r3.f35608m
                java.lang.String r11 = com.sumsub.sns.core.data.model.p.b(r11)
                com.sumsub.sns.core.data.source.dynamic.b$c r13 = r3.getStrings()
                java.lang.CharSequence r11 = com.sumsub.sns.core.data.model.p.a(r11, r13, r9, r6, r9)
                android.text.Spanned r11 = r12.a(r11)
                r7.add(r11)
                goto L_0x0216
            L_0x023a:
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$s$b r23 = com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.s.b.f35732a
                r19 = 0
                r20 = 0
                r21 = 0
                r22 = 0
                r24 = 30
                r25 = 0
                java.lang.String r18 = "\n"
                r17 = r7
                java.lang.String r18 = kotlin.collections.z.r0(r17, r18, r19, r20, r21, r22, r23, r24, r25)
                r19 = 0
                r20 = 4
                r21 = 0
                java.lang.String r17 = "{docTypes}"
                java.lang.String r3 = kotlin.text.r.L(r16, r17, r18, r19, r20, r21)
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r7 = r0.f35727h
                com.sumsub.sns.core.data.source.extensions.a r11 = r7.f35608m
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r7 = r0.f35727h
                java.lang.String r7 = r7.f()
                java.lang.String r10 = com.sumsub.sns.core.data.model.p.b(r7)
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r7 = r0.f35727h
                com.sumsub.sns.core.data.source.dynamic.b$c r7 = r7.getStrings()
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r12 = r0.f35727h
                r0.f35721b = r3
                r0.f35722c = r11
                r0.f35723d = r10
                r0.f35724e = r7
                r0.f35720a = r2
                r0.f35725f = r6
                java.lang.String r6 = "sns_preview_photo_title"
                java.lang.Object r6 = r12.getString(r6, r0)
                if (r6 != r1) goto L_0x0289
                return r1
            L_0x0289:
                java.lang.CharSequence r6 = (java.lang.CharSequence) r6
                java.lang.CharSequence r6 = com.sumsub.sns.core.data.model.p.a(r10, r7, r6)
                android.text.Spanned r6 = r11.a(r6)
                if (r2 == 0) goto L_0x02b1
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r4 = r0.f35727h
                r0.f35721b = r3
                r0.f35722c = r6
                r0.f35723d = r9
                r0.f35724e = r9
                r0.f35720a = r2
                r0.f35725f = r5
                java.lang.String r5 = "sns_preview_idDocError_action_retake"
                java.lang.Object r4 = r4.getString(r5, r0)
                if (r4 != r1) goto L_0x02ac
                return r1
            L_0x02ac:
                r5 = r3
            L_0x02ad:
                java.lang.String r4 = (java.lang.String) r4
            L_0x02af:
                r3 = r6
                goto L_0x02cc
            L_0x02b1:
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r5 = r0.f35727h
                r0.f35721b = r3
                r0.f35722c = r6
                r0.f35723d = r9
                r0.f35724e = r9
                r0.f35720a = r2
                r0.f35725f = r4
                java.lang.String r4 = "sns_preview_idDocWarning_action_continue"
                java.lang.Object r4 = r5.getString(r4, r0)
                if (r4 != r1) goto L_0x02c8
                return r1
            L_0x02c8:
                r5 = r3
            L_0x02c9:
                java.lang.String r4 = (java.lang.String) r4
                goto L_0x02af
            L_0x02cc:
                if (r2 == 0) goto L_0x02d3
                r11 = r3
                r13 = r4
                r12 = r5
                r14 = r9
                goto L_0x02f3
            L_0x02d3:
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r6 = r0.f35727h
                r0.f35721b = r5
                r0.f35722c = r3
                r0.f35723d = r4
                r0.f35720a = r2
                r7 = 5
                r0.f35725f = r7
                java.lang.String r7 = "sns_preview_idDocWarning_action_retake"
                java.lang.Object r6 = r6.getString(r7, r0)
                if (r6 != r1) goto L_0x02e9
                return r1
            L_0x02e9:
                r1 = r2
                r2 = r4
                r4 = r5
            L_0x02ec:
                java.lang.String r6 = (java.lang.String) r6
                r13 = r2
                r11 = r3
                r12 = r4
                r14 = r6
                r2 = r1
            L_0x02f3:
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$j r1 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$j
                if (r2 == 0) goto L_0x02f9
                r15 = 1
                goto L_0x02fa
            L_0x02f9:
                r15 = 0
            L_0x02fa:
                r10 = r1
                r10.<init>(r11, r12, r13, r14, r15)
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r2 = r0.f35727h
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$s$a r3 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$s$a
                r3.<init>(r1, r9)
                r1 = 0
                com.sumsub.sns.core.presentation.base.SNSViewModel.updateState$default(r2, r1, r3, r8, r9)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "Got warnings: "
                r1.append(r2)
                java.util.List<com.sumsub.sns.core.data.model.remote.k> r2 = r0.f35728i
                r1.append(r2)
                java.lang.String r2 = " for "
                r1.append(r2)
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r2 = r0.f35727h
                com.sumsub.sns.core.data.model.Document r2 = r2.e()
                com.sumsub.sns.core.data.model.DocumentType r2 = r2.getType()
                java.lang.String r2 = r2.c()
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                com.sumsub.log.a r2 = com.sumsub.log.a.f32454a
                com.sumsub.log.LoggerType[] r3 = new com.sumsub.log.LoggerType[r8]
                com.sumsub.log.LoggerType r4 = com.sumsub.log.LoggerType.KIBANA
                r5 = 0
                r3[r5] = r4
                com.sumsub.log.logger.Logger r2 = r2.a((com.sumsub.log.LoggerType[]) r3)
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                r3.<init>(r1)
                java.lang.String r4 = "SNSPreviewPhotoDocumentViewModel"
                r2.w(r4, r1, r3)
                kotlin.Unit r1 = kotlin.Unit.f39065a
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.s.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$onDocumentsUploadedSuccess$5", f = "SNSPreviewPhotoDocumentViewModel.kt", l = {}, m = "invokeSuspend")
    static final class t extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35733a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SNSPreviewPhotoDocumentViewModel f35734b;

        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$f;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$onDocumentsUploadedSuccess$5$1", f = "SNSPreviewPhotoDocumentViewModel.kt", l = {}, m = "invokeSuspend")
        static final class a extends kotlin.coroutines.jvm.internal.l implements Function2<f, kotlin.coroutines.d<? super f>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f35735a;

            /* renamed from: b  reason: collision with root package name */
            /* synthetic */ Object f35736b;

            a(kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
            }

            /* renamed from: a */
            public final Object invoke(@NotNull f fVar, kotlin.coroutines.d<? super f> dVar) {
                return ((a) create(fVar, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                a aVar = new a(dVar);
                aVar.f35736b = obj;
                return aVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object unused = d.f();
                if (this.f35735a == 0) {
                    sk.u.b(obj);
                    return f.a((f) this.f35736b, (Bitmap) null, (File) null, 0, (j) null, true, false, (Content) null, 103, (Object) null);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        t(SNSPreviewPhotoDocumentViewModel sNSPreviewPhotoDocumentViewModel, kotlin.coroutines.d<? super t> dVar) {
            super(2, dVar);
            this.f35734b = sNSPreviewPhotoDocumentViewModel;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((t) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new t(this.f35734b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f35733a == 0) {
                sk.u.b(obj);
                this.f35734b.a(false);
                SNSViewModel.updateState$default(this.f35734b, false, new a((kotlin.coroutines.d<? super a>) null), 1, (Object) null);
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$f;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$onPrepared$1", f = "SNSPreviewPhotoDocumentViewModel.kt", l = {113}, m = "invokeSuspend")
    static final class u extends kotlin.coroutines.jvm.internal.l implements Function2<f, kotlin.coroutines.d<? super f>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35737a;

        /* renamed from: b  reason: collision with root package name */
        int f35738b;

        /* renamed from: c  reason: collision with root package name */
        int f35739c;

        /* renamed from: d  reason: collision with root package name */
        int f35740d;

        /* renamed from: e  reason: collision with root package name */
        /* synthetic */ Object f35741e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ SNSPreviewPhotoDocumentViewModel f35742f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        u(SNSPreviewPhotoDocumentViewModel sNSPreviewPhotoDocumentViewModel, kotlin.coroutines.d<? super u> dVar) {
            super(2, dVar);
            this.f35742f = sNSPreviewPhotoDocumentViewModel;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull f fVar, kotlin.coroutines.d<? super f> dVar) {
            return ((u) create(fVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            u uVar = new u(this.f35742f, dVar);
            uVar.f35741e = obj;
            return uVar;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v3, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$f} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r14.f35740d
                r2 = 1
                r3 = 0
                if (r1 == 0) goto L_0x0024
                if (r1 != r2) goto L_0x001c
                int r0 = r14.f35739c
                int r1 = r14.f35738b
                int r4 = r14.f35737a
                java.lang.Object r5 = r14.f35741e
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$f r5 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.f) r5
                sk.u.b(r15)
                r7 = r4
                r4 = r5
                goto L_0x0043
            L_0x001c:
                java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r15.<init>(r0)
                throw r15
            L_0x0024:
                sk.u.b(r15)
                java.lang.Object r15 = r14.f35741e
                r5 = r15
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$f r5 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.f) r5
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r15 = r14.f35742f
                r14.f35741e = r5
                r14.f35737a = r3
                r14.f35738b = r3
                r14.f35739c = r3
                r14.f35740d = r2
                java.lang.Object r15 = r15.a((kotlin.coroutines.d<? super com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content>) r14)
                if (r15 != r0) goto L_0x003f
                return r0
            L_0x003f:
                r4 = r5
                r0 = 0
                r1 = 0
                r7 = 0
            L_0x0043:
                r8 = 0
                r6 = 0
                r5 = 0
                if (r1 == 0) goto L_0x004a
                r9 = 1
                goto L_0x004b
            L_0x004a:
                r9 = 0
            L_0x004b:
                if (r0 == 0) goto L_0x004f
                r10 = 1
                goto L_0x0050
            L_0x004f:
                r10 = 0
            L_0x0050:
                r11 = r15
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content r11 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content) r11
                r12 = 63
                r13 = 0
                com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$f r15 = com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.f.a(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                return r15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.u.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$onTakeAnotherDataClicked$1", f = "SNSPreviewPhotoDocumentViewModel.kt", l = {120}, m = "invokeSuspend")
    static final class v extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35743a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SNSPreviewPhotoDocumentViewModel f35744b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        v(SNSPreviewPhotoDocumentViewModel sNSPreviewPhotoDocumentViewModel, kotlin.coroutines.d<? super v> dVar) {
            super(2, dVar);
            this.f35744b = sNSPreviewPhotoDocumentViewModel;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((v) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new v(this.f35744b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f35743a;
            if (i10 == 0) {
                sk.u.b(obj);
                SNSPreviewPhotoDocumentViewModel sNSPreviewPhotoDocumentViewModel = this.f35744b;
                this.f35743a = 1;
                if (sNSPreviewPhotoDocumentViewModel.a(false, (kotlin.coroutines.d<? super Unit>) this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                sk.u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$onUploadDocuments$3", f = "SNSPreviewPhotoDocumentViewModel.kt", l = {357, 363}, m = "invokeSuspend")
    static final class w extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35745a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SNSPreviewPhotoDocumentViewModel f35746b;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        /* synthetic */ class a extends kotlin.jvm.internal.a implements Function2<Exception, kotlin.coroutines.d<? super Unit>, Object> {
            a(Object obj) {
                super(2, obj, SNSPreviewPhotoDocumentViewModel.class, "onDocumentsUploadedError", "onDocumentsUploadedError(Ljava/lang/Exception;)V", 4);
            }

            /* renamed from: a */
            public final Object invoke(@NotNull Exception exc, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
                return ((SNSPreviewPhotoDocumentViewModel) this.receiver).a(exc);
            }
        }

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        /* synthetic */ class b extends kotlin.jvm.internal.p implements Function2<List<? extends com.sumsub.sns.core.data.model.remote.k>, kotlin.coroutines.d<? super Unit>, Object> {
            b(Object obj) {
                super(2, obj, SNSPreviewPhotoDocumentViewModel.class, "onDocumentsUploadedSuccess", "onDocumentsUploadedSuccess(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            /* renamed from: a */
            public final Object invoke(@NotNull List<com.sumsub.sns.core.data.model.remote.k> list, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
                return ((SNSPreviewPhotoDocumentViewModel) this.receiver).a(list, dVar);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        w(SNSPreviewPhotoDocumentViewModel sNSPreviewPhotoDocumentViewModel, kotlin.coroutines.d<? super w> dVar) {
            super(2, dVar);
            this.f35746b = sNSPreviewPhotoDocumentViewModel;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((w) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new w(this.f35746b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f35745a;
            if (i10 == 0) {
                sk.u.b(obj);
                com.sumsub.sns.domain.m i11 = this.f35746b.f35609n;
                m.a aVar = new m.a(this.f35746b.e(), this.f35746b.c(), this.f35746b.m());
                this.f35745a = 1;
                obj = i11.b(aVar, this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                sk.u.b(obj);
            } else if (i10 == 2) {
                sk.u.b(obj);
                return Unit.f39065a;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a aVar2 = new a(this.f35746b);
            b bVar = new b(this.f35746b);
            this.f35745a = 2;
            if (com.sumsub.sns.core.domain.base.c.a((com.sumsub.sns.core.domain.model.a) obj, aVar2, bVar, this) == f10) {
                return f10;
            }
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$onWarningAccepted$1", f = "SNSPreviewPhotoDocumentViewModel.kt", l = {580}, m = "invokeSuspend")
    static final class x extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35747a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SNSPreviewPhotoDocumentViewModel f35748b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        x(SNSPreviewPhotoDocumentViewModel sNSPreviewPhotoDocumentViewModel, kotlin.coroutines.d<? super x> dVar) {
            super(2, dVar);
            this.f35748b = sNSPreviewPhotoDocumentViewModel;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((x) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new x(this.f35748b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f35747a;
            if (i10 == 0) {
                sk.u.b(obj);
                SNSPreviewPhotoDocumentViewModel sNSPreviewPhotoDocumentViewModel = this.f35748b;
                this.f35747a = 1;
                if (sNSPreviewPhotoDocumentViewModel.a(true, (kotlin.coroutines.d<? super Unit>) this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                sk.u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel", f = "SNSPreviewPhotoDocumentViewModel.kt", l = {484}, m = "prepareAvailableDocuments")
    static final class y extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f35749a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f35750b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ SNSPreviewPhotoDocumentViewModel f35751c;

        /* renamed from: d  reason: collision with root package name */
        int f35752d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        y(SNSPreviewPhotoDocumentViewModel sNSPreviewPhotoDocumentViewModel, kotlin.coroutines.d<? super y> dVar) {
            super(dVar);
            this.f35751c = sNSPreviewPhotoDocumentViewModel;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f35750b = obj;
            this.f35752d |= Integer.MIN_VALUE;
            return this.f35751c.c((kotlin.coroutines.d<? super List<String>>) this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel", f = "SNSPreviewPhotoDocumentViewModel.kt", l = {170, 171, 172}, m = "resolveBackSide$suspendImpl")
    static final class z extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f35753a;

        /* renamed from: b  reason: collision with root package name */
        Object f35754b;

        /* renamed from: c  reason: collision with root package name */
        Object f35755c;

        /* renamed from: d  reason: collision with root package name */
        /* synthetic */ Object f35756d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ SNSPreviewPhotoDocumentViewModel f35757e;

        /* renamed from: f  reason: collision with root package name */
        int f35758f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        z(SNSPreviewPhotoDocumentViewModel sNSPreviewPhotoDocumentViewModel, kotlin.coroutines.d<? super z> dVar) {
            super(dVar);
            this.f35757e = sNSPreviewPhotoDocumentViewModel;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f35756d = obj;
            this.f35758f |= Integer.MIN_VALUE;
            return SNSPreviewPhotoDocumentViewModel.d(this.f35757e, this);
        }
    }

    static {
        Class<SNSPreviewPhotoDocumentViewModel> cls = SNSPreviewPhotoDocumentViewModel.class;
        f35607w = new kotlin.reflect.l[]{n0.f(new kotlin.jvm.internal.y(cls, "side", "getSide()Lcom/sumsub/sns/core/data/model/IdentitySide;", 0)), n0.f(new kotlin.jvm.internal.y(cls, "results", "getResults()Ljava/util/List;", 0)), n0.f(new kotlin.jvm.internal.y(cls, "showPhotoPickerOnStart", "getShowPhotoPickerOnStart()Z", 0)), n0.f(new kotlin.jvm.internal.y(cls, "analyticsPayload", "getAnalyticsPayload()Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$AnalyticsPayload;", 0)), n0.f(new kotlin.jvm.internal.y(cls, "blockedAttemptCounter", "getBlockedAttemptCounter()I", 0))};
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SNSPreviewPhotoDocumentViewModel(@NotNull Document document, @NotNull androidx.lifecycle.n0 n0Var, @NotNull com.sumsub.sns.core.data.source.common.a aVar, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar, @NotNull com.sumsub.sns.core.data.source.extensions.a aVar2, @NotNull com.sumsub.sns.domain.m mVar, @NotNull l0 l0Var, @NotNull com.sumsub.ml.core.c<Bitmap, com.sumsub.ml.badphotos.models.a> cVar, @NotNull com.sumsub.sns.core.domain.a aVar3) {
        super(document, n0Var, aVar, bVar, aVar3);
        androidx.lifecycle.n0 n0Var2 = n0Var;
        this.f35608m = aVar2;
        this.f35609n = mVar;
        this.f35610o = l0Var;
        this.f35611p = cVar;
        this.f35612q = new com.sumsub.sns.core.presentation.screen.base.a(n0Var2, "KEY_IDENTITY_SIDE", IdentitySide.Front);
        this.f35613r = new com.sumsub.sns.core.presentation.screen.base.a(n0Var2, "KEY_RESULTS", r.j());
        this.f35614s = new com.sumsub.sns.core.presentation.screen.base.a(n0Var2, "showPhotoPickerOnStart", Boolean.TRUE);
        this.f35615t = new com.sumsub.sns.core.presentation.screen.base.a(n0Var2, "analyticsPayload", new a((String) null, (String) null, (Float) null, (Long) null, (Float) null, (Float) null, (Integer) null, (Integer) null, 255, (DefaultConstructorMarker) null));
        this.f35616u = new com.sumsub.sns.core.presentation.screen.base.a(n0Var2, "blockedAttemptCounter", 0);
    }

    private final boolean n() {
        return ((Boolean) this.f35614s.a(this, f35607w[2])).booleanValue();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0055  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void p() {
        /*
            r12 = this;
            r0 = 1
            r12.showProgress(r0)
            java.util.List r1 = r12.m()
            boolean r1 = r1.isEmpty()
            r2 = 0
            if (r1 == 0) goto L_0x001d
            com.sumsub.sns.core.common.o$b r4 = new com.sumsub.sns.core.common.o$b
            r4.<init>(r2)
            r5 = 0
            r6 = 0
            r7 = 6
            r8 = 0
            r3 = r12
            com.sumsub.sns.core.presentation.base.SNSViewModel.finish$default(r3, r4, r5, r6, r7, r8)
            return
        L_0x001d:
            java.util.List r1 = r12.m()
            int r1 = r1.size()
            if (r1 != r0) goto L_0x008d
            java.util.List r1 = r12.m()
            boolean r3 = r1 instanceof java.util.Collection
            if (r3 == 0) goto L_0x0036
            boolean r3 = r1.isEmpty()
            if (r3 == 0) goto L_0x0036
            goto L_0x0052
        L_0x0036:
            java.util.Iterator r1 = r1.iterator()
        L_0x003a:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x0052
            java.lang.Object r3 = r1.next()
            com.sumsub.sns.core.data.model.m r3 = (com.sumsub.sns.core.data.model.m) r3
            com.sumsub.sns.core.data.model.IdentitySide r3 = r3.k()
            if (r3 == 0) goto L_0x004e
            r3 = 1
            goto L_0x004f
        L_0x004e:
            r3 = 0
        L_0x004f:
            if (r3 == 0) goto L_0x003a
            goto L_0x0053
        L_0x0052:
            r0 = 0
        L_0x0053:
            if (r0 == 0) goto L_0x008d
            java.util.List r0 = r12.m()
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.s.u(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L_0x0068:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0086
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.sumsub.sns.core.data.model.m r3 = (com.sumsub.sns.core.data.model.m) r3
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 47
            r11 = 0
            com.sumsub.sns.core.data.model.m r2 = com.sumsub.sns.core.data.model.m.a(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r1.add(r2)
            goto L_0x0068
        L_0x0086:
            java.util.List r0 = kotlin.collections.z.V0(r1)
            r12.a((java.util.List<com.sumsub.sns.core.data.model.m>) r0)
        L_0x008d:
            ln.m0 r1 = androidx.lifecycle.v0.a(r12)
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$w r4 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$w
            r0 = 0
            r4.<init>(r12, r0)
            r2 = 0
            r3 = 0
            r5 = 3
            r6 = 0
            ln.y1 unused = ln.k.d(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.p():void");
    }

    private final void t() {
        com.sumsub.sns.core.analytics.b.f33346a.a(GlobalStatePayload.IdDocSubType, o().getValue());
    }

    /* access modifiers changed from: protected */
    public Object a(com.sumsub.sns.core.data.model.g gVar, com.sumsub.sns.core.data.model.e eVar, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        return a(this, gVar, eVar, dVar);
    }

    /* access modifiers changed from: protected */
    public Object b(@NotNull kotlin.coroutines.d<? super CharSequence> dVar) {
        return getString("sns_preview_photo_title", dVar);
    }

    /* access modifiers changed from: protected */
    public Object d(@NotNull kotlin.coroutines.d<? super Unit> dVar) {
        return d(this, dVar);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: k */
    public f getDefaultState() {
        return new f((Bitmap) null, (File) null, 0, (j) null, false, false, (Content) null, 127, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final Map<String, Object> l() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String l10 = i().l();
        if (l10 != null) {
            linkedHashMap.put("checkResult", l10);
        }
        String k10 = i().k();
        if (k10 != null) {
            linkedHashMap.put("checkModel", k10);
        }
        Float m10 = i().m();
        if (m10 != null) {
            linkedHashMap.put("checkScore", Float.valueOf(m10.floatValue()));
        }
        Long n10 = i().n();
        if (n10 != null) {
            linkedHashMap.put("checkTime", Long.valueOf(n10.longValue()));
        }
        Float p10 = i().p();
        if (p10 != null) {
            linkedHashMap.put("checkLowThreshold", Float.valueOf(p10.floatValue()));
        }
        Integer i10 = i().i();
        if (i10 != null) {
            linkedHashMap.put("checkBadAttempts", Integer.valueOf(i10.intValue()));
        }
        Integer j10 = i().j();
        if (j10 != null) {
            linkedHashMap.put("checkMaxBlockedAttempts", Integer.valueOf(j10.intValue()));
        }
        return linkedHashMap;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final List<com.sumsub.sns.core.data.model.m> m() {
        return (List) this.f35613r.a(this, f35607w[1]);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final IdentitySide o() {
        return (IdentitySide) this.f35612q.a(this, f35607w[0]);
    }

    public void onHandleError(@NotNull com.sumsub.sns.core.data.model.n nVar) {
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        wg.a.a(aVar, "SNSPreviewPhotoDocumentViewModel", "Preview photo error handling... " + nVar, (Throwable) null, 4, (Object) null);
        if (nVar instanceof n.c) {
            p();
        }
    }

    /* access modifiers changed from: protected */
    public void onLoad() {
        if (!m().isEmpty()) {
            b((com.sumsub.sns.core.data.model.m) z.t0(m()));
        } else {
            super.onLoad();
        }
    }

    /* access modifiers changed from: protected */
    public void onPrepared() {
        SNSViewModel.updateState$default(this, false, new u(this, (kotlin.coroutines.d<? super u>) null), 1, (Object) null);
    }

    public void q() {
        s();
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new x(this, (kotlin.coroutines.d<? super x>) null), 3, (Object) null);
    }

    public final void r() {
        a(e());
    }

    /* access modifiers changed from: protected */
    public final void s() {
        a(IdentitySide.Front);
        List V0 = z.V0(m());
        V0.clear();
        a((List<com.sumsub.sns.core.data.model.m>) V0);
    }

    private final void c(boolean z10) {
        this.f35614s.a(this, f35607w[2], Boolean.valueOf(z10));
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x008a A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00a2 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static /* synthetic */ java.lang.Object d(com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r7, kotlin.coroutines.d r8) {
        /*
            boolean r0 = r8 instanceof com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.z
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$z r0 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.z) r0
            int r1 = r0.f35758f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f35758f = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$z r0 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$z
            r0.<init>(r7, r8)
        L_0x0018:
            java.lang.Object r8 = r0.f35756d
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f35758f
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x0064
            if (r2 == r5) goto L_0x0054
            if (r2 == r4) goto L_0x0044
            if (r2 != r3) goto L_0x003c
            java.lang.Object r7 = r0.f35755c
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            java.lang.Object r1 = r0.f35754b
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.Object r0 = r0.f35753a
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r0 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel) r0
            sk.u.b(r8)
            goto L_0x00a7
        L_0x003c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0044:
            java.lang.Object r7 = r0.f35755c
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            java.lang.Object r2 = r0.f35754b
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r2 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel) r2
            java.lang.Object r4 = r0.f35753a
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r4 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel) r4
            sk.u.b(r8)
            goto L_0x0090
        L_0x0054:
            java.lang.Object r7 = r0.f35754b
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r7 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel) r7
            java.lang.Object r2 = r0.f35753a
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r2 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel) r2
            sk.u.b(r8)
            r6 = r8
            r8 = r7
            r7 = r2
            r2 = r6
            goto L_0x0078
        L_0x0064:
            sk.u.b(r8)
            r0.f35753a = r7
            r0.f35754b = r7
            r0.f35758f = r5
            java.lang.String r8 = "sns_prompt_doubleSide_text"
            java.lang.Object r8 = r7.getString(r8, r0)
            if (r8 != r1) goto L_0x0076
            return r1
        L_0x0076:
            r2 = r8
            r8 = r7
        L_0x0078:
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r0.f35753a = r7
            r0.f35754b = r8
            r0.f35755c = r2
            r0.f35758f = r4
            java.lang.String r4 = "sns_prompt_doubleSide_action_yes"
            java.lang.Object r4 = r7.getString(r4, r0)
            if (r4 != r1) goto L_0x008b
            return r1
        L_0x008b:
            r6 = r4
            r4 = r7
            r7 = r2
            r2 = r8
            r8 = r6
        L_0x0090:
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            r0.f35753a = r2
            r0.f35754b = r7
            r0.f35755c = r8
            r0.f35758f = r3
            java.lang.String r3 = "sns_prompt_doubleSide_action_no"
            java.lang.Object r0 = r4.getString(r3, r0)
            if (r0 != r1) goto L_0x00a3
            return r1
        L_0x00a3:
            r1 = r7
            r7 = r8
            r8 = r0
            r0 = r2
        L_0x00a7:
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$g r2 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$g
            r2.<init>(r1, r7, r8)
            r0.fireEvent(r2)
            kotlin.Unit r7 = kotlin.Unit.f39065a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.d(com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel, kotlin.coroutines.d):java.lang.Object");
    }

    private final a i() {
        return (a) this.f35615t.a(this, f35607w[3]);
    }

    private final int j() {
        return ((Number) this.f35616u.a(this, f35607w[4])).intValue();
    }

    public void h() {
        SNSEventHandler eventHandler = com.sumsub.sns.core.common.b0.f33428a.getEventHandler();
        if (eventHandler != null) {
            eventHandler.onEvent(new SNSEvent.PhotoDeclined(e().getType().c()));
        }
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new v(this, (kotlin.coroutines.d<? super v>) null), 3, (Object) null);
    }

    private final void c(int i10) {
        this.f35616u.a(this, f35607w[4], Integer.valueOf(i10));
    }

    public void b(boolean z10) {
        if (z10) {
            if (k.f35689a[o().ordinal()] == 1) {
                a(IdentitySide.Back);
            }
            t();
            y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new q(this, (kotlin.coroutines.d<? super q>) null), 3, (Object) null);
            return;
        }
        p();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String c(@NotNull String str) {
        com.sumsub.sns.core.data.model.e config = getConfig();
        return a(config != null ? com.sumsub.sns.core.data.model.f.j(config) : null, str);
    }

    @Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\b\b\u0018\u00002\u00020\u0001:\u0003#\n$BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b!\u0010\"JE\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006%"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$Content;", "", "", "title", "subtitle", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$Content$a;", "buttonPositive", "buttonNegative", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$Content$Icon;", "icon", "a", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/CharSequence;", "j", "()Ljava/lang/CharSequence;", "b", "i", "c", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$Content$a;", "g", "()Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$Content$a;", "d", "f", "e", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$Content$Icon;", "h", "()Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$Content$Icon;", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$Content$a;Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$Content$a;Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$Content$Icon;)V", "ButtonAction", "Icon", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class Content {

        /* renamed from: a  reason: collision with root package name */
        private final CharSequence f35617a;

        /* renamed from: b  reason: collision with root package name */
        private final CharSequence f35618b;

        /* renamed from: c  reason: collision with root package name */
        private final a f35619c;

        /* renamed from: d  reason: collision with root package name */
        private final a f35620d;

        /* renamed from: e  reason: collision with root package name */
        private final Icon f35621e;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$Content$ButtonAction;", "", "(Ljava/lang/String;I)V", "CONTINUE", "TRY_AGAIN", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public enum ButtonAction {
            CONTINUE,
            TRY_AGAIN
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$Content$Icon;", "", "(Ljava/lang/String;I)V", "WARNING", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public enum Icon {
            WARNING
        }

        @Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$Content$a;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$Content$ButtonAction;", "a", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$Content$ButtonAction;", "c", "()Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$Content$ButtonAction;", "action", "", "b", "Ljava/lang/CharSequence;", "d", "()Ljava/lang/CharSequence;", "text", "<init>", "(Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$Content$ButtonAction;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
        public static final class a {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final ButtonAction f35622a;

            /* renamed from: b  reason: collision with root package name */
            private final CharSequence f35623b;

            public a(@NotNull ButtonAction buttonAction, CharSequence charSequence) {
                this.f35622a = buttonAction;
                this.f35623b = charSequence;
            }

            @NotNull
            public final ButtonAction c() {
                return this.f35622a;
            }

            public final CharSequence d() {
                return this.f35623b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return this.f35622a == aVar.f35622a && Intrinsics.a(this.f35623b, aVar.f35623b);
            }

            public int hashCode() {
                int hashCode = this.f35622a.hashCode() * 31;
                CharSequence charSequence = this.f35623b;
                return hashCode + (charSequence == null ? 0 : charSequence.hashCode());
            }

            @NotNull
            public String toString() {
                return "ButtonDescription(action=" + this.f35622a + ", text=" + this.f35623b + ')';
            }
        }

        public Content() {
            this((CharSequence) null, (CharSequence) null, (a) null, (a) null, (Icon) null, 31, (DefaultConstructorMarker) null);
        }

        public Content(CharSequence charSequence, CharSequence charSequence2, a aVar, a aVar2, Icon icon) {
            this.f35617a = charSequence;
            this.f35618b = charSequence2;
            this.f35619c = aVar;
            this.f35620d = aVar2;
            this.f35621e = icon;
        }

        public static /* synthetic */ Content a(Content content, CharSequence charSequence, CharSequence charSequence2, a aVar, a aVar2, Icon icon, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                charSequence = content.f35617a;
            }
            if ((i10 & 2) != 0) {
                charSequence2 = content.f35618b;
            }
            CharSequence charSequence3 = charSequence2;
            if ((i10 & 4) != 0) {
                aVar = content.f35619c;
            }
            a aVar3 = aVar;
            if ((i10 & 8) != 0) {
                aVar2 = content.f35620d;
            }
            a aVar4 = aVar2;
            if ((i10 & 16) != 0) {
                icon = content.f35621e;
            }
            return content.a(charSequence, charSequence3, aVar3, aVar4, icon);
        }

        @NotNull
        public final Content a(CharSequence charSequence, CharSequence charSequence2, a aVar, a aVar2, Icon icon) {
            return new Content(charSequence, charSequence2, aVar, aVar2, icon);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Content)) {
                return false;
            }
            Content content = (Content) obj;
            return Intrinsics.a(this.f35617a, content.f35617a) && Intrinsics.a(this.f35618b, content.f35618b) && Intrinsics.a(this.f35619c, content.f35619c) && Intrinsics.a(this.f35620d, content.f35620d) && this.f35621e == content.f35621e;
        }

        public final a f() {
            return this.f35620d;
        }

        public final a g() {
            return this.f35619c;
        }

        public final Icon h() {
            return this.f35621e;
        }

        public int hashCode() {
            CharSequence charSequence = this.f35617a;
            int i10 = 0;
            int hashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
            CharSequence charSequence2 = this.f35618b;
            int hashCode2 = (hashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
            a aVar = this.f35619c;
            int hashCode3 = (hashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31;
            a aVar2 = this.f35620d;
            int hashCode4 = (hashCode3 + (aVar2 == null ? 0 : aVar2.hashCode())) * 31;
            Icon icon = this.f35621e;
            if (icon != null) {
                i10 = icon.hashCode();
            }
            return hashCode4 + i10;
        }

        public final CharSequence i() {
            return this.f35618b;
        }

        public final CharSequence j() {
            return this.f35617a;
        }

        @NotNull
        public String toString() {
            return "Content(title=" + this.f35617a + ", subtitle=" + this.f35618b + ", buttonPositive=" + this.f35619c + ", buttonNegative=" + this.f35620d + ", icon=" + this.f35621e + ')';
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ Content(java.lang.CharSequence r5, java.lang.CharSequence r6, com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.a r7, com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.a r8, com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.Icon r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
            /*
                r4 = this;
                r11 = r10 & 1
                r0 = 0
                if (r11 == 0) goto L_0x0007
                r11 = r0
                goto L_0x0008
            L_0x0007:
                r11 = r5
            L_0x0008:
                r5 = r10 & 2
                if (r5 == 0) goto L_0x000e
                r1 = r0
                goto L_0x000f
            L_0x000e:
                r1 = r6
            L_0x000f:
                r5 = r10 & 4
                if (r5 == 0) goto L_0x0015
                r2 = r0
                goto L_0x0016
            L_0x0015:
                r2 = r7
            L_0x0016:
                r5 = r10 & 8
                if (r5 == 0) goto L_0x001c
                r3 = r0
                goto L_0x001d
            L_0x001c:
                r3 = r8
            L_0x001d:
                r5 = r10 & 16
                if (r5 == 0) goto L_0x0023
                r10 = r0
                goto L_0x0024
            L_0x0023:
                r10 = r9
            L_0x0024:
                r5 = r4
                r6 = r11
                r7 = r1
                r8 = r2
                r9 = r3
                r5.<init>(r6, r7, r8, r9, r10)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.<init>(java.lang.CharSequence, java.lang.CharSequence, com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$a, com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$a, com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$Icon, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\b\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0015\u001a\u00020\u0010\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010 \u001a\u00020\b\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010(\u001a\u00020\b¢\u0006\u0004\b)\u0010*J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010 \u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010%\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010(\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b&\u0010\u001d\u001a\u0004\b'\u0010\u001f¨\u0006+"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$e;", "Landroid/os/Parcelable;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/model/Document;", "a", "Lcom/sumsub/sns/core/data/model/Document;", "f", "()Lcom/sumsub/sns/core/data/model/Document;", "document", "Lcom/sumsub/sns/core/data/model/IdentitySide;", "b", "Lcom/sumsub/sns/core/data/model/IdentitySide;", "j", "()Lcom/sumsub/sns/core/data/model/IdentitySide;", "side", "c", "Z", "g", "()Z", "gallery", "d", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "identityType", "e", "i", "retake", "<init>", "(Lcom/sumsub/sns/core/data/model/Document;Lcom/sumsub/sns/core/data/model/IdentitySide;ZLjava/lang/String;Z)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class e implements Parcelable {
        @NotNull
        public static final Parcelable.Creator<e> CREATOR = new a();
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Document f35659a;

        /* renamed from: b  reason: collision with root package name */
        private final IdentitySide f35660b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f35661c;

        /* renamed from: d  reason: collision with root package name */
        private final String f35662d;

        /* renamed from: e  reason: collision with root package name */
        private final boolean f35663e;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class a implements Parcelable.Creator<e> {
            @NotNull
            /* renamed from: a */
            public final e createFromParcel(@NotNull Parcel parcel) {
                return new e((Document) parcel.readParcelable(e.class.getClassLoader()), parcel.readInt() == 0 ? null : IdentitySide.valueOf(parcel.readString()), parcel.readInt() != 0, parcel.readString(), parcel.readInt() != 0);
            }

            @NotNull
            /* renamed from: a */
            public final e[] newArray(int i10) {
                return new e[i10];
            }
        }

        public e(@NotNull Document document, IdentitySide identitySide, boolean z10, String str, boolean z11) {
            this.f35659a = document;
            this.f35660b = identitySide;
            this.f35661c = z10;
            this.f35662d = str;
            this.f35663e = z11;
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Intrinsics.a(this.f35659a, eVar.f35659a) && this.f35660b == eVar.f35660b && this.f35661c == eVar.f35661c && Intrinsics.a(this.f35662d, eVar.f35662d) && this.f35663e == eVar.f35663e;
        }

        @NotNull
        public final Document f() {
            return this.f35659a;
        }

        public final boolean g() {
            return this.f35661c;
        }

        public final String h() {
            return this.f35662d;
        }

        public int hashCode() {
            int hashCode = this.f35659a.hashCode() * 31;
            IdentitySide identitySide = this.f35660b;
            int i10 = 0;
            int hashCode2 = (hashCode + (identitySide == null ? 0 : identitySide.hashCode())) * 31;
            boolean z10 = this.f35661c;
            boolean z11 = true;
            if (z10) {
                z10 = true;
            }
            int i11 = (hashCode2 + (z10 ? 1 : 0)) * 31;
            String str = this.f35662d;
            if (str != null) {
                i10 = str.hashCode();
            }
            int i12 = (i11 + i10) * 31;
            boolean z12 = this.f35663e;
            if (!z12) {
                z11 = z12;
            }
            return i12 + (z11 ? 1 : 0);
        }

        public final boolean i() {
            return this.f35663e;
        }

        public final IdentitySide j() {
            return this.f35660b;
        }

        @NotNull
        public String toString() {
            return "PickerRequest(document=" + this.f35659a + ", side=" + this.f35660b + ", gallery=" + this.f35661c + ", identityType=" + this.f35662d + ", retake=" + this.f35663e + ')';
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeParcelable(this.f35659a, i10);
            IdentitySide identitySide = this.f35660b;
            if (identitySide == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeString(identitySide.name());
            }
            parcel.writeInt(this.f35661c ? 1 : 0);
            parcel.writeString(this.f35662d);
            parcel.writeInt(this.f35663e ? 1 : 0);
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ e(Document document, IdentitySide identitySide, boolean z10, String str, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(document, identitySide, z10, (i10 & 8) != 0 ? null : str, (i10 & 16) != 0 ? false : z11);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00a9, code lost:
        r10 = r10.u();
     */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c(kotlin.coroutines.d<? super java.util.List<java.lang.String>> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.y
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$y r0 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.y) r0
            int r1 = r0.f35752d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f35752d = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$y r0 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$y
            r0.<init>(r9, r10)
        L_0x0018:
            r4 = r0
            java.lang.Object r10 = r4.f35750b
            java.lang.Object r0 = vk.d.f()
            int r1 = r4.f35752d
            r7 = 1
            if (r1 == 0) goto L_0x0036
            if (r1 != r7) goto L_0x002e
            java.lang.Object r0 = r4.f35749a
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r0 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel) r0
            sk.u.b(r10)
            goto L_0x004d
        L_0x002e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x0036:
            sk.u.b(r10)
            com.sumsub.sns.core.data.source.dynamic.b r1 = r9.d()
            r4.f35749a = r9
            r4.f35752d = r7
            r2 = 0
            r3 = 0
            r5 = 3
            r6 = 0
            java.lang.Object r10 = ih.a.c(r1, r2, r3, r4, r5, r6)
            if (r10 != r0) goto L_0x004c
            return r0
        L_0x004c:
            r0 = r9
        L_0x004d:
            com.sumsub.sns.core.data.source.dynamic.d r10 = (com.sumsub.sns.core.data.source.dynamic.d) r10
            java.lang.Object r10 = r10.d()
            com.sumsub.sns.core.data.model.g r10 = (com.sumsub.sns.core.data.model.g) r10
            if (r10 != 0) goto L_0x0073
            com.sumsub.log.a r10 = com.sumsub.log.a.f32454a
            com.sumsub.log.LoggerType[] r0 = new com.sumsub.log.LoggerType[r7]
            com.sumsub.log.LoggerType r1 = com.sumsub.log.LoggerType.KIBANA
            r2 = 0
            r0[r2] = r1
            com.sumsub.log.logger.Logger r3 = r10.a((com.sumsub.log.LoggerType[]) r0)
            r6 = 0
            r7 = 4
            r8 = 0
            java.lang.String r4 = "SNSPreviewPhotoDocumentViewModel"
            java.lang.String r5 = "applicant null!"
            wg.a.b(r3, r4, r5, r6, r7, r8)
            java.util.List r10 = kotlin.collections.r.j()
            return r10
        L_0x0073:
            com.sumsub.sns.core.data.model.Document r1 = r0.e()
            com.sumsub.sns.core.data.model.DocumentType r1 = r1.getType()
            java.util.List r10 = r10.b(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.s.u(r10, r2)
            r1.<init>(r2)
            java.util.Iterator r10 = r10.iterator()
        L_0x008e:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto L_0x00a2
            java.lang.Object r2 = r10.next()
            com.sumsub.sns.core.data.model.p r2 = (com.sumsub.sns.core.data.model.p) r2
            java.lang.String r2 = r2.h()
            r1.add(r2)
            goto L_0x008e
        L_0x00a2:
            com.sumsub.sns.core.data.model.e r10 = r0.getConfig()
            r2 = 0
            if (r10 == 0) goto L_0x00b8
            java.util.Map r10 = r10.u()
            if (r10 == 0) goto L_0x00b8
            java.lang.String r0 = r0.c()
            java.lang.Object r10 = r10.get(r0)
            goto L_0x00b9
        L_0x00b8:
            r10 = r2
        L_0x00b9:
            boolean r0 = r10 instanceof java.util.Map
            if (r0 == 0) goto L_0x00c0
            r2 = r10
            java.util.Map r2 = (java.util.Map) r2
        L_0x00c0:
            if (r2 == 0) goto L_0x00f4
            java.util.Set r10 = r2.keySet()
            if (r10 == 0) goto L_0x00f4
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r10 = r10.iterator()
        L_0x00d1:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto L_0x00e3
            java.lang.Object r2 = r10.next()
            boolean r3 = r2 instanceof java.lang.String
            if (r3 == 0) goto L_0x00d1
            r0.add(r2)
            goto L_0x00d1
        L_0x00e3:
            java.util.Set r10 = kotlin.collections.z.X0(r1)
            java.util.Set r10 = kotlin.collections.z.n0(r0, r10)
            if (r10 == 0) goto L_0x00f4
            java.util.List r10 = kotlin.collections.z.T0(r10)
            if (r10 == 0) goto L_0x00f4
            goto L_0x00f8
        L_0x00f4:
            java.util.List r10 = kotlin.collections.r.j()
        L_0x00f8:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.c(kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final void b(int i10) {
        T t10;
        boolean z10;
        int i11 = i10 % 360;
        if (i11 != 0) {
            try {
                Iterator<T> it = m().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        t10 = null;
                        break;
                    }
                    t10 = it.next();
                    if (((com.sumsub.sns.core.data.model.m) t10).k() == o()) {
                        z10 = true;
                        continue;
                    } else {
                        z10 = false;
                        continue;
                    }
                    if (z10) {
                        break;
                    }
                }
                com.sumsub.sns.core.data.model.m mVar = (com.sumsub.sns.core.data.model.m) t10;
                if (mVar != null) {
                    if (i11 <= 0) {
                        i11 += 360;
                    }
                    androidx.exifinterface.media.a aVar = new androidx.exifinterface.media.a(mVar.i());
                    aVar.d0("Orientation", String.valueOf(com.sumsub.sns.core.common.h.b(i11 + aVar.s())));
                    aVar.Y();
                }
            } catch (Exception e10) {
                a("Can't apply rotation", e10);
            }
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001b\b\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b3\u00104Jp\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0010\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0011\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0016\u001a\u00020\u000bHÖ\u0001J\u0019\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000bHÖ\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b)\u0010\"\u001a\u0004\b*\u0010$R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b+\u0010\"\u001a\u0004\b,\u0010$R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b1\u0010.\u001a\u0004\b2\u00100¨\u00065"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$a;", "Landroid/os/Parcelable;", "", "checkResult", "checkModel", "", "checkScore", "", "checkTime", "lowThreshold", "highThreshold", "", "checkBadAttempts", "checkMaxBlockedAttempts", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Long;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$a;", "toString", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "b", "k", "c", "Ljava/lang/Float;", "m", "()Ljava/lang/Float;", "d", "Ljava/lang/Long;", "n", "()Ljava/lang/Long;", "e", "p", "f", "o", "g", "Ljava/lang/Integer;", "i", "()Ljava/lang/Integer;", "h", "j", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Long;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Parcelable {
        @NotNull
        public static final Parcelable.Creator<a> CREATOR = new C0617a();

        /* renamed from: a  reason: collision with root package name */
        private final String f35624a;

        /* renamed from: b  reason: collision with root package name */
        private final String f35625b;

        /* renamed from: c  reason: collision with root package name */
        private final Float f35626c;

        /* renamed from: d  reason: collision with root package name */
        private final Long f35627d;

        /* renamed from: e  reason: collision with root package name */
        private final Float f35628e;

        /* renamed from: f  reason: collision with root package name */
        private final Float f35629f;

        /* renamed from: g  reason: collision with root package name */
        private final Integer f35630g;

        /* renamed from: h  reason: collision with root package name */
        private final Integer f35631h;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        /* renamed from: com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$a$a  reason: collision with other inner class name */
        public static final class C0617a implements Parcelable.Creator<a> {
            @NotNull
            /* renamed from: a */
            public final a createFromParcel(@NotNull Parcel parcel) {
                return new a(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
            }

            @NotNull
            /* renamed from: a */
            public final a[] newArray(int i10) {
                return new a[i10];
            }
        }

        public a() {
            this((String) null, (String) null, (Float) null, (Long) null, (Float) null, (Float) null, (Integer) null, (Integer) null, 255, (DefaultConstructorMarker) null);
        }

        public a(String str, String str2, Float f10, Long l10, Float f11, Float f12, Integer num, Integer num2) {
            this.f35624a = str;
            this.f35625b = str2;
            this.f35626c = f10;
            this.f35627d = l10;
            this.f35628e = f11;
            this.f35629f = f12;
            this.f35630g = num;
            this.f35631h = num2;
        }

        @NotNull
        public final a a(String str, String str2, Float f10, Long l10, Float f11, Float f12, Integer num, Integer num2) {
            return new a(str, str2, f10, l10, f11, f12, num, num2);
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f35624a, aVar.f35624a) && Intrinsics.a(this.f35625b, aVar.f35625b) && Intrinsics.a(this.f35626c, aVar.f35626c) && Intrinsics.a(this.f35627d, aVar.f35627d) && Intrinsics.a(this.f35628e, aVar.f35628e) && Intrinsics.a(this.f35629f, aVar.f35629f) && Intrinsics.a(this.f35630g, aVar.f35630g) && Intrinsics.a(this.f35631h, aVar.f35631h);
        }

        public int hashCode() {
            String str = this.f35624a;
            int i10 = 0;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f35625b;
            int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Float f10 = this.f35626c;
            int hashCode3 = (hashCode2 + (f10 == null ? 0 : f10.hashCode())) * 31;
            Long l10 = this.f35627d;
            int hashCode4 = (hashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
            Float f11 = this.f35628e;
            int hashCode5 = (hashCode4 + (f11 == null ? 0 : f11.hashCode())) * 31;
            Float f12 = this.f35629f;
            int hashCode6 = (hashCode5 + (f12 == null ? 0 : f12.hashCode())) * 31;
            Integer num = this.f35630g;
            int hashCode7 = (hashCode6 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.f35631h;
            if (num2 != null) {
                i10 = num2.hashCode();
            }
            return hashCode7 + i10;
        }

        public final Integer i() {
            return this.f35630g;
        }

        public final Integer j() {
            return this.f35631h;
        }

        public final String k() {
            return this.f35625b;
        }

        public final String l() {
            return this.f35624a;
        }

        public final Float m() {
            return this.f35626c;
        }

        public final Long n() {
            return this.f35627d;
        }

        public final Float p() {
            return this.f35628e;
        }

        @NotNull
        public String toString() {
            return "AnalyticsPayload(checkResult=" + this.f35624a + ", checkModel=" + this.f35625b + ", checkScore=" + this.f35626c + ", checkTime=" + this.f35627d + ", lowThreshold=" + this.f35628e + ", highThreshold=" + this.f35629f + ", checkBadAttempts=" + this.f35630g + ", checkMaxBlockedAttempts=" + this.f35631h + ')';
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeString(this.f35624a);
            parcel.writeString(this.f35625b);
            Float f10 = this.f35626c;
            if (f10 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeFloat(f10.floatValue());
            }
            Long l10 = this.f35627d;
            if (l10 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeLong(l10.longValue());
            }
            Float f11 = this.f35628e;
            if (f11 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeFloat(f11.floatValue());
            }
            Float f12 = this.f35629f;
            if (f12 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeFloat(f12.floatValue());
            }
            Integer num = this.f35630g;
            if (num == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(num.intValue());
            }
            Integer num2 = this.f35631h;
            if (num2 == null) {
                parcel.writeInt(0);
                return;
            }
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ a(java.lang.String r10, java.lang.String r11, java.lang.Float r12, java.lang.Long r13, java.lang.Float r14, java.lang.Float r15, java.lang.Integer r16, java.lang.Integer r17, int r18, kotlin.jvm.internal.DefaultConstructorMarker r19) {
            /*
                r9 = this;
                r0 = r18
                r1 = r0 & 1
                r2 = 0
                if (r1 == 0) goto L_0x0009
                r1 = r2
                goto L_0x000a
            L_0x0009:
                r1 = r10
            L_0x000a:
                r3 = r0 & 2
                if (r3 == 0) goto L_0x0010
                r3 = r2
                goto L_0x0011
            L_0x0010:
                r3 = r11
            L_0x0011:
                r4 = r0 & 4
                if (r4 == 0) goto L_0x0017
                r4 = r2
                goto L_0x0018
            L_0x0017:
                r4 = r12
            L_0x0018:
                r5 = r0 & 8
                if (r5 == 0) goto L_0x001e
                r5 = r2
                goto L_0x001f
            L_0x001e:
                r5 = r13
            L_0x001f:
                r6 = r0 & 16
                if (r6 == 0) goto L_0x0025
                r6 = r2
                goto L_0x0026
            L_0x0025:
                r6 = r14
            L_0x0026:
                r7 = r0 & 32
                if (r7 == 0) goto L_0x002c
                r7 = r2
                goto L_0x002d
            L_0x002c:
                r7 = r15
            L_0x002d:
                r8 = r0 & 64
                if (r8 == 0) goto L_0x0033
                r8 = r2
                goto L_0x0035
            L_0x0033:
                r8 = r16
            L_0x0035:
                r0 = r0 & 128(0x80, float:1.794E-43)
                if (r0 == 0) goto L_0x003a
                goto L_0x003c
            L_0x003a:
                r2 = r17
            L_0x003c:
                r10 = r9
                r11 = r1
                r12 = r3
                r13 = r4
                r14 = r5
                r15 = r6
                r16 = r7
                r17 = r8
                r18 = r2
                r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.a.<init>(java.lang.String, java.lang.String, java.lang.Float, java.lang.Long, java.lang.Float, java.lang.Float, java.lang.Integer, java.lang.Integer, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }
    }

    /* access modifiers changed from: protected */
    public final void a(@NotNull IdentitySide identitySide) {
        this.f35612q.a(this, f35607w[0], identitySide);
    }

    /* access modifiers changed from: protected */
    public final void a(@NotNull List<com.sumsub.sns.core.data.model.m> list) {
        this.f35613r.a(this, f35607w[1], list);
    }

    private final void a(a aVar) {
        this.f35615t.a(this, f35607w[3], aVar);
    }

    private final void b(com.sumsub.sns.core.data.model.m mVar) {
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new d0(mVar, this, (kotlin.coroutines.d<? super d0>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final String d(String str) {
        com.sumsub.sns.core.data.model.e config = getConfig();
        return a(config != null ? com.sumsub.sns.core.data.model.f.o(config) : null, str);
    }

    public void a(boolean z10) {
        SNSViewModel.updateState$default(this, false, new c0(z10, (kotlin.coroutines.d<? super c0>) null), 1, (Object) null);
    }

    public void a(int i10) {
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new o(this, i10, (kotlin.coroutines.d<? super o>) null), 3, (Object) null);
    }

    public final void d(int i10) {
        SNSViewModel.updateState$default(this, false, new b0(i10, (kotlin.coroutines.d<? super b0>) null), 1, (Object) null);
    }

    public void a(com.sumsub.sns.core.data.model.m mVar) {
        if (mVar == null) {
            if (m().isEmpty()) {
                SNSViewModel.finish$default(this, o.a.f33519a, (Object) null, (Long) null, 6, (Object) null);
            } else {
                if (k.f35689a[o().ordinal()] == 2) {
                    a(IdentitySide.Front);
                }
                t();
            }
            a(true);
            showProgress(false);
            return;
        }
        List V0 = z.V0(m());
        boolean unused = w.E(V0, new p(mVar));
        if (mVar.l() == null) {
            V0.add(com.sumsub.sns.core.data.model.m.a(mVar, (File) null, (File) null, (String) null, f(), (IdentitySide) null, false, 55, (Object) null));
        } else {
            V0.add(mVar);
        }
        a((List<com.sumsub.sns.core.data.model.m>) V0);
        b(mVar);
    }

    /* access modifiers changed from: private */
    public final void a(String str, Exception exc) {
        y1 unused = k.d(v0.a(this), m2.f43810a, (o0) null, new a0(str, exc, (kotlin.coroutines.d<? super a0>) null), 2, (Object) null);
    }

    static /* synthetic */ Object a(SNSPreviewPhotoDocumentViewModel sNSPreviewPhotoDocumentViewModel, com.sumsub.sns.core.data.model.g gVar, com.sumsub.sns.core.data.model.e eVar, kotlin.coroutines.d dVar) {
        if (!sNSPreviewPhotoDocumentViewModel.n()) {
            return Unit.f39065a;
        }
        sNSPreviewPhotoDocumentViewModel.c(false);
        Object a10 = sNSPreviewPhotoDocumentViewModel.a(false, (kotlin.coroutines.d<? super Unit>) dVar);
        return a10 == d.f() ? a10 : Unit.f39065a;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String a(Map<String, String> map, @NotNull String str) {
        return (map != null ? map.get(str) : null) != null ? str : StyleConstants.SystemFontNames.DEFAULT;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x0140 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x0141 A[EDGE_INSN: B:124:0x0141->B:63:0x0141 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00f7  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x013e A[LOOP:1: B:39:0x00ee->B:61:0x013e, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0145  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x018b  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x01c2  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x01c5  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x01dd  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(java.util.List<com.sumsub.sns.core.data.model.remote.k> r25, kotlin.coroutines.d<? super kotlin.Unit> r26) {
        /*
            r24 = this;
            r0 = r24
            r1 = r25
            r2 = r26
            boolean r3 = r2 instanceof com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.r
            if (r3 == 0) goto L_0x0019
            r3 = r2
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$r r3 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.r) r3
            int r4 = r3.f35719e
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.f35719e = r4
            goto L_0x001e
        L_0x0019:
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$r r3 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$r
            r3.<init>(r0, r2)
        L_0x001e:
            java.lang.Object r2 = r3.f35717c
            java.lang.Object r10 = vk.d.f()
            int r4 = r3.f35719e
            r11 = 2
            r12 = 0
            r13 = 1
            if (r4 == 0) goto L_0x004c
            if (r4 == r13) goto L_0x0040
            if (r4 != r11) goto L_0x0038
            java.lang.Object r1 = r3.f35715a
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r1 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel) r1
            sk.u.b(r2)
            goto L_0x0286
        L_0x0038:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0040:
            java.lang.Object r1 = r3.f35716b
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r4 = r3.f35715a
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r4 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel) r4
            sk.u.b(r2)
            goto L_0x0098
        L_0x004c:
            sk.u.b(r2)
            com.sumsub.log.a r14 = com.sumsub.log.a.f32454a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "Data for document is uploaded. Document is "
            r2.append(r4)
            com.sumsub.sns.core.data.model.Document r4 = r24.e()
            com.sumsub.sns.core.data.model.DocumentType r4 = r4.getType()
            java.lang.String r4 = r4.c()
            r2.append(r4)
            java.lang.String r4 = " idDocs: "
            r2.append(r4)
            r2.append(r1)
            java.lang.String r16 = r2.toString()
            r17 = 0
            r18 = 4
            r19 = 0
            java.lang.String r15 = "SNSPreviewPhotoDocumentViewModel"
            wg.a.a(r14, r15, r16, r17, r18, r19)
            com.sumsub.sns.core.data.source.dynamic.b r4 = r24.d()
            r3.f35715a = r0
            r3.f35716b = r1
            r3.f35719e = r13
            r5 = 0
            r6 = 0
            r8 = 3
            r9 = 0
            r7 = r3
            java.lang.Object r2 = ih.a.c(r4, r5, r6, r7, r8, r9)
            if (r2 != r10) goto L_0x0097
            return r10
        L_0x0097:
            r4 = r0
        L_0x0098:
            com.sumsub.sns.core.data.source.dynamic.d r2 = (com.sumsub.sns.core.data.source.dynamic.d) r2
            java.lang.Object r2 = r2.d()
            com.sumsub.sns.core.data.model.g r2 = (com.sumsub.sns.core.data.model.g) r2
            if (r2 != 0) goto L_0x00bb
            com.sumsub.log.a r1 = com.sumsub.log.a.f32454a
            com.sumsub.log.LoggerType[] r2 = new com.sumsub.log.LoggerType[r13]
            com.sumsub.log.LoggerType r3 = com.sumsub.log.LoggerType.KIBANA
            r2[r12] = r3
            com.sumsub.log.logger.Logger r4 = r1.a((com.sumsub.log.LoggerType[]) r2)
            r7 = 0
            r8 = 4
            r9 = 0
            java.lang.String r5 = "SNSPreviewPhotoDocumentViewModel"
            java.lang.String r6 = "applicant null!"
            wg.a.b(r4, r5, r6, r7, r8, r9)
            kotlin.Unit r1 = kotlin.Unit.f39065a
            return r1
        L_0x00bb:
            java.util.List r5 = kotlin.collections.z.N0(r1, r13)
            boolean r6 = r5 instanceof java.util.Collection
            if (r6 == 0) goto L_0x00ca
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto L_0x00ca
            goto L_0x00e9
        L_0x00ca:
            java.util.Iterator r6 = r5.iterator()
        L_0x00ce:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x00e9
            java.lang.Object r7 = r6.next()
            com.sumsub.sns.core.data.model.remote.k r7 = (com.sumsub.sns.core.data.model.remote.k) r7
            if (r7 == 0) goto L_0x00e4
            boolean r7 = r7.l()
            if (r7 != r13) goto L_0x00e4
            r7 = 1
            goto L_0x00e5
        L_0x00e4:
            r7 = 0
        L_0x00e5:
            if (r7 == 0) goto L_0x00ce
            r6 = 1
            goto L_0x00ea
        L_0x00e9:
            r6 = 0
        L_0x00ea:
            java.util.Iterator r7 = r1.iterator()
        L_0x00ee:
            boolean r8 = r7.hasNext()
            java.lang.String r9 = "mrtdSeed"
            r14 = 0
            if (r8 == 0) goto L_0x0140
            java.lang.Object r8 = r7.next()
            r15 = r8
            com.sumsub.sns.core.data.model.remote.k r15 = (com.sumsub.sns.core.data.model.remote.k) r15
            if (r15 == 0) goto L_0x013a
            java.util.List r15 = r15.s()
            if (r15 == 0) goto L_0x013a
            java.util.Iterator r15 = r15.iterator()
        L_0x010a:
            boolean r16 = r15.hasNext()
            if (r16 == 0) goto L_0x0125
            java.lang.Object r16 = r15.next()
            r17 = r16
            com.sumsub.sns.core.data.model.remote.e r17 = (com.sumsub.sns.core.data.model.remote.e) r17
            java.lang.String r11 = r17.c()
            boolean r11 = kotlin.jvm.internal.Intrinsics.a(r11, r9)
            if (r11 == 0) goto L_0x0123
            goto L_0x0127
        L_0x0123:
            r11 = 2
            goto L_0x010a
        L_0x0125:
            r16 = r14
        L_0x0127:
            com.sumsub.sns.core.data.model.remote.e r16 = (com.sumsub.sns.core.data.model.remote.e) r16
            if (r16 == 0) goto L_0x013a
            java.lang.String r11 = r16.e()
            if (r11 == 0) goto L_0x013a
            boolean r11 = kotlin.text.r.E(r11)
            r11 = r11 ^ r13
            if (r11 != r13) goto L_0x013a
            r11 = 1
            goto L_0x013b
        L_0x013a:
            r11 = 0
        L_0x013b:
            if (r11 == 0) goto L_0x013e
            goto L_0x0141
        L_0x013e:
            r11 = 2
            goto L_0x00ee
        L_0x0140:
            r8 = r14
        L_0x0141:
            com.sumsub.sns.core.data.model.remote.k r8 = (com.sumsub.sns.core.data.model.remote.k) r8
            if (r8 == 0) goto L_0x01c2
            java.lang.String r16 = r2.z()
            com.sumsub.sns.core.data.model.Document r17 = r4.e()
            java.lang.String r18 = r8.o()
            java.lang.String r19 = r8.h()
            java.util.List r2 = r8.s()
            if (r2 == 0) goto L_0x0183
            java.util.Iterator r2 = r2.iterator()
        L_0x015f:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto L_0x0177
            java.lang.Object r7 = r2.next()
            r11 = r7
            com.sumsub.sns.core.data.model.remote.e r11 = (com.sumsub.sns.core.data.model.remote.e) r11
            java.lang.String r11 = r11.c()
            boolean r11 = kotlin.jvm.internal.Intrinsics.a(r11, r9)
            if (r11 == 0) goto L_0x015f
            goto L_0x0178
        L_0x0177:
            r7 = r14
        L_0x0178:
            com.sumsub.sns.core.data.model.remote.e r7 = (com.sumsub.sns.core.data.model.remote.e) r7
            if (r7 == 0) goto L_0x0183
            java.lang.String r2 = r7.e()
            r20 = r2
            goto L_0x0185
        L_0x0183:
            r20 = r14
        L_0x0185:
            java.util.List r2 = r8.s()
            if (r2 == 0) goto L_0x01b5
            java.util.Iterator r2 = r2.iterator()
        L_0x018f:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto L_0x01a9
            java.lang.Object r7 = r2.next()
            r9 = r7
            com.sumsub.sns.core.data.model.remote.e r9 = (com.sumsub.sns.core.data.model.remote.e) r9
            java.lang.String r9 = r9.c()
            java.lang.String r11 = "mrtdDataFilesToRead"
            boolean r9 = kotlin.jvm.internal.Intrinsics.a(r9, r11)
            if (r9 == 0) goto L_0x018f
            goto L_0x01aa
        L_0x01a9:
            r7 = r14
        L_0x01aa:
            com.sumsub.sns.core.data.model.remote.e r7 = (com.sumsub.sns.core.data.model.remote.e) r7
            if (r7 == 0) goto L_0x01b5
            java.lang.String r2 = r7.e()
            r21 = r2
            goto L_0x01b7
        L_0x01b5:
            r21 = r14
        L_0x01b7:
            java.lang.String r22 = r8.q()
            com.sumsub.sns.core.data.model.r r2 = new com.sumsub.sns.core.data.model.r
            r15 = r2
            r15.<init>(r16, r17, r18, r19, r20, r21, r22)
            goto L_0x01c3
        L_0x01c2:
            r2 = r14
        L_0x01c3:
            if (r6 == 0) goto L_0x01dd
            ln.m0 r15 = androidx.lifecycle.v0.a(r4)
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$s r2 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$s
            r2.<init>(r5, r4, r1, r14)
            r16 = 0
            r17 = 0
            r19 = 3
            r20 = 0
            r18 = r2
            ln.y1 unused = ln.k.d(r15, r16, r17, r18, r19, r20)
            goto L_0x0285
        L_0x01dd:
            if (r2 == 0) goto L_0x01f0
            com.sumsub.log.a r5 = com.sumsub.log.a.f32454a
            r8 = 0
            r9 = 4
            r10 = 0
            java.lang.String r6 = "SNSPreviewPhotoDocumentViewModel"
            java.lang.String r7 = "Got MRTD seed"
            wg.a.a(r5, r6, r7, r8, r9, r10)
            r4.a((com.sumsub.sns.core.data.model.r) r2)
            goto L_0x0285
        L_0x01f0:
            int r1 = r5.size()
            if (r1 != r13) goto L_0x026a
            java.lang.Object r1 = r5.get(r12)
            com.sumsub.sns.core.data.model.remote.k r1 = (com.sumsub.sns.core.data.model.remote.k) r1
            if (r1 == 0) goto L_0x0203
            java.lang.String r1 = r1.o()
            goto L_0x0204
        L_0x0203:
            r1 = r14
        L_0x0204:
            java.lang.String r2 = r4.f()
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r1, r2)
            if (r1 != 0) goto L_0x026a
            java.lang.Object r1 = r5.get(r12)
            com.sumsub.sns.core.data.model.remote.k r1 = (com.sumsub.sns.core.data.model.remote.k) r1
            if (r1 == 0) goto L_0x021f
            java.lang.String r1 = r1.o()
            if (r1 == 0) goto L_0x021f
            r4.b((java.lang.String) r1)
        L_0x021f:
            java.util.List r1 = r4.m()
            java.util.ArrayList r2 = new java.util.ArrayList
            r5 = 10
            int r5 = kotlin.collections.s.u(r1, r5)
            r2.<init>(r5)
            java.util.Iterator r1 = r1.iterator()
        L_0x0232:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L_0x0259
            java.lang.Object r5 = r1.next()
            r15 = r5
            com.sumsub.sns.core.data.model.m r15 = (com.sumsub.sns.core.data.model.m) r15
            java.lang.String r19 = r4.f()
            r16 = 0
            r17 = 0
            r18 = 0
            r20 = 0
            r21 = 1
            r22 = 23
            r23 = 0
            com.sumsub.sns.core.data.model.m r5 = com.sumsub.sns.core.data.model.m.a(r15, r16, r17, r18, r19, r20, r21, r22, r23)
            r2.add(r5)
            goto L_0x0232
        L_0x0259:
            r4.a((java.util.List<com.sumsub.sns.core.data.model.m>) r2)
            r3.f35715a = r4
            r3.f35716b = r14
            r1 = 2
            r3.f35719e = r1
            java.lang.Object r1 = r4.d((kotlin.coroutines.d<? super kotlin.Unit>) r3)
            if (r1 != r10) goto L_0x0285
            return r10
        L_0x026a:
            ln.m0 r13 = androidx.lifecycle.v0.a(r4)
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$t r1 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$t
            r1.<init>(r4, r14)
            r14 = 0
            r15 = 0
            r17 = 3
            r18 = 0
            r16 = r1
            ln.y1 unused = ln.k.d(r13, r14, r15, r16, r17, r18)
            com.sumsub.sns.core.data.model.Document r1 = r4.e()
            r4.a((com.sumsub.sns.core.data.model.Document) r1)
        L_0x0285:
            r1 = r4
        L_0x0286:
            r1.showProgress(r12)
            kotlin.Unit r1 = kotlin.Unit.f39065a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.a(java.util.List, kotlin.coroutines.d):java.lang.Object");
    }

    private final void a(com.sumsub.sns.core.data.model.r rVar) {
        fireEvent(new c(rVar));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x009d  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00a6  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(android.graphics.Bitmap r13, kotlin.coroutines.d<? super com.sumsub.ml.core.c.a<com.sumsub.ml.badphotos.models.a>> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.l
            if (r0 == 0) goto L_0x0013
            r0 = r14
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$l r0 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.l) r0
            int r1 = r0.f35693d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f35693d = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$l r0 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$l
            r0.<init>(r12, r14)
        L_0x0018:
            java.lang.Object r14 = r0.f35691b
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f35693d
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r13 = r0.f35690a
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r13 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel) r13
            sk.u.b(r14)
            goto L_0x0046
        L_0x002d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L_0x0035:
            sk.u.b(r14)
            com.sumsub.ml.core.c<android.graphics.Bitmap, com.sumsub.ml.badphotos.models.a> r14 = r12.f35611p
            r0.f35690a = r12
            r0.f35693d = r3
            java.lang.Object r14 = r14.a(r13, r0)
            if (r14 != r1) goto L_0x0045
            return r1
        L_0x0045:
            r13 = r12
        L_0x0046:
            com.sumsub.ml.core.c$a r14 = (com.sumsub.ml.core.c.a) r14
            com.sumsub.log.a r4 = com.sumsub.log.a.f32454a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Photo quality "
            r0.append(r1)
            r0.append(r14)
            java.lang.String r6 = r0.toString()
            r7 = 0
            r8 = 4
            r9 = 0
            java.lang.String r5 = "SNSPreviewPhotoDocumentViewModel"
            wg.a.a(r4, r5, r6, r7, r8, r9)
            boolean r0 = r14 instanceof com.sumsub.ml.core.c.a.C0507c
            r1 = 0
            if (r0 == 0) goto L_0x006c
            r0 = r14
            com.sumsub.ml.core.c$a$c r0 = (com.sumsub.ml.core.c.a.C0507c) r0
            goto L_0x006d
        L_0x006c:
            r0 = r1
        L_0x006d:
            if (r0 == 0) goto L_0x0076
            java.lang.Object r0 = r0.c()
            com.sumsub.ml.badphotos.models.a r0 = (com.sumsub.ml.badphotos.models.a) r0
            goto L_0x0077
        L_0x0076:
            r0 = r1
        L_0x0077:
            if (r0 == 0) goto L_0x0093
            float r2 = r0.c()
            com.sumsub.ml.badphotos.b$a r4 = com.sumsub.ml.badphotos.b.f32510i
            com.sumsub.ml.badphotos.b r4 = r4.a()
            float r4 = r4.n()
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto L_0x0093
            int r2 = r13.j()
            int r2 = r2 + r3
            r13.c((int) r2)
        L_0x0093:
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$a r3 = r13.i()
            java.lang.String r4 = r14.a()
            if (r0 == 0) goto L_0x00a3
            java.lang.String r2 = r0.b()
            r5 = r2
            goto L_0x00a4
        L_0x00a3:
            r5 = r1
        L_0x00a4:
            if (r0 == 0) goto L_0x00b0
            float r2 = r0.c()
            java.lang.Float r2 = kotlin.coroutines.jvm.internal.b.b(r2)
            r6 = r2
            goto L_0x00b1
        L_0x00b0:
            r6 = r1
        L_0x00b1:
            if (r0 == 0) goto L_0x00bb
            long r0 = r0.a()
            java.lang.Long r1 = kotlin.coroutines.jvm.internal.b.d(r0)
        L_0x00bb:
            r7 = r1
            com.sumsub.ml.badphotos.b$a r0 = com.sumsub.ml.badphotos.b.f32510i
            com.sumsub.ml.badphotos.b r1 = r0.a()
            float r1 = r1.n()
            java.lang.Float r8 = kotlin.coroutines.jvm.internal.b.b(r1)
            com.sumsub.ml.badphotos.b r1 = r0.a()
            float r1 = r1.m()
            java.lang.Float r9 = kotlin.coroutines.jvm.internal.b.b(r1)
            int r1 = r13.j()
            java.lang.Integer r10 = kotlin.coroutines.jvm.internal.b.c(r1)
            com.sumsub.ml.badphotos.b r0 = r0.a()
            int r0 = r0.o()
            java.lang.Integer r11 = kotlin.coroutines.jvm.internal.b.c(r0)
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$a r0 = r3.a(r4, r5, r6, r7, r8, r9, r10, r11)
            r13.a((com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.a) r0)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.a(android.graphics.Bitmap, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x009c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x009d  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00b6 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00d5 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00d6  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(kotlin.coroutines.d<? super com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content> r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.m
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$m r0 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.m) r0
            int r1 = r0.f35700g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f35700g = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$m r0 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$m
            r0.<init>(r10, r11)
        L_0x0018:
            java.lang.Object r11 = r0.f35698e
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f35700g
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L_0x007d
            if (r2 == r6) goto L_0x0075
            if (r2 == r5) goto L_0x0068
            if (r2 == r4) goto L_0x0051
            if (r2 != r3) goto L_0x0049
            java.lang.Object r1 = r0.f35697d
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$ButtonAction r1 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.ButtonAction) r1
            java.lang.Object r2 = r0.f35696c
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$a r2 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.a) r2
            java.lang.Object r3 = r0.f35695b
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            java.lang.Object r0 = r0.f35694a
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            sk.u.b(r11)
            r8 = r1
            r1 = r0
            r0 = r8
            r9 = r3
            r3 = r2
            r2 = r9
            goto L_0x00dc
        L_0x0049:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x0051:
            java.lang.Object r2 = r0.f35697d
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$ButtonAction r2 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.ButtonAction) r2
            java.lang.Object r4 = r0.f35696c
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            java.lang.Object r5 = r0.f35695b
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            java.lang.Object r6 = r0.f35694a
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r6 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel) r6
            sk.u.b(r11)
            r8 = r5
            r5 = r2
            r2 = r8
            goto L_0x00ba
        L_0x0068:
            java.lang.Object r2 = r0.f35695b
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            java.lang.Object r5 = r0.f35694a
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r5 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel) r5
            sk.u.b(r11)
            r6 = r5
            goto L_0x00a0
        L_0x0075:
            java.lang.Object r2 = r0.f35694a
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r2 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel) r2
            sk.u.b(r11)
            goto L_0x008c
        L_0x007d:
            sk.u.b(r11)
            r0.f35694a = r10
            r0.f35700g = r6
            java.lang.Object r11 = r10.b((kotlin.coroutines.d<? super java.lang.CharSequence>) r0)
            if (r11 != r1) goto L_0x008b
            return r1
        L_0x008b:
            r2 = r10
        L_0x008c:
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            r0.f35694a = r2
            r0.f35695b = r11
            r0.f35700g = r5
            java.lang.String r5 = "sns_preview_photo_subtitle"
            java.lang.Object r5 = r2.getString(r5, r0)
            if (r5 != r1) goto L_0x009d
            return r1
        L_0x009d:
            r6 = r2
            r2 = r11
            r11 = r5
        L_0x00a0:
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$ButtonAction r5 = com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.ButtonAction.CONTINUE
            r0.f35694a = r6
            r0.f35695b = r2
            r0.f35696c = r11
            r0.f35697d = r5
            r0.f35700g = r4
            java.lang.String r4 = "sns_preview_photo_action_accept"
            java.lang.Object r4 = r6.getString(r4, r0)
            if (r4 != r1) goto L_0x00b7
            return r1
        L_0x00b7:
            r8 = r4
            r4 = r11
            r11 = r8
        L_0x00ba:
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$a r7 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$a
            r7.<init>(r5, r11)
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$ButtonAction r11 = com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.ButtonAction.TRY_AGAIN
            r0.f35694a = r2
            r0.f35695b = r4
            r0.f35696c = r7
            r0.f35697d = r11
            r0.f35700g = r3
            java.lang.String r3 = "sns_preview_photo_action_retake"
            java.lang.Object r0 = r6.getString(r3, r0)
            if (r0 != r1) goto L_0x00d6
            return r1
        L_0x00d6:
            r1 = r2
            r2 = r4
            r3 = r7
            r8 = r0
            r0 = r11
            r11 = r8
        L_0x00dc:
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$a r4 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$a
            r4.<init>(r0, r11)
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content r11 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content
            r5 = 0
            r6 = 16
            r7 = 0
            r0 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.a(kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00c1, code lost:
        r2 = (java.lang.CharSequence) r2;
        r3.f35701a = r7;
        r3.f35702b = r5;
        r3.f35703c = r2;
        r3.f35704d = r1;
        r3.f35707g = 2;
        r8 = r7.getString("sns_preview_imageIssues_subtitle", r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00d4, code lost:
        if (r8 != r4) goto L_0x00d7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00d6, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00d7, code lost:
        r15 = r7;
        r16 = r8;
        r8 = r2;
        r2 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00dd, code lost:
        r7 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content(r8, (java.lang.CharSequence) r2, (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.a) null, (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.a) null, com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.Icon.WARNING, 12, (kotlin.jvm.internal.DefaultConstructorMarker) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00f4, code lost:
        if (r1 < r5.m()) goto L_0x0107;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00f6, code lost:
        r3.f35701a = null;
        r3.f35702b = null;
        r3.f35703c = null;
        r3.f35707g = 3;
        r2 = r15.a((kotlin.coroutines.d<? super com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content>) r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0103, code lost:
        if (r2 != r4) goto L_0x0106;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0105, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0106, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x010d, code lost:
        if (r1 >= r5.n()) goto L_0x0143;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0117, code lost:
        if (r15.j() > r5.o()) goto L_0x0143;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0119, code lost:
        r1 = com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.ButtonAction.TRY_AGAIN;
        r3.f35701a = r7;
        r3.f35702b = r1;
        r3.f35703c = null;
        r3.f35707g = 4;
        r3 = r15.getString("sns_preview_photo_action_retake", r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0128, code lost:
        if (r3 != r4) goto L_0x012b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x012a, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x012b, code lost:
        r16 = r3;
        r3 = r7;
        r2 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0143, code lost:
        r1 = com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.ButtonAction.CONTINUE;
        r3.f35701a = r15;
        r3.f35702b = r7;
        r3.f35703c = r1;
        r3.f35707g = 5;
        r5 = r15.getString("sns_preview_photo_action_accept", r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0154, code lost:
        if (r5 != r4) goto L_0x0157;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0156, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0157, code lost:
        r7 = r15;
        r16 = r5;
        r5 = r7;
        r2 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x015d, code lost:
        r8 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.a(r1, (java.lang.CharSequence) r2);
        r1 = com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.ButtonAction.TRY_AGAIN;
        r3.f35701a = r5;
        r3.f35702b = r8;
        r3.f35703c = r1;
        r3.f35707g = 6;
        r2 = r7.getString("sns_preview_photo_action_retake", r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0173, code lost:
        if (r2 != r4) goto L_0x0176;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0175, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0176, code lost:
        r3 = r5;
        r6 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0194, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:?, code lost:
        return com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.a(r3, (java.lang.CharSequence) null, (java.lang.CharSequence) null, r6, new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.a(r1, (java.lang.CharSequence) r2), (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.Icon) null, 19, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:?, code lost:
        return com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.a(r3, (java.lang.CharSequence) null, (java.lang.CharSequence) null, new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.a(r1, (java.lang.CharSequence) r2), (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.a) null, (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.Icon) null, 27, (java.lang.Object) null);
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x005b  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(com.sumsub.ml.core.c.a<com.sumsub.ml.badphotos.models.a> r18, kotlin.coroutines.d<? super com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content> r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            boolean r3 = r2 instanceof com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.n
            if (r3 == 0) goto L_0x0019
            r3 = r2
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$n r3 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.n) r3
            int r4 = r3.f35707g
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.f35707g = r4
            goto L_0x001e
        L_0x0019:
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$n r3 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$n
            r3.<init>(r0, r2)
        L_0x001e:
            java.lang.Object r2 = r3.f35705e
            java.lang.Object r4 = vk.d.f()
            int r5 = r3.f35707g
            java.lang.String r6 = "sns_preview_photo_action_retake"
            switch(r5) {
                case 0: goto L_0x0090;
                case 1: goto L_0x0082;
                case 2: goto L_0x006d;
                case 3: goto L_0x0068;
                case 4: goto L_0x005b;
                case 5: goto L_0x004a;
                case 6: goto L_0x0038;
                case 7: goto L_0x0033;
                default: goto L_0x002b;
            }
        L_0x002b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0033:
            sk.u.b(r2)
            goto L_0x0194
        L_0x0038:
            java.lang.Object r1 = r3.f35703c
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$ButtonAction r1 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.ButtonAction) r1
            java.lang.Object r4 = r3.f35702b
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$a r4 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.a) r4
            java.lang.Object r3 = r3.f35701a
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content r3 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content) r3
            sk.u.b(r2)
            r6 = r4
            goto L_0x0178
        L_0x004a:
            java.lang.Object r1 = r3.f35703c
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$ButtonAction r1 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.ButtonAction) r1
            java.lang.Object r5 = r3.f35702b
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content r5 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content) r5
            java.lang.Object r7 = r3.f35701a
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r7 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel) r7
            sk.u.b(r2)
            goto L_0x015d
        L_0x005b:
            java.lang.Object r1 = r3.f35702b
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$ButtonAction r1 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.ButtonAction) r1
            java.lang.Object r3 = r3.f35701a
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content r3 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content) r3
            sk.u.b(r2)
            goto L_0x0130
        L_0x0068:
            sk.u.b(r2)
            goto L_0x0106
        L_0x006d:
            float r1 = r3.f35704d
            java.lang.Object r5 = r3.f35703c
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            java.lang.Object r7 = r3.f35702b
            com.sumsub.ml.badphotos.b r7 = (com.sumsub.ml.badphotos.b) r7
            java.lang.Object r8 = r3.f35701a
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r8 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel) r8
            sk.u.b(r2)
            r15 = r8
            r8 = r5
            r5 = r7
            goto L_0x00dd
        L_0x0082:
            float r1 = r3.f35704d
            java.lang.Object r5 = r3.f35702b
            com.sumsub.ml.badphotos.b r5 = (com.sumsub.ml.badphotos.b) r5
            java.lang.Object r7 = r3.f35701a
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r7 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel) r7
            sk.u.b(r2)
            goto L_0x00c1
        L_0x0090:
            sk.u.b(r2)
            boolean r2 = r1 instanceof com.sumsub.ml.core.c.a.C0507c
            if (r2 == 0) goto L_0x018a
            com.sumsub.ml.badphotos.b$a r2 = com.sumsub.ml.badphotos.b.f32510i
            com.sumsub.ml.badphotos.b r2 = r2.a()
            com.sumsub.ml.core.c$a$c r1 = (com.sumsub.ml.core.c.a.C0507c) r1
            java.lang.Object r1 = r1.c()
            com.sumsub.ml.badphotos.models.a r1 = (com.sumsub.ml.badphotos.models.a) r1
            float r1 = r1.c()
            r3.f35701a = r0
            r3.f35702b = r2
            r3.f35704d = r1
            r5 = 1
            r3.f35707g = r5
            java.lang.String r5 = "sns_preview_imageIssues_title"
            java.lang.Object r5 = r0.getString(r5, r3)
            if (r5 != r4) goto L_0x00bb
            return r4
        L_0x00bb:
            r7 = r0
            r16 = r5
            r5 = r2
            r2 = r16
        L_0x00c1:
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r3.f35701a = r7
            r3.f35702b = r5
            r3.f35703c = r2
            r3.f35704d = r1
            r8 = 2
            r3.f35707g = r8
            java.lang.String r8 = "sns_preview_imageIssues_subtitle"
            java.lang.Object r8 = r7.getString(r8, r3)
            if (r8 != r4) goto L_0x00d7
            return r4
        L_0x00d7:
            r15 = r7
            r16 = r8
            r8 = r2
            r2 = r16
        L_0x00dd:
            r9 = r2
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$Icon r12 = com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.Icon.WARNING
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content r2 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content
            r10 = 0
            r11 = 0
            r13 = 12
            r14 = 0
            r7 = r2
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            float r7 = r5.m()
            r8 = 0
            int r7 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r7 < 0) goto L_0x0107
            r3.f35701a = r8
            r3.f35702b = r8
            r3.f35703c = r8
            r1 = 3
            r3.f35707g = r1
            java.lang.Object r2 = r15.a((kotlin.coroutines.d<? super com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content>) r3)
            if (r2 != r4) goto L_0x0106
            return r4
        L_0x0106:
            return r2
        L_0x0107:
            float r7 = r5.n()
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 >= 0) goto L_0x0143
            int r1 = r15.j()
            int r5 = r5.o()
            if (r1 > r5) goto L_0x0143
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$ButtonAction r1 = com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.ButtonAction.TRY_AGAIN
            r3.f35701a = r2
            r3.f35702b = r1
            r3.f35703c = r8
            r5 = 4
            r3.f35707g = r5
            java.lang.Object r3 = r15.getString(r6, r3)
            if (r3 != r4) goto L_0x012b
            return r4
        L_0x012b:
            r16 = r3
            r3 = r2
            r2 = r16
        L_0x0130:
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$a r6 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$a
            r6.<init>(r1, r2)
            r4 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 27
            r10 = 0
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content r1 = com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.a(r3, r4, r5, r6, r7, r8, r9, r10)
            goto L_0x0189
        L_0x0143:
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$ButtonAction r1 = com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.ButtonAction.CONTINUE
            r3.f35701a = r15
            r3.f35702b = r2
            r3.f35703c = r1
            r5 = 5
            r3.f35707g = r5
            java.lang.String r5 = "sns_preview_photo_action_accept"
            java.lang.Object r5 = r15.getString(r5, r3)
            if (r5 != r4) goto L_0x0157
            return r4
        L_0x0157:
            r7 = r15
            r16 = r5
            r5 = r2
            r2 = r16
        L_0x015d:
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$a r8 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$a
            r8.<init>(r1, r2)
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$ButtonAction r1 = com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.ButtonAction.TRY_AGAIN
            r3.f35701a = r5
            r3.f35702b = r8
            r3.f35703c = r1
            r2 = 6
            r3.f35707g = r2
            java.lang.Object r2 = r7.getString(r6, r3)
            if (r2 != r4) goto L_0x0176
            return r4
        L_0x0176:
            r3 = r5
            r6 = r8
        L_0x0178:
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$a r7 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content$a
            r7.<init>(r1, r2)
            r4 = 0
            r5 = 0
            r8 = 0
            r9 = 19
            r10 = 0
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$Content r1 = com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content.a(r3, r4, r5, r6, r7, r8, r9, r10)
        L_0x0189:
            return r1
        L_0x018a:
            r1 = 7
            r3.f35707g = r1
            java.lang.Object r2 = r0.a((kotlin.coroutines.d<? super com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.Content>) r3)
            if (r2 != r4) goto L_0x0194
            return r4
        L_0x0194:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.a(com.sumsub.ml.core.c$a, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final void a(Exception exc) {
        com.sumsub.log.a.f32454a.e("SNSPreviewPhotoDocumentViewModel", "Exception while uploading identity photos", exc);
        showProgress(false);
        SNSViewModel.throwError$default(this, exc, (Object) null, 2, (Object) null);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(boolean r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.e0
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$e0 r0 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.e0) r0
            int r1 = r0.f35668e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f35668e = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$e0 r0 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$e0
            r0.<init>(r9, r11)
        L_0x0018:
            r4 = r0
            java.lang.Object r11 = r4.f35666c
            java.lang.Object r0 = vk.d.f()
            int r1 = r4.f35668e
            r7 = 1
            if (r1 == 0) goto L_0x0038
            if (r1 != r7) goto L_0x0030
            boolean r10 = r4.f35665b
            java.lang.Object r0 = r4.f35664a
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel r0 = (com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel) r0
            sk.u.b(r11)
            goto L_0x0051
        L_0x0030:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x0038:
            sk.u.b(r11)
            com.sumsub.sns.core.data.source.dynamic.b r1 = r9.d()
            r4.f35664a = r9
            r4.f35665b = r10
            r4.f35668e = r7
            r2 = 0
            r3 = 0
            r5 = 3
            r6 = 0
            java.lang.Object r11 = ih.a.c(r1, r2, r3, r4, r5, r6)
            if (r11 != r0) goto L_0x0050
            return r0
        L_0x0050:
            r0 = r9
        L_0x0051:
            com.sumsub.sns.core.data.source.dynamic.d r11 = (com.sumsub.sns.core.data.source.dynamic.d) r11
            java.lang.Object r11 = r11.d()
            com.sumsub.sns.core.data.model.g r11 = (com.sumsub.sns.core.data.model.g) r11
            r1 = 0
            if (r11 != 0) goto L_0x0075
            com.sumsub.log.a r10 = com.sumsub.log.a.f32454a
            com.sumsub.log.LoggerType[] r11 = new com.sumsub.log.LoggerType[r7]
            com.sumsub.log.LoggerType r0 = com.sumsub.log.LoggerType.KIBANA
            r11[r1] = r0
            com.sumsub.log.logger.Logger r2 = r10.a((com.sumsub.log.LoggerType[]) r11)
            r5 = 0
            r6 = 4
            r7 = 0
            java.lang.String r3 = "SNSPreviewPhotoDocumentViewModel"
            java.lang.String r4 = "applicant null!"
            wg.a.b(r2, r3, r4, r5, r6, r7)
            kotlin.Unit r10 = kotlin.Unit.f39065a
            return r10
        L_0x0075:
            r0.showProgress(r1)
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$f0 r2 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$f0
            r3 = 0
            r2.<init>(r3)
            com.sumsub.sns.core.presentation.base.SNSViewModel.updateState$default(r0, r1, r2, r7, r3)
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$e r10 = r0.a((boolean) r10, (com.sumsub.sns.core.data.model.g) r11)
            com.sumsub.sns.core.data.model.Document r2 = r0.e()
            com.sumsub.sns.core.data.model.DocumentType r2 = r2.getType()
            com.sumsub.sns.core.data.model.g$c$a r11 = r11.a((com.sumsub.sns.core.data.model.DocumentType) r2)
            if (r11 == 0) goto L_0x009b
            boolean r2 = r11.u()
            if (r2 != r7) goto L_0x009b
            r2 = 1
            goto L_0x009c
        L_0x009b:
            r2 = 0
        L_0x009c:
            if (r2 != 0) goto L_0x00f9
            if (r11 == 0) goto L_0x00a7
            boolean r11 = r11.t()
            if (r11 != r7) goto L_0x00a7
            goto L_0x00a8
        L_0x00a7:
            r7 = 0
        L_0x00a8:
            if (r7 == 0) goto L_0x00ab
            goto L_0x00f9
        L_0x00ab:
            boolean r11 = r10.i()
            if (r11 == 0) goto L_0x00bb
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$d$a r11 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$d$a
            r11.<init>(r10)
            r0.fireEvent(r11)
            goto L_0x0135
        L_0x00bb:
            com.sumsub.sns.core.data.model.IdentitySide r11 = r10.j()
            com.sumsub.sns.core.data.model.IdentitySide r1 = com.sumsub.sns.core.data.model.IdentitySide.Back
            if (r11 != r1) goto L_0x00ca
            com.sumsub.sns.core.presentation.intro.SNSIntroHelper$Companion$IntroScene r11 = com.sumsub.sns.core.presentation.intro.SNSIntroHelper.Companion.IntroScene.SCAN_BACKSIDE
            java.lang.String r11 = r11.getSceneName()
            goto L_0x00d0
        L_0x00ca:
            com.sumsub.sns.core.presentation.intro.SNSIntroHelper$Companion$IntroScene r11 = com.sumsub.sns.core.presentation.intro.SNSIntroHelper.Companion.IntroScene.SCAN_FRONTSIDE
            java.lang.String r11 = r11.getSceneName()
        L_0x00d0:
            r3 = r11
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$h r11 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$h
            com.sumsub.sns.core.domain.model.c r8 = new com.sumsub.sns.core.domain.model.c
            com.sumsub.sns.core.data.model.Document r1 = r10.f()
            com.sumsub.sns.core.data.model.DocumentType r1 = r1.getType()
            java.lang.String r2 = r1.c()
            java.lang.String r4 = r10.h()
            r5 = 0
            r6 = 8
            r7 = 0
            r1 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$d$a r1 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$d$a
            r1.<init>(r10)
            r11.<init>(r8, r1)
            r0.fireEvent(r11)
            goto L_0x0135
        L_0x00f9:
            boolean r11 = r10.i()
            if (r11 == 0) goto L_0x0108
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$d$b r11 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$d$b
            r11.<init>(r10)
            r0.fireEvent(r11)
            goto L_0x0135
        L_0x0108:
            com.sumsub.sns.core.presentation.intro.SNSIntroHelper$Companion$IntroScene r11 = com.sumsub.sns.core.presentation.intro.SNSIntroHelper.Companion.IntroScene.PHOTOSELFIE
            java.lang.String r3 = r11.getSceneName()
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$h r11 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$h
            com.sumsub.sns.core.domain.model.c r8 = new com.sumsub.sns.core.domain.model.c
            com.sumsub.sns.core.data.model.Document r1 = r10.f()
            com.sumsub.sns.core.data.model.DocumentType r1 = r1.getType()
            java.lang.String r2 = r1.c()
            java.lang.String r4 = r10.h()
            r5 = 0
            r6 = 8
            r7 = 0
            r1 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$d$b r1 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$d$b
            r1.<init>(r10)
            r11.<init>(r8, r1)
            r0.fireEvent(r11)
        L_0x0135:
            kotlin.Unit r10 = kotlin.Unit.f39065a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.a(boolean, kotlin.coroutines.d):java.lang.Object");
    }

    public final void a(Parcelable parcelable) {
        if (parcelable instanceof SNSViewModel.SNSViewModelEvent) {
            fireEvent((SNSViewModel.SNSViewModelEvent) parcelable);
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0049, code lost:
        if (kotlin.jvm.internal.Intrinsics.a(r10 != null ? r10.r() : null, com.sumsub.sns.core.data.model.VideoRequiredType.Disabled.getValue()) != false) goto L_0x004e;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.e a(boolean r9, @org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.model.g r10) {
        /*
            r8 = this;
            com.sumsub.sns.core.data.model.Document r1 = r8.e()
            com.sumsub.sns.core.data.model.IdentitySide r2 = r8.o()
            com.sumsub.sns.core.data.model.Document r0 = r8.e()
            com.sumsub.sns.core.data.model.DocumentType r0 = r0.getType()
            com.sumsub.sns.core.data.model.e r3 = r8.getConfig()
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L_0x0024
            java.lang.String r6 = r0.c()
            boolean r3 = com.sumsub.sns.core.data.model.f.a((com.sumsub.sns.core.data.model.e) r3, (java.lang.String) r6)
            if (r3 != r5) goto L_0x0024
            r3 = 1
            goto L_0x0025
        L_0x0024:
            r3 = 0
        L_0x0025:
            if (r3 != 0) goto L_0x004e
            boolean r3 = r0.h()
            if (r3 != 0) goto L_0x004e
            boolean r3 = r0.k()
            if (r3 == 0) goto L_0x004c
            com.sumsub.sns.core.data.model.g$c$a r10 = r10.a((com.sumsub.sns.core.data.model.DocumentType) r0)
            if (r10 == 0) goto L_0x003e
            java.lang.String r10 = r10.r()
            goto L_0x003f
        L_0x003e:
            r10 = 0
        L_0x003f:
            com.sumsub.sns.core.data.model.VideoRequiredType r0 = com.sumsub.sns.core.data.model.VideoRequiredType.Disabled
            java.lang.String r0 = r0.getValue()
            boolean r10 = kotlin.jvm.internal.Intrinsics.a(r10, r0)
            if (r10 == 0) goto L_0x004c
            goto L_0x004e
        L_0x004c:
            r3 = 0
            goto L_0x004f
        L_0x004e:
            r3 = 1
        L_0x004f:
            com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$e r10 = new com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$e
            r4 = 0
            r6 = 8
            r7 = 0
            r0 = r10
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel.a(boolean, com.sumsub.sns.core.data.model.g):com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel$e");
    }
}
