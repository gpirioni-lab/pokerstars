package com.sumsub.sns.presentation.consent;

import androidx.lifecycle.v0;
import cl.n;
import com.sumsub.sns.core.data.listener.SNSCountryPicker;
import com.sumsub.sns.core.domain.o;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.y;
import kotlin.reflect.l;
import ln.m0;
import ln.o0;
import ln.y1;
import on.h0;
import on.l0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004\u0004\r\u0015\u0019B/\u0012\u0006\u0010*\u001a\u00020)\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010\u0017\u001a\u00020\u0014\u0012\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003J\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0004\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nJ\b\u0010\r\u001a\u0004\u0018\u00010\fR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R/\u0010\u001d\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\n8B@BX\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001b\"\u0004\b\u0004\u0010\u001cR\u001c\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001fR \u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\"0!8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R \u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e8\u0016X\u0004¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b\u0019\u0010'¨\u00060"}, d2 = {"Lcom/sumsub/sns/presentation/consent/b;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel;", "Lcom/sumsub/sns/presentation/consent/b$d;", "Lcom/sumsub/sns/presentation/consent/b$b;", "a", "", "e", "", "type", "Lln/y1;", "", "agreementId", "Lcom/sumsub/sns/core/data/model/b;", "b", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "Lcom/sumsub/sns/core/domain/o;", "Lcom/sumsub/sns/core/domain/o;", "sendAgreementUseCase", "Lcom/sumsub/sns/core/data/source/extensions/a;", "c", "Lcom/sumsub/sns/core/data/source/extensions/a;", "extensionProvider", "<set-?>", "d", "Lcom/sumsub/sns/core/presentation/screen/base/a;", "()Ljava/lang/Integer;", "(Ljava/lang/Integer;)V", "selectedAgreement", "Lon/l0;", "Lon/l0;", "agreementFlow", "Lon/f;", "", "f", "Lon/f;", "agreementsItems", "g", "()Lon/l0;", "viewState", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Landroidx/lifecycle/n0;", "savedStateHandle", "<init>", "(Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/dynamic/b;Lcom/sumsub/sns/core/domain/o;Lcom/sumsub/sns/core/data/source/extensions/a;Landroidx/lifecycle/n0;)V", "h", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class b extends SNSViewModel<d> {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final a f35184h = new a((DefaultConstructorMarker) null);

    /* renamed from: i  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f35185i = {n0.f(new y(b.class, "selectedAgreement", "getSelectedAgreement()Ljava/lang/Integer;", 0))};
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final com.sumsub.sns.core.data.source.dynamic.b f35186a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final o f35187b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final com.sumsub.sns.core.data.source.extensions.a f35188c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final com.sumsub.sns.core.presentation.screen.base.a f35189d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final l0<Integer> f35190e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final on.f<List<C0597b>> f35191f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final l0<d> f35192g;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/presentation/consent/b$a;", "", "", "KEY_SELECTED_AGREEMENT", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/sumsub/sns/presentation/consent/b$b;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "I", "d", "()I", "id", "Lcom/sumsub/sns/core/data/listener/SNSCountryPicker$CountryItem;", "b", "Lcom/sumsub/sns/core/data/listener/SNSCountryPicker$CountryItem;", "c", "()Lcom/sumsub/sns/core/data/listener/SNSCountryPicker$CountryItem;", "country", "<init>", "(ILcom/sumsub/sns/core/data/listener/SNSCountryPicker$CountryItem;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.presentation.consent.b$b  reason: collision with other inner class name */
    public static final class C0597b {

        /* renamed from: a  reason: collision with root package name */
        private final int f35193a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final SNSCountryPicker.CountryItem f35194b;

        public C0597b(int i10, @NotNull SNSCountryPicker.CountryItem countryItem) {
            this.f35193a = i10;
            this.f35194b = countryItem;
        }

        @NotNull
        public final SNSCountryPicker.CountryItem c() {
            return this.f35194b;
        }

        public final int d() {
            return this.f35193a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0597b)) {
                return false;
            }
            C0597b bVar = (C0597b) obj;
            return this.f35193a == bVar.f35193a && Intrinsics.a(this.f35194b, bVar.f35194b);
        }

        public int hashCode() {
            return (this.f35193a * 31) + this.f35194b.hashCode();
        }

        @NotNull
        public String toString() {
            return "CountryWrapperItem(id=" + this.f35193a + ", country=" + this.f35194b + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/presentation/consent/b$c;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "text", "<init>", "(Ljava/lang/String;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements SNSViewModel.SNSViewModelEvent {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f35195a;

        public c(@NotNull String str) {
            this.f35195a = str;
        }

        @NotNull
        public final String b() {
            return this.f35195a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.a(this.f35195a, ((c) obj).f35195a);
        }

        public int hashCode() {
            return this.f35195a.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShowAgreementEvent(text=" + this.f35195a + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H@"}, d2 = {"Lon/g;", "", "Lcom/sumsub/sns/presentation/consent/b$b;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.consent.SNSAgreementSelectorViewModel$agreementsItems$1", f = "SNSAgreementSelectorViewModel.kt", l = {49, 57}, m = "invokeSuspend")
    static final class e extends kotlin.coroutines.jvm.internal.l implements Function2<on.g<? super List<? extends C0597b>>, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35201a;

        /* renamed from: b  reason: collision with root package name */
        private /* synthetic */ Object f35202b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ b f35203c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(b bVar, kotlin.coroutines.d<? super e> dVar) {
            super(2, dVar);
            this.f35203c = bVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull on.g<? super List<C0597b>> gVar, kotlin.coroutines.d<? super Unit> dVar) {
            return ((e) create(gVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            e eVar = new e(this.f35203c, dVar);
            eVar.f35202b = obj;
            return eVar;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v7, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: on.g} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r12.f35201a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L_0x0023
                if (r1 == r3) goto L_0x001b
                if (r1 != r2) goto L_0x0013
                sk.u.b(r13)
                goto L_0x00b0
            L_0x0013:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L_0x001b:
                java.lang.Object r1 = r12.f35202b
                on.g r1 = (on.g) r1
                sk.u.b(r13)
                goto L_0x0038
            L_0x0023:
                sk.u.b(r13)
                java.lang.Object r13 = r12.f35202b
                r1 = r13
                on.g r1 = (on.g) r1
                com.sumsub.sns.presentation.consent.b r13 = r12.f35203c
                r12.f35202b = r1
                r12.f35201a = r3
                java.lang.Object r13 = r13.getStrings(r12)
                if (r13 != r0) goto L_0x0038
                return r0
            L_0x0038:
                com.sumsub.sns.core.data.source.dynamic.b$c r13 = (com.sumsub.sns.core.data.source.dynamic.b.c) r13
                java.util.List r13 = r13.c()
                r3 = 0
                if (r13 == 0) goto L_0x00a0
                com.sumsub.sns.presentation.consent.b r4 = r12.f35203c
                java.util.ArrayList r5 = new java.util.ArrayList
                r6 = 10
                int r6 = kotlin.collections.s.u(r13, r6)
                r5.<init>(r6)
                r6 = 0
                java.util.Iterator r13 = r13.iterator()
            L_0x0053:
                boolean r7 = r13.hasNext()
                if (r7 == 0) goto L_0x00a5
                java.lang.Object r7 = r13.next()
                int r8 = r6 + 1
                if (r6 >= 0) goto L_0x0064
                kotlin.collections.r.t()
            L_0x0064:
                com.sumsub.sns.core.data.model.d r7 = (com.sumsub.sns.core.data.model.d) r7
                com.sumsub.sns.core.data.model.c r9 = r7.e()
                java.lang.String r10 = ""
                if (r9 == 0) goto L_0x0074
                java.lang.String r9 = r9.b()
                if (r9 != 0) goto L_0x0075
            L_0x0074:
                r9 = r10
            L_0x0075:
                com.sumsub.sns.core.data.model.e r11 = r4.getConfig()
                if (r11 == 0) goto L_0x008c
                com.sumsub.sns.core.data.model.b r7 = r7.c()
                if (r7 == 0) goto L_0x0086
                java.lang.String r7 = r7.q()
                goto L_0x0087
            L_0x0086:
                r7 = r3
            L_0x0087:
                java.lang.String r7 = com.sumsub.sns.core.data.model.f.b(r11, r7)
                goto L_0x008d
            L_0x008c:
                r7 = r3
            L_0x008d:
                if (r7 != 0) goto L_0x0090
                goto L_0x0091
            L_0x0090:
                r10 = r7
            L_0x0091:
                com.sumsub.sns.presentation.consent.b$b r7 = new com.sumsub.sns.presentation.consent.b$b
                com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem r11 = new com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem
                r11.<init>(r9, r10)
                r7.<init>(r6, r11)
                r5.add(r7)
                r6 = r8
                goto L_0x0053
            L_0x00a0:
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>()
            L_0x00a5:
                r12.f35202b = r3
                r12.f35201a = r2
                java.lang.Object r13 = r1.emit(r5, r12)
                if (r13 != r0) goto L_0x00b0
                return r0
            L_0x00b0:
                kotlin.Unit r13 = kotlin.Unit.f39065a
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.consent.b.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.consent.SNSAgreementSelectorViewModel$onAgreeClicked$1", f = "SNSAgreementSelectorViewModel.kt", l = {84, 93, 97}, m = "invokeSuspend")
    static final class f extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35204a;

        /* renamed from: b  reason: collision with root package name */
        private /* synthetic */ Object f35205b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ b f35206c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(b bVar, kotlin.coroutines.d<? super f> dVar) {
            super(2, dVar);
            this.f35206c = bVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((f) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            f fVar = new f(this.f35206c, dVar);
            fVar.f35205b = obj;
            return fVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:22:0x007f  */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x008f  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r13.f35204a
                r2 = 3
                r3 = 2
                r4 = 0
                r5 = 1
                if (r1 == 0) goto L_0x0035
                if (r1 == r5) goto L_0x002d
                if (r1 == r3) goto L_0x001f
                if (r1 != r2) goto L_0x0017
                sk.u.b(r14)
                goto L_0x00aa
            L_0x0017:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r0)
                throw r14
            L_0x001f:
                java.lang.Object r1 = r13.f35205b
                ln.m0 r1 = (ln.m0) r1
                sk.u.b(r14)
                sk.t r14 = (sk.t) r14
                java.lang.Object r14 = r14.j()
                goto L_0x0079
            L_0x002d:
                java.lang.Object r1 = r13.f35205b
                ln.m0 r1 = (ln.m0) r1
                sk.u.b(r14)
                goto L_0x0055
            L_0x0035:
                sk.u.b(r14)
                java.lang.Object r14 = r13.f35205b
                ln.m0 r14 = (ln.m0) r14
                com.sumsub.sns.presentation.consent.b r1 = r13.f35206c
                com.sumsub.sns.core.data.source.dynamic.b r6 = r1.f35186a
                r13.f35205b = r14
                r13.f35204a = r5
                r7 = 0
                r8 = 0
                r10 = 3
                r11 = 0
                r9 = r13
                java.lang.Object r1 = ih.a.c(r6, r7, r8, r9, r10, r11)
                if (r1 != r0) goto L_0x0052
                return r0
            L_0x0052:
                r12 = r1
                r1 = r14
                r14 = r12
            L_0x0055:
                com.sumsub.sns.core.data.source.dynamic.d r14 = (com.sumsub.sns.core.data.source.dynamic.d) r14
                java.lang.Object r14 = r14.d()
                com.sumsub.sns.core.data.model.g r14 = (com.sumsub.sns.core.data.model.g) r14
                com.sumsub.sns.presentation.consent.b r6 = r13.f35206c
                com.sumsub.sns.core.data.model.b r6 = r6.b()
                if (r14 == 0) goto L_0x00c3
                if (r6 != 0) goto L_0x0068
                goto L_0x00c3
            L_0x0068:
                com.sumsub.sns.presentation.consent.b r7 = r13.f35206c
                com.sumsub.sns.core.domain.o r7 = r7.f35187b
                r13.f35205b = r1
                r13.f35204a = r3
                java.lang.Object r14 = r7.a(r14, r6, r13)
                if (r14 != r0) goto L_0x0079
                return r0
            L_0x0079:
                boolean r3 = sk.t.g(r14)
                if (r3 == 0) goto L_0x008f
                com.sumsub.log.a r0 = com.sumsub.log.a.f32454a
                java.lang.String r1 = com.sumsub.log.c.a(r1)
                java.lang.Throwable r14 = sk.t.e(r14)
                java.lang.String r2 = "Error during agreement acceptance"
                com.sumsub.log.b.b(r0, r1, r2, r14)
                goto L_0x00aa
            L_0x008f:
                com.sumsub.sns.presentation.consent.b r1 = r13.f35206c
                com.sumsub.sns.core.data.source.dynamic.b r1 = r1.f35186a
                boolean r3 = sk.t.g(r14)
                r6 = 0
                if (r3 == 0) goto L_0x009d
                r14 = r6
            L_0x009d:
                com.sumsub.sns.core.data.model.g r14 = (com.sumsub.sns.core.data.model.g) r14
                r13.f35205b = r6
                r13.f35204a = r2
                java.lang.Object r14 = r1.a((com.sumsub.sns.core.data.model.g) r14, (kotlin.coroutines.d<? super kotlin.Unit>) r13)
                if (r14 != r0) goto L_0x00aa
                return r0
            L_0x00aa:
                com.sumsub.sns.presentation.consent.b r14 = r13.f35206c
                r14.showProgress(r4)
                com.sumsub.sns.presentation.consent.b r6 = r13.f35206c
                com.sumsub.sns.core.common.o$b r7 = new com.sumsub.sns.core.common.o$b
                r7.<init>(r4)
                java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.b.a(r5)
                r9 = 0
                r10 = 4
                r11 = 0
                com.sumsub.sns.core.presentation.base.SNSViewModel.finish$default(r6, r7, r8, r9, r10, r11)
                kotlin.Unit r14 = kotlin.Unit.f39065a
                return r14
            L_0x00c3:
                com.sumsub.sns.presentation.consent.b r14 = r13.f35206c
                r14.showProgress(r4)
                com.sumsub.sns.presentation.consent.b r6 = r13.f35206c
                com.sumsub.sns.core.common.o$b r7 = new com.sumsub.sns.core.common.o$b
                r7.<init>(r4)
                java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.b.a(r5)
                r9 = 0
                r10 = 4
                r11 = 0
                com.sumsub.sns.core.presentation.base.SNSViewModel.finish$default(r6, r7, r8, r9, r10, r11)
                kotlin.Unit r14 = kotlin.Unit.f39065a
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.consent.b.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.consent.SNSAgreementSelectorViewModel$onTermsLinksClicked$1", f = "SNSAgreementSelectorViewModel.kt", l = {107, 108, 117, 118}, m = "invokeSuspend")
    static final class g extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f35207a;

        /* renamed from: b  reason: collision with root package name */
        int f35208b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f35209c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ b f35210d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(String str, b bVar, kotlin.coroutines.d<? super g> dVar) {
            super(2, dVar);
            this.f35209c = str;
            this.f35210d = bVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((g) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new g(this.f35209c, this.f35210d, dVar);
        }

        /* JADX WARNING: Removed duplicated region for block: B:26:0x0072  */
        /* JADX WARNING: Removed duplicated region for block: B:29:0x0079  */
        /* JADX WARNING: Removed duplicated region for block: B:30:0x007b  */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x007e  */
        /* JADX WARNING: Removed duplicated region for block: B:33:0x008a  */
        /* JADX WARNING: Removed duplicated region for block: B:49:0x00c3  */
        /* JADX WARNING: Removed duplicated region for block: B:53:0x00cd  */
        /* JADX WARNING: Removed duplicated region for block: B:54:0x00cf  */
        /* JADX WARNING: Removed duplicated region for block: B:60:0x00e5  */
        /* JADX WARNING: Removed duplicated region for block: B:64:0x00ed  */
        /* JADX WARNING: Removed duplicated region for block: B:65:0x00ef  */
        /* JADX WARNING: Removed duplicated region for block: B:67:0x00f2  */
        /* JADX WARNING: Removed duplicated region for block: B:68:0x00f8  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r8.f35208b
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 0
                java.lang.String r6 = ""
                r7 = 1
                if (r1 == 0) goto L_0x003d
                if (r1 == r7) goto L_0x0039
                if (r1 == r4) goto L_0x0031
                if (r1 == r3) goto L_0x0028
                if (r1 != r2) goto L_0x0020
                java.lang.Object r0 = r8.f35207a
                java.lang.String r0 = (java.lang.String) r0
                sk.u.b(r9)
                goto L_0x00e0
            L_0x0020:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L_0x0028:
                java.lang.Object r1 = r8.f35207a
                com.sumsub.sns.core.data.model.b r1 = (com.sumsub.sns.core.data.model.b) r1
                sk.u.b(r9)
                goto L_0x00bf
            L_0x0031:
                java.lang.Object r0 = r8.f35207a
                java.lang.String r0 = (java.lang.String) r0
                sk.u.b(r9)
                goto L_0x006d
            L_0x0039:
                sk.u.b(r9)
                goto L_0x0057
            L_0x003d:
                sk.u.b(r9)
                java.lang.String r9 = r8.f35209c
                java.lang.String r1 = "gtc"
                boolean r1 = kotlin.jvm.internal.Intrinsics.a(r9, r1)
                if (r1 == 0) goto L_0x009a
                com.sumsub.sns.presentation.consent.b r9 = r8.f35210d
                r8.f35208b = r7
                java.lang.String r1 = "sns_tos_GTC_html"
                java.lang.Object r9 = r9.getString(r1, r8)
                if (r9 != r0) goto L_0x0057
                return r0
            L_0x0057:
                java.lang.String r9 = (java.lang.String) r9
                if (r9 != 0) goto L_0x005c
                r9 = r6
            L_0x005c:
                com.sumsub.sns.presentation.consent.b r1 = r8.f35210d
                r8.f35207a = r9
                r8.f35208b = r4
                java.lang.String r2 = "sns_tos_GTC_url"
                java.lang.Object r1 = r1.getString(r2, r8)
                if (r1 != r0) goto L_0x006b
                return r0
            L_0x006b:
                r0 = r9
                r9 = r1
            L_0x006d:
                java.lang.String r9 = (java.lang.String) r9
                if (r9 != 0) goto L_0x0072
                goto L_0x0073
            L_0x0072:
                r6 = r9
            L_0x0073:
                int r9 = r0.length()
                if (r9 <= 0) goto L_0x007b
                r9 = 1
                goto L_0x007c
            L_0x007b:
                r9 = 0
            L_0x007c:
                if (r9 == 0) goto L_0x008a
                com.sumsub.sns.presentation.consent.b r9 = r8.f35210d
                com.sumsub.sns.presentation.consent.b$c r1 = new com.sumsub.sns.presentation.consent.b$c
                r1.<init>(r0)
                r9.fireEvent(r1)
                goto L_0x0113
            L_0x008a:
                int r9 = r6.length()
                if (r9 <= 0) goto L_0x0091
                r5 = 1
            L_0x0091:
                if (r5 == 0) goto L_0x0113
                com.sumsub.sns.presentation.consent.b r9 = r8.f35210d
                r9.onLinkClicked(r6)
                goto L_0x0113
            L_0x009a:
                java.lang.String r1 = "pp"
                boolean r9 = kotlin.jvm.internal.Intrinsics.a(r9, r1)
                if (r9 == 0) goto L_0x010c
                com.sumsub.sns.presentation.consent.b r9 = r8.f35210d
                com.sumsub.sns.core.data.model.b r1 = r9.b()
                if (r1 == 0) goto L_0x00b0
                java.lang.String r9 = r1.g()
                if (r9 != 0) goto L_0x00c4
            L_0x00b0:
                com.sumsub.sns.presentation.consent.b r9 = r8.f35210d
                r8.f35207a = r1
                r8.f35208b = r3
                java.lang.String r3 = "sns_tos_PP_html"
                java.lang.Object r9 = r9.getString(r3, r8)
                if (r9 != r0) goto L_0x00bf
                return r0
            L_0x00bf:
                java.lang.String r9 = (java.lang.String) r9
                if (r9 != 0) goto L_0x00c4
                r9 = r6
            L_0x00c4:
                if (r1 == 0) goto L_0x00cf
                java.lang.String r1 = r1.k()
                if (r1 != 0) goto L_0x00cd
                goto L_0x00cf
            L_0x00cd:
                r6 = r1
                goto L_0x00e7
            L_0x00cf:
                com.sumsub.sns.presentation.consent.b r1 = r8.f35210d
                r8.f35207a = r9
                r8.f35208b = r2
                java.lang.String r2 = "sns_tos_PP_url"
                java.lang.Object r1 = r1.getString(r2, r8)
                if (r1 != r0) goto L_0x00de
                return r0
            L_0x00de:
                r0 = r9
                r9 = r1
            L_0x00e0:
                java.lang.String r9 = (java.lang.String) r9
                if (r9 != 0) goto L_0x00e5
                goto L_0x00e6
            L_0x00e5:
                r6 = r9
            L_0x00e6:
                r9 = r0
            L_0x00e7:
                int r0 = r6.length()
                if (r0 <= 0) goto L_0x00ef
                r0 = 1
                goto L_0x00f0
            L_0x00ef:
                r0 = 0
            L_0x00f0:
                if (r0 == 0) goto L_0x00f8
                com.sumsub.sns.presentation.consent.b r9 = r8.f35210d
                r9.onLinkClicked(r6)
                goto L_0x0113
            L_0x00f8:
                int r0 = r9.length()
                if (r0 <= 0) goto L_0x00ff
                r5 = 1
            L_0x00ff:
                if (r5 == 0) goto L_0x0113
                com.sumsub.sns.presentation.consent.b r0 = r8.f35210d
                com.sumsub.sns.presentation.consent.b$c r1 = new com.sumsub.sns.presentation.consent.b$c
                r1.<init>(r9)
                r0.fireEvent(r1)
                goto L_0x0113
            L_0x010c:
                com.sumsub.sns.presentation.consent.b r9 = r8.f35210d
                java.lang.String r0 = r8.f35209c
                r9.onLinkClicked(r0)
            L_0x0113:
                kotlin.Unit r9 = kotlin.Unit.f39065a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.consent.b.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0006\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H@"}, d2 = {"", "selectedAgreement", "", "Lcom/sumsub/sns/presentation/consent/b$b;", "agreementsItems", "Lcom/sumsub/sns/presentation/consent/b$d;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.consent.SNSAgreementSelectorViewModel$viewState$1", f = "SNSAgreementSelectorViewModel.kt", l = {66, 67, 68}, m = "invokeSuspend")
    static final class h extends kotlin.coroutines.jvm.internal.l implements n<Integer, List<? extends C0597b>, kotlin.coroutines.d<? super d>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f35211a;

        /* renamed from: b  reason: collision with root package name */
        Object f35212b;

        /* renamed from: c  reason: collision with root package name */
        int f35213c;

        /* renamed from: d  reason: collision with root package name */
        /* synthetic */ Object f35214d;

        /* renamed from: e  reason: collision with root package name */
        /* synthetic */ Object f35215e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ b f35216f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(b bVar, kotlin.coroutines.d<? super h> dVar) {
            super(3, dVar);
            this.f35216f = bVar;
        }

        /* renamed from: a */
        public final Object invoke(Integer num, @NotNull List<C0597b> list, kotlin.coroutines.d<? super d> dVar) {
            h hVar = new h(this.f35216f, dVar);
            hVar.f35214d = num;
            hVar.f35215e = list;
            return hVar.invokeSuspend(Unit.f39065a);
        }

        /* JADX WARNING: Removed duplicated region for block: B:17:0x0083 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:18:0x0084  */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x009e A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x009f  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r7.f35213c
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L_0x004f
                if (r1 == r4) goto L_0x0043
                if (r1 == r3) goto L_0x0033
                if (r1 != r2) goto L_0x002b
                java.lang.Object r0 = r7.f35212b
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                java.lang.Object r1 = r7.f35211a
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                java.lang.Object r2 = r7.f35215e
                java.lang.Integer r2 = (java.lang.Integer) r2
                java.lang.Object r3 = r7.f35214d
                java.util.List r3 = (java.util.List) r3
                sk.u.b(r8)
                r5 = r3
                r3 = r0
                r6 = r2
            L_0x0027:
                r2 = r1
                r1 = r6
                goto L_0x00a4
            L_0x002b:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L_0x0033:
                java.lang.Object r1 = r7.f35211a
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                java.lang.Object r3 = r7.f35215e
                java.lang.Integer r3 = (java.lang.Integer) r3
                java.lang.Object r4 = r7.f35214d
                java.util.List r4 = (java.util.List) r4
                sk.u.b(r8)
                goto L_0x0088
            L_0x0043:
                java.lang.Object r1 = r7.f35215e
                java.lang.Integer r1 = (java.lang.Integer) r1
                java.lang.Object r4 = r7.f35214d
                java.util.List r4 = (java.util.List) r4
                sk.u.b(r8)
                goto L_0x006f
            L_0x004f:
                sk.u.b(r8)
                java.lang.Object r8 = r7.f35214d
                r1 = r8
                java.lang.Integer r1 = (java.lang.Integer) r1
                java.lang.Object r8 = r7.f35215e
                java.util.List r8 = (java.util.List) r8
                com.sumsub.sns.presentation.consent.b r5 = r7.f35216f
                r7.f35214d = r8
                r7.f35215e = r1
                r7.f35213c = r4
                java.lang.String r4 = "sns_agreement_header"
                java.lang.Object r4 = r5.getString(r4, r7)
                if (r4 != r0) goto L_0x006c
                return r0
            L_0x006c:
                r6 = r4
                r4 = r8
                r8 = r6
            L_0x006f:
                java.lang.CharSequence r8 = (java.lang.CharSequence) r8
                com.sumsub.sns.presentation.consent.b r5 = r7.f35216f
                r7.f35214d = r4
                r7.f35215e = r1
                r7.f35211a = r8
                r7.f35213c = r3
                java.lang.String r3 = "sns_agreement_action_continue"
                java.lang.Object r3 = r5.getString(r3, r7)
                if (r3 != r0) goto L_0x0084
                return r0
            L_0x0084:
                r6 = r1
                r1 = r8
                r8 = r3
                r3 = r6
            L_0x0088:
                java.lang.CharSequence r8 = (java.lang.CharSequence) r8
                com.sumsub.sns.presentation.consent.b r5 = r7.f35216f
                r7.f35214d = r4
                r7.f35215e = r3
                r7.f35211a = r1
                r7.f35212b = r8
                r7.f35213c = r2
                java.lang.String r2 = "sns_agreement_footerHtml"
                java.lang.Object r2 = r5.getString(r2, r7)
                if (r2 != r0) goto L_0x009f
                return r0
            L_0x009f:
                r5 = r4
                r6 = r3
                r3 = r8
                r8 = r2
                goto L_0x0027
            L_0x00a4:
                java.lang.String r8 = (java.lang.String) r8
                if (r8 == 0) goto L_0x00b3
                com.sumsub.sns.presentation.consent.b r0 = r7.f35216f
                com.sumsub.sns.core.data.source.extensions.a r0 = r0.f35188c
                android.text.Spanned r8 = r0.a(r8)
                goto L_0x00b4
            L_0x00b3:
                r8 = 0
            L_0x00b4:
                r4 = r8
                com.sumsub.sns.presentation.consent.b$d r8 = new com.sumsub.sns.presentation.consent.b$d
                r0 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.consent.b.h.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public b(@NotNull com.sumsub.sns.core.data.source.common.a aVar, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar, @NotNull o oVar, @NotNull com.sumsub.sns.core.data.source.extensions.a aVar2, @NotNull androidx.lifecycle.n0 n0Var) {
        super(aVar, bVar);
        this.f35186a = bVar;
        this.f35187b = oVar;
        this.f35188c = aVar2;
        this.f35189d = new com.sumsub.sns.core.presentation.screen.base.a(n0Var, "consent_selected_agreement", null);
        l0<Integer> f10 = n0Var.f("consent_selected_agreement", null);
        this.f35190e = f10;
        on.f<List<C0597b>> z10 = on.h.z(new e(this, (kotlin.coroutines.d<? super e>) null));
        this.f35191f = z10;
        this.f35192g = on.h.O(on.h.j(f10, z10, new h(this, (kotlin.coroutines.d<? super h>) null)), v0.a(this), h0.a.b(h0.f44413a, 0, 0, 3, (Object) null), new d((Integer) null, (CharSequence) null, (CharSequence) null, (CharSequence) null, (List) null, 31, (DefaultConstructorMarker) null));
    }

    public final void e() {
        showProgress(true);
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new f(this, (kotlin.coroutines.d<? super f>) null), 3, (Object) null);
    }

    private final Integer c() {
        return (Integer) this.f35189d.a(this, f35185i[0]);
    }

    public final com.sumsub.sns.core.data.model.b b() {
        com.sumsub.sns.core.data.model.d dVar;
        Integer c10 = c();
        if (c10 == null) {
            return null;
        }
        int intValue = c10.intValue();
        List<com.sumsub.sns.core.data.model.d> c11 = getStrings().c();
        if (c11 == null || (dVar = (com.sumsub.sns.core.data.model.d) z.k0(c11, intValue)) == null) {
            return null;
        }
        return dVar.c();
    }

    @NotNull
    /* renamed from: d */
    public l0<d> getViewState() {
        return this.f35192g;
    }

    private final void a(Integer num) {
        this.f35189d.a(this, f35185i[0], num);
    }

    @Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000f\u0012\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b¢\u0006\u0004\b\"\u0010#J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013R\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/sumsub/sns/presentation/consent/b$d;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Ljava/lang/Integer;", "i", "()Ljava/lang/Integer;", "selectedAgreementId", "", "b", "Ljava/lang/CharSequence;", "j", "()Ljava/lang/CharSequence;", "titleText", "c", "f", "acceptText", "d", "h", "footerText", "", "Lcom/sumsub/sns/presentation/consent/b$b;", "e", "Ljava/util/List;", "g", "()Ljava/util/List;", "countries", "<init>", "(Ljava/lang/Integer;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/util/List;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements SNSViewModel.SNSViewModelState {

        /* renamed from: a  reason: collision with root package name */
        private final Integer f35196a;

        /* renamed from: b  reason: collision with root package name */
        private final CharSequence f35197b;

        /* renamed from: c  reason: collision with root package name */
        private final CharSequence f35198c;

        /* renamed from: d  reason: collision with root package name */
        private final CharSequence f35199d;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private final List<C0597b> f35200e;

        public d() {
            this((Integer) null, (CharSequence) null, (CharSequence) null, (CharSequence) null, (List) null, 31, (DefaultConstructorMarker) null);
        }

        public d(Integer num, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, @NotNull List<C0597b> list) {
            this.f35196a = num;
            this.f35197b = charSequence;
            this.f35198c = charSequence2;
            this.f35199d = charSequence3;
            this.f35200e = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.a(this.f35196a, dVar.f35196a) && Intrinsics.a(this.f35197b, dVar.f35197b) && Intrinsics.a(this.f35198c, dVar.f35198c) && Intrinsics.a(this.f35199d, dVar.f35199d) && Intrinsics.a(this.f35200e, dVar.f35200e);
        }

        public final CharSequence f() {
            return this.f35198c;
        }

        @NotNull
        public final List<C0597b> g() {
            return this.f35200e;
        }

        public final CharSequence h() {
            return this.f35199d;
        }

        public int hashCode() {
            Integer num = this.f35196a;
            int i10 = 0;
            int hashCode = (num == null ? 0 : num.hashCode()) * 31;
            CharSequence charSequence = this.f35197b;
            int hashCode2 = (hashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
            CharSequence charSequence2 = this.f35198c;
            int hashCode3 = (hashCode2 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
            CharSequence charSequence3 = this.f35199d;
            if (charSequence3 != null) {
                i10 = charSequence3.hashCode();
            }
            return ((hashCode3 + i10) * 31) + this.f35200e.hashCode();
        }

        public final Integer i() {
            return this.f35196a;
        }

        public final CharSequence j() {
            return this.f35197b;
        }

        @NotNull
        public String toString() {
            return "ViewState(selectedAgreementId=" + this.f35196a + ", titleText=" + this.f35197b + ", acceptText=" + this.f35198c + ", footerText=" + this.f35199d + ", countries=" + this.f35200e + ')';
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ d(java.lang.Integer r4, java.lang.CharSequence r5, java.lang.CharSequence r6, java.lang.CharSequence r7, java.util.List r8, int r9, kotlin.jvm.internal.DefaultConstructorMarker r10) {
            /*
                r3 = this;
                r10 = r9 & 1
                r0 = 0
                if (r10 == 0) goto L_0x0007
                r10 = r0
                goto L_0x0008
            L_0x0007:
                r10 = r4
            L_0x0008:
                r4 = r9 & 2
                if (r4 == 0) goto L_0x000e
                r1 = r0
                goto L_0x000f
            L_0x000e:
                r1 = r5
            L_0x000f:
                r4 = r9 & 4
                if (r4 == 0) goto L_0x0015
                r2 = r0
                goto L_0x0016
            L_0x0015:
                r2 = r6
            L_0x0016:
                r4 = r9 & 8
                if (r4 == 0) goto L_0x001b
                goto L_0x001c
            L_0x001b:
                r0 = r7
            L_0x001c:
                r4 = r9 & 16
                if (r4 == 0) goto L_0x0024
                java.util.List r8 = kotlin.collections.r.j()
            L_0x0024:
                r9 = r8
                r4 = r3
                r5 = r10
                r6 = r1
                r7 = r2
                r8 = r0
                r4.<init>(r5, r6, r7, r8, r9)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.consent.b.d.<init>(java.lang.Integer, java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }
    }

    public final C0597b a() {
        T t10;
        boolean z10;
        Iterator<T> it = getViewState().getValue().g().iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            int d10 = ((C0597b) t10).d();
            Integer c10 = c();
            if (c10 != null && d10 == c10.intValue()) {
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
        return (C0597b) t10;
    }

    @NotNull
    public final y1 a(@NotNull String str) {
        return k.d(v0.a(this), (CoroutineContext) null, (o0) null, new g(str, this, (kotlin.coroutines.d<? super g>) null), 3, (Object) null);
    }

    public final void a(int i10) {
        a(Integer.valueOf(i10));
    }
}
