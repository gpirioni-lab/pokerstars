package com.sumsub.sns.presentation.screen.preview.applicantdata;

import android.content.Context;
import androidx.lifecycle.v0;
import com.sumsub.log.LoggerType;
import com.sumsub.sns.core.common.o;
import com.sumsub.sns.core.common.w0;
import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.data.model.FieldName;
import com.sumsub.sns.core.data.model.g;
import com.sumsub.sns.core.data.model.h;
import com.sumsub.sns.core.data.model.n;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.presentation.form.FieldId;
import com.sumsub.sns.core.presentation.form.HostViewModel;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import com.sumsub.sns.presentation.screen.preview.b;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.y;
import ln.m0;
import ln.o0;
import ln.y1;
import on.l0;
import on.x;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0003\u001e!WB?\u0012\u0006\u0010L\u001a\u00020K\u0012\u0006\u0010N\u001a\u00020M\u0012\u0006\u0010P\u001a\u00020O\u0012\u0006\u0010R\u001a\u00020Q\u0012\u0006\u0010&\u001a\u00020$\u0012\u0006\u0010T\u001a\u00020S\u0012\u0006\u0010*\u001a\u00020'¢\u0006\u0004\bU\u0010VJ\b\u0010\u0004\u001a\u00020\u0002H\u0014J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0014J\u001a\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J'\u0010\b\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0013J\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u0006\u0010\u0017\u001a\u00020\u0007J\b\u0010\u0018\u001a\u00020\u0007H\u0002J%\u0010\b\u001a\u00020\u00072\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u001cJ\u001c\u0010\u001e\u001a\u00020\u0005*\u00020\u001d2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\fH\u0002J\u001c\u0010\b\u001a\u00020\u0005*\u00020\u001d2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0013\u0010\b\u001a\u00020\u001fH@ø\u0001\u0000¢\u0006\u0004\b\b\u0010 J\u000e\u0010!\u001a\u0004\u0018\u00010\f*\u00020\fH\u0002J\u0016\u0010\b\u001a\u0004\u0018\u00010\f*\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\"H\u0002J\u0016\u0010\b\u001a\u0004\u0018\u00010\f*\u00020\u000f2\u0006\u0010\u000b\u001a\u00020#H\u0002R\u0014\u0010&\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010%R\u0014\u0010*\u001a\u00020'8\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00101\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u00106\u001a\b\u0012\u0004\u0012\u000203028\u0002X\u0004¢\u0006\u0006\n\u0004\b4\u00105RC\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f072\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f078B@BX\u0002¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b!\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u0002030C8VX\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0016\u0010J\u001a\u0004\u0018\u00010G8BX\u0004¢\u0006\u0006\u001a\u0004\bH\u0010I\u0002\u0004\n\u0002\b\u0019¨\u0006X"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/applicantdata/c;", "Lcom/sumsub/sns/presentation/screen/preview/b;", "Lcom/sumsub/sns/presentation/screen/preview/applicantdata/c$d;", "Lcom/sumsub/sns/core/presentation/form/HostViewModel;", "i", "", "show", "", "a", "onPrepared", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "field", "", "value", "onFieldValueChanged", "Lcom/sumsub/sns/core/data/model/g;", "applicant", "Lcom/sumsub/sns/core/data/model/e;", "config", "(Lcom/sumsub/sns/core/data/model/g;Lcom/sumsub/sns/core/data/model/e;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/model/n;", "error", "onHandleError", "m", "l", "", "Lcom/sumsub/sns/domain/b;", "errors", "(Ljava/util/List;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/model/h;", "b", "Lcom/sumsub/sns/presentation/screen/preview/applicantdata/c$b;", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "c", "Lcom/sumsub/sns/core/data/model/h$d;", "Lcom/sumsub/sns/core/data/model/h$c;", "Lcom/sumsub/sns/domain/k;", "Lcom/sumsub/sns/domain/k;", "uploadApplicantDataUseCase", "Lcom/sumsub/sns/core/common/w0;", "n", "Lcom/sumsub/sns/core/common/w0;", "tinValidator", "Lcom/sumsub/sns/domain/c;", "o", "Lcom/sumsub/sns/domain/c;", "resources", "p", "Z", "allowCountryStateDropdownBecomeAutoRequired", "Lon/x;", "Lcom/sumsub/sns/core/presentation/form/HostViewModel$FormViewState;", "q", "Lon/x;", "_formViewState", "", "<set-?>", "r", "Lcom/sumsub/sns/core/presentation/screen/base/a;", "k", "()Ljava/util/Map;", "(Ljava/util/Map;)V", "fieldValueCache", "Ljava/text/SimpleDateFormat;", "s", "Ljava/text/SimpleDateFormat;", "backEndDateFormat", "Lon/l0;", "getFormViewState", "()Lon/l0;", "formViewState", "Lcom/sumsub/sns/core/data/model/g$c$a;", "j", "()Lcom/sumsub/sns/core/data/model/g$c$a;", "docSet", "Lcom/sumsub/sns/core/data/model/Document;", "document", "Landroidx/lifecycle/n0;", "savedStateHandle", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "Lcom/sumsub/sns/core/domain/a;", "countriesUseCase", "<init>", "(Lcom/sumsub/sns/core/data/model/Document;Landroidx/lifecycle/n0;Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/dynamic/b;Lcom/sumsub/sns/domain/k;Lcom/sumsub/sns/core/domain/a;Lcom/sumsub/sns/core/common/w0;)V", "d", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class c extends com.sumsub.sns.presentation.screen.preview.b<d> implements HostViewModel {

    /* renamed from: t  reason: collision with root package name */
    static final /* synthetic */ kotlin.reflect.l<Object>[] f35308t = {n0.f(new y(c.class, "fieldValueCache", "getFieldValueCache()Ljava/util/Map;", 0))};
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public final com.sumsub.sns.domain.k f35309m;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public final w0 f35310n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public com.sumsub.sns.domain.c f35311o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public final boolean f35312p = com.sumsub.ff.a.f32415a.b().g();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public final x<HostViewModel.FormViewState> f35313q = on.n0.a(new HostViewModel.FormViewState(0, r.j(), (String) null, new HostViewModel.ValidationStrings((String) null, (String) null, 3, (DefaultConstructorMarker) null)));
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final com.sumsub.sns.core.presentation.screen.base.a f35314r;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final SimpleDateFormat f35315s;

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/applicantdata/c$d;", "state", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.applicantdata.SNSApplicantDataDocumentViewModel$1", f = "SNSApplicantDataDocumentViewModel.kt", l = {}, m = "invokeSuspend")
    static final class a extends kotlin.coroutines.jvm.internal.l implements Function2<d, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35316a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f35317b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c f35318c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(c cVar, kotlin.coroutines.d<? super a> dVar) {
            super(2, dVar);
            this.f35318c = cVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull d dVar, kotlin.coroutines.d<? super Unit> dVar2) {
            return ((a) create(dVar, dVar2)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            a aVar = new a(this.f35318c, dVar);
            aVar.f35317b = obj;
            return aVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            String str;
            String str2;
            Object unused = d.f();
            if (this.f35316a == 0) {
                u.b(obj);
                d dVar = (d) this.f35317b;
                x j10 = this.f35318c.f35313q;
                CharSequence p10 = dVar.p();
                if (p10 != null) {
                    str = p10.toString();
                } else {
                    str = null;
                }
                CharSequence o10 = dVar.o();
                if (o10 != null) {
                    str2 = o10.toString();
                } else {
                    str2 = null;
                }
                j10.setValue(new HostViewModel.FormViewState(0, q.e(new HostViewModel.Page(0, str, str2, dVar.l())), (String) null, new HostViewModel.ValidationStrings((String) null, (String) null, 3, (DefaultConstructorMarker) null)));
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/applicantdata/c$b;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "a", "Ljava/lang/CharSequence;", "c", "()Ljava/lang/CharSequence;", "message", "b", "d", "positiveButton", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements SNSViewModel.SNSViewModelEvent {

        /* renamed from: a  reason: collision with root package name */
        private final CharSequence f35319a;

        /* renamed from: b  reason: collision with root package name */
        private final CharSequence f35320b;

        public b(CharSequence charSequence, CharSequence charSequence2) {
            this.f35319a = charSequence;
            this.f35320b = charSequence2;
        }

        public final CharSequence c() {
            return this.f35319a;
        }

        public final CharSequence d() {
            return this.f35320b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.a(this.f35319a, bVar.f35319a) && Intrinsics.a(this.f35320b, bVar.f35320b);
        }

        public int hashCode() {
            CharSequence charSequence = this.f35319a;
            int i10 = 0;
            int hashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
            CharSequence charSequence2 = this.f35320b;
            if (charSequence2 != null) {
                i10 = charSequence2.hashCode();
            }
            return hashCode + i10;
        }

        @NotNull
        public String toString() {
            return "ErrorEvent(message=" + this.f35319a + ", positiveButton=" + this.f35320b + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/applicantdata/c$c;", "Lcom/sumsub/sns/presentation/screen/preview/b$c;", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.presentation.screen.preview.applicantdata.c$c  reason: collision with other inner class name */
    public static final class C0608c extends b.c {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final C0608c f35321a = new C0608c();

        private C0608c() {
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class e {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f35330a;

        static {
            int[] iArr = new int[FieldName.values().length];
            iArr[FieldName.countryOfBirth.ordinal()] = 1;
            iArr[FieldName.country.ordinal()] = 2;
            iArr[FieldName.taxResidenceCountry.ordinal()] = 3;
            iArr[FieldName.stateOfBirth.ordinal()] = 4;
            iArr[FieldName.state.ordinal()] = 5;
            iArr[FieldName.firstName.ordinal()] = 6;
            iArr[FieldName.lastName.ordinal()] = 7;
            iArr[FieldName.middleName.ordinal()] = 8;
            iArr[FieldName.tin.ordinal()] = 9;
            iArr[FieldName.phone.ordinal()] = 10;
            iArr[FieldName.placeOfBirth.ordinal()] = 11;
            iArr[FieldName.legalName.ordinal()] = 12;
            iArr[FieldName.gender.ordinal()] = 13;
            iArr[FieldName.nationality.ordinal()] = 14;
            iArr[FieldName.dob.ordinal()] = 15;
            iArr[FieldName.email.ordinal()] = 16;
            iArr[FieldName.buildingNumber.ordinal()] = 17;
            iArr[FieldName.flatNumber.ordinal()] = 18;
            iArr[FieldName.postCode.ordinal()] = 19;
            iArr[FieldName.street.ordinal()] = 20;
            iArr[FieldName.subStreet.ordinal()] = 21;
            iArr[FieldName.town.ordinal()] = 22;
            f35330a = iArr;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.applicantdata.SNSApplicantDataDocumentViewModel", f = "SNSApplicantDataDocumentViewModel.kt", l = {467, 468}, m = "getErrorWarning")
    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f35331a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f35332b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c f35333c;

        /* renamed from: d  reason: collision with root package name */
        int f35334d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(c cVar, kotlin.coroutines.d<? super f> dVar) {
            super(dVar);
            this.f35333c = cVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f35332b = obj;
            this.f35334d |= Integer.MIN_VALUE;
            return this.f35333c.a((kotlin.coroutines.d<? super b>) this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.applicantdata.SNSApplicantDataDocumentViewModel$onDataLoaded$3", f = "SNSApplicantDataDocumentViewModel.kt", l = {181}, m = "invokeSuspend")
    static final class g extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35335a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f35336b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(c cVar, kotlin.coroutines.d<? super g> dVar) {
            super(2, dVar);
            this.f35336b = cVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((g) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new g(this.f35336b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f35335a;
            if (i10 == 0) {
                u.b(obj);
                this.f35336b.l();
                c cVar = this.f35336b;
                this.f35335a = 1;
                if (cVar.a((List<com.sumsub.sns.domain.b>) null, (kotlin.coroutines.d<? super Unit>) this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.f35336b.a(true);
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.applicantdata.SNSApplicantDataDocumentViewModel$onFieldValueChanged$1", f = "SNSApplicantDataDocumentViewModel.kt", l = {156}, m = "invokeSuspend")
    static final class h extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35337a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f35338b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(c cVar, kotlin.coroutines.d<? super h> dVar) {
            super(2, dVar);
            this.f35338b = cVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((h) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new h(this.f35338b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f35337a;
            if (i10 == 0) {
                u.b(obj);
                c cVar = this.f35338b;
                this.f35337a = 1;
                if (cVar.a((List<com.sumsub.sns.domain.b>) null, (kotlin.coroutines.d<? super Unit>) this) == f10) {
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

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/applicantdata/c$d;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.applicantdata.SNSApplicantDataDocumentViewModel$onPrepared$1", f = "SNSApplicantDataDocumentViewModel.kt", l = {124, 125, 126}, m = "invokeSuspend")
    static final class i extends kotlin.coroutines.jvm.internal.l implements Function2<d, kotlin.coroutines.d<? super d>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f35339a;

        /* renamed from: b  reason: collision with root package name */
        Object f35340b;

        /* renamed from: c  reason: collision with root package name */
        int f35341c;

        /* renamed from: d  reason: collision with root package name */
        /* synthetic */ Object f35342d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ c f35343e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(c cVar, kotlin.coroutines.d<? super i> dVar) {
            super(2, dVar);
            this.f35343e = cVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull d dVar, kotlin.coroutines.d<? super d> dVar2) {
            return ((i) create(dVar, dVar2)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            i iVar = new i(this.f35343e, dVar);
            iVar.f35342d = obj;
            return iVar;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v9, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: com.sumsub.sns.presentation.screen.preview.applicantdata.c$d} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x0082 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x0083  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r12.f35341c
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L_0x0040
                if (r1 == r4) goto L_0x0038
                if (r1 == r3) goto L_0x002c
                if (r1 != r2) goto L_0x0024
                java.lang.Object r0 = r12.f35340b
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                java.lang.Object r1 = r12.f35339a
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                java.lang.Object r2 = r12.f35342d
                com.sumsub.sns.presentation.screen.preview.applicantdata.c$d r2 = (com.sumsub.sns.presentation.screen.preview.applicantdata.c.d) r2
                sk.u.b(r13)
                r6 = r0
                r5 = r1
                r0 = r2
                goto L_0x0087
            L_0x0024:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L_0x002c:
                java.lang.Object r1 = r12.f35339a
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                java.lang.Object r3 = r12.f35342d
                com.sumsub.sns.presentation.screen.preview.applicantdata.c$d r3 = (com.sumsub.sns.presentation.screen.preview.applicantdata.c.d) r3
                sk.u.b(r13)
                goto L_0x006e
            L_0x0038:
                java.lang.Object r1 = r12.f35342d
                com.sumsub.sns.presentation.screen.preview.applicantdata.c$d r1 = (com.sumsub.sns.presentation.screen.preview.applicantdata.c.d) r1
                sk.u.b(r13)
                goto L_0x0057
            L_0x0040:
                sk.u.b(r13)
                java.lang.Object r13 = r12.f35342d
                r1 = r13
                com.sumsub.sns.presentation.screen.preview.applicantdata.c$d r1 = (com.sumsub.sns.presentation.screen.preview.applicantdata.c.d) r1
                com.sumsub.sns.presentation.screen.preview.applicantdata.c r13 = r12.f35343e
                r12.f35342d = r1
                r12.f35341c = r4
                java.lang.String r4 = "sns_step_APPLICANT_DATA_title"
                java.lang.Object r13 = r13.getString(r4, r12)
                if (r13 != r0) goto L_0x0057
                return r0
            L_0x0057:
                java.lang.CharSequence r13 = (java.lang.CharSequence) r13
                com.sumsub.sns.presentation.screen.preview.applicantdata.c r4 = r12.f35343e
                r12.f35342d = r1
                r12.f35339a = r13
                r12.f35341c = r3
                java.lang.String r3 = "sns_step_APPLICANT_DATA_prompt"
                java.lang.Object r3 = r4.getString(r3, r12)
                if (r3 != r0) goto L_0x006a
                return r0
            L_0x006a:
                r11 = r1
                r1 = r13
                r13 = r3
                r3 = r11
            L_0x006e:
                java.lang.CharSequence r13 = (java.lang.CharSequence) r13
                com.sumsub.sns.presentation.screen.preview.applicantdata.c r4 = r12.f35343e
                r12.f35342d = r3
                r12.f35339a = r1
                r12.f35340b = r13
                r12.f35341c = r2
                java.lang.String r2 = "sns_data_action_submit"
                java.lang.Object r2 = r4.getString(r2, r12)
                if (r2 != r0) goto L_0x0083
                return r0
            L_0x0083:
                r6 = r13
                r5 = r1
                r13 = r2
                r0 = r3
            L_0x0087:
                r7 = r13
                java.lang.CharSequence r7 = (java.lang.CharSequence) r7
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r8 = 0
                r9 = 143(0x8f, float:2.0E-43)
                r10 = 0
                com.sumsub.sns.presentation.screen.preview.applicantdata.c$d r13 = com.sumsub.sns.presentation.screen.preview.applicantdata.c.d.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.applicantdata.c.i.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.applicantdata.SNSApplicantDataDocumentViewModel$onSubmitClick$1", f = "SNSApplicantDataDocumentViewModel.kt", l = {331}, m = "invokeSuspend")
    static final class j extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35344a;

        /* renamed from: b  reason: collision with root package name */
        private /* synthetic */ Object f35345b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c f35346c;

        @Metadata(bv = {}, d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.applicantdata.SNSApplicantDataDocumentViewModel$onSubmitClick$1$1", f = "SNSApplicantDataDocumentViewModel.kt", l = {332, 373, 374, 438}, m = "invokeSuspend")
        static final class a extends kotlin.coroutines.jvm.internal.l implements Function1<kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: a  reason: collision with root package name */
            Object f35347a;

            /* renamed from: b  reason: collision with root package name */
            Object f35348b;

            /* renamed from: c  reason: collision with root package name */
            Object f35349c;

            /* renamed from: d  reason: collision with root package name */
            int f35350d;

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ c f35351e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ m0 f35352f;

            @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/applicantdata/c$d;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
            @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.applicantdata.SNSApplicantDataDocumentViewModel$onSubmitClick$1$1$2", f = "SNSApplicantDataDocumentViewModel.kt", l = {}, m = "invokeSuspend")
            /* renamed from: com.sumsub.sns.presentation.screen.preview.applicantdata.c$j$a$a  reason: collision with other inner class name */
            static final class C0609a extends kotlin.coroutines.jvm.internal.l implements Function2<d, kotlin.coroutines.d<? super d>, Object> {

                /* renamed from: a  reason: collision with root package name */
                int f35353a;

                /* renamed from: b  reason: collision with root package name */
                /* synthetic */ Object f35354b;

                C0609a(kotlin.coroutines.d<? super C0609a> dVar) {
                    super(2, dVar);
                }

                /* renamed from: a */
                public final Object invoke(@NotNull d dVar, kotlin.coroutines.d<? super d> dVar2) {
                    return ((C0609a) create(dVar, dVar2)).invokeSuspend(Unit.f39065a);
                }

                @NotNull
                public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                    C0609a aVar = new C0609a(dVar);
                    aVar.f35354b = obj;
                    return aVar;
                }

                public final Object invokeSuspend(@NotNull Object obj) {
                    Object unused = d.f();
                    if (this.f35353a == 0) {
                        u.b(obj);
                        return d.a((d) this.f35354b, (com.sumsub.sns.domain.c) null, r.j(), (List) null, (String) null, (CharSequence) null, (CharSequence) null, (CharSequence) null, false, com.plaid.internal.f.SDK_ASSET_ILLUSTRATION_ROUTING_NUMBER_SEARCH_CIRCLE_VALUE, (Object) null);
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/sumsub/sns/core/data/model/h$d;", "it", "", "a", "(Lcom/sumsub/sns/core/data/model/h$d;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
            static final class b extends t implements Function1<h.d, Boolean> {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ c f35355a;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                b(c cVar) {
                    super(1);
                    this.f35355a = cVar;
                }

                @NotNull
                /* renamed from: a */
                public final Boolean invoke(@NotNull h.d dVar) {
                    CharSequence charSequence = (CharSequence) this.f35355a.k().get(dVar.q().getValue());
                    return Boolean.valueOf(!(charSequence == null || charSequence.length() == 0));
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/sumsub/sns/core/data/model/h$d;", "it", "Lkotlin/Pair;", "", "a", "(Lcom/sumsub/sns/core/data/model/h$d;)Lkotlin/Pair;"}, k = 3, mv = {1, 7, 1})
            /* renamed from: com.sumsub.sns.presentation.screen.preview.applicantdata.c$j$a$c  reason: collision with other inner class name */
            static final class C0610c extends t implements Function1<h.d, Pair<? extends String, ? extends String>> {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ c f35356a;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                C0610c(c cVar) {
                    super(1);
                    this.f35356a = cVar;
                }

                @NotNull
                /* renamed from: a */
                public final Pair<String, String> invoke(@NotNull h.d dVar) {
                    String value = dVar.q().getValue();
                    String str = (String) this.f35356a.k().get(dVar.q().getValue());
                    if (str == null) {
                        str = "";
                    }
                    return sk.y.a(value, str);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/sumsub/sns/core/data/model/h$d;", "it", "", "a", "(Lcom/sumsub/sns/core/data/model/h$d;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
            static final class d extends t implements Function1<h.d, Boolean> {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ c f35357a;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                d(c cVar) {
                    super(1);
                    this.f35357a = cVar;
                }

                @NotNull
                /* renamed from: a */
                public final Boolean invoke(@NotNull h.d dVar) {
                    boolean z10;
                    CharSequence charSequence = (CharSequence) this.f35357a.k().get(dVar.q().getValue());
                    boolean z11 = false;
                    if (charSequence == null || charSequence.length() == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10 && dVar.w()) {
                        z11 = true;
                    }
                    return Boolean.valueOf(z11);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/sumsub/sns/core/data/model/h$d;", "it", "Lkotlin/Pair;", "", "a", "(Lcom/sumsub/sns/core/data/model/h$d;)Lkotlin/Pair;"}, k = 3, mv = {1, 7, 1})
            static final class e extends t implements Function1<h.d, Pair<? extends String, ? extends String>> {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ c f35358a;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                e(c cVar) {
                    super(1);
                    this.f35358a = cVar;
                }

                @NotNull
                /* renamed from: a */
                public final Pair<String, String> invoke(@NotNull h.d dVar) {
                    String value = dVar.q().getValue();
                    String str = (String) this.f35358a.k().get(dVar.q().getValue());
                    if (str == null) {
                        str = "";
                    }
                    return sk.y.a(value, str);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/sumsub/sns/core/data/model/h$c;", "it", "Lcom/sumsub/sns/core/data/model/remote/e;", "a", "(Lcom/sumsub/sns/core/data/model/h$c;)Lcom/sumsub/sns/core/data/model/remote/e;"}, k = 3, mv = {1, 7, 1})
            static final class f extends t implements Function1<h.c, com.sumsub.sns.core.data.model.remote.e> {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ c f35359a;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                f(c cVar) {
                    super(1);
                    this.f35359a = cVar;
                }

                @NotNull
                /* renamed from: a */
                public final com.sumsub.sns.core.data.model.remote.e invoke(@NotNull h.c cVar) {
                    String i10 = cVar.i();
                    String str = (String) this.f35359a.k().get(cVar.i());
                    if (str == null) {
                        str = "";
                    }
                    return new com.sumsub.sns.core.data.model.remote.e(i10, str);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/sumsub/sns/core/data/model/h$d;", "it", "", "a", "(Lcom/sumsub/sns/core/data/model/h$d;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
            static final class g extends t implements Function1<h.d, Boolean> {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ c f35360a;

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ com.sumsub.sns.core.data.model.g f35361b;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                g(c cVar, com.sumsub.sns.core.data.model.g gVar) {
                    super(1);
                    this.f35360a = cVar;
                    this.f35361b = gVar;
                }

                @NotNull
                /* renamed from: a */
                public final Boolean invoke(@NotNull h.d dVar) {
                    c cVar = this.f35360a;
                    com.sumsub.sns.core.data.model.g gVar = this.f35361b;
                    String str = (String) cVar.k().get(dVar.q().getValue());
                    if (str == null) {
                        str = "";
                    }
                    return Boolean.valueOf(cVar.a((com.sumsub.sns.core.data.model.h) dVar, gVar, str));
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/sumsub/sns/core/data/model/h$d;", "it", "", "a", "(Lcom/sumsub/sns/core/data/model/h$d;)Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
            static final class h extends t implements Function1<h.d, String> {

                /* renamed from: a  reason: collision with root package name */
                public static final h f35362a = new h();

                h() {
                    super(1);
                }

                @NotNull
                /* renamed from: a */
                public final String invoke(@NotNull h.d dVar) {
                    return dVar.q().getValue();
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/sumsub/sns/core/data/model/h$d;", "it", "", "a", "(Lcom/sumsub/sns/core/data/model/h$d;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
            static final class i extends t implements Function1<h.d, Boolean> {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ c f35363a;

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ com.sumsub.sns.core.data.model.g f35364b;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                i(c cVar, com.sumsub.sns.core.data.model.g gVar) {
                    super(1);
                    this.f35363a = cVar;
                    this.f35364b = gVar;
                }

                @NotNull
                /* renamed from: a */
                public final Boolean invoke(@NotNull h.d dVar) {
                    c cVar = this.f35363a;
                    com.sumsub.sns.core.data.model.g gVar = this.f35364b;
                    String str = (String) cVar.k().get(dVar.q().getValue());
                    if (str == null) {
                        str = "";
                    }
                    return Boolean.valueOf(cVar.b(dVar, gVar, str));
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/sumsub/sns/core/data/model/h$d;", "it", "", "a", "(Lcom/sumsub/sns/core/data/model/h$d;)Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
            /* renamed from: com.sumsub.sns.presentation.screen.preview.applicantdata.c$j$a$j  reason: collision with other inner class name */
            static final class C0611j extends t implements Function1<h.d, String> {

                /* renamed from: a  reason: collision with root package name */
                public static final C0611j f35365a = new C0611j();

                C0611j() {
                    super(1);
                }

                @NotNull
                /* renamed from: a */
                public final String invoke(@NotNull h.d dVar) {
                    return dVar.q().getValue();
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "key", "a", "(Ljava/lang/String;)Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
            static final class k extends t implements Function1<String, String> {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ c f35366a;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                k(c cVar) {
                    super(1);
                    this.f35366a = cVar;
                }

                @NotNull
                /* renamed from: a */
                public final String invoke(@NotNull String str) {
                    String str2 = (String) this.f35366a.k().get(str);
                    return str2 == null ? "" : str2;
                }
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(c cVar, m0 m0Var, kotlin.coroutines.d<? super a> dVar) {
                super(1, dVar);
                this.f35351e = cVar;
                this.f35352f = m0Var;
            }

            /* renamed from: a */
            public final Object invoke(kotlin.coroutines.d<? super Unit> dVar) {
                return ((a) create(dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(@NotNull kotlin.coroutines.d<?> dVar) {
                return new a(this.f35351e, this.f35352f, dVar);
            }

            /* JADX WARNING: Removed duplicated region for block: B:100:0x0314  */
            /* JADX WARNING: Removed duplicated region for block: B:60:0x01a6 A[RETURN] */
            /* JADX WARNING: Removed duplicated region for block: B:99:0x0301  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r22) {
                /*
                    r21 = this;
                    r6 = r21
                    java.lang.Object r7 = vk.d.f()
                    int r0 = r6.f35350d
                    r8 = 4
                    r9 = 3
                    r10 = 2
                    r11 = 0
                    r12 = 1
                    r13 = 0
                    if (r0 == 0) goto L_0x0046
                    if (r0 == r12) goto L_0x0040
                    if (r0 == r10) goto L_0x002c
                    if (r0 == r9) goto L_0x0027
                    if (r0 != r8) goto L_0x001f
                    sk.u.b(r22)
                    r0 = r22
                    goto L_0x02fb
                L_0x001f:
                    java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                    java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                    r0.<init>(r1)
                    throw r0
                L_0x0027:
                    sk.u.b(r22)
                    goto L_0x01a7
                L_0x002c:
                    java.lang.Object r0 = r6.f35349c
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c r0 = (com.sumsub.sns.presentation.screen.preview.applicantdata.c) r0
                    java.lang.Object r1 = r6.f35348b
                    java.util.List r1 = (java.util.List) r1
                    java.lang.Object r2 = r6.f35347a
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c r2 = (com.sumsub.sns.presentation.screen.preview.applicantdata.c) r2
                    sk.u.b(r22)
                    r3 = r1
                    r1 = r22
                    goto L_0x0193
                L_0x0040:
                    sk.u.b(r22)
                    r0 = r22
                    goto L_0x005e
                L_0x0046:
                    sk.u.b(r22)
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c r0 = r6.f35351e
                    com.sumsub.sns.core.data.source.dynamic.b r0 = r0.d()
                    r6.f35350d = r12
                    r1 = 0
                    r2 = 0
                    r4 = 3
                    r5 = 0
                    r3 = r21
                    java.lang.Object r0 = ih.a.c(r0, r1, r2, r3, r4, r5)
                    if (r0 != r7) goto L_0x005e
                    return r7
                L_0x005e:
                    com.sumsub.sns.core.data.source.dynamic.d r0 = (com.sumsub.sns.core.data.source.dynamic.d) r0
                    java.lang.Object r0 = r0.d()
                    com.sumsub.sns.core.data.model.g r0 = (com.sumsub.sns.core.data.model.g) r0
                    if (r0 != 0) goto L_0x0079
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c r0 = r6.f35351e
                    java.lang.Exception r1 = new java.lang.Exception
                    java.lang.String r2 = "No applicant"
                    r1.<init>(r2)
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c$c r2 = com.sumsub.sns.presentation.screen.preview.applicantdata.c.C0608c.f35321a
                    r0.a((java.lang.Throwable) r1, (java.lang.Object) r2)
                    kotlin.Unit r0 = kotlin.Unit.f39065a
                    return r0
                L_0x0079:
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c r1 = r6.f35351e
                    com.sumsub.sns.core.data.model.Document r1 = r1.e()
                    com.sumsub.sns.core.data.model.DocumentType r1 = r1.getType()
                    com.sumsub.sns.core.data.model.g$c$a r1 = com.sumsub.sns.presentation.screen.preview.applicantdata.e.b(r0, r1)
                    if (r1 != 0) goto L_0x008c
                    kotlin.Unit r0 = kotlin.Unit.f39065a
                    return r0
                L_0x008c:
                    java.util.List r2 = r1.l()
                    if (r2 != 0) goto L_0x0096
                    java.util.List r2 = kotlin.collections.r.j()
                L_0x0096:
                    java.util.List r1 = r1.k()
                    if (r1 != 0) goto L_0x00a0
                    java.util.List r1 = kotlin.collections.r.j()
                L_0x00a0:
                    java.util.ArrayList r3 = new java.util.ArrayList
                    r3.<init>()
                    r3.addAll(r2)
                    r3.addAll(r1)
                    java.util.List r3 = okhttp3.internal.Util.toImmutableList(r3)
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c$j$a$k r4 = new com.sumsub.sns.presentation.screen.preview.applicantdata.c$j$a$k
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c r5 = r6.f35351e
                    r4.<init>(r5)
                    java.util.Iterator r5 = r3.iterator()
                L_0x00ba:
                    boolean r14 = r5.hasNext()
                    if (r14 == 0) goto L_0x00dd
                    java.lang.Object r14 = r5.next()
                    r15 = r14
                    com.sumsub.sns.core.data.model.h r15 = (com.sumsub.sns.core.data.model.h) r15
                    boolean r8 = r15 instanceof com.sumsub.sns.core.data.model.h.d
                    if (r8 == 0) goto L_0x00d7
                    com.sumsub.sns.core.data.model.h$d r15 = (com.sumsub.sns.core.data.model.h.d) r15
                    com.sumsub.sns.core.data.model.FieldName r8 = r15.q()
                    com.sumsub.sns.core.data.model.FieldName r15 = com.sumsub.sns.core.data.model.FieldName.phone
                    if (r8 != r15) goto L_0x00d7
                    r8 = 1
                    goto L_0x00d8
                L_0x00d7:
                    r8 = 0
                L_0x00d8:
                    if (r8 == 0) goto L_0x00db
                    goto L_0x00de
                L_0x00db:
                    r8 = 4
                    goto L_0x00ba
                L_0x00dd:
                    r14 = r13
                L_0x00de:
                    com.sumsub.sns.core.data.model.h r14 = (com.sumsub.sns.core.data.model.h) r14
                    java.lang.String r5 = ""
                    if (r14 == 0) goto L_0x0102
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c r8 = r6.f35351e
                    java.util.Map r8 = r8.k()
                    java.lang.String r14 = r14.b()
                    java.lang.Object r8 = r8.get(r14)
                    java.lang.String r8 = (java.lang.String) r8
                    if (r8 != 0) goto L_0x00f7
                    r8 = r5
                L_0x00f7:
                    boolean r8 = com.sumsub.sns.core.widget.autocompletePhone.util.ExtensionsKt.isPhoneDigitCountValid(r8)
                    java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.b.a(r8)
                    r19 = r8
                    goto L_0x0104
                L_0x0102:
                    r19 = r13
                L_0x0104:
                    kotlin.sequences.Sequence r14 = kotlin.collections.z.V(r3)
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c r3 = r6.f35351e
                    com.sumsub.sns.core.data.source.dynamic.b$c r15 = r3.getStrings()
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c r3 = r6.f35351e
                    com.sumsub.sns.core.common.w0 r16 = r3.f35310n
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c r3 = r6.f35351e
                    com.sumsub.sns.domain.c r17 = r3.f35311o
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c r3 = r6.f35351e
                    boolean r18 = r3.f35312p
                    r20 = r4
                    java.util.List r3 = com.sumsub.sns.presentation.utils.c.a(r14, r15, r16, r17, r18, r19, r20)
                    if (r3 == 0) goto L_0x01aa
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c r0 = r6.f35351e
                    com.sumsub.log.a r14 = com.sumsub.log.a.f32454a
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    r1.<init>()
                    java.lang.String r2 = "submitApplicantData: errors="
                    r1.append(r2)
                    int r2 = r3.size()
                    r1.append(r2)
                    java.lang.String r16 = r1.toString()
                    r17 = 0
                    r18 = 4
                    r19 = 0
                    java.lang.String r15 = "AppData"
                    wg.a.d(r14, r15, r16, r17, r18, r19)
                    java.util.Iterator r1 = r3.iterator()
                L_0x0150:
                    boolean r2 = r1.hasNext()
                    if (r2 == 0) goto L_0x0183
                    java.lang.Object r2 = r1.next()
                    com.sumsub.sns.domain.b r2 = (com.sumsub.sns.domain.b) r2
                    com.sumsub.log.a r14 = com.sumsub.log.a.f32454a
                    java.lang.StringBuilder r4 = new java.lang.StringBuilder
                    r4.<init>()
                    java.lang.String r5 = "submitApplicantData: invalid field value="
                    r4.append(r5)
                    com.sumsub.sns.core.data.model.h r2 = r2.c()
                    java.lang.String r2 = r2.b()
                    r4.append(r2)
                    java.lang.String r16 = r4.toString()
                    r17 = 0
                    r18 = 4
                    r19 = 0
                    java.lang.String r15 = "AppData"
                    wg.a.d(r14, r15, r16, r17, r18, r19)
                    goto L_0x0150
                L_0x0183:
                    r6.f35347a = r0
                    r6.f35348b = r3
                    r6.f35349c = r0
                    r6.f35350d = r10
                    java.lang.Object r1 = r0.a((kotlin.coroutines.d<? super com.sumsub.sns.presentation.screen.preview.applicantdata.c.b>) r6)
                    if (r1 != r7) goto L_0x0192
                    return r7
                L_0x0192:
                    r2 = r0
                L_0x0193:
                    com.sumsub.sns.core.presentation.base.SNSViewModel$SNSViewModelEvent r1 = (com.sumsub.sns.core.presentation.base.SNSViewModel.SNSViewModelEvent) r1
                    r0.fireEvent(r1)
                    r6.f35347a = r13
                    r6.f35348b = r13
                    r6.f35349c = r13
                    r6.f35350d = r9
                    java.lang.Object r0 = r2.a((java.util.List<com.sumsub.sns.domain.b>) r3, (kotlin.coroutines.d<? super kotlin.Unit>) r6)
                    if (r0 != r7) goto L_0x01a7
                    return r7
                L_0x01a7:
                    kotlin.Unit r0 = kotlin.Unit.f39065a
                    return r0
                L_0x01aa:
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c r3 = r6.f35351e
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c$j$a$a r4 = new com.sumsub.sns.presentation.screen.preview.applicantdata.c$j$a$a
                    r4.<init>(r13)
                    com.sumsub.sns.core.presentation.base.SNSViewModel.updateState$default(r3, r11, r4, r12, r13)
                    java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
                    r3.<init>()
                    kotlin.sequences.Sequence r4 = kotlin.collections.z.V(r2)
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c$j$a$b r8 = new com.sumsub.sns.presentation.screen.preview.applicantdata.c$j$a$b
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c r9 = r6.f35351e
                    r8.<init>(r9)
                    kotlin.sequences.Sequence r4 = kotlin.sequences.q.r(r4, r8)
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c$j$a$c r8 = new com.sumsub.sns.presentation.screen.preview.applicantdata.c$j$a$c
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c r9 = r6.f35351e
                    r8.<init>(r9)
                    kotlin.sequences.Sequence r4 = kotlin.sequences.q.B(r4, r8)
                    java.util.Map unused = kotlin.collections.n0.w(r4, r3)
                    java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
                    r4.<init>()
                    kotlin.sequences.Sequence r8 = kotlin.collections.z.V(r2)
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c$j$a$d r9 = new com.sumsub.sns.presentation.screen.preview.applicantdata.c$j$a$d
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c r10 = r6.f35351e
                    r9.<init>(r10)
                    kotlin.sequences.Sequence r8 = kotlin.sequences.q.r(r8, r9)
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c$j$a$e r9 = new com.sumsub.sns.presentation.screen.preview.applicantdata.c$j$a$e
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c r10 = r6.f35351e
                    r9.<init>(r10)
                    kotlin.sequences.Sequence r8 = kotlin.sequences.q.B(r8, r9)
                    java.util.Map unused = kotlin.collections.n0.w(r8, r4)
                    kotlin.sequences.Sequence r8 = kotlin.collections.z.V(r2)
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c$j$a$i r9 = new com.sumsub.sns.presentation.screen.preview.applicantdata.c$j$a$i
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c r10 = r6.f35351e
                    r9.<init>(r10, r0)
                    kotlin.sequences.Sequence r8 = kotlin.sequences.q.r(r8, r9)
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c$j$a$j r9 = com.sumsub.sns.presentation.screen.preview.applicantdata.c.j.a.C0611j.f35365a
                    kotlin.sequences.Sequence r8 = kotlin.sequences.q.B(r8, r9)
                    java.util.List r8 = kotlin.sequences.q.I(r8)
                    boolean r9 = r8.isEmpty()
                    r9 = r9 ^ r12
                    if (r9 == 0) goto L_0x0219
                    goto L_0x021a
                L_0x0219:
                    r8 = r13
                L_0x021a:
                    kotlin.sequences.Sequence r9 = kotlin.collections.z.V(r2)
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c$j$a$g r10 = new com.sumsub.sns.presentation.screen.preview.applicantdata.c$j$a$g
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c r14 = r6.f35351e
                    r10.<init>(r14, r0)
                    kotlin.sequences.Sequence r0 = kotlin.sequences.q.r(r9, r10)
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c$j$a$h r9 = com.sumsub.sns.presentation.screen.preview.applicantdata.c.j.a.h.f35362a
                    kotlin.sequences.Sequence r0 = kotlin.sequences.q.B(r0, r9)
                    java.util.List r0 = kotlin.sequences.q.I(r0)
                    boolean r9 = r0.isEmpty()
                    r9 = r9 ^ r12
                    if (r9 == 0) goto L_0x023b
                    goto L_0x023c
                L_0x023b:
                    r0 = r13
                L_0x023c:
                    boolean r9 = r4.isEmpty()
                    r9 = r9 ^ r12
                    if (r9 == 0) goto L_0x0291
                    java.util.Iterator r2 = r2.iterator()
                L_0x0247:
                    boolean r9 = r2.hasNext()
                    if (r9 == 0) goto L_0x0262
                    java.lang.Object r9 = r2.next()
                    r10 = r9
                    com.sumsub.sns.core.data.model.h$d r10 = (com.sumsub.sns.core.data.model.h.d) r10
                    com.sumsub.sns.core.data.model.FieldName r10 = r10.q()
                    com.sumsub.sns.core.data.model.FieldName r14 = com.sumsub.sns.core.data.model.FieldName.country
                    if (r10 != r14) goto L_0x025e
                    r10 = 1
                    goto L_0x025f
                L_0x025e:
                    r10 = 0
                L_0x025f:
                    if (r10 == 0) goto L_0x0247
                    goto L_0x0263
                L_0x0262:
                    r9 = r13
                L_0x0263:
                    com.sumsub.sns.core.data.model.h$d r9 = (com.sumsub.sns.core.data.model.h.d) r9
                    if (r9 == 0) goto L_0x0288
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c r2 = r6.f35351e
                    com.sumsub.sns.core.data.model.FieldName r10 = com.sumsub.sns.core.data.model.FieldName.country
                    java.lang.String r10 = r10.getValue()
                    java.util.Map r2 = r2.k()
                    com.sumsub.sns.core.data.model.FieldName r9 = r9.q()
                    java.lang.String r9 = r9.getValue()
                    java.lang.Object r2 = r2.get(r9)
                    java.lang.String r2 = (java.lang.String) r2
                    if (r2 != 0) goto L_0x0284
                    goto L_0x0285
                L_0x0284:
                    r5 = r2
                L_0x0285:
                    r4.put(r10, r5)
                L_0x0288:
                    java.util.List r2 = kotlin.collections.q.e(r4)
                    java.lang.String r4 = "addresses"
                    r3.put(r4, r2)
                L_0x0291:
                    kotlin.sequences.Sequence r1 = kotlin.collections.z.V(r1)
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c$j$a$f r2 = new com.sumsub.sns.presentation.screen.preview.applicantdata.c$j$a$f
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c r4 = r6.f35351e
                    r2.<init>(r4)
                    kotlin.sequences.Sequence r1 = kotlin.sequences.q.B(r1, r2)
                    java.util.List r1 = kotlin.sequences.q.I(r1)
                    java.util.ArrayList r2 = new java.util.ArrayList
                    r2.<init>()
                    java.util.Set r4 = r3.keySet()
                    r2.addAll(r4)
                    java.util.ArrayList r4 = new java.util.ArrayList
                    r5 = 10
                    int r5 = kotlin.collections.s.u(r1, r5)
                    r4.<init>(r5)
                    java.util.Iterator r5 = r1.iterator()
                L_0x02bf:
                    boolean r9 = r5.hasNext()
                    if (r9 == 0) goto L_0x02d3
                    java.lang.Object r9 = r5.next()
                    com.sumsub.sns.core.data.model.remote.e r9 = (com.sumsub.sns.core.data.model.remote.e) r9
                    java.lang.String r9 = r9.c()
                    r4.add(r9)
                    goto L_0x02bf
                L_0x02d3:
                    r2.addAll(r4)
                    com.sumsub.sns.core.common.b0 r4 = com.sumsub.sns.core.common.b0.f33428a
                    com.sumsub.sns.core.data.listener.SNSEventHandler r4 = r4.getEventHandler()
                    if (r4 == 0) goto L_0x02e6
                    com.sumsub.sns.core.data.listener.SNSEvent$ApplicantDataUpdated r5 = new com.sumsub.sns.core.data.listener.SNSEvent$ApplicantDataUpdated
                    r5.<init>(r2)
                    r4.onEvent(r5)
                L_0x02e6:
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c r2 = r6.f35351e
                    com.sumsub.sns.domain.k r2 = r2.f35309m
                    com.sumsub.sns.domain.k$a r4 = new com.sumsub.sns.domain.k$a
                    r4.<init>(r3, r8, r1, r0)
                    r0 = 4
                    r6.f35350d = r0
                    java.lang.Object r0 = r2.a(r4, r6)
                    if (r0 != r7) goto L_0x02fb
                    return r7
                L_0x02fb:
                    com.sumsub.sns.core.domain.model.a r0 = (com.sumsub.sns.core.domain.model.a) r0
                    boolean r1 = r0 instanceof com.sumsub.sns.core.domain.model.a.b
                    if (r1 == 0) goto L_0x0314
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c r14 = r6.f35351e
                    com.sumsub.sns.core.common.o$b r15 = new com.sumsub.sns.core.common.o$b
                    r15.<init>(r11, r12, r13)
                    r16 = 0
                    r17 = 0
                    r18 = 6
                    r19 = 0
                    com.sumsub.sns.core.presentation.base.SNSViewModel.finish$default(r14, r15, r16, r17, r18, r19)
                    goto L_0x0327
                L_0x0314:
                    boolean r1 = r0 instanceof com.sumsub.sns.core.domain.model.a.C0581a
                    if (r1 == 0) goto L_0x0327
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c r1 = r6.f35351e
                    com.sumsub.sns.core.domain.model.a$a r0 = (com.sumsub.sns.core.domain.model.a.C0581a) r0
                    java.lang.Object r0 = r0.d()
                    java.lang.Throwable r0 = (java.lang.Throwable) r0
                    com.sumsub.sns.presentation.screen.preview.applicantdata.c$c r2 = com.sumsub.sns.presentation.screen.preview.applicantdata.c.C0608c.f35321a
                    r1.throwError(r0, r2)
                L_0x0327:
                    kotlin.Unit r0 = kotlin.Unit.f39065a
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.applicantdata.c.j.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(c cVar, kotlin.coroutines.d<? super j> dVar) {
            super(2, dVar);
            this.f35346c = cVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((j) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            j jVar = new j(this.f35346c, dVar);
            jVar.f35345b = obj;
            return jVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f35344a;
            if (i10 == 0) {
                u.b(obj);
                c cVar = this.f35346c;
                a aVar = new a(cVar, (m0) this.f35345b, (kotlin.coroutines.d<? super a>) null);
                this.f35344a = 1;
                if (cVar.a((Function1<? super kotlin.coroutines.d<? super Unit>, ? extends Object>) aVar, (kotlin.coroutines.d<? super Unit>) this) == f10) {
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

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.applicantdata.SNSApplicantDataDocumentViewModel", f = "SNSApplicantDataDocumentViewModel.kt", l = {281, 287, 294, 296}, m = "reloadFields")
    static final class k extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f35367a;

        /* renamed from: b  reason: collision with root package name */
        Object f35368b;

        /* renamed from: c  reason: collision with root package name */
        Object f35369c;

        /* renamed from: d  reason: collision with root package name */
        Object f35370d;

        /* renamed from: e  reason: collision with root package name */
        Object f35371e;

        /* renamed from: f  reason: collision with root package name */
        Object f35372f;

        /* renamed from: g  reason: collision with root package name */
        Object f35373g;

        /* renamed from: h  reason: collision with root package name */
        Object f35374h;

        /* renamed from: i  reason: collision with root package name */
        Object f35375i;

        /* renamed from: j  reason: collision with root package name */
        Object f35376j;

        /* renamed from: k  reason: collision with root package name */
        /* synthetic */ Object f35377k;

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ c f35378l;

        /* renamed from: m  reason: collision with root package name */
        int f35379m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        k(c cVar, kotlin.coroutines.d<? super k> dVar) {
            super(dVar);
            this.f35378l = cVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f35377k = obj;
            this.f35379m |= Integer.MIN_VALUE;
            return this.f35378l.a((List<com.sumsub.sns.domain.b>) null, (kotlin.coroutines.d<? super Unit>) this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/applicantdata/c$d;", "state", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.applicantdata.SNSApplicantDataDocumentViewModel$reloadFields$4", f = "SNSApplicantDataDocumentViewModel.kt", l = {}, m = "invokeSuspend")
    static final class l extends kotlin.coroutines.jvm.internal.l implements Function2<d, kotlin.coroutines.d<? super d>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35380a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f35381b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c f35382c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ List<FormItem> f35383d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        l(c cVar, List<FormItem> list, kotlin.coroutines.d<? super l> dVar) {
            super(2, dVar);
            this.f35382c = cVar;
            this.f35383d = list;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull d dVar, kotlin.coroutines.d<? super d> dVar2) {
            return ((l) create(dVar, dVar2)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            l lVar = new l(this.f35382c, this.f35383d, dVar);
            lVar.f35381b = obj;
            return lVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            com.sumsub.sns.domain.c cVar;
            Object unused = d.f();
            if (this.f35380a == 0) {
                u.b(obj);
                d dVar = (d) this.f35381b;
                com.sumsub.sns.domain.c f10 = this.f35382c.f35311o;
                if (f10 == null) {
                    cVar = new com.sumsub.sns.domain.c((com.sumsub.sns.core.data.model.g) null, (com.sumsub.sns.core.data.model.e) null, (Map) null, (Map) null, (Map) null, 31, (DefaultConstructorMarker) null);
                } else {
                    cVar = f10;
                }
                return d.a(dVar, cVar, (List) null, this.f35383d, this.f35382c.c(), (CharSequence) null, (CharSequence) null, (CharSequence) null, false, com.plaid.internal.f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_ACCOUNT_NUMBER_CONFIRMED_VALUE, (Object) null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/sumsub/sns/core/data/model/FieldName;", "fieldname", "", "a", "(Lcom/sumsub/sns/core/data/model/FieldName;)Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
    static final class m extends t implements Function1<FieldName, String> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Map<String, String> f35384a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        m(Map<String, String> map) {
            super(1);
            this.f35384a = map;
        }

        /* renamed from: a */
        public final String invoke(@NotNull FieldName fieldName) {
            return this.f35384a.get(fieldName.getValue());
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/applicantdata/c$d;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.applicantdata.SNSApplicantDataDocumentViewModel$showContent$1", f = "SNSApplicantDataDocumentViewModel.kt", l = {}, m = "invokeSuspend")
    static final class n extends kotlin.coroutines.jvm.internal.l implements Function2<d, kotlin.coroutines.d<? super d>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35385a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f35386b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f35387c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        n(boolean z10, kotlin.coroutines.d<? super n> dVar) {
            super(2, dVar);
            this.f35387c = z10;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull d dVar, kotlin.coroutines.d<? super d> dVar2) {
            return ((n) create(dVar, dVar2)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            n nVar = new n(this.f35387c, dVar);
            nVar.f35386b = obj;
            return nVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f35385a == 0) {
                u.b(obj);
                return d.a((d) this.f35386b, (com.sumsub.sns.domain.c) null, (List) null, (List) null, (String) null, (CharSequence) null, (CharSequence) null, (CharSequence) null, this.f35387c, 127, (Object) null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public c(@NotNull Document document, @NotNull androidx.lifecycle.n0 n0Var, @NotNull com.sumsub.sns.core.data.source.common.a aVar, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar, @NotNull com.sumsub.sns.domain.k kVar, @NotNull com.sumsub.sns.core.domain.a aVar2, @NotNull w0 w0Var) {
        super(document, n0Var, aVar, bVar, aVar2);
        this.f35309m = kVar;
        this.f35310n = w0Var;
        this.f35314r = new com.sumsub.sns.core.presentation.screen.base.a(n0Var, "KEY_FIELD_CACHE", n0.i());
        com.sumsub.sns.core.common.x.b(getViewState(), v0.a(this), new a(this, (kotlin.coroutines.d<? super a>) null));
        this.f35315s = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
    }

    /* access modifiers changed from: private */
    public final void l() {
        com.sumsub.sns.core.data.model.g g10;
        com.sumsub.sns.domain.c cVar = this.f35311o;
        if (cVar != null && (g10 = cVar.g()) != null) {
            g.c.a j10 = j();
            if (j10 == null) {
                SNSViewModel.finish$default(this, new o.b(false, 1, (DefaultConstructorMarker) null), (Object) null, (Long) null, 6, (Object) null);
                return;
            }
            List<h.d> l10 = j10.l();
            if (l10 != null) {
                Map z10 = n0.z(k());
                for (h.d next : l10) {
                    String a10 = a(g10, next);
                    if (a10 != null) {
                        z10.put(next.b(), a10);
                    }
                }
                c((Map<String, String>) z10);
            }
        }
    }

    @NotNull
    public l0<HostViewModel.FormViewState> getFormViewState() {
        return this.f35313q;
    }

    public final void m() {
        wg.a.d(com.sumsub.log.a.f32454a, "AppData", "submitApplicantData", (Throwable) null, 4, (Object) null);
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new j(this, (kotlin.coroutines.d<? super j>) null), 3, (Object) null);
    }

    public /* synthetic */ void onDeleteFiles(FormItem formItem, List list) {
        ph.c.a(this, formItem, list);
    }

    public void onFieldValueChanged(@NotNull FormItem formItem, String str) {
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        wg.a.d(aVar, "AppData", "onFieldValueChanged: " + formItem.toShortString() + " -> " + str, (Throwable) null, 4, (Object) null);
        Map<String, String> k10 = k();
        String p10 = formItem.getItem().p();
        if (p10 == null) {
            p10 = "";
        }
        c(com.sumsub.sns.core.common.h.a(k10, p10, str));
        int i10 = e.f35330a[FieldName.Companion.a(formItem.getItem().p()).ordinal()];
        boolean z10 = true;
        if (i10 == 1) {
            c(com.sumsub.sns.core.common.h.a(k(), FieldName.stateOfBirth.getValue(), null));
        } else if (i10 == 2) {
            c(com.sumsub.sns.core.common.h.a(k(), FieldName.state.getValue(), null));
        } else if (i10 != 3) {
            z10 = false;
        } else {
            c(com.sumsub.sns.core.common.h.a(k(), FieldName.tin.getValue(), null));
        }
        if (z10) {
            y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new h(this, (kotlin.coroutines.d<? super h>) null), 3, (Object) null);
        }
    }

    public /* synthetic */ void onFieldValuesChanged(FormItem formItem, List list) {
        ph.c.b(this, formItem, list);
    }

    public void onHandleError(@NotNull com.sumsub.sns.core.data.model.n nVar) {
        if (!(nVar instanceof n.c) || !(nVar.b() instanceof C0608c)) {
            super.onHandleError(nVar);
        } else {
            m();
        }
    }

    public /* synthetic */ void onPickedFiles(Context context, FieldId fieldId, List list) {
        ph.c.c(this, context, fieldId, list);
    }

    /* access modifiers changed from: protected */
    public void onPrepared() {
        SNSViewModel.updateState$default(this, false, new i(this, (kotlin.coroutines.d<? super i>) null), 1, (Object) null);
        onLoad();
    }

    private final void c(Map<String, String> map) {
        this.f35314r.a(this, f35308t[0], map);
    }

    private final g.c.a j() {
        com.sumsub.sns.core.data.model.g g10;
        com.sumsub.sns.domain.c cVar = this.f35311o;
        if (cVar == null || (g10 = cVar.g()) == null) {
            return null;
        }
        return e.b(g10, e().getType());
    }

    /* access modifiers changed from: private */
    public final Map<String, String> k() {
        return (Map) this.f35314r.a(this, f35308t[0]);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: i */
    public d getDefaultState() {
        return new d((com.sumsub.sns.domain.c) null, (List) null, (List) null, (String) null, (CharSequence) null, (CharSequence) null, (CharSequence) null, false, 255, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0034 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(com.sumsub.sns.core.data.model.h r4, com.sumsub.sns.core.data.model.g r5, java.lang.String r6) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof com.sumsub.sns.core.data.model.h.d
            if (r0 == 0) goto L_0x0007
            com.sumsub.sns.core.data.model.h$d r4 = (com.sumsub.sns.core.data.model.h.d) r4
            goto L_0x0008
        L_0x0007:
            r4 = 0
        L_0x0008:
            r0 = 0
            if (r4 != 0) goto L_0x000c
            return r0
        L_0x000c:
            boolean r1 = r4.z()
            r2 = 1
            if (r1 == 0) goto L_0x0035
            int r6 = r6.length()
            if (r6 != 0) goto L_0x001b
            r6 = 1
            goto L_0x001c
        L_0x001b:
            r6 = 0
        L_0x001c:
            if (r6 == 0) goto L_0x0035
            java.lang.String r4 = r3.a((com.sumsub.sns.core.data.model.g) r5, (com.sumsub.sns.core.data.model.h.d) r4)
            if (r4 == 0) goto L_0x0031
            int r4 = r4.length()
            if (r4 <= 0) goto L_0x002c
            r4 = 1
            goto L_0x002d
        L_0x002c:
            r4 = 0
        L_0x002d:
            if (r4 != r2) goto L_0x0031
            r4 = 1
            goto L_0x0032
        L_0x0031:
            r4 = 0
        L_0x0032:
            if (r4 == 0) goto L_0x0035
            r0 = 1
        L_0x0035:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.applicantdata.c.b(com.sumsub.sns.core.data.model.h, com.sumsub.sns.core.data.model.g, java.lang.String):boolean");
    }

    private final String c(String str) {
        try {
            Date parse = this.f35315s.parse(str);
            if (parse != null) {
                return DateFormat.getDateInstance().format(parse);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u001e\b\b\u0018\u00002\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b1\u00102Jm\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000fHÆ\u0001J\t\u0010\u0012\u001a\u00020\tHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0013HÖ\u0001J\u0013\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b*\u0010(R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010(R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00063"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/applicantdata/c$d;", "Lcom/sumsub/sns/presentation/screen/preview/b$d;", "Lcom/sumsub/sns/domain/c;", "resources", "", "Lcom/sumsub/sns/domain/b;", "errors", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "formItems", "", "currentCountry", "", "title", "subtitle", "buttonContinue", "", "showContent", "a", "toString", "", "hashCode", "", "other", "equals", "Lcom/sumsub/sns/domain/c;", "m", "()Lcom/sumsub/sns/domain/c;", "b", "Ljava/util/List;", "k", "()Ljava/util/List;", "c", "l", "d", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "e", "Ljava/lang/CharSequence;", "p", "()Ljava/lang/CharSequence;", "f", "o", "g", "i", "h", "Z", "n", "()Z", "<init>", "(Lcom/sumsub/sns/domain/c;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class d extends b.d {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final com.sumsub.sns.domain.c f35322a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final List<com.sumsub.sns.domain.b> f35323b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final List<FormItem> f35324c;

        /* renamed from: d  reason: collision with root package name */
        private final String f35325d;

        /* renamed from: e  reason: collision with root package name */
        private final CharSequence f35326e;

        /* renamed from: f  reason: collision with root package name */
        private final CharSequence f35327f;

        /* renamed from: g  reason: collision with root package name */
        private final CharSequence f35328g;

        /* renamed from: h  reason: collision with root package name */
        private final boolean f35329h;

        public d() {
            this((com.sumsub.sns.domain.c) null, (List) null, (List) null, (String) null, (CharSequence) null, (CharSequence) null, (CharSequence) null, false, 255, (DefaultConstructorMarker) null);
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ d(com.sumsub.sns.domain.c r11, java.util.List r12, java.util.List r13, java.lang.String r14, java.lang.CharSequence r15, java.lang.CharSequence r16, java.lang.CharSequence r17, boolean r18, int r19, kotlin.jvm.internal.DefaultConstructorMarker r20) {
            /*
                r10 = this;
                r0 = r19
                r1 = r0 & 1
                if (r1 == 0) goto L_0x0015
                com.sumsub.sns.domain.c r1 = new com.sumsub.sns.domain.c
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r7 = 0
                r8 = 31
                r9 = 0
                r2 = r1
                r2.<init>(r3, r4, r5, r6, r7, r8, r9)
                goto L_0x0016
            L_0x0015:
                r1 = r11
            L_0x0016:
                r2 = r0 & 2
                if (r2 == 0) goto L_0x001f
                java.util.List r2 = kotlin.collections.r.j()
                goto L_0x0020
            L_0x001f:
                r2 = r12
            L_0x0020:
                r3 = r0 & 4
                if (r3 == 0) goto L_0x0029
                java.util.List r3 = kotlin.collections.r.j()
                goto L_0x002a
            L_0x0029:
                r3 = r13
            L_0x002a:
                r4 = r0 & 8
                r5 = 0
                if (r4 == 0) goto L_0x0031
                r4 = r5
                goto L_0x0032
            L_0x0031:
                r4 = r14
            L_0x0032:
                r6 = r0 & 16
                if (r6 == 0) goto L_0x0038
                r6 = r5
                goto L_0x0039
            L_0x0038:
                r6 = r15
            L_0x0039:
                r7 = r0 & 32
                if (r7 == 0) goto L_0x003f
                r7 = r5
                goto L_0x0041
            L_0x003f:
                r7 = r16
            L_0x0041:
                r8 = r0 & 64
                if (r8 == 0) goto L_0x0046
                goto L_0x0048
            L_0x0046:
                r5 = r17
            L_0x0048:
                r0 = r0 & 128(0x80, float:1.794E-43)
                if (r0 == 0) goto L_0x004e
                r0 = 0
                goto L_0x0050
            L_0x004e:
                r0 = r18
            L_0x0050:
                r11 = r10
                r12 = r1
                r13 = r2
                r14 = r3
                r15 = r4
                r16 = r6
                r17 = r7
                r18 = r5
                r19 = r0
                r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.applicantdata.c.d.<init>(com.sumsub.sns.domain.c, java.util.List, java.util.List, java.lang.String, java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }

        public static /* synthetic */ d a(d dVar, com.sumsub.sns.domain.c cVar, List list, List list2, String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, boolean z10, int i10, Object obj) {
            d dVar2 = dVar;
            int i11 = i10;
            return dVar.a((i11 & 1) != 0 ? dVar2.f35322a : cVar, (i11 & 2) != 0 ? dVar2.f35323b : list, (i11 & 4) != 0 ? dVar2.f35324c : list2, (i11 & 8) != 0 ? dVar2.f35325d : str, (i11 & 16) != 0 ? dVar2.f35326e : charSequence, (i11 & 32) != 0 ? dVar2.f35327f : charSequence2, (i11 & 64) != 0 ? dVar2.f35328g : charSequence3, (i11 & 128) != 0 ? dVar2.f35329h : z10);
        }

        @NotNull
        public final d a(@NotNull com.sumsub.sns.domain.c cVar, @NotNull List<com.sumsub.sns.domain.b> list, @NotNull List<? extends FormItem> list2, String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, boolean z10) {
            return new d(cVar, list, list2, str, charSequence, charSequence2, charSequence3, z10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.a(this.f35322a, dVar.f35322a) && Intrinsics.a(this.f35323b, dVar.f35323b) && Intrinsics.a(this.f35324c, dVar.f35324c) && Intrinsics.a(this.f35325d, dVar.f35325d) && Intrinsics.a(this.f35326e, dVar.f35326e) && Intrinsics.a(this.f35327f, dVar.f35327f) && Intrinsics.a(this.f35328g, dVar.f35328g) && this.f35329h == dVar.f35329h;
        }

        public int hashCode() {
            int hashCode = ((((this.f35322a.hashCode() * 31) + this.f35323b.hashCode()) * 31) + this.f35324c.hashCode()) * 31;
            String str = this.f35325d;
            int i10 = 0;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            CharSequence charSequence = this.f35326e;
            int hashCode3 = (hashCode2 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
            CharSequence charSequence2 = this.f35327f;
            int hashCode4 = (hashCode3 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
            CharSequence charSequence3 = this.f35328g;
            if (charSequence3 != null) {
                i10 = charSequence3.hashCode();
            }
            int i11 = (hashCode4 + i10) * 31;
            boolean z10 = this.f35329h;
            if (z10) {
                z10 = true;
            }
            return i11 + (z10 ? 1 : 0);
        }

        public final CharSequence i() {
            return this.f35328g;
        }

        @NotNull
        public final List<FormItem> l() {
            return this.f35324c;
        }

        @NotNull
        public final com.sumsub.sns.domain.c m() {
            return this.f35322a;
        }

        public final boolean n() {
            return this.f35329h;
        }

        public final CharSequence o() {
            return this.f35327f;
        }

        public final CharSequence p() {
            return this.f35326e;
        }

        @NotNull
        public String toString() {
            return "ViewState(resources=" + this.f35322a + ", errors=" + this.f35323b + ", formItems=" + this.f35324c + ", currentCountry=" + this.f35325d + ", title=" + this.f35326e + ", subtitle=" + this.f35327f + ", buttonContinue=" + this.f35328g + ", showContent=" + this.f35329h + ')';
        }

        public d(@NotNull com.sumsub.sns.domain.c cVar, @NotNull List<com.sumsub.sns.domain.b> list, @NotNull List<? extends FormItem> list2, String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, boolean z10) {
            this.f35322a = cVar;
            this.f35323b = list;
            this.f35324c = list2;
            this.f35325d = str;
            this.f35326e = charSequence;
            this.f35327f = charSequence2;
            this.f35328g = charSequence3;
            this.f35329h = z10;
        }
    }

    public void a(boolean z10) {
        SNSViewModel.updateState$default(this, false, new n(z10, (kotlin.coroutines.d<? super n>) null), 1, (Object) null);
    }

    /* access modifiers changed from: protected */
    public Object a(com.sumsub.sns.core.data.model.g gVar, com.sumsub.sns.core.data.model.e eVar, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        Map<String, String> map;
        Map<String, Map<String, String>> map2;
        Map<String, com.sumsub.sns.core.data.model.remote.n> C;
        if (!(eVar == null || (C = eVar.C()) == null)) {
            this.f35310n.a(C);
        }
        if (gVar == null) {
            wg.a.b(com.sumsub.log.a.f32454a.a(LoggerType.KIBANA), com.sumsub.log.c.a(this), "onDataLoaded: applicant null!", (Throwable) null, 4, (Object) null);
            return Unit.f39065a;
        }
        Map<String, String> b10 = b();
        if (b10 == null) {
            b10 = n0.i();
        }
        Map<String, String> map3 = b10;
        if (eVar == null || (map = com.sumsub.sns.core.data.model.f.k(eVar)) == null) {
            map = n0.i();
        }
        Map<String, String> map4 = map;
        if (eVar == null || (map2 = eVar.t()) == null) {
            map2 = n0.i();
        }
        this.f35311o = new com.sumsub.sns.domain.c(gVar, eVar, map4, map3, map2);
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new g(this, (kotlin.coroutines.d<? super g>) null), 3, (Object) null);
        return Unit.f39065a;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x01ed, code lost:
        if (r12 == null) goto L_0x01ef;
     */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x025d  */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x02a8  */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x02f6  */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x0331  */
    /* JADX WARNING: Removed duplicated region for block: B:166:0x0378  */
    /* JADX WARNING: Removed duplicated region for block: B:174:0x0388  */
    /* JADX WARNING: Removed duplicated region for block: B:175:0x038a  */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x038f  */
    /* JADX WARNING: Removed duplicated region for block: B:181:0x03c4 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:182:0x03c5  */
    /* JADX WARNING: Removed duplicated region for block: B:188:0x03fa  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x00f1  */
    /* JADX WARNING: Removed duplicated region for block: B:192:0x043b A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:196:0x0477  */
    /* JADX WARNING: Removed duplicated region for block: B:199:0x047f  */
    /* JADX WARNING: Removed duplicated region for block: B:211:0x04c0  */
    /* JADX WARNING: Removed duplicated region for block: B:228:0x02fd A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0194  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0197  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(java.util.List<com.sumsub.sns.domain.b> r39, kotlin.coroutines.d<? super kotlin.Unit> r40) {
        /*
            r38 = this;
            r6 = r38
            r0 = r40
            boolean r1 = r0 instanceof com.sumsub.sns.presentation.screen.preview.applicantdata.c.k
            if (r1 == 0) goto L_0x0017
            r1 = r0
            com.sumsub.sns.presentation.screen.preview.applicantdata.c$k r1 = (com.sumsub.sns.presentation.screen.preview.applicantdata.c.k) r1
            int r2 = r1.f35379m
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0017
            int r2 = r2 - r3
            r1.f35379m = r2
            goto L_0x001c
        L_0x0017:
            com.sumsub.sns.presentation.screen.preview.applicantdata.c$k r1 = new com.sumsub.sns.presentation.screen.preview.applicantdata.c$k
            r1.<init>(r6, r0)
        L_0x001c:
            java.lang.Object r0 = r1.f35377k
            java.lang.Object r2 = vk.d.f()
            int r3 = r1.f35379m
            r4 = 3
            r5 = 2
            r7 = 4
            r9 = 0
            r10 = 1
            if (r3 == 0) goto L_0x00f1
            if (r3 == r10) goto L_0x00cc
            if (r3 == r5) goto L_0x009a
            if (r3 == r4) goto L_0x006a
            if (r3 != r7) goto L_0x0062
            java.lang.Object r3 = r1.f35376j
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r11 = r1.f35375i
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r12 = r1.f35374h
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r13 = r1.f35373g
            com.sumsub.sns.core.data.model.h$c r13 = (com.sumsub.sns.core.data.model.h.c) r13
            java.lang.Object r14 = r1.f35372f
            java.util.Iterator r14 = (java.util.Iterator) r14
            java.lang.Object r15 = r1.f35371e
            java.util.Map r15 = (java.util.Map) r15
            java.lang.Object r4 = r1.f35370d
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r5 = r1.f35369c
            com.sumsub.sns.core.data.model.g r5 = (com.sumsub.sns.core.data.model.g) r5
            java.lang.Object r7 = r1.f35368b
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r8 = r1.f35367a
            com.sumsub.sns.presentation.screen.preview.applicantdata.c r8 = (com.sumsub.sns.presentation.screen.preview.applicantdata.c) r8
            sk.u.b(r0)
            r9 = 2
            r10 = 4
            goto L_0x043c
        L_0x0062:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x006a:
            java.lang.Object r3 = r1.f35376j
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r1.f35375i
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r1.f35374h
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r7 = r1.f35373g
            com.sumsub.sns.core.data.model.h$c r7 = (com.sumsub.sns.core.data.model.h.c) r7
            java.lang.Object r8 = r1.f35372f
            java.util.Iterator r8 = (java.util.Iterator) r8
            java.lang.Object r11 = r1.f35371e
            java.util.Map r11 = (java.util.Map) r11
            java.lang.Object r12 = r1.f35370d
            java.util.List r12 = (java.util.List) r12
            java.lang.Object r13 = r1.f35369c
            com.sumsub.sns.core.data.model.g r13 = (com.sumsub.sns.core.data.model.g) r13
            java.lang.Object r14 = r1.f35368b
            java.util.List r14 = (java.util.List) r14
            java.lang.Object r15 = r1.f35367a
            com.sumsub.sns.presentation.screen.preview.applicantdata.c r15 = (com.sumsub.sns.presentation.screen.preview.applicantdata.c) r15
            sk.u.b(r0)
            r10 = r0
            r0 = 3
            r9 = 2
            goto L_0x0406
        L_0x009a:
            java.lang.Object r3 = r1.f35375i
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r1.f35374h
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r1.f35373g
            com.sumsub.sns.core.data.model.h$c r5 = (com.sumsub.sns.core.data.model.h.c) r5
            java.lang.Object r7 = r1.f35372f
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r8 = r1.f35371e
            java.util.Map r8 = (java.util.Map) r8
            java.lang.Object r11 = r1.f35370d
            java.util.List r11 = (java.util.List) r11
            java.lang.Object r12 = r1.f35369c
            com.sumsub.sns.core.data.model.g r12 = (com.sumsub.sns.core.data.model.g) r12
            java.lang.Object r13 = r1.f35368b
            java.util.List r13 = (java.util.List) r13
            java.lang.Object r14 = r1.f35367a
            com.sumsub.sns.presentation.screen.preview.applicantdata.c r14 = (com.sumsub.sns.presentation.screen.preview.applicantdata.c) r14
            sk.u.b(r0)
            r15 = r8
            r8 = r14
            r9 = 2
            r14 = r7
            r7 = r13
            r13 = r5
            r5 = r12
            r12 = r4
            r4 = r11
            goto L_0x03d1
        L_0x00cc:
            java.lang.Object r3 = r1.f35374h
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r1.f35373g
            com.sumsub.sns.core.data.model.h$c r4 = (com.sumsub.sns.core.data.model.h.c) r4
            java.lang.Object r5 = r1.f35372f
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r7 = r1.f35371e
            java.util.Map r7 = (java.util.Map) r7
            java.lang.Object r8 = r1.f35370d
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r11 = r1.f35369c
            com.sumsub.sns.core.data.model.g r11 = (com.sumsub.sns.core.data.model.g) r11
            java.lang.Object r12 = r1.f35368b
            java.util.List r12 = (java.util.List) r12
            java.lang.Object r13 = r1.f35367a
            com.sumsub.sns.presentation.screen.preview.applicantdata.c r13 = (com.sumsub.sns.presentation.screen.preview.applicantdata.c) r13
            sk.u.b(r0)
            goto L_0x0373
        L_0x00f1:
            sk.u.b(r0)
            com.sumsub.sns.domain.c r0 = r6.f35311o
            if (r0 == 0) goto L_0x04e4
            com.sumsub.sns.core.data.model.g r0 = r0.g()
            if (r0 != 0) goto L_0x0100
            goto L_0x04e4
        L_0x0100:
            com.sumsub.sns.core.data.model.g$c$a r3 = r38.j()
            if (r3 != 0) goto L_0x0118
            com.sumsub.sns.core.common.o$b r1 = new com.sumsub.sns.core.common.o$b
            r0 = 0
            r1.<init>(r0, r10, r9)
            r2 = 0
            r3 = 0
            r4 = 6
            r5 = 0
            r0 = r38
            com.sumsub.sns.core.presentation.base.SNSViewModel.finish$default(r0, r1, r2, r3, r4, r5)
            kotlin.Unit r0 = kotlin.Unit.f39065a
            return r0
        L_0x0118:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Map r5 = r38.k()
            java.util.Map r5 = kotlin.collections.n0.z(r5)
            com.sumsub.sns.presentation.screen.preview.applicantdata.c$m r7 = new com.sumsub.sns.presentation.screen.preview.applicantdata.c$m
            r7.<init>(r5)
            java.util.List r8 = r3.l()
            if (r8 == 0) goto L_0x0317
            com.sumsub.ff.a r11 = com.sumsub.ff.a.f32415a
            com.sumsub.ff.core.a r11 = r11.c()
            boolean r11 = r11.g()
            if (r11 == 0) goto L_0x0141
            java.util.Map r11 = r38.b()
            goto L_0x0145
        L_0x0141:
            java.util.Map r11 = r38.g()
        L_0x0145:
            java.util.Iterator r12 = r8.iterator()
        L_0x0149:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L_0x0164
            java.lang.Object r13 = r12.next()
            r14 = r13
            com.sumsub.sns.core.data.model.h$d r14 = (com.sumsub.sns.core.data.model.h.d) r14
            com.sumsub.sns.core.data.model.FieldName r14 = r14.q()
            com.sumsub.sns.core.data.model.FieldName r15 = com.sumsub.sns.core.data.model.FieldName.country
            if (r14 != r15) goto L_0x0160
            r14 = 1
            goto L_0x0161
        L_0x0160:
            r14 = 0
        L_0x0161:
            if (r14 == 0) goto L_0x0149
            goto L_0x0165
        L_0x0164:
            r13 = r9
        L_0x0165:
            com.sumsub.sns.core.data.model.h$d r13 = (com.sumsub.sns.core.data.model.h.d) r13
            if (r13 == 0) goto L_0x01a0
            java.lang.String r12 = r38.c()
            if (r12 == 0) goto L_0x01a0
            java.util.Map r14 = r38.k()
            com.sumsub.sns.core.data.model.FieldName r15 = r13.q()
            java.lang.String r15 = r15.getValue()
            java.lang.Object r14 = r14.get(r15)
            if (r14 != 0) goto L_0x0190
            if (r11 == 0) goto L_0x018b
            boolean r14 = r11.containsKey(r12)
            if (r14 != r10) goto L_0x018b
            r14 = 1
            goto L_0x018c
        L_0x018b:
            r14 = 0
        L_0x018c:
            if (r14 == 0) goto L_0x0190
            r14 = 1
            goto L_0x0191
        L_0x0190:
            r14 = 0
        L_0x0191:
            if (r14 == 0) goto L_0x0194
            goto L_0x0195
        L_0x0194:
            r12 = r9
        L_0x0195:
            if (r12 == 0) goto L_0x01a0
            java.lang.String r13 = r13.b()
            r5.put(r13, r12)
            kotlin.Unit r12 = kotlin.Unit.f39065a
        L_0x01a0:
            java.util.Iterator r12 = r8.iterator()
        L_0x01a4:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L_0x01cf
            java.lang.Object r13 = r12.next()
            r14 = r13
            com.sumsub.sns.core.data.model.h$d r14 = (com.sumsub.sns.core.data.model.h.d) r14
            com.sumsub.sns.core.data.model.FieldName r15 = r14.q()
            com.sumsub.sns.core.data.model.FieldName r9 = com.sumsub.sns.core.data.model.FieldName.taxResidenceCountry
            if (r15 != r9) goto L_0x01c9
            com.sumsub.sns.core.data.model.FieldName r9 = r14.q()
            java.lang.String r9 = r9.getValue()
            java.lang.Object r9 = r5.get(r9)
            if (r9 != 0) goto L_0x01c9
            r9 = 1
            goto L_0x01ca
        L_0x01c9:
            r9 = 0
        L_0x01ca:
            if (r9 == 0) goto L_0x01cd
            goto L_0x01d0
        L_0x01cd:
            r9 = 0
            goto L_0x01a4
        L_0x01cf:
            r13 = 0
        L_0x01d0:
            com.sumsub.sns.core.data.model.h$d r13 = (com.sumsub.sns.core.data.model.h.d) r13
            if (r13 == 0) goto L_0x01f4
            java.lang.String r9 = r13.b()
            java.lang.String r12 = r38.c()
            if (r12 == 0) goto L_0x01ef
            if (r11 == 0) goto L_0x01e8
            boolean r11 = r11.containsKey(r12)
            if (r11 != r10) goto L_0x01e8
            r11 = 1
            goto L_0x01e9
        L_0x01e8:
            r11 = 0
        L_0x01e9:
            if (r11 == 0) goto L_0x01ec
            goto L_0x01ed
        L_0x01ec:
            r12 = 0
        L_0x01ed:
            if (r12 != 0) goto L_0x01f1
        L_0x01ef:
            java.lang.String r12 = ""
        L_0x01f1:
            r5.put(r9, r12)
        L_0x01f4:
            java.util.ArrayList r9 = new java.util.ArrayList
            r11 = 10
            int r11 = kotlin.collections.s.u(r8, r11)
            r9.<init>(r11)
            java.util.Iterator r11 = r8.iterator()
        L_0x0203:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L_0x0311
            java.lang.Object r12 = r11.next()
            com.sumsub.sns.core.data.model.h$d r12 = (com.sumsub.sns.core.data.model.h.d) r12
            java.lang.String r17 = r38.c()
            com.sumsub.sns.core.data.model.e r18 = r38.getConfig()
            com.sumsub.sns.domain.c r13 = r6.f35311o
            if (r13 == 0) goto L_0x0305
            com.sumsub.sns.core.data.source.dynamic.b$c r20 = r38.getStrings()
            if (r39 == 0) goto L_0x024c
            java.util.Iterator r14 = r39.iterator()
        L_0x0225:
            boolean r15 = r14.hasNext()
            if (r15 == 0) goto L_0x0240
            java.lang.Object r15 = r14.next()
            r16 = r15
            com.sumsub.sns.domain.b r16 = (com.sumsub.sns.domain.b) r16
            com.sumsub.sns.core.data.model.h r10 = r16.c()
            boolean r10 = kotlin.jvm.internal.Intrinsics.a(r10, r12)
            if (r10 == 0) goto L_0x023e
            goto L_0x0241
        L_0x023e:
            r10 = 1
            goto L_0x0225
        L_0x0240:
            r15 = 0
        L_0x0241:
            com.sumsub.sns.domain.b r15 = (com.sumsub.sns.domain.b) r15
            if (r15 == 0) goto L_0x024c
            java.lang.CharSequence r10 = r15.d()
            r22 = r10
            goto L_0x024e
        L_0x024c:
            r22 = 0
        L_0x024e:
            com.sumsub.sns.core.data.model.FieldName r10 = r12.q()
            int[] r14 = com.sumsub.sns.presentation.screen.preview.applicantdata.c.e.f35330a
            int r10 = r10.ordinal()
            r10 = r14[r10]
            r14 = 4
            if (r10 == r14) goto L_0x02a8
            r14 = 5
            if (r10 == r14) goto L_0x026b
            r10 = 0
            java.lang.Boolean r14 = kotlin.coroutines.jvm.internal.b.a(r10)
            r25 = r0
            r23 = r14
            goto L_0x02e4
        L_0x026b:
            java.util.Iterator r10 = r8.iterator()
        L_0x026f:
            boolean r14 = r10.hasNext()
            if (r14 == 0) goto L_0x028f
            java.lang.Object r14 = r10.next()
            r15 = r14
            com.sumsub.sns.core.data.model.h$d r15 = (com.sumsub.sns.core.data.model.h.d) r15
            com.sumsub.sns.core.data.model.FieldName r15 = r15.q()
            r25 = r0
            com.sumsub.sns.core.data.model.FieldName r0 = com.sumsub.sns.core.data.model.FieldName.country
            if (r15 != r0) goto L_0x0288
            r0 = 1
            goto L_0x0289
        L_0x0288:
            r0 = 0
        L_0x0289:
            if (r0 == 0) goto L_0x028c
            goto L_0x0292
        L_0x028c:
            r0 = r25
            goto L_0x026f
        L_0x028f:
            r25 = r0
            r14 = 0
        L_0x0292:
            com.sumsub.sns.core.data.model.h$d r14 = (com.sumsub.sns.core.data.model.h.d) r14
            if (r14 == 0) goto L_0x02e2
            boolean r0 = r14.A()
            if (r0 == 0) goto L_0x02a2
            boolean r0 = r6.f35312p
            if (r0 == 0) goto L_0x02a2
            r0 = 1
            goto L_0x02a3
        L_0x02a2:
            r0 = 0
        L_0x02a3:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.b.a(r0)
            goto L_0x02df
        L_0x02a8:
            r25 = r0
            java.util.Iterator r0 = r8.iterator()
        L_0x02ae:
            boolean r10 = r0.hasNext()
            if (r10 == 0) goto L_0x02c9
            java.lang.Object r10 = r0.next()
            r14 = r10
            com.sumsub.sns.core.data.model.h$d r14 = (com.sumsub.sns.core.data.model.h.d) r14
            com.sumsub.sns.core.data.model.FieldName r14 = r14.q()
            com.sumsub.sns.core.data.model.FieldName r15 = com.sumsub.sns.core.data.model.FieldName.countryOfBirth
            if (r14 != r15) goto L_0x02c5
            r14 = 1
            goto L_0x02c6
        L_0x02c5:
            r14 = 0
        L_0x02c6:
            if (r14 == 0) goto L_0x02ae
            goto L_0x02ca
        L_0x02c9:
            r10 = 0
        L_0x02ca:
            com.sumsub.sns.core.data.model.h$d r10 = (com.sumsub.sns.core.data.model.h.d) r10
            if (r10 == 0) goto L_0x02e2
            boolean r0 = r10.A()
            if (r0 == 0) goto L_0x02da
            boolean r0 = r6.f35312p
            if (r0 == 0) goto L_0x02da
            r0 = 1
            goto L_0x02db
        L_0x02da:
            r0 = 0
        L_0x02db:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.b.a(r0)
        L_0x02df:
            r23 = r0
            goto L_0x02e4
        L_0x02e2:
            r23 = 0
        L_0x02e4:
            r21 = 0
            r16 = r12
            r19 = r13
            r24 = r7
            com.sumsub.sns.core.presentation.form.model.FormItem r0 = com.sumsub.sns.presentation.utils.b.a(r16, r17, r18, r19, r20, r21, r22, r23, r24)
            java.lang.String r10 = r0.getValue()
            if (r10 == 0) goto L_0x02fd
            java.lang.String r12 = r0.getFormItemId()
            r5.put(r12, r10)
        L_0x02fd:
            r9.add(r0)
            r0 = r25
            r10 = 1
            goto L_0x0203
        L_0x0305:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Required value was null."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0311:
            r25 = r0
            r4.addAll(r9)
            goto L_0x0319
        L_0x0317:
            r25 = r0
        L_0x0319:
            java.util.List r0 = r3.k()
            if (r0 == 0) goto L_0x04d2
            java.util.Iterator r0 = r0.iterator()
            r8 = r4
            r7 = r5
            r13 = r6
            r11 = r25
            r5 = r0
            r0 = r39
        L_0x032b:
            boolean r3 = r5.hasNext()
            if (r3 == 0) goto L_0x04cd
            java.lang.Object r3 = r5.next()
            r4 = r3
            com.sumsub.sns.core.data.model.h$c r4 = (com.sumsub.sns.core.data.model.h.c) r4
            java.lang.String r3 = r4.b()
            kotlin.jvm.internal.s0 r9 = kotlin.jvm.internal.s0.f39155a
            r9 = 1
            java.lang.Object[] r10 = new java.lang.Object[r9]
            java.lang.String r12 = r4.i()
            r14 = 0
            r10[r14] = r12
            java.lang.Object[] r10 = java.util.Arrays.copyOf(r10, r9)
            java.lang.String r9 = "sns_data_custom_field_%s"
            java.lang.String r9 = java.lang.String.format(r9, r10)
            r1.f35367a = r13
            r1.f35368b = r0
            r1.f35369c = r11
            r1.f35370d = r8
            r1.f35371e = r7
            r1.f35372f = r5
            r1.f35373g = r4
            r1.f35374h = r3
            r10 = 0
            r1.f35375i = r10
            r1.f35376j = r10
            r10 = 1
            r1.f35379m = r10
            java.lang.Object r9 = r13.getString(r9, r1)
            if (r9 != r2) goto L_0x0371
            return r2
        L_0x0371:
            r12 = r0
            r0 = r9
        L_0x0373:
            r9 = r0
            java.lang.String r9 = (java.lang.String) r9
            if (r9 == 0) goto L_0x0385
            int r9 = r9.length()
            if (r9 <= 0) goto L_0x0380
            r9 = 1
            goto L_0x0381
        L_0x0380:
            r9 = 0
        L_0x0381:
            if (r9 != r10) goto L_0x0385
            r9 = 1
            goto L_0x0386
        L_0x0385:
            r9 = 0
        L_0x0386:
            if (r9 == 0) goto L_0x038a
            r10 = r0
            goto L_0x038b
        L_0x038a:
            r10 = 0
        L_0x038b:
            java.lang.String r10 = (java.lang.String) r10
            if (r10 != 0) goto L_0x0393
            java.lang.String r10 = r4.g()
        L_0x0393:
            kotlin.jvm.internal.s0 r0 = kotlin.jvm.internal.s0.f39155a
            r0 = 1
            java.lang.Object[] r9 = new java.lang.Object[r0]
            java.lang.String r14 = r4.i()
            r15 = 0
            r9[r15] = r14
            java.lang.Object[] r9 = java.util.Arrays.copyOf(r9, r0)
            java.lang.String r0 = "sns_data_custom_hint_%s"
            java.lang.String r0 = java.lang.String.format(r0, r9)
            r1.f35367a = r13
            r1.f35368b = r12
            r1.f35369c = r11
            r1.f35370d = r8
            r1.f35371e = r7
            r1.f35372f = r5
            r1.f35373g = r4
            r1.f35374h = r3
            r1.f35375i = r10
            r9 = 2
            r1.f35379m = r9
            java.lang.Object r0 = r13.getString(r0, r1)
            if (r0 != r2) goto L_0x03c5
            return r2
        L_0x03c5:
            r14 = r5
            r15 = r7
            r5 = r11
            r7 = r12
            r12 = r3
            r3 = r10
            r37 = r13
            r13 = r4
            r4 = r8
            r8 = r37
        L_0x03d1:
            r11 = r0
            java.lang.String r11 = (java.lang.String) r11
            boolean r0 = r13.k()
            if (r0 == 0) goto L_0x041b
            r1.f35367a = r8
            r1.f35368b = r7
            r1.f35369c = r5
            r1.f35370d = r4
            r1.f35371e = r15
            r1.f35372f = r14
            r1.f35373g = r13
            r1.f35374h = r12
            r1.f35375i = r11
            r1.f35376j = r3
            r0 = 3
            r1.f35379m = r0
            java.lang.String r10 = "sns_data_placeholder_required"
            java.lang.Object r10 = r8.getString(r10, r1)
            if (r10 != r2) goto L_0x03fa
            return r2
        L_0x03fa:
            r37 = r12
            r12 = r4
            r4 = r11
            r11 = r15
            r15 = r8
            r8 = r14
            r14 = r7
            r7 = r13
            r13 = r5
            r5 = r37
        L_0x0406:
            java.lang.String r10 = (java.lang.String) r10
            r27 = r3
            r28 = r4
            r26 = r5
            r5 = r8
            r32 = r10
            r8 = r12
            r0 = r14
            r10 = 4
            r37 = r15
            r15 = r11
            r11 = r13
            r13 = r37
            goto L_0x044c
        L_0x041b:
            r0 = 3
            r1.f35367a = r8
            r1.f35368b = r7
            r1.f35369c = r5
            r1.f35370d = r4
            r1.f35371e = r15
            r1.f35372f = r14
            r1.f35373g = r13
            r1.f35374h = r12
            r1.f35375i = r11
            r1.f35376j = r3
            r10 = 4
            r1.f35379m = r10
            java.lang.String r0 = "sns_data_placeholder_optional"
            java.lang.Object r0 = r8.getString(r0, r1)
            if (r0 != r2) goto L_0x043c
            return r2
        L_0x043c:
            java.lang.String r0 = (java.lang.String) r0
            r32 = r0
            r27 = r3
            r0 = r7
            r28 = r11
            r26 = r12
            r7 = r13
            r11 = r5
            r13 = r8
            r5 = r14
            r8 = r4
        L_0x044c:
            boolean r3 = r7.k()
            com.sumsub.sns.core.data.source.applicant.remote.g r17 = new com.sumsub.sns.core.data.source.applicant.remote.g
            r29 = 0
            java.lang.Boolean r30 = kotlin.coroutines.jvm.internal.b.a(r3)
            r31 = 0
            r33 = 0
            r34 = 0
            r35 = 392(0x188, float:5.5E-43)
            r36 = 0
            r25 = r17
            r25.<init>((java.lang.String) r26, (java.lang.String) r27, (java.lang.String) r28, (java.lang.String) r29, (java.lang.Boolean) r30, (java.lang.String) r31, (java.lang.String) r32, (java.lang.String) r33, (java.util.List) r34, (int) r35, (kotlin.jvm.internal.DefaultConstructorMarker) r36)
            java.util.Map r3 = r13.k()
            java.lang.String r4 = r7.b()
            java.lang.Object r3 = r3.get(r4)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 != 0) goto L_0x047b
            java.lang.String r3 = r13.a((com.sumsub.sns.core.data.model.g) r11, (com.sumsub.sns.core.data.model.h.c) r7)
        L_0x047b:
            r19 = r3
            if (r0 == 0) goto L_0x04a7
            java.util.Iterator r3 = r0.iterator()
        L_0x0483:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x049b
            java.lang.Object r4 = r3.next()
            r12 = r4
            com.sumsub.sns.domain.b r12 = (com.sumsub.sns.domain.b) r12
            com.sumsub.sns.core.data.model.h r12 = r12.c()
            boolean r12 = kotlin.jvm.internal.Intrinsics.a(r12, r7)
            if (r12 == 0) goto L_0x0483
            goto L_0x049c
        L_0x049b:
            r4 = 0
        L_0x049c:
            com.sumsub.sns.domain.b r4 = (com.sumsub.sns.domain.b) r4
            if (r4 == 0) goto L_0x04a7
            java.lang.CharSequence r3 = r4.d()
            r21 = r3
            goto L_0x04a9
        L_0x04a7:
            r21 = 0
        L_0x04a9:
            com.sumsub.sns.core.presentation.form.model.FormItem$Text r3 = new com.sumsub.sns.core.presentation.form.model.FormItem$Text
            r20 = 0
            r22 = 0
            r23 = 40
            r24 = 0
            java.lang.String r18 = "appdata.custom"
            r16 = r3
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24)
            java.lang.String r4 = r3.getValue()
            if (r4 == 0) goto L_0x04c7
            java.lang.String r7 = r3.getFormItemId()
            r15.put(r7, r4)
        L_0x04c7:
            r8.add(r3)
            r7 = r15
            goto L_0x032b
        L_0x04cd:
            kotlin.Unit r0 = kotlin.Unit.f39065a
            r5 = r7
            r4 = r8
            goto L_0x04d3
        L_0x04d2:
            r13 = r6
        L_0x04d3:
            r13.c((java.util.Map<java.lang.String, java.lang.String>) r5)
            com.sumsub.sns.presentation.screen.preview.applicantdata.c$l r0 = new com.sumsub.sns.presentation.screen.preview.applicantdata.c$l
            r1 = 0
            r0.<init>(r13, r4, r1)
            r2 = 0
            r3 = 1
            com.sumsub.sns.core.presentation.base.SNSViewModel.updateState$default(r13, r2, r0, r3, r1)
            kotlin.Unit r0 = kotlin.Unit.f39065a
            return r0
        L_0x04e4:
            kotlin.Unit r0 = kotlin.Unit.f39065a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.applicantdata.c.a(java.util.List, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0034 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean a(com.sumsub.sns.core.data.model.h r4, com.sumsub.sns.core.data.model.g r5, java.lang.String r6) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof com.sumsub.sns.core.data.model.h.d
            if (r0 == 0) goto L_0x0007
            com.sumsub.sns.core.data.model.h$d r4 = (com.sumsub.sns.core.data.model.h.d) r4
            goto L_0x0008
        L_0x0007:
            r4 = 0
        L_0x0008:
            r0 = 0
            if (r4 != 0) goto L_0x000c
            return r0
        L_0x000c:
            boolean r1 = r4.x()
            r2 = 1
            if (r1 == 0) goto L_0x0035
            int r6 = r6.length()
            if (r6 != 0) goto L_0x001b
            r6 = 1
            goto L_0x001c
        L_0x001b:
            r6 = 0
        L_0x001c:
            if (r6 == 0) goto L_0x0035
            java.lang.String r4 = r3.a((com.sumsub.sns.core.data.model.g) r5, (com.sumsub.sns.core.data.model.h.d) r4)
            if (r4 == 0) goto L_0x0031
            int r4 = r4.length()
            if (r4 <= 0) goto L_0x002c
            r4 = 1
            goto L_0x002d
        L_0x002c:
            r4 = 0
        L_0x002d:
            if (r4 != r2) goto L_0x0031
            r4 = 1
            goto L_0x0032
        L_0x0031:
            r4 = 0
        L_0x0032:
            if (r4 == 0) goto L_0x0035
            r0 = 1
        L_0x0035:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.applicantdata.c.a(com.sumsub.sns.core.data.model.h, com.sumsub.sns.core.data.model.g, java.lang.String):boolean");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x005f A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(kotlin.coroutines.d<? super com.sumsub.sns.presentation.screen.preview.applicantdata.c.b> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.sumsub.sns.presentation.screen.preview.applicantdata.c.f
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.sumsub.sns.presentation.screen.preview.applicantdata.c$f r0 = (com.sumsub.sns.presentation.screen.preview.applicantdata.c.f) r0
            int r1 = r0.f35334d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f35334d = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.presentation.screen.preview.applicantdata.c$f r0 = new com.sumsub.sns.presentation.screen.preview.applicantdata.c$f
            r0.<init>(r6, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f35332b
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f35334d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0040
            if (r2 == r4) goto L_0x0038
            if (r2 != r3) goto L_0x0030
            java.lang.Object r0 = r0.f35331a
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            sk.u.b(r7)
            goto L_0x0063
        L_0x0030:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x0038:
            java.lang.Object r2 = r0.f35331a
            com.sumsub.sns.presentation.screen.preview.applicantdata.c r2 = (com.sumsub.sns.presentation.screen.preview.applicantdata.c) r2
            sk.u.b(r7)
            goto L_0x0051
        L_0x0040:
            sk.u.b(r7)
            r0.f35331a = r6
            r0.f35334d = r4
            java.lang.String r7 = "sns_data_alert_validationFailed"
            java.lang.Object r7 = r6.getString(r7, r0)
            if (r7 != r1) goto L_0x0050
            return r1
        L_0x0050:
            r2 = r6
        L_0x0051:
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            r0.f35331a = r7
            r0.f35334d = r3
            java.lang.String r3 = "sns_alert_action_ok"
            java.lang.Object r0 = r2.getString(r3, r0)
            if (r0 != r1) goto L_0x0060
            return r1
        L_0x0060:
            r5 = r0
            r0 = r7
            r7 = r5
        L_0x0063:
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            com.sumsub.sns.presentation.screen.preview.applicantdata.c$b r1 = new com.sumsub.sns.presentation.screen.preview.applicantdata.c$b
            r1.<init>(r0, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.applicantdata.c.a(kotlin.coroutines.d):java.lang.Object");
    }

    private final String a(com.sumsub.sns.core.data.model.g gVar, h.d dVar) {
        List<Map<String, String>> n10;
        Map map;
        String q10;
        int i10 = e.f35330a[dVar.q().ordinal()];
        if (i10 != 1) {
            switch (i10) {
                case 4:
                    g.a A = gVar.A();
                    if (A != null) {
                        return A.y();
                    }
                    break;
                case 5:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                    g.a A2 = gVar.A();
                    if (!(A2 == null || (n10 = A2.n()) == null || (map = (Map) z.j0(n10)) == null)) {
                        return (String) map.get(dVar.q().getValue());
                    }
                case 6:
                    g.a A3 = gVar.A();
                    if (A3 != null) {
                        return A3.r();
                    }
                    break;
                case 7:
                    g.a A4 = gVar.A();
                    if (A4 != null) {
                        return A4.t();
                    }
                    break;
                case 8:
                    g.a A5 = gVar.A();
                    if (A5 != null) {
                        return A5.v();
                    }
                    break;
                case 9:
                    g.a A6 = gVar.A();
                    if (A6 != null) {
                        return A6.z();
                    }
                    break;
                case 10:
                    return gVar.E();
                case 11:
                    g.a A7 = gVar.A();
                    if (A7 != null) {
                        return A7.x();
                    }
                    break;
                case 12:
                    g.a A8 = gVar.A();
                    if (A8 != null) {
                        return A8.u();
                    }
                    break;
                case 13:
                    g.a A9 = gVar.A();
                    if (A9 != null) {
                        return A9.s();
                    }
                    break;
                case 14:
                    g.a A10 = gVar.A();
                    if (A10 != null) {
                        return A10.w();
                    }
                    break;
                case 15:
                    g.a A11 = gVar.A();
                    if (!(A11 == null || (q10 = A11.q()) == null)) {
                        return c(q10);
                    }
                case 16:
                    return gVar.v();
            }
        } else {
            g.a A12 = gVar.A();
            if (A12 != null) {
                return A12.p();
            }
        }
        return null;
    }

    private final String a(com.sumsub.sns.core.data.model.g gVar, h.c cVar) {
        T t10;
        List<g.b> D = gVar.D();
        if (D == null) {
            return null;
        }
        Iterator<T> it = D.iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            if (Intrinsics.a(((g.b) t10).c(), cVar.i())) {
                break;
            }
        }
        g.b bVar = (g.b) t10;
        if (bVar != null) {
            return bVar.d();
        }
        return null;
    }
}
