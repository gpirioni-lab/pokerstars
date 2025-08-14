package com.sumsub.sns.presentation.screen.preview.ekyc;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.u0;
import com.sumsub.sns.core.common.o;
import com.sumsub.sns.core.common.v0;
import com.sumsub.sns.core.common.w0;
import com.sumsub.sns.core.data.listener.SNSIconHandler;
import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.data.model.FieldName;
import com.sumsub.sns.core.data.model.SNSException;
import com.sumsub.sns.core.data.model.h;
import com.sumsub.sns.core.data.source.applicant.remote.ConfirmationStatus;
import com.sumsub.sns.core.data.source.applicant.remote.ConfirmationType;
import com.sumsub.sns.core.data.source.applicant.remote.EKycFlowStatus;
import com.sumsub.sns.core.data.source.dynamic.b;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.presentation.form.FieldId;
import com.sumsub.sns.core.presentation.form.HostViewModel;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import com.sumsub.sns.presentation.screen.preview.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.i0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.y;
import ln.m0;
import ln.o0;
import ln.q1;
import ln.y1;
import on.l0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0004\n\u0015\u001c\u001dBE\u0012\u0006\u0010{\u001a\u00020z\u0012\u0006\u0010M\u001a\u00020K\u0012\u0006\u0010P\u001a\u00020N\u0012\u0006\u0010}\u001a\u00020|\u0012\u0006\u0010\u001a\u00020~\u0012\b\u0010\u0001\u001a\u00030\u0001\u0012\b\u0010\u0001\u001a\u00030\u0001¢\u0006\u0006\b\u0001\u0010\u0001J\"\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J\u001c\u0010\r\u001a\u0004\u0018\u00010\u0007*\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002J8\u0010\r\u001a\u0018\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\"\u0010\r\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J\u001c\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0012H\u0002J\u001a\u0010\r\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002J\u0012\u0010\u001c\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0018H\u0002J\u0010\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0018H\u0002J \u0010\r\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 H\u0002J\u0012\u0010\r\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0018H\u0002J\u0010\u0010\n\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0018H\u0002J\u0010\u0010\u0015\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0018H\u0002J\u0012\u0010\r\u001a\u00020\u001a2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002J\b\u0010$\u001a\u00020\u001aH\u0002J\u0012\u0010%\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0018H\u0002J\b\u0010&\u001a\u00020\tH\u0002J\u0017\u0010\r\u001a\u00020'*\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\r\u0010(J\u0017\u0010\n\u001a\u00020)*\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\n\u0010(J\u0013\u0010\r\u001a\u00020'H@ø\u0001\u0000¢\u0006\u0004\b\r\u0010*J\u0013\u0010\n\u001a\u00020)H@ø\u0001\u0000¢\u0006\u0004\b\n\u0010*J\u001b\u0010\r\u001a\u00020\u00162\u0006\u0010,\u001a\u00020+H@ø\u0001\u0000¢\u0006\u0004\b\r\u0010-J\u0019\u0010\r\u001a\u0004\u0018\u00010\u0004*\u00020.H@ø\u0001\u0000¢\u0006\u0004\b\r\u0010/J)\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u00100\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H@ø\u0001\u0000¢\u0006\u0004\b\r\u00101J\b\u00102\u001a\u00020\u001aH\u0014J\b\u00104\u001a\u000203H\u0014J\u0010\u0010\r\u001a\u00020\u001a2\u0006\u00106\u001a\u000205H\u0014J'\u0010\r\u001a\u00020\u001a2\b\u00108\u001a\u0004\u0018\u0001072\b\u0010:\u001a\u0004\u0018\u000109H@ø\u0001\u0000¢\u0006\u0004\b\r\u0010;J\u001a\u0010?\u001a\u00020\u001a2\u0006\u0010=\u001a\u00020<2\b\u0010>\u001a\u0004\u0018\u00010\u0004H\u0016J\u0006\u0010@\u001a\u00020\u001aJ\u0006\u0010A\u001a\u00020\u001aJ\u0006\u0010C\u001a\u00020BJ\u0010\u0010\r\u001a\u00020\u001a2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016J\u0006\u0010D\u001a\u00020\u001aJ\u0006\u0010E\u001a\u00020\u001aJ\u0018\u0010\r\u001a\u00020B2\u0006\u0010G\u001a\u00020F2\b\u0010H\u001a\u0004\u0018\u00010\u0004J\b\u0010I\u001a\u00020\u001aH\u0014J\u0010\u0010\r\u001a\u00020\u001a2\u0006\u0010J\u001a\u00020BH\u0016R\u0014\u0010M\u001a\u00020K8\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010LR\u0014\u0010P\u001a\u00020N8\u0002X\u0004¢\u0006\u0006\n\u0004\bE\u0010OR\u0014\u0010S\u001a\u00020Q8\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010RR\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010TR\u0016\u0010V\u001a\u00020B8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010UR\u0018\u0010Y\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010]\u001a\u00020Z8\u0002X\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010a\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010d\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010f\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\be\u0010cR\u0018\u0010i\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020k0j8\u0002X\u0004¢\u0006\u0006\n\u0004\bl\u0010mRC\u0010u\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00122\u0012\u0010o\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00128B@BX\u0002¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\b\u001c\u0010tR\u001a\u0010y\u001a\b\u0012\u0004\u0012\u00020k0v8VX\u0004¢\u0006\u0006\u001a\u0004\bw\u0010x\u0002\u0004\n\u0002\b\u0019¨\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/ekyc/c;", "Lcom/sumsub/sns/presentation/screen/preview/b;", "Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e;", "Lcom/sumsub/sns/core/presentation/form/HostViewModel;", "", "sourceId", "", "Lcom/sumsub/sns/domain/b;", "fieldsErrors", "Lln/y1;", "b", "Lcom/sumsub/sns/core/data/model/FieldName;", "fieldName", "a", "Lcom/sumsub/sns/core/data/source/dynamic/b$c;", "strings", "country", "Lkotlin/Function2;", "", "info", "Lcom/sumsub/sns/core/data/source/applicant/remote/b;", "c", "", "code", "Lcom/sumsub/sns/core/data/source/applicant/remote/y;", "submitResponse", "", "response", "d", "e", "applicantId", "confirmationId", "Lcom/sumsub/sns/core/data/source/applicant/remote/a;", "data", "Lcom/sumsub/sns/core/data/source/applicant/remote/EKycFlowStatus;", "status", "q", "f", "o", "Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e$a;", "(Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e$e;", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "remaining", "(JLkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/model/SNSException$Api;", "(Lcom/sumsub/sns/core/data/model/SNSException$Api;Lkotlin/coroutines/d;)Ljava/lang/Object;", "item", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "onPrepared", "Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e$b;", "j", "Lcom/sumsub/sns/core/domain/b;", "countriesResultData", "Lcom/sumsub/sns/core/data/model/g;", "applicant", "Lcom/sumsub/sns/core/data/model/e;", "config", "(Lcom/sumsub/sns/core/data/model/g;Lcom/sumsub/sns/core/data/model/e;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "field", "value", "onFieldValueChanged", "p", "m", "", "i", "l", "n", "Landroid/net/Uri;", "url", "aCallbackUrl", "onCleared", "show", "Lcom/sumsub/sns/core/data/source/extensions/a;", "Lcom/sumsub/sns/core/data/source/extensions/a;", "extensionProvider", "Lcom/sumsub/sns/core/data/source/applicant/b;", "Lcom/sumsub/sns/core/data/source/applicant/b;", "applicantRepository", "Lcom/sumsub/sns/core/common/w0;", "Lcom/sumsub/sns/core/common/w0;", "tinValidator", "Lcom/sumsub/sns/core/data/model/g;", "Z", "isSkipable", "r", "Lln/y1;", "countDownTimerJob", "Lln/m0;", "s", "Lln/m0;", "timerScope", "Lcom/sumsub/sns/domain/c;", "t", "Lcom/sumsub/sns/domain/c;", "resources", "u", "Ljava/lang/String;", "currentSourceId", "v", "currentConfirmationId", "w", "Lcom/sumsub/sns/core/data/source/applicant/remote/a;", "lastOAuthConfirmModel", "Lon/x;", "Lcom/sumsub/sns/core/presentation/form/HostViewModel$FormViewState;", "x", "Lon/x;", "_formViewState", "<set-?>", "y", "Lcom/sumsub/sns/core/presentation/screen/base/a;", "k", "()Ljava/util/Map;", "(Ljava/util/Map;)V", "fieldValueCache", "Lon/l0;", "getFormViewState", "()Lon/l0;", "formViewState", "Lcom/sumsub/sns/core/data/model/Document;", "document", "Landroidx/lifecycle/n0;", "savedStateHandle", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "Lcom/sumsub/sns/core/domain/a;", "countriesUseCase", "<init>", "(Lcom/sumsub/sns/core/data/model/Document;Lcom/sumsub/sns/core/data/source/extensions/a;Lcom/sumsub/sns/core/data/source/applicant/b;Landroidx/lifecycle/n0;Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/dynamic/b;Lcom/sumsub/sns/core/domain/a;)V", "z", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class c extends com.sumsub.sns.presentation.screen.preview.b<e> implements HostViewModel {
    static final /* synthetic */ kotlin.reflect.l<Object>[] A = {n0.f(new y(c.class, "fieldValueCache", "getFieldValueCache()Ljava/util/Map;", 0))};
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    public static final b f35442z = new b((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public final com.sumsub.sns.core.data.source.extensions.a f35443m;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public final com.sumsub.sns.core.data.source.applicant.b f35444n;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public final w0 f35445o = new w0();
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public com.sumsub.sns.core.data.model.g f35446p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f35447q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public y1 f35448r;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final m0 f35449s = ln.n0.a(q1.b(Executors.newSingleThreadExecutor()));
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public com.sumsub.sns.domain.c f35450t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public String f35451u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public String f35452v;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public com.sumsub.sns.core.data.source.applicant.remote.a f35453w;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    public final on.x<HostViewModel.FormViewState> f35454x = on.n0.a(new HostViewModel.FormViewState(0, r.j(), (String) null, new HostViewModel.ValidationStrings((String) null, (String) null, 3, (DefaultConstructorMarker) null)));
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    private final com.sumsub.sns.core.presentation.screen.base.a f35455y;

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e;", "state", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.ekyc.SNSEkycViewModel$1", f = "SNSEkycViewModel.kt", l = {}, m = "invokeSuspend")
    static final class a extends kotlin.coroutines.jvm.internal.l implements Function2<e, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35456a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f35457b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c f35458c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(c cVar, kotlin.coroutines.d<? super a> dVar) {
            super(2, dVar);
            this.f35458c = cVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull e eVar, kotlin.coroutines.d<? super Unit> dVar) {
            return ((a) create(eVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            a aVar = new a(this.f35458c, dVar);
            aVar.f35457b = obj;
            return aVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            String str;
            String str2;
            Object unused = d.f();
            if (this.f35456a == 0) {
                sk.u.b(obj);
                e eVar = (e) this.f35457b;
                if (eVar instanceof e.a) {
                    on.x l10 = this.f35458c.f35454x;
                    e.a aVar = (e.a) eVar;
                    CharSequence p10 = aVar.p();
                    if (p10 != null) {
                        str = p10.toString();
                    } else {
                        str = null;
                    }
                    CharSequence o10 = aVar.o();
                    if (o10 != null) {
                        str2 = o10.toString();
                    } else {
                        str2 = null;
                    }
                    l10.setValue(new HostViewModel.FormViewState(0, q.e(new HostViewModel.Page(0, str, str2, aVar.m())), (String) null, new HostViewModel.ValidationStrings((String) null, (String) null, 3, (DefaultConstructorMarker) null)));
                }
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0000XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0000XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0000XT¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00058\u0000XT¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058\u0000XT¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\u00058\u0000XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u00058\u0000XT¢\u0006\u0006\n\u0004\b\f\u0010\u0007R\u0014\u0010\r\u001a\u00020\u00058\u0000XT¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u00058\u0000XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0007R\u0014\u0010\u000f\u001a\u00020\u00058\u0000XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u00058\u0000XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0007R\u0014\u0010\u0011\u001a\u00020\u00058\u0000XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u00058\u0000XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0007R\u0014\u0010\u0013\u001a\u00020\u00058\u0000XT¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u0014\u0010\u0014\u001a\u00020\u00058\u0000XT¢\u0006\u0006\n\u0004\b\u0014\u0010\u0007R\u0014\u0010\u0015\u001a\u00020\u00058\u0000XT¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u0014\u0010\u0016\u001a\u00020\u00058\u0000XT¢\u0006\u0006\n\u0004\b\u0016\u0010\u0007R\u0014\u0010\u0017\u001a\u00020\u00058\u0000XT¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u0014\u0010\u0018\u001a\u00020\u00028\u0000XT¢\u0006\u0006\n\u0004\b\u0018\u0010\u0004R\u0014\u0010\u0019\u001a\u00020\u00058\u0000XT¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007¨\u0006\u001c"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$b;", "", "", "MIN_RESEND_SEC", "J", "", "SNS_CONFIRMATION_RESULT_EKYC_FAILURE_TITLE", "Ljava/lang/String;", "STRING_BUTTON_CONTINUE", "STRING_BUTTON_SKIP", "STRING_CONFIRMATION_CODE_RESEND", "STRING_CONFIRMATION_CODE_RESENDCOUNTDOWN", "STRING_COUNTRY_PLACE_HOLDER", "STRING_ERROR_COMMON", "STRING_ERROR_OTP", "STRING_HINT_KEY", "STRING_LABEL_KEY", "STRING_OTP_SUBTITLE", "STRING_OTP_TITLE", "STRING_SOURCE_INSTRUCTIONS", "STRING_SOURCE_LABEL", "STRING_SOURCE_TRANSLATION_KEY", "STRING_SUBTITLE", "STRING_TITLE", "TICK_INTERVAL", "UNKNOWN_EXCEPTION", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$c;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "a", "Ljava/lang/CharSequence;", "d", "()Ljava/lang/CharSequence;", "errorText", "b", "c", "buttonText", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.presentation.screen.preview.ekyc.c$c  reason: collision with other inner class name */
    public static final class C0614c implements SNSViewModel.SNSViewModelEvent {

        /* renamed from: a  reason: collision with root package name */
        private final CharSequence f35459a;

        /* renamed from: b  reason: collision with root package name */
        private final CharSequence f35460b;

        public C0614c(CharSequence charSequence, CharSequence charSequence2) {
            this.f35459a = charSequence;
            this.f35460b = charSequence2;
        }

        public final CharSequence c() {
            return this.f35460b;
        }

        public final CharSequence d() {
            return this.f35459a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0614c)) {
                return false;
            }
            C0614c cVar = (C0614c) obj;
            return Intrinsics.a(this.f35459a, cVar.f35459a) && Intrinsics.a(this.f35460b, cVar.f35460b);
        }

        public int hashCode() {
            CharSequence charSequence = this.f35459a;
            int i10 = 0;
            int hashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
            CharSequence charSequence2 = this.f35460b;
            if (charSequence2 != null) {
                i10 = charSequence2.hashCode();
            }
            return hashCode + i10;
        }

        @NotNull
        public String toString() {
            return "ErrorEvent(errorText=" + this.f35459a + ", buttonText=" + this.f35460b + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J7\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$d;", "Landroidx/lifecycle/a;", "Landroidx/lifecycle/u0;", "T", "", "key", "Ljava/lang/Class;", "modelClass", "Landroidx/lifecycle/n0;", "state", "create", "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/n0;)Landroidx/lifecycle/u0;", "Lcom/sumsub/sns/core/data/model/Document;", "a", "Lcom/sumsub/sns/core/data/model/Document;", "document", "Lcom/sumsub/sns/core/a;", "b", "Lcom/sumsub/sns/core/a;", "serviceLocator", "Lb3/d;", "owner", "Landroid/os/Bundle;", "args", "<init>", "(Lcom/sumsub/sns/core/data/model/Document;Lb3/d;Lcom/sumsub/sns/core/a;Landroid/os/Bundle;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class d extends androidx.lifecycle.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Document f35461a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final com.sumsub.sns.core.a f35462b;

        public d(@NotNull Document document, @NotNull b3.d dVar, @NotNull com.sumsub.sns.core.a aVar, Bundle bundle) {
            super(dVar, bundle);
            this.f35461a = document;
            this.f35462b = aVar;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public <T extends u0> T create(@NotNull String str, @NotNull Class<T> cls, @NotNull androidx.lifecycle.n0 n0Var) {
            return new c(this.f35461a, this.f35462b.n(), this.f35462b.e(), n0Var, this.f35462b.k(), this.f35462b.m(), new com.sumsub.sns.core.domain.a(this.f35462b.k(), this.f35462b.m()));
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class f {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f35486a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f35487b;

        static {
            int[] iArr = new int[ConfirmationType.values().length];
            iArr[ConfirmationType.OTP.ordinal()] = 1;
            iArr[ConfirmationType.OAUTH.ordinal()] = 2;
            f35486a = iArr;
            int[] iArr2 = new int[EKycFlowStatus.values().length];
            iArr2[EKycFlowStatus.COMPLETED.ordinal()] = 1;
            iArr2[EKycFlowStatus.SKIPPED.ordinal()] = 2;
            iArr2[EKycFlowStatus.REJECTED.ordinal()] = 3;
            f35487b = iArr2;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.ekyc.SNSEkycViewModel$confirmOAuthData$1", f = "SNSEkycViewModel.kt", l = {560}, m = "invokeSuspend")
    static final class g extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35488a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f35489b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f35490c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f35491d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ com.sumsub.sns.core.data.source.applicant.remote.a f35492e;

        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.ekyc.SNSEkycViewModel$confirmOAuthData$1$1", f = "SNSEkycViewModel.kt", l = {572, 573, 575}, m = "invokeSuspend")
        static final class a extends kotlin.coroutines.jvm.internal.l implements Function2<e, kotlin.coroutines.d<? super e>, Object> {

            /* renamed from: a  reason: collision with root package name */
            Object f35493a;

            /* renamed from: b  reason: collision with root package name */
            Object f35494b;

            /* renamed from: c  reason: collision with root package name */
            Object f35495c;

            /* renamed from: d  reason: collision with root package name */
            int f35496d;

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ c f35497e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ Exception f35498f;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(c cVar, Exception exc, kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
                this.f35497e = cVar;
                this.f35498f = exc;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull e eVar, kotlin.coroutines.d<? super e> dVar) {
                return ((a) create(eVar, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new a(this.f35497e, this.f35498f, dVar);
            }

            /* JADX WARNING: Removed duplicated region for block: B:16:0x0051  */
            /* JADX WARNING: Removed duplicated region for block: B:19:0x0063 A[RETURN] */
            /* JADX WARNING: Removed duplicated region for block: B:20:0x0064  */
            /* JADX WARNING: Removed duplicated region for block: B:23:0x0085 A[RETURN] */
            /* JADX WARNING: Removed duplicated region for block: B:24:0x0086  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
                /*
                    r7 = this;
                    java.lang.Object r0 = vk.d.f()
                    int r1 = r7.f35496d
                    r2 = 3
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L_0x003d
                    if (r1 == r4) goto L_0x0039
                    if (r1 == r3) goto L_0x002d
                    if (r1 != r2) goto L_0x0025
                    java.lang.Object r0 = r7.f35495c
                    java.lang.String r0 = (java.lang.String) r0
                    java.lang.Object r1 = r7.f35494b
                    java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                    java.lang.Object r2 = r7.f35493a
                    java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                    sk.u.b(r8)
                    r3 = r0
                    r6 = r2
                L_0x0022:
                    r2 = r1
                    r1 = r6
                    goto L_0x008a
                L_0x0025:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r0)
                    throw r8
                L_0x002d:
                    java.lang.Object r1 = r7.f35494b
                    java.lang.Throwable r1 = (java.lang.Throwable) r1
                    java.lang.Object r3 = r7.f35493a
                    java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                    sk.u.b(r8)
                    goto L_0x0067
                L_0x0039:
                    sk.u.b(r8)
                    goto L_0x004d
                L_0x003d:
                    sk.u.b(r8)
                    com.sumsub.sns.presentation.screen.preview.ekyc.c r8 = r7.f35497e
                    r7.f35496d = r4
                    java.lang.String r1 = "sns_confirmation_result_ekyc_failure_title"
                    java.lang.Object r8 = r8.getString(r1, r7)
                    if (r8 != r0) goto L_0x004d
                    return r0
                L_0x004d:
                    java.lang.String r8 = (java.lang.String) r8
                    if (r8 != 0) goto L_0x0053
                    java.lang.String r8 = "Error"
                L_0x0053:
                    java.lang.Exception r1 = r7.f35498f
                    com.sumsub.sns.presentation.screen.preview.ekyc.c r4 = r7.f35497e
                    r7.f35493a = r8
                    r7.f35494b = r1
                    r7.f35496d = r3
                    java.lang.Object r3 = r4.getStrings(r7)
                    if (r3 != r0) goto L_0x0064
                    return r0
                L_0x0064:
                    r6 = r3
                    r3 = r8
                    r8 = r6
                L_0x0067:
                    com.sumsub.sns.core.data.source.dynamic.b$c r8 = (com.sumsub.sns.core.data.source.dynamic.b.c) r8
                    java.lang.String r1 = com.sumsub.sns.core.common.m.a((java.lang.Throwable) r1, (com.sumsub.sns.core.data.source.dynamic.b.c) r8)
                    com.sumsub.sns.core.data.listener.SNSIconHandler$SNSResultIcons r8 = com.sumsub.sns.core.data.listener.SNSIconHandler.SNSResultIcons.FAILURE
                    java.lang.String r8 = r8.getImageName()
                    com.sumsub.sns.presentation.screen.preview.ekyc.c r4 = r7.f35497e
                    r7.f35493a = r3
                    r7.f35494b = r1
                    r7.f35495c = r8
                    r7.f35496d = r2
                    java.lang.String r2 = "sns_confirmation_result_action_tryAgain"
                    java.lang.Object r2 = r4.getString(r2, r7)
                    if (r2 != r0) goto L_0x0086
                    return r0
                L_0x0086:
                    r6 = r3
                    r3 = r8
                    r8 = r2
                    goto L_0x0022
                L_0x008a:
                    r4 = r8
                    java.lang.CharSequence r4 = (java.lang.CharSequence) r4
                    com.sumsub.sns.presentation.screen.preview.ekyc.c$e$f r8 = new com.sumsub.sns.presentation.screen.preview.ekyc.c$e$f
                    r5 = 1
                    r0 = r8
                    r0.<init>(r1, r2, r3, r4, r5)
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.ekyc.c.g.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(c cVar, String str, String str2, com.sumsub.sns.core.data.source.applicant.remote.a aVar, kotlin.coroutines.d<? super g> dVar) {
            super(2, dVar);
            this.f35489b = cVar;
            this.f35490c = str;
            this.f35491d = str2;
            this.f35492e = aVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((g) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new g(this.f35489b, this.f35490c, this.f35491d, this.f35492e, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f35488a;
            if (i10 == 0) {
                sk.u.b(obj);
                wg.a.a(com.sumsub.log.a.f32454a, "EKyc", "confirmOAuthData ...", (Throwable) null, 4, (Object) null);
                com.sumsub.sns.core.data.source.applicant.b b10 = this.f35489b.f35444n;
                String str = this.f35490c;
                String str2 = this.f35491d;
                com.sumsub.sns.core.data.source.applicant.remote.a aVar = this.f35492e;
                this.f35488a = 1;
                obj = b10.a(str, str2, aVar, (kotlin.coroutines.d<? super com.sumsub.sns.core.data.source.applicant.remote.y>) this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                try {
                    sk.u.b(obj);
                } catch (Exception e10) {
                    this.f35489b.showProgress(false);
                    this.f35489b.a(true);
                    c cVar = this.f35489b;
                    SNSViewModel.updateState$default(cVar, false, new a(cVar, e10, (kotlin.coroutines.d<? super a>) null), 1, (Object) null);
                } catch (Throwable th2) {
                    com.sumsub.sns.presentation.screen.preview.b.a(this.f35489b, th2, (Object) null, 2, (Object) null);
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.f35489b.a((com.sumsub.sns.core.data.source.applicant.remote.y) obj);
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.ekyc.SNSEkycViewModel$confirmOtp$1", f = "SNSEkycViewModel.kt", l = {428}, m = "invokeSuspend")
    static final class h extends kotlin.coroutines.jvm.internal.l implements Function1<kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35499a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f35500b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ com.sumsub.sns.core.data.source.applicant.remote.y f35501c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ CharSequence f35502d;

        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.ekyc.SNSEkycViewModel$confirmOtp$1$1", f = "SNSEkycViewModel.kt", l = {436, 438, 440}, m = "invokeSuspend")
        static final class a extends kotlin.coroutines.jvm.internal.l implements Function2<e, kotlin.coroutines.d<? super e>, Object> {

            /* renamed from: a  reason: collision with root package name */
            Object f35503a;

            /* renamed from: b  reason: collision with root package name */
            Object f35504b;

            /* renamed from: c  reason: collision with root package name */
            int f35505c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ c f35506d;

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ Exception f35507e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ com.sumsub.sns.core.data.source.applicant.remote.y f35508f;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(c cVar, Exception exc, com.sumsub.sns.core.data.source.applicant.remote.y yVar, kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
                this.f35506d = cVar;
                this.f35507e = exc;
                this.f35508f = yVar;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull e eVar, kotlin.coroutines.d<? super e> dVar) {
                return ((a) create(eVar, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new a(this.f35506d, this.f35507e, this.f35508f, dVar);
            }

            /* JADX WARNING: Removed duplicated region for block: B:19:0x0071 A[RETURN] */
            /* JADX WARNING: Removed duplicated region for block: B:20:0x0072  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
                /*
                    r11 = this;
                    java.lang.Object r0 = vk.d.f()
                    int r1 = r11.f35505c
                    r2 = 3
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L_0x0037
                    if (r1 == r4) goto L_0x0033
                    if (r1 == r3) goto L_0x0027
                    if (r1 != r2) goto L_0x001f
                    java.lang.Object r0 = r11.f35504b
                    java.lang.String r0 = (java.lang.String) r0
                    java.lang.Object r1 = r11.f35503a
                    com.sumsub.sns.presentation.screen.preview.ekyc.c$e$e r1 = (com.sumsub.sns.presentation.screen.preview.ekyc.c.e.C0616e) r1
                    sk.u.b(r12)
                    r4 = r0
                    r0 = r1
                    goto L_0x0075
                L_0x001f:
                    java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r12.<init>(r0)
                    throw r12
                L_0x0027:
                    java.lang.Object r1 = r11.f35504b
                    java.lang.Throwable r1 = (java.lang.Throwable) r1
                    java.lang.Object r3 = r11.f35503a
                    com.sumsub.sns.presentation.screen.preview.ekyc.c$e$e r3 = (com.sumsub.sns.presentation.screen.preview.ekyc.c.e.C0616e) r3
                    sk.u.b(r12)
                    goto L_0x005b
                L_0x0033:
                    sk.u.b(r12)
                    goto L_0x0045
                L_0x0037:
                    sk.u.b(r12)
                    com.sumsub.sns.presentation.screen.preview.ekyc.c r12 = r11.f35506d
                    r11.f35505c = r4
                    java.lang.Object r12 = r12.b((kotlin.coroutines.d<? super com.sumsub.sns.presentation.screen.preview.ekyc.c.e.C0616e>) r11)
                    if (r12 != r0) goto L_0x0045
                    return r0
                L_0x0045:
                    com.sumsub.sns.presentation.screen.preview.ekyc.c$e$e r12 = (com.sumsub.sns.presentation.screen.preview.ekyc.c.e.C0616e) r12
                    java.lang.Exception r1 = r11.f35507e
                    com.sumsub.sns.presentation.screen.preview.ekyc.c r4 = r11.f35506d
                    r11.f35503a = r12
                    r11.f35504b = r1
                    r11.f35505c = r3
                    java.lang.Object r3 = r4.getStrings(r11)
                    if (r3 != r0) goto L_0x0058
                    return r0
                L_0x0058:
                    r10 = r3
                    r3 = r12
                    r12 = r10
                L_0x005b:
                    com.sumsub.sns.core.data.source.dynamic.b$c r12 = (com.sumsub.sns.core.data.source.dynamic.b.c) r12
                    java.lang.String r12 = com.sumsub.sns.core.common.m.a((java.lang.Throwable) r1, (com.sumsub.sns.core.data.source.dynamic.b.c) r12)
                    com.sumsub.sns.presentation.screen.preview.ekyc.c r1 = r11.f35506d
                    r11.f35503a = r3
                    r11.f35504b = r12
                    r11.f35505c = r2
                    java.lang.String r2 = "sns_confirmation_code_action_resend"
                    java.lang.Object r1 = r1.getString(r2, r11)
                    if (r1 != r0) goto L_0x0072
                    return r0
                L_0x0072:
                    r4 = r12
                    r12 = r1
                    r0 = r3
                L_0x0075:
                    r3 = r12
                    java.lang.String r3 = (java.lang.String) r3
                    com.sumsub.sns.core.data.source.applicant.remote.y r7 = r11.f35508f
                    r1 = 0
                    r2 = 0
                    r5 = 0
                    r8 = 3
                    r9 = 0
                    com.sumsub.sns.presentation.screen.preview.ekyc.c$e$e r12 = com.sumsub.sns.presentation.screen.preview.ekyc.c.e.C0616e.a(r0, r1, r2, r3, r4, r5, r7, r8, r9)
                    return r12
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.ekyc.c.h.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(c cVar, com.sumsub.sns.core.data.source.applicant.remote.y yVar, CharSequence charSequence, kotlin.coroutines.d<? super h> dVar) {
            super(1, dVar);
            this.f35500b = cVar;
            this.f35501c = yVar;
            this.f35502d = charSequence;
        }

        /* renamed from: a */
        public final Object invoke(kotlin.coroutines.d<? super Unit> dVar) {
            return ((h) create(dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(@NotNull kotlin.coroutines.d<?> dVar) {
            return new h(this.f35500b, this.f35501c, this.f35502d, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            String g10;
            String z10;
            Object f10 = d.f();
            int i10 = this.f35499a;
            if (i10 == 0) {
                sk.u.b(obj);
                y1 d10 = this.f35500b.f35448r;
                if (d10 != null) {
                    y1.a.a(d10, (CancellationException) null, 1, (Object) null);
                }
                com.sumsub.sns.core.data.source.applicant.remote.y yVar = this.f35501c;
                if (yVar == null || (g10 = yVar.g()) == null) {
                    return Unit.f39065a;
                }
                com.sumsub.sns.core.data.model.g a10 = this.f35500b.f35446p;
                if (a10 == null || (z10 = a10.z()) == null) {
                    return Unit.f39065a;
                }
                com.sumsub.sns.core.data.source.applicant.b b10 = this.f35500b.f35444n;
                com.sumsub.sns.core.data.source.applicant.remote.a aVar = new com.sumsub.sns.core.data.source.applicant.remote.a(new com.sumsub.sns.core.data.source.applicant.remote.o(this.f35502d.toString()), (com.sumsub.sns.core.data.source.applicant.remote.l) null, 2, (DefaultConstructorMarker) null);
                this.f35499a = 1;
                obj = b10.a(z10, g10, aVar, (kotlin.coroutines.d<? super com.sumsub.sns.core.data.source.applicant.remote.y>) this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                try {
                    sk.u.b(obj);
                } catch (Exception e10) {
                    c cVar = this.f35500b;
                    SNSViewModel.updateState$default(cVar, false, new a(cVar, e10, this.f35501c, (kotlin.coroutines.d<? super a>) null), 1, (Object) null);
                } catch (Throwable th2) {
                    com.sumsub.sns.presentation.screen.preview.b.a(this.f35500b, th2, (Object) null, 2, (Object) null);
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.f35500b.a((com.sumsub.sns.core.data.source.applicant.remote.y) obj);
            return Unit.f39065a;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.ekyc.SNSEkycViewModel", f = "SNSEkycViewModel.kt", l = {696, 697, 699}, m = "defaultAppDataState")
    static final class i extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f35509a;

        /* renamed from: b  reason: collision with root package name */
        Object f35510b;

        /* renamed from: c  reason: collision with root package name */
        Object f35511c;

        /* renamed from: d  reason: collision with root package name */
        Object f35512d;

        /* renamed from: e  reason: collision with root package name */
        /* synthetic */ Object f35513e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ c f35514f;

        /* renamed from: g  reason: collision with root package name */
        int f35515g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(c cVar, kotlin.coroutines.d<? super i> dVar) {
            super(dVar);
            this.f35514f = cVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f35513e = obj;
            this.f35515g |= Integer.MIN_VALUE;
            return this.f35514f.a((kotlin.coroutines.d<? super e.a>) this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.ekyc.SNSEkycViewModel", f = "SNSEkycViewModel.kt", l = {704, 705, 706}, m = "defaultOtpConfirmState")
    static final class j extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f35516a;

        /* renamed from: b  reason: collision with root package name */
        Object f35517b;

        /* renamed from: c  reason: collision with root package name */
        /* synthetic */ Object f35518c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ c f35519d;

        /* renamed from: e  reason: collision with root package name */
        int f35520e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(c cVar, kotlin.coroutines.d<? super j> dVar) {
            super(dVar);
            this.f35519d = cVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f35518c = obj;
            this.f35520e |= Integer.MIN_VALUE;
            return this.f35519d.b((kotlin.coroutines.d<? super e.C0616e>) this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.ekyc.SNSEkycViewModel", f = "SNSEkycViewModel.kt", l = {738}, m = "formatSourceId")
    static final class k extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f35521a;

        /* renamed from: b  reason: collision with root package name */
        Object f35522b;

        /* renamed from: c  reason: collision with root package name */
        Object f35523c;

        /* renamed from: d  reason: collision with root package name */
        /* synthetic */ Object f35524d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ c f35525e;

        /* renamed from: f  reason: collision with root package name */
        int f35526f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        k(c cVar, kotlin.coroutines.d<? super k> dVar) {
            super(dVar);
            this.f35525e = cVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f35524d = obj;
            this.f35526f |= Integer.MIN_VALUE;
            return this.f35525e.a((String) null, (String) null, (kotlin.coroutines.d<? super String>) this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.ekyc.SNSEkycViewModel", f = "SNSEkycViewModel.kt", l = {716}, m = "getResendCodeText")
    static final class l extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        long f35527a;

        /* renamed from: b  reason: collision with root package name */
        Object f35528b;

        /* renamed from: c  reason: collision with root package name */
        /* synthetic */ Object f35529c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ c f35530d;

        /* renamed from: e  reason: collision with root package name */
        int f35531e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        l(c cVar, kotlin.coroutines.d<? super l> dVar) {
            super(dVar);
            this.f35530d = cVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f35529c = obj;
            this.f35531e |= Integer.MIN_VALUE;
            return this.f35530d.a(0, (kotlin.coroutines.d<? super CharSequence>) this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.ekyc.SNSEkycViewModel$handleOAuthConfirmResponse$1", f = "SNSEkycViewModel.kt", l = {610, 613}, m = "invokeSuspend")
    static final class m extends kotlin.coroutines.jvm.internal.l implements Function2<e, kotlin.coroutines.d<? super e>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f35532a;

        /* renamed from: b  reason: collision with root package name */
        Object f35533b;

        /* renamed from: c  reason: collision with root package name */
        int f35534c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ c f35535d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        m(c cVar, kotlin.coroutines.d<? super m> dVar) {
            super(2, dVar);
            this.f35535d = cVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull e eVar, kotlin.coroutines.d<? super e> dVar) {
            return ((m) create(eVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new m(this.f35535d, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            String str;
            CharSequence charSequence;
            Object f10 = d.f();
            int i10 = this.f35534c;
            if (i10 == 0) {
                sk.u.b(obj);
                c cVar = this.f35535d;
                this.f35534c = 1;
                obj = cVar.getString("sns_confirmation_result_ekyc_failure_title", this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                sk.u.b(obj);
            } else if (i10 == 2) {
                charSequence = (CharSequence) this.f35532a;
                sk.u.b(obj);
                str = (String) this.f35533b;
                return new e.f(charSequence, (CharSequence) null, str, (CharSequence) obj, true);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str2 = (String) obj;
            if (str2 == null) {
                str2 = "Error";
            }
            charSequence = str2;
            String imageName = SNSIconHandler.SNSResultIcons.FAILURE.getImageName();
            c cVar2 = this.f35535d;
            this.f35532a = charSequence;
            this.f35533b = imageName;
            this.f35534c = 2;
            Object a10 = cVar2.getString("sns_confirmation_result_action_tryAgain", this);
            if (a10 == f10) {
                return f10;
            }
            str = imageName;
            obj = a10;
            return new e.f(charSequence, (CharSequence) null, str, (CharSequence) obj, true);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.ekyc.SNSEkycViewModel$handleOtpConfirmResponse$1", f = "SNSEkycViewModel.kt", l = {626, 628, 630}, m = "invokeSuspend")
    static final class n extends kotlin.coroutines.jvm.internal.l implements Function2<e, kotlin.coroutines.d<? super e>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f35536a;

        /* renamed from: b  reason: collision with root package name */
        Object f35537b;

        /* renamed from: c  reason: collision with root package name */
        int f35538c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ c f35539d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ com.sumsub.sns.core.data.source.applicant.remote.y f35540e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        n(c cVar, com.sumsub.sns.core.data.source.applicant.remote.y yVar, kotlin.coroutines.d<? super n> dVar) {
            super(2, dVar);
            this.f35539d = cVar;
            this.f35540e = yVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull e eVar, kotlin.coroutines.d<? super e> dVar) {
            return ((n) create(eVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new n(this.f35539d, this.f35540e, dVar);
        }

        /* JADX WARNING: Removed duplicated region for block: B:19:0x0059  */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x006b A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x006c  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r11.f35538c
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L_0x0033
                if (r1 == r4) goto L_0x002f
                if (r1 == r3) goto L_0x0027
                if (r1 != r2) goto L_0x001f
                java.lang.Object r0 = r11.f35537b
                java.lang.String r0 = (java.lang.String) r0
                java.lang.Object r1 = r11.f35536a
                com.sumsub.sns.presentation.screen.preview.ekyc.c$e$e r1 = (com.sumsub.sns.presentation.screen.preview.ekyc.c.e.C0616e) r1
                sk.u.b(r12)
                r4 = r0
                r0 = r1
                goto L_0x006f
            L_0x001f:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L_0x0027:
                java.lang.Object r1 = r11.f35536a
                com.sumsub.sns.presentation.screen.preview.ekyc.c$e$e r1 = (com.sumsub.sns.presentation.screen.preview.ekyc.c.e.C0616e) r1
                sk.u.b(r12)
                goto L_0x0055
            L_0x002f:
                sk.u.b(r12)
                goto L_0x0041
            L_0x0033:
                sk.u.b(r12)
                com.sumsub.sns.presentation.screen.preview.ekyc.c r12 = r11.f35539d
                r11.f35538c = r4
                java.lang.Object r12 = r12.b((kotlin.coroutines.d<? super com.sumsub.sns.presentation.screen.preview.ekyc.c.e.C0616e>) r11)
                if (r12 != r0) goto L_0x0041
                return r0
            L_0x0041:
                com.sumsub.sns.presentation.screen.preview.ekyc.c$e$e r12 = (com.sumsub.sns.presentation.screen.preview.ekyc.c.e.C0616e) r12
                com.sumsub.sns.presentation.screen.preview.ekyc.c r1 = r11.f35539d
                r11.f35536a = r12
                r11.f35538c = r3
                java.lang.String r3 = "sns_confirmation_code_isNotValid"
                java.lang.Object r1 = r1.getString(r3, r11)
                if (r1 != r0) goto L_0x0052
                return r0
            L_0x0052:
                r10 = r1
                r1 = r12
                r12 = r10
            L_0x0055:
                java.lang.String r12 = (java.lang.String) r12
                if (r12 != 0) goto L_0x005b
                java.lang.String r12 = "Unknown error"
            L_0x005b:
                com.sumsub.sns.presentation.screen.preview.ekyc.c r3 = r11.f35539d
                r11.f35536a = r1
                r11.f35537b = r12
                r11.f35538c = r2
                java.lang.String r2 = "sns_confirmation_code_action_resend"
                java.lang.Object r2 = r3.getString(r2, r11)
                if (r2 != r0) goto L_0x006c
                return r0
            L_0x006c:
                r4 = r12
                r0 = r1
                r12 = r2
            L_0x006f:
                r3 = r12
                java.lang.String r3 = (java.lang.String) r3
                com.sumsub.sns.core.data.source.applicant.remote.y r7 = r11.f35540e
                r1 = 0
                r2 = 0
                r5 = 0
                r8 = 3
                r9 = 0
                com.sumsub.sns.presentation.screen.preview.ekyc.c$e$e r12 = com.sumsub.sns.presentation.screen.preview.ekyc.c.e.C0616e.a(r0, r1, r2, r3, r4, r5, r7, r8, r9)
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.ekyc.c.n.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.ekyc.SNSEkycViewModel", f = "SNSEkycViewModel.kt", l = {143}, m = "onDataLoaded")
    static final class o extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f35541a;

        /* renamed from: b  reason: collision with root package name */
        Object f35542b;

        /* renamed from: c  reason: collision with root package name */
        Object f35543c;

        /* renamed from: d  reason: collision with root package name */
        /* synthetic */ Object f35544d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ c f35545e;

        /* renamed from: f  reason: collision with root package name */
        int f35546f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        o(c cVar, kotlin.coroutines.d<? super o> dVar) {
            super(dVar);
            this.f35545e = cVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f35544d = obj;
            this.f35546f |= Integer.MIN_VALUE;
            return this.f35545e.a((com.sumsub.sns.core.data.model.g) null, (com.sumsub.sns.core.data.model.e) null, (kotlin.coroutines.d<? super Unit>) this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.ekyc.SNSEkycViewModel$onSubmitAppDataClick$1", f = "SNSEkycViewModel.kt", l = {390, 395, 395}, m = "invokeSuspend")
    static final class p extends kotlin.coroutines.jvm.internal.l implements Function1<kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f35547a;

        /* renamed from: b  reason: collision with root package name */
        Object f35548b;

        /* renamed from: c  reason: collision with root package name */
        int f35549c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ c f35550d;

        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "key", "a", "(Ljava/lang/String;)Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
        static final class a extends kotlin.jvm.internal.t implements Function1<String, String> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ c f35551a;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(c cVar) {
                super(1);
                this.f35551a = cVar;
            }

            @NotNull
            /* renamed from: a */
            public final String invoke(@NotNull String str) {
                String str2 = (String) this.f35551a.k().get(str);
                return str2 == null ? "" : str2;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        p(c cVar, kotlin.coroutines.d<? super p> dVar) {
            super(1, dVar);
            this.f35550d = cVar;
        }

        /* renamed from: a */
        public final Object invoke(kotlin.coroutines.d<? super Unit> dVar) {
            return ((p) create(dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(@NotNull kotlin.coroutines.d<?> dVar) {
            return new p(this.f35550d, dVar);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:29:0x00a6, code lost:
            if (r0 != null) goto L_0x00ac;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r20) {
            /*
                r19 = this;
                r1 = r19
                java.lang.Object r2 = vk.d.f()
                int r0 = r1.f35549c
                r3 = 3
                r4 = 1
                r5 = 2
                r6 = 0
                if (r0 == 0) goto L_0x0044
                if (r0 == r4) goto L_0x0037
                if (r0 == r5) goto L_0x002b
                if (r0 != r3) goto L_0x0023
                java.lang.Object r0 = r1.f35548b
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                java.lang.Object r2 = r1.f35547a
                com.sumsub.sns.presentation.screen.preview.ekyc.c r2 = (com.sumsub.sns.presentation.screen.preview.ekyc.c) r2
                sk.u.b(r20)
                r4 = r20
                goto L_0x01fa
            L_0x0023:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r2)
                throw r0
            L_0x002b:
                java.lang.Object r0 = r1.f35547a
                com.sumsub.sns.presentation.screen.preview.ekyc.c r0 = (com.sumsub.sns.presentation.screen.preview.ekyc.c) r0
                sk.u.b(r20)
                r3 = r0
                r0 = r20
                goto L_0x01e5
            L_0x0037:
                sk.u.b(r20)     // Catch:{ Api -> 0x0041, all -> 0x003e }
                r0 = r20
                goto L_0x01a2
            L_0x003e:
                r0 = move-exception
                goto L_0x01c9
            L_0x0041:
                r0 = move-exception
                goto L_0x01cf
            L_0x0044:
                sk.u.b(r20)
                com.sumsub.log.a r7 = com.sumsub.log.a.f32454a
                r10 = 0
                r11 = 4
                r12 = 0
                java.lang.String r8 = "EKyc"
                java.lang.String r9 = "onSubmit"
                wg.a.d(r7, r8, r9, r10, r11, r12)
                com.sumsub.sns.presentation.screen.preview.ekyc.c r0 = r1.f35550d
                r0.f35452v = r6
                com.sumsub.sns.presentation.screen.preview.ekyc.c r0 = r1.f35550d
                r0.f35453w = r6
                com.sumsub.sns.presentation.screen.preview.ekyc.c r0 = r1.f35550d
                com.sumsub.sns.core.data.model.e r0 = r0.getConfig()
                if (r0 == 0) goto L_0x020a
                java.util.Map r0 = r0.v()
                if (r0 != 0) goto L_0x006d
                goto L_0x020a
            L_0x006d:
                com.sumsub.sns.presentation.screen.preview.ekyc.c r7 = r1.f35550d
                java.lang.String r7 = r7.c()
                java.lang.Object r0 = r0.get(r7)
                java.util.List r0 = (java.util.List) r0
                if (r0 == 0) goto L_0x00a8
                com.sumsub.sns.presentation.screen.preview.ekyc.c r7 = r1.f35550d
                java.util.Iterator r0 = r0.iterator()
            L_0x0081:
                boolean r8 = r0.hasNext()
                if (r8 == 0) goto L_0x009d
                java.lang.Object r8 = r0.next()
                r9 = r8
                com.sumsub.sns.core.data.model.j r9 = (com.sumsub.sns.core.data.model.j) r9
                java.lang.String r9 = r9.h()
                java.lang.String r10 = r7.f35451u
                boolean r9 = kotlin.jvm.internal.Intrinsics.a(r9, r10)
                if (r9 == 0) goto L_0x0081
                goto L_0x009e
            L_0x009d:
                r8 = r6
            L_0x009e:
                com.sumsub.sns.core.data.model.j r8 = (com.sumsub.sns.core.data.model.j) r8
                if (r8 == 0) goto L_0x00a8
                java.util.List r0 = r8.g()
                if (r0 != 0) goto L_0x00ac
            L_0x00a8:
                java.util.List r0 = kotlin.collections.r.j()
            L_0x00ac:
                java.util.ArrayList r7 = new java.util.ArrayList
                r7.<init>()
                com.sumsub.sns.core.data.model.h$d r15 = new com.sumsub.sns.core.data.model.h$d
                com.sumsub.sns.core.data.model.FieldName r9 = com.sumsub.sns.core.data.model.FieldName.country
                r10 = 1
                r11 = 0
                r12 = 0
                r13 = 0
                r14 = 0
                r16 = 0
                r17 = 124(0x7c, float:1.74E-43)
                r18 = 0
                r8 = r15
                r3 = r15
                r15 = r16
                r16 = r17
                r17 = r18
                r8.<init>((com.sumsub.sns.core.data.model.FieldName) r9, (boolean) r10, (com.sumsub.sns.core.data.model.FieldType) r11, (java.lang.String) r12, (java.util.List) r13, (com.sumsub.sns.core.data.model.o) r14, (java.lang.String) r15, (int) r16, (kotlin.jvm.internal.DefaultConstructorMarker) r17)
                r7.add(r3)
                r7.addAll(r0)
                java.util.List r0 = okhttp3.internal.Util.toImmutableList(r7)
                com.sumsub.sns.presentation.screen.preview.ekyc.c$p$a r13 = new com.sumsub.sns.presentation.screen.preview.ekyc.c$p$a
                com.sumsub.sns.presentation.screen.preview.ekyc.c r3 = r1.f35550d
                r13.<init>(r3)
                kotlin.sequences.Sequence r7 = kotlin.collections.z.V(r0)
                com.sumsub.sns.presentation.screen.preview.ekyc.c r3 = r1.f35550d
                com.sumsub.sns.core.data.source.dynamic.b$c r8 = r3.getStrings()
                com.sumsub.sns.presentation.screen.preview.ekyc.c r3 = r1.f35550d
                com.sumsub.sns.core.common.w0 r9 = r3.f35445o
                com.sumsub.sns.presentation.screen.preview.ekyc.c r3 = r1.f35550d
                com.sumsub.sns.domain.c r10 = r3.f35450t
                r11 = 0
                r14 = 24
                r15 = 0
                java.util.List r3 = com.sumsub.sns.presentation.utils.c.a(r7, r8, r9, r10, r11, r12, r13, r14, r15)
                if (r3 == 0) goto L_0x012c
                com.sumsub.sns.presentation.screen.preview.ekyc.c r0 = r1.f35550d
                com.sumsub.log.a r4 = com.sumsub.log.a.f32454a
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r5 = "onSubmit: "
                r2.append(r5)
                int r5 = r3.size()
                r2.append(r5)
                java.lang.String r5 = " field errors encountered"
                r2.append(r5)
                java.lang.String r6 = r2.toString()
                r7 = 0
                r8 = 4
                r9 = 0
                java.lang.String r5 = "EKyc"
                wg.a.d(r4, r5, r6, r7, r8, r9)
                java.lang.String r2 = r0.c()
                ln.y1 unused = r0.a((java.lang.String) r2, (java.util.List<com.sumsub.sns.domain.b>) r3)
                kotlin.Unit r0 = kotlin.Unit.f39065a
                return r0
            L_0x012c:
                com.sumsub.sns.presentation.screen.preview.ekyc.c r3 = r1.f35550d
                com.sumsub.sns.core.data.model.g r3 = r3.f35446p
                if (r3 == 0) goto L_0x0207
                java.lang.String r3 = r3.z()
                if (r3 != 0) goto L_0x013c
                goto L_0x0207
            L_0x013c:
                com.sumsub.sns.presentation.screen.preview.ekyc.c r7 = r1.f35550d
                r8 = 10
                int r8 = kotlin.collections.s.u(r0, r8)
                int r8 = kotlin.collections.m0.e(r8)
                r9 = 16
                int r8 = hl.m.d(r8, r9)
                java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
                r9.<init>(r8)
                java.util.Iterator r0 = r0.iterator()
            L_0x0157:
                boolean r8 = r0.hasNext()
                if (r8 == 0) goto L_0x018d
                java.lang.Object r8 = r0.next()
                com.sumsub.sns.core.data.model.h$d r8 = (com.sumsub.sns.core.data.model.h.d) r8
                com.sumsub.sns.core.data.model.FieldName r10 = r8.q()
                java.lang.String r10 = r10.getValue()
                java.util.Map r11 = r7.k()
                java.lang.String r8 = r8.b()
                java.lang.Object r8 = r11.get(r8)
                java.lang.String r8 = (java.lang.String) r8
                if (r8 != 0) goto L_0x017d
                java.lang.String r8 = ""
            L_0x017d:
                kotlin.Pair r8 = sk.y.a(r10, r8)
                java.lang.Object r10 = r8.c()
                java.lang.Object r8 = r8.d()
                r9.put(r10, r8)
                goto L_0x0157
            L_0x018d:
                com.sumsub.sns.presentation.screen.preview.ekyc.c r0 = r1.f35550d     // Catch:{ Api -> 0x0041, all -> 0x003e }
                com.sumsub.sns.core.data.source.applicant.remote.b r0 = r0.c((java.util.Map<java.lang.String, java.lang.String>) r9)     // Catch:{ Api -> 0x0041, all -> 0x003e }
                com.sumsub.sns.presentation.screen.preview.ekyc.c r7 = r1.f35550d     // Catch:{ Api -> 0x0041, all -> 0x003e }
                com.sumsub.sns.core.data.source.applicant.b r7 = r7.f35444n     // Catch:{ Api -> 0x0041, all -> 0x003e }
                r1.f35549c = r4     // Catch:{ Api -> 0x0041, all -> 0x003e }
                java.lang.Object r0 = r7.a((java.lang.String) r3, (com.sumsub.sns.core.data.source.applicant.remote.b) r0, (kotlin.coroutines.d<? super com.sumsub.sns.core.data.source.applicant.remote.y>) r1)     // Catch:{ Api -> 0x0041, all -> 0x003e }
                if (r0 != r2) goto L_0x01a2
                return r2
            L_0x01a2:
                com.sumsub.sns.core.data.source.applicant.remote.y r0 = (com.sumsub.sns.core.data.source.applicant.remote.y) r0     // Catch:{ Api -> 0x0041, all -> 0x003e }
                com.sumsub.log.a r7 = com.sumsub.log.a.f32454a     // Catch:{ Api -> 0x0041, all -> 0x003e }
                com.sumsub.sns.presentation.screen.preview.ekyc.c r3 = r1.f35550d     // Catch:{ Api -> 0x0041, all -> 0x003e }
                java.lang.String r8 = com.sumsub.log.c.a(r3)     // Catch:{ Api -> 0x0041, all -> 0x003e }
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Api -> 0x0041, all -> 0x003e }
                r3.<init>()     // Catch:{ Api -> 0x0041, all -> 0x003e }
                java.lang.String r4 = "Submit response: "
                r3.append(r4)     // Catch:{ Api -> 0x0041, all -> 0x003e }
                r3.append(r0)     // Catch:{ Api -> 0x0041, all -> 0x003e }
                java.lang.String r9 = r3.toString()     // Catch:{ Api -> 0x0041, all -> 0x003e }
                r10 = 0
                r11 = 4
                r12 = 0
                wg.a.c(r7, r8, r9, r10, r11, r12)     // Catch:{ Api -> 0x0041, all -> 0x003e }
                com.sumsub.sns.presentation.screen.preview.ekyc.c r3 = r1.f35550d     // Catch:{ Api -> 0x0041, all -> 0x003e }
                r3.d((com.sumsub.sns.core.data.source.applicant.remote.y) r0)     // Catch:{ Api -> 0x0041, all -> 0x003e }
                goto L_0x0204
            L_0x01c9:
                com.sumsub.sns.presentation.screen.preview.ekyc.c r2 = r1.f35550d
                com.sumsub.sns.presentation.screen.preview.b.a(r2, r0, r6, r5, r6)
                goto L_0x0204
            L_0x01cf:
                com.sumsub.sns.presentation.screen.preview.ekyc.c r3 = r1.f35550d
                java.lang.String r4 = r3.c()
                com.sumsub.sns.presentation.screen.preview.ekyc.c.a(r3, r4, r6, r5, r6)
                com.sumsub.sns.presentation.screen.preview.ekyc.c r3 = r1.f35550d
                r1.f35547a = r3
                r1.f35549c = r5
                java.lang.Object r0 = r3.a((com.sumsub.sns.core.data.model.SNSException.Api) r0, (kotlin.coroutines.d<? super java.lang.String>) r1)
                if (r0 != r2) goto L_0x01e5
                return r2
            L_0x01e5:
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                com.sumsub.sns.presentation.screen.preview.ekyc.c r4 = r1.f35550d
                r1.f35547a = r3
                r1.f35548b = r0
                r5 = 3
                r1.f35549c = r5
                java.lang.String r5 = "sns_alert_action_dismiss"
                java.lang.Object r4 = r4.getString(r5, r1)
                if (r4 != r2) goto L_0x01f9
                return r2
            L_0x01f9:
                r2 = r3
            L_0x01fa:
                java.lang.CharSequence r4 = (java.lang.CharSequence) r4
                com.sumsub.sns.presentation.screen.preview.ekyc.c$c r3 = new com.sumsub.sns.presentation.screen.preview.ekyc.c$c
                r3.<init>(r0, r4)
                r2.fireEvent(r3)
            L_0x0204:
                kotlin.Unit r0 = kotlin.Unit.f39065a
                return r0
            L_0x0207:
                kotlin.Unit r0 = kotlin.Unit.f39065a
                return r0
            L_0x020a:
                kotlin.Unit r0 = kotlin.Unit.f39065a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.ekyc.c.p.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.ekyc.SNSEkycViewModel$requestOAuth$1", f = "SNSEkycViewModel.kt", l = {}, m = "invokeSuspend")
    static final class q extends kotlin.coroutines.jvm.internal.l implements Function2<e, kotlin.coroutines.d<? super e>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35552a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f35553b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f35554c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        q(String str, String str2, kotlin.coroutines.d<? super q> dVar) {
            super(2, dVar);
            this.f35553b = str;
            this.f35554c = str2;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull e eVar, kotlin.coroutines.d<? super e> dVar) {
            return ((q) create(eVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new q(this.f35553b, this.f35554c, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f35552a == 0) {
                sk.u.b(obj);
                return new e.d(this.f35553b, this.f35554c);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.ekyc.SNSEkycViewModel$requestOtpConfirmation$1", f = "SNSEkycViewModel.kt", l = {669, 670}, m = "invokeSuspend")
    static final class r extends kotlin.coroutines.jvm.internal.l implements Function2<e, kotlin.coroutines.d<? super e>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35555a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f35556b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c f35557c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ com.sumsub.sns.core.data.source.applicant.remote.y f35558d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        r(c cVar, com.sumsub.sns.core.data.source.applicant.remote.y yVar, kotlin.coroutines.d<? super r> dVar) {
            super(2, dVar);
            this.f35557c = cVar;
            this.f35558d = yVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull e eVar, kotlin.coroutines.d<? super e> dVar) {
            return ((r) create(eVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            r rVar = new r(this.f35557c, this.f35558d, dVar);
            rVar.f35556b = obj;
            return rVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            e.C0616e eVar;
            Object f10 = d.f();
            int i10 = this.f35555a;
            if (i10 == 0) {
                sk.u.b(obj);
                c cVar = this.f35557c;
                this.f35555a = 1;
                obj = cVar.b((e) this.f35556b, (kotlin.coroutines.d<? super e.C0616e>) this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                sk.u.b(obj);
            } else if (i10 == 2) {
                eVar = (e.C0616e) this.f35556b;
                sk.u.b(obj);
                return e.C0616e.a(eVar, (CharSequence) null, (CharSequence) null, (CharSequence) obj, (CharSequence) null, 0, this.f35558d, 27, (Object) null);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e.C0616e eVar2 = (e.C0616e) obj;
            c cVar2 = this.f35557c;
            this.f35556b = eVar2;
            this.f35555a = 2;
            Object a10 = cVar2.a(60, (kotlin.coroutines.d<? super CharSequence>) this);
            if (a10 == f10) {
                return f10;
            }
            eVar = eVar2;
            obj = a10;
            return e.C0616e.a(eVar, (CharSequence) null, (CharSequence) null, (CharSequence) obj, (CharSequence) null, 0, this.f35558d, 27, (Object) null);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "item", "name", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
    static final class s extends kotlin.jvm.internal.t implements Function2<String, String, String> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f35559a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f35560b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f35561c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ b.c f35562d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        s(String str, c cVar, String str2, b.c cVar2) {
            super(2);
            this.f35559a = str;
            this.f35560b = cVar;
            this.f35561c = str2;
            this.f35562d = cVar2;
        }

        /* renamed from: a */
        public final String invoke(@NotNull String str, String str2) {
            String str3;
            String str4;
            com.sumsub.sns.core.data.model.e f10;
            Map<String, Map<String, String>> s10;
            Map map;
            com.sumsub.sns.core.data.model.e f11;
            Map<String, com.sumsub.sns.core.data.model.v> w10;
            com.sumsub.sns.core.data.model.v vVar;
            Map<String, String> c10;
            String a10 = v0.a((List<String>) s.N0(this.f35559a, new char[]{'.'}, false, 0, 6, (Object) null));
            com.sumsub.sns.domain.c i10 = this.f35560b.f35450t;
            if (i10 == null || (f11 = i10.f()) == null || (w10 = f11.w()) == null || (vVar = w10.get(a10)) == null || (c10 = vVar.c()) == null) {
                str3 = null;
            } else {
                str3 = c10.get(str2);
            }
            com.sumsub.sns.domain.c i11 = this.f35560b.f35450t;
            if (i11 == null || (f10 = i11.f()) == null || (s10 = f10.s()) == null || (map = s10.get(this.f35561c)) == null || (str4 = (String) map.get(str2)) == null || !Intrinsics.a(str, "field")) {
                str4 = null;
            }
            b.c cVar = this.f35562d;
            s0 s0Var = s0.f39155a;
            String a11 = cVar.a(String.format("sns_data_%s_%s", Arrays.copyOf(new Object[]{str, str2}, 2)));
            if (str3 != null) {
                if (!Intrinsics.a(str, "field")) {
                    str3 = null;
                }
                if (str3 != null) {
                    return str3;
                }
            }
            if (str4 == null || !Intrinsics.a(str, "field")) {
                str4 = null;
            }
            if (str4 != null) {
                return str4;
            }
            if (a11 != null) {
                return a11;
            }
            if (str2 == null || !Intrinsics.a(str, "field")) {
                return null;
            }
            return str2;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.ekyc.SNSEkycViewModel$showContent$1", f = "SNSEkycViewModel.kt", l = {}, m = "invokeSuspend")
    static final class t extends kotlin.coroutines.jvm.internal.l implements Function2<e, kotlin.coroutines.d<? super e>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35563a;

        t(kotlin.coroutines.d<? super t> dVar) {
            super(2, dVar);
        }

        /* renamed from: a */
        public final Object invoke(@NotNull e eVar, kotlin.coroutines.d<? super e> dVar) {
            return ((t) create(eVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new t(dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f35563a == 0) {
                sk.u.b(obj);
                return e.C0615c.f35472a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.ekyc.SNSEkycViewModel$skipStep$1", f = "SNSEkycViewModel.kt", l = {343, 347, 347}, m = "invokeSuspend")
    static final class u extends kotlin.coroutines.jvm.internal.l implements Function1<kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f35564a;

        /* renamed from: b  reason: collision with root package name */
        Object f35565b;

        /* renamed from: c  reason: collision with root package name */
        int f35566c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ c f35567d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        u(c cVar, kotlin.coroutines.d<? super u> dVar) {
            super(1, dVar);
            this.f35567d = cVar;
        }

        /* renamed from: a */
        public final Object invoke(kotlin.coroutines.d<? super Unit> dVar) {
            return ((u) create(dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(@NotNull kotlin.coroutines.d<?> dVar) {
            return new u(this.f35567d, dVar);
        }

        /* JADX WARNING: Removed duplicated region for block: B:26:0x005f A[Catch:{ Api -> 0x0035, all -> 0x0033 }] */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x0064 A[Catch:{ Api -> 0x0035, all -> 0x0033 }] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r6.f35566c
                r2 = 3
                r3 = 1
                r4 = 2
                r5 = 0
                if (r1 == 0) goto L_0x0037
                if (r1 == r3) goto L_0x002f
                if (r1 == r4) goto L_0x0027
                if (r1 != r2) goto L_0x001f
                java.lang.Object r0 = r6.f35565b
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                java.lang.Object r1 = r6.f35564a
                com.sumsub.sns.presentation.screen.preview.ekyc.c r1 = (com.sumsub.sns.presentation.screen.preview.ekyc.c) r1
                sk.u.b(r7)
                goto L_0x009a
            L_0x001f:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L_0x0027:
                java.lang.Object r1 = r6.f35564a
                com.sumsub.sns.presentation.screen.preview.ekyc.c r1 = (com.sumsub.sns.presentation.screen.preview.ekyc.c) r1
                sk.u.b(r7)
                goto L_0x0085
            L_0x002f:
                sk.u.b(r7)     // Catch:{ Api -> 0x0035, all -> 0x0033 }
                goto L_0x0057
            L_0x0033:
                r7 = move-exception
                goto L_0x0069
            L_0x0035:
                r7 = move-exception
                goto L_0x006f
            L_0x0037:
                sk.u.b(r7)
                com.sumsub.sns.presentation.screen.preview.ekyc.c r7 = r6.f35567d     // Catch:{ Api -> 0x0035, all -> 0x0033 }
                com.sumsub.sns.core.data.model.g r7 = r7.f35446p     // Catch:{ Api -> 0x0035, all -> 0x0033 }
                if (r7 == 0) goto L_0x005a
                java.lang.String r7 = r7.z()     // Catch:{ Api -> 0x0035, all -> 0x0033 }
                if (r7 == 0) goto L_0x005a
                com.sumsub.sns.presentation.screen.preview.ekyc.c r1 = r6.f35567d     // Catch:{ Api -> 0x0035, all -> 0x0033 }
                com.sumsub.sns.core.data.source.applicant.b r1 = r1.f35444n     // Catch:{ Api -> 0x0035, all -> 0x0033 }
                r6.f35566c = r3     // Catch:{ Api -> 0x0035, all -> 0x0033 }
                java.lang.Object r7 = r1.b(r7, r6)     // Catch:{ Api -> 0x0035, all -> 0x0033 }
                if (r7 != r0) goto L_0x0057
                return r0
            L_0x0057:
                com.sumsub.sns.core.data.source.applicant.remote.x r7 = (com.sumsub.sns.core.data.source.applicant.remote.x) r7     // Catch:{ Api -> 0x0035, all -> 0x0033 }
                goto L_0x005b
            L_0x005a:
                r7 = r5
            L_0x005b:
                com.sumsub.sns.presentation.screen.preview.ekyc.c r1 = r6.f35567d     // Catch:{ Api -> 0x0035, all -> 0x0033 }
                if (r7 == 0) goto L_0x0064
                com.sumsub.sns.core.data.source.applicant.remote.EKycFlowStatus r7 = r7.b()     // Catch:{ Api -> 0x0035, all -> 0x0033 }
                goto L_0x0065
            L_0x0064:
                r7 = r5
            L_0x0065:
                r1.a((com.sumsub.sns.core.data.source.applicant.remote.EKycFlowStatus) r7)     // Catch:{ Api -> 0x0035, all -> 0x0033 }
                goto L_0x00a4
            L_0x0069:
                com.sumsub.sns.presentation.screen.preview.ekyc.c r0 = r6.f35567d
                com.sumsub.sns.presentation.screen.preview.b.a(r0, r7, r5, r4, r5)
                goto L_0x00a4
            L_0x006f:
                com.sumsub.sns.presentation.screen.preview.ekyc.c r1 = r6.f35567d
                java.lang.String r3 = r1.c()
                com.sumsub.sns.presentation.screen.preview.ekyc.c.a(r1, r3, r5, r4, r5)
                com.sumsub.sns.presentation.screen.preview.ekyc.c r1 = r6.f35567d
                r6.f35564a = r1
                r6.f35566c = r4
                java.lang.Object r7 = r1.a((com.sumsub.sns.core.data.model.SNSException.Api) r7, (kotlin.coroutines.d<? super java.lang.String>) r6)
                if (r7 != r0) goto L_0x0085
                return r0
            L_0x0085:
                java.lang.CharSequence r7 = (java.lang.CharSequence) r7
                com.sumsub.sns.presentation.screen.preview.ekyc.c r3 = r6.f35567d
                r6.f35564a = r1
                r6.f35565b = r7
                r6.f35566c = r2
                java.lang.String r2 = "sns_alert_action_dismiss"
                java.lang.Object r2 = r3.getString(r2, r6)
                if (r2 != r0) goto L_0x0098
                return r0
            L_0x0098:
                r0 = r7
                r7 = r2
            L_0x009a:
                java.lang.CharSequence r7 = (java.lang.CharSequence) r7
                com.sumsub.sns.presentation.screen.preview.ekyc.c$c r2 = new com.sumsub.sns.presentation.screen.preview.ekyc.c$c
                r2.<init>(r0, r7)
                r1.fireEvent(r2)
            L_0x00a4:
                kotlin.Unit r7 = kotlin.Unit.f39065a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.ekyc.c.u.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.ekyc.SNSEkycViewModel$startResendCodeTimer$1", f = "SNSEkycViewModel.kt", l = {656}, m = "invokeSuspend")
    static final class v extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f35568a;

        /* renamed from: b  reason: collision with root package name */
        Object f35569b;

        /* renamed from: c  reason: collision with root package name */
        int f35570c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ c f35571d;

        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.ekyc.SNSEkycViewModel$startResendCodeTimer$1$1$1", f = "SNSEkycViewModel.kt", l = {651, 653}, m = "invokeSuspend")
        static final class a extends kotlin.coroutines.jvm.internal.l implements Function2<e, kotlin.coroutines.d<? super e>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f35572a;

            /* renamed from: b  reason: collision with root package name */
            /* synthetic */ Object f35573b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ c f35574c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ long f35575d;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(c cVar, long j10, kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
                this.f35574c = cVar;
                this.f35575d = j10;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull e eVar, kotlin.coroutines.d<? super e> dVar) {
                return ((a) create(eVar, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                a aVar = new a(this.f35574c, this.f35575d, dVar);
                aVar.f35573b = obj;
                return aVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                e.C0616e eVar;
                Object f10 = d.f();
                int i10 = this.f35572a;
                if (i10 == 0) {
                    sk.u.b(obj);
                    c cVar = this.f35574c;
                    this.f35572a = 1;
                    obj = cVar.b((e) this.f35573b, (kotlin.coroutines.d<? super e.C0616e>) this);
                    if (obj == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    sk.u.b(obj);
                } else if (i10 == 2) {
                    eVar = (e.C0616e) this.f35573b;
                    sk.u.b(obj);
                    return e.C0616e.a(eVar, (CharSequence) null, (CharSequence) null, (CharSequence) obj, (CharSequence) null, this.f35575d, (com.sumsub.sns.core.data.source.applicant.remote.y) null, 43, (Object) null);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                e.C0616e eVar2 = (e.C0616e) obj;
                c cVar2 = this.f35574c;
                long j10 = this.f35575d;
                this.f35573b = eVar2;
                this.f35572a = 2;
                Object a10 = cVar2.a(j10, (kotlin.coroutines.d<? super CharSequence>) this);
                if (a10 == f10) {
                    return f10;
                }
                eVar = eVar2;
                obj = a10;
                return e.C0616e.a(eVar, (CharSequence) null, (CharSequence) null, (CharSequence) obj, (CharSequence) null, this.f35575d, (com.sumsub.sns.core.data.source.applicant.remote.y) null, 43, (Object) null);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.ekyc.SNSEkycViewModel$startResendCodeTimer$1$2", f = "SNSEkycViewModel.kt", l = {660, 661}, m = "invokeSuspend")
        static final class b extends kotlin.coroutines.jvm.internal.l implements Function2<e, kotlin.coroutines.d<? super e>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f35576a;

            /* renamed from: b  reason: collision with root package name */
            /* synthetic */ Object f35577b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ c f35578c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(c cVar, kotlin.coroutines.d<? super b> dVar) {
                super(2, dVar);
                this.f35578c = cVar;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull e eVar, kotlin.coroutines.d<? super e> dVar) {
                return ((b) create(eVar, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                b bVar = new b(this.f35578c, dVar);
                bVar.f35577b = obj;
                return bVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                e.C0616e eVar;
                Object f10 = d.f();
                int i10 = this.f35576a;
                if (i10 == 0) {
                    sk.u.b(obj);
                    c cVar = this.f35578c;
                    this.f35576a = 1;
                    obj = cVar.b((e) this.f35577b, (kotlin.coroutines.d<? super e.C0616e>) this);
                    if (obj == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    sk.u.b(obj);
                } else if (i10 == 2) {
                    eVar = (e.C0616e) this.f35577b;
                    sk.u.b(obj);
                    return e.C0616e.a(eVar, (CharSequence) null, (CharSequence) null, (CharSequence) obj, (CharSequence) null, 0, (com.sumsub.sns.core.data.source.applicant.remote.y) null, 59, (Object) null);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                e.C0616e eVar2 = (e.C0616e) obj;
                c cVar2 = this.f35578c;
                this.f35577b = eVar2;
                this.f35576a = 2;
                Object a10 = cVar2.getString("sns_confirmation_code_action_resend", this);
                if (a10 == f10) {
                    return f10;
                }
                eVar = eVar2;
                obj = a10;
                return e.C0616e.a(eVar, (CharSequence) null, (CharSequence) null, (CharSequence) obj, (CharSequence) null, 0, (com.sumsub.sns.core.data.source.applicant.remote.y) null, 59, (Object) null);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        v(c cVar, kotlin.coroutines.d<? super v> dVar) {
            super(2, dVar);
            this.f35571d = cVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((v) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new v(this.f35571d, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            c cVar;
            Iterator it;
            Object f10 = d.f();
            int i10 = this.f35570c;
            if (i10 == 0) {
                sk.u.b(obj);
                hl.h n10 = m.n(60, 0);
                cVar = this.f35571d;
                it = n10.iterator();
            } else if (i10 == 1) {
                it = (Iterator) this.f35569b;
                cVar = (c) this.f35568a;
                sk.u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            while (it.hasNext()) {
                SNSViewModel.updateState$default(cVar, false, new a(cVar, ((i0) it).nextLong(), (kotlin.coroutines.d<? super a>) null), 1, (Object) null);
                this.f35568a = cVar;
                this.f35569b = it;
                this.f35570c = 1;
                if (ln.w0.a(1000, this) == f10) {
                    return f10;
                }
            }
            c cVar2 = this.f35571d;
            SNSViewModel.updateState$default(cVar2, false, new b(cVar2, (kotlin.coroutines.d<? super b>) null), 1, (Object) null);
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.ekyc.SNSEkycViewModel$updateCountry$1", f = "SNSEkycViewModel.kt", l = {}, m = "invokeSuspend")
    static final class w extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35579a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f35580b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f35581c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ List<com.sumsub.sns.domain.b> f35582d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        w(c cVar, String str, List<com.sumsub.sns.domain.b> list, kotlin.coroutines.d<? super w> dVar) {
            super(2, dVar);
            this.f35580b = cVar;
            this.f35581c = str;
            this.f35582d = list;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((w) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new w(this.f35580b, this.f35581c, this.f35582d, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Map<String, List<com.sumsub.sns.core.data.model.j>> map;
            List list;
            com.sumsub.sns.core.data.model.j jVar;
            Object unused = d.f();
            if (this.f35579a == 0) {
                sk.u.b(obj);
                wg.a.c(com.sumsub.log.a.f32454a, "EKyc", "Update country, oldCountry=" + this.f35580b.c() + ", newCountry=" + this.f35581c + ", errors=" + this.f35582d.size(), (Throwable) null, 4, (Object) null);
                boolean z10 = true;
                boolean a10 = Intrinsics.a(this.f35580b.c(), this.f35581c) ^ true;
                this.f35580b.a(this.f35581c);
                com.sumsub.sns.core.data.model.e c10 = this.f35580b.getConfig();
                String str = null;
                if (c10 != null) {
                    map = c10.v();
                } else {
                    map = null;
                }
                if (map != null) {
                    list = map.get(this.f35581c);
                } else {
                    list = null;
                }
                if (!a10) {
                    String f10 = this.f35580b.f35451u;
                    if (f10 != null && !r.E(f10)) {
                        z10 = false;
                    }
                    if (!z10) {
                        str = this.f35580b.f35451u;
                        y1 unused2 = this.f35580b.b(str, this.f35582d);
                        return Unit.f39065a;
                    }
                }
                if (!(list == null || (jVar = (com.sumsub.sns.core.data.model.j) z.k0(list, 0)) == null)) {
                    str = jVar.h();
                }
                y1 unused3 = this.f35580b.b(str, this.f35582d);
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.ekyc.SNSEkycViewModel$updateSource$1", f = "SNSEkycViewModel.kt", l = {195, 202, 221, 226, 236}, m = "invokeSuspend")
    static final class x extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f35583a;

        /* renamed from: b  reason: collision with root package name */
        Object f35584b;

        /* renamed from: c  reason: collision with root package name */
        Object f35585c;

        /* renamed from: d  reason: collision with root package name */
        Object f35586d;

        /* renamed from: e  reason: collision with root package name */
        Object f35587e;

        /* renamed from: f  reason: collision with root package name */
        Object f35588f;

        /* renamed from: g  reason: collision with root package name */
        Object f35589g;

        /* renamed from: h  reason: collision with root package name */
        Object f35590h;

        /* renamed from: i  reason: collision with root package name */
        Object f35591i;

        /* renamed from: j  reason: collision with root package name */
        Object f35592j;

        /* renamed from: k  reason: collision with root package name */
        Object f35593k;

        /* renamed from: l  reason: collision with root package name */
        int f35594l;

        /* renamed from: m  reason: collision with root package name */
        int f35595m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ String f35596n;

        /* renamed from: o  reason: collision with root package name */
        final /* synthetic */ c f35597o;

        /* renamed from: p  reason: collision with root package name */
        final /* synthetic */ List<com.sumsub.sns.domain.b> f35598p;

        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.ekyc.SNSEkycViewModel$updateSource$1$11", f = "SNSEkycViewModel.kt", l = {273, 277}, m = "invokeSuspend")
        static final class a extends kotlin.coroutines.jvm.internal.l implements Function2<e, kotlin.coroutines.d<? super e>, Object> {

            /* renamed from: a  reason: collision with root package name */
            Object f35599a;

            /* renamed from: b  reason: collision with root package name */
            int f35600b;

            /* renamed from: c  reason: collision with root package name */
            /* synthetic */ Object f35601c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ c f35602d;

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ String f35603e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ ArrayList<FormItem> f35604f;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(c cVar, String str, ArrayList<FormItem> arrayList, kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
                this.f35602d = cVar;
                this.f35603e = str;
                this.f35604f = arrayList;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull e eVar, kotlin.coroutines.d<? super e> dVar) {
                return ((a) create(eVar, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                a aVar = new a(this.f35602d, this.f35603e, this.f35604f, dVar);
                aVar.f35601c = obj;
                return aVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                String str;
                e.a aVar;
                Object f10 = d.f();
                int i10 = this.f35600b;
                if (i10 == 0) {
                    sk.u.b(obj);
                    c cVar = this.f35602d;
                    this.f35600b = 1;
                    obj = cVar.a((e) this.f35601c, (kotlin.coroutines.d<? super e.a>) this);
                    if (obj == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    sk.u.b(obj);
                } else if (i10 == 2) {
                    sk.u.b(obj);
                    str = (String) this.f35599a;
                    aVar = (e.a) this.f35601c;
                    return e.a.a(aVar, (CharSequence) null, (CharSequence) null, (String) obj, (CharSequence) null, (com.sumsub.sns.domain.c) null, str, this.f35603e, this.f35604f, 27, (Object) null);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                e.a aVar2 = (e.a) obj;
                String e10 = this.f35602d.c();
                c cVar2 = this.f35602d;
                this.f35601c = aVar2;
                this.f35599a = e10;
                this.f35600b = 2;
                Object a10 = cVar2.getString("sns_ekyc_action_continue", this);
                if (a10 == f10) {
                    return f10;
                }
                str = e10;
                aVar = aVar2;
                obj = a10;
                return e.a.a(aVar, (CharSequence) null, (CharSequence) null, (String) obj, (CharSequence) null, (com.sumsub.sns.domain.c) null, str, this.f35603e, this.f35604f, 27, (Object) null);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/sumsub/sns/core/data/model/FieldName;", "fieldName", "", "a", "(Lcom/sumsub/sns/core/data/model/FieldName;)Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
        static final class b extends kotlin.jvm.internal.t implements Function1<FieldName, String> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ c f35605a;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(c cVar) {
                super(1);
                this.f35605a = cVar;
            }

            /* renamed from: a */
            public final String invoke(@NotNull FieldName fieldName) {
                return (String) this.f35605a.k().get(fieldName.getValue());
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        x(String str, c cVar, List<com.sumsub.sns.domain.b> list, kotlin.coroutines.d<? super x> dVar) {
            super(2, dVar);
            this.f35596n = str;
            this.f35597o = cVar;
            this.f35598p = list;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((x) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new x(this.f35596n, this.f35597o, this.f35598p, dVar);
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v6, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v5, resolved type: com.sumsub.sns.core.data.model.j} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:103:0x037d  */
        /* JADX WARNING: Removed duplicated region for block: B:123:0x0415  */
        /* JADX WARNING: Removed duplicated region for block: B:126:0x042d  */
        /* JADX WARNING: Removed duplicated region for block: B:131:0x0257 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x0195  */
        /* JADX WARNING: Removed duplicated region for block: B:28:0x0198  */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x01b3  */
        /* JADX WARNING: Removed duplicated region for block: B:55:0x0243  */
        /* JADX WARNING: Removed duplicated region for block: B:62:0x0279  */
        /* JADX WARNING: Removed duplicated region for block: B:75:0x02d9  */
        /* JADX WARNING: Removed duplicated region for block: B:79:0x031d A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:80:0x031e  */
        /* JADX WARNING: Removed duplicated region for block: B:87:0x0339  */
        /* JADX WARNING: Removed duplicated region for block: B:89:0x033c  */
        /* JADX WARNING: Removed duplicated region for block: B:91:0x034b  */
        /* JADX WARNING: Removed duplicated region for block: B:98:0x036d  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r35) {
            /*
                r34 = this;
                r0 = r34
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.f35595m
                java.lang.String r4 = "Required value was null."
                r5 = 5
                r6 = 4
                r7 = 3
                r8 = 2
                java.lang.String r9 = ""
                r11 = 1
                if (r2 == 0) goto L_0x00c7
                if (r2 == r11) goto L_0x00b7
                if (r2 == r8) goto L_0x0093
                if (r2 == r7) goto L_0x007c
                if (r2 == r6) goto L_0x003d
                if (r2 != r5) goto L_0x0035
                java.lang.Object r1 = r0.f35586d
                java.util.Map r1 = (java.util.Map) r1
                java.lang.Object r2 = r0.f35585c
                com.sumsub.sns.core.data.source.dynamic.b$c r2 = (com.sumsub.sns.core.data.source.dynamic.b.c) r2
                java.lang.Object r5 = r0.f35584b
                java.util.ArrayList r5 = (java.util.ArrayList) r5
                java.lang.Object r6 = r0.f35583a
                java.util.List r6 = (java.util.List) r6
                sk.u.b(r35)
                r3 = r35
                r15 = r5
                goto L_0x0320
            L_0x0035:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L_0x003d:
                int r2 = r0.f35594l
                java.lang.Object r7 = r0.f35593k
                java.util.Collection r7 = (java.util.Collection) r7
                java.lang.Object r8 = r0.f35592j
                java.lang.String r8 = (java.lang.String) r8
                java.lang.Object r13 = r0.f35591i
                java.lang.String r13 = (java.lang.String) r13
                java.lang.Object r14 = r0.f35590h
                com.sumsub.sns.core.data.model.j r14 = (com.sumsub.sns.core.data.model.j) r14
                java.lang.Object r15 = r0.f35589g
                java.util.Iterator r15 = (java.util.Iterator) r15
                java.lang.Object r5 = r0.f35588f
                java.util.Collection r5 = (java.util.Collection) r5
                java.lang.Object r6 = r0.f35587e
                com.sumsub.sns.presentation.screen.preview.ekyc.c r6 = (com.sumsub.sns.presentation.screen.preview.ekyc.c) r6
                java.lang.Object r3 = r0.f35586d
                java.util.Map r3 = (java.util.Map) r3
                java.lang.Object r12 = r0.f35585c
                com.sumsub.sns.core.data.source.dynamic.b$c r12 = (com.sumsub.sns.core.data.source.dynamic.b.c) r12
                java.lang.Object r10 = r0.f35584b
                java.util.ArrayList r10 = (java.util.ArrayList) r10
                java.lang.Object r11 = r0.f35583a
                java.util.List r11 = (java.util.List) r11
                sk.u.b(r35)
                r19 = r15
                r15 = r14
                r14 = r13
                r13 = r12
                r12 = r11
                r11 = r10
                r10 = r8
                r8 = r5
                r5 = r0
                r0 = r35
                goto L_0x02bc
            L_0x007c:
                java.lang.Object r2 = r0.f35586d
                java.util.Map r2 = (java.util.Map) r2
                java.lang.Object r3 = r0.f35585c
                com.sumsub.sns.core.data.source.dynamic.b$c r3 = (com.sumsub.sns.core.data.source.dynamic.b.c) r3
                java.lang.Object r5 = r0.f35584b
                java.util.ArrayList r5 = (java.util.ArrayList) r5
                java.lang.Object r6 = r0.f35583a
                java.util.List r6 = (java.util.List) r6
                sk.u.b(r35)
                r7 = r35
                goto L_0x0234
            L_0x0093:
                int r2 = r0.f35594l
                java.lang.Object r3 = r0.f35587e
                com.sumsub.sns.core.data.model.FieldName r3 = (com.sumsub.sns.core.data.model.FieldName) r3
                java.lang.Object r5 = r0.f35586d
                java.util.Map r5 = (java.util.Map) r5
                java.lang.Object r6 = r0.f35585c
                com.sumsub.sns.core.data.source.dynamic.b$c r6 = (com.sumsub.sns.core.data.source.dynamic.b.c) r6
                java.lang.Object r8 = r0.f35584b
                java.util.ArrayList r8 = (java.util.ArrayList) r8
                java.lang.Object r10 = r0.f35583a
                java.util.List r10 = (java.util.List) r10
                sk.u.b(r35)
                r20 = r3
                r3 = r6
                r6 = r10
                r10 = r2
                r2 = r5
                r5 = r8
                r8 = r35
                goto L_0x0181
            L_0x00b7:
                java.lang.Object r2 = r0.f35584b
                java.util.ArrayList r2 = (java.util.ArrayList) r2
                java.lang.Object r3 = r0.f35583a
                java.util.List r3 = (java.util.List) r3
                sk.u.b(r35)
                r5 = r3
                r3 = r35
                goto L_0x0155
            L_0x00c7:
                sk.u.b(r35)
                com.sumsub.log.a r2 = com.sumsub.log.a.f32454a
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r5 = "Update source, sourceId="
                r3.append(r5)
                java.lang.String r5 = r0.f35596n
                r3.append(r5)
                java.lang.String r12 = r3.toString()
                r13 = 0
                r14 = 4
                r15 = 0
                java.lang.String r11 = "EKyc"
                r10 = r2
                wg.a.c(r10, r11, r12, r13, r14, r15)
                com.sumsub.sns.presentation.screen.preview.ekyc.c r3 = r0.f35597o
                com.sumsub.sns.core.data.model.e r3 = r3.getConfig()
                if (r3 == 0) goto L_0x0437
                java.util.Map r3 = r3.v()
                if (r3 != 0) goto L_0x00f8
                goto L_0x0437
            L_0x00f8:
                com.sumsub.sns.presentation.screen.preview.ekyc.c r5 = r0.f35597o
                java.lang.String r5 = r5.c()
                java.lang.Object r5 = r3.get(r5)
                java.util.List r5 = (java.util.List) r5
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                r6.<init>()
                java.lang.String r10 = "Update source, country="
                r6.append(r10)
                com.sumsub.sns.presentation.screen.preview.ekyc.c r10 = r0.f35597o
                java.lang.String r10 = r10.c()
                r6.append(r10)
                java.lang.String r10 = ", sources="
                r6.append(r10)
                r6.append(r5)
                java.lang.String r10 = ", ekycConfig="
                r6.append(r10)
                r6.append(r3)
                r3 = 44
                r6.append(r3)
                java.lang.String r12 = r6.toString()
                r13 = 0
                r14 = 4
                r15 = 0
                java.lang.String r11 = "EKyc"
                r10 = r2
                wg.a.c(r10, r11, r12, r13, r14, r15)
                com.sumsub.sns.presentation.screen.preview.ekyc.c r2 = r0.f35597o
                java.lang.String r3 = r0.f35596n
                r2.f35451u = r3
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                com.sumsub.sns.presentation.screen.preview.ekyc.c r3 = r0.f35597o
                r0.f35583a = r5
                r0.f35584b = r2
                r6 = 1
                r0.f35595m = r6
                java.lang.Object r3 = r3.getStrings(r0)
                if (r3 != r1) goto L_0x0155
                return r1
            L_0x0155:
                com.sumsub.sns.core.data.source.dynamic.b$c r3 = (com.sumsub.sns.core.data.source.dynamic.b.c) r3
                java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
                r6.<init>()
                com.sumsub.sns.core.data.model.FieldName r10 = com.sumsub.sns.core.data.model.FieldName.country
                com.sumsub.sns.presentation.screen.preview.ekyc.c r11 = r0.f35597o
                r0.f35583a = r5
                r0.f35584b = r2
                r0.f35585c = r3
                r0.f35586d = r6
                r0.f35587e = r10
                r12 = 1
                r0.f35594l = r12
                r0.f35595m = r8
                java.lang.String r8 = "sns_ekyc_country_placeholder"
                java.lang.Object r8 = r11.getString(r8, r0)
                if (r8 != r1) goto L_0x0178
                return r1
            L_0x0178:
                r20 = r10
                r10 = 1
                r33 = r5
                r5 = r2
                r2 = r6
                r6 = r33
            L_0x0181:
                r25 = 0
                r24 = 0
                r23 = 0
                r22 = 0
                r26 = r8
                java.lang.String r26 = (java.lang.String) r26
                r27 = 60
                r28 = 0
                com.sumsub.sns.core.data.model.h$d r8 = new com.sumsub.sns.core.data.model.h$d
                if (r10 == 0) goto L_0x0198
                r21 = 1
                goto L_0x019a
            L_0x0198:
                r21 = 0
            L_0x019a:
                r19 = r8
                r19.<init>((com.sumsub.sns.core.data.model.FieldName) r20, (boolean) r21, (com.sumsub.sns.core.data.model.FieldType) r22, (java.lang.String) r23, (java.util.List) r24, (com.sumsub.sns.core.data.model.o) r25, (java.lang.String) r26, (int) r27, (kotlin.jvm.internal.DefaultConstructorMarker) r28)
                com.sumsub.sns.presentation.screen.preview.ekyc.c r10 = r0.f35597o
                java.lang.String r22 = r10.c()
                com.sumsub.sns.presentation.screen.preview.ekyc.c r10 = r0.f35597o
                com.sumsub.sns.core.data.model.e r23 = r10.getConfig()
                com.sumsub.sns.presentation.screen.preview.ekyc.c r10 = r0.f35597o
                com.sumsub.sns.domain.c r24 = r10.f35450t
                if (r24 == 0) goto L_0x042d
                java.lang.String r10 = r0.f35596n
                if (r10 == 0) goto L_0x01c4
                com.sumsub.sns.presentation.screen.preview.ekyc.c r11 = r0.f35597o
                java.lang.String r12 = r11.c()
                kotlin.jvm.functions.Function2 r10 = r11.a((com.sumsub.sns.core.data.source.dynamic.b.c) r3, (java.lang.String) r12, (java.lang.String) r10)
                r26 = r10
                goto L_0x01c6
            L_0x01c4:
                r26 = 0
            L_0x01c6:
                com.sumsub.sns.presentation.screen.preview.ekyc.c r10 = r0.f35597o
                java.util.List<com.sumsub.sns.domain.b> r11 = r0.f35598p
                com.sumsub.sns.core.data.model.FieldName r12 = com.sumsub.sns.core.data.model.FieldName.country
                com.sumsub.sns.domain.b r10 = r10.a((java.util.List<com.sumsub.sns.domain.b>) r11, (com.sumsub.sns.core.data.model.FieldName) r12)
                if (r10 == 0) goto L_0x01d9
                java.lang.CharSequence r10 = r10.d()
                r27 = r10
                goto L_0x01db
            L_0x01d9:
                r27 = 0
            L_0x01db:
                r28 = 0
                r29 = 0
                r30 = 192(0xc0, float:2.69E-43)
                r31 = 0
                r21 = r8
                r25 = r3
                com.sumsub.sns.core.presentation.form.model.FormItem r8 = com.sumsub.sns.presentation.utils.b.a(r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
                java.lang.String r10 = r8.getValue()
                if (r10 == 0) goto L_0x01ff
                com.sumsub.sns.core.data.source.applicant.remote.g r11 = r8.getItem()
                java.lang.String r11 = r11.p()
                if (r11 != 0) goto L_0x01fc
                r11 = r9
            L_0x01fc:
                r2.put(r11, r10)
            L_0x01ff:
                r5.add(r8)
                if (r6 == 0) goto L_0x02f1
                int r8 = r6.size()
                r10 = 1
                if (r8 <= r10) goto L_0x02f1
                com.sumsub.sns.presentation.screen.preview.ekyc.c r8 = r0.f35597o
                kotlin.jvm.internal.s0 r11 = kotlin.jvm.internal.s0.f39155a
                java.lang.Object[] r11 = new java.lang.Object[r10]
                java.lang.String r12 = "source"
                r13 = 0
                r11[r13] = r12
                java.lang.Object[] r11 = java.util.Arrays.copyOf(r11, r10)
                java.lang.String r10 = "sns_ekyc_%s_title"
                java.lang.String r10 = java.lang.String.format(r10, r11)
                r0.f35583a = r6
                r0.f35584b = r5
                r0.f35585c = r3
                r0.f35586d = r2
                r11 = 0
                r0.f35587e = r11
                r0.f35595m = r7
                java.lang.Object r7 = r8.getString(r10, r0)
                if (r7 != r1) goto L_0x0234
                return r1
            L_0x0234:
                java.lang.String r7 = (java.lang.String) r7
                java.lang.String r8 = r0.f35596n
                java.util.Iterator r10 = r6.iterator()
                r13 = 0
            L_0x023d:
                boolean r11 = r10.hasNext()
                if (r11 == 0) goto L_0x0257
                java.lang.Object r11 = r10.next()
                com.sumsub.sns.core.data.model.j r11 = (com.sumsub.sns.core.data.model.j) r11
                java.lang.String r11 = r11.h()
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r11, r8)
                if (r11 == 0) goto L_0x0254
                goto L_0x0258
            L_0x0254:
                int r13 = r13 + 1
                goto L_0x023d
            L_0x0257:
                r13 = -1
            L_0x0258:
                com.sumsub.sns.presentation.screen.preview.ekyc.c r8 = r0.f35597o
                java.util.ArrayList r10 = new java.util.ArrayList
                r11 = 10
                int r12 = kotlin.collections.s.u(r6, r11)
                r10.<init>(r12)
                java.util.Iterator r11 = r6.iterator()
                r12 = r3
                r15 = r11
                r3 = r2
                r11 = r6
                r6 = r8
                r2 = r13
                r8 = r7
                r7 = r10
                r10 = r5
                r5 = r0
            L_0x0273:
                boolean r13 = r15.hasNext()
                if (r13 == 0) goto L_0x02d9
                java.lang.Object r13 = r15.next()
                r14 = r13
                com.sumsub.sns.core.data.model.j r14 = (com.sumsub.sns.core.data.model.j) r14
                java.lang.String r13 = r14.h()
                if (r13 != 0) goto L_0x0287
                r13 = r9
            L_0x0287:
                java.lang.String r0 = r14.h()
                r5.f35583a = r11
                r5.f35584b = r10
                r5.f35585c = r12
                r5.f35586d = r3
                r5.f35587e = r6
                r5.f35588f = r7
                r5.f35589g = r15
                r5.f35590h = r14
                r5.f35591i = r13
                r5.f35592j = r8
                r5.f35593k = r7
                r5.f35594l = r2
                r19 = r3
                r3 = 4
                r5.f35595m = r3
                java.lang.String r3 = "name"
                java.lang.Object r0 = r6.a((java.lang.String) r3, (java.lang.String) r0, (kotlin.coroutines.d<? super java.lang.String>) r5)
                if (r0 != r1) goto L_0x02b1
                return r1
            L_0x02b1:
                r3 = r19
                r19 = r15
                r15 = r14
                r14 = r13
                r13 = r12
                r12 = r11
                r11 = r10
                r10 = r8
                r8 = r7
            L_0x02bc:
                java.lang.String r0 = (java.lang.String) r0
                if (r0 != 0) goto L_0x02c7
                java.lang.String r0 = r15.h()
                if (r0 != 0) goto L_0x02c7
                r0 = r9
            L_0x02c7:
                com.sumsub.sns.core.data.model.h$e$a$a r15 = new com.sumsub.sns.core.data.model.h$e$a$a
                r15.<init>(r14, r0)
                r7.add(r15)
                r0 = r34
                r7 = r8
                r8 = r10
                r10 = r11
                r11 = r12
                r12 = r13
                r15 = r19
                goto L_0x0273
            L_0x02d9:
                r19 = r3
                java.util.List r7 = (java.util.List) r7
                com.sumsub.sns.core.data.model.h$e$a r0 = new com.sumsub.sns.core.data.model.h$e$a
                r0.<init>(r8, r2, r7)
                java.lang.String r2 = "source_id"
                com.sumsub.sns.core.presentation.form.model.FormItem r0 = com.sumsub.sns.presentation.utils.d.a(r0, r2)
                r10.add(r0)
                r0 = r1
                r6 = r11
                r2 = r12
                r1 = r19
                goto L_0x02f7
            L_0x02f1:
                r0 = r1
                r1 = r2
                r2 = r3
                r10 = r5
                r5 = r34
            L_0x02f7:
                com.sumsub.sns.presentation.screen.preview.ekyc.c r3 = r5.f35597o
                java.lang.String r7 = r5.f35596n
                r5.f35583a = r6
                r5.f35584b = r10
                r5.f35585c = r2
                r5.f35586d = r1
                r8 = 0
                r5.f35587e = r8
                r5.f35588f = r8
                r5.f35589g = r8
                r5.f35590h = r8
                r5.f35591i = r8
                r5.f35592j = r8
                r5.f35593k = r8
                r8 = 5
                r5.f35595m = r8
                java.lang.String r8 = "instructions"
                java.lang.Object r3 = r3.a((java.lang.String) r8, (java.lang.String) r7, (kotlin.coroutines.d<? super java.lang.String>) r5)
                if (r3 != r0) goto L_0x031e
                return r0
            L_0x031e:
                r0 = r5
                r15 = r10
            L_0x0320:
                java.lang.String r3 = (java.lang.String) r3
                if (r3 == 0) goto L_0x0349
                com.sumsub.sns.presentation.screen.preview.ekyc.c r5 = r0.f35597o
                com.sumsub.sns.core.data.source.extensions.a r5 = r5.f35443m
                android.text.Spanned r3 = r5.a(r3)
                if (r3 == 0) goto L_0x0349
                boolean r5 = kotlin.text.r.E(r3)
                r7 = 1
                r5 = r5 ^ r7
                if (r5 == 0) goto L_0x0339
                goto L_0x033a
            L_0x0339:
                r3 = 0
            L_0x033a:
                if (r3 == 0) goto L_0x0349
                com.sumsub.sns.core.data.model.h$e$b r5 = new com.sumsub.sns.core.data.model.h$e$b
                r5.<init>(r3)
                r3 = 0
                com.sumsub.sns.core.presentation.form.model.FormItem r5 = com.sumsub.sns.presentation.utils.d.a(r5, r3, r7, r3)
                r15.add(r5)
            L_0x0349:
                if (r6 == 0) goto L_0x036d
                java.lang.String r3 = r0.f35596n
                java.util.Iterator r5 = r6.iterator()
            L_0x0351:
                boolean r6 = r5.hasNext()
                if (r6 == 0) goto L_0x0369
                java.lang.Object r11 = r5.next()
                r6 = r11
                com.sumsub.sns.core.data.model.j r6 = (com.sumsub.sns.core.data.model.j) r6
                java.lang.String r6 = r6.h()
                boolean r6 = kotlin.jvm.internal.Intrinsics.a(r6, r3)
                if (r6 == 0) goto L_0x0351
                goto L_0x036a
            L_0x0369:
                r11 = 0
            L_0x036a:
                com.sumsub.sns.core.data.model.j r11 = (com.sumsub.sns.core.data.model.j) r11
                goto L_0x036e
            L_0x036d:
                r11 = 0
            L_0x036e:
                com.sumsub.sns.presentation.screen.preview.ekyc.c$x$b r3 = new com.sumsub.sns.presentation.screen.preview.ekyc.c$x$b
                com.sumsub.sns.presentation.screen.preview.ekyc.c r5 = r0.f35597o
                r3.<init>(r5)
                if (r11 == 0) goto L_0x0415
                java.util.List r5 = r11.g()
                if (r5 == 0) goto L_0x0415
                com.sumsub.sns.presentation.screen.preview.ekyc.c r14 = r0.f35597o
                java.util.List<com.sumsub.sns.domain.b> r13 = r0.f35598p
                java.util.ArrayList r12 = new java.util.ArrayList
                r6 = 10
                int r6 = kotlin.collections.s.u(r5, r6)
                r12.<init>(r6)
                java.util.Iterator r16 = r5.iterator()
            L_0x0390:
                boolean r5 = r16.hasNext()
                if (r5 == 0) goto L_0x040b
                java.lang.Object r5 = r16.next()
                com.sumsub.sns.core.data.model.h$d r5 = (com.sumsub.sns.core.data.model.h.d) r5
                com.sumsub.sns.core.data.model.FieldName r6 = r5.q()
                com.sumsub.sns.domain.b r6 = r14.a((java.util.List<com.sumsub.sns.domain.b>) r13, (com.sumsub.sns.core.data.model.FieldName) r6)
                if (r6 == 0) goto L_0x03ab
                java.lang.CharSequence r11 = r6.d()
                goto L_0x03ac
            L_0x03ab:
                r11 = 0
            L_0x03ac:
                java.lang.String r6 = r14.c()
                com.sumsub.sns.core.data.model.e r7 = r14.getConfig()
                com.sumsub.sns.domain.c r8 = r14.f35450t
                if (r8 == 0) goto L_0x0401
                java.lang.String r9 = r14.f35451u
                if (r9 == 0) goto L_0x03ca
                java.lang.String r10 = r14.c()
                kotlin.jvm.functions.Function2 r9 = r14.a((com.sumsub.sns.core.data.source.dynamic.b.c) r2, (java.lang.String) r10, (java.lang.String) r9)
                r10 = r9
                goto L_0x03cb
            L_0x03ca:
                r10 = 0
            L_0x03cb:
                r17 = 0
                r18 = 64
                r19 = 0
                r9 = r2
                r32 = r12
                r12 = r17
                r17 = r13
                r13 = r3
                r20 = r14
                r14 = r18
                r18 = r2
                r2 = r15
                r15 = r19
                com.sumsub.sns.core.presentation.form.model.FormItem r5 = com.sumsub.sns.presentation.utils.b.a(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
                java.lang.String r6 = r5.getValue()
                if (r6 == 0) goto L_0x03f3
                java.lang.String r7 = r5.getFormItemId()
                r1.put(r7, r6)
            L_0x03f3:
                r6 = r32
                r6.add(r5)
                r15 = r2
                r12 = r6
                r13 = r17
                r2 = r18
                r14 = r20
                goto L_0x0390
            L_0x0401:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = r4.toString()
                r0.<init>(r1)
                throw r0
            L_0x040b:
                r6 = r12
                r2 = r15
                boolean r3 = r2.addAll(r6)
                kotlin.coroutines.jvm.internal.b.a(r3)
                goto L_0x0416
            L_0x0415:
                r2 = r15
            L_0x0416:
                com.sumsub.sns.presentation.screen.preview.ekyc.c r3 = r0.f35597o
                r3.d((java.util.Map<java.lang.String, java.lang.String>) r1)
                com.sumsub.sns.presentation.screen.preview.ekyc.c r1 = r0.f35597o
                com.sumsub.sns.presentation.screen.preview.ekyc.c$x$a r3 = new com.sumsub.sns.presentation.screen.preview.ekyc.c$x$a
                java.lang.String r0 = r0.f35596n
                r4 = 0
                r3.<init>(r1, r0, r2, r4)
                r0 = 0
                r2 = 1
                com.sumsub.sns.core.presentation.base.SNSViewModel.updateState$default(r1, r0, r3, r2, r4)
                kotlin.Unit r0 = kotlin.Unit.f39065a
                return r0
            L_0x042d:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = r4.toString()
                r0.<init>(r1)
                throw r0
            L_0x0437:
                kotlin.Unit r0 = kotlin.Unit.f39065a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.ekyc.c.x.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public c(@NotNull Document document, @NotNull com.sumsub.sns.core.data.source.extensions.a aVar, @NotNull com.sumsub.sns.core.data.source.applicant.b bVar, @NotNull androidx.lifecycle.n0 n0Var, @NotNull com.sumsub.sns.core.data.source.common.a aVar2, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar2, @NotNull com.sumsub.sns.core.domain.a aVar3) {
        super(document, n0Var, aVar2, bVar2, aVar3);
        this.f35443m = aVar;
        this.f35444n = bVar;
        this.f35455y = new com.sumsub.sns.core.presentation.screen.base.a(n0Var, "KEY_FIELD_CACHE", n0.i());
        com.sumsub.sns.core.common.x.b(getViewState(), androidx.lifecycle.v0.a(this), new a(this, (kotlin.coroutines.d<? super a>) null));
    }

    private final y1 o() {
        return a(this, c(), (List) null, 2, (Object) null);
    }

    private final void q() {
        y1 y1Var = this.f35448r;
        if (y1Var != null) {
            y1.a.a(y1Var, (CancellationException) null, 1, (Object) null);
        }
        this.f35448r = k.d(this.f35449s, (CoroutineContext) null, (o0) null, new v(this, (kotlin.coroutines.d<? super v>) null), 3, (Object) null);
    }

    @NotNull
    public l0<HostViewModel.FormViewState> getFormViewState() {
        return this.f35454x;
    }

    public final void m() {
        a((Function1<? super kotlin.coroutines.d<? super Unit>, ? extends Object>) new p(this, (kotlin.coroutines.d<? super p>) null));
    }

    public final void n() {
        wg.a.d(com.sumsub.log.a.f32454a, "EKyc", "onTryAgainClick", (Throwable) null, 4, (Object) null);
        o();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        ln.n0.e(this.f35449s, (CancellationException) null, 1, (Object) null);
    }

    public /* synthetic */ void onDeleteFiles(FormItem formItem, List list) {
        ph.c.a(this, formItem, list);
    }

    public void onFieldValueChanged(@NotNull FormItem formItem, String str) {
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        wg.a.a(aVar, "EKyc", "onFieldValueChanged: " + formItem.toShortString() + " -> " + str, (Throwable) null, 4, (Object) null);
        Map<String, String> k10 = k();
        String p10 = formItem.getItem().p();
        if (p10 == null) {
            p10 = "";
        }
        d(com.sumsub.sns.core.common.h.a(k10, p10, str));
        if (formItem instanceof FormItem.CountrySelect) {
            a(this, str, (List) null, 2, (Object) null);
        } else if (Intrinsics.a(formItem.getItem().p(), "source_id")) {
            b(this, str, (List) null, 2, (Object) null);
        }
    }

    public /* synthetic */ void onFieldValuesChanged(FormItem formItem, List list) {
        ph.c.b(this, formItem, list);
    }

    public /* synthetic */ void onPickedFiles(Context context, FieldId fieldId, List list) {
        ph.c.c(this, context, fieldId, list);
    }

    /* access modifiers changed from: protected */
    public void onPrepared() {
        onLoad();
    }

    public final void p() {
        a((Function1<? super kotlin.coroutines.d<? super Unit>, ? extends Object>) new u(this, (kotlin.coroutines.d<? super u>) null));
    }

    @Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e;", "Lcom/sumsub/sns/presentation/screen/preview/b$d;", "<init>", "()V", "a", "b", "c", "d", "e", "f", "Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e$a;", "Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e$b;", "Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e$c;", "Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e$d;", "Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e$e;", "Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e$f;", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static abstract class e extends b.d {

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e$b;", "Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e;", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
        public static final class b extends e {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final b f35471a = new b();

            private b() {
                super((DefaultConstructorMarker) null);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e$c;", "Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e;", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.sumsub.sns.presentation.screen.preview.ekyc.c$e$c  reason: collision with other inner class name */
        public static final class C0615c extends e {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final C0615c f35472a = new C0615c();

            private C0615c() {
                super((DefaultConstructorMarker) null);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e$d;", "Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "url", "b", "c", "callbackUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
        public static final class d extends e {

            /* renamed from: a  reason: collision with root package name */
            private final String f35473a;

            /* renamed from: b  reason: collision with root package name */
            private final String f35474b;

            public d(String str, String str2) {
                super((DefaultConstructorMarker) null);
                this.f35473a = str;
                this.f35474b = str2;
            }

            public final String c() {
                return this.f35474b;
            }

            public final String d() {
                return this.f35473a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                return Intrinsics.a(this.f35473a, dVar.f35473a) && Intrinsics.a(this.f35474b, dVar.f35474b);
            }

            public int hashCode() {
                String str = this.f35473a;
                int i10 = 0;
                int hashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.f35474b;
                if (str2 != null) {
                    i10 = str2.hashCode();
                }
                return hashCode + i10;
            }

            @NotNull
            public String toString() {
                return "OAuth(url=" + this.f35473a + ", callbackUrl=" + this.f35474b + ')';
            }
        }

        @Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b%\u0010&JO\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e$e;", "Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e;", "", "title", "subtitle", "buttonResendCode", "error", "", "secondsRemaining", "Lcom/sumsub/sns/core/data/source/applicant/remote/y;", "submitResponse", "a", "", "toString", "", "hashCode", "", "other", "", "equals", "Ljava/lang/CharSequence;", "l", "()Ljava/lang/CharSequence;", "b", "k", "c", "g", "d", "h", "e", "J", "i", "()J", "f", "Lcom/sumsub/sns/core/data/source/applicant/remote/y;", "j", "()Lcom/sumsub/sns/core/data/source/applicant/remote/y;", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;JLcom/sumsub/sns/core/data/source/applicant/remote/y;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.sumsub.sns.presentation.screen.preview.ekyc.c$e$e  reason: collision with other inner class name */
        public static final class C0616e extends e {

            /* renamed from: a  reason: collision with root package name */
            private final CharSequence f35475a;

            /* renamed from: b  reason: collision with root package name */
            private final CharSequence f35476b;

            /* renamed from: c  reason: collision with root package name */
            private final CharSequence f35477c;

            /* renamed from: d  reason: collision with root package name */
            private final CharSequence f35478d;

            /* renamed from: e  reason: collision with root package name */
            private final long f35479e;

            /* renamed from: f  reason: collision with root package name */
            private final com.sumsub.sns.core.data.source.applicant.remote.y f35480f;

            public C0616e() {
                this((CharSequence) null, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (com.sumsub.sns.core.data.source.applicant.remote.y) null, 63, (DefaultConstructorMarker) null);
            }

            /* JADX WARNING: Illegal instructions before constructor call */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public /* synthetic */ C0616e(java.lang.CharSequence r7, java.lang.CharSequence r8, java.lang.CharSequence r9, java.lang.CharSequence r10, long r11, com.sumsub.sns.core.data.source.applicant.remote.y r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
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
                    if (r7 == 0) goto L_0x0015
                    r2 = r0
                    goto L_0x0016
                L_0x0015:
                    r2 = r9
                L_0x0016:
                    r7 = r14 & 8
                    if (r7 == 0) goto L_0x001c
                    r3 = r0
                    goto L_0x001d
                L_0x001c:
                    r3 = r10
                L_0x001d:
                    r7 = r14 & 16
                    if (r7 == 0) goto L_0x0023
                    r11 = 0
                L_0x0023:
                    r4 = r11
                    r7 = r14 & 32
                    if (r7 == 0) goto L_0x002a
                    r14 = r0
                    goto L_0x002b
                L_0x002a:
                    r14 = r13
                L_0x002b:
                    r7 = r6
                    r8 = r15
                    r9 = r1
                    r10 = r2
                    r11 = r3
                    r12 = r4
                    r7.<init>(r8, r9, r10, r11, r12, r14)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.ekyc.c.e.C0616e.<init>(java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, long, com.sumsub.sns.core.data.source.applicant.remote.y, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
            }

            public static /* synthetic */ C0616e a(C0616e eVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, long j10, com.sumsub.sns.core.data.source.applicant.remote.y yVar, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    charSequence = eVar.f35475a;
                }
                if ((i10 & 2) != 0) {
                    charSequence2 = eVar.f35476b;
                }
                CharSequence charSequence5 = charSequence2;
                if ((i10 & 4) != 0) {
                    charSequence3 = eVar.f35477c;
                }
                CharSequence charSequence6 = charSequence3;
                if ((i10 & 8) != 0) {
                    charSequence4 = eVar.f35478d;
                }
                CharSequence charSequence7 = charSequence4;
                if ((i10 & 16) != 0) {
                    j10 = eVar.f35479e;
                }
                long j11 = j10;
                if ((i10 & 32) != 0) {
                    yVar = eVar.f35480f;
                }
                return eVar.a(charSequence, charSequence5, charSequence6, charSequence7, j11, yVar);
            }

            @NotNull
            public final C0616e a(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, long j10, com.sumsub.sns.core.data.source.applicant.remote.y yVar) {
                return new C0616e(charSequence, charSequence2, charSequence3, charSequence4, j10, yVar);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0616e)) {
                    return false;
                }
                C0616e eVar = (C0616e) obj;
                return Intrinsics.a(this.f35475a, eVar.f35475a) && Intrinsics.a(this.f35476b, eVar.f35476b) && Intrinsics.a(this.f35477c, eVar.f35477c) && Intrinsics.a(this.f35478d, eVar.f35478d) && this.f35479e == eVar.f35479e && Intrinsics.a(this.f35480f, eVar.f35480f);
            }

            public final CharSequence g() {
                return this.f35477c;
            }

            public final CharSequence h() {
                return this.f35478d;
            }

            public int hashCode() {
                CharSequence charSequence = this.f35475a;
                int i10 = 0;
                int hashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
                CharSequence charSequence2 = this.f35476b;
                int hashCode2 = (hashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
                CharSequence charSequence3 = this.f35477c;
                int hashCode3 = (hashCode2 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31;
                CharSequence charSequence4 = this.f35478d;
                int hashCode4 = (((hashCode3 + (charSequence4 == null ? 0 : charSequence4.hashCode())) * 31) + androidx.privacysandbox.ads.adservices.topics.d.a(this.f35479e)) * 31;
                com.sumsub.sns.core.data.source.applicant.remote.y yVar = this.f35480f;
                if (yVar != null) {
                    i10 = yVar.hashCode();
                }
                return hashCode4 + i10;
            }

            public final long i() {
                return this.f35479e;
            }

            public final com.sumsub.sns.core.data.source.applicant.remote.y j() {
                return this.f35480f;
            }

            public final CharSequence k() {
                return this.f35476b;
            }

            public final CharSequence l() {
                return this.f35475a;
            }

            @NotNull
            public String toString() {
                return "OtpConfirm(title=" + this.f35475a + ", subtitle=" + this.f35476b + ", buttonResendCode=" + this.f35477c + ", error=" + this.f35478d + ", secondsRemaining=" + this.f35479e + ", submitResponse=" + this.f35480f + ')';
            }

            public C0616e(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, long j10, com.sumsub.sns.core.data.source.applicant.remote.y yVar) {
                super((DefaultConstructorMarker) null);
                this.f35475a = charSequence;
                this.f35476b = charSequence2;
                this.f35477c = charSequence3;
                this.f35478d = charSequence4;
                this.f35479e = j10;
                this.f35480f = yVar;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0017\u0010\u000e\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\u0003\u0010\rR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e$f;", "Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e;", "", "a", "Ljava/lang/CharSequence;", "d", "()Ljava/lang/CharSequence;", "title", "b", "c", "subtitle", "", "Ljava/lang/String;", "()Ljava/lang/String;", "icon", "primaryButton", "", "e", "Z", "()Z", "isFailure", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/CharSequence;Z)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
        public static final class f extends e {

            /* renamed from: a  reason: collision with root package name */
            private final CharSequence f35481a;

            /* renamed from: b  reason: collision with root package name */
            private final CharSequence f35482b;
            @NotNull

            /* renamed from: c  reason: collision with root package name */
            private final String f35483c;

            /* renamed from: d  reason: collision with root package name */
            private final CharSequence f35484d;

            /* renamed from: e  reason: collision with root package name */
            private final boolean f35485e;

            public f(CharSequence charSequence, CharSequence charSequence2, @NotNull String str, CharSequence charSequence3, boolean z10) {
                super((DefaultConstructorMarker) null);
                this.f35481a = charSequence;
                this.f35482b = charSequence2;
                this.f35483c = str;
                this.f35484d = charSequence3;
                this.f35485e = z10;
            }

            @NotNull
            public final String a() {
                return this.f35483c;
            }

            public final CharSequence b() {
                return this.f35484d;
            }

            public final CharSequence c() {
                return this.f35482b;
            }

            public final CharSequence d() {
                return this.f35481a;
            }

            public final boolean e() {
                return this.f35485e;
            }
        }

        private e() {
        }

        public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Metadata(bv = {}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\b\u0018\u00002\u00020\u0001Bi\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b.\u0010/Jk\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\t\u0010\u0010\u001a\u00020\tHÖ\u0001J\t\u0010\u0012\u001a\u00020\u0011HÖ\u0001J\u0013\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010'R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u00060"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e$a;", "Lcom/sumsub/sns/presentation/screen/preview/ekyc/c$e;", "", "title", "subtitle", "buttonContinue", "buttonSkip", "Lcom/sumsub/sns/domain/c;", "resources", "", "currentCountry", "currentSourceId", "", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "formItems", "a", "toString", "", "hashCode", "", "other", "", "equals", "Ljava/lang/CharSequence;", "p", "()Ljava/lang/CharSequence;", "b", "o", "c", "i", "d", "j", "e", "Lcom/sumsub/sns/domain/c;", "n", "()Lcom/sumsub/sns/domain/c;", "f", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "g", "l", "h", "Ljava/util/List;", "m", "()Ljava/util/List;", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lcom/sumsub/sns/domain/c;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
        public static final class a extends e {

            /* renamed from: a  reason: collision with root package name */
            private final CharSequence f35463a;

            /* renamed from: b  reason: collision with root package name */
            private final CharSequence f35464b;

            /* renamed from: c  reason: collision with root package name */
            private final CharSequence f35465c;

            /* renamed from: d  reason: collision with root package name */
            private final CharSequence f35466d;
            @NotNull

            /* renamed from: e  reason: collision with root package name */
            private final com.sumsub.sns.domain.c f35467e;

            /* renamed from: f  reason: collision with root package name */
            private final String f35468f;

            /* renamed from: g  reason: collision with root package name */
            private final String f35469g;
            @NotNull

            /* renamed from: h  reason: collision with root package name */
            private final List<FormItem> f35470h;

            public a() {
                this((CharSequence) null, (CharSequence) null, (CharSequence) null, (CharSequence) null, (com.sumsub.sns.domain.c) null, (String) null, (String) null, (List) null, 255, (DefaultConstructorMarker) null);
            }

            /* JADX WARNING: Illegal instructions before constructor call */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public /* synthetic */ a(java.lang.CharSequence r16, java.lang.CharSequence r17, java.lang.CharSequence r18, java.lang.CharSequence r19, com.sumsub.sns.domain.c r20, java.lang.String r21, java.lang.String r22, java.util.List r23, int r24, kotlin.jvm.internal.DefaultConstructorMarker r25) {
                /*
                    r15 = this;
                    r0 = r24
                    r1 = r0 & 1
                    r2 = 0
                    if (r1 == 0) goto L_0x0009
                    r1 = r2
                    goto L_0x000b
                L_0x0009:
                    r1 = r16
                L_0x000b:
                    r3 = r0 & 2
                    if (r3 == 0) goto L_0x0011
                    r3 = r2
                    goto L_0x0013
                L_0x0011:
                    r3 = r17
                L_0x0013:
                    r4 = r0 & 4
                    if (r4 == 0) goto L_0x0019
                    r4 = r2
                    goto L_0x001b
                L_0x0019:
                    r4 = r18
                L_0x001b:
                    r5 = r0 & 8
                    if (r5 == 0) goto L_0x0021
                    r5 = r2
                    goto L_0x0023
                L_0x0021:
                    r5 = r19
                L_0x0023:
                    r6 = r0 & 16
                    if (r6 == 0) goto L_0x0036
                    com.sumsub.sns.domain.c r6 = new com.sumsub.sns.domain.c
                    r8 = 0
                    r9 = 0
                    r10 = 0
                    r11 = 0
                    r12 = 0
                    r13 = 31
                    r14 = 0
                    r7 = r6
                    r7.<init>(r8, r9, r10, r11, r12, r13, r14)
                    goto L_0x0038
                L_0x0036:
                    r6 = r20
                L_0x0038:
                    r7 = r0 & 32
                    if (r7 == 0) goto L_0x003e
                    r7 = r2
                    goto L_0x0040
                L_0x003e:
                    r7 = r21
                L_0x0040:
                    r8 = r0 & 64
                    if (r8 == 0) goto L_0x0045
                    goto L_0x0047
                L_0x0045:
                    r2 = r22
                L_0x0047:
                    r0 = r0 & 128(0x80, float:1.794E-43)
                    if (r0 == 0) goto L_0x0050
                    java.util.List r0 = kotlin.collections.r.j()
                    goto L_0x0052
                L_0x0050:
                    r0 = r23
                L_0x0052:
                    r16 = r15
                    r17 = r1
                    r18 = r3
                    r19 = r4
                    r20 = r5
                    r21 = r6
                    r22 = r7
                    r23 = r2
                    r24 = r0
                    r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.ekyc.c.e.a.<init>(java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, com.sumsub.sns.domain.c, java.lang.String, java.lang.String, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
            }

            public static /* synthetic */ a a(a aVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, com.sumsub.sns.domain.c cVar, String str, String str2, List list, int i10, Object obj) {
                a aVar2 = aVar;
                int i11 = i10;
                return aVar.a((i11 & 1) != 0 ? aVar2.f35463a : charSequence, (i11 & 2) != 0 ? aVar2.f35464b : charSequence2, (i11 & 4) != 0 ? aVar2.f35465c : charSequence3, (i11 & 8) != 0 ? aVar2.f35466d : charSequence4, (i11 & 16) != 0 ? aVar2.f35467e : cVar, (i11 & 32) != 0 ? aVar2.f35468f : str, (i11 & 64) != 0 ? aVar2.f35469g : str2, (i11 & 128) != 0 ? aVar2.f35470h : list);
            }

            @NotNull
            public final a a(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, @NotNull com.sumsub.sns.domain.c cVar, String str, String str2, @NotNull List<? extends FormItem> list) {
                return new a(charSequence, charSequence2, charSequence3, charSequence4, cVar, str, str2, list);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return Intrinsics.a(this.f35463a, aVar.f35463a) && Intrinsics.a(this.f35464b, aVar.f35464b) && Intrinsics.a(this.f35465c, aVar.f35465c) && Intrinsics.a(this.f35466d, aVar.f35466d) && Intrinsics.a(this.f35467e, aVar.f35467e) && Intrinsics.a(this.f35468f, aVar.f35468f) && Intrinsics.a(this.f35469g, aVar.f35469g) && Intrinsics.a(this.f35470h, aVar.f35470h);
            }

            public int hashCode() {
                CharSequence charSequence = this.f35463a;
                int i10 = 0;
                int hashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
                CharSequence charSequence2 = this.f35464b;
                int hashCode2 = (hashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
                CharSequence charSequence3 = this.f35465c;
                int hashCode3 = (hashCode2 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31;
                CharSequence charSequence4 = this.f35466d;
                int hashCode4 = (((hashCode3 + (charSequence4 == null ? 0 : charSequence4.hashCode())) * 31) + this.f35467e.hashCode()) * 31;
                String str = this.f35468f;
                int hashCode5 = (hashCode4 + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.f35469g;
                if (str2 != null) {
                    i10 = str2.hashCode();
                }
                return ((hashCode5 + i10) * 31) + this.f35470h.hashCode();
            }

            public final CharSequence i() {
                return this.f35465c;
            }

            public final CharSequence j() {
                return this.f35466d;
            }

            public final String k() {
                return this.f35468f;
            }

            public final String l() {
                return this.f35469g;
            }

            @NotNull
            public final List<FormItem> m() {
                return this.f35470h;
            }

            @NotNull
            public final com.sumsub.sns.domain.c n() {
                return this.f35467e;
            }

            public final CharSequence o() {
                return this.f35464b;
            }

            public final CharSequence p() {
                return this.f35463a;
            }

            @NotNull
            public String toString() {
                return "AppData(title=" + this.f35463a + ", subtitle=" + this.f35464b + ", buttonContinue=" + this.f35465c + ", buttonSkip=" + this.f35466d + ", resources=" + this.f35467e + ", currentCountry=" + this.f35468f + ", currentSourceId=" + this.f35469g + ", formItems=" + this.f35470h + ')';
            }

            public a(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, @NotNull com.sumsub.sns.domain.c cVar, String str, String str2, @NotNull List<? extends FormItem> list) {
                super((DefaultConstructorMarker) null);
                this.f35463a = charSequence;
                this.f35464b = charSequence2;
                this.f35465c = charSequence3;
                this.f35466d = charSequence4;
                this.f35467e = cVar;
                this.f35468f = str;
                this.f35469g = str2;
                this.f35470h = list;
            }
        }
    }

    /* access modifiers changed from: private */
    public final void d(Map<String, String> map) {
        this.f35455y.a(this, A[0], map);
    }

    private final void e(com.sumsub.sns.core.data.source.applicant.remote.y yVar) {
        com.sumsub.sns.core.data.source.applicant.remote.k m10 = yVar.m();
        String c10 = m10 != null ? m10.c() : null;
        com.sumsub.sns.core.data.source.applicant.remote.k m11 = yVar.m();
        String e10 = m11 != null ? m11.e() : null;
        if (!(e10 == null || e10.length() == 0)) {
            if (!(c10 == null || c10.length() == 0)) {
                SNSViewModel.updateState$default(this, false, new q(e10, c10, (kotlin.coroutines.d<? super q>) null), 1, (Object) null);
                return;
            }
        }
        com.sumsub.sns.presentation.screen.preview.b.a(this, new Exception("url or redirect url is empty"), (Object) null, 2, (Object) null);
    }

    private final void f(com.sumsub.sns.core.data.source.applicant.remote.y yVar) {
        SNSViewModel.updateState$default(this, false, new r(this, yVar, (kotlin.coroutines.d<? super r>) null), 1, (Object) null);
        q();
    }

    /* access modifiers changed from: private */
    public final Map<String, String> k() {
        return (Map) this.f35455y.a(this, A[0]);
    }

    public final boolean i() {
        boolean z10;
        y1 y1Var = this.f35448r;
        if (y1Var != null) {
            y1.a.a(y1Var, (CancellationException) null, 1, (Object) null);
        }
        e eVar = (e) currentState();
        if (eVar instanceof e.d) {
            z10 = true;
        } else {
            z10 = eVar instanceof e.C0616e;
        }
        if (!z10) {
            return true;
        }
        o();
        return false;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: j */
    public e.b getDefaultState() {
        return e.b.f35471a;
    }

    public final void l() {
        wg.a.d(com.sumsub.log.a.f32454a, "EKyc", "onCloseOAuthClick", (Throwable) null, 4, (Object) null);
        o();
    }

    /* access modifiers changed from: private */
    public final void d(com.sumsub.sns.core.data.source.applicant.remote.y yVar) {
        if (yVar != null) {
            if (yVar.q() == EKycFlowStatus.CONFIRMATION_REQUIRED) {
                this.f35452v = yVar.g();
                ConfirmationType k10 = yVar.k();
                int i10 = k10 == null ? -1 : f.f35486a[k10.ordinal()];
                if (i10 == 1) {
                    f(yVar);
                } else if (i10 != 2) {
                    a(yVar.q());
                } else {
                    e(yVar);
                }
            } else {
                a(yVar.q());
            }
        }
    }

    /* access modifiers changed from: private */
    public final com.sumsub.sns.core.data.source.applicant.remote.b c(Map<String, String> map) {
        Map<String, List<com.sumsub.sns.core.data.model.j>> v10;
        Object obj;
        com.sumsub.sns.core.data.model.e config = getConfig();
        if (config == null || (v10 = config.v()) == null) {
            throw new IllegalArgumentException("eKycConfig is null");
        }
        String c10 = c();
        if (c10 != null) {
            List list = v10.get(c10);
            if (list != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (Intrinsics.a(((com.sumsub.sns.core.data.model.j) obj).h(), this.f35451u)) {
                        break;
                    }
                }
                com.sumsub.sns.core.data.model.j jVar = (com.sumsub.sns.core.data.model.j) obj;
                if (jVar != null) {
                    if (Intrinsics.a(jVar.f(), "TAX_PAYER_NUMBER_DOC")) {
                        return new com.sumsub.sns.core.data.source.applicant.remote.b((Map) null, (Map) map, 1, (DefaultConstructorMarker) null);
                    }
                    Map z10 = n0.z(map);
                    String f10 = jVar.f();
                    if (f10 != null) {
                        z10.put("idDocType", f10);
                    }
                    return new com.sumsub.sns.core.data.source.applicant.remote.b(z10, (Map) null, 2, (DefaultConstructorMarker) null);
                }
            }
            throw new IllegalArgumentException("ApplicantDataSource is null");
        }
        throw new IllegalArgumentException("country is null");
    }

    static /* synthetic */ y1 b(c cVar, String str, List list, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = r.j();
        }
        return cVar.b(str, (List<com.sumsub.sns.domain.b>) list);
    }

    /* access modifiers changed from: private */
    public final y1 b(String str, List<com.sumsub.sns.domain.b> list) {
        return k.d(androidx.lifecycle.v0.a(this), (CoroutineContext) null, (o0) null, new x(str, this, list, (kotlin.coroutines.d<? super x>) null), 3, (Object) null);
    }

    private final void b(com.sumsub.sns.core.data.source.applicant.remote.y yVar) {
        if (yVar.q() == EKycFlowStatus.CONFIRMATION_REQUIRED && yVar.i() == ConfirmationStatus.RETRY) {
            showProgress(false);
            a(true);
            SNSViewModel.updateState$default(this, false, new m(this, (kotlin.coroutines.d<? super m>) null), 1, (Object) null);
            return;
        }
        a(yVar.q());
    }

    private final void c(com.sumsub.sns.core.data.source.applicant.remote.y yVar) {
        if (yVar.i() == ConfirmationStatus.RETRY) {
            SNSViewModel.updateState$default(this, false, new n(this, yVar, (kotlin.coroutines.d<? super n>) null), 1, (Object) null);
        } else {
            f(yVar);
        }
    }

    /* access modifiers changed from: private */
    public final Object b(e eVar, kotlin.coroutines.d<? super e.C0616e> dVar) {
        e.C0616e eVar2 = eVar instanceof e.C0616e ? (e.C0616e) eVar : null;
        return eVar2 == null ? b(dVar) : eVar2;
    }

    /* access modifiers changed from: protected */
    public void a(@NotNull com.sumsub.sns.core.domain.b bVar) {
        String c10 = c();
        if (c10 == null) {
            c10 = bVar.i();
        }
        a(c10);
        a(bVar.h());
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0075 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x008a A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(kotlin.coroutines.d<? super com.sumsub.sns.presentation.screen.preview.ekyc.c.e.C0616e> r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.sumsub.sns.presentation.screen.preview.ekyc.c.j
            if (r0 == 0) goto L_0x0013
            r0 = r12
            com.sumsub.sns.presentation.screen.preview.ekyc.c$j r0 = (com.sumsub.sns.presentation.screen.preview.ekyc.c.j) r0
            int r1 = r0.f35520e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f35520e = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.presentation.screen.preview.ekyc.c$j r0 = new com.sumsub.sns.presentation.screen.preview.ekyc.c$j
            r0.<init>(r11, r12)
        L_0x0018:
            java.lang.Object r12 = r0.f35518c
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f35520e
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x0054
            if (r2 == r5) goto L_0x004c
            if (r2 == r4) goto L_0x0040
            if (r2 != r3) goto L_0x0038
            java.lang.Object r1 = r0.f35517b
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.f35516a
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            sk.u.b(r12)
            r3 = r0
            goto L_0x008e
        L_0x0038:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x0040:
            java.lang.Object r2 = r0.f35517b
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            java.lang.Object r4 = r0.f35516a
            com.sumsub.sns.presentation.screen.preview.ekyc.c r4 = (com.sumsub.sns.presentation.screen.preview.ekyc.c) r4
            sk.u.b(r12)
            goto L_0x007a
        L_0x004c:
            java.lang.Object r2 = r0.f35516a
            com.sumsub.sns.presentation.screen.preview.ekyc.c r2 = (com.sumsub.sns.presentation.screen.preview.ekyc.c) r2
            sk.u.b(r12)
            goto L_0x0065
        L_0x0054:
            sk.u.b(r12)
            r0.f35516a = r11
            r0.f35520e = r5
            r5 = 60
            java.lang.Object r12 = r11.a((long) r5, (kotlin.coroutines.d<? super java.lang.CharSequence>) r0)
            if (r12 != r1) goto L_0x0064
            return r1
        L_0x0064:
            r2 = r11
        L_0x0065:
            java.lang.CharSequence r12 = (java.lang.CharSequence) r12
            r0.f35516a = r2
            r0.f35517b = r12
            r0.f35520e = r4
            java.lang.String r4 = "sns_confirmation_code_ekyc_title"
            java.lang.Object r4 = r2.getString(r4, r0)
            if (r4 != r1) goto L_0x0076
            return r1
        L_0x0076:
            r10 = r2
            r2 = r12
            r12 = r4
            r4 = r10
        L_0x007a:
            java.lang.String r12 = (java.lang.String) r12
            r0.f35516a = r2
            r0.f35517b = r12
            r0.f35520e = r3
            java.lang.String r3 = "sns_confirmation_code_ekyc_subtitle"
            java.lang.Object r0 = r4.getString(r3, r0)
            if (r0 != r1) goto L_0x008b
            return r1
        L_0x008b:
            r1 = r12
            r12 = r0
            r3 = r2
        L_0x008e:
            r2 = r12
            java.lang.String r2 = (java.lang.String) r2
            com.sumsub.sns.presentation.screen.preview.ekyc.c$e$e r12 = new com.sumsub.sns.presentation.screen.preview.ekyc.c$e$e
            r4 = 0
            r5 = 60
            r7 = 0
            r8 = 40
            r9 = 0
            r0 = r12
            r0.<init>(r1, r2, r3, r4, r5, r7, r8, r9)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.ekyc.c.b(kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0081, code lost:
        r1 = r1.f();
     */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0135  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0141  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x014f A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(com.sumsub.sns.core.data.model.g r23, com.sumsub.sns.core.data.model.e r24, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r25) {
        /*
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = r24
            r3 = r25
            boolean r4 = r3 instanceof com.sumsub.sns.presentation.screen.preview.ekyc.c.o
            if (r4 == 0) goto L_0x001b
            r4 = r3
            com.sumsub.sns.presentation.screen.preview.ekyc.c$o r4 = (com.sumsub.sns.presentation.screen.preview.ekyc.c.o) r4
            int r5 = r4.f35546f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L_0x001b
            int r5 = r5 - r6
            r4.f35546f = r5
            goto L_0x0020
        L_0x001b:
            com.sumsub.sns.presentation.screen.preview.ekyc.c$o r4 = new com.sumsub.sns.presentation.screen.preview.ekyc.c$o
            r4.<init>(r0, r3)
        L_0x0020:
            java.lang.Object r3 = r4.f35544d
            java.lang.Object r5 = vk.d.f()
            int r6 = r4.f35546f
            r7 = 0
            r8 = 1
            if (r6 == 0) goto L_0x0048
            if (r6 != r8) goto L_0x0040
            java.lang.Object r1 = r4.f35543c
            com.sumsub.sns.core.data.model.e r1 = (com.sumsub.sns.core.data.model.e) r1
            java.lang.Object r2 = r4.f35542b
            com.sumsub.sns.core.data.model.g r2 = (com.sumsub.sns.core.data.model.g) r2
            java.lang.Object r4 = r4.f35541a
            com.sumsub.sns.presentation.screen.preview.ekyc.c r4 = (com.sumsub.sns.presentation.screen.preview.ekyc.c) r4
            sk.u.b(r3)
            r11 = r1
            r10 = r2
            goto L_0x0077
        L_0x0040:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0048:
            sk.u.b(r3)
            if (r2 != 0) goto L_0x0052
            if (r1 != 0) goto L_0x0052
            kotlin.Unit r1 = kotlin.Unit.f39065a
            return r1
        L_0x0052:
            r0.f35446p = r1
            if (r2 == 0) goto L_0x0061
            java.util.Map r3 = r24.C()
            if (r3 == 0) goto L_0x0061
            com.sumsub.sns.core.common.w0 r6 = r0.f35445o
            r6.a(r3)
        L_0x0061:
            com.sumsub.sns.core.data.source.dynamic.b r3 = r22.d()
            r4.f35541a = r0
            r4.f35542b = r1
            r4.f35543c = r2
            r4.f35546f = r8
            java.lang.Object r3 = r3.b(r7, r4)
            if (r3 != r5) goto L_0x0074
            return r5
        L_0x0074:
            r4 = r0
            r10 = r1
            r11 = r2
        L_0x0077:
            com.sumsub.sns.core.data.source.dynamic.d r3 = (com.sumsub.sns.core.data.source.dynamic.d) r3
            java.lang.Object r1 = r3.d()
            com.sumsub.sns.core.data.model.s r1 = (com.sumsub.sns.core.data.model.s) r1
            if (r1 == 0) goto L_0x0094
            com.sumsub.sns.core.data.model.remote.response.h r1 = r1.f()
            if (r1 == 0) goto L_0x0094
            java.lang.Boolean r1 = r1.e()
            java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.b.a(r8)
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r1, r2)
            goto L_0x0095
        L_0x0094:
            r1 = 0
        L_0x0095:
            r4.f35447q = r1
            java.util.Map r1 = r4.b()
            r2 = 0
            if (r1 == 0) goto L_0x0135
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x00ab:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L_0x0133
            java.lang.Object r5 = r1.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r6 = r5.getKey()
            java.lang.String r6 = (java.lang.String) r6
            if (r11 == 0) goto L_0x00cd
            java.util.Map r9 = r11.v()
            if (r9 == 0) goto L_0x00cd
            boolean r9 = r9.containsKey(r6)
            if (r9 != r8) goto L_0x00cd
            r9 = 1
            goto L_0x00ce
        L_0x00cd:
            r9 = 0
        L_0x00ce:
            if (r11 == 0) goto L_0x00e7
            java.util.Map r12 = r11.v()
            if (r12 == 0) goto L_0x00e7
            java.lang.Object r12 = r12.get(r6)
            java.util.List r12 = (java.util.List) r12
            if (r12 == 0) goto L_0x00e7
            boolean r12 = r12.isEmpty()
            r12 = r12 ^ r8
            if (r12 != r8) goto L_0x00e7
            r12 = 1
            goto L_0x00e8
        L_0x00e7:
            r12 = 0
        L_0x00e8:
            if (r9 == 0) goto L_0x011d
            if (r12 != 0) goto L_0x011d
            com.sumsub.log.a r13 = com.sumsub.log.a.f32454a
            com.sumsub.log.LoggerType[] r14 = new com.sumsub.log.LoggerType[r8]
            com.sumsub.log.LoggerType r15 = com.sumsub.log.LoggerType.KIBANA
            r14[r7] = r15
            com.sumsub.log.logger.Logger r16 = r13.a((com.sumsub.log.LoggerType[]) r14)
            com.sumsub.sns.presentation.screen.preview.ekyc.a r13 = com.sumsub.sns.presentation.screen.preview.ekyc.a.f35412a
            java.lang.String r17 = com.sumsub.log.c.a(r13)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r14 = "Sources for "
            r13.append(r14)
            r13.append(r6)
            java.lang.String r6 = " are empty"
            r13.append(r6)
            java.lang.String r18 = r13.toString()
            r19 = 0
            r20 = 4
            r21 = 0
            wg.a.b(r16, r17, r18, r19, r20, r21)
        L_0x011d:
            if (r9 == 0) goto L_0x0123
            if (r12 == 0) goto L_0x0123
            r6 = 1
            goto L_0x0124
        L_0x0123:
            r6 = 0
        L_0x0124:
            if (r6 == 0) goto L_0x00ab
            java.lang.Object r6 = r5.getKey()
            java.lang.Object r5 = r5.getValue()
            r3.put(r6, r5)
            goto L_0x00ab
        L_0x0133:
            r13 = r3
            goto L_0x0136
        L_0x0135:
            r13 = r2
        L_0x0136:
            if (r13 == 0) goto L_0x013e
            boolean r1 = r13.isEmpty()
            if (r1 == 0) goto L_0x013f
        L_0x013e:
            r7 = 1
        L_0x013f:
            if (r7 == 0) goto L_0x014f
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r3 = "E-KYC init failed: no sources configured"
            r1.<init>(r3)
            r3 = 2
            com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r4, r1, r2, r3, r2)
            kotlin.Unit r1 = kotlin.Unit.f39065a
            return r1
        L_0x014f:
            if (r11 == 0) goto L_0x0157
            java.util.Map r1 = com.sumsub.sns.core.data.model.f.k(r11)
            if (r1 != 0) goto L_0x015b
        L_0x0157:
            java.util.Map r1 = kotlin.collections.n0.i()
        L_0x015b:
            r12 = r1
            com.sumsub.sns.domain.c r1 = new com.sumsub.sns.domain.c
            r14 = 0
            r15 = 16
            r16 = 0
            r9 = r1
            r9.<init>(r10, r11, r12, r13, r14, r15, r16)
            r4.f35450t = r1
            r4.o()
            kotlin.Unit r1 = kotlin.Unit.f39065a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.ekyc.c.a(com.sumsub.sns.core.data.model.g, com.sumsub.sns.core.data.model.e, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final com.sumsub.sns.domain.b a(List<com.sumsub.sns.domain.b> list, FieldName fieldName) {
        T t10;
        boolean z10;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            com.sumsub.sns.core.data.model.h c10 = ((com.sumsub.sns.domain.b) t10).c();
            if (!(c10 instanceof h.d) || ((h.d) c10).q() != fieldName) {
                z10 = false;
                continue;
            } else {
                z10 = true;
                continue;
            }
            if (z10) {
                break;
            }
        }
        return (com.sumsub.sns.domain.b) t10;
    }

    /* access modifiers changed from: private */
    public final Function2<String, String, String> a(b.c cVar, String str, String str2) {
        return new s(str2, this, str, cVar);
    }

    static /* synthetic */ y1 a(c cVar, String str, List list, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = r.j();
        }
        return cVar.a(str, (List<com.sumsub.sns.domain.b>) list);
    }

    /* access modifiers changed from: private */
    public final y1 a(String str, List<com.sumsub.sns.domain.b> list) {
        return k.d(androidx.lifecycle.v0.a(this), (CoroutineContext) null, (o0) null, new w(this, str, list, (kotlin.coroutines.d<? super w>) null), 3, (Object) null);
    }

    private final void a(CharSequence charSequence, com.sumsub.sns.core.data.source.applicant.remote.y yVar) {
        a((Function1<? super kotlin.coroutines.d<? super Unit>, ? extends Object>) new h(this, yVar, charSequence, (kotlin.coroutines.d<? super h>) null));
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(java.lang.CharSequence r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L_0x0003
            return
        L_0x0003:
            com.sumsub.sns.core.presentation.base.SNSViewModel$SNSViewModelState r0 = r5.currentState()
            boolean r1 = r0 instanceof com.sumsub.sns.presentation.screen.preview.ekyc.c.e.C0616e
            r2 = 0
            if (r1 == 0) goto L_0x000f
            com.sumsub.sns.presentation.screen.preview.ekyc.c$e$e r0 = (com.sumsub.sns.presentation.screen.preview.ekyc.c.e.C0616e) r0
            goto L_0x0010
        L_0x000f:
            r0 = r2
        L_0x0010:
            if (r0 != 0) goto L_0x0013
            return
        L_0x0013:
            com.sumsub.sns.core.data.source.applicant.remote.y r1 = r0.j()
            r3 = 1
            if (r1 == 0) goto L_0x0033
            com.sumsub.sns.core.data.source.applicant.remote.n r1 = r1.o()
            if (r1 == 0) goto L_0x0033
            int r4 = r6.length()
            java.lang.Integer r1 = r1.b()
            if (r1 != 0) goto L_0x002b
            goto L_0x0033
        L_0x002b:
            int r1 = r1.intValue()
            if (r4 != r1) goto L_0x0033
            r1 = 1
            goto L_0x0034
        L_0x0033:
            r1 = 0
        L_0x0034:
            if (r1 == 0) goto L_0x0044
            ln.y1 r1 = r5.f35448r
            if (r1 == 0) goto L_0x003d
            ln.y1.a.a(r1, r2, r3, r2)
        L_0x003d:
            com.sumsub.sns.core.data.source.applicant.remote.y r0 = r0.j()
            r5.a((java.lang.CharSequence) r6, (com.sumsub.sns.core.data.source.applicant.remote.y) r0)
        L_0x0044:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.ekyc.c.a(java.lang.CharSequence):void");
    }

    public final boolean a(@NotNull Uri uri, String str) {
        String z10;
        String str2;
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        wg.a.a(aVar, "EKyc", "onCallbackUrl: " + uri, (Throwable) null, 4, (Object) null);
        if ((str == null || str.length() == 0) || !r.R(uri.toString(), str, false, 2, (Object) null)) {
            return false;
        }
        showProgress(true);
        a(false);
        com.sumsub.sns.core.data.model.g gVar = this.f35446p;
        if (gVar == null || (z10 = gVar.z()) == null || (str2 = this.f35452v) == null) {
            return true;
        }
        com.sumsub.sns.core.data.source.applicant.remote.a aVar2 = new com.sumsub.sns.core.data.source.applicant.remote.a((com.sumsub.sns.core.data.source.applicant.remote.o) null, new com.sumsub.sns.core.data.source.applicant.remote.l(uri.toString()), 1, (DefaultConstructorMarker) null);
        this.f35453w = aVar2;
        a(z10, str2, aVar2);
        return true;
    }

    private final void a(String str, String str2, com.sumsub.sns.core.data.source.applicant.remote.a aVar) {
        showProgress(true);
        a(false);
        y1 unused = k.d(androidx.lifecycle.v0.a(this), (CoroutineContext) null, (o0) null, new g(this, str, str2, aVar, (kotlin.coroutines.d<? super g>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void a(com.sumsub.sns.core.data.source.applicant.remote.y yVar) {
        if (yVar != null) {
            if (yVar.q() == EKycFlowStatus.CONFIRMATION_REQUIRED) {
                ConfirmationType k10 = yVar.k();
                int i10 = k10 == null ? -1 : f.f35486a[k10.ordinal()];
                if (i10 == 1) {
                    c(yVar);
                } else if (i10 != 2) {
                    a(yVar.q());
                } else {
                    b(yVar);
                }
            } else {
                a(yVar.q());
            }
        }
    }

    /* access modifiers changed from: private */
    public final void a(EKycFlowStatus eKycFlowStatus) {
        int i10 = eKycFlowStatus == null ? -1 : f.f35487b[eKycFlowStatus.ordinal()];
        if (i10 == 1 || i10 == 2) {
            SNSViewModel.finish$default(this, new o.b(false, 1, (DefaultConstructorMarker) null), (Object) null, (Long) null, 6, (Object) null);
        } else if (i10 != 3) {
            SNSViewModel.finish$default(this, new o.b(false), (Object) null, (Long) null, 6, (Object) null);
        } else {
            SNSViewModel.finish$default(this, new o.b(false), (Object) null, (Long) null, 6, (Object) null);
        }
    }

    public void a(boolean z10) {
        if (!z10) {
            SNSViewModel.updateState$default(this, false, new t((kotlin.coroutines.d<? super t>) null), 1, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final Object a(e eVar, kotlin.coroutines.d<? super e.a> dVar) {
        e.a aVar = eVar instanceof e.a ? (e.a) eVar : null;
        return aVar == null ? a(dVar) : aVar;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0096 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00d8  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(kotlin.coroutines.d<? super com.sumsub.sns.presentation.screen.preview.ekyc.c.e.a> r22) {
        /*
            r21 = this;
            r0 = r21
            r1 = r22
            boolean r2 = r1 instanceof com.sumsub.sns.presentation.screen.preview.ekyc.c.i
            if (r2 == 0) goto L_0x0017
            r2 = r1
            com.sumsub.sns.presentation.screen.preview.ekyc.c$i r2 = (com.sumsub.sns.presentation.screen.preview.ekyc.c.i) r2
            int r3 = r2.f35515g
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.f35515g = r3
            goto L_0x001c
        L_0x0017:
            com.sumsub.sns.presentation.screen.preview.ekyc.c$i r2 = new com.sumsub.sns.presentation.screen.preview.ekyc.c$i
            r2.<init>(r0, r1)
        L_0x001c:
            java.lang.Object r1 = r2.f35513e
            java.lang.Object r3 = vk.d.f()
            int r4 = r2.f35515g
            r5 = 3
            r6 = 2
            r7 = 1
            if (r4 == 0) goto L_0x006d
            if (r4 == r7) goto L_0x0061
            if (r4 == r6) goto L_0x004c
            if (r4 != r5) goto L_0x0044
            java.lang.Object r3 = r2.f35512d
            com.sumsub.sns.domain.c r3 = (com.sumsub.sns.domain.c) r3
            java.lang.Object r4 = r2.f35511c
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r2.f35510b
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r2 = r2.f35509a
            java.lang.String r2 = (java.lang.String) r2
            sk.u.b(r1)
            goto L_0x00d0
        L_0x0044:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x004c:
            java.lang.Object r4 = r2.f35511c
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r6 = r2.f35510b
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r2.f35509a
            com.sumsub.sns.presentation.screen.preview.ekyc.c r7 = (com.sumsub.sns.presentation.screen.preview.ekyc.c) r7
            sk.u.b(r1)
            r20 = r6
            r6 = r4
            r4 = r20
            goto L_0x009c
        L_0x0061:
            java.lang.Object r4 = r2.f35510b
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r7 = r2.f35509a
            com.sumsub.sns.presentation.screen.preview.ekyc.c r7 = (com.sumsub.sns.presentation.screen.preview.ekyc.c) r7
            sk.u.b(r1)
            goto L_0x0084
        L_0x006d:
            sk.u.b(r1)
            java.lang.String r4 = r21.c()
            r2.f35509a = r0
            r2.f35510b = r4
            r2.f35515g = r7
            java.lang.String r1 = "sns_ekyc_form_title"
            java.lang.Object r1 = r0.getString(r1, r2)
            if (r1 != r3) goto L_0x0083
            return r3
        L_0x0083:
            r7 = r0
        L_0x0084:
            java.lang.String r1 = (java.lang.String) r1
            r2.f35509a = r7
            r2.f35510b = r4
            r2.f35511c = r1
            r2.f35515g = r6
            java.lang.String r6 = "sns_ekyc_form_subtitle"
            java.lang.Object r6 = r7.getString(r6, r2)
            if (r6 != r3) goto L_0x0097
            return r3
        L_0x0097:
            r20 = r6
            r6 = r1
            r1 = r20
        L_0x009c:
            java.lang.String r1 = (java.lang.String) r1
            com.sumsub.sns.domain.c r8 = r7.f35450t
            if (r8 != 0) goto L_0x00b1
            com.sumsub.sns.domain.c r8 = new com.sumsub.sns.domain.c
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 31
            r16 = 0
            r9 = r8
            r9.<init>(r10, r11, r12, r13, r14, r15, r16)
        L_0x00b1:
            boolean r9 = r7.f35447q
            if (r9 == 0) goto L_0x00d8
            r2.f35509a = r4
            r2.f35510b = r6
            r2.f35511c = r1
            r2.f35512d = r8
            r2.f35515g = r5
            java.lang.String r5 = "sns_ekyc_action_skip"
            java.lang.Object r2 = r7.getString(r5, r2)
            if (r2 != r3) goto L_0x00c8
            return r3
        L_0x00c8:
            r5 = r6
            r3 = r8
            r20 = r4
            r4 = r1
            r1 = r2
            r2 = r20
        L_0x00d0:
            java.lang.String r1 = (java.lang.String) r1
            r13 = r1
            r15 = r2
            r14 = r3
            r11 = r4
            r10 = r5
            goto L_0x00de
        L_0x00d8:
            r2 = 0
            r11 = r1
            r13 = r2
            r15 = r4
            r10 = r6
            r14 = r8
        L_0x00de:
            com.sumsub.sns.presentation.screen.preview.ekyc.c$e$a r1 = new com.sumsub.sns.presentation.screen.preview.ekyc.c$e$a
            r12 = 0
            r16 = 0
            r17 = 0
            r18 = 196(0xc4, float:2.75E-43)
            r19 = 0
            r9 = r1
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.ekyc.c.a(kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(long r9, kotlin.coroutines.d<? super java.lang.CharSequence> r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.sumsub.sns.presentation.screen.preview.ekyc.c.l
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.sumsub.sns.presentation.screen.preview.ekyc.c$l r0 = (com.sumsub.sns.presentation.screen.preview.ekyc.c.l) r0
            int r1 = r0.f35531e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f35531e = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.presentation.screen.preview.ekyc.c$l r0 = new com.sumsub.sns.presentation.screen.preview.ekyc.c$l
            r0.<init>(r8, r11)
        L_0x0018:
            java.lang.Object r11 = r0.f35529c
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f35531e
            r3 = 1
            if (r2 == 0) goto L_0x0037
            if (r2 != r3) goto L_0x002f
            long r9 = r0.f35527a
            java.lang.Object r0 = r0.f35528b
            java.lang.String r0 = (java.lang.String) r0
            sk.u.b(r11)
            goto L_0x006d
        L_0x002f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x0037:
            sk.u.b(r11)
            java.util.concurrent.TimeUnit r11 = java.util.concurrent.TimeUnit.SECONDS
            long r4 = r11.toMinutes(r9)
            kotlin.jvm.internal.s0 r11 = kotlin.jvm.internal.s0.f39155a
            java.lang.Object[] r11 = new java.lang.Object[r3]
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MINUTES
            long r6 = r2.toSeconds(r4)
            long r9 = r9 - r6
            java.lang.Long r9 = kotlin.coroutines.jvm.internal.b.d(r9)
            r10 = 0
            r11[r10] = r9
            java.lang.Object[] r9 = java.util.Arrays.copyOf(r11, r3)
            java.lang.String r10 = "%02d"
            java.lang.String r9 = java.lang.String.format(r10, r9)
            r0.f35528b = r9
            r0.f35527a = r4
            r0.f35531e = r3
            java.lang.String r10 = "sns_confirmation_code_resendCountdown"
            java.lang.Object r11 = r8.getString(r10, r0)
            if (r11 != r1) goto L_0x006b
            return r1
        L_0x006b:
            r0 = r9
            r9 = r4
        L_0x006d:
            java.lang.String r1 = java.lang.String.valueOf(r11)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r9)
            r9 = 58
            r11.append(r9)
            r11.append(r0)
            java.lang.String r3 = r11.toString()
            r4 = 0
            r5 = 4
            r6 = 0
            java.lang.String r2 = "{time}"
            java.lang.String r9 = kotlin.text.r.L(r1, r2, r3, r4, r5, r6)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.ekyc.c.a(long, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final Object a(SNSException.Api api, kotlin.coroutines.d<? super String> dVar) {
        if (api.getErrorCode() != null) {
            String description = api.getDescription();
            if (!(description == null || r.E(description))) {
                return api.getDescription();
            }
        }
        return getString("sns_ekyc_error_common", dVar);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(java.lang.String r17, java.lang.String r18, kotlin.coroutines.d<? super java.lang.String> r19) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r19
            boolean r3 = r2 instanceof com.sumsub.sns.presentation.screen.preview.ekyc.c.k
            if (r3 == 0) goto L_0x0019
            r3 = r2
            com.sumsub.sns.presentation.screen.preview.ekyc.c$k r3 = (com.sumsub.sns.presentation.screen.preview.ekyc.c.k) r3
            int r4 = r3.f35526f
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.f35526f = r4
            goto L_0x001e
        L_0x0019:
            com.sumsub.sns.presentation.screen.preview.ekyc.c$k r3 = new com.sumsub.sns.presentation.screen.preview.ekyc.c$k
            r3.<init>(r0, r2)
        L_0x001e:
            java.lang.Object r2 = r3.f35524d
            java.lang.Object r4 = vk.d.f()
            int r5 = r3.f35526f
            r6 = 0
            r7 = 0
            r8 = 1
            if (r5 == 0) goto L_0x004a
            if (r5 != r8) goto L_0x0042
            java.lang.Object r1 = r3.f35523c
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r4 = r3.f35522b
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r3 = r3.f35521a
            com.sumsub.sns.presentation.screen.preview.ekyc.c r3 = (com.sumsub.sns.presentation.screen.preview.ekyc.c) r3
            sk.u.b(r2)
            r15 = r2
            r2 = r1
            r1 = r4
            r4 = r3
            r3 = r15
            goto L_0x008a
        L_0x0042:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x004a:
            sk.u.b(r2)
            if (r1 == 0) goto L_0x00c3
            if (r18 != 0) goto L_0x0053
            goto L_0x00c3
        L_0x0053:
            char[] r10 = new char[r8]
            r2 = 46
            r10[r6] = r2
            r11 = 0
            r12 = 0
            r13 = 6
            r14 = 0
            r9 = r18
            java.util.List r2 = kotlin.text.s.N0(r9, r10, r11, r12, r13, r14)
            java.lang.String r2 = com.sumsub.sns.core.common.v0.a((java.util.List<java.lang.String>) r2)
            kotlin.jvm.internal.s0 r5 = kotlin.jvm.internal.s0.f39155a
            r5 = 2
            java.lang.Object[] r9 = new java.lang.Object[r5]
            r9[r6] = r1
            r9[r8] = r2
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r9, r5)
            java.lang.String r9 = "sns_ekyc_source_%s::%s"
            java.lang.String r5 = java.lang.String.format(r9, r5)
            r3.f35521a = r0
            r3.f35522b = r1
            r3.f35523c = r2
            r3.f35526f = r8
            java.lang.Object r3 = r0.getString(r5, r3)
            if (r3 != r4) goto L_0x0089
            return r4
        L_0x0089:
            r4 = r0
        L_0x008a:
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L_0x009e
            int r5 = r3.length()
            if (r5 <= 0) goto L_0x0095
            r6 = 1
        L_0x0095:
            if (r6 == 0) goto L_0x0098
            goto L_0x0099
        L_0x0098:
            r3 = r7
        L_0x0099:
            if (r3 != 0) goto L_0x009c
            goto L_0x009e
        L_0x009c:
            r7 = r3
            goto L_0x00c3
        L_0x009e:
            com.sumsub.sns.domain.c r3 = r4.f35450t
            if (r3 == 0) goto L_0x00c3
            com.sumsub.sns.core.data.model.e r3 = r3.f()
            if (r3 == 0) goto L_0x00c3
            java.util.Map r3 = r3.w()
            if (r3 == 0) goto L_0x00c3
            java.lang.Object r2 = r3.get(r2)
            com.sumsub.sns.core.data.model.v r2 = (com.sumsub.sns.core.data.model.v) r2
            if (r2 == 0) goto L_0x00c3
            java.util.Map r2 = r2.e()
            if (r2 == 0) goto L_0x00c3
            java.lang.Object r1 = r2.get(r1)
            r7 = r1
            java.lang.String r7 = (java.lang.String) r7
        L_0x00c3:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.ekyc.c.a(java.lang.String, java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }
}
