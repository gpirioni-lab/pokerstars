package com.sumsub.sns.geo.presentation;

import android.content.Context;
import android.location.Location;
import androidx.lifecycle.v0;
import com.sumsub.sns.core.analytics.Action;
import com.sumsub.sns.core.data.model.h;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.presentation.form.FieldId;
import com.sumsub.sns.core.presentation.form.HostViewModel;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import com.sumsub.sns.geo.presentation.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.y;
import ln.m0;
import ln.o0;
import ln.y1;
import on.l0;
import on.x;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 N2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\bB?\u0012\u0006\u0010I\u001a\u00020H\u0012\u0006\u0010K\u001a\u00020J\u0012\u0006\u0010\"\u001a\u00020 \u0012\u0006\u0010%\u001a\u00020#\u0012\u0006\u0010)\u001a\u00020&\u0012\u0006\u0010+\u001a\u00020\u0013\u0012\u0006\u0010.\u001a\u00020,¢\u0006\u0004\bL\u0010MJ\u0013\u0010\u0005\u001a\u00020\u0004H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\b\u001a\u00020\u0007H@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0006J\b\u0010\b\u001a\u00020\tH\u0014J\u0017\u0010\u0005\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0005\u0010\rJ\u001a\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\nH\u0016J#\u0010\u0005\u001a\u00020\f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00130\u0012H\u0000¢\u0006\u0004\b\u0005\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0018\u0010\u0017J\u0019\u0010\u0005\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0000¢\u0006\u0004\b\u0005\u0010\u001bJ\u000e\u0010\u0005\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cJ\u0006\u0010\u001e\u001a\u00020\fJ\u0006\u0010\u001f\u001a\u00020\fR\u0014\u0010\"\u001a\u00020 8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010*R\u0014\u0010.\u001a\u00020,8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010-R \u00102\u001a\b\u0012\u0004\u0012\u00020\n0/8\u0000X\u0004¢\u0006\f\n\u0004\b\u001e\u00100\u001a\u0004\b'\u00101R7\u00109\u001a\b\u0012\u0004\u0012\u000204032\f\u00105\u001a\b\u0012\u0004\u0012\u000204038B@BX\u0002¢\u0006\u0012\n\u0004\b\u0018\u00106\u001a\u0004\b\u0005\u00107\"\u0004\b\u0005\u00108R\u0016\u0010<\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020@0?8\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020@0D8VX\u0004¢\u0006\u0006\u001a\u0004\bE\u0010F\u0002\u0004\n\u0002\b\u0019¨\u0006O"}, d2 = {"Lcom/sumsub/sns/geo/presentation/d;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel;", "Lcom/sumsub/sns/geo/presentation/f;", "Lcom/sumsub/sns/core/presentation/form/HostViewModel;", "Lcom/sumsub/sns/geo/presentation/f$b;", "a", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/geo/presentation/f$f;", "b", "Lcom/sumsub/sns/geo/presentation/f$c;", "", "documentType", "", "(Ljava/lang/String;)V", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "field", "value", "onFieldValueChanged", "", "", "grantResults", "(Ljava/util/Map;)V", "e", "()V", "g", "Landroid/location/Location;", "location", "(Landroid/location/Location;)V", "", "dialogId", "f", "d", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "Lcom/sumsub/sns/geo/domain/b;", "Lcom/sumsub/sns/geo/domain/b;", "getLocationUseCase", "Lcom/sumsub/sns/geo/domain/c;", "c", "Lcom/sumsub/sns/geo/domain/c;", "sendAddressUseCase", "Z", "skipGeolocationForm", "Lcom/sumsub/sns/core/domain/a;", "Lcom/sumsub/sns/core/domain/a;", "countriesUseCase", "", "[Ljava/lang/String;", "()[Ljava/lang/String;", "permissions", "", "Lcom/sumsub/sns/geo/model/a;", "<set-?>", "Lcom/sumsub/sns/core/presentation/screen/base/a;", "()Ljava/util/List;", "(Ljava/util/List;)V", "addressDataCache", "h", "I", "attempt", "i", "Ljava/lang/String;", "Lon/x;", "Lcom/sumsub/sns/core/presentation/form/HostViewModel$FormViewState;", "j", "Lon/x;", "_formViewState", "Lon/l0;", "getFormViewState", "()Lon/l0;", "formViewState", "Landroidx/lifecycle/n0;", "saveStateHandle", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "<init>", "(Landroidx/lifecycle/n0;Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/dynamic/b;Lcom/sumsub/sns/geo/domain/b;Lcom/sumsub/sns/geo/domain/c;ZLcom/sumsub/sns/core/domain/a;)V", "k", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class d extends SNSViewModel<f> implements HostViewModel {
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final b f35034k = new b((DefaultConstructorMarker) null);

    /* renamed from: l  reason: collision with root package name */
    static final /* synthetic */ kotlin.reflect.l<Object>[] f35035l = {n0.f(new y(d.class, "addressDataCache", "getAddressDataCache()Ljava/util/List;", 0))};
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final com.sumsub.sns.core.data.source.dynamic.b f35036a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final com.sumsub.sns.geo.domain.b f35037b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final com.sumsub.sns.geo.domain.c f35038c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final boolean f35039d;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final com.sumsub.sns.core.domain.a f35040e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final String[] f35041f = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final com.sumsub.sns.core.presentation.screen.base.a f35042g;

    /* renamed from: h  reason: collision with root package name */
    private int f35043h;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public String f35044i;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public final x<HostViewModel.FormViewState> f35045j;

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/geo/presentation/f;", "it", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.geo.presentation.SNSGeoViewModel$1", f = "SNSGeoViewModel.kt", l = {}, m = "invokeSuspend")
    static final class a extends kotlin.coroutines.jvm.internal.l implements Function2<f, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35046a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f35047b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ d f35048c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(d dVar, kotlin.coroutines.d<? super a> dVar2) {
            super(2, dVar2);
            this.f35048c = dVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull f fVar, kotlin.coroutines.d<? super Unit> dVar) {
            return ((a) create(fVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            a aVar = new a(this.f35048c, dVar);
            aVar.f35047b = obj;
            return aVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            String str;
            String str2;
            Object unused = d.f();
            if (this.f35046a == 0) {
                u.b(obj);
                f fVar = (f) this.f35047b;
                if (fVar instanceof f.d) {
                    x h10 = this.f35048c.f35045j;
                    CharSequence d10 = fVar.d();
                    if (d10 != null) {
                        str = d10.toString();
                    } else {
                        str = null;
                    }
                    CharSequence c10 = fVar.c();
                    if (c10 != null) {
                        str2 = c10.toString();
                    } else {
                        str2 = null;
                    }
                    h10.setValue(new HostViewModel.FormViewState(0, q.e(new HostViewModel.Page(0, str, str2, ((f.d) fVar).g())), (String) null, new HostViewModel.ValidationStrings((String) null, (String) null, 3, (DefaultConstructorMarker) null)));
                }
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0013\u0010\u0004R\u0014\u0010\u0014\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0015\u0010\u0004R\u0014\u0010\u0017\u001a\u00020\u00168\u0002XT¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/sumsub/sns/geo/presentation/d$b;", "", "", "PAYLOAD_ACCURACY", "Ljava/lang/String;", "PAYLOAD_ATTEMPT", "PAYLOAD_ISAUTHORIZED", "PAYLOAD_IS_MOCK_GEO", "SNS_DATA_ERROR_FIELDISREQUIRED", "SNS_DATA_ERROR_UNKNOWN_LOCATION", "SNS_DATA_FIELD", "SNS_DATA_FIELD_PLACEHOLDER", "SNS_GEOLOCATION_ACTION_ALLOWACCESS", "SNS_GEOLOCATION_ACTION_CONTINUE", "SNS_GEOLOCATION_ACTION_TRYAGAIN", "SNS_GEOLOCATION_ACTION_UPLOADDOCUMENT", "SNS_GEOLOCATION_DETECTION_BLOCKED", "SNS_GEOLOCATION_DETECTION_CAMERAFALLBACK", "SNS_GEOLOCATION_DETECTION_DESCRIPTION", "SNS_GEOLOCATION_FORM_SUBTITLE", "SNS_GEOLOCATION_PREVIEW_SUBTITLE", "SNS_GEOLOCATION_TITLE", "", "UNKNOWN_LOCATION", "I", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.geo.presentation.SNSGeoViewModel", f = "SNSGeoViewModel.kt", l = {67, 68, 69, 71, 72}, m = "enableLocationAccessState")
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f35049a;

        /* renamed from: b  reason: collision with root package name */
        Object f35050b;

        /* renamed from: c  reason: collision with root package name */
        Object f35051c;

        /* renamed from: d  reason: collision with root package name */
        Object f35052d;

        /* renamed from: e  reason: collision with root package name */
        Object f35053e;

        /* renamed from: f  reason: collision with root package name */
        /* synthetic */ Object f35054f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ d f35055g;

        /* renamed from: h  reason: collision with root package name */
        int f35056h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(d dVar, kotlin.coroutines.d<? super c> dVar2) {
            super(dVar2);
            this.f35055g = dVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f35054f = obj;
            this.f35056h |= Integer.MIN_VALUE;
            return this.f35055g.a((kotlin.coroutines.d<? super f.b>) this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/geo/presentation/f;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.geo.presentation.SNSGeoViewModel$handlePermissionResults$1", f = "SNSGeoViewModel.kt", l = {161}, m = "invokeSuspend")
    /* renamed from: com.sumsub.sns.geo.presentation.d$d  reason: collision with other inner class name */
    static final class C0593d extends kotlin.coroutines.jvm.internal.l implements Function2<f, kotlin.coroutines.d<? super f>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35057a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d f35058b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0593d(d dVar, kotlin.coroutines.d<? super C0593d> dVar2) {
            super(2, dVar2);
            this.f35058b = dVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull f fVar, kotlin.coroutines.d<? super f> dVar) {
            return ((C0593d) create(fVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new C0593d(this.f35058b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f35057a;
            if (i10 == 0) {
                u.b(obj);
                d dVar = this.f35058b;
                this.f35057a = 1;
                obj = dVar.b((kotlin.coroutines.d<? super f.C0595f>) this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/geo/presentation/f;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.geo.presentation.SNSGeoViewModel$handlePermissionResults$2", f = "SNSGeoViewModel.kt", l = {}, m = "invokeSuspend")
    static final class e extends kotlin.coroutines.jvm.internal.l implements Function2<f, kotlin.coroutines.d<? super f>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35059a;

        e(kotlin.coroutines.d<? super e> dVar) {
            super(2, dVar);
        }

        /* renamed from: a */
        public final Object invoke(@NotNull f fVar, kotlin.coroutines.d<? super f> dVar) {
            return ((e) create(fVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new e(dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f35059a == 0) {
                u.b(obj);
                return f.e.f35166e;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.geo.presentation.SNSGeoViewModel$onEnableLocationAccessConfirmed$1", f = "SNSGeoViewModel.kt", l = {430, 431, 432}, m = "invokeSuspend")
    static final class f extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f35060a;

        /* renamed from: b  reason: collision with root package name */
        Object f35061b;

        /* renamed from: c  reason: collision with root package name */
        Object f35062c;

        /* renamed from: d  reason: collision with root package name */
        int f35063d;

        /* renamed from: e  reason: collision with root package name */
        int f35064e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ d f35065f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(d dVar, kotlin.coroutines.d<? super f> dVar2) {
            super(2, dVar2);
            this.f35065f = dVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((f) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new f(this.f35065f, dVar);
        }

        /* JADX WARNING: Removed duplicated region for block: B:19:0x0089 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x008a  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r8.f35064e
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L_0x0044
                if (r1 == r4) goto L_0x003a
                if (r1 == r3) goto L_0x002c
                if (r1 != r2) goto L_0x0024
                int r0 = r8.f35063d
                java.lang.Object r1 = r8.f35062c
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                java.lang.Object r2 = r8.f35061b
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                java.lang.Object r3 = r8.f35060a
                com.sumsub.sns.geo.presentation.d r3 = (com.sumsub.sns.geo.presentation.d) r3
                sk.u.b(r9)
                goto L_0x008f
            L_0x0024:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L_0x002c:
                int r1 = r8.f35063d
                java.lang.Object r3 = r8.f35061b
                java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                java.lang.Object r4 = r8.f35060a
                com.sumsub.sns.geo.presentation.d r4 = (com.sumsub.sns.geo.presentation.d) r4
                sk.u.b(r9)
                goto L_0x0073
            L_0x003a:
                int r4 = r8.f35063d
                java.lang.Object r1 = r8.f35060a
                com.sumsub.sns.geo.presentation.d r1 = (com.sumsub.sns.geo.presentation.d) r1
                sk.u.b(r9)
                goto L_0x0058
            L_0x0044:
                sk.u.b(r9)
                com.sumsub.sns.geo.presentation.d r1 = r8.f35065f
                r8.f35060a = r1
                r8.f35063d = r4
                r8.f35064e = r4
                java.lang.String r9 = "sns_alert_lackOfLocationPermissions"
                java.lang.Object r9 = r1.getString(r9, r8)
                if (r9 != r0) goto L_0x0058
                return r0
            L_0x0058:
                java.lang.CharSequence r9 = (java.lang.CharSequence) r9
                com.sumsub.sns.geo.presentation.d r5 = r8.f35065f
                r8.f35060a = r1
                r8.f35061b = r9
                r8.f35063d = r4
                r8.f35064e = r3
                java.lang.String r3 = "sns_alert_action_settings"
                java.lang.Object r3 = r5.getString(r3, r8)
                if (r3 != r0) goto L_0x006d
                return r0
            L_0x006d:
                r6 = r3
                r3 = r9
                r9 = r6
                r7 = r4
                r4 = r1
                r1 = r7
            L_0x0073:
                java.lang.CharSequence r9 = (java.lang.CharSequence) r9
                com.sumsub.sns.geo.presentation.d r5 = r8.f35065f
                r8.f35060a = r4
                r8.f35061b = r3
                r8.f35062c = r9
                r8.f35063d = r1
                r8.f35064e = r2
                java.lang.String r2 = "sns_alert_action_cancel"
                java.lang.Object r2 = r5.getString(r2, r8)
                if (r2 != r0) goto L_0x008a
                return r0
            L_0x008a:
                r0 = r1
                r1 = r9
                r9 = r2
                r2 = r3
                r3 = r4
            L_0x008f:
                java.lang.CharSequence r9 = (java.lang.CharSequence) r9
                com.sumsub.sns.core.presentation.base.SNSViewModel$ShowPermissionDialog r4 = new com.sumsub.sns.core.presentation.base.SNSViewModel$ShowPermissionDialog
                r4.<init>(r0, r2, r1, r9)
                r3.fireEvent(r4)
                kotlin.Unit r9 = kotlin.Unit.f39065a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.geo.presentation.d.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/geo/presentation/f;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.geo.presentation.SNSGeoViewModel$onLocationDisabled$1", f = "SNSGeoViewModel.kt", l = {171}, m = "invokeSuspend")
    static final class g extends kotlin.coroutines.jvm.internal.l implements Function2<f, kotlin.coroutines.d<? super f>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35066a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d f35067b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(d dVar, kotlin.coroutines.d<? super g> dVar2) {
            super(2, dVar2);
            this.f35067b = dVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull f fVar, kotlin.coroutines.d<? super f> dVar) {
            return ((g) create(fVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new g(this.f35067b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f35066a;
            if (i10 == 0) {
                u.b(obj);
                d dVar = this.f35067b;
                this.f35066a = 1;
                obj = dVar.b((kotlin.coroutines.d<? super f.C0595f>) this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.geo.presentation.SNSGeoViewModel$onRequestLocationAccessConfirmed$1", f = "SNSGeoViewModel.kt", l = {417, 418, 419}, m = "invokeSuspend")
    static final class h extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f35068a;

        /* renamed from: b  reason: collision with root package name */
        Object f35069b;

        /* renamed from: c  reason: collision with root package name */
        Object f35070c;

        /* renamed from: d  reason: collision with root package name */
        int f35071d;

        /* renamed from: e  reason: collision with root package name */
        int f35072e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ d f35073f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(d dVar, kotlin.coroutines.d<? super h> dVar2) {
            super(2, dVar2);
            this.f35073f = dVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((h) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new h(this.f35073f, dVar);
        }

        /* JADX WARNING: Removed duplicated region for block: B:20:0x008a A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x008b  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r7.f35072e
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L_0x0044
                if (r1 == r4) goto L_0x003a
                if (r1 == r3) goto L_0x002c
                if (r1 != r2) goto L_0x0024
                int r0 = r7.f35071d
                java.lang.Object r1 = r7.f35070c
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                java.lang.Object r2 = r7.f35069b
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                java.lang.Object r3 = r7.f35068a
                com.sumsub.sns.geo.presentation.d r3 = (com.sumsub.sns.geo.presentation.d) r3
                sk.u.b(r8)
                goto L_0x0090
            L_0x0024:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L_0x002c:
                int r1 = r7.f35071d
                java.lang.Object r3 = r7.f35069b
                java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                java.lang.Object r4 = r7.f35068a
                com.sumsub.sns.geo.presentation.d r4 = (com.sumsub.sns.geo.presentation.d) r4
                sk.u.b(r8)
                goto L_0x0074
            L_0x003a:
                int r1 = r7.f35071d
                java.lang.Object r4 = r7.f35068a
                com.sumsub.sns.geo.presentation.d r4 = (com.sumsub.sns.geo.presentation.d) r4
                sk.u.b(r8)
                goto L_0x005c
            L_0x0044:
                sk.u.b(r8)
                com.sumsub.sns.geo.presentation.d r8 = r7.f35073f
                r1 = 0
                r7.f35068a = r8
                r7.f35071d = r1
                r7.f35072e = r4
                java.lang.String r4 = "sns_alert_lackOfLocationPermissions"
                java.lang.Object r4 = r8.getString(r4, r7)
                if (r4 != r0) goto L_0x0059
                return r0
            L_0x0059:
                r6 = r4
                r4 = r8
                r8 = r6
            L_0x005c:
                java.lang.CharSequence r8 = (java.lang.CharSequence) r8
                com.sumsub.sns.geo.presentation.d r5 = r7.f35073f
                r7.f35068a = r4
                r7.f35069b = r8
                r7.f35071d = r1
                r7.f35072e = r3
                java.lang.String r3 = "sns_alert_action_settings"
                java.lang.Object r3 = r5.getString(r3, r7)
                if (r3 != r0) goto L_0x0071
                return r0
            L_0x0071:
                r6 = r3
                r3 = r8
                r8 = r6
            L_0x0074:
                java.lang.CharSequence r8 = (java.lang.CharSequence) r8
                com.sumsub.sns.geo.presentation.d r5 = r7.f35073f
                r7.f35068a = r4
                r7.f35069b = r3
                r7.f35070c = r8
                r7.f35071d = r1
                r7.f35072e = r2
                java.lang.String r2 = "sns_alert_action_cancel"
                java.lang.Object r2 = r5.getString(r2, r7)
                if (r2 != r0) goto L_0x008b
                return r0
            L_0x008b:
                r0 = r1
                r1 = r8
                r8 = r2
                r2 = r3
                r3 = r4
            L_0x0090:
                java.lang.CharSequence r8 = (java.lang.CharSequence) r8
                com.sumsub.sns.core.presentation.base.SNSViewModel$ShowPermissionDialog r4 = new com.sumsub.sns.core.presentation.base.SNSViewModel$ShowPermissionDialog
                r4.<init>(r0, r2, r1, r8)
                r3.fireEvent(r4)
                kotlin.Unit r8 = kotlin.Unit.f39065a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.geo.presentation.d.h.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.geo.presentation.SNSGeoViewModel$onSendAddressDataClick$1", f = "SNSGeoViewModel.kt", l = {180, 208, 211, 214, 220, 223, 266}, m = "invokeSuspend")
    static final class i extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f35074a;

        /* renamed from: b  reason: collision with root package name */
        Object f35075b;

        /* renamed from: c  reason: collision with root package name */
        Object f35076c;

        /* renamed from: d  reason: collision with root package name */
        Object f35077d;

        /* renamed from: e  reason: collision with root package name */
        Object f35078e;

        /* renamed from: f  reason: collision with root package name */
        Object f35079f;

        /* renamed from: g  reason: collision with root package name */
        Object f35080g;

        /* renamed from: h  reason: collision with root package name */
        Object f35081h;

        /* renamed from: i  reason: collision with root package name */
        Object f35082i;

        /* renamed from: j  reason: collision with root package name */
        Object f35083j;

        /* renamed from: k  reason: collision with root package name */
        Object f35084k;

        /* renamed from: l  reason: collision with root package name */
        Object f35085l;

        /* renamed from: m  reason: collision with root package name */
        int f35086m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ d f35087n;

        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/geo/presentation/f;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.geo.presentation.SNSGeoViewModel$onSendAddressDataClick$1$1", f = "SNSGeoViewModel.kt", l = {}, m = "invokeSuspend")
        static final class a extends kotlin.coroutines.jvm.internal.l implements Function2<f, kotlin.coroutines.d<? super f>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f35088a;

            a(kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
            }

            /* renamed from: a */
            public final Object invoke(@NotNull f fVar, kotlin.coroutines.d<? super f> dVar) {
                return ((a) create(fVar, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new a(dVar);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object unused = d.f();
                if (this.f35088a == 0) {
                    u.b(obj);
                    return f.c.f35162e;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/geo/presentation/f;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.geo.presentation.SNSGeoViewModel$onSendAddressDataClick$1$3", f = "SNSGeoViewModel.kt", l = {237, 238, 245, 246}, m = "invokeSuspend")
        static final class b extends kotlin.coroutines.jvm.internal.l implements Function2<f, kotlin.coroutines.d<? super f>, Object> {

            /* renamed from: a  reason: collision with root package name */
            Object f35089a;

            /* renamed from: b  reason: collision with root package name */
            Object f35090b;

            /* renamed from: c  reason: collision with root package name */
            Object f35091c;

            /* renamed from: d  reason: collision with root package name */
            Object f35092d;

            /* renamed from: e  reason: collision with root package name */
            Object f35093e;

            /* renamed from: f  reason: collision with root package name */
            Object f35094f;

            /* renamed from: g  reason: collision with root package name */
            int f35095g;

            /* renamed from: h  reason: collision with root package name */
            final /* synthetic */ d f35096h;

            /* renamed from: i  reason: collision with root package name */
            final /* synthetic */ List<FormItem> f35097i;

            /* renamed from: j  reason: collision with root package name */
            final /* synthetic */ List<a> f35098j;

            /* renamed from: k  reason: collision with root package name */
            final /* synthetic */ com.sumsub.sns.core.data.model.e f35099k;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(d dVar, List<? extends FormItem> list, List<a> list2, com.sumsub.sns.core.data.model.e eVar, kotlin.coroutines.d<? super b> dVar2) {
                super(2, dVar2);
                this.f35096h = dVar;
                this.f35097i = list;
                this.f35098j = list2;
                this.f35099k = eVar;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull f fVar, kotlin.coroutines.d<? super f> dVar) {
                return ((b) create(fVar, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new b(this.f35096h, this.f35097i, this.f35098j, this.f35099k, dVar);
            }

            /* JADX WARNING: Removed duplicated region for block: B:21:0x00ab  */
            /* JADX WARNING: Removed duplicated region for block: B:40:0x00f5 A[RETURN] */
            /* JADX WARNING: Removed duplicated region for block: B:41:0x00f6  */
            /* JADX WARNING: Removed duplicated region for block: B:44:0x0117 A[RETURN] */
            /* JADX WARNING: Removed duplicated region for block: B:45:0x0118  */
            /* JADX WARNING: Removed duplicated region for block: B:48:0x00ce A[SYNTHETIC] */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r15) {
                /*
                    r14 = this;
                    java.lang.Object r0 = vk.d.f()
                    int r1 = r14.f35095g
                    r2 = 0
                    r3 = 4
                    r4 = 3
                    r5 = 2
                    r6 = 1
                    if (r1 == 0) goto L_0x0066
                    if (r1 == r6) goto L_0x0062
                    if (r1 == r5) goto L_0x005a
                    if (r1 == r4) goto L_0x0041
                    if (r1 != r3) goto L_0x0039
                    java.lang.Object r0 = r14.f35094f
                    java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                    java.lang.Object r1 = r14.f35093e
                    com.sumsub.sns.core.data.model.e r1 = (com.sumsub.sns.core.data.model.e) r1
                    java.lang.Object r2 = r14.f35092d
                    java.lang.String r2 = (java.lang.String) r2
                    java.lang.Object r3 = r14.f35091c
                    java.util.List r3 = (java.util.List) r3
                    java.lang.Object r4 = r14.f35090b
                    java.lang.CharSequence r4 = (java.lang.CharSequence) r4
                    java.lang.Object r5 = r14.f35089a
                    java.lang.CharSequence r5 = (java.lang.CharSequence) r5
                    sk.u.b(r15)
                    r6 = r0
                    r12 = r5
                    r5 = r1
                    r1 = r12
                    r13 = r4
                    r4 = r2
                    r2 = r13
                    goto L_0x0120
                L_0x0039:
                    java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r15.<init>(r0)
                    throw r15
                L_0x0041:
                    java.lang.Object r1 = r14.f35093e
                    com.sumsub.sns.core.data.model.e r1 = (com.sumsub.sns.core.data.model.e) r1
                    java.lang.Object r2 = r14.f35092d
                    java.lang.String r2 = (java.lang.String) r2
                    java.lang.Object r4 = r14.f35091c
                    java.util.List r4 = (java.util.List) r4
                    java.lang.Object r5 = r14.f35090b
                    java.lang.CharSequence r5 = (java.lang.CharSequence) r5
                    java.lang.Object r6 = r14.f35089a
                    java.lang.CharSequence r6 = (java.lang.CharSequence) r6
                    sk.u.b(r15)
                    goto L_0x00fd
                L_0x005a:
                    java.lang.Object r1 = r14.f35089a
                    java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                    sk.u.b(r15)
                    goto L_0x009a
                L_0x0062:
                    sk.u.b(r15)
                    goto L_0x0088
                L_0x0066:
                    sk.u.b(r15)
                    com.sumsub.sns.geo.presentation.d r15 = r14.f35096h
                    kotlin.jvm.internal.s0 r1 = kotlin.jvm.internal.s0.f39155a
                    java.lang.Object[] r1 = new java.lang.Object[r6]
                    java.lang.String r7 = r15.f35044i
                    r1[r2] = r7
                    java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r6)
                    java.lang.String r7 = "sns_step_%s_title"
                    java.lang.String r1 = java.lang.String.format(r7, r1)
                    r14.f35095g = r6
                    java.lang.Object r15 = r15.getString(r1, r14)
                    if (r15 != r0) goto L_0x0088
                    return r0
                L_0x0088:
                    r1 = r15
                    java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                    com.sumsub.sns.geo.presentation.d r15 = r14.f35096h
                    r14.f35089a = r1
                    r14.f35095g = r5
                    java.lang.String r5 = "sns_geolocation_form_subtitle"
                    java.lang.Object r15 = r15.getString(r5, r14)
                    if (r15 != r0) goto L_0x009a
                    return r0
                L_0x009a:
                    java.lang.CharSequence r15 = (java.lang.CharSequence) r15
                    java.util.List<com.sumsub.sns.core.presentation.form.model.FormItem> r5 = r14.f35097i
                    java.util.List<com.sumsub.sns.geo.presentation.a> r7 = r14.f35098j
                    java.util.Iterator r7 = r7.iterator()
                L_0x00a4:
                    boolean r8 = r7.hasNext()
                    r9 = 0
                    if (r8 == 0) goto L_0x00ce
                    java.lang.Object r8 = r7.next()
                    r10 = r8
                    com.sumsub.sns.geo.presentation.a r10 = (com.sumsub.sns.geo.presentation.a) r10
                    com.sumsub.sns.core.data.model.h$d r10 = r10.g()
                    boolean r11 = r10 instanceof com.sumsub.sns.core.data.model.h.d
                    if (r11 == 0) goto L_0x00bb
                    goto L_0x00bc
                L_0x00bb:
                    r10 = r9
                L_0x00bc:
                    if (r10 == 0) goto L_0x00c3
                    com.sumsub.sns.core.data.model.FieldName r10 = r10.q()
                    goto L_0x00c4
                L_0x00c3:
                    r10 = r9
                L_0x00c4:
                    com.sumsub.sns.core.data.model.FieldName r11 = com.sumsub.sns.core.data.model.FieldName.country
                    if (r10 != r11) goto L_0x00ca
                    r10 = 1
                    goto L_0x00cb
                L_0x00ca:
                    r10 = 0
                L_0x00cb:
                    if (r10 == 0) goto L_0x00a4
                    goto L_0x00cf
                L_0x00ce:
                    r8 = r9
                L_0x00cf:
                    com.sumsub.sns.geo.presentation.a r8 = (com.sumsub.sns.geo.presentation.a) r8
                    if (r8 == 0) goto L_0x00dd
                    java.lang.CharSequence r2 = r8.j()
                    if (r2 == 0) goto L_0x00dd
                    java.lang.String r9 = r2.toString()
                L_0x00dd:
                    com.sumsub.sns.core.data.model.e r2 = r14.f35099k
                    com.sumsub.sns.geo.presentation.d r6 = r14.f35096h
                    r14.f35089a = r1
                    r14.f35090b = r15
                    r14.f35091c = r5
                    r14.f35092d = r9
                    r14.f35093e = r2
                    r14.f35095g = r4
                    java.lang.String r4 = "sns_geolocation_action_continue"
                    java.lang.Object r4 = r6.getString(r4, r14)
                    if (r4 != r0) goto L_0x00f6
                    return r0
                L_0x00f6:
                    r6 = r1
                    r1 = r2
                    r2 = r9
                    r12 = r5
                    r5 = r15
                    r15 = r4
                    r4 = r12
                L_0x00fd:
                    java.lang.CharSequence r15 = (java.lang.CharSequence) r15
                    com.sumsub.sns.geo.presentation.d r7 = r14.f35096h
                    r14.f35089a = r6
                    r14.f35090b = r5
                    r14.f35091c = r4
                    r14.f35092d = r2
                    r14.f35093e = r1
                    r14.f35094f = r15
                    r14.f35095g = r3
                    java.lang.String r3 = "sns_geolocation_action_uploadDocument"
                    java.lang.Object r3 = r7.getString(r3, r14)
                    if (r3 != r0) goto L_0x0118
                    return r0
                L_0x0118:
                    r12 = r6
                    r6 = r15
                    r15 = r3
                    r3 = r4
                    r4 = r2
                    r2 = r5
                    r5 = r1
                    r1 = r12
                L_0x0120:
                    r7 = r15
                    java.lang.CharSequence r7 = (java.lang.CharSequence) r7
                    com.sumsub.sns.geo.presentation.f$d r15 = new com.sumsub.sns.geo.presentation.f$d
                    r0 = r15
                    r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                    return r15
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.geo.presentation.d.i.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/geo/presentation/f;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.geo.presentation.SNSGeoViewModel$onSendAddressDataClick$1$4", f = "SNSGeoViewModel.kt", l = {271, 272, 274}, m = "invokeSuspend")
        static final class c extends kotlin.coroutines.jvm.internal.l implements Function2<f, kotlin.coroutines.d<? super f>, Object> {

            /* renamed from: a  reason: collision with root package name */
            Object f35100a;

            /* renamed from: b  reason: collision with root package name */
            Object f35101b;

            /* renamed from: c  reason: collision with root package name */
            Object f35102c;

            /* renamed from: d  reason: collision with root package name */
            int f35103d;

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ d f35104e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ Object f35105f;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c(d dVar, Object obj, kotlin.coroutines.d<? super c> dVar2) {
                super(2, dVar2);
                this.f35104e = dVar;
                this.f35105f = obj;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull f fVar, kotlin.coroutines.d<? super f> dVar) {
                return ((c) create(fVar, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new c(this.f35104e, this.f35105f, dVar);
            }

            /* JADX WARNING: Removed duplicated region for block: B:19:0x007b  */
            /* JADX WARNING: Removed duplicated region for block: B:22:0x0090 A[RETURN] */
            /* JADX WARNING: Removed duplicated region for block: B:23:0x0091  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
                /*
                    r8 = this;
                    java.lang.Object r0 = vk.d.f()
                    int r1 = r8.f35103d
                    r2 = 3
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L_0x003a
                    if (r1 == r4) goto L_0x0036
                    if (r1 == r3) goto L_0x002e
                    if (r1 != r2) goto L_0x0026
                    java.lang.Object r0 = r8.f35102c
                    com.sumsub.sns.core.data.model.g$a r0 = (com.sumsub.sns.core.data.model.g.a) r0
                    java.lang.Object r1 = r8.f35101b
                    java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                    java.lang.Object r2 = r8.f35100a
                    java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                    sk.u.b(r9)
                    r3 = r0
                    r7 = r2
                    r2 = r1
                    r1 = r7
                    goto L_0x0094
                L_0x0026:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r0)
                    throw r9
                L_0x002e:
                    java.lang.Object r1 = r8.f35100a
                    java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                    sk.u.b(r9)
                    goto L_0x0071
                L_0x0036:
                    sk.u.b(r9)
                    goto L_0x005d
                L_0x003a:
                    sk.u.b(r9)
                    com.sumsub.sns.geo.presentation.d r9 = r8.f35104e
                    kotlin.jvm.internal.s0 r1 = kotlin.jvm.internal.s0.f39155a
                    java.lang.Object[] r1 = new java.lang.Object[r4]
                    java.lang.String r5 = r9.f35044i
                    r6 = 0
                    r1[r6] = r5
                    java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r4)
                    java.lang.String r5 = "sns_step_%s_title"
                    java.lang.String r1 = java.lang.String.format(r5, r1)
                    r8.f35103d = r4
                    java.lang.Object r9 = r9.getString(r1, r8)
                    if (r9 != r0) goto L_0x005d
                    return r0
                L_0x005d:
                    java.lang.CharSequence r9 = (java.lang.CharSequence) r9
                    com.sumsub.sns.geo.presentation.d r1 = r8.f35104e
                    r8.f35100a = r9
                    r8.f35103d = r3
                    java.lang.String r3 = "sns_geolocation_preview_subtitle"
                    java.lang.Object r1 = r1.getString(r3, r8)
                    if (r1 != r0) goto L_0x006e
                    return r0
                L_0x006e:
                    r7 = r1
                    r1 = r9
                    r9 = r7
                L_0x0071:
                    java.lang.CharSequence r9 = (java.lang.CharSequence) r9
                    java.lang.Object r3 = r8.f35105f
                    boolean r4 = sk.t.g(r3)
                    if (r4 == 0) goto L_0x007c
                    r3 = 0
                L_0x007c:
                    com.sumsub.sns.core.data.model.g$a r3 = (com.sumsub.sns.core.data.model.g.a) r3
                    com.sumsub.sns.geo.presentation.d r4 = r8.f35104e
                    r8.f35100a = r1
                    r8.f35101b = r9
                    r8.f35102c = r3
                    r8.f35103d = r2
                    java.lang.String r2 = "sns_geolocation_action_continue"
                    java.lang.Object r2 = r4.getString(r2, r8)
                    if (r2 != r0) goto L_0x0091
                    return r0
                L_0x0091:
                    r7 = r2
                    r2 = r9
                    r9 = r7
                L_0x0094:
                    r4 = r9
                    java.lang.CharSequence r4 = (java.lang.CharSequence) r4
                    com.sumsub.sns.geo.presentation.f$a r9 = new com.sumsub.sns.geo.presentation.f$a
                    r5 = 0
                    r0 = r9
                    r0.<init>(r1, r2, r3, r4, r5)
                    return r9
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.geo.presentation.d.i.c.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(d dVar, kotlin.coroutines.d<? super i> dVar2) {
            super(2, dVar2);
            this.f35087n = dVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((i) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new i(this.f35087n, dVar);
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v13, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v6, resolved type: com.sumsub.sns.geo.model.a} */
        /* JADX WARNING: Code restructure failed: missing block: B:100:0x02f1, code lost:
            if (r6 != r1) goto L_0x02f4;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:101:0x02f3, code lost:
            return r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:102:0x02f4, code lost:
            r6 = (java.lang.CharSequence) r6;
            r15 = kotlin.jvm.internal.s0.f39155a;
            r0 = java.lang.String.format("sns_data_field_%s_placeholder", java.util.Arrays.copyOf(new java.lang.Object[]{r4}, 1));
            r2.f35074a = r14;
            r2.f35075b = r13;
            r2.f35076c = r12;
            r2.f35077d = r11;
            r2.f35078e = r10;
            r2.f35079f = r9;
            r2.f35080g = r8;
            r2.f35081h = r7;
            r2.f35082i = r3;
            r2.f35083j = r5;
            r2.f35084k = r6;
            r2.f35086m = 3;
            r0 = com.sumsub.sns.geo.presentation.d.a(r10, r0, r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:103:0x0326, code lost:
            if (r0 != r1) goto L_0x0329;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:104:0x0328, code lost:
            return r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:105:0x0329, code lost:
            r15 = r12;
            r4 = r14;
            r12 = r9;
            r14 = r11;
            r9 = r3;
            r11 = r8;
            r3 = r13;
            r8 = r5;
            r13 = r10;
            r10 = r7;
            r7 = r6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:106:0x0334, code lost:
            r0 = (java.lang.CharSequence) r0;
            r2.f35074a = r4;
            r2.f35075b = r3;
            r2.f35076c = r15;
            r2.f35077d = r14;
            r2.f35078e = r13;
            r2.f35079f = r12;
            r2.f35080g = r11;
            r2.f35081h = r10;
            r2.f35082i = r9;
            r2.f35083j = r8;
            r2.f35084k = r7;
            r2.f35085l = r0;
            r2.f35086m = 4;
            r5 = com.sumsub.sns.geo.presentation.d.a(r13, "sns_data_error_fieldIsRequired", r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:107:0x0357, code lost:
            if (r5 != r1) goto L_0x035a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:108:0x0359, code lost:
            return r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:109:0x035a, code lost:
            r18 = r15;
            r15 = r14;
            r14 = r13;
            r13 = r12;
            r12 = r11;
            r19 = r10;
            r10 = r0;
            r0 = r19;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:110:0x0367, code lost:
            r5 = (java.lang.String) r5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:111:0x0369, code lost:
            if (r5 == null) goto L_0x0386;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:113:0x0373, code lost:
            if (r0.c().A() == false) goto L_0x0381;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:115:0x037d, code lost:
            if (kotlin.text.r.E(r0.d()) == false) goto L_0x0381;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:116:0x037f, code lost:
            r0 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:117:0x0381, code lost:
            r0 = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:118:0x0382, code lost:
            if (r0 == false) goto L_0x0386;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:119:0x0384, code lost:
            r11 = r5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:120:0x0386, code lost:
            r11 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:121:0x0387, code lost:
            r6 = new com.sumsub.sns.geo.presentation.a(r7, r8, r9, r10, r11);
            r8 = r12;
            r9 = r13;
            r10 = r14;
            r11 = r15;
            r12 = r18;
            r13 = r3;
            r14 = r4;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:122:0x0396, code lost:
            r0 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:123:0x0397, code lost:
            if (r0 == null) goto L_0x039c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:124:0x0399, code lost:
            r9.add(r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:125:0x039c, code lost:
            r0 = r21;
            r6 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:126:0x03a2, code lost:
            r9 = (java.util.List) r9;
            r0 = com.sumsub.sns.geo.presentation.d.b(r2.f35087n);
            r2.f35074a = r14;
            r2.f35075b = r12;
            r2.f35076c = r9;
            r2.f35077d = null;
            r2.f35078e = null;
            r2.f35079f = null;
            r2.f35080g = null;
            r2.f35081h = null;
            r2.f35082i = null;
            r2.f35083j = null;
            r2.f35084k = null;
            r2.f35085l = null;
            r2.f35086m = 5;
            r0 = r0.a(false, r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:127:0x03cb, code lost:
            if (r0 != r1) goto L_0x03ce;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:128:0x03cd, code lost:
            return r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:129:0x03ce, code lost:
            r3 = r12;
            r7 = r14;
            r19 = r1;
            r1 = r0;
            r0 = r19;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:131:0x03d9, code lost:
            if (sk.t.g(r1) == false) goto L_0x03dd;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:132:0x03db, code lost:
            r4 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:133:0x03dd, code lost:
            r4 = r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:135:0x03e0, code lost:
            if (((com.sumsub.sns.core.domain.b) r4) != null) goto L_0x03e5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:137:0x03e4, code lost:
            return kotlin.Unit.f39065a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:138:0x03e5, code lost:
            r4 = com.sumsub.sns.geo.presentation.d.c(r2.f35087n);
            r2.f35074a = r7;
            r2.f35075b = r3;
            r2.f35076c = r9;
            r2.f35077d = r1;
            r2.f35086m = 6;
            r4 = r4.c(false, r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:139:0x03fb, code lost:
            if (r4 != r0) goto L_0x03fe;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:140:0x03fd, code lost:
            return r0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:141:0x03fe, code lost:
            r8 = r9;
            r9 = r7;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:142:0x0400, code lost:
            r0 = ((com.sumsub.sns.core.data.model.e) r4).A();
            sk.u.b(r1);
            r4 = new com.sumsub.sns.core.presentation.form.model.CountriesData(r0, (com.sumsub.sns.core.domain.b) r1);
            r7 = new java.util.ArrayList();
            r0 = r8.iterator();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:144:0x041d, code lost:
            if (r0.hasNext() == false) goto L_0x042f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:145:0x041f, code lost:
            r1 = com.sumsub.sns.geo.presentation.b.a((com.sumsub.sns.geo.presentation.a) r0.next(), r4, r3);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:146:0x0429, code lost:
            if (r1 == null) goto L_0x0419;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:147:0x042b, code lost:
            r7.add(r1);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:148:0x042f, code lost:
            com.sumsub.sns.geo.a.a(com.sumsub.sns.geo.a.f34974a, "SumSubGeo", "not all required fields are ", (java.lang.Throwable) null, 4, (java.lang.Object) null);
            r0 = r2.f35087n;
            com.sumsub.sns.core.presentation.base.SNSViewModel.updateState$default(r0, false, new com.sumsub.sns.geo.presentation.d.i.b(r0, r7, r8, r9, (kotlin.coroutines.d<? super com.sumsub.sns.geo.presentation.d.i.b>) null), 1, (java.lang.Object) null);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:149:0x044d, code lost:
            return kotlin.Unit.f39065a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:150:0x044e, code lost:
            r2 = new java.util.LinkedHashMap(hl.m.d(kotlin.collections.m0.e(kotlin.collections.s.u(r7, 10)), 16));
            r0 = r7.iterator();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:152:0x046b, code lost:
            if (r0.hasNext() == false) goto L_0x0525;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:153:0x046d, code lost:
            r5 = (com.sumsub.sns.geo.model.a) r0.next();
            r6 = r5.c().q().getValue();
            r7 = r5.d();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:154:0x048d, code lost:
            if (kotlin.jvm.internal.Intrinsics.a(r6, com.sumsub.sns.core.data.model.FieldName.country.getValue()) == false) goto L_0x04c3;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:155:0x048f, code lost:
            r5 = r3.entrySet().iterator();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:157:0x049b, code lost:
            if (r5.hasNext() == false) goto L_0x04af;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:158:0x049d, code lost:
            r15 = r5.next();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:159:0x04ac, code lost:
            if (kotlin.jvm.internal.Intrinsics.a(((java.util.Map.Entry) r15).getValue(), r7) == false) goto L_0x0497;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0139, code lost:
            r2 = (com.sumsub.sns.core.data.model.e) r2;
            r3 = com.sumsub.sns.core.data.model.f.a(r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:160:0x04af, code lost:
            r15 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:161:0x04b0, code lost:
            r15 = (java.util.Map.Entry) r15;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:162:0x04b2, code lost:
            if (r15 == null) goto L_0x04be;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:163:0x04b4, code lost:
            r5 = (java.lang.String) r15.getKey();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:164:0x04ba, code lost:
            if (r5 != null) goto L_0x04bd;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:165:0x04bd, code lost:
            r7 = r5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:166:0x04be, code lost:
            r5 = sk.y.a(r6, r7);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:168:0x04cd, code lost:
            if (kotlin.jvm.internal.Intrinsics.a(r6, com.sumsub.sns.core.data.model.FieldName.state.getValue()) == false) goto L_0x0514;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:169:0x04cf, code lost:
            r7 = r4.get(r8);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:16:0x013f, code lost:
            if (r3 != null) goto L_0x0145;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:170:0x04d5, code lost:
            if (r7 == null) goto L_0x050b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:171:0x04d7, code lost:
            r7 = r7.entrySet();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:172:0x04db, code lost:
            if (r7 == null) goto L_0x050b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:173:0x04dd, code lost:
            r7 = r7.iterator();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:175:0x04e5, code lost:
            if (r7.hasNext() == false) goto L_0x04fd;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:176:0x04e7, code lost:
            r15 = r7.next();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:177:0x04fa, code lost:
            if (kotlin.jvm.internal.Intrinsics.a(((java.util.Map.Entry) r15).getValue(), r5.d()) == false) goto L_0x04e1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:178:0x04fd, code lost:
            r15 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:179:0x04fe, code lost:
            r15 = (java.util.Map.Entry) r15;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x0141, code lost:
            r3 = kotlin.collections.n0.i();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:180:0x0500, code lost:
            if (r15 == null) goto L_0x050b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:181:0x0502, code lost:
            r7 = (java.lang.String) r15.getKey();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:182:0x0508, code lost:
            if (r7 == null) goto L_0x050b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:183:0x050b, code lost:
            r7 = r5.d();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:184:0x050f, code lost:
            r5 = sk.y.a(r6, r7);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:185:0x0514, code lost:
            r5 = sk.y.a(r6, r7);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:186:0x0518, code lost:
            r2.put(r5.c(), r5.d());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:187:0x0525, code lost:
            r5 = r21;
            r0 = com.sumsub.sns.geo.presentation.d.f(r5.f35087n);
            r5.f35086m = 7;
            r0 = r0.a(r2, r5);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:188:0x0534, code lost:
            if (r0 != r1) goto L_0x0537;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:189:0x0536, code lost:
            return r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x0145, code lost:
            r4 = r2.t();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:190:0x0537, code lost:
            r1 = r0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:192:0x053c, code lost:
            if (sk.t.h(r1) == false) goto L_0x0555;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:193:0x053e, code lost:
            com.sumsub.sns.geo.presentation.d.a(r5.f35087n, kotlin.collections.r.j());
            r0 = r5.f35087n;
            com.sumsub.sns.core.presentation.base.SNSViewModel.updateState$default(r0, false, new com.sumsub.sns.geo.presentation.d.i.c(r0, r1, (kotlin.coroutines.d<? super com.sumsub.sns.geo.presentation.d.i.c>) null), 1, (java.lang.Object) null);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:194:0x0555, code lost:
            com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r5.f35087n, (java.lang.Exception) sk.t.e(r1), (java.lang.Object) null, 2, (java.lang.Object) null);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:196:0x0564, code lost:
            return kotlin.Unit.f39065a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x0149, code lost:
            if (r4 != null) goto L_0x014f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x014b, code lost:
            r4 = kotlin.collections.n0.i();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x014f, code lost:
            r7 = com.sumsub.sns.geo.presentation.d.a(r0.f35087n);
            r8 = r7.iterator();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x015d, code lost:
            if (r8.hasNext() == false) goto L_0x0178;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x015f, code lost:
            r9 = r8.next();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x0170, code lost:
            if (((com.sumsub.sns.geo.model.a) r9).c().q() != com.sumsub.sns.core.data.model.FieldName.country) goto L_0x0174;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x0172, code lost:
            r10 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x0174, code lost:
            r10 = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x0175, code lost:
            if (r10 == false) goto L_0x0159;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:29:0x0178, code lost:
            r9 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:30:0x0179, code lost:
            r9 = (com.sumsub.sns.geo.model.a) r9;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:31:0x017b, code lost:
            if (r9 == null) goto L_0x0182;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:32:0x017d, code lost:
            r8 = r9.d();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:33:0x0182, code lost:
            r8 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:34:0x0183, code lost:
            r9 = r3.entrySet().iterator();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:36:0x018f, code lost:
            if (r9.hasNext() == false) goto L_0x01a3;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:37:0x0191, code lost:
            r10 = r9.next();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:38:0x01a0, code lost:
            if (kotlin.jvm.internal.Intrinsics.a(((java.util.Map.Entry) r10).getValue(), r8) == false) goto L_0x018b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:39:0x01a3, code lost:
            r10 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:40:0x01a4, code lost:
            r10 = (java.util.Map.Entry) r10;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:41:0x01a6, code lost:
            if (r10 == null) goto L_0x01af;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:42:0x01a8, code lost:
            r8 = (java.lang.String) r10.getKey();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:43:0x01af, code lost:
            r8 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:44:0x01b0, code lost:
            com.sumsub.sns.geo.a.a(com.sumsub.sns.geo.a.f34974a, "SumSubGeo", "check required fields...", (java.lang.Throwable) null, 4, (java.lang.Object) null);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:45:0x01c0, code lost:
            if (r7.isEmpty() == false) goto L_0x01c3;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:46:0x01c3, code lost:
            r9 = r7.iterator();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:48:0x01cb, code lost:
            if (r9.hasNext() == false) goto L_0x01ee;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:49:0x01cd, code lost:
            r10 = (com.sumsub.sns.geo.model.a) r9.next();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:50:0x01db, code lost:
            if (r10.c().A() == false) goto L_0x01e9;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:52:0x01e5, code lost:
            if (kotlin.text.r.E(r10.d()) == false) goto L_0x01e9;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:53:0x01e7, code lost:
            r10 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:54:0x01e9, code lost:
            r10 = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:55:0x01ea, code lost:
            if (r10 == false) goto L_0x01c7;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:56:0x01ec, code lost:
            r9 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:57:0x01ee, code lost:
            r9 = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:58:0x01ef, code lost:
            if (r9 == false) goto L_0x044e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:59:0x01f1, code lost:
            r9 = r0.f35087n;
            r10 = new java.util.ArrayList();
            r14 = r2;
            r13 = r3;
            r12 = r4;
            r11 = r8;
            r2 = r0;
            r8 = r7.iterator();
            r19 = r10;
            r10 = r9;
            r9 = r19;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:61:0x020b, code lost:
            if (r8.hasNext() == false) goto L_0x03a2;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:62:0x020d, code lost:
            r7 = r8.next();
            r3 = r7.c();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:63:0x021a, code lost:
            if ((r3 instanceof com.sumsub.sns.core.data.model.h.d) == false) goto L_0x021d;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:64:0x021d, code lost:
            r3 = r6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:65:0x021e, code lost:
            if (r3 == null) goto L_0x0396;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:66:0x0220, code lost:
            r4 = r3.q();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:67:0x0224, code lost:
            if (r4 != null) goto L_0x0228;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:69:0x0232, code lost:
            if (r7.c().q() != com.sumsub.sns.core.data.model.FieldName.country) goto L_0x026a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:70:0x0234, code lost:
            r3 = r13.entrySet().iterator();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:72:0x0240, code lost:
            if (r3.hasNext() == false) goto L_0x025c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:73:0x0242, code lost:
            r15 = r3.next();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:74:0x0256, code lost:
            if (kotlin.jvm.internal.Intrinsics.a(((java.util.Map.Entry) r15).getValue(), r7.d()) == false) goto L_0x0259;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:76:0x025c, code lost:
            r15 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:77:0x025d, code lost:
            r15 = (java.util.Map.Entry) r15;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:78:0x025f, code lost:
            if (r15 == null) goto L_0x0268;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:79:0x0261, code lost:
            r3 = (java.lang.String) r15.getKey();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:80:0x0268, code lost:
            r3 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:82:0x0274, code lost:
            if (r7.c().q() != com.sumsub.sns.core.data.model.FieldName.state) goto L_0x02b6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:83:0x0276, code lost:
            r3 = r12.get(r11);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:84:0x027c, code lost:
            if (r3 == null) goto L_0x02b1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:85:0x027e, code lost:
            r3 = r3.entrySet();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:86:0x0282, code lost:
            if (r3 == null) goto L_0x02b1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:87:0x0284, code lost:
            r3 = r3.iterator();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:89:0x028c, code lost:
            if (r3.hasNext() == false) goto L_0x02a4;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:8:0x009a, code lost:
            r20 = r9;
            r9 = r7;
            r7 = r8;
            r8 = r20;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:90:0x028e, code lost:
            r5 = r3.next();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:91:0x02a1, code lost:
            if (kotlin.jvm.internal.Intrinsics.a(((java.util.Map.Entry) r5).getValue(), r7.d()) == false) goto L_0x0288;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:92:0x02a4, code lost:
            r5 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:93:0x02a5, code lost:
            r5 = (java.util.Map.Entry) r5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:94:0x02a7, code lost:
            if (r5 == null) goto L_0x02b1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:95:0x02a9, code lost:
            r3 = (java.lang.String) r5.getKey();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:96:0x02af, code lost:
            if (r3 != null) goto L_0x02ba;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:97:0x02b1, code lost:
            r3 = r7.d();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:98:0x02b6, code lost:
            r3 = r7.d();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:99:0x02ba, code lost:
            r5 = r7.c();
            r6 = kotlin.jvm.internal.s0.f39155a;
            r6 = java.lang.String.format("sns_data_field_%s", java.util.Arrays.copyOf(new java.lang.Object[]{r4}, 1));
            r2.f35074a = r14;
            r2.f35075b = r13;
            r2.f35076c = r12;
            r2.f35077d = r11;
            r2.f35078e = r10;
            r2.f35079f = r9;
            r2.f35080g = r8;
            r2.f35081h = r7;
            r2.f35082i = r4;
            r2.f35083j = r3;
            r2.f35084k = r5;
            r2.f35085l = null;
            r2.f35086m = 2;
            r6 = com.sumsub.sns.geo.presentation.d.a(r10, r6, r2);
         */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r22) {
            /*
                r21 = this;
                r0 = r21
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.f35086m
                r5 = 0
                r6 = 0
                switch(r2) {
                    case 0: goto L_0x011c;
                    case 1: goto L_0x0116;
                    case 2: goto L_0x00e1;
                    case 3: goto L_0x00a2;
                    case 4: goto L_0x0059;
                    case 5: goto L_0x003c;
                    case 6: goto L_0x0024;
                    case 7: goto L_0x0016;
                    default: goto L_0x000d;
                }
            L_0x000d:
                r5 = r0
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L_0x0016:
                sk.u.b(r22)
                r1 = r22
                sk.t r1 = (sk.t) r1
                java.lang.Object r1 = r1.j()
                r5 = r0
                goto L_0x0538
            L_0x0024:
                java.lang.Object r1 = r0.f35077d
                java.lang.Object r2 = r0.f35076c
                java.util.List r2 = (java.util.List) r2
                java.lang.Object r3 = r0.f35075b
                java.util.Map r3 = (java.util.Map) r3
                java.lang.Object r7 = r0.f35074a
                com.sumsub.sns.core.data.model.e r7 = (com.sumsub.sns.core.data.model.e) r7
                sk.u.b(r22)
                r4 = r22
                r8 = r2
                r9 = r7
                r2 = r0
                goto L_0x0400
            L_0x003c:
                java.lang.Object r2 = r0.f35076c
                java.util.List r2 = (java.util.List) r2
                java.lang.Object r3 = r0.f35075b
                java.util.Map r3 = (java.util.Map) r3
                java.lang.Object r7 = r0.f35074a
                com.sumsub.sns.core.data.model.e r7 = (com.sumsub.sns.core.data.model.e) r7
                sk.u.b(r22)
                r8 = r22
                sk.t r8 = (sk.t) r8
                java.lang.Object r8 = r8.j()
                r9 = r2
                r2 = r0
                r0 = r1
                r1 = r8
                goto L_0x03d5
            L_0x0059:
                java.lang.Object r2 = r0.f35085l
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                java.lang.Object r7 = r0.f35084k
                java.lang.CharSequence r7 = (java.lang.CharSequence) r7
                java.lang.Object r8 = r0.f35083j
                com.sumsub.sns.core.data.model.h$d r8 = (com.sumsub.sns.core.data.model.h.d) r8
                java.lang.Object r9 = r0.f35082i
                java.lang.CharSequence r9 = (java.lang.CharSequence) r9
                java.lang.Object r10 = r0.f35081h
                com.sumsub.sns.geo.model.a r10 = (com.sumsub.sns.geo.model.a) r10
                java.lang.Object r11 = r0.f35080g
                java.util.Iterator r11 = (java.util.Iterator) r11
                java.lang.Object r12 = r0.f35079f
                java.util.Collection r12 = (java.util.Collection) r12
                java.lang.Object r13 = r0.f35078e
                com.sumsub.sns.geo.presentation.d r13 = (com.sumsub.sns.geo.presentation.d) r13
                java.lang.Object r14 = r0.f35077d
                java.lang.String r14 = (java.lang.String) r14
                java.lang.Object r15 = r0.f35076c
                java.util.Map r15 = (java.util.Map) r15
                java.lang.Object r3 = r0.f35075b
                java.util.Map r3 = (java.util.Map) r3
                java.lang.Object r4 = r0.f35074a
                com.sumsub.sns.core.data.model.e r4 = (com.sumsub.sns.core.data.model.e) r4
                sk.u.b(r22)
                r5 = r22
                r18 = r15
                r15 = r14
                r14 = r13
                r13 = r12
                r12 = r11
                r19 = r2
                r2 = r0
                r0 = r10
                r10 = r19
            L_0x009a:
                r20 = r9
                r9 = r7
                r7 = r8
                r8 = r20
                goto L_0x0367
            L_0x00a2:
                java.lang.Object r2 = r0.f35084k
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                java.lang.Object r3 = r0.f35083j
                com.sumsub.sns.core.data.model.h$d r3 = (com.sumsub.sns.core.data.model.h.d) r3
                java.lang.Object r4 = r0.f35082i
                java.lang.CharSequence r4 = (java.lang.CharSequence) r4
                java.lang.Object r7 = r0.f35081h
                com.sumsub.sns.geo.model.a r7 = (com.sumsub.sns.geo.model.a) r7
                java.lang.Object r8 = r0.f35080g
                java.util.Iterator r8 = (java.util.Iterator) r8
                java.lang.Object r9 = r0.f35079f
                java.util.Collection r9 = (java.util.Collection) r9
                java.lang.Object r10 = r0.f35078e
                com.sumsub.sns.geo.presentation.d r10 = (com.sumsub.sns.geo.presentation.d) r10
                java.lang.Object r11 = r0.f35077d
                java.lang.String r11 = (java.lang.String) r11
                java.lang.Object r12 = r0.f35076c
                java.util.Map r12 = (java.util.Map) r12
                java.lang.Object r13 = r0.f35075b
                java.util.Map r13 = (java.util.Map) r13
                java.lang.Object r14 = r0.f35074a
                com.sumsub.sns.core.data.model.e r14 = (com.sumsub.sns.core.data.model.e) r14
                sk.u.b(r22)
                r15 = r12
                r12 = r9
                r9 = r4
                r4 = r14
                r14 = r11
                r11 = r8
                r8 = r3
                r3 = r13
                r13 = r10
                r10 = r7
                r7 = r2
                r2 = r0
                r0 = r22
                goto L_0x0334
            L_0x00e1:
                java.lang.Object r2 = r0.f35084k
                com.sumsub.sns.core.data.model.h$d r2 = (com.sumsub.sns.core.data.model.h.d) r2
                java.lang.Object r3 = r0.f35083j
                java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                java.lang.Object r4 = r0.f35082i
                com.sumsub.sns.core.data.model.FieldName r4 = (com.sumsub.sns.core.data.model.FieldName) r4
                java.lang.Object r7 = r0.f35081h
                com.sumsub.sns.geo.model.a r7 = (com.sumsub.sns.geo.model.a) r7
                java.lang.Object r8 = r0.f35080g
                java.util.Iterator r8 = (java.util.Iterator) r8
                java.lang.Object r9 = r0.f35079f
                java.util.Collection r9 = (java.util.Collection) r9
                java.lang.Object r10 = r0.f35078e
                com.sumsub.sns.geo.presentation.d r10 = (com.sumsub.sns.geo.presentation.d) r10
                java.lang.Object r11 = r0.f35077d
                java.lang.String r11 = (java.lang.String) r11
                java.lang.Object r12 = r0.f35076c
                java.util.Map r12 = (java.util.Map) r12
                java.lang.Object r13 = r0.f35075b
                java.util.Map r13 = (java.util.Map) r13
                java.lang.Object r14 = r0.f35074a
                com.sumsub.sns.core.data.model.e r14 = (com.sumsub.sns.core.data.model.e) r14
                sk.u.b(r22)
                r6 = r22
                r5 = r2
                r2 = r0
                goto L_0x02f4
            L_0x0116:
                sk.u.b(r22)
                r2 = r22
                goto L_0x0139
            L_0x011c:
                sk.u.b(r22)
                com.sumsub.sns.geo.presentation.d r2 = r0.f35087n
                com.sumsub.sns.geo.presentation.d$i$a r3 = new com.sumsub.sns.geo.presentation.d$i$a
                r3.<init>(r6)
                r4 = 1
                com.sumsub.sns.core.presentation.base.SNSViewModel.updateState$default(r2, r5, r3, r4, r6)
                com.sumsub.sns.geo.presentation.d r2 = r0.f35087n
                com.sumsub.sns.core.data.source.dynamic.b r2 = r2.f35036a
                r0.f35086m = r4
                java.lang.Object r2 = r2.c(r5, r0)
                if (r2 != r1) goto L_0x0139
                return r1
            L_0x0139:
                com.sumsub.sns.core.data.model.e r2 = (com.sumsub.sns.core.data.model.e) r2
                java.util.Map r3 = com.sumsub.sns.core.data.model.f.a((com.sumsub.sns.core.data.model.e) r2)
                if (r3 != 0) goto L_0x0145
                java.util.Map r3 = kotlin.collections.n0.i()
            L_0x0145:
                java.util.Map r4 = r2.t()
                if (r4 != 0) goto L_0x014f
                java.util.Map r4 = kotlin.collections.n0.i()
            L_0x014f:
                com.sumsub.sns.geo.presentation.d r7 = r0.f35087n
                java.util.List r7 = r7.a()
                java.util.Iterator r8 = r7.iterator()
            L_0x0159:
                boolean r9 = r8.hasNext()
                if (r9 == 0) goto L_0x0178
                java.lang.Object r9 = r8.next()
                r10 = r9
                com.sumsub.sns.geo.model.a r10 = (com.sumsub.sns.geo.model.a) r10
                com.sumsub.sns.core.data.model.h$d r10 = r10.c()
                com.sumsub.sns.core.data.model.FieldName r10 = r10.q()
                com.sumsub.sns.core.data.model.FieldName r11 = com.sumsub.sns.core.data.model.FieldName.country
                if (r10 != r11) goto L_0x0174
                r10 = 1
                goto L_0x0175
            L_0x0174:
                r10 = 0
            L_0x0175:
                if (r10 == 0) goto L_0x0159
                goto L_0x0179
            L_0x0178:
                r9 = r6
            L_0x0179:
                com.sumsub.sns.geo.model.a r9 = (com.sumsub.sns.geo.model.a) r9
                if (r9 == 0) goto L_0x0182
                java.lang.String r8 = r9.d()
                goto L_0x0183
            L_0x0182:
                r8 = r6
            L_0x0183:
                java.util.Set r9 = r3.entrySet()
                java.util.Iterator r9 = r9.iterator()
            L_0x018b:
                boolean r10 = r9.hasNext()
                if (r10 == 0) goto L_0x01a3
                java.lang.Object r10 = r9.next()
                r11 = r10
                java.util.Map$Entry r11 = (java.util.Map.Entry) r11
                java.lang.Object r11 = r11.getValue()
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r11, r8)
                if (r11 == 0) goto L_0x018b
                goto L_0x01a4
            L_0x01a3:
                r10 = r6
            L_0x01a4:
                java.util.Map$Entry r10 = (java.util.Map.Entry) r10
                if (r10 == 0) goto L_0x01af
                java.lang.Object r8 = r10.getKey()
                java.lang.String r8 = (java.lang.String) r8
                goto L_0x01b0
            L_0x01af:
                r8 = r6
            L_0x01b0:
                com.sumsub.sns.geo.a r9 = com.sumsub.sns.geo.a.f34974a
                r12 = 0
                r13 = 4
                r14 = 0
                java.lang.String r10 = "SumSubGeo"
                java.lang.String r11 = "check required fields..."
                com.sumsub.sns.geo.a.a(r9, r10, r11, r12, r13, r14)
                boolean r9 = r7.isEmpty()
                if (r9 == 0) goto L_0x01c3
                goto L_0x01ee
            L_0x01c3:
                java.util.Iterator r9 = r7.iterator()
            L_0x01c7:
                boolean r10 = r9.hasNext()
                if (r10 == 0) goto L_0x01ee
                java.lang.Object r10 = r9.next()
                com.sumsub.sns.geo.model.a r10 = (com.sumsub.sns.geo.model.a) r10
                com.sumsub.sns.core.data.model.h$d r11 = r10.c()
                boolean r11 = r11.A()
                if (r11 == 0) goto L_0x01e9
                java.lang.String r10 = r10.d()
                boolean r10 = kotlin.text.r.E(r10)
                if (r10 == 0) goto L_0x01e9
                r10 = 1
                goto L_0x01ea
            L_0x01e9:
                r10 = 0
            L_0x01ea:
                if (r10 == 0) goto L_0x01c7
                r9 = 1
                goto L_0x01ef
            L_0x01ee:
                r9 = 0
            L_0x01ef:
                if (r9 == 0) goto L_0x044e
                com.sumsub.sns.geo.presentation.d r9 = r0.f35087n
                java.util.ArrayList r10 = new java.util.ArrayList
                r10.<init>()
                java.util.Iterator r7 = r7.iterator()
                r14 = r2
                r13 = r3
                r12 = r4
                r11 = r8
                r2 = r0
                r8 = r7
                r19 = r10
                r10 = r9
                r9 = r19
            L_0x0207:
                boolean r3 = r8.hasNext()
                if (r3 == 0) goto L_0x03a2
                java.lang.Object r3 = r8.next()
                r7 = r3
                com.sumsub.sns.geo.model.a r7 = (com.sumsub.sns.geo.model.a) r7
                com.sumsub.sns.core.data.model.h$d r3 = r7.c()
                boolean r4 = r3 instanceof com.sumsub.sns.core.data.model.h.d
                if (r4 == 0) goto L_0x021d
                goto L_0x021e
            L_0x021d:
                r3 = r6
            L_0x021e:
                if (r3 == 0) goto L_0x0396
                com.sumsub.sns.core.data.model.FieldName r4 = r3.q()
                if (r4 != 0) goto L_0x0228
                goto L_0x0396
            L_0x0228:
                com.sumsub.sns.core.data.model.h$d r3 = r7.c()
                com.sumsub.sns.core.data.model.FieldName r3 = r3.q()
                com.sumsub.sns.core.data.model.FieldName r15 = com.sumsub.sns.core.data.model.FieldName.country
                if (r3 != r15) goto L_0x026a
                java.util.Set r3 = r13.entrySet()
                java.util.Iterator r3 = r3.iterator()
            L_0x023c:
                boolean r15 = r3.hasNext()
                if (r15 == 0) goto L_0x025c
                java.lang.Object r15 = r3.next()
                r17 = r15
                java.util.Map$Entry r17 = (java.util.Map.Entry) r17
                java.lang.Object r6 = r17.getValue()
                java.lang.String r5 = r7.d()
                boolean r5 = kotlin.jvm.internal.Intrinsics.a(r6, r5)
                if (r5 == 0) goto L_0x0259
                goto L_0x025d
            L_0x0259:
                r5 = 0
                r6 = 0
                goto L_0x023c
            L_0x025c:
                r15 = 0
            L_0x025d:
                java.util.Map$Entry r15 = (java.util.Map.Entry) r15
                if (r15 == 0) goto L_0x0268
                java.lang.Object r3 = r15.getKey()
                java.lang.String r3 = (java.lang.String) r3
                goto L_0x02ba
            L_0x0268:
                r3 = 0
                goto L_0x02ba
            L_0x026a:
                com.sumsub.sns.core.data.model.h$d r3 = r7.c()
                com.sumsub.sns.core.data.model.FieldName r3 = r3.q()
                com.sumsub.sns.core.data.model.FieldName r5 = com.sumsub.sns.core.data.model.FieldName.state
                if (r3 != r5) goto L_0x02b6
                java.lang.Object r3 = r12.get(r11)
                java.util.Map r3 = (java.util.Map) r3
                if (r3 == 0) goto L_0x02b1
                java.util.Set r3 = r3.entrySet()
                if (r3 == 0) goto L_0x02b1
                java.util.Iterator r3 = r3.iterator()
            L_0x0288:
                boolean r5 = r3.hasNext()
                if (r5 == 0) goto L_0x02a4
                java.lang.Object r5 = r3.next()
                r6 = r5
                java.util.Map$Entry r6 = (java.util.Map.Entry) r6
                java.lang.Object r6 = r6.getValue()
                java.lang.String r15 = r7.d()
                boolean r6 = kotlin.jvm.internal.Intrinsics.a(r6, r15)
                if (r6 == 0) goto L_0x0288
                goto L_0x02a5
            L_0x02a4:
                r5 = 0
            L_0x02a5:
                java.util.Map$Entry r5 = (java.util.Map.Entry) r5
                if (r5 == 0) goto L_0x02b1
                java.lang.Object r3 = r5.getKey()
                java.lang.String r3 = (java.lang.String) r3
                if (r3 != 0) goto L_0x02ba
            L_0x02b1:
                java.lang.String r3 = r7.d()
                goto L_0x02ba
            L_0x02b6:
                java.lang.String r3 = r7.d()
            L_0x02ba:
                com.sumsub.sns.core.data.model.h$d r5 = r7.c()
                kotlin.jvm.internal.s0 r6 = kotlin.jvm.internal.s0.f39155a
                r6 = 1
                java.lang.Object[] r15 = new java.lang.Object[r6]
                r16 = 0
                r15[r16] = r4
                java.lang.Object[] r15 = java.util.Arrays.copyOf(r15, r6)
                java.lang.String r6 = "sns_data_field_%s"
                java.lang.String r6 = java.lang.String.format(r6, r15)
                r2.f35074a = r14
                r2.f35075b = r13
                r2.f35076c = r12
                r2.f35077d = r11
                r2.f35078e = r10
                r2.f35079f = r9
                r2.f35080g = r8
                r2.f35081h = r7
                r2.f35082i = r4
                r2.f35083j = r3
                r2.f35084k = r5
                r15 = 0
                r2.f35085l = r15
                r15 = 2
                r2.f35086m = r15
                java.lang.Object r6 = r10.getString(r6, r2)
                if (r6 != r1) goto L_0x02f4
                return r1
            L_0x02f4:
                java.lang.CharSequence r6 = (java.lang.CharSequence) r6
                kotlin.jvm.internal.s0 r15 = kotlin.jvm.internal.s0.f39155a
                r15 = 1
                java.lang.Object[] r0 = new java.lang.Object[r15]
                r16 = 0
                r0[r16] = r4
                java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r15)
                java.lang.String r4 = "sns_data_field_%s_placeholder"
                java.lang.String r0 = java.lang.String.format(r4, r0)
                r2.f35074a = r14
                r2.f35075b = r13
                r2.f35076c = r12
                r2.f35077d = r11
                r2.f35078e = r10
                r2.f35079f = r9
                r2.f35080g = r8
                r2.f35081h = r7
                r2.f35082i = r3
                r2.f35083j = r5
                r2.f35084k = r6
                r4 = 3
                r2.f35086m = r4
                java.lang.Object r0 = r10.getString(r0, r2)
                if (r0 != r1) goto L_0x0329
                return r1
            L_0x0329:
                r15 = r12
                r4 = r14
                r12 = r9
                r14 = r11
                r9 = r3
                r11 = r8
                r3 = r13
                r8 = r5
                r13 = r10
                r10 = r7
                r7 = r6
            L_0x0334:
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                r2.f35074a = r4
                r2.f35075b = r3
                r2.f35076c = r15
                r2.f35077d = r14
                r2.f35078e = r13
                r2.f35079f = r12
                r2.f35080g = r11
                r2.f35081h = r10
                r2.f35082i = r9
                r2.f35083j = r8
                r2.f35084k = r7
                r2.f35085l = r0
                r5 = 4
                r2.f35086m = r5
                java.lang.String r5 = "sns_data_error_fieldIsRequired"
                java.lang.Object r5 = r13.getString(r5, r2)
                if (r5 != r1) goto L_0x035a
                return r1
            L_0x035a:
                r18 = r15
                r15 = r14
                r14 = r13
                r13 = r12
                r12 = r11
                r19 = r10
                r10 = r0
                r0 = r19
                goto L_0x009a
            L_0x0367:
                java.lang.String r5 = (java.lang.String) r5
                if (r5 == 0) goto L_0x0386
                com.sumsub.sns.core.data.model.h$d r6 = r0.c()
                boolean r6 = r6.A()
                if (r6 == 0) goto L_0x0381
                java.lang.String r0 = r0.d()
                boolean r0 = kotlin.text.r.E(r0)
                if (r0 == 0) goto L_0x0381
                r0 = 1
                goto L_0x0382
            L_0x0381:
                r0 = 0
            L_0x0382:
                if (r0 == 0) goto L_0x0386
                r11 = r5
                goto L_0x0387
            L_0x0386:
                r11 = 0
            L_0x0387:
                com.sumsub.sns.geo.presentation.a r0 = new com.sumsub.sns.geo.presentation.a
                r6 = r0
                r6.<init>(r7, r8, r9, r10, r11)
                r8 = r12
                r9 = r13
                r10 = r14
                r11 = r15
                r12 = r18
                r13 = r3
                r14 = r4
                goto L_0x0397
            L_0x0396:
                r0 = 0
            L_0x0397:
                if (r0 == 0) goto L_0x039c
                r9.add(r0)
            L_0x039c:
                r0 = r21
                r5 = 0
                r6 = 0
                goto L_0x0207
            L_0x03a2:
                java.util.List r9 = (java.util.List) r9
                com.sumsub.sns.geo.presentation.d r0 = r2.f35087n
                com.sumsub.sns.core.domain.a r0 = r0.f35040e
                r2.f35074a = r14
                r2.f35075b = r12
                r2.f35076c = r9
                r3 = 0
                r2.f35077d = r3
                r2.f35078e = r3
                r2.f35079f = r3
                r2.f35080g = r3
                r2.f35081h = r3
                r2.f35082i = r3
                r2.f35083j = r3
                r2.f35084k = r3
                r2.f35085l = r3
                r3 = 5
                r2.f35086m = r3
                r3 = 0
                java.lang.Object r0 = r0.a(r3, r2)
                if (r0 != r1) goto L_0x03ce
                return r1
            L_0x03ce:
                r3 = r12
                r7 = r14
                r19 = r1
                r1 = r0
                r0 = r19
            L_0x03d5:
                boolean r4 = sk.t.g(r1)
                if (r4 == 0) goto L_0x03dd
                r4 = 0
                goto L_0x03de
            L_0x03dd:
                r4 = r1
            L_0x03de:
                com.sumsub.sns.core.domain.b r4 = (com.sumsub.sns.core.domain.b) r4
                if (r4 != 0) goto L_0x03e5
                kotlin.Unit r0 = kotlin.Unit.f39065a
                return r0
            L_0x03e5:
                com.sumsub.sns.geo.presentation.d r4 = r2.f35087n
                com.sumsub.sns.core.data.source.dynamic.b r4 = r4.f35036a
                r2.f35074a = r7
                r2.f35075b = r3
                r2.f35076c = r9
                r2.f35077d = r1
                r5 = 6
                r2.f35086m = r5
                r5 = 0
                java.lang.Object r4 = r4.c(r5, r2)
                if (r4 != r0) goto L_0x03fe
                return r0
            L_0x03fe:
                r8 = r9
                r9 = r7
            L_0x0400:
                com.sumsub.sns.core.data.model.e r4 = (com.sumsub.sns.core.data.model.e) r4
                java.util.Map r0 = r4.A()
                sk.u.b(r1)
                com.sumsub.sns.core.domain.b r1 = (com.sumsub.sns.core.domain.b) r1
                com.sumsub.sns.core.presentation.form.model.CountriesData r4 = new com.sumsub.sns.core.presentation.form.model.CountriesData
                r4.<init>(r0, r1)
                java.util.ArrayList r7 = new java.util.ArrayList
                r7.<init>()
                java.util.Iterator r0 = r8.iterator()
            L_0x0419:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L_0x042f
                java.lang.Object r1 = r0.next()
                com.sumsub.sns.geo.presentation.a r1 = (com.sumsub.sns.geo.presentation.a) r1
                com.sumsub.sns.core.presentation.form.model.FormItem r1 = com.sumsub.sns.geo.presentation.b.a(r1, r4, r3)
                if (r1 == 0) goto L_0x0419
                r7.add(r1)
                goto L_0x0419
            L_0x042f:
                com.sumsub.sns.geo.a r10 = com.sumsub.sns.geo.a.f34974a
                r13 = 0
                r14 = 4
                r15 = 0
                java.lang.String r11 = "SumSubGeo"
                java.lang.String r12 = "not all required fields are "
                com.sumsub.sns.geo.a.a(r10, r11, r12, r13, r14, r15)
                com.sumsub.sns.geo.presentation.d r0 = r2.f35087n
                com.sumsub.sns.geo.presentation.d$i$b r1 = new com.sumsub.sns.geo.presentation.d$i$b
                r10 = 0
                r5 = r1
                r6 = r0
                r5.<init>(r6, r7, r8, r9, r10)
                r2 = 1
                r3 = 0
                r4 = 0
                com.sumsub.sns.core.presentation.base.SNSViewModel.updateState$default(r0, r3, r1, r2, r4)
                kotlin.Unit r0 = kotlin.Unit.f39065a
                return r0
            L_0x044e:
                r0 = 10
                int r0 = kotlin.collections.s.u(r7, r0)
                int r0 = kotlin.collections.m0.e(r0)
                r2 = 16
                int r0 = hl.m.d(r0, r2)
                java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
                r2.<init>(r0)
                java.util.Iterator r0 = r7.iterator()
            L_0x0467:
                boolean r5 = r0.hasNext()
                if (r5 == 0) goto L_0x0525
                java.lang.Object r5 = r0.next()
                com.sumsub.sns.geo.model.a r5 = (com.sumsub.sns.geo.model.a) r5
                com.sumsub.sns.core.data.model.h$d r6 = r5.c()
                com.sumsub.sns.core.data.model.FieldName r6 = r6.q()
                java.lang.String r6 = r6.getValue()
                java.lang.String r7 = r5.d()
                com.sumsub.sns.core.data.model.FieldName r9 = com.sumsub.sns.core.data.model.FieldName.country
                java.lang.String r9 = r9.getValue()
                boolean r9 = kotlin.jvm.internal.Intrinsics.a(r6, r9)
                if (r9 == 0) goto L_0x04c3
                java.util.Set r5 = r3.entrySet()
                java.util.Iterator r5 = r5.iterator()
            L_0x0497:
                boolean r9 = r5.hasNext()
                if (r9 == 0) goto L_0x04af
                java.lang.Object r15 = r5.next()
                r9 = r15
                java.util.Map$Entry r9 = (java.util.Map.Entry) r9
                java.lang.Object r9 = r9.getValue()
                boolean r9 = kotlin.jvm.internal.Intrinsics.a(r9, r7)
                if (r9 == 0) goto L_0x0497
                goto L_0x04b0
            L_0x04af:
                r15 = 0
            L_0x04b0:
                java.util.Map$Entry r15 = (java.util.Map.Entry) r15
                if (r15 == 0) goto L_0x04be
                java.lang.Object r5 = r15.getKey()
                java.lang.String r5 = (java.lang.String) r5
                if (r5 != 0) goto L_0x04bd
                goto L_0x04be
            L_0x04bd:
                r7 = r5
            L_0x04be:
                kotlin.Pair r5 = sk.y.a(r6, r7)
                goto L_0x0518
            L_0x04c3:
                com.sumsub.sns.core.data.model.FieldName r9 = com.sumsub.sns.core.data.model.FieldName.state
                java.lang.String r9 = r9.getValue()
                boolean r9 = kotlin.jvm.internal.Intrinsics.a(r6, r9)
                if (r9 == 0) goto L_0x0514
                java.lang.Object r7 = r4.get(r8)
                java.util.Map r7 = (java.util.Map) r7
                if (r7 == 0) goto L_0x050b
                java.util.Set r7 = r7.entrySet()
                if (r7 == 0) goto L_0x050b
                java.util.Iterator r7 = r7.iterator()
            L_0x04e1:
                boolean r9 = r7.hasNext()
                if (r9 == 0) goto L_0x04fd
                java.lang.Object r15 = r7.next()
                r9 = r15
                java.util.Map$Entry r9 = (java.util.Map.Entry) r9
                java.lang.Object r9 = r9.getValue()
                java.lang.String r10 = r5.d()
                boolean r9 = kotlin.jvm.internal.Intrinsics.a(r9, r10)
                if (r9 == 0) goto L_0x04e1
                goto L_0x04fe
            L_0x04fd:
                r15 = 0
            L_0x04fe:
                java.util.Map$Entry r15 = (java.util.Map.Entry) r15
                if (r15 == 0) goto L_0x050b
                java.lang.Object r7 = r15.getKey()
                java.lang.String r7 = (java.lang.String) r7
                if (r7 == 0) goto L_0x050b
                goto L_0x050f
            L_0x050b:
                java.lang.String r7 = r5.d()
            L_0x050f:
                kotlin.Pair r5 = sk.y.a(r6, r7)
                goto L_0x0518
            L_0x0514:
                kotlin.Pair r5 = sk.y.a(r6, r7)
            L_0x0518:
                java.lang.Object r6 = r5.c()
                java.lang.Object r5 = r5.d()
                r2.put(r6, r5)
                goto L_0x0467
            L_0x0525:
                r5 = r21
                com.sumsub.sns.geo.presentation.d r0 = r5.f35087n
                com.sumsub.sns.geo.domain.c r0 = r0.f35038c
                r3 = 7
                r5.f35086m = r3
                java.lang.Object r0 = r0.a(r2, r5)
                if (r0 != r1) goto L_0x0537
                return r1
            L_0x0537:
                r1 = r0
            L_0x0538:
                boolean r0 = sk.t.h(r1)
                if (r0 == 0) goto L_0x0555
                com.sumsub.sns.geo.presentation.d r0 = r5.f35087n
                java.util.List r2 = kotlin.collections.r.j()
                r0.a((java.util.List<com.sumsub.sns.geo.model.a>) r2)
                com.sumsub.sns.geo.presentation.d r0 = r5.f35087n
                com.sumsub.sns.geo.presentation.d$i$c r2 = new com.sumsub.sns.geo.presentation.d$i$c
                r3 = 0
                r2.<init>(r0, r1, r3)
                r1 = 1
                r4 = 0
                com.sumsub.sns.core.presentation.base.SNSViewModel.updateState$default(r0, r4, r2, r1, r3)
                goto L_0x0562
            L_0x0555:
                r3 = 0
                com.sumsub.sns.geo.presentation.d r0 = r5.f35087n
                java.lang.Throwable r1 = sk.t.e(r1)
                java.lang.Exception r1 = (java.lang.Exception) r1
                r2 = 2
                com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r0, r1, r3, r2, r3)
            L_0x0562:
                kotlin.Unit r0 = kotlin.Unit.f39065a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.geo.presentation.d.i.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/geo/presentation/f;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.geo.presentation.SNSGeoViewModel$onViewCreated$1", f = "SNSGeoViewModel.kt", l = {129}, m = "invokeSuspend")
    static final class j extends kotlin.coroutines.jvm.internal.l implements Function2<f, kotlin.coroutines.d<? super f>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35106a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d f35107b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(d dVar, kotlin.coroutines.d<? super j> dVar2) {
            super(2, dVar2);
            this.f35107b = dVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull f fVar, kotlin.coroutines.d<? super f> dVar) {
            return ((j) create(fVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new j(this.f35107b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f35106a;
            if (i10 == 0) {
                u.b(obj);
                d dVar = this.f35107b;
                this.f35106a = 1;
                obj = dVar.a((kotlin.coroutines.d<? super f.b>) this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.geo.presentation.SNSGeoViewModel", f = "SNSGeoViewModel.kt", l = {76, 77, 78, 80, 81}, m = "requestLocationAccessState")
    static final class k extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f35108a;

        /* renamed from: b  reason: collision with root package name */
        Object f35109b;

        /* renamed from: c  reason: collision with root package name */
        Object f35110c;

        /* renamed from: d  reason: collision with root package name */
        Object f35111d;

        /* renamed from: e  reason: collision with root package name */
        Object f35112e;

        /* renamed from: f  reason: collision with root package name */
        /* synthetic */ Object f35113f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ d f35114g;

        /* renamed from: h  reason: collision with root package name */
        int f35115h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        k(d dVar, kotlin.coroutines.d<? super k> dVar2) {
            super(dVar2);
            this.f35114g = dVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f35113f = obj;
            this.f35115h |= Integer.MIN_VALUE;
            return this.f35114g.b((kotlin.coroutines.d<? super f.C0595f>) this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.geo.presentation.SNSGeoViewModel$sendLocation$1", f = "SNSGeoViewModel.kt", l = {304, 305, 315, 318, 355, 358}, m = "invokeSuspend")
    static final class l extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f35116a;

        /* renamed from: b  reason: collision with root package name */
        Object f35117b;

        /* renamed from: c  reason: collision with root package name */
        Object f35118c;

        /* renamed from: d  reason: collision with root package name */
        Object f35119d;

        /* renamed from: e  reason: collision with root package name */
        Object f35120e;

        /* renamed from: f  reason: collision with root package name */
        Object f35121f;

        /* renamed from: g  reason: collision with root package name */
        Object f35122g;

        /* renamed from: h  reason: collision with root package name */
        Object f35123h;

        /* renamed from: i  reason: collision with root package name */
        int f35124i;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ Location f35125j;

        /* renamed from: k  reason: collision with root package name */
        final /* synthetic */ d f35126k;

        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/geo/presentation/f;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.geo.presentation.SNSGeoViewModel$sendLocation$1$1", f = "SNSGeoViewModel.kt", l = {}, m = "invokeSuspend")
        static final class a extends kotlin.coroutines.jvm.internal.l implements Function2<f, kotlin.coroutines.d<? super f>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f35127a;

            a(kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
            }

            /* renamed from: a */
            public final Object invoke(@NotNull f fVar, kotlin.coroutines.d<? super f> dVar) {
                return ((a) create(fVar, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new a(dVar);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object unused = d.f();
                if (this.f35127a == 0) {
                    u.b(obj);
                    return f.c.f35162e;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/geo/presentation/f;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.geo.presentation.SNSGeoViewModel$sendLocation$1$3", f = "SNSGeoViewModel.kt", l = {332, 333, 335, 336}, m = "invokeSuspend")
        static final class b extends kotlin.coroutines.jvm.internal.l implements Function2<f, kotlin.coroutines.d<? super f>, Object> {

            /* renamed from: a  reason: collision with root package name */
            Object f35128a;

            /* renamed from: b  reason: collision with root package name */
            Object f35129b;

            /* renamed from: c  reason: collision with root package name */
            Object f35130c;

            /* renamed from: d  reason: collision with root package name */
            Object f35131d;

            /* renamed from: e  reason: collision with root package name */
            int f35132e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ d f35133f;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(d dVar, kotlin.coroutines.d<? super b> dVar2) {
                super(2, dVar2);
                this.f35133f = dVar;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull f fVar, kotlin.coroutines.d<? super f> dVar) {
                return ((b) create(fVar, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new b(this.f35133f, dVar);
            }

            /* JADX WARNING: Removed duplicated region for block: B:18:0x0085 A[RETURN] */
            /* JADX WARNING: Removed duplicated region for block: B:21:0x00a0 A[RETURN] */
            /* JADX WARNING: Removed duplicated region for block: B:22:0x00a1  */
            /* JADX WARNING: Removed duplicated region for block: B:25:0x00bd A[RETURN] */
            /* JADX WARNING: Removed duplicated region for block: B:26:0x00be  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
                /*
                    r10 = this;
                    java.lang.Object r0 = vk.d.f()
                    int r1 = r10.f35132e
                    r2 = 4
                    r3 = 3
                    r4 = 2
                    r5 = 1
                    if (r1 == 0) goto L_0x0051
                    if (r1 == r5) goto L_0x004d
                    if (r1 == r4) goto L_0x0045
                    if (r1 == r3) goto L_0x0035
                    if (r1 != r2) goto L_0x002d
                    java.lang.Object r0 = r10.f35131d
                    java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                    java.lang.Object r1 = r10.f35130c
                    java.lang.String r1 = (java.lang.String) r1
                    java.lang.Object r2 = r10.f35129b
                    java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                    java.lang.Object r3 = r10.f35128a
                    java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                    sk.u.b(r11)
                    r4 = r0
                    r8 = r3
                L_0x0029:
                    r3 = r1
                    r1 = r8
                    goto L_0x00c4
                L_0x002d:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r0)
                    throw r11
                L_0x0035:
                    java.lang.Object r1 = r10.f35130c
                    java.lang.String r1 = (java.lang.String) r1
                    java.lang.Object r3 = r10.f35129b
                    java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                    java.lang.Object r4 = r10.f35128a
                    java.lang.CharSequence r4 = (java.lang.CharSequence) r4
                    sk.u.b(r11)
                    goto L_0x00a7
                L_0x0045:
                    java.lang.Object r1 = r10.f35128a
                    java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                    sk.u.b(r11)
                    goto L_0x0086
                L_0x004d:
                    sk.u.b(r11)
                    goto L_0x0074
                L_0x0051:
                    sk.u.b(r11)
                    com.sumsub.sns.geo.presentation.d r11 = r10.f35133f
                    kotlin.jvm.internal.s0 r1 = kotlin.jvm.internal.s0.f39155a
                    java.lang.Object[] r1 = new java.lang.Object[r5]
                    java.lang.String r6 = r11.f35044i
                    r7 = 0
                    r1[r7] = r6
                    java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r5)
                    java.lang.String r6 = "sns_step_%s_title"
                    java.lang.String r1 = java.lang.String.format(r6, r1)
                    r10.f35132e = r5
                    java.lang.Object r11 = r11.getString(r1, r10)
                    if (r11 != r0) goto L_0x0074
                    return r0
                L_0x0074:
                    r1 = r11
                    java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                    com.sumsub.sns.geo.presentation.d r11 = r10.f35133f
                    r10.f35128a = r1
                    r10.f35132e = r4
                    java.lang.String r4 = "sns_geolocation_detection_invalidLocation"
                    java.lang.Object r11 = r11.getString(r4, r10)
                    if (r11 != r0) goto L_0x0086
                    return r0
                L_0x0086:
                    java.lang.CharSequence r11 = (java.lang.CharSequence) r11
                    com.sumsub.sns.core.data.listener.SNSIconHandler$SNSCommonIcons r4 = com.sumsub.sns.core.data.listener.SNSIconHandler.SNSCommonIcons.LOCATION_OFF
                    java.lang.String r4 = r4.getImageName()
                    com.sumsub.sns.geo.presentation.d r5 = r10.f35133f
                    r10.f35128a = r1
                    r10.f35129b = r11
                    r10.f35130c = r4
                    r10.f35132e = r3
                    java.lang.String r3 = "sns_geolocation_action_tryAgain"
                    java.lang.Object r3 = r5.getString(r3, r10)
                    if (r3 != r0) goto L_0x00a1
                    return r0
                L_0x00a1:
                    r8 = r3
                    r3 = r11
                    r11 = r8
                    r9 = r4
                    r4 = r1
                    r1 = r9
                L_0x00a7:
                    java.lang.CharSequence r11 = (java.lang.CharSequence) r11
                    com.sumsub.sns.geo.presentation.d r5 = r10.f35133f
                    r10.f35128a = r4
                    r10.f35129b = r3
                    r10.f35130c = r1
                    r10.f35131d = r11
                    r10.f35132e = r2
                    java.lang.String r2 = "sns_geolocation_action_uploadDocument"
                    java.lang.Object r2 = r5.getString(r2, r10)
                    if (r2 != r0) goto L_0x00be
                    return r0
                L_0x00be:
                    r8 = r4
                    r4 = r11
                    r11 = r2
                    r2 = r3
                    goto L_0x0029
                L_0x00c4:
                    r5 = r11
                    java.lang.CharSequence r5 = (java.lang.CharSequence) r5
                    com.sumsub.sns.geo.presentation.f$g r11 = new com.sumsub.sns.geo.presentation.f$g
                    r0 = r11
                    r0.<init>(r1, r2, r3, r4, r5)
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.geo.presentation.d.l.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/geo/presentation/f;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.geo.presentation.SNSGeoViewModel$sendLocation$1$4", f = "SNSGeoViewModel.kt", l = {345, 346, 348}, m = "invokeSuspend")
        static final class c extends kotlin.coroutines.jvm.internal.l implements Function2<f, kotlin.coroutines.d<? super f>, Object> {

            /* renamed from: a  reason: collision with root package name */
            Object f35134a;

            /* renamed from: b  reason: collision with root package name */
            Object f35135b;

            /* renamed from: c  reason: collision with root package name */
            int f35136c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ d f35137d;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c(d dVar, kotlin.coroutines.d<? super c> dVar2) {
                super(2, dVar2);
                this.f35137d = dVar;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull f fVar, kotlin.coroutines.d<? super f> dVar) {
                return ((c) create(fVar, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new c(this.f35137d, dVar);
            }

            /* JADX WARNING: Removed duplicated region for block: B:19:0x007b A[RETURN] */
            /* JADX WARNING: Removed duplicated region for block: B:20:0x007c  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
                /*
                    r8 = this;
                    java.lang.Object r0 = vk.d.f()
                    int r1 = r8.f35136c
                    r2 = 3
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L_0x0032
                    if (r1 == r4) goto L_0x002e
                    if (r1 == r3) goto L_0x0026
                    if (r1 != r2) goto L_0x001e
                    java.lang.Object r0 = r8.f35135b
                    java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                    java.lang.Object r1 = r8.f35134a
                    java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                    sk.u.b(r9)
                    r2 = r0
                    goto L_0x007f
                L_0x001e:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r0)
                    throw r9
                L_0x0026:
                    java.lang.Object r1 = r8.f35134a
                    java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                    sk.u.b(r9)
                    goto L_0x0069
                L_0x002e:
                    sk.u.b(r9)
                    goto L_0x0055
                L_0x0032:
                    sk.u.b(r9)
                    com.sumsub.sns.geo.presentation.d r9 = r8.f35137d
                    kotlin.jvm.internal.s0 r1 = kotlin.jvm.internal.s0.f39155a
                    java.lang.Object[] r1 = new java.lang.Object[r4]
                    java.lang.String r5 = r9.f35044i
                    r6 = 0
                    r1[r6] = r5
                    java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r4)
                    java.lang.String r5 = "sns_step_%s_title"
                    java.lang.String r1 = java.lang.String.format(r5, r1)
                    r8.f35136c = r4
                    java.lang.Object r9 = r9.getString(r1, r8)
                    if (r9 != r0) goto L_0x0055
                    return r0
                L_0x0055:
                    java.lang.CharSequence r9 = (java.lang.CharSequence) r9
                    com.sumsub.sns.geo.presentation.d r1 = r8.f35137d
                    r8.f35134a = r9
                    r8.f35136c = r3
                    java.lang.String r3 = "sns_geolocation_preview_subtitle"
                    java.lang.Object r1 = r1.getString(r3, r8)
                    if (r1 != r0) goto L_0x0066
                    return r0
                L_0x0066:
                    r7 = r1
                    r1 = r9
                    r9 = r7
                L_0x0069:
                    java.lang.CharSequence r9 = (java.lang.CharSequence) r9
                    com.sumsub.sns.geo.presentation.d r3 = r8.f35137d
                    r8.f35134a = r1
                    r8.f35135b = r9
                    r8.f35136c = r2
                    java.lang.String r2 = "sns_geolocation_action_continue"
                    java.lang.Object r2 = r3.getString(r2, r8)
                    if (r2 != r0) goto L_0x007c
                    return r0
                L_0x007c:
                    r7 = r2
                    r2 = r9
                    r9 = r7
                L_0x007f:
                    r4 = r9
                    java.lang.CharSequence r4 = (java.lang.CharSequence) r4
                    com.sumsub.sns.geo.presentation.f$a r9 = new com.sumsub.sns.geo.presentation.f$a
                    r3 = 0
                    r5 = 0
                    r0 = r9
                    r0.<init>(r1, r2, r3, r4, r5)
                    return r9
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.geo.presentation.d.l.c.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/geo/presentation/f;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.geo.presentation.SNSGeoViewModel$sendLocation$1$5", f = "SNSGeoViewModel.kt", l = {370, 371, 377}, m = "invokeSuspend")
        /* renamed from: com.sumsub.sns.geo.presentation.d$l$d  reason: collision with other inner class name */
        static final class C0594d extends kotlin.coroutines.jvm.internal.l implements Function2<f, kotlin.coroutines.d<? super f>, Object> {

            /* renamed from: a  reason: collision with root package name */
            Object f35138a;

            /* renamed from: b  reason: collision with root package name */
            Object f35139b;

            /* renamed from: c  reason: collision with root package name */
            Object f35140c;

            /* renamed from: d  reason: collision with root package name */
            Object f35141d;

            /* renamed from: e  reason: collision with root package name */
            Object f35142e;

            /* renamed from: f  reason: collision with root package name */
            int f35143f;

            /* renamed from: g  reason: collision with root package name */
            final /* synthetic */ d f35144g;

            /* renamed from: h  reason: collision with root package name */
            final /* synthetic */ List<FormItem> f35145h;

            /* renamed from: i  reason: collision with root package name */
            final /* synthetic */ List<a> f35146i;

            /* renamed from: j  reason: collision with root package name */
            final /* synthetic */ com.sumsub.sns.core.data.model.e f35147j;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0594d(d dVar, List<? extends FormItem> list, List<a> list2, com.sumsub.sns.core.data.model.e eVar, kotlin.coroutines.d<? super C0594d> dVar2) {
                super(2, dVar2);
                this.f35144g = dVar;
                this.f35145h = list;
                this.f35146i = list2;
                this.f35147j = eVar;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull f fVar, kotlin.coroutines.d<? super f> dVar) {
                return ((C0594d) create(fVar, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new C0594d(this.f35144g, this.f35145h, this.f35146i, this.f35147j, dVar);
            }

            /* JADX WARNING: Removed duplicated region for block: B:20:0x008d  */
            /* JADX WARNING: Removed duplicated region for block: B:36:0x00bb  */
            /* JADX WARNING: Removed duplicated region for block: B:37:0x00c0  */
            /* JADX WARNING: Removed duplicated region for block: B:40:0x00d9 A[RETURN] */
            /* JADX WARNING: Removed duplicated region for block: B:41:0x00da  */
            /* JADX WARNING: Removed duplicated region for block: B:44:0x00b0 A[SYNTHETIC] */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r14) {
                /*
                    r13 = this;
                    java.lang.Object r0 = vk.d.f()
                    int r1 = r13.f35143f
                    r2 = 0
                    r3 = 3
                    r4 = 2
                    r5 = 1
                    if (r1 == 0) goto L_0x0047
                    if (r1 == r5) goto L_0x0043
                    if (r1 == r4) goto L_0x003a
                    if (r1 != r3) goto L_0x0032
                    java.lang.Object r0 = r13.f35142e
                    com.sumsub.sns.core.data.model.e r0 = (com.sumsub.sns.core.data.model.e) r0
                    java.lang.Object r1 = r13.f35141d
                    java.lang.String r1 = (java.lang.String) r1
                    java.lang.Object r2 = r13.f35140c
                    java.util.List r2 = (java.util.List) r2
                    java.lang.Object r3 = r13.f35139b
                    java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                    java.lang.Object r4 = r13.f35138a
                    java.lang.CharSequence r4 = (java.lang.CharSequence) r4
                    sk.u.b(r14)
                    r5 = r0
                    r11 = r4
                    r4 = r1
                    r1 = r11
                    r12 = r3
                    r3 = r2
                    r2 = r12
                    goto L_0x00e0
                L_0x0032:
                    java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r14.<init>(r0)
                    throw r14
                L_0x003a:
                    java.lang.Object r1 = r13.f35138a
                    java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                    sk.u.b(r14)
                    r4 = r1
                    goto L_0x007c
                L_0x0043:
                    sk.u.b(r14)
                    goto L_0x0069
                L_0x0047:
                    sk.u.b(r14)
                    com.sumsub.sns.geo.presentation.d r14 = r13.f35144g
                    kotlin.jvm.internal.s0 r1 = kotlin.jvm.internal.s0.f39155a
                    java.lang.Object[] r1 = new java.lang.Object[r5]
                    java.lang.String r6 = r14.f35044i
                    r1[r2] = r6
                    java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r5)
                    java.lang.String r6 = "sns_step_%s_title"
                    java.lang.String r1 = java.lang.String.format(r6, r1)
                    r13.f35143f = r5
                    java.lang.Object r14 = r14.getString(r1, r13)
                    if (r14 != r0) goto L_0x0069
                    return r0
                L_0x0069:
                    java.lang.CharSequence r14 = (java.lang.CharSequence) r14
                    com.sumsub.sns.geo.presentation.d r1 = r13.f35144g
                    r13.f35138a = r14
                    r13.f35143f = r4
                    java.lang.String r4 = "sns_geolocation_form_subtitle"
                    java.lang.Object r1 = r1.getString(r4, r13)
                    if (r1 != r0) goto L_0x007a
                    return r0
                L_0x007a:
                    r4 = r14
                    r14 = r1
                L_0x007c:
                    java.lang.CharSequence r14 = (java.lang.CharSequence) r14
                    java.util.List<com.sumsub.sns.core.presentation.form.model.FormItem> r1 = r13.f35145h
                    java.util.List<com.sumsub.sns.geo.presentation.a> r6 = r13.f35146i
                    java.util.Iterator r6 = r6.iterator()
                L_0x0086:
                    boolean r7 = r6.hasNext()
                    r8 = 0
                    if (r7 == 0) goto L_0x00b0
                    java.lang.Object r7 = r6.next()
                    r9 = r7
                    com.sumsub.sns.geo.presentation.a r9 = (com.sumsub.sns.geo.presentation.a) r9
                    com.sumsub.sns.core.data.model.h$d r9 = r9.g()
                    boolean r10 = r9 instanceof com.sumsub.sns.core.data.model.h.d
                    if (r10 == 0) goto L_0x009d
                    goto L_0x009e
                L_0x009d:
                    r9 = r8
                L_0x009e:
                    if (r9 == 0) goto L_0x00a5
                    com.sumsub.sns.core.data.model.FieldName r9 = r9.q()
                    goto L_0x00a6
                L_0x00a5:
                    r9 = r8
                L_0x00a6:
                    com.sumsub.sns.core.data.model.FieldName r10 = com.sumsub.sns.core.data.model.FieldName.country
                    if (r9 != r10) goto L_0x00ac
                    r9 = 1
                    goto L_0x00ad
                L_0x00ac:
                    r9 = 0
                L_0x00ad:
                    if (r9 == 0) goto L_0x0086
                    goto L_0x00b1
                L_0x00b0:
                    r7 = r8
                L_0x00b1:
                    com.sumsub.sns.geo.presentation.a r7 = (com.sumsub.sns.geo.presentation.a) r7
                    if (r7 == 0) goto L_0x00c0
                    java.lang.CharSequence r2 = r7.j()
                    if (r2 == 0) goto L_0x00c0
                    java.lang.String r2 = r2.toString()
                    goto L_0x00c1
                L_0x00c0:
                    r2 = r8
                L_0x00c1:
                    com.sumsub.sns.core.data.model.e r5 = r13.f35147j
                    com.sumsub.sns.geo.presentation.d r6 = r13.f35144g
                    r13.f35138a = r4
                    r13.f35139b = r14
                    r13.f35140c = r1
                    r13.f35141d = r2
                    r13.f35142e = r5
                    r13.f35143f = r3
                    java.lang.String r3 = "sns_geolocation_action_continue"
                    java.lang.Object r3 = r6.getString(r3, r13)
                    if (r3 != r0) goto L_0x00da
                    return r0
                L_0x00da:
                    r11 = r2
                    r2 = r14
                    r14 = r3
                    r3 = r1
                    r1 = r4
                    r4 = r11
                L_0x00e0:
                    r6 = r14
                    java.lang.CharSequence r6 = (java.lang.CharSequence) r6
                    com.sumsub.sns.geo.presentation.f$d r14 = new com.sumsub.sns.geo.presentation.f$d
                    r7 = 0
                    r0 = r14
                    r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                    return r14
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.geo.presentation.d.l.C0594d.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/geo/presentation/f;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.geo.presentation.SNSGeoViewModel$sendLocation$1$6", f = "SNSGeoViewModel.kt", l = {386, 387, 389, 390}, m = "invokeSuspend")
        static final class e extends kotlin.coroutines.jvm.internal.l implements Function2<f, kotlin.coroutines.d<? super f>, Object> {

            /* renamed from: a  reason: collision with root package name */
            Object f35148a;

            /* renamed from: b  reason: collision with root package name */
            Object f35149b;

            /* renamed from: c  reason: collision with root package name */
            Object f35150c;

            /* renamed from: d  reason: collision with root package name */
            Object f35151d;

            /* renamed from: e  reason: collision with root package name */
            int f35152e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ d f35153f;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            e(d dVar, kotlin.coroutines.d<? super e> dVar2) {
                super(2, dVar2);
                this.f35153f = dVar;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull f fVar, kotlin.coroutines.d<? super f> dVar) {
                return ((e) create(fVar, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new e(this.f35153f, dVar);
            }

            /* JADX WARNING: Removed duplicated region for block: B:18:0x0085 A[RETURN] */
            /* JADX WARNING: Removed duplicated region for block: B:21:0x00a0 A[RETURN] */
            /* JADX WARNING: Removed duplicated region for block: B:22:0x00a1  */
            /* JADX WARNING: Removed duplicated region for block: B:25:0x00bd A[RETURN] */
            /* JADX WARNING: Removed duplicated region for block: B:26:0x00be  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
                /*
                    r10 = this;
                    java.lang.Object r0 = vk.d.f()
                    int r1 = r10.f35152e
                    r2 = 4
                    r3 = 3
                    r4 = 2
                    r5 = 1
                    if (r1 == 0) goto L_0x0051
                    if (r1 == r5) goto L_0x004d
                    if (r1 == r4) goto L_0x0045
                    if (r1 == r3) goto L_0x0035
                    if (r1 != r2) goto L_0x002d
                    java.lang.Object r0 = r10.f35151d
                    java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                    java.lang.Object r1 = r10.f35150c
                    java.lang.String r1 = (java.lang.String) r1
                    java.lang.Object r2 = r10.f35149b
                    java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                    java.lang.Object r3 = r10.f35148a
                    java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                    sk.u.b(r11)
                    r4 = r0
                    r8 = r3
                L_0x0029:
                    r3 = r1
                    r1 = r8
                    goto L_0x00c4
                L_0x002d:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r0)
                    throw r11
                L_0x0035:
                    java.lang.Object r1 = r10.f35150c
                    java.lang.String r1 = (java.lang.String) r1
                    java.lang.Object r3 = r10.f35149b
                    java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                    java.lang.Object r4 = r10.f35148a
                    java.lang.CharSequence r4 = (java.lang.CharSequence) r4
                    sk.u.b(r11)
                    goto L_0x00a7
                L_0x0045:
                    java.lang.Object r1 = r10.f35148a
                    java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                    sk.u.b(r11)
                    goto L_0x0086
                L_0x004d:
                    sk.u.b(r11)
                    goto L_0x0074
                L_0x0051:
                    sk.u.b(r11)
                    com.sumsub.sns.geo.presentation.d r11 = r10.f35153f
                    kotlin.jvm.internal.s0 r1 = kotlin.jvm.internal.s0.f39155a
                    java.lang.Object[] r1 = new java.lang.Object[r5]
                    java.lang.String r6 = r11.f35044i
                    r7 = 0
                    r1[r7] = r6
                    java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r5)
                    java.lang.String r6 = "sns_step_%s_title"
                    java.lang.String r1 = java.lang.String.format(r6, r1)
                    r10.f35152e = r5
                    java.lang.Object r11 = r11.getString(r1, r10)
                    if (r11 != r0) goto L_0x0074
                    return r0
                L_0x0074:
                    r1 = r11
                    java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                    com.sumsub.sns.geo.presentation.d r11 = r10.f35153f
                    r10.f35148a = r1
                    r10.f35152e = r4
                    java.lang.String r4 = "sns_geolocation_detection_invalidLocation"
                    java.lang.Object r11 = r11.getString(r4, r10)
                    if (r11 != r0) goto L_0x0086
                    return r0
                L_0x0086:
                    java.lang.CharSequence r11 = (java.lang.CharSequence) r11
                    com.sumsub.sns.core.data.listener.SNSIconHandler$SNSCommonIcons r4 = com.sumsub.sns.core.data.listener.SNSIconHandler.SNSCommonIcons.LOCATION_OFF
                    java.lang.String r4 = r4.getImageName()
                    com.sumsub.sns.geo.presentation.d r5 = r10.f35153f
                    r10.f35148a = r1
                    r10.f35149b = r11
                    r10.f35150c = r4
                    r10.f35152e = r3
                    java.lang.String r3 = "sns_geolocation_action_tryAgain"
                    java.lang.Object r3 = r5.getString(r3, r10)
                    if (r3 != r0) goto L_0x00a1
                    return r0
                L_0x00a1:
                    r8 = r3
                    r3 = r11
                    r11 = r8
                    r9 = r4
                    r4 = r1
                    r1 = r9
                L_0x00a7:
                    java.lang.CharSequence r11 = (java.lang.CharSequence) r11
                    com.sumsub.sns.geo.presentation.d r5 = r10.f35153f
                    r10.f35148a = r4
                    r10.f35149b = r3
                    r10.f35150c = r1
                    r10.f35151d = r11
                    r10.f35152e = r2
                    java.lang.String r2 = "sns_geolocation_action_uploadDocument"
                    java.lang.Object r2 = r5.getString(r2, r10)
                    if (r2 != r0) goto L_0x00be
                    return r0
                L_0x00be:
                    r8 = r4
                    r4 = r11
                    r11 = r2
                    r2 = r3
                    goto L_0x0029
                L_0x00c4:
                    r5 = r11
                    java.lang.CharSequence r5 = (java.lang.CharSequence) r5
                    com.sumsub.sns.geo.presentation.f$g r11 = new com.sumsub.sns.geo.presentation.f$g
                    r0 = r11
                    r0.<init>(r1, r2, r3, r4, r5)
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.geo.presentation.d.l.e.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        l(Location location, d dVar, kotlin.coroutines.d<? super l> dVar2) {
            super(2, dVar2);
            this.f35125j = location;
            this.f35126k = dVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((l) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new l(this.f35125j, this.f35126k, dVar);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:100:0x02e7, code lost:
            r4 = kotlin.collections.n0.i();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:101:0x02eb, code lost:
            r3 = com.sumsub.sns.geo.presentation.b.a(r3, r2, r4);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:102:0x02ef, code lost:
            if (r3 == null) goto L_0x02d5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:103:0x02f1, code lost:
            r0.add(r3);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:104:0x02f5, code lost:
            r1 = r5.f35126k;
            com.sumsub.sns.core.presentation.base.SNSViewModel.updateState$default(r1, false, new com.sumsub.sns.geo.presentation.d.l.C0594d(r1, r0, r17, r18, (kotlin.coroutines.d<? super com.sumsub.sns.geo.presentation.d.l.C0594d>) null), 1, (java.lang.Object) null);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:105:0x0306, code lost:
            r0 = sk.t.e(r1);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:106:0x030c, code lost:
            if ((r0 instanceof com.sumsub.sns.core.data.model.SNSException.Api) == false) goto L_0x0311;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:107:0x030e, code lost:
            r0 = (com.sumsub.sns.core.data.model.SNSException.Api) r0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:108:0x0311, code lost:
            r0 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:109:0x0312, code lost:
            if (r0 == null) goto L_0x0325;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:110:0x0314, code lost:
            r0 = r0.getErrorCode();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:111:0x031a, code lost:
            if (r0 != null) goto L_0x031d;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:113:0x0321, code lost:
            if (r0.intValue() != 9001) goto L_0x0325;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:114:0x0323, code lost:
            r0 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:115:0x0325, code lost:
            r0 = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:116:0x0326, code lost:
            if (r0 == false) goto L_0x0335;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:117:0x0328, code lost:
            r0 = r8.f35126k;
            com.sumsub.sns.core.presentation.base.SNSViewModel.updateState$default(r0, false, new com.sumsub.sns.geo.presentation.d.l.e(r0, (kotlin.coroutines.d<? super com.sumsub.sns.geo.presentation.d.l.e>) null), 1, (java.lang.Object) null);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:118:0x0334, code lost:
            return kotlin.Unit.f39065a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:119:0x0335, code lost:
            com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r8.f35126k, (java.lang.Exception) sk.t.e(r1), (java.lang.Object) null, 2, (java.lang.Object) null);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:122:0x0348, code lost:
            return kotlin.Unit.f39065a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x00f6, code lost:
            r14 = (com.sumsub.sns.core.data.model.e) r0;
            r0 = com.sumsub.sns.geo.presentation.d.e(r8.f35126k);
            r1 = com.sumsub.sns.geo.presentation.d.d(r8.f35126k);
            r2 = r8.f35125j.getLatitude();
            r4 = r8.f35125j.getLongitude();
            r6 = r8.f35125j.getAccuracy();
            r8.f35116a = r14;
            r8.f35124i = 2;
            r1 = r0.a(r1, r2, r4, r6, r22);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:16:0x0121, code lost:
            if (r1 != r9) goto L_0x0124;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x0123, code lost:
            return r9;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x0124, code lost:
            r0 = r14;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x0125, code lost:
            r2 = new java.util.ArrayList();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x012e, code lost:
            if (sk.t.h(r1) == false) goto L_0x0306;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x0134, code lost:
            if (sk.t.g(r1) == false) goto L_0x0137;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x0136, code lost:
            r1 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x0137, code lost:
            r1 = (java.util.List) r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x0139, code lost:
            if (r1 == null) goto L_0x0201;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x013b, code lost:
            r3 = r8.f35126k;
            r4 = new java.util.ArrayList();
            r1 = r1.iterator();
            r5 = r8;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x014b, code lost:
            if (r1.hasNext() == false) goto L_0x01fc;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:29:0x014d, code lost:
            r6 = (com.sumsub.sns.geo.model.a) r1.next();
            r2.add(r6);
            r7 = r6.c();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:30:0x015c, code lost:
            if ((r7 instanceof com.sumsub.sns.core.data.model.h.d) == false) goto L_0x015f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:31:0x015f, code lost:
            r7 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:32:0x0160, code lost:
            if (r7 == null) goto L_0x01ee;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:33:0x0162, code lost:
            r7 = r7.q();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:34:0x0166, code lost:
            if (r7 != null) goto L_0x016a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:35:0x016a, code lost:
            r10 = r6.c();
            r6 = r6.d();
            r14 = kotlin.jvm.internal.s0.f39155a;
            r14 = java.lang.String.format("sns_data_field_%s", java.util.Arrays.copyOf(new java.lang.Object[]{r7}, 1));
            r5.f35116a = r0;
            r5.f35117b = r2;
            r5.f35118c = r3;
            r5.f35119d = r4;
            r5.f35120e = r1;
            r5.f35121f = r7;
            r5.f35122g = r6;
            r5.f35123h = r10;
            r5.f35124i = 3;
            r14 = com.sumsub.sns.geo.presentation.d.a(r3, r14, r5);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:36:0x0199, code lost:
            if (r14 != r9) goto L_0x019c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:37:0x019b, code lost:
            return r9;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:38:0x019c, code lost:
            r20 = r9;
            r9 = r0;
            r0 = r5;
            r5 = r3;
            r3 = r1;
            r1 = r10;
            r10 = r20;
            r21 = r7;
            r7 = r2;
            r2 = r21;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:39:0x01aa, code lost:
            r14 = (java.lang.CharSequence) r14;
            r15 = kotlin.jvm.internal.s0.f39155a;
            r2 = java.lang.String.format("sns_data_field_%s_placeholder", java.util.Arrays.copyOf(new java.lang.Object[]{r2}, 1));
            r0.f35116a = r9;
            r0.f35117b = r7;
            r0.f35118c = r5;
            r0.f35119d = r4;
            r0.f35120e = r3;
            r0.f35121f = r6;
            r0.f35122g = r1;
            r0.f35123h = r14;
            r0.f35124i = 4;
            r2 = com.sumsub.sns.geo.presentation.d.a(r5, r2, r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:40:0x01d3, code lost:
            if (r2 != r10) goto L_0x01d6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:41:0x01d5, code lost:
            return r10;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:42:0x01d6, code lost:
            r15 = r1;
            r16 = r6;
            r6 = r7;
            r7 = r9;
            r9 = r10;
            r17 = r14;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:43:0x01de, code lost:
            r14 = new com.sumsub.sns.geo.presentation.a(r15, r16, r17, (java.lang.CharSequence) r2, (java.lang.CharSequence) null);
            r2 = r6;
            r6 = r0;
            r0 = r7;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:44:0x01ee, code lost:
            r6 = r5;
            r5 = r3;
            r3 = r1;
            r1 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:45:0x01f2, code lost:
            if (r1 == null) goto L_0x01f7;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:46:0x01f4, code lost:
            r4.add(r1);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:47:0x01f7, code lost:
            r1 = r3;
            r3 = r5;
            r5 = r6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:48:0x01fc, code lost:
            r4 = (java.util.List) r4;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:49:0x01fe, code lost:
            if (r4 != null) goto L_0x0206;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:50:0x0201, code lost:
            r5 = r8;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:51:0x0202, code lost:
            r4 = kotlin.collections.r.j();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:53:0x0208, code lost:
            if ((r4 instanceof java.util.Collection) == false) goto L_0x0211;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:55:0x020e, code lost:
            if (r4.isEmpty() == false) goto L_0x0211;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:56:0x0211, code lost:
            r1 = r4.iterator();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:58:0x0219, code lost:
            if (r1.hasNext() == false) goto L_0x0246;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:59:0x021b, code lost:
            r3 = (com.sumsub.sns.geo.presentation.a) r1.next();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:60:0x022b, code lost:
            if (r3.g().q() != com.sumsub.sns.core.data.model.FieldName.country) goto L_0x0241;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:61:0x022d, code lost:
            r3 = r3.j();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:62:0x0231, code lost:
            if (r3 == null) goto L_0x023c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:64:0x0237, code lost:
            if (kotlin.text.r.E(r3) == false) goto L_0x023a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:65:0x023a, code lost:
            r3 = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:66:0x023c, code lost:
            r3 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:67:0x023d, code lost:
            if (r3 == false) goto L_0x0241;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:68:0x023f, code lost:
            r3 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:69:0x0241, code lost:
            r3 = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:70:0x0242, code lost:
            if (r3 == false) goto L_0x0215;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:71:0x0244, code lost:
            r1 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:72:0x0246, code lost:
            r1 = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:73:0x0247, code lost:
            if (r1 == false) goto L_0x0256;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:74:0x0249, code lost:
            r0 = r5.f35126k;
            com.sumsub.sns.core.presentation.base.SNSViewModel.updateState$default(r0, false, new com.sumsub.sns.geo.presentation.d.l.b(r0, (kotlin.coroutines.d<? super com.sumsub.sns.geo.presentation.d.l.b>) null), 1, (java.lang.Object) null);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:75:0x0255, code lost:
            return kotlin.Unit.f39065a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:77:0x025c, code lost:
            if (com.sumsub.sns.geo.presentation.d.g(r5.f35126k) == false) goto L_0x026a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:78:0x025e, code lost:
            r0 = r5.f35126k;
            com.sumsub.sns.core.presentation.base.SNSViewModel.updateState$default(r0, false, new com.sumsub.sns.geo.presentation.d.l.c(r0, (kotlin.coroutines.d<? super com.sumsub.sns.geo.presentation.d.l.c>) null), 1, (java.lang.Object) null);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:79:0x026a, code lost:
            com.sumsub.sns.geo.presentation.d.a(r5.f35126k, r2);
            r1 = com.sumsub.sns.geo.presentation.d.b(r5.f35126k);
            r5.f35116a = r0;
            r5.f35117b = r4;
            r5.f35118c = null;
            r5.f35119d = null;
            r5.f35120e = null;
            r5.f35121f = null;
            r5.f35122g = null;
            r5.f35123h = null;
            r5.f35124i = 5;
            r1 = r1.a(false, r5);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:80:0x028c, code lost:
            if (r1 != r9) goto L_0x028f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:81:0x028e, code lost:
            return r9;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:82:0x028f, code lost:
            r2 = r0;
            r0 = r1;
            r1 = r4;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:84:0x0296, code lost:
            if (sk.t.g(r0) == false) goto L_0x029a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:85:0x0298, code lost:
            r3 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:86:0x029a, code lost:
            r3 = r0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:88:0x029d, code lost:
            if (((com.sumsub.sns.core.domain.b) r3) != null) goto L_0x02a2;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:90:0x02a1, code lost:
            return kotlin.Unit.f39065a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:91:0x02a2, code lost:
            r3 = com.sumsub.sns.geo.presentation.d.c(r5.f35126k);
            r5.f35116a = r2;
            r5.f35117b = r1;
            r5.f35118c = r0;
            r5.f35124i = 6;
            r3 = r3.c(false, r5);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:92:0x02b5, code lost:
            if (r3 != r9) goto L_0x02b8;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:93:0x02b7, code lost:
            return r9;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:94:0x02b8, code lost:
            r17 = r1;
            r18 = r2;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:95:0x02bc, code lost:
            r1 = ((com.sumsub.sns.core.data.model.e) r3).A();
            sk.u.b(r0);
            r2 = new com.sumsub.sns.core.presentation.form.model.CountriesData(r1, (com.sumsub.sns.core.domain.b) r0);
            r0 = new java.util.ArrayList();
            r1 = r17.iterator();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:97:0x02d9, code lost:
            if (r1.hasNext() == false) goto L_0x02f5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:98:0x02db, code lost:
            r3 = (com.sumsub.sns.geo.presentation.a) r1.next();
            r4 = r18.t();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:99:0x02e5, code lost:
            if (r4 != null) goto L_0x02eb;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r23) {
            /*
                r22 = this;
                r8 = r22
                java.lang.Object r9 = vk.d.f()
                int r0 = r8.f35124i
                r10 = 2
                r11 = 1
                r12 = 0
                r13 = 0
                switch(r0) {
                    case 0: goto L_0x00b9;
                    case 1: goto L_0x00b3;
                    case 2: goto L_0x00a3;
                    case 3: goto L_0x0076;
                    case 4: goto L_0x0049;
                    case 5: goto L_0x002d;
                    case 6: goto L_0x0017;
                    default: goto L_0x000f;
                }
            L_0x000f:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L_0x0017:
                java.lang.Object r0 = r8.f35118c
                java.lang.Object r1 = r8.f35117b
                java.util.List r1 = (java.util.List) r1
                java.lang.Object r2 = r8.f35116a
                com.sumsub.sns.core.data.model.e r2 = (com.sumsub.sns.core.data.model.e) r2
                sk.u.b(r23)
                r3 = r23
                r17 = r1
                r18 = r2
                r5 = r8
                goto L_0x02bc
            L_0x002d:
                java.lang.Object r0 = r8.f35117b
                java.util.List r0 = (java.util.List) r0
                java.lang.Object r1 = r8.f35116a
                com.sumsub.sns.core.data.model.e r1 = (com.sumsub.sns.core.data.model.e) r1
                sk.u.b(r23)
                r2 = r23
                sk.t r2 = (sk.t) r2
                java.lang.Object r2 = r2.j()
                r5 = r8
                r20 = r1
                r1 = r0
                r0 = r2
                r2 = r20
                goto L_0x0292
            L_0x0049:
                java.lang.Object r0 = r8.f35123h
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                java.lang.Object r1 = r8.f35122g
                com.sumsub.sns.core.data.model.h$d r1 = (com.sumsub.sns.core.data.model.h.d) r1
                java.lang.Object r2 = r8.f35121f
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                java.lang.Object r3 = r8.f35120e
                java.util.Iterator r3 = (java.util.Iterator) r3
                java.lang.Object r4 = r8.f35119d
                java.util.Collection r4 = (java.util.Collection) r4
                java.lang.Object r5 = r8.f35118c
                com.sumsub.sns.geo.presentation.d r5 = (com.sumsub.sns.geo.presentation.d) r5
                java.lang.Object r6 = r8.f35117b
                java.util.List r6 = (java.util.List) r6
                java.lang.Object r7 = r8.f35116a
                com.sumsub.sns.core.data.model.e r7 = (com.sumsub.sns.core.data.model.e) r7
                sk.u.b(r23)
                r17 = r0
                r15 = r1
                r16 = r2
                r0 = r8
                r2 = r23
                goto L_0x01de
            L_0x0076:
                java.lang.Object r0 = r8.f35123h
                com.sumsub.sns.core.data.model.h$d r0 = (com.sumsub.sns.core.data.model.h.d) r0
                java.lang.Object r1 = r8.f35122g
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                java.lang.Object r2 = r8.f35121f
                com.sumsub.sns.core.data.model.FieldName r2 = (com.sumsub.sns.core.data.model.FieldName) r2
                java.lang.Object r3 = r8.f35120e
                java.util.Iterator r3 = (java.util.Iterator) r3
                java.lang.Object r4 = r8.f35119d
                java.util.Collection r4 = (java.util.Collection) r4
                java.lang.Object r5 = r8.f35118c
                com.sumsub.sns.geo.presentation.d r5 = (com.sumsub.sns.geo.presentation.d) r5
                java.lang.Object r6 = r8.f35117b
                java.util.List r6 = (java.util.List) r6
                java.lang.Object r7 = r8.f35116a
                com.sumsub.sns.core.data.model.e r7 = (com.sumsub.sns.core.data.model.e) r7
                sk.u.b(r23)
                r14 = r23
                r10 = r9
                r9 = r7
                r7 = r6
                r6 = r1
                r1 = r0
                r0 = r8
                goto L_0x01aa
            L_0x00a3:
                java.lang.Object r0 = r8.f35116a
                com.sumsub.sns.core.data.model.e r0 = (com.sumsub.sns.core.data.model.e) r0
                sk.u.b(r23)
                r1 = r23
                sk.t r1 = (sk.t) r1
                java.lang.Object r1 = r1.j()
                goto L_0x0125
            L_0x00b3:
                sk.u.b(r23)
                r0 = r23
                goto L_0x00f6
            L_0x00b9:
                sk.u.b(r23)
                com.sumsub.sns.geo.a r2 = com.sumsub.sns.geo.a.f34974a
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "got location: "
                r0.append(r1)
                android.location.Location r1 = r8.f35125j
                r0.append(r1)
                java.lang.String r4 = r0.toString()
                r5 = 0
                r6 = 4
                r7 = 0
                java.lang.String r3 = "SumSubGeo"
                com.sumsub.sns.geo.a.a(r2, r3, r4, r5, r6, r7)
                com.sumsub.sns.geo.presentation.d r0 = r8.f35126k
                com.sumsub.sns.geo.presentation.d$l$a r1 = new com.sumsub.sns.geo.presentation.d$l$a
                r1.<init>(r13)
                com.sumsub.sns.core.presentation.base.SNSViewModel.updateState$default(r0, r12, r1, r11, r13)
                android.location.Location r0 = r8.f35125j
                if (r0 == 0) goto L_0x0341
                com.sumsub.sns.geo.presentation.d r0 = r8.f35126k
                com.sumsub.sns.core.data.source.dynamic.b r0 = r0.f35036a
                r8.f35124i = r11
                java.lang.Object r0 = r0.c(r12, r8)
                if (r0 != r9) goto L_0x00f6
                return r9
            L_0x00f6:
                r14 = r0
                com.sumsub.sns.core.data.model.e r14 = (com.sumsub.sns.core.data.model.e) r14
                com.sumsub.sns.geo.presentation.d r0 = r8.f35126k
                com.sumsub.sns.geo.domain.b r0 = r0.f35037b
                com.sumsub.sns.geo.presentation.d r1 = r8.f35126k
                java.lang.String r1 = r1.f35044i
                android.location.Location r2 = r8.f35125j
                double r2 = r2.getLatitude()
                android.location.Location r4 = r8.f35125j
                double r4 = r4.getLongitude()
                android.location.Location r6 = r8.f35125j
                float r6 = r6.getAccuracy()
                r8.f35116a = r14
                r8.f35124i = r10
                r7 = r22
                java.lang.Object r1 = r0.a(r1, r2, r4, r6, r7)
                if (r1 != r9) goto L_0x0124
                return r9
            L_0x0124:
                r0 = r14
            L_0x0125:
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                boolean r3 = sk.t.h(r1)
                if (r3 == 0) goto L_0x0306
                boolean r3 = sk.t.g(r1)
                if (r3 == 0) goto L_0x0137
                r1 = r13
            L_0x0137:
                java.util.List r1 = (java.util.List) r1
                if (r1 == 0) goto L_0x0201
                com.sumsub.sns.geo.presentation.d r3 = r8.f35126k
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                java.util.Iterator r1 = r1.iterator()
                r5 = r8
            L_0x0147:
                boolean r6 = r1.hasNext()
                if (r6 == 0) goto L_0x01fc
                java.lang.Object r6 = r1.next()
                com.sumsub.sns.geo.model.a r6 = (com.sumsub.sns.geo.model.a) r6
                r2.add(r6)
                com.sumsub.sns.core.data.model.h$d r7 = r6.c()
                boolean r10 = r7 instanceof com.sumsub.sns.core.data.model.h.d
                if (r10 == 0) goto L_0x015f
                goto L_0x0160
            L_0x015f:
                r7 = r13
            L_0x0160:
                if (r7 == 0) goto L_0x01ee
                com.sumsub.sns.core.data.model.FieldName r7 = r7.q()
                if (r7 != 0) goto L_0x016a
                goto L_0x01ee
            L_0x016a:
                com.sumsub.sns.core.data.model.h$d r10 = r6.c()
                java.lang.String r6 = r6.d()
                kotlin.jvm.internal.s0 r14 = kotlin.jvm.internal.s0.f39155a
                java.lang.Object[] r14 = new java.lang.Object[r11]
                r14[r12] = r7
                java.lang.Object[] r14 = java.util.Arrays.copyOf(r14, r11)
                java.lang.String r15 = "sns_data_field_%s"
                java.lang.String r14 = java.lang.String.format(r15, r14)
                r5.f35116a = r0
                r5.f35117b = r2
                r5.f35118c = r3
                r5.f35119d = r4
                r5.f35120e = r1
                r5.f35121f = r7
                r5.f35122g = r6
                r5.f35123h = r10
                r15 = 3
                r5.f35124i = r15
                java.lang.Object r14 = r3.getString(r14, r5)
                if (r14 != r9) goto L_0x019c
                return r9
            L_0x019c:
                r20 = r9
                r9 = r0
                r0 = r5
                r5 = r3
                r3 = r1
                r1 = r10
                r10 = r20
                r21 = r7
                r7 = r2
                r2 = r21
            L_0x01aa:
                java.lang.CharSequence r14 = (java.lang.CharSequence) r14
                kotlin.jvm.internal.s0 r15 = kotlin.jvm.internal.s0.f39155a
                java.lang.Object[] r15 = new java.lang.Object[r11]
                r15[r12] = r2
                java.lang.Object[] r2 = java.util.Arrays.copyOf(r15, r11)
                java.lang.String r15 = "sns_data_field_%s_placeholder"
                java.lang.String r2 = java.lang.String.format(r15, r2)
                r0.f35116a = r9
                r0.f35117b = r7
                r0.f35118c = r5
                r0.f35119d = r4
                r0.f35120e = r3
                r0.f35121f = r6
                r0.f35122g = r1
                r0.f35123h = r14
                r15 = 4
                r0.f35124i = r15
                java.lang.Object r2 = r5.getString(r2, r0)
                if (r2 != r10) goto L_0x01d6
                return r10
            L_0x01d6:
                r15 = r1
                r16 = r6
                r6 = r7
                r7 = r9
                r9 = r10
                r17 = r14
            L_0x01de:
                r18 = r2
                java.lang.CharSequence r18 = (java.lang.CharSequence) r18
                com.sumsub.sns.geo.presentation.a r1 = new com.sumsub.sns.geo.presentation.a
                r19 = 0
                r14 = r1
                r14.<init>(r15, r16, r17, r18, r19)
                r2 = r6
                r6 = r0
                r0 = r7
                goto L_0x01f2
            L_0x01ee:
                r6 = r5
                r5 = r3
                r3 = r1
                r1 = r13
            L_0x01f2:
                if (r1 == 0) goto L_0x01f7
                r4.add(r1)
            L_0x01f7:
                r1 = r3
                r3 = r5
                r5 = r6
                goto L_0x0147
            L_0x01fc:
                java.util.List r4 = (java.util.List) r4
                if (r4 != 0) goto L_0x0206
                goto L_0x0202
            L_0x0201:
                r5 = r8
            L_0x0202:
                java.util.List r4 = kotlin.collections.r.j()
            L_0x0206:
                boolean r1 = r4 instanceof java.util.Collection
                if (r1 == 0) goto L_0x0211
                boolean r1 = r4.isEmpty()
                if (r1 == 0) goto L_0x0211
                goto L_0x0246
            L_0x0211:
                java.util.Iterator r1 = r4.iterator()
            L_0x0215:
                boolean r3 = r1.hasNext()
                if (r3 == 0) goto L_0x0246
                java.lang.Object r3 = r1.next()
                com.sumsub.sns.geo.presentation.a r3 = (com.sumsub.sns.geo.presentation.a) r3
                com.sumsub.sns.core.data.model.h$d r6 = r3.g()
                com.sumsub.sns.core.data.model.FieldName r6 = r6.q()
                com.sumsub.sns.core.data.model.FieldName r7 = com.sumsub.sns.core.data.model.FieldName.country
                if (r6 != r7) goto L_0x0241
                java.lang.CharSequence r3 = r3.j()
                if (r3 == 0) goto L_0x023c
                boolean r3 = kotlin.text.r.E(r3)
                if (r3 == 0) goto L_0x023a
                goto L_0x023c
            L_0x023a:
                r3 = 0
                goto L_0x023d
            L_0x023c:
                r3 = 1
            L_0x023d:
                if (r3 == 0) goto L_0x0241
                r3 = 1
                goto L_0x0242
            L_0x0241:
                r3 = 0
            L_0x0242:
                if (r3 == 0) goto L_0x0215
                r1 = 1
                goto L_0x0247
            L_0x0246:
                r1 = 0
            L_0x0247:
                if (r1 == 0) goto L_0x0256
                com.sumsub.sns.geo.presentation.d r0 = r5.f35126k
                com.sumsub.sns.geo.presentation.d$l$b r1 = new com.sumsub.sns.geo.presentation.d$l$b
                r1.<init>(r0, r13)
                com.sumsub.sns.core.presentation.base.SNSViewModel.updateState$default(r0, r12, r1, r11, r13)
                kotlin.Unit r0 = kotlin.Unit.f39065a
                return r0
            L_0x0256:
                com.sumsub.sns.geo.presentation.d r1 = r5.f35126k
                boolean r1 = r1.f35039d
                if (r1 == 0) goto L_0x026a
                com.sumsub.sns.geo.presentation.d r0 = r5.f35126k
                com.sumsub.sns.geo.presentation.d$l$c r1 = new com.sumsub.sns.geo.presentation.d$l$c
                r1.<init>(r0, r13)
                com.sumsub.sns.core.presentation.base.SNSViewModel.updateState$default(r0, r12, r1, r11, r13)
                goto L_0x0346
            L_0x026a:
                com.sumsub.sns.geo.presentation.d r1 = r5.f35126k
                r1.a((java.util.List<com.sumsub.sns.geo.model.a>) r2)
                com.sumsub.sns.geo.presentation.d r1 = r5.f35126k
                com.sumsub.sns.core.domain.a r1 = r1.f35040e
                r5.f35116a = r0
                r5.f35117b = r4
                r5.f35118c = r13
                r5.f35119d = r13
                r5.f35120e = r13
                r5.f35121f = r13
                r5.f35122g = r13
                r5.f35123h = r13
                r2 = 5
                r5.f35124i = r2
                java.lang.Object r1 = r1.a(r12, r5)
                if (r1 != r9) goto L_0x028f
                return r9
            L_0x028f:
                r2 = r0
                r0 = r1
                r1 = r4
            L_0x0292:
                boolean r3 = sk.t.g(r0)
                if (r3 == 0) goto L_0x029a
                r3 = r13
                goto L_0x029b
            L_0x029a:
                r3 = r0
            L_0x029b:
                com.sumsub.sns.core.domain.b r3 = (com.sumsub.sns.core.domain.b) r3
                if (r3 != 0) goto L_0x02a2
                kotlin.Unit r0 = kotlin.Unit.f39065a
                return r0
            L_0x02a2:
                com.sumsub.sns.geo.presentation.d r3 = r5.f35126k
                com.sumsub.sns.core.data.source.dynamic.b r3 = r3.f35036a
                r5.f35116a = r2
                r5.f35117b = r1
                r5.f35118c = r0
                r4 = 6
                r5.f35124i = r4
                java.lang.Object r3 = r3.c(r12, r5)
                if (r3 != r9) goto L_0x02b8
                return r9
            L_0x02b8:
                r17 = r1
                r18 = r2
            L_0x02bc:
                com.sumsub.sns.core.data.model.e r3 = (com.sumsub.sns.core.data.model.e) r3
                java.util.Map r1 = r3.A()
                sk.u.b(r0)
                com.sumsub.sns.core.domain.b r0 = (com.sumsub.sns.core.domain.b) r0
                com.sumsub.sns.core.presentation.form.model.CountriesData r2 = new com.sumsub.sns.core.presentation.form.model.CountriesData
                r2.<init>(r1, r0)
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.Iterator r1 = r17.iterator()
            L_0x02d5:
                boolean r3 = r1.hasNext()
                if (r3 == 0) goto L_0x02f5
                java.lang.Object r3 = r1.next()
                com.sumsub.sns.geo.presentation.a r3 = (com.sumsub.sns.geo.presentation.a) r3
                java.util.Map r4 = r18.t()
                if (r4 != 0) goto L_0x02eb
                java.util.Map r4 = kotlin.collections.n0.i()
            L_0x02eb:
                com.sumsub.sns.core.presentation.form.model.FormItem r3 = com.sumsub.sns.geo.presentation.b.a(r3, r2, r4)
                if (r3 == 0) goto L_0x02d5
                r0.add(r3)
                goto L_0x02d5
            L_0x02f5:
                com.sumsub.sns.geo.presentation.d r1 = r5.f35126k
                com.sumsub.sns.geo.presentation.d$l$d r2 = new com.sumsub.sns.geo.presentation.d$l$d
                r19 = 0
                r14 = r2
                r15 = r1
                r16 = r0
                r14.<init>(r15, r16, r17, r18, r19)
                com.sumsub.sns.core.presentation.base.SNSViewModel.updateState$default(r1, r12, r2, r11, r13)
                goto L_0x0346
            L_0x0306:
                java.lang.Throwable r0 = sk.t.e(r1)
                boolean r2 = r0 instanceof com.sumsub.sns.core.data.model.SNSException.Api
                if (r2 == 0) goto L_0x0311
                com.sumsub.sns.core.data.model.SNSException$Api r0 = (com.sumsub.sns.core.data.model.SNSException.Api) r0
                goto L_0x0312
            L_0x0311:
                r0 = r13
            L_0x0312:
                if (r0 == 0) goto L_0x0325
                java.lang.Integer r0 = r0.getErrorCode()
                r2 = 9001(0x2329, float:1.2613E-41)
                if (r0 != 0) goto L_0x031d
                goto L_0x0325
            L_0x031d:
                int r0 = r0.intValue()
                if (r0 != r2) goto L_0x0325
                r0 = 1
                goto L_0x0326
            L_0x0325:
                r0 = 0
            L_0x0326:
                if (r0 == 0) goto L_0x0335
                com.sumsub.sns.geo.presentation.d r0 = r8.f35126k
                com.sumsub.sns.geo.presentation.d$l$e r1 = new com.sumsub.sns.geo.presentation.d$l$e
                r1.<init>(r0, r13)
                com.sumsub.sns.core.presentation.base.SNSViewModel.updateState$default(r0, r12, r1, r11, r13)
                kotlin.Unit r0 = kotlin.Unit.f39065a
                return r0
            L_0x0335:
                com.sumsub.sns.geo.presentation.d r0 = r8.f35126k
                java.lang.Throwable r1 = sk.t.e(r1)
                java.lang.Exception r1 = (java.lang.Exception) r1
                com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r0, r1, r13, r10, r13)
                goto L_0x0346
            L_0x0341:
                com.sumsub.sns.geo.presentation.d r0 = r8.f35126k
                r0.e()
            L_0x0346:
                kotlin.Unit r0 = kotlin.Unit.f39065a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.geo.presentation.d.l.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public d(@NotNull androidx.lifecycle.n0 n0Var, @NotNull com.sumsub.sns.core.data.source.common.a aVar, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar, @NotNull com.sumsub.sns.geo.domain.b bVar2, @NotNull com.sumsub.sns.geo.domain.c cVar, boolean z10, @NotNull com.sumsub.sns.core.domain.a aVar2) {
        super(aVar, bVar);
        this.f35036a = bVar;
        this.f35037b = bVar2;
        this.f35038c = cVar;
        this.f35039d = z10;
        this.f35040e = aVar2;
        this.f35042g = new com.sumsub.sns.core.presentation.screen.base.a(n0Var, "addressDataCache", r.j());
        this.f35044i = "geolocation";
        this.f35045j = on.n0.a(new HostViewModel.FormViewState(0, r.j(), (String) null, new HostViewModel.ValidationStrings((String) null, (String) null, 3, (DefaultConstructorMarker) null)));
        a((List<com.sumsub.sns.geo.model.a>) r.j());
        com.sumsub.sns.core.common.x.b(getViewState(), v0.a(this), new a(this, (kotlin.coroutines.d<? super a>) null));
    }

    @NotNull
    public l0<HostViewModel.FormViewState> getFormViewState() {
        return this.f35045j;
    }

    public /* synthetic */ void onDeleteFiles(FormItem formItem, List list) {
        ph.c.a(this, formItem, list);
    }

    public void onFieldValueChanged(@NotNull FormItem formItem, String str) {
        ArrayList arrayList = new ArrayList(a());
        Iterator it = arrayList.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            } else if (Intrinsics.a(((com.sumsub.sns.geo.model.a) it.next()).c().q().getValue(), formItem.getItem().p())) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 >= 0) {
            h.d c10 = ((com.sumsub.sns.geo.model.a) arrayList.get(i10)).c();
            if (str == null) {
                str = "";
            }
            arrayList.set(i10, new com.sumsub.sns.geo.model.a(c10, str));
            a((List<com.sumsub.sns.geo.model.a>) arrayList);
        }
    }

    public /* synthetic */ void onFieldValuesChanged(FormItem formItem, List list) {
        ph.c.b(this, formItem, list);
    }

    public /* synthetic */ void onPickedFiles(Context context, FieldId fieldId, List list) {
        ph.c.c(this, context, fieldId, list);
    }

    @NotNull
    public final String[] c() {
        return this.f35041f;
    }

    public final void d() {
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new f(this, (kotlin.coroutines.d<? super f>) null), 3, (Object) null);
    }

    public final void e() {
        SNSViewModel.updateState$default(this, false, new g(this, (kotlin.coroutines.d<? super g>) null), 1, (Object) null);
    }

    public final void f() {
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new h(this, (kotlin.coroutines.d<? super h>) null), 3, (Object) null);
    }

    public final void g() {
        com.sumsub.sns.geo.a aVar = com.sumsub.sns.geo.a.f34974a;
        com.sumsub.sns.geo.a.a(aVar, "SumSubGeo", "sendAddressData: " + a(), (Throwable) null, 4, (Object) null);
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new i(this, (kotlin.coroutines.d<? super i>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00cc A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00cd  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00e3 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0105 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0106  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0122 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0123  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(kotlin.coroutines.d<? super com.sumsub.sns.geo.presentation.f.C0595f> r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.sumsub.sns.geo.presentation.d.k
            if (r0 == 0) goto L_0x0013
            r0 = r12
            com.sumsub.sns.geo.presentation.d$k r0 = (com.sumsub.sns.geo.presentation.d.k) r0
            int r1 = r0.f35115h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f35115h = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.geo.presentation.d$k r0 = new com.sumsub.sns.geo.presentation.d$k
            r0.<init>(r11, r12)
        L_0x0018:
            java.lang.Object r12 = r0.f35113f
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f35115h
            r3 = 5
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L_0x009a
            if (r2 == r7) goto L_0x0092
            if (r2 == r6) goto L_0x0086
            if (r2 == r5) goto L_0x0074
            if (r2 == r4) goto L_0x0058
            if (r2 != r3) goto L_0x0050
            java.lang.Object r1 = r0.f35112e
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r0.f35111d
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r0.f35110c
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r0.f35109b
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r0 = r0.f35108a
            java.lang.String r0 = (java.lang.String) r0
            sk.u.b(r12)
            r5 = r1
            r1 = r0
            r9 = r3
            r3 = r2
            r2 = r4
            r4 = r9
            goto L_0x0128
        L_0x0050:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x0058:
            java.lang.Object r2 = r0.f35112e
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r4 = r0.f35111d
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r0.f35110c
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r0.f35109b
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r0.f35108a
            com.sumsub.sns.geo.presentation.d r7 = (com.sumsub.sns.geo.presentation.d) r7
            sk.u.b(r12)
            r9 = r6
            r6 = r5
            r5 = r9
            goto L_0x010c
        L_0x0074:
            java.lang.Object r2 = r0.f35110c
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r5 = r0.f35109b
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r0.f35108a
            com.sumsub.sns.geo.presentation.d r6 = (com.sumsub.sns.geo.presentation.d) r6
            sk.u.b(r12)
            r7 = r6
            goto L_0x00e9
        L_0x0086:
            java.lang.Object r2 = r0.f35109b
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r6 = r0.f35108a
            com.sumsub.sns.geo.presentation.d r6 = (com.sumsub.sns.geo.presentation.d) r6
            sk.u.b(r12)
            goto L_0x00d1
        L_0x0092:
            java.lang.Object r2 = r0.f35108a
            com.sumsub.sns.geo.presentation.d r2 = (com.sumsub.sns.geo.presentation.d) r2
            sk.u.b(r12)
            goto L_0x00bc
        L_0x009a:
            sk.u.b(r12)
            kotlin.jvm.internal.s0 r12 = kotlin.jvm.internal.s0.f39155a
            java.lang.Object[] r12 = new java.lang.Object[r7]
            java.lang.String r2 = r11.f35044i
            r8 = 0
            r12[r8] = r2
            java.lang.Object[] r12 = java.util.Arrays.copyOf(r12, r7)
            java.lang.String r2 = "sns_step_%s_title"
            java.lang.String r12 = java.lang.String.format(r2, r12)
            r0.f35108a = r11
            r0.f35115h = r7
            java.lang.Object r12 = r11.getString(r12, r0)
            if (r12 != r1) goto L_0x00bb
            return r1
        L_0x00bb:
            r2 = r11
        L_0x00bc:
            java.lang.String r12 = (java.lang.String) r12
            r0.f35108a = r2
            r0.f35109b = r12
            r0.f35115h = r6
            java.lang.String r6 = "sns_geolocation_detection_blocked"
            java.lang.Object r6 = r2.getString(r6, r0)
            if (r6 != r1) goto L_0x00cd
            return r1
        L_0x00cd:
            r9 = r2
            r2 = r12
            r12 = r6
            r6 = r9
        L_0x00d1:
            java.lang.String r12 = (java.lang.String) r12
            r0.f35108a = r6
            r0.f35109b = r2
            r0.f35110c = r12
            r0.f35115h = r5
            java.lang.String r5 = "sns_geolocation_detection_cameraFallback"
            java.lang.Object r5 = r6.getString(r5, r0)
            if (r5 != r1) goto L_0x00e4
            return r1
        L_0x00e4:
            r7 = r6
            r9 = r2
            r2 = r12
            r12 = r5
            r5 = r9
        L_0x00e9:
            java.lang.String r12 = (java.lang.String) r12
            com.sumsub.sns.core.data.listener.SNSIconHandler$SNSCommonIcons r6 = com.sumsub.sns.core.data.listener.SNSIconHandler.SNSCommonIcons.LOCATION_OFF
            java.lang.String r6 = r6.getImageName()
            r0.f35108a = r7
            r0.f35109b = r5
            r0.f35110c = r2
            r0.f35111d = r12
            r0.f35112e = r6
            r0.f35115h = r4
            java.lang.String r4 = "sns_geolocation_action_tryAgain"
            java.lang.Object r4 = r7.getString(r4, r0)
            if (r4 != r1) goto L_0x0106
            return r1
        L_0x0106:
            r9 = r4
            r4 = r12
            r12 = r9
            r10 = r6
            r6 = r2
            r2 = r10
        L_0x010c:
            java.lang.String r12 = (java.lang.String) r12
            r0.f35108a = r5
            r0.f35109b = r6
            r0.f35110c = r4
            r0.f35111d = r2
            r0.f35112e = r12
            r0.f35115h = r3
            java.lang.String r3 = "sns_geolocation_action_uploadDocument"
            java.lang.Object r0 = r7.getString(r3, r0)
            if (r0 != r1) goto L_0x0123
            return r1
        L_0x0123:
            r3 = r2
            r1 = r5
            r2 = r6
            r5 = r12
            r12 = r0
        L_0x0128:
            r6 = r12
            java.lang.String r6 = (java.lang.String) r6
            com.sumsub.sns.geo.presentation.f$f r12 = new com.sumsub.sns.geo.presentation.f$f
            r0 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.geo.presentation.d.b(kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final List<com.sumsub.sns.geo.model.a> a() {
        return (List) this.f35042g.a(this, f35035l[0]);
    }

    /* access modifiers changed from: private */
    public final void a(List<com.sumsub.sns.geo.model.a> list) {
        this.f35042g.a(this, f35035l[0], list);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00cc A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00cd  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00e3 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0105 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0106  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0122 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0123  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(kotlin.coroutines.d<? super com.sumsub.sns.geo.presentation.f.b> r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.sumsub.sns.geo.presentation.d.c
            if (r0 == 0) goto L_0x0013
            r0 = r12
            com.sumsub.sns.geo.presentation.d$c r0 = (com.sumsub.sns.geo.presentation.d.c) r0
            int r1 = r0.f35056h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f35056h = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.geo.presentation.d$c r0 = new com.sumsub.sns.geo.presentation.d$c
            r0.<init>(r11, r12)
        L_0x0018:
            java.lang.Object r12 = r0.f35054f
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f35056h
            r3 = 5
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L_0x009a
            if (r2 == r7) goto L_0x0092
            if (r2 == r6) goto L_0x0086
            if (r2 == r5) goto L_0x0074
            if (r2 == r4) goto L_0x0058
            if (r2 != r3) goto L_0x0050
            java.lang.Object r1 = r0.f35053e
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r0.f35052d
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r0.f35051c
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r0.f35050b
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r0 = r0.f35049a
            java.lang.String r0 = (java.lang.String) r0
            sk.u.b(r12)
            r5 = r1
            r1 = r0
            r9 = r3
            r3 = r2
            r2 = r4
            r4 = r9
            goto L_0x0128
        L_0x0050:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x0058:
            java.lang.Object r2 = r0.f35053e
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r4 = r0.f35052d
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r0.f35051c
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r0.f35050b
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r0.f35049a
            com.sumsub.sns.geo.presentation.d r7 = (com.sumsub.sns.geo.presentation.d) r7
            sk.u.b(r12)
            r9 = r6
            r6 = r5
            r5 = r9
            goto L_0x010c
        L_0x0074:
            java.lang.Object r2 = r0.f35051c
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r5 = r0.f35050b
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r0.f35049a
            com.sumsub.sns.geo.presentation.d r6 = (com.sumsub.sns.geo.presentation.d) r6
            sk.u.b(r12)
            r7 = r6
            goto L_0x00e9
        L_0x0086:
            java.lang.Object r2 = r0.f35050b
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r6 = r0.f35049a
            com.sumsub.sns.geo.presentation.d r6 = (com.sumsub.sns.geo.presentation.d) r6
            sk.u.b(r12)
            goto L_0x00d1
        L_0x0092:
            java.lang.Object r2 = r0.f35049a
            com.sumsub.sns.geo.presentation.d r2 = (com.sumsub.sns.geo.presentation.d) r2
            sk.u.b(r12)
            goto L_0x00bc
        L_0x009a:
            sk.u.b(r12)
            kotlin.jvm.internal.s0 r12 = kotlin.jvm.internal.s0.f39155a
            java.lang.Object[] r12 = new java.lang.Object[r7]
            java.lang.String r2 = r11.f35044i
            r8 = 0
            r12[r8] = r2
            java.lang.Object[] r12 = java.util.Arrays.copyOf(r12, r7)
            java.lang.String r2 = "sns_step_%s_title"
            java.lang.String r12 = java.lang.String.format(r2, r12)
            r0.f35049a = r11
            r0.f35056h = r7
            java.lang.Object r12 = r11.getString(r12, r0)
            if (r12 != r1) goto L_0x00bb
            return r1
        L_0x00bb:
            r2 = r11
        L_0x00bc:
            java.lang.String r12 = (java.lang.String) r12
            r0.f35049a = r2
            r0.f35050b = r12
            r0.f35056h = r6
            java.lang.String r6 = "sns_geolocation_detection_description"
            java.lang.Object r6 = r2.getString(r6, r0)
            if (r6 != r1) goto L_0x00cd
            return r1
        L_0x00cd:
            r9 = r2
            r2 = r12
            r12 = r6
            r6 = r9
        L_0x00d1:
            java.lang.String r12 = (java.lang.String) r12
            r0.f35049a = r6
            r0.f35050b = r2
            r0.f35051c = r12
            r0.f35056h = r5
            java.lang.String r5 = "sns_geolocation_detection_cameraFallback"
            java.lang.Object r5 = r6.getString(r5, r0)
            if (r5 != r1) goto L_0x00e4
            return r1
        L_0x00e4:
            r7 = r6
            r9 = r2
            r2 = r12
            r12 = r5
            r5 = r9
        L_0x00e9:
            java.lang.String r12 = (java.lang.String) r12
            com.sumsub.sns.core.data.listener.SNSIconHandler$SNSCommonIcons r6 = com.sumsub.sns.core.data.listener.SNSIconHandler.SNSCommonIcons.LOCATION_ON
            java.lang.String r6 = r6.getImageName()
            r0.f35049a = r7
            r0.f35050b = r5
            r0.f35051c = r2
            r0.f35052d = r12
            r0.f35053e = r6
            r0.f35056h = r4
            java.lang.String r4 = "sns_geolocation_action_allowAccess"
            java.lang.Object r4 = r7.getString(r4, r0)
            if (r4 != r1) goto L_0x0106
            return r1
        L_0x0106:
            r9 = r4
            r4 = r12
            r12 = r9
            r10 = r6
            r6 = r2
            r2 = r10
        L_0x010c:
            java.lang.String r12 = (java.lang.String) r12
            r0.f35049a = r5
            r0.f35050b = r6
            r0.f35051c = r4
            r0.f35052d = r2
            r0.f35053e = r12
            r0.f35056h = r3
            java.lang.String r3 = "sns_geolocation_action_uploadDocument"
            java.lang.Object r0 = r7.getString(r3, r0)
            if (r0 != r1) goto L_0x0123
            return r1
        L_0x0123:
            r3 = r2
            r1 = r5
            r2 = r6
            r5 = r12
            r12 = r0
        L_0x0128:
            r6 = r12
            java.lang.String r6 = (java.lang.String) r6
            com.sumsub.sns.geo.presentation.f$b r12 = new com.sumsub.sns.geo.presentation.f$b
            r0 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.geo.presentation.d.a(kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: b */
    public f.c getDefaultState() {
        return f.c.f35162e;
    }

    public final void a(@NotNull String str) {
        this.f35044i = str;
        this.f35043h++;
        ch.a.a(com.sumsub.sns.core.analytics.f.a(0, 1, (Object) null).a(Action.Geolocation).a().a((Pair<String, ? extends Object>[]) new Pair[]{sk.y.a("attempt", Integer.valueOf(this.f35043h)), sk.y.a("isAuthorized", Boolean.FALSE)}), false, 1, (Object) null);
        SNSViewModel.updateState$default(this, false, new j(this, (kotlin.coroutines.d<? super j>) null), 1, (Object) null);
    }

    public final void a(@NotNull Map<String, Boolean> map) {
        com.sumsub.sns.geo.a aVar = com.sumsub.sns.geo.a.f34974a;
        com.sumsub.sns.geo.a.a(aVar, "SumSubGeo", "handlePermissionResults: " + map, (Throwable) null, 4, (Object) null);
        Boolean bool = map.get("android.permission.ACCESS_COARSE_LOCATION");
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.a(bool, bool2) || Intrinsics.a(map.get("android.permission.ACCESS_FINE_LOCATION"), bool2)) {
            SNSViewModel.updateState$default(this, false, new e((kotlin.coroutines.d<? super e>) null), 1, (Object) null);
            return;
        }
        ch.a.a(com.sumsub.sns.core.analytics.f.a(0, 1, (Object) null).a(Action.Geolocation).l().a((Pair<String, ? extends Object>[]) new Pair[]{sk.y.a("attempt", Integer.valueOf(this.f35043h)), sk.y.a("isAuthorized", Boolean.FALSE)}), false, 1, (Object) null);
        SNSViewModel.updateState$default(this, false, new C0593d(this, (kotlin.coroutines.d<? super C0593d>) null), 1, (Object) null);
    }

    public final void a(Location location) {
        String str;
        com.sumsub.sns.geo.a aVar = com.sumsub.sns.geo.a.f34974a;
        com.sumsub.sns.geo.a.a(aVar, "SumSubGeo", "sendLocation: " + location, (Throwable) null, 4, (Object) null);
        com.sumsub.sns.core.analytics.j j10 = com.sumsub.sns.core.analytics.f.a(0, 1, (Object) null).a(Action.Geolocation).j();
        Pair[] pairArr = new Pair[4];
        pairArr[0] = sk.y.a("attempt", Integer.valueOf(this.f35043h));
        pairArr[1] = sk.y.a("isAuthorized", Boolean.TRUE);
        if (location == null || (str = Float.valueOf(location.getAccuracy()).toString()) == null) {
            str = "N/A";
        }
        pairArr[2] = sk.y.a("accuracy", str);
        pairArr[3] = sk.y.a("is_mock_geo", String.valueOf(location != null ? Boolean.valueOf(com.sumsub.sns.geo.domain.a.a(location)) : null));
        ch.a.a(j10.a((Pair<String, ? extends Object>[]) pairArr), false, 1, (Object) null);
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new l(location, this, (kotlin.coroutines.d<? super l>) null), 3, (Object) null);
    }

    public final void a(int i10) {
        if (i10 == 0) {
            fireEvent(SNSViewModel.OpenAppSettings.INSTANCE);
        } else {
            fireEvent(SNSViewModel.OpenLocationSourceSettings.INSTANCE);
        }
    }
}
