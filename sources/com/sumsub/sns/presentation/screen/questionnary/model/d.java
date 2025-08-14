package com.sumsub.sns.presentation.screen.questionnary.model;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.n0;
import androidx.lifecycle.v0;
import com.sumsub.log.LoggerType;
import com.sumsub.log.c;
import com.sumsub.sns.core.common.o;
import com.sumsub.sns.core.data.source.applicant.remote.r;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.presentation.form.FieldId;
import com.sumsub.sns.core.presentation.form.HostViewModel;
import com.sumsub.sns.core.presentation.form.model.ConditionValidator;
import com.sumsub.sns.core.presentation.form.model.CountriesData;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.y;
import ln.m0;
import ln.m2;
import ln.o0;
import ln.y1;
import on.l0;
import on.x;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000í\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001f\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\"\u0004Be\u0012\u0006\u0010<\u001a\u00020:\u0012\u0006\u0010?\u001a\u00020=\u0012\u0006\u0010B\u001a\u00020@\u0012\u0006\u0010E\u001a\u00020C\u0012\u0006\u0010H\u001a\u00020F\u0012\u0006\u0010p\u001a\u00020o\u0012\u0006\u0010L\u001a\u00020I\u0012\u0006\u0010P\u001a\u00020M\u0012\b\u0010q\u001a\u0004\u0018\u00010Q\u0012\b\u0010r\u001a\u0004\u0018\u00010W\u0012\b\u0010s\u001a\u0004\u0018\u00010[¢\u0006\u0004\bt\u0010uJ\b\u0010\u0004\u001a\u00020\u0002H\u0014J\b\u0010\u0006\u001a\u00020\u0005H\u0014J\u0006\u0010\b\u001a\u00020\u0007J\u001e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J&\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000bH\u0016J\u001a\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\fH\u0016J \u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\t2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016J\u0006\u0010\u001b\u001a\u00020\u0005J\b\u0010\u001d\u001a\u00020\u001cH\u0002J\b\u0010\u001e\u001a\u00020\u0005H\u0002J\u0013\u0010\u001d\u001a\u00020\u0007H@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001fJ\u0010\u0010!\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0007H\u0002J\u0010\u0010\"\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0007H\u0002J\b\u0010#\u001a\u00020\u0005H\u0002J\b\u0010$\u001a\u00020\u0005H\u0002J\b\u0010%\u001a\u00020\u0005H\u0002J\u0010\u0010\"\u001a\u00020\u00052\u0006\u0010'\u001a\u00020&H\u0002J\u0010\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u000bH\u0002J\u0010\u0010\u001d\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0007H\u0002J\u0010\u0010\u001d\u001a\u00020\u00052\u0006\u0010+\u001a\u00020(H\u0002J\u001e\u0010\u001d\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J+\u0010\u001d\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00112\u000e\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0\u000bH@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010/J\u001d\u0010\u001d\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u0011H@ø\u0001\u0000¢\u0006\u0004\b\u001d\u00100J9\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b2\b\u00101\u001a\u0004\u0018\u00010\fH@ø\u0001\u0000¢\u0006\u0004\b\u001d\u00103J\u001c\u0010\u001d\u001a\u00020\u00052\u0006\u00104\u001a\u00020\f2\n\u00107\u001a\u000605j\u0002`6H\u0002J\u0010\u0010\u001d\u001a\u00020\u00052\u0006\u00109\u001a\u000208H\u0002R\u0014\u0010<\u001a\u00020:8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010;R\u0014\u0010?\u001a\u00020=8\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010>R\u0014\u0010B\u001a\u00020@8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010AR\u0014\u0010E\u001a\u00020C8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010DR\u0014\u0010H\u001a\u00020F8\u0002X\u0004¢\u0006\u0006\n\u0004\b7\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0004¢\u0006\u0006\n\u0004\bN\u0010OR/\u0010V\u001a\u0004\u0018\u00010Q2\b\u0010R\u001a\u0004\u0018\u00010Q8B@BX\u0002¢\u0006\u0012\n\u0004\b\b\u0010S\u001a\u0004\b7\u0010T\"\u0004\b\u001d\u0010UR/\u0010Z\u001a\u0004\u0018\u00010W2\b\u0010R\u001a\u0004\u0018\u00010W8B@BX\u0002¢\u0006\u0012\n\u0004\b)\u0010S\u001a\u0004\bJ\u0010X\"\u0004\b\u001d\u0010YR/\u0010^\u001a\u0004\u0018\u00010[2\b\u0010R\u001a\u0004\u0018\u00010[8B@BX\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010S\u001a\u0004\b\"\u0010\\\"\u0004\b\u001d\u0010]R+\u0010a\u001a\u00020&2\u0006\u0010R\u001a\u00020&8B@BX\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010S\u001a\u0004\b!\u0010_\"\u0004\b\u001d\u0010`R\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020c0b8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010dR\u0014\u0010h\u001a\u00020f8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010gR\u001a\u0010l\u001a\b\u0012\u0004\u0012\u00020c0i8VX\u0004¢\u0006\u0006\u001a\u0004\bj\u0010kR\u0014\u0010n\u001a\u0002088BX\u0004¢\u0006\u0006\u001a\u0004\bN\u0010m\u0002\u0004\n\u0002\b\u0019¨\u0006v"}, d2 = {"Lcom/sumsub/sns/presentation/screen/questionnary/model/d;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel;", "Lcom/sumsub/sns/presentation/screen/questionnary/model/d$d;", "Lcom/sumsub/sns/core/presentation/form/HostViewModel;", "d", "", "onPrepared", "", "h", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "item", "", "", "imageIds", "onDeleteFiles", "Landroid/content/Context;", "context", "Lcom/sumsub/sns/core/presentation/form/FieldId;", "fieldId", "Landroid/net/Uri;", "uris", "onPickedFiles", "field", "value", "onFieldValueChanged", "values", "onFieldValuesChanged", "k", "Lcom/sumsub/sns/core/presentation/form/HostViewModel$ValidationStrings;", "a", "j", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "andContinue", "c", "b", "m", "n", "l", "", "index", "Lcom/sumsub/sns/core/presentation/form/HostViewModel$Page;", "i", "isForward", "page", "aItem", "Lcom/sumsub/sns/core/data/model/remote/k;", "remoteIdDocs", "(Lcom/sumsub/sns/core/presentation/form/FieldId;Ljava/util/List;Lkotlin/coroutines/d;)Ljava/lang/Object;", "(Lcom/sumsub/sns/core/presentation/form/FieldId;Lkotlin/coroutines/d;)Ljava/lang/Object;", "currentCountryKey", "Lcom/sumsub/sns/core/data/model/m;", "(Landroid/content/Context;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "message", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "Lcom/sumsub/sns/core/data/source/applicant/remote/p;", "currentQuestionnaire", "Landroidx/lifecycle/n0;", "Landroidx/lifecycle/n0;", "savedStateHandle", "Lcom/sumsub/sns/domain/h;", "Lcom/sumsub/sns/domain/h;", "questionnaireUseCase", "Lcom/sumsub/sns/domain/i;", "Lcom/sumsub/sns/domain/i;", "submitQuestionnaireUseCase", "Lcom/sumsub/sns/domain/m;", "Lcom/sumsub/sns/domain/m;", "uploadDocumentImagesUseCase", "Lcom/sumsub/sns/domain/d;", "Lcom/sumsub/sns/domain/d;", "deleteDocumentImagesUseCase", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "f", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "Lcom/sumsub/sns/core/domain/a;", "g", "Lcom/sumsub/sns/core/domain/a;", "countriesUseCase", "Lcom/sumsub/sns/core/data/source/applicant/remote/r;", "<set-?>", "Lcom/sumsub/sns/core/presentation/screen/base/a;", "()Lcom/sumsub/sns/core/data/source/applicant/remote/r;", "(Lcom/sumsub/sns/core/data/source/applicant/remote/r;)V", "questionnaireResponseDelegate", "Lcom/sumsub/sns/core/data/source/applicant/remote/t;", "()Lcom/sumsub/sns/core/data/source/applicant/remote/t;", "(Lcom/sumsub/sns/core/data/source/applicant/remote/t;)V", "submitModelDelegate", "Lcom/sumsub/sns/core/presentation/form/model/CountriesData;", "()Lcom/sumsub/sns/core/presentation/form/model/CountriesData;", "(Lcom/sumsub/sns/core/presentation/form/model/CountriesData;)V", "countriesDataDelegate", "()I", "(I)V", "currentPageIndex", "Lon/x;", "Lcom/sumsub/sns/core/presentation/form/HostViewModel$FormViewState;", "Lon/x;", "_formViewState", "com/sumsub/sns/presentation/screen/questionnary/model/d$g", "Lcom/sumsub/sns/presentation/screen/questionnary/model/d$g;", "itemValueCache", "Lon/l0;", "getFormViewState", "()Lon/l0;", "formViewState", "()Lcom/sumsub/sns/core/data/source/applicant/remote/p;", "_currentQuestionnaire", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "questionnaireResponseInit", "questionnaireSubmitModelInit", "countriesDataInit", "<init>", "(Landroidx/lifecycle/n0;Lcom/sumsub/sns/domain/h;Lcom/sumsub/sns/domain/i;Lcom/sumsub/sns/domain/m;Lcom/sumsub/sns/domain/d;Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/dynamic/b;Lcom/sumsub/sns/core/domain/a;Lcom/sumsub/sns/core/data/source/applicant/remote/r;Lcom/sumsub/sns/core/data/source/applicant/remote/t;Lcom/sumsub/sns/core/presentation/form/model/CountriesData;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class d extends SNSViewModel<C0632d> implements HostViewModel {
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public static final b f35983n = new b((DefaultConstructorMarker) null);

    /* renamed from: o  reason: collision with root package name */
    static final /* synthetic */ kotlin.reflect.l<Object>[] f35984o;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final n0 f35985a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final com.sumsub.sns.domain.h f35986b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final com.sumsub.sns.domain.i f35987c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final com.sumsub.sns.domain.m f35988d;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final com.sumsub.sns.domain.d f35989e;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final com.sumsub.sns.core.data.source.dynamic.b f35990f;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final com.sumsub.sns.core.domain.a f35991g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final com.sumsub.sns.core.presentation.screen.base.a f35992h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final com.sumsub.sns.core.presentation.screen.base.a f35993i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final com.sumsub.sns.core.presentation.screen.base.a f35994j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final com.sumsub.sns.core.presentation.screen.base.a f35995k;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public final x<HostViewModel.FormViewState> f35996l = on.n0.a(new HostViewModel.FormViewState(0, r.j(), (String) null, new HostViewModel.ValidationStrings((String) null, (String) null, 3, (DefaultConstructorMarker) null)));
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final g f35997m;

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/questionnary/model/d$d;", "it", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.questionnary.model.SNSQuestionnaireViewModel$1", f = "SNSQuestionnaireViewModel.kt", l = {}, m = "invokeSuspend")
    static final class a extends kotlin.coroutines.jvm.internal.l implements Function2<C0632d, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35998a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f35999b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ d f36000c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(d dVar, kotlin.coroutines.d<? super a> dVar2) {
            super(2, dVar2);
            this.f36000c = dVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull C0632d dVar, kotlin.coroutines.d<? super Unit> dVar2) {
            return ((a) create(dVar, dVar2)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            a aVar = new a(this.f36000c, dVar);
            aVar.f35999b = obj;
            return aVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f35998a == 0) {
                u.b(obj);
                C0632d dVar = (C0632d) this.f35999b;
                this.f36000c.f35996l.setValue(new HostViewModel.FormViewState(dVar.f(), dVar.h(), dVar.g(), this.f36000c.a()));
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004¨\u0006\f"}, d2 = {"Lcom/sumsub/sns/presentation/screen/questionnary/model/d$b;", "", "", "COUNTRIES_DATA", "Ljava/lang/String;", "KEY_COUNTRIES_DATA_MODEL", "KEY_QUESTIONNAIRE_RESPONSE", "KEY_QUESTIONNAIRE_SUBMIT_MODEL", "QUESTIONNAIRE", "QUESTIONNAIRE_SUMMARY", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.questionnary.model.SNSQuestionnaireViewModel", f = "SNSQuestionnaireViewModel.kt", l = {524}, m = "getPickResults")
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f36005a;

        /* renamed from: b  reason: collision with root package name */
        Object f36006b;

        /* renamed from: c  reason: collision with root package name */
        Object f36007c;

        /* renamed from: d  reason: collision with root package name */
        Object f36008d;

        /* renamed from: e  reason: collision with root package name */
        Object f36009e;

        /* renamed from: f  reason: collision with root package name */
        /* synthetic */ Object f36010f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ d f36011g;

        /* renamed from: h  reason: collision with root package name */
        int f36012h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(d dVar, kotlin.coroutines.d<? super e> dVar2) {
            super(dVar2);
            this.f36011g = dVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f36010f = obj;
            this.f36012h |= Integer.MIN_VALUE;
            return this.f36011g.a((Context) null, (List<? extends Uri>) null, (String) null, (kotlin.coroutines.d<? super List<com.sumsub.sns.core.data.model.m>>) this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.questionnary.model.SNSQuestionnaireViewModel", f = "SNSQuestionnaireViewModel.kt", l = {469}, m = "handleFilesUploaded")
    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f36013a;

        /* renamed from: b  reason: collision with root package name */
        Object f36014b;

        /* renamed from: c  reason: collision with root package name */
        Object f36015c;

        /* renamed from: d  reason: collision with root package name */
        /* synthetic */ Object f36016d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ d f36017e;

        /* renamed from: f  reason: collision with root package name */
        int f36018f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(d dVar, kotlin.coroutines.d<? super f> dVar2) {
            super(dVar2);
            this.f36017e = dVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f36016d = obj;
            this.f36018f |= Integer.MIN_VALUE;
            return this.f36017e.a((FieldId) null, (List<com.sumsub.sns.core.data.model.remote.k>) null, (kotlin.coroutines.d<? super Unit>) this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J \u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"com/sumsub/sns/presentation/screen/questionnary/model/d$g", "Lcom/sumsub/sns/core/presentation/form/model/ConditionValidator$ItemValueCache;", "", "sectionId", "itemId", "valueFor", "", "valuesFor", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class g implements ConditionValidator.ItemValueCache {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f36019a;

        g(d dVar) {
            this.f36019a = dVar;
        }

        public String valueFor(@NotNull String str, @NotNull String str2) {
            return c.a(this.f36019a.g(), str, str2);
        }

        public List<String> valuesFor(@NotNull String str, @NotNull String str2) {
            return c.b(this.f36019a.g(), str, str2);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.questionnary.model.SNSQuestionnaireViewModel", f = "SNSQuestionnaireViewModel.kt", l = {205, 215}, m = "loadCountryData")
    static final class h extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f36020a;

        /* renamed from: b  reason: collision with root package name */
        Object f36021b;

        /* renamed from: c  reason: collision with root package name */
        /* synthetic */ Object f36022c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ d f36023d;

        /* renamed from: e  reason: collision with root package name */
        int f36024e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(d dVar, kotlin.coroutines.d<? super h> dVar2) {
            super(dVar2);
            this.f36023d = dVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f36022c = obj;
            this.f36024e |= Integer.MIN_VALUE;
            return this.f36023d.a((kotlin.coroutines.d<? super Boolean>) this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.questionnary.model.SNSQuestionnaireViewModel$loadQuestionnaire$1", f = "SNSQuestionnaireViewModel.kt", l = {163, 167, 174, 183}, m = "invokeSuspend")
    static final class i extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f36025a;

        /* renamed from: b  reason: collision with root package name */
        int f36026b;

        /* renamed from: c  reason: collision with root package name */
        private /* synthetic */ Object f36027c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ d f36028d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(d dVar, kotlin.coroutines.d<? super i> dVar2) {
            super(2, dVar2);
            this.f36028d = dVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((i) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            i iVar = new i(this.f36028d, dVar);
            iVar.f36027c = obj;
            return iVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:24:0x0085  */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x00a5  */
        /* JADX WARNING: Removed duplicated region for block: B:38:0x00c2  */
        /* JADX WARNING: Removed duplicated region for block: B:43:0x00e1  */
        /* JADX WARNING: Removed duplicated region for block: B:57:0x011d  */
        /* JADX WARNING: Removed duplicated region for block: B:60:0x0122  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r10.f36026b
                r2 = 0
                r3 = 4
                r4 = 3
                r5 = 1
                r6 = 2
                r7 = 0
                if (r1 == 0) goto L_0x004e
                if (r1 == r5) goto L_0x0046
                if (r1 == r6) goto L_0x0038
                if (r1 == r4) goto L_0x0027
                if (r1 != r3) goto L_0x001f
                java.lang.Object r0 = r10.f36025a
                java.lang.Object r1 = r10.f36027c
                sk.u.b(r11)
                goto L_0x0106
            L_0x001f:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L_0x0027:
                java.lang.Object r1 = r10.f36025a
                java.lang.Object r4 = r10.f36027c
                ln.m0 r4 = (ln.m0) r4
                sk.u.b(r11)
                sk.t r11 = (sk.t) r11
                java.lang.Object r11 = r11.j()
                goto L_0x00bc
            L_0x0038:
                java.lang.Object r1 = r10.f36027c
                ln.m0 r1 = (ln.m0) r1
                sk.u.b(r11)
                sk.t r11 = (sk.t) r11
                java.lang.Object r11 = r11.j()
                goto L_0x007f
            L_0x0046:
                java.lang.Object r1 = r10.f36027c
                ln.m0 r1 = (ln.m0) r1
                sk.u.b(r11)
                goto L_0x0063
            L_0x004e:
                sk.u.b(r11)
                java.lang.Object r11 = r10.f36027c
                r1 = r11
                ln.m0 r1 = (ln.m0) r1
                com.sumsub.sns.presentation.screen.questionnary.model.d r11 = r10.f36028d
                r10.f36027c = r1
                r10.f36026b = r5
                java.lang.Object r11 = r11.a((kotlin.coroutines.d<? super java.lang.Boolean>) r10)
                if (r11 != r0) goto L_0x0063
                return r0
            L_0x0063:
                java.lang.Boolean r11 = (java.lang.Boolean) r11
                boolean r11 = r11.booleanValue()
                if (r11 != 0) goto L_0x006e
                kotlin.Unit r11 = kotlin.Unit.f39065a
                return r11
            L_0x006e:
                com.sumsub.sns.presentation.screen.questionnary.model.d r11 = r10.f36028d
                com.sumsub.sns.domain.h r11 = r11.f35986b
                r10.f36027c = r1
                r10.f36026b = r6
                java.lang.Object r11 = r11.a(r10)
                if (r11 != r0) goto L_0x007f
                return r0
            L_0x007f:
                boolean r8 = sk.t.g(r11)
                if (r8 == 0) goto L_0x00a5
                java.lang.Throwable r11 = sk.t.e(r11)
                if (r11 == 0) goto L_0x0093
                com.sumsub.sns.presentation.screen.questionnary.model.d r0 = r10.f36028d
                com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r0, r11, r7, r6, r7)
                kotlin.Unit r11 = kotlin.Unit.f39065a
                goto L_0x0094
            L_0x0093:
                r11 = r7
            L_0x0094:
                if (r11 != 0) goto L_0x00a2
                com.sumsub.sns.presentation.screen.questionnary.model.d r11 = r10.f36028d
                java.lang.Error r0 = new java.lang.Error
                java.lang.String r1 = "Failed loading questionnaire"
                r0.<init>(r1)
                com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r11, r0, r7, r6, r7)
            L_0x00a2:
                kotlin.Unit r11 = kotlin.Unit.f39065a
                return r11
            L_0x00a5:
                com.sumsub.sns.presentation.screen.questionnary.model.d r8 = r10.f36028d
                com.sumsub.sns.core.domain.a r8 = r8.f35991g
                r10.f36027c = r1
                r10.f36025a = r11
                r10.f36026b = r4
                java.lang.Object r4 = r8.a(r5, r10)
                if (r4 != r0) goto L_0x00b8
                return r0
            L_0x00b8:
                r9 = r1
                r1 = r11
                r11 = r4
                r4 = r9
            L_0x00bc:
                boolean r8 = sk.t.g(r11)
                if (r8 == 0) goto L_0x00e1
                java.lang.Throwable r11 = sk.t.e(r1)
                java.lang.Exception r11 = (java.lang.Exception) r11
                com.sumsub.log.a r0 = com.sumsub.log.a.f32454a
                java.lang.String r1 = com.sumsub.log.c.a(r4)
                java.lang.String r2 = r11.getMessage()
                if (r2 != 0) goto L_0x00d6
                java.lang.String r2 = ""
            L_0x00d6:
                r0.e(r1, r2, r11)
                com.sumsub.sns.presentation.screen.questionnary.model.d r0 = r10.f36028d
                com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r0, r11, r7, r6, r7)
                kotlin.Unit r11 = kotlin.Unit.f39065a
                return r11
            L_0x00e1:
                boolean r4 = sk.t.g(r11)
                if (r4 == 0) goto L_0x00e9
                r4 = r7
                goto L_0x00ea
            L_0x00e9:
                r4 = r11
            L_0x00ea:
                com.sumsub.sns.core.domain.b r4 = (com.sumsub.sns.core.domain.b) r4
                if (r4 != 0) goto L_0x00f1
                kotlin.Unit r11 = kotlin.Unit.f39065a
                return r11
            L_0x00f1:
                com.sumsub.sns.presentation.screen.questionnary.model.d r4 = r10.f36028d
                com.sumsub.sns.core.data.source.dynamic.b r4 = r4.f35990f
                r10.f36027c = r1
                r10.f36025a = r11
                r10.f36026b = r3
                java.lang.Object r3 = r4.c(r2, r10)
                if (r3 != r0) goto L_0x0104
                return r0
            L_0x0104:
                r0 = r11
                r11 = r3
            L_0x0106:
                com.sumsub.sns.core.data.model.e r11 = (com.sumsub.sns.core.data.model.e) r11
                java.util.Map r11 = r11.A()
                sk.u.b(r0)
                com.sumsub.sns.core.domain.b r0 = (com.sumsub.sns.core.domain.b) r0
                com.sumsub.sns.core.presentation.form.model.CountriesData r3 = new com.sumsub.sns.core.presentation.form.model.CountriesData
                r3.<init>(r11, r0)
                boolean r11 = sk.t.g(r1)
                if (r11 == 0) goto L_0x011d
                goto L_0x011e
            L_0x011d:
                r7 = r1
            L_0x011e:
                com.sumsub.sns.domain.h$a r7 = (com.sumsub.sns.domain.h.a) r7
                if (r7 == 0) goto L_0x013d
                com.sumsub.sns.presentation.screen.questionnary.model.d r11 = r10.f36028d
                r11.a((com.sumsub.sns.core.presentation.form.model.CountriesData) r3)
                com.sumsub.sns.core.data.source.applicant.remote.t r0 = r7.d()
                if (r0 == 0) goto L_0x0130
                r11.a((com.sumsub.sns.core.data.source.applicant.remote.t) r0)
            L_0x0130:
                com.sumsub.sns.core.data.source.applicant.remote.r r0 = r7.c()
                r11.a((com.sumsub.sns.core.data.source.applicant.remote.r) r0)
                r11.b((int) r2)
                r11.a((boolean) r5)
            L_0x013d:
                kotlin.Unit r11 = kotlin.Unit.f39065a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.questionnary.model.d.i.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "a", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 7, 1})
    static final class j extends t implements Function1<Throwable, Unit> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f36029a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(d dVar) {
            super(1);
            this.f36029a = dVar;
        }

        public final void a(Throwable th2) {
            this.f36029a.showProgress(false);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.questionnary.model.SNSQuestionnaireViewModel$onDeleteFiles$1", f = "SNSQuestionnaireViewModel.kt", l = {374}, m = "invokeSuspend")
    static final class k extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f36030a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d f36031b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ List<String> f36032c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ FormItem f36033d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        k(d dVar, List<String> list, FormItem formItem, kotlin.coroutines.d<? super k> dVar2) {
            super(2, dVar2);
            this.f36031b = dVar;
            this.f36032c = list;
            this.f36033d = formItem;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((k) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new k(this.f36031b, this.f36032c, this.f36033d, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object obj2;
            Object f10 = d.f();
            int i10 = this.f36030a;
            if (i10 == 0) {
                u.b(obj);
                com.sumsub.sns.domain.d e10 = this.f36031b.f35989e;
                List<String> list = this.f36032c;
                this.f36030a = 1;
                obj2 = e10.a(list, this);
                if (obj2 == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
                obj2 = ((sk.t) obj).j();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (sk.t.g(obj2)) {
                this.f36031b.showProgress(false);
                this.f36031b.a("Send file error", (Exception) sk.t.e(obj2));
                return Unit.f39065a;
            }
            if (sk.t.g(obj2)) {
                obj2 = null;
            }
            List list2 = (List) obj2;
            if (list2 != null) {
                d dVar = this.f36031b;
                FormItem formItem = this.f36033d;
                dVar.showProgress(false);
                dVar.a(formItem, (List<String>) list2);
            }
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.questionnary.model.SNSQuestionnaireViewModel$onPickedFiles$1", f = "SNSQuestionnaireViewModel.kt", l = {437, 447, 443, 456}, m = "invokeSuspend")
    static final class l extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f36034a;

        /* renamed from: b  reason: collision with root package name */
        Object f36035b;

        /* renamed from: c  reason: collision with root package name */
        Object f36036c;

        /* renamed from: d  reason: collision with root package name */
        int f36037d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ d f36038e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ FieldId f36039f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ Context f36040g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ List<Uri> f36041h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        l(d dVar, FieldId fieldId, Context context, List<? extends Uri> list, kotlin.coroutines.d<? super l> dVar2) {
            super(2, dVar2);
            this.f36038e = dVar;
            this.f36039f = fieldId;
            this.f36040g = context;
            this.f36041h = list;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((l) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new l(this.f36038e, this.f36039f, this.f36040g, this.f36041h, dVar);
        }

        /* JADX WARNING: Removed duplicated region for block: B:31:0x00d2 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x00df  */
        /* JADX WARNING: Removed duplicated region for block: B:37:0x00f0  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r13.f36037d
                r2 = 4
                r3 = 3
                r4 = 1
                r5 = 2
                r6 = 0
                if (r1 == 0) goto L_0x0042
                if (r1 == r4) goto L_0x0038
                if (r1 == r5) goto L_0x0027
                if (r1 == r3) goto L_0x0022
                if (r1 != r2) goto L_0x001a
                sk.u.b(r14)
                goto L_0x010d
            L_0x001a:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r0)
                throw r14
            L_0x0022:
                sk.u.b(r14)
                goto L_0x00d3
            L_0x0027:
                java.lang.Object r1 = r13.f36036c
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object r4 = r13.f36035b
                com.sumsub.sns.core.data.model.Document r4 = (com.sumsub.sns.core.data.model.Document) r4
                java.lang.Object r7 = r13.f36034a
                com.sumsub.sns.domain.m r7 = (com.sumsub.sns.domain.m) r7
                sk.u.b(r14)
                goto L_0x00bd
            L_0x0038:
                sk.u.b(r14)
                sk.t r14 = (sk.t) r14
                java.lang.Object r14 = r14.j()
                goto L_0x0055
            L_0x0042:
                sk.u.b(r14)
                com.sumsub.sns.presentation.screen.questionnary.model.d r14 = r13.f36038e
                com.sumsub.sns.core.domain.a r14 = r14.f35991g
                r13.f36037d = r4
                r1 = 0
                java.lang.Object r14 = r14.a(r1, r13)
                if (r14 != r0) goto L_0x0055
                return r0
            L_0x0055:
                boolean r1 = sk.t.g(r14)
                if (r1 == 0) goto L_0x005e
                kotlin.Unit r14 = kotlin.Unit.f39065a
                return r14
            L_0x005e:
                boolean r1 = sk.t.g(r14)
                if (r1 == 0) goto L_0x0065
                r14 = r6
            L_0x0065:
                com.sumsub.sns.core.domain.b r14 = (com.sumsub.sns.core.domain.b) r14
                if (r14 != 0) goto L_0x006c
                kotlin.Unit r14 = kotlin.Unit.f39065a
                return r14
            L_0x006c:
                com.sumsub.log.a r7 = com.sumsub.log.a.f32454a
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r4 = "uploadFiles: "
                r1.append(r4)
                com.sumsub.sns.core.presentation.form.FieldId r4 = r13.f36039f
                r1.append(r4)
                java.lang.String r4 = " ..."
                r1.append(r4)
                java.lang.String r9 = r1.toString()
                r10 = 0
                r11 = 4
                r12 = 0
                java.lang.String r8 = "Questionnaire"
                wg.a.d(r7, r8, r9, r10, r11, r12)
                com.sumsub.sns.presentation.screen.questionnary.model.d r1 = r13.f36038e
                com.sumsub.sns.domain.m r7 = r1.f35988d
                com.sumsub.sns.core.data.model.Document r4 = new com.sumsub.sns.core.data.model.Document
                com.sumsub.sns.core.data.model.DocumentType r1 = new com.sumsub.sns.core.data.model.DocumentType
                java.lang.String r8 = "QUESTIONNAIRE"
                r1.<init>(r8)
                r4.<init>(r1, r6)
                java.lang.String r1 = r14.i()
                com.sumsub.sns.presentation.screen.questionnary.model.d r8 = r13.f36038e
                android.content.Context r9 = r13.f36040g
                java.util.List<android.net.Uri> r10 = r13.f36041h
                java.lang.String r14 = r14.i()
                r13.f36034a = r7
                r13.f36035b = r4
                r13.f36036c = r1
                r13.f36037d = r5
                java.lang.Object r14 = r8.a((android.content.Context) r9, (java.util.List<? extends android.net.Uri>) r10, (java.lang.String) r14, (kotlin.coroutines.d<? super java.util.List<com.sumsub.sns.core.data.model.m>>) r13)
                if (r14 != r0) goto L_0x00bd
                return r0
            L_0x00bd:
                java.util.List r14 = (java.util.List) r14
                com.sumsub.sns.domain.m$a r8 = new com.sumsub.sns.domain.m$a
                r8.<init>(r4, r1, r14)
                r13.f36034a = r6
                r13.f36035b = r6
                r13.f36036c = r6
                r13.f36037d = r3
                java.lang.Object r14 = r7.b(r8, r13)
                if (r14 != r0) goto L_0x00d3
                return r0
            L_0x00d3:
                com.sumsub.sns.core.domain.model.a r14 = (com.sumsub.sns.core.domain.model.a) r14
                com.sumsub.sns.presentation.screen.questionnary.model.d r1 = r13.f36038e
                com.sumsub.sns.core.presentation.form.FieldId r3 = r13.f36039f
                boolean r4 = r14.b()
                if (r4 == 0) goto L_0x00f0
                com.sumsub.sns.core.domain.model.a$b r14 = (com.sumsub.sns.core.domain.model.a.b) r14
                java.lang.Object r14 = r14.d()
                java.util.List r14 = (java.util.List) r14
                r13.f36037d = r2
                java.lang.Object r14 = r1.a((com.sumsub.sns.core.presentation.form.FieldId) r3, (java.util.List<com.sumsub.sns.core.data.model.remote.k>) r14, (kotlin.coroutines.d<? super kotlin.Unit>) r13)
                if (r14 != r0) goto L_0x010d
                return r0
            L_0x00f0:
                boolean r0 = r14.a()
                if (r0 == 0) goto L_0x010d
                com.sumsub.sns.core.domain.model.a$a r14 = (com.sumsub.sns.core.domain.model.a.C0581a) r14
                java.lang.Object r14 = r14.d()
                java.lang.Exception r14 = (java.lang.Exception) r14
                com.sumsub.log.a r0 = com.sumsub.log.a.f32454a
                java.lang.String r2 = "Questionnaire"
                java.lang.String r3 = "Send file error"
                r0.e(r2, r3, r14)
                com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r1, r14, r6, r5, r6)
                r1.a((java.lang.String) r3, (java.lang.Exception) r14)
            L_0x010d:
                kotlin.Unit r14 = kotlin.Unit.f39065a
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.questionnary.model.d.l.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "a", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 7, 1})
    static final class m extends t implements Function1<Throwable, Unit> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f36042a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        m(d dVar) {
            super(1);
            this.f36042a = dVar;
        }

        public final void a(Throwable th2) {
            this.f36042a.showProgress(false);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/questionnary/model/d$d;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.questionnary.model.SNSQuestionnaireViewModel$onPrepared$1", f = "SNSQuestionnaireViewModel.kt", l = {132, 133}, m = "invokeSuspend")
    static final class n extends kotlin.coroutines.jvm.internal.l implements Function2<C0632d, kotlin.coroutines.d<? super C0632d>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f36043a;

        /* renamed from: b  reason: collision with root package name */
        int f36044b;

        /* renamed from: c  reason: collision with root package name */
        int f36045c;

        /* renamed from: d  reason: collision with root package name */
        /* synthetic */ Object f36046d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ d f36047e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        n(d dVar, kotlin.coroutines.d<? super n> dVar2) {
            super(2, dVar2);
            this.f36047e = dVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull C0632d dVar, kotlin.coroutines.d<? super C0632d> dVar2) {
            return ((n) create(dVar, dVar2)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            n nVar = new n(this.f36047e, dVar);
            nVar.f36046d = obj;
            return nVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            String str;
            C0632d dVar;
            C0632d dVar2;
            Object f10 = d.f();
            int i10 = this.f36045c;
            int i11 = 0;
            boolean z10 = true;
            if (i10 == 0) {
                u.b(obj);
                C0632d dVar3 = (C0632d) this.f36046d;
                d dVar4 = this.f36047e;
                this.f36046d = dVar3;
                this.f36045c = 1;
                Object a10 = dVar4.getString("sns_questionnaire_mime_types", this);
                if (a10 == f10) {
                    return f10;
                }
                Object obj2 = a10;
                dVar2 = dVar3;
                obj = obj2;
            } else if (i10 == 1) {
                dVar2 = (C0632d) this.f36046d;
                u.b(obj);
            } else if (i10 == 2) {
                i11 = this.f36044b;
                u.b(obj);
                C0632d dVar5 = (C0632d) this.f36046d;
                str = (String) this.f36043a;
                dVar = dVar5;
                return C0632d.a(dVar, str, i11, (CharSequence) obj, (List) null, 10, (Object) null);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str2 = (String) obj;
            if (str2 == null || !(!r.E(str2))) {
                z10 = false;
            }
            if (!z10) {
                obj = null;
            }
            String str3 = (String) obj;
            d dVar6 = this.f36047e;
            this.f36046d = dVar2;
            this.f36043a = str3;
            this.f36044b = 0;
            this.f36045c = 2;
            Object a11 = dVar6.getString("sns_quiestionnaire_action_continue", this);
            if (a11 == f10) {
                return f10;
            }
            dVar = dVar2;
            str = str3;
            obj = a11;
            return C0632d.a(dVar, str, i11, (CharSequence) obj, (List) null, 10, (Object) null);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.questionnary.model.SNSQuestionnaireViewModel$sendLog$1", f = "SNSQuestionnaireViewModel.kt", l = {}, m = "invokeSuspend")
    static final class o extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f36048a;

        /* renamed from: b  reason: collision with root package name */
        private /* synthetic */ Object f36049b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f36050c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Exception f36051d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        o(String str, Exception exc, kotlin.coroutines.d<? super o> dVar) {
            super(2, dVar);
            this.f36050c = str;
            this.f36051d = exc;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((o) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            o oVar = new o(this.f36050c, this.f36051d, dVar);
            oVar.f36049b = obj;
            return oVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f36048a == 0) {
                u.b(obj);
                com.sumsub.log.a.f32454a.a(LoggerType.KIBANA).e(c.a((m0) this.f36049b), this.f36050c, this.f36051d);
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/questionnary/model/d$d;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.questionnary.model.SNSQuestionnaireViewModel$showPageWithIndex$2", f = "SNSQuestionnaireViewModel.kt", l = {}, m = "invokeSuspend")
    static final class p extends kotlin.coroutines.jvm.internal.l implements Function2<C0632d, kotlin.coroutines.d<? super C0632d>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f36052a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f36053b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ d f36054c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ List<HostViewModel.Page> f36055d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        p(d dVar, List<HostViewModel.Page> list, kotlin.coroutines.d<? super p> dVar2) {
            super(2, dVar2);
            this.f36054c = dVar;
            this.f36055d = list;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull C0632d dVar, kotlin.coroutines.d<? super C0632d> dVar2) {
            return ((p) create(dVar, dVar2)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            p pVar = new p(this.f36054c, this.f36055d, dVar);
            pVar.f36053b = obj;
            return pVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f36052a == 0) {
                u.b(obj);
                return C0632d.a((C0632d) this.f36053b, (String) null, this.f36054c.c(), (CharSequence) null, this.f36055d, 5, (Object) null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.questionnary.model.SNSQuestionnaireViewModel$submitForm$1", f = "SNSQuestionnaireViewModel.kt", l = {230}, m = "invokeSuspend")
    static final class q extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f36056a;

        /* renamed from: b  reason: collision with root package name */
        boolean f36057b;

        /* renamed from: c  reason: collision with root package name */
        int f36058c;

        /* renamed from: d  reason: collision with root package name */
        private /* synthetic */ Object f36059d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ d f36060e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ boolean f36061f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        q(d dVar, boolean z10, kotlin.coroutines.d<? super q> dVar2) {
            super(2, dVar2);
            this.f36060e = dVar;
            this.f36061f = z10;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((q) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            q qVar = new q(this.f36060e, this.f36061f, dVar);
            qVar.f36059d = obj;
            return qVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:43:0x00a3 A[Catch:{ all -> 0x0092 }] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r9.f36058c
                r2 = 1
                r3 = 2
                r4 = 0
                r5 = 0
                if (r1 == 0) goto L_0x002d
                if (r1 != r2) goto L_0x0025
                boolean r0 = r9.f36057b
                java.lang.Object r1 = r9.f36056a
                com.sumsub.sns.presentation.screen.questionnary.model.d r1 = (com.sumsub.sns.presentation.screen.questionnary.model.d) r1
                java.lang.Object r2 = r9.f36059d
                ln.m0 r2 = (ln.m0) r2
                sk.u.b(r10)     // Catch:{ Exception -> 0x0022 }
                sk.t r10 = (sk.t) r10     // Catch:{ Exception -> 0x0022 }
                java.lang.Object r10 = r10.j()     // Catch:{ Exception -> 0x0022 }
                goto L_0x0057
            L_0x0022:
                r10 = move-exception
                goto L_0x0097
            L_0x0025:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L_0x002d:
                sk.u.b(r10)
                java.lang.Object r10 = r9.f36059d
                ln.m0 r10 = (ln.m0) r10
                com.sumsub.sns.presentation.screen.questionnary.model.d r1 = r9.f36060e     // Catch:{ Exception -> 0x0094 }
                com.sumsub.sns.core.data.source.applicant.remote.t r1 = r1.f()     // Catch:{ Exception -> 0x0094 }
                if (r1 == 0) goto L_0x008c
                com.sumsub.sns.presentation.screen.questionnary.model.d r6 = r9.f36060e     // Catch:{ Exception -> 0x0094 }
                boolean r7 = r9.f36061f     // Catch:{ Exception -> 0x0094 }
                com.sumsub.sns.domain.i r8 = r6.f35987c     // Catch:{ Exception -> 0x0094 }
                r9.f36059d = r10     // Catch:{ Exception -> 0x0094 }
                r9.f36056a = r6     // Catch:{ Exception -> 0x0094 }
                r9.f36057b = r7     // Catch:{ Exception -> 0x0094 }
                r9.f36058c = r2     // Catch:{ Exception -> 0x0094 }
                java.lang.Object r1 = r8.a(r1, r9)     // Catch:{ Exception -> 0x0094 }
                if (r1 != r0) goto L_0x0053
                return r0
            L_0x0053:
                r2 = r10
                r10 = r1
                r1 = r6
                r0 = r7
            L_0x0057:
                boolean r6 = sk.t.g(r10)     // Catch:{ Exception -> 0x0022 }
                if (r6 == 0) goto L_0x007e
                java.lang.Throwable r10 = sk.t.e(r10)     // Catch:{ Exception -> 0x0022 }
                if (r10 == 0) goto L_0x0069
                com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r1, r10, r5, r3, r5)     // Catch:{ Exception -> 0x0022 }
                kotlin.Unit r10 = kotlin.Unit.f39065a     // Catch:{ Exception -> 0x0022 }
                goto L_0x006a
            L_0x0069:
                r10 = r5
            L_0x006a:
                if (r10 != 0) goto L_0x0076
                java.lang.Error r10 = new java.lang.Error     // Catch:{ Exception -> 0x0022 }
                java.lang.String r0 = "Failed submitting questionnaire"
                r10.<init>(r0)     // Catch:{ Exception -> 0x0022 }
                com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r1, r10, r5, r3, r5)     // Catch:{ Exception -> 0x0022 }
            L_0x0076:
                kotlin.Unit r10 = kotlin.Unit.f39065a     // Catch:{ Exception -> 0x0022 }
                com.sumsub.sns.presentation.screen.questionnary.model.d r0 = r9.f36060e
                r0.showProgress(r4)
                return r10
            L_0x007e:
                boolean r6 = sk.t.g(r10)     // Catch:{ Exception -> 0x0022 }
                if (r6 == 0) goto L_0x0085
                r10 = r5
            L_0x0085:
                com.sumsub.sns.core.data.source.applicant.remote.r r10 = (com.sumsub.sns.core.data.source.applicant.remote.r) r10     // Catch:{ Exception -> 0x0022 }
                if (r10 == 0) goto L_0x008c
                r1.b((boolean) r0)     // Catch:{ Exception -> 0x0022 }
            L_0x008c:
                com.sumsub.sns.presentation.screen.questionnary.model.d r10 = r9.f36060e
                r10.showProgress(r4)
                goto L_0x00b2
            L_0x0092:
                r10 = move-exception
                goto L_0x00b5
            L_0x0094:
                r0 = move-exception
                r2 = r10
                r10 = r0
            L_0x0097:
                com.sumsub.log.a r0 = com.sumsub.log.a.f32454a     // Catch:{ all -> 0x0092 }
                java.lang.String r1 = com.sumsub.log.c.a(r2)     // Catch:{ all -> 0x0092 }
                java.lang.String r2 = r10.getMessage()     // Catch:{ all -> 0x0092 }
                if (r2 != 0) goto L_0x00a5
                java.lang.String r2 = ""
            L_0x00a5:
                r0.e(r1, r2, r10)     // Catch:{ all -> 0x0092 }
                com.sumsub.sns.presentation.screen.questionnary.model.d r0 = r9.f36060e     // Catch:{ all -> 0x0092 }
                com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r0, r10, r5, r3, r5)     // Catch:{ all -> 0x0092 }
                com.sumsub.sns.presentation.screen.questionnary.model.d r10 = r9.f36060e
                r10.showProgress(r4)
            L_0x00b2:
                kotlin.Unit r10 = kotlin.Unit.f39065a
                return r10
            L_0x00b5:
                com.sumsub.sns.presentation.screen.questionnary.model.d r0 = r9.f36060e
                r0.showProgress(r4)
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.questionnary.model.d.q.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static {
        Class<d> cls = d.class;
        f35984o = new kotlin.reflect.l[]{kotlin.jvm.internal.n0.f(new y(cls, "questionnaireResponseDelegate", "getQuestionnaireResponseDelegate()Lcom/sumsub/sns/core/data/source/applicant/remote/QuestionnaireResponse;", 0)), kotlin.jvm.internal.n0.f(new y(cls, "submitModelDelegate", "getSubmitModelDelegate()Lcom/sumsub/sns/core/data/source/applicant/remote/QuestionnaireSubmitModel;", 0)), kotlin.jvm.internal.n0.f(new y(cls, "countriesDataDelegate", "getCountriesDataDelegate()Lcom/sumsub/sns/core/presentation/form/model/CountriesData;", 0)), kotlin.jvm.internal.n0.f(new y(cls, "currentPageIndex", "getCurrentPageIndex()I", 0))};
    }

    public d(@NotNull n0 n0Var, @NotNull com.sumsub.sns.domain.h hVar, @NotNull com.sumsub.sns.domain.i iVar, @NotNull com.sumsub.sns.domain.m mVar, @NotNull com.sumsub.sns.domain.d dVar, @NotNull com.sumsub.sns.core.data.source.common.a aVar, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar, @NotNull com.sumsub.sns.core.domain.a aVar2, r rVar, com.sumsub.sns.core.data.source.applicant.remote.t tVar, CountriesData countriesData) {
        super(aVar, bVar);
        this.f35985a = n0Var;
        this.f35986b = hVar;
        this.f35987c = iVar;
        this.f35988d = mVar;
        this.f35989e = dVar;
        this.f35990f = bVar;
        this.f35991g = aVar2;
        this.f35992h = new com.sumsub.sns.core.presentation.screen.base.a(n0Var, "KEY_QUESTIONNAIRE_RESPONSE", rVar);
        this.f35993i = new com.sumsub.sns.core.presentation.screen.base.a(n0Var, "KEY_QUESTIONNAIRE_SUBMIT_MODEL", tVar);
        this.f35994j = new com.sumsub.sns.core.presentation.screen.base.a(n0Var, "KEY_COUNTRIES_DATA_MODEL", countriesData);
        this.f35995k = new com.sumsub.sns.core.presentation.screen.base.a(n0Var, "KEY_CURRENT_PAGE_NUMBER", 0);
        com.sumsub.sns.core.common.x.b(getViewState(), v0.a(this), new a(this, (kotlin.coroutines.d<? super a>) null));
        this.f35997m = new g(this);
    }

    private final void l() {
        b(c());
    }

    private final void m() {
        a(c() + 1);
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        wg.a.d(aVar, "Questionnaire", "showNextPage: " + c(), (Throwable) null, 4, (Object) null);
        b(c());
        a(true);
    }

    private final void n() {
        a(c() - 1);
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        wg.a.d(aVar, "Questionnaire", "showPreviousPage: " + c(), (Throwable) null, 4, (Object) null);
        b(c());
        a(false);
    }

    @NotNull
    public l0<HostViewModel.FormViewState> getFormViewState() {
        return this.f35996l;
    }

    public void onDeleteFiles(@NotNull FormItem formItem, @NotNull List<String> list) {
        showProgress(true);
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new k(this, list, formItem, (kotlin.coroutines.d<? super k>) null), 3, (Object) null);
    }

    public void onFieldValueChanged(@NotNull FormItem formItem, String str) {
        a(c.a(g(), formItem.getSectionId(), formItem.getItem().p(), str));
    }

    public void onFieldValuesChanged(@NotNull FormItem formItem, List<String> list) {
        a(c.a(g(), formItem.getSectionId(), formItem.getItem().p(), list));
    }

    public void onPickedFiles(@NotNull Context context, @NotNull FieldId fieldId, @NotNull List<? extends Uri> list) {
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        wg.a.d(aVar, "Questionnaire", "onPickedFiles: $" + fieldId, (Throwable) null, 4, (Object) null);
        showProgress(true);
        k.d(v0.a(this), (CoroutineContext) null, (o0) null, new l(this, fieldId, context, list, (kotlin.coroutines.d<? super l>) null), 3, (Object) null).V(new m(this));
    }

    /* access modifiers changed from: protected */
    public void onPrepared() {
        super.onPrepared();
        SNSViewModel.updateState$default(this, false, new n(this, (kotlin.coroutines.d<? super n>) null), 1, (Object) null);
        if (e() == null) {
            j();
        } else {
            b(c());
        }
    }

    /* access modifiers changed from: private */
    public final int c() {
        return ((Number) this.f35995k.a(this, f35984o[3])).intValue();
    }

    private final r e() {
        return (r) this.f35992h.a(this, f35984o[0]);
    }

    /* access modifiers changed from: private */
    public final com.sumsub.sns.core.data.source.applicant.remote.t f() {
        return (com.sumsub.sns.core.data.source.applicant.remote.t) this.f35993i.a(this, f35984o[1]);
    }

    /* access modifiers changed from: private */
    public final com.sumsub.sns.core.data.source.applicant.remote.p g() {
        List<com.sumsub.sns.core.data.source.applicant.remote.p> e10;
        T t10;
        r e11 = e();
        String o10 = e11 != null ? e11.o() : null;
        com.sumsub.sns.core.data.source.applicant.remote.t f10 = f();
        if (!(f10 == null || (e10 = f10.e()) == null)) {
            Iterator<T> it = e10.iterator();
            while (true) {
                if (!it.hasNext()) {
                    t10 = null;
                    break;
                }
                t10 = it.next();
                if (Intrinsics.a(((com.sumsub.sns.core.data.source.applicant.remote.p) t10).c(), o10)) {
                    break;
                }
            }
            com.sumsub.sns.core.data.source.applicant.remote.p pVar = (com.sumsub.sns.core.data.source.applicant.remote.p) t10;
            if (pVar != null) {
                return pVar;
            }
        }
        return new com.sumsub.sns.core.data.source.applicant.remote.p(o10, (Map) null, 2, (DefaultConstructorMarker) null);
    }

    private final List<HostViewModel.Page> i() {
        r e10;
        CountriesData b10 = b();
        if (b10 == null || (e10 = e()) == null) {
            return null;
        }
        return b.a(e10, b10, f(), getStrings().d());
    }

    private final void j() {
        showProgress(true);
        k.d(v0.a(this), (CoroutineContext) null, (o0) null, new i(this, (kotlin.coroutines.d<? super i>) null), 3, (Object) null).V(new j(this));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: d */
    public C0632d getDefaultState() {
        return new C0632d((String) null, 0, (CharSequence) null, (List) null, 15, (DefaultConstructorMarker) null);
    }

    public final boolean h() {
        boolean z10 = false;
        if (c() == 0) {
            return false;
        }
        if (c() > 0) {
            z10 = true;
        }
        if (z10) {
            n();
            return true;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final void k() {
        c(true);
    }

    private final CountriesData b() {
        return (CountriesData) this.f35994j.a(this, f35984o[2]);
    }

    private final void c(boolean z10) {
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        wg.a.d(aVar, "Questionnaire", "submitForm: andContinue=" + z10, (Throwable) null, 4, (Object) null);
        if (f() != null) {
            showProgress(true);
            y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new q(this, z10, (kotlin.coroutines.d<? super q>) null), 3, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void b(boolean z10) {
        if (z10) {
            C0632d dVar = (C0632d) currentState();
            if (dVar.f() < r.l(dVar.h())) {
                m();
                return;
            }
            SNSViewModel.finish$default(this, new o.b(true), (Object) null, (Long) null, 6, (Object) null);
        }
    }

    @Metadata(bv = {}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\b\u0018\u00002\u00020\u0001B9\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b!\u0010\"J;\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\t\u0010\f\u001a\u00020\u0002HÖ\u0001J\t\u0010\r\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/sumsub/sns/presentation/screen/questionnary/model/d$d;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "", "mimeTypes", "", "currentPageIndex", "", "buttonContinue", "", "Lcom/sumsub/sns/core/presentation/form/HostViewModel$Page;", "pages", "a", "toString", "hashCode", "", "other", "", "equals", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "b", "I", "f", "()I", "c", "Ljava/lang/CharSequence;", "e", "()Ljava/lang/CharSequence;", "d", "Ljava/util/List;", "h", "()Ljava/util/List;", "<init>", "(Ljava/lang/String;ILjava/lang/CharSequence;Ljava/util/List;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.presentation.screen.questionnary.model.d$d  reason: collision with other inner class name */
    public static final class C0632d implements SNSViewModel.SNSViewModelState {

        /* renamed from: a  reason: collision with root package name */
        private final String f36001a;

        /* renamed from: b  reason: collision with root package name */
        private final int f36002b;

        /* renamed from: c  reason: collision with root package name */
        private final CharSequence f36003c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final List<HostViewModel.Page> f36004d;

        public C0632d() {
            this((String) null, 0, (CharSequence) null, (List) null, 15, (DefaultConstructorMarker) null);
        }

        public C0632d(String str, int i10, CharSequence charSequence, @NotNull List<HostViewModel.Page> list) {
            this.f36001a = str;
            this.f36002b = i10;
            this.f36003c = charSequence;
            this.f36004d = list;
        }

        public static /* synthetic */ C0632d a(C0632d dVar, String str, int i10, CharSequence charSequence, List<HostViewModel.Page> list, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = dVar.f36001a;
            }
            if ((i11 & 2) != 0) {
                i10 = dVar.f36002b;
            }
            if ((i11 & 4) != 0) {
                charSequence = dVar.f36003c;
            }
            if ((i11 & 8) != 0) {
                list = dVar.f36004d;
            }
            return dVar.a(str, i10, charSequence, list);
        }

        @NotNull
        public final C0632d a(String str, int i10, CharSequence charSequence, @NotNull List<HostViewModel.Page> list) {
            return new C0632d(str, i10, charSequence, list);
        }

        public final CharSequence e() {
            return this.f36003c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0632d)) {
                return false;
            }
            C0632d dVar = (C0632d) obj;
            return Intrinsics.a(this.f36001a, dVar.f36001a) && this.f36002b == dVar.f36002b && Intrinsics.a(this.f36003c, dVar.f36003c) && Intrinsics.a(this.f36004d, dVar.f36004d);
        }

        public final int f() {
            return this.f36002b;
        }

        public final String g() {
            return this.f36001a;
        }

        @NotNull
        public final List<HostViewModel.Page> h() {
            return this.f36004d;
        }

        public int hashCode() {
            String str = this.f36001a;
            int i10 = 0;
            int hashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.f36002b) * 31;
            CharSequence charSequence = this.f36003c;
            if (charSequence != null) {
                i10 = charSequence.hashCode();
            }
            return ((hashCode + i10) * 31) + this.f36004d.hashCode();
        }

        @NotNull
        public String toString() {
            return "ViewState(mimeTypes=" + this.f36001a + ", currentPageIndex=" + this.f36002b + ", buttonContinue=" + this.f36003c + ", pages=" + this.f36004d + ')';
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ C0632d(String str, int i10, CharSequence charSequence, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? 0 : i10, (i11 & 4) != 0 ? null : charSequence, (i11 & 8) != 0 ? r.j() : list);
        }
    }

    /* access modifiers changed from: private */
    public final void b(int i10) {
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        wg.a.c(aVar, "Questionnaire", "Show page with index " + i10, (Throwable) null, 4, (Object) null);
        a(i10);
        List<HostViewModel.Page> i11 = i();
        if (i11 != null) {
            wg.a.d(aVar, "Questionnaire", "pages total " + i11.size(), (Throwable) null, 4, (Object) null);
            HostViewModel.Page page = (HostViewModel.Page) z.k0(i11, c());
            if (page != null) {
                a(page);
            }
            SNSViewModel.updateState$default(this, false, new p(this, i11, (kotlin.coroutines.d<? super p>) null), 1, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void a(r rVar) {
        this.f35992h.a(this, f35984o[0], rVar);
    }

    /* access modifiers changed from: private */
    public final void a(com.sumsub.sns.core.data.source.applicant.remote.t tVar) {
        this.f35993i.a(this, f35984o[1], tVar);
    }

    /* access modifiers changed from: private */
    public final void a(CountriesData countriesData) {
        this.f35994j.a(this, f35984o[2], countriesData);
    }

    private final void a(int i10) {
        this.f35995k.a(this, f35984o[3], Integer.valueOf(i10));
    }

    /* access modifiers changed from: private */
    public final HostViewModel.ValidationStrings a() {
        return new HostViewModel.ValidationStrings(getStrings().a("sns_quiestionnaire_field_isRequired"), getStrings().a("sns_quiestionnaire_field_isNotValid"));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(kotlin.coroutines.d<? super java.lang.Boolean> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.sumsub.sns.presentation.screen.questionnary.model.d.h
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.sumsub.sns.presentation.screen.questionnary.model.d$h r0 = (com.sumsub.sns.presentation.screen.questionnary.model.d.h) r0
            int r1 = r0.f36024e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f36024e = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.presentation.screen.questionnary.model.d$h r0 = new com.sumsub.sns.presentation.screen.questionnary.model.d$h
            r0.<init>(r8, r9)
        L_0x0018:
            java.lang.Object r9 = r0.f36022c
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f36024e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0049
            if (r2 == r4) goto L_0x003b
            if (r2 != r3) goto L_0x0033
            java.lang.Object r1 = r0.f36021b
            java.lang.Object r0 = r0.f36020a
            com.sumsub.sns.presentation.screen.questionnary.model.d r0 = (com.sumsub.sns.presentation.screen.questionnary.model.d) r0
            sk.u.b(r9)
            goto L_0x00a4
        L_0x0033:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L_0x003b:
            java.lang.Object r2 = r0.f36020a
            com.sumsub.sns.presentation.screen.questionnary.model.d r2 = (com.sumsub.sns.presentation.screen.questionnary.model.d) r2
            sk.u.b(r9)
            sk.t r9 = (sk.t) r9
            java.lang.Object r9 = r9.j()
            goto L_0x005a
        L_0x0049:
            sk.u.b(r9)
            com.sumsub.sns.core.domain.a r9 = r8.f35991g
            r0.f36020a = r8
            r0.f36024e = r4
            java.lang.Object r9 = r9.a(r4, r0)
            if (r9 != r1) goto L_0x0059
            return r1
        L_0x0059:
            r2 = r8
        L_0x005a:
            boolean r5 = sk.t.g(r9)
            r6 = 0
            r7 = 0
            if (r5 == 0) goto L_0x0081
            java.lang.Throwable r9 = sk.t.e(r9)
            java.lang.Exception r9 = (java.lang.Exception) r9
            com.sumsub.log.a r0 = com.sumsub.log.a.f32454a
            java.lang.String r1 = com.sumsub.log.c.a(r2)
            java.lang.String r4 = r9.getMessage()
            if (r4 != 0) goto L_0x0076
            java.lang.String r4 = ""
        L_0x0076:
            r0.e(r1, r4, r9)
            com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r2, r9, r7, r3, r7)
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.b.a(r6)
            return r9
        L_0x0081:
            boolean r5 = sk.t.g(r9)
            if (r5 == 0) goto L_0x0088
            goto L_0x0089
        L_0x0088:
            r7 = r9
        L_0x0089:
            com.sumsub.sns.core.domain.b r7 = (com.sumsub.sns.core.domain.b) r7
            if (r7 != 0) goto L_0x0092
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.b.a(r6)
            return r9
        L_0x0092:
            com.sumsub.sns.core.data.source.dynamic.b r5 = r2.f35990f
            r0.f36020a = r2
            r0.f36021b = r9
            r0.f36024e = r3
            java.lang.Object r0 = r5.c(r6, r0)
            if (r0 != r1) goto L_0x00a1
            return r1
        L_0x00a1:
            r1 = r9
            r9 = r0
            r0 = r2
        L_0x00a4:
            com.sumsub.sns.core.data.model.e r9 = (com.sumsub.sns.core.data.model.e) r9
            java.util.Map r9 = r9.A()
            sk.u.b(r1)
            com.sumsub.sns.core.domain.b r1 = (com.sumsub.sns.core.domain.b) r1
            com.sumsub.sns.core.presentation.form.model.CountriesData r2 = new com.sumsub.sns.core.presentation.form.model.CountriesData
            r2.<init>(r9, r1)
            r0.a((com.sumsub.sns.core.presentation.form.model.CountriesData) r2)
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.b.a(r4)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.questionnary.model.d.a(kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x00e3 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(boolean r14) {
        /*
            r13 = this;
            on.b0 r0 = r13.getViewState()
            java.util.List r0 = r0.b()
            java.lang.Object r0 = kotlin.collections.z.j0(r0)
            com.sumsub.sns.presentation.screen.questionnary.model.d$d r0 = (com.sumsub.sns.presentation.screen.questionnary.model.d.C0632d) r0
            if (r0 == 0) goto L_0x0156
            java.util.List r0 = r0.h()
            if (r0 != 0) goto L_0x0018
            goto L_0x0156
        L_0x0018:
            int r1 = r13.c()
            java.lang.Object r1 = r0.get(r1)
            com.sumsub.sns.core.presentation.form.HostViewModel$Page r1 = (com.sumsub.sns.core.presentation.form.HostViewModel.Page) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r3 = r0.iterator()
        L_0x002b:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x003f
            java.lang.Object r4 = r3.next()
            com.sumsub.sns.core.presentation.form.HostViewModel$Page r4 = (com.sumsub.sns.core.presentation.form.HostViewModel.Page) r4
            java.util.List r4 = r4.getItems()
            boolean unused = kotlin.collections.w.z(r2, r4)
            goto L_0x002b
        L_0x003f:
            com.sumsub.sns.core.presentation.form.model.ConditionValidator r3 = com.sumsub.sns.core.presentation.form.model.ConditionValidator.INSTANCE
            com.sumsub.sns.presentation.screen.questionnary.model.d$g r4 = r13.f35997m
            com.sumsub.sns.core.presentation.form.model.ConditionValidator$CheckResult r2 = r3.checkConditions(r2, r4)
            java.util.List r3 = r1.getItems()
            boolean r4 = r3 instanceof java.util.Collection
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L_0x0059
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L_0x0059
            goto L_0x00e5
        L_0x0059:
            java.util.Iterator r3 = r3.iterator()
        L_0x005d:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x00e5
            java.lang.Object r4 = r3.next()
            com.sumsub.sns.core.presentation.form.model.FormItem r4 = (com.sumsub.sns.core.presentation.form.model.FormItem) r4
            boolean r7 = r4 instanceof com.sumsub.sns.core.presentation.form.model.FormItem.Section
            if (r7 == 0) goto L_0x009a
            java.util.Set r7 = r2.getIllegalSectionIds()
            boolean r8 = r7 instanceof java.util.Collection
            if (r8 == 0) goto L_0x007c
            boolean r8 = r7.isEmpty()
            if (r8 == 0) goto L_0x007c
            goto L_0x00e0
        L_0x007c:
            java.util.Iterator r7 = r7.iterator()
        L_0x0080:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x00e0
            java.lang.Object r8 = r7.next()
            java.lang.String r8 = (java.lang.String) r8
            r9 = r4
            com.sumsub.sns.core.presentation.form.model.FormItem$Section r9 = (com.sumsub.sns.core.presentation.form.model.FormItem.Section) r9
            java.lang.String r9 = r9.getSectionId()
            boolean r8 = kotlin.jvm.internal.Intrinsics.a(r8, r9)
            if (r8 == 0) goto L_0x0080
            goto L_0x00de
        L_0x009a:
            java.util.Set r7 = r2.getIllegalItemIds()
            boolean r8 = r7 instanceof java.util.Collection
            if (r8 == 0) goto L_0x00a9
            boolean r8 = r7.isEmpty()
            if (r8 == 0) goto L_0x00a9
            goto L_0x00e0
        L_0x00a9:
            java.util.Iterator r7 = r7.iterator()
        L_0x00ad:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x00e0
            java.lang.Object r8 = r7.next()
            com.sumsub.sns.core.presentation.form.FieldId r8 = (com.sumsub.sns.core.presentation.form.FieldId) r8
            java.lang.String r9 = r8.getSectionId()
            java.lang.String r10 = r4.getSectionId()
            boolean r9 = kotlin.jvm.internal.Intrinsics.a(r9, r10)
            if (r9 == 0) goto L_0x00db
            java.lang.String r8 = r8.getItemId()
            com.sumsub.sns.core.data.source.applicant.remote.g r9 = r4.getItem()
            java.lang.String r9 = r9.p()
            boolean r8 = kotlin.jvm.internal.Intrinsics.a(r8, r9)
            if (r8 == 0) goto L_0x00db
            r8 = 1
            goto L_0x00dc
        L_0x00db:
            r8 = 0
        L_0x00dc:
            if (r8 == 0) goto L_0x00ad
        L_0x00de:
            r4 = 1
            goto L_0x00e1
        L_0x00e0:
            r4 = 0
        L_0x00e1:
            if (r4 != 0) goto L_0x005d
            r2 = 0
            goto L_0x00e6
        L_0x00e5:
            r2 = 1
        L_0x00e6:
            if (r2 != 0) goto L_0x00f5
            java.util.List r1 = r1.getItems()
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x00f3
            goto L_0x00f5
        L_0x00f3:
            r1 = 0
            goto L_0x00f6
        L_0x00f5:
            r1 = 1
        L_0x00f6:
            if (r1 != 0) goto L_0x00f9
            return
        L_0x00f9:
            com.sumsub.log.a r7 = com.sumsub.log.a.f32454a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            int r2 = r13.c()
            r1.append(r2)
            java.lang.String r2 = " page is empty"
            r1.append(r2)
            java.lang.String r9 = r1.toString()
            r10 = 0
            r11 = 4
            r12 = 0
            java.lang.String r8 = "Questionnaire"
            wg.a.d(r7, r8, r9, r10, r11, r12)
            int r1 = r13.c()
            int r0 = kotlin.collections.r.l(r0)
            if (r1 != r0) goto L_0x0124
            r0 = 1
            goto L_0x0125
        L_0x0124:
            r0 = 0
        L_0x0125:
            int r1 = r13.c()
            if (r1 != 0) goto L_0x012c
            r5 = 1
        L_0x012c:
            if (r0 != 0) goto L_0x0134
            if (r14 == 0) goto L_0x0134
            r13.m()
            goto L_0x0156
        L_0x0134:
            if (r5 == 0) goto L_0x0143
            if (r14 != 0) goto L_0x0143
            com.sumsub.sns.core.common.o$a r8 = com.sumsub.sns.core.common.o.a.f33519a
            r9 = 0
            r10 = 0
            r11 = 6
            r12 = 0
            r7 = r13
            com.sumsub.sns.core.presentation.base.SNSViewModel.finish$default(r7, r8, r9, r10, r11, r12)
            goto L_0x0156
        L_0x0143:
            if (r14 != 0) goto L_0x0149
            r13.n()
            goto L_0x0156
        L_0x0149:
            com.sumsub.sns.core.common.o$b r1 = new com.sumsub.sns.core.common.o$b
            r1.<init>(r6)
            r2 = 0
            r3 = 0
            r4 = 6
            r5 = 0
            r0 = r13
            com.sumsub.sns.core.presentation.base.SNSViewModel.finish$default(r0, r1, r2, r3, r4, r5)
        L_0x0156:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.questionnary.model.d.a(boolean):void");
    }

    private final void a(HostViewModel.Page page) {
        com.sumsub.sns.core.data.source.applicant.remote.p g10 = g();
        com.sumsub.sns.core.data.source.applicant.remote.p pVar = null;
        for (FormItem next : page.getItems()) {
            if (next instanceof FormItem.Section) {
                pVar = c.a(g10, ((FormItem.Section) next).getSectionId());
            }
        }
        if (pVar != null) {
            a(pVar);
        }
    }

    /* access modifiers changed from: private */
    public final void a(FormItem formItem, List<String> list) {
        com.sumsub.sns.core.data.source.applicant.remote.p pVar;
        if (!list.isEmpty()) {
            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
            wg.a.d(aVar, "Questionnaire", "handleFilesDeleted: " + formItem, (Throwable) null, 4, (Object) null);
            if (formItem instanceof FormItem.FileAttachment) {
                pVar = c.a(g(), ((FormItem.FileAttachment) formItem).getSectionId(), formItem.getItem().p(), (String) null);
            } else if (formItem instanceof FormItem.MultiFileAttachments) {
                ArrayList arrayList = new ArrayList();
                List<String> b10 = c.b(g(), ((FormItem.MultiFileAttachments) formItem).getSectionId(), formItem.getItem().p());
                if (b10 != null) {
                    arrayList.addAll(b10);
                }
                arrayList.removeAll(list);
                pVar = c.a(g(), ((FormItem.MultiFileAttachments) formItem).getSectionId(), formItem.getItem().p(), (List<String>) arrayList);
            } else {
                return;
            }
            a(pVar);
            l();
            c(false);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v14, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v8, resolved type: java.util.List<com.sumsub.sns.core.data.model.remote.k>} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(com.sumsub.sns.core.presentation.form.FieldId r11, java.util.List<com.sumsub.sns.core.data.model.remote.k> r12, kotlin.coroutines.d<? super kotlin.Unit> r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof com.sumsub.sns.presentation.screen.questionnary.model.d.f
            if (r0 == 0) goto L_0x0013
            r0 = r13
            com.sumsub.sns.presentation.screen.questionnary.model.d$f r0 = (com.sumsub.sns.presentation.screen.questionnary.model.d.f) r0
            int r1 = r0.f36018f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f36018f = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.presentation.screen.questionnary.model.d$f r0 = new com.sumsub.sns.presentation.screen.questionnary.model.d$f
            r0.<init>(r10, r13)
        L_0x0018:
            java.lang.Object r13 = r0.f36016d
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f36018f
            r3 = 1
            if (r2 == 0) goto L_0x003e
            if (r2 != r3) goto L_0x0036
            java.lang.Object r11 = r0.f36015c
            r12 = r11
            java.util.List r12 = (java.util.List) r12
            java.lang.Object r11 = r0.f36014b
            com.sumsub.sns.core.presentation.form.FieldId r11 = (com.sumsub.sns.core.presentation.form.FieldId) r11
            java.lang.Object r0 = r0.f36013a
            com.sumsub.sns.presentation.screen.questionnary.model.d r0 = (com.sumsub.sns.presentation.screen.questionnary.model.d) r0
            sk.u.b(r13)
            goto L_0x0075
        L_0x0036:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x003e:
            sk.u.b(r13)
            boolean r13 = r12.isEmpty()
            if (r13 == 0) goto L_0x004a
            kotlin.Unit r11 = kotlin.Unit.f39065a
            return r11
        L_0x004a:
            com.sumsub.log.a r4 = com.sumsub.log.a.f32454a
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r2 = "handleFilesUploaded: "
            r13.append(r2)
            r13.append(r11)
            java.lang.String r6 = r13.toString()
            r7 = 0
            r8 = 4
            r9 = 0
            java.lang.String r5 = "Questionnaire"
            wg.a.d(r4, r5, r6, r7, r8, r9)
            r0.f36013a = r10
            r0.f36014b = r11
            r0.f36015c = r12
            r0.f36018f = r3
            java.lang.Object r13 = r10.a((com.sumsub.sns.core.presentation.form.FieldId) r11, (kotlin.coroutines.d<? super com.sumsub.sns.core.presentation.form.model.FormItem>) r0)
            if (r13 != r1) goto L_0x0074
            return r1
        L_0x0074:
            r0 = r10
        L_0x0075:
            com.sumsub.sns.core.presentation.form.model.FormItem r13 = (com.sumsub.sns.core.presentation.form.model.FormItem) r13
            if (r13 != 0) goto L_0x007c
            kotlin.Unit r11 = kotlin.Unit.f39065a
            return r11
        L_0x007c:
            boolean r1 = r13 instanceof com.sumsub.sns.core.presentation.form.model.FormItem.FileAttachment
            if (r1 == 0) goto L_0x00a3
            java.lang.Object r12 = kotlin.collections.z.j0(r12)
            com.sumsub.sns.core.data.model.remote.k r12 = (com.sumsub.sns.core.data.model.remote.k) r12
            if (r12 == 0) goto L_0x00a0
            java.lang.String r12 = r12.q()
            if (r12 != 0) goto L_0x008f
            goto L_0x00a0
        L_0x008f:
            com.sumsub.sns.core.data.source.applicant.remote.p r13 = r0.g()
            java.lang.String r1 = r11.getSectionId()
            java.lang.String r11 = r11.getItemId()
            com.sumsub.sns.core.data.source.applicant.remote.p r11 = com.sumsub.sns.presentation.screen.questionnary.model.c.a((com.sumsub.sns.core.data.source.applicant.remote.p) r13, (java.lang.String) r1, (java.lang.String) r11, (java.lang.String) r12)
            goto L_0x00f3
        L_0x00a0:
            kotlin.Unit r11 = kotlin.Unit.f39065a
            return r11
        L_0x00a3:
            boolean r13 = r13 instanceof com.sumsub.sns.core.presentation.form.model.FormItem.MultiFileAttachments
            if (r13 == 0) goto L_0x0100
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.Iterator r12 = r12.iterator()
        L_0x00b0:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto L_0x00ca
            java.lang.Object r1 = r12.next()
            com.sumsub.sns.core.data.model.remote.k r1 = (com.sumsub.sns.core.data.model.remote.k) r1
            if (r1 == 0) goto L_0x00c3
            java.lang.String r1 = r1.q()
            goto L_0x00c4
        L_0x00c3:
            r1 = 0
        L_0x00c4:
            if (r1 == 0) goto L_0x00b0
            r13.add(r1)
            goto L_0x00b0
        L_0x00ca:
            java.util.List r12 = kotlin.collections.z.V0(r13)
            com.sumsub.sns.core.data.source.applicant.remote.p r13 = r0.g()
            java.lang.String r1 = r11.getSectionId()
            java.lang.String r2 = r11.getItemId()
            java.util.List r13 = com.sumsub.sns.presentation.screen.questionnary.model.c.b(r13, r1, r2)
            if (r13 == 0) goto L_0x00e3
            r12.addAll(r13)
        L_0x00e3:
            com.sumsub.sns.core.data.source.applicant.remote.p r13 = r0.g()
            java.lang.String r1 = r11.getSectionId()
            java.lang.String r11 = r11.getItemId()
            com.sumsub.sns.core.data.source.applicant.remote.p r11 = com.sumsub.sns.presentation.screen.questionnary.model.c.a((com.sumsub.sns.core.data.source.applicant.remote.p) r13, (java.lang.String) r1, (java.lang.String) r11, (java.util.List<java.lang.String>) r12)
        L_0x00f3:
            r0.a((com.sumsub.sns.core.data.source.applicant.remote.p) r11)
            r11 = 0
            r0.c((boolean) r11)
            r0.l()
            kotlin.Unit r11 = kotlin.Unit.f39065a
            return r11
        L_0x0100:
            kotlin.Unit r11 = kotlin.Unit.f39065a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.questionnary.model.d.a(com.sumsub.sns.core.presentation.form.FieldId, java.util.List, kotlin.coroutines.d):java.lang.Object");
    }

    private final Object a(FieldId fieldId, kotlin.coroutines.d<? super FormItem> dVar) {
        FormItem a10 = f.a(((C0632d) currentState()).h(), fieldId);
        if (a10 != null) {
            return a10;
        }
        if (!((C0632d) currentState()).h().isEmpty()) {
            return null;
        }
        wg.a.d(com.sumsub.log.a.f32454a, "Questionnaire", "loading page list ...", (Throwable) null, 4, (Object) null);
        List<HostViewModel.Page> i10 = i();
        if (i10 != null) {
            return f.a(i10, fieldId);
        }
        return null;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00df  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(android.content.Context r22, java.util.List<? extends android.net.Uri> r23, java.lang.String r24, kotlin.coroutines.d<? super java.util.List<com.sumsub.sns.core.data.model.m>> r25) {
        /*
            r21 = this;
            r0 = r25
            boolean r1 = r0 instanceof com.sumsub.sns.presentation.screen.questionnary.model.d.e
            if (r1 == 0) goto L_0x0017
            r1 = r0
            com.sumsub.sns.presentation.screen.questionnary.model.d$e r1 = (com.sumsub.sns.presentation.screen.questionnary.model.d.e) r1
            int r2 = r1.f36012h
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0017
            int r2 = r2 - r3
            r1.f36012h = r2
            r2 = r21
            goto L_0x001e
        L_0x0017:
            com.sumsub.sns.presentation.screen.questionnary.model.d$e r1 = new com.sumsub.sns.presentation.screen.questionnary.model.d$e
            r2 = r21
            r1.<init>(r2, r0)
        L_0x001e:
            java.lang.Object r0 = r1.f36010f
            java.lang.Object r3 = vk.d.f()
            int r4 = r1.f36012h
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L_0x0054
            if (r4 != r6) goto L_0x004c
            java.lang.Object r4 = r1.f36009e
            java.util.Collection r4 = (java.util.Collection) r4
            java.lang.Object r7 = r1.f36008d
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r8 = r1.f36007c
            java.util.Collection r8 = (java.util.Collection) r8
            java.lang.Object r9 = r1.f36006b
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r10 = r1.f36005a
            android.content.Context r10 = (android.content.Context) r10
            sk.u.b(r0)
            r20 = r3
            r3 = r1
            r1 = r9
            r9 = r7
            r7 = r20
            goto L_0x00c0
        L_0x004c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0054:
            sk.u.b(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r4 = r23.iterator()
        L_0x0060:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L_0x0084
            java.lang.Object r7 = r4.next()
            r8 = r7
            android.net.Uri r8 = (android.net.Uri) r8
            java.lang.String r8 = r8.getPath()
            if (r8 == 0) goto L_0x007c
            int r8 = r8.length()
            if (r8 != 0) goto L_0x007a
            goto L_0x007c
        L_0x007a:
            r8 = 0
            goto L_0x007d
        L_0x007c:
            r8 = 1
        L_0x007d:
            r8 = r8 ^ r6
            if (r8 == 0) goto L_0x0060
            r0.add(r7)
            goto L_0x0060
        L_0x0084:
            java.util.ArrayList r4 = new java.util.ArrayList
            r7 = 10
            int r7 = kotlin.collections.s.u(r0, r7)
            r4.<init>(r7)
            java.util.Iterator r0 = r0.iterator()
            r8 = r0
            r7 = r4
            r0 = r22
            r4 = r3
            r3 = r1
            r1 = r24
        L_0x009b:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L_0x0118
            java.lang.Object r9 = r8.next()
            android.net.Uri r9 = (android.net.Uri) r9
            r3.f36005a = r0
            r3.f36006b = r1
            r3.f36007c = r7
            r3.f36008d = r8
            r3.f36009e = r7
            r3.f36012h = r6
            java.lang.Object r9 = com.sumsub.sns.core.common.h.b(r9, r0, r3)
            if (r9 != r4) goto L_0x00ba
            return r4
        L_0x00ba:
            r10 = r0
            r0 = r9
            r9 = r8
            r8 = r7
            r7 = r4
            r4 = r8
        L_0x00c0:
            java.lang.String r0 = (java.lang.String) r0
            r11 = 0
            if (r0 == 0) goto L_0x00f9
            r12 = 2
            java.lang.String r13 = "file://"
            boolean r12 = kotlin.text.r.R(r0, r13, r5, r12, r11)
            if (r12 != 0) goto L_0x00dc
            int r12 = r0.length()
            if (r12 != 0) goto L_0x00d6
            r12 = 1
            goto L_0x00d7
        L_0x00d6:
            r12 = 0
        L_0x00d7:
            if (r12 != 0) goto L_0x00da
            goto L_0x00dc
        L_0x00da:
            r12 = 0
            goto L_0x00dd
        L_0x00dc:
            r12 = 1
        L_0x00dd:
            if (r12 == 0) goto L_0x00e1
            r13 = r0
            goto L_0x00e2
        L_0x00e1:
            r13 = r11
        L_0x00e2:
            if (r13 == 0) goto L_0x00f9
            java.io.File r0 = new java.io.File
            r16 = 0
            r17 = 4
            r18 = 0
            java.lang.String r14 = "file://"
            java.lang.String r15 = ""
            java.lang.String r11 = kotlin.text.r.L(r13, r14, r15, r16, r17, r18)
            r0.<init>(r11)
            r13 = r0
            goto L_0x00fa
        L_0x00f9:
            r13 = r11
        L_0x00fa:
            com.sumsub.sns.core.data.model.m r0 = new com.sumsub.sns.core.data.model.m
            com.sumsub.sns.core.data.model.p$a r11 = com.sumsub.sns.core.data.model.p.f33888b
            java.lang.String r15 = r11.c()
            r16 = 0
            r17 = 0
            r18 = 32
            r19 = 0
            r11 = r0
            r12 = r13
            r14 = r1
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19)
            r4.add(r0)
            r4 = r7
            r7 = r8
            r8 = r9
            r0 = r10
            goto L_0x009b
        L_0x0118:
            java.util.List r7 = (java.util.List) r7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.questionnary.model.d.a(android.content.Context, java.util.List, java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final void a(String str, Exception exc) {
        y1 unused = k.d(v0.a(this), m2.f43810a, (o0) null, new o(str, exc, (kotlin.coroutines.d<? super o>) null), 2, (Object) null);
    }

    private final void a(com.sumsub.sns.core.data.source.applicant.remote.p pVar) {
        com.sumsub.sns.core.data.source.applicant.remote.t f10 = f();
        com.sumsub.sns.core.data.source.applicant.remote.t tVar = null;
        if (f10 != null) {
            tVar = com.sumsub.sns.core.data.source.applicant.remote.t.a(f10, (String) null, r.p(pVar), 1, (Object) null);
        }
        a(tVar);
    }
}
