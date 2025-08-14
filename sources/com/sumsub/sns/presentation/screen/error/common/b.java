package com.sumsub.sns.presentation.screen.error.common;

import com.sumsub.sns.core.data.model.n;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0004B\u001f\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0014J\b\u0010\u0007\u001a\u00020\u0006H\u0014R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/presentation/screen/error/common/b;", "Lcom/sumsub/sns/presentation/screen/error/b;", "Lcom/sumsub/sns/presentation/screen/error/common/b$a;", "Lcom/sumsub/sns/core/data/model/n;", "a", "b", "", "onPrepared", "Lcom/sumsub/sns/core/data/source/extensions/a;", "Lcom/sumsub/sns/core/data/source/extensions/a;", "extensionProvider", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "<init>", "(Lcom/sumsub/sns/core/data/source/extensions/a;Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/dynamic/b;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class b extends com.sumsub.sns.presentation.screen.error.b<a> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final com.sumsub.sns.core.data.source.extensions.a f35236a;

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/error/common/b$a;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.presentation.screen.error.common.SNSCommonErrorViewModel$onPrepared$1", f = "SNSCommonErrorViewModel.kt", l = {28, 29, 30}, m = "invokeSuspend")
    /* renamed from: com.sumsub.sns.presentation.screen.error.common.b$b  reason: collision with other inner class name */
    static final class C0601b extends l implements Function2<a, d<? super a>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f35240a;

        /* renamed from: b  reason: collision with root package name */
        Object f35241b;

        /* renamed from: c  reason: collision with root package name */
        int f35242c;

        /* renamed from: d  reason: collision with root package name */
        /* synthetic */ Object f35243d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ b f35244e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0601b(b bVar, d<? super C0601b> dVar) {
            super(2, dVar);
            this.f35244e = bVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull a aVar, d<? super a> dVar) {
            return ((C0601b) create(aVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            C0601b bVar = new C0601b(this.f35244e, dVar);
            bVar.f35243d = obj;
            return bVar;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v14, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: com.sumsub.sns.presentation.screen.error.common.b$a} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x007f  */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x009b A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x009c  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r7.f35242c
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L_0x003f
                if (r1 == r5) goto L_0x0037
                if (r1 == r4) goto L_0x002b
                if (r1 != r3) goto L_0x0023
                java.lang.Object r0 = r7.f35241b
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                java.lang.Object r1 = r7.f35240a
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                java.lang.Object r2 = r7.f35243d
                com.sumsub.sns.presentation.screen.error.common.b$a r2 = (com.sumsub.sns.presentation.screen.error.common.b.a) r2
                sk.u.b(r8)
                goto L_0x009e
            L_0x0023:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L_0x002b:
                java.lang.Object r1 = r7.f35240a
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                java.lang.Object r4 = r7.f35243d
                com.sumsub.sns.presentation.screen.error.common.b$a r4 = (com.sumsub.sns.presentation.screen.error.common.b.a) r4
                sk.u.b(r8)
                goto L_0x007b
            L_0x0037:
                java.lang.Object r1 = r7.f35243d
                com.sumsub.sns.presentation.screen.error.common.b$a r1 = (com.sumsub.sns.presentation.screen.error.common.b.a) r1
                sk.u.b(r8)
                goto L_0x0056
            L_0x003f:
                sk.u.b(r8)
                java.lang.Object r8 = r7.f35243d
                r1 = r8
                com.sumsub.sns.presentation.screen.error.common.b$a r1 = (com.sumsub.sns.presentation.screen.error.common.b.a) r1
                com.sumsub.sns.presentation.screen.error.common.b r8 = r7.f35244e
                r7.f35243d = r1
                r7.f35242c = r5
                java.lang.String r5 = "sns_oops_fatal_title"
                java.lang.Object r8 = r8.getString(r5, r7)
                if (r8 != r0) goto L_0x0056
                return r0
            L_0x0056:
                java.lang.String r8 = (java.lang.String) r8
                if (r8 == 0) goto L_0x0065
                com.sumsub.sns.presentation.screen.error.common.b r5 = r7.f35244e
                com.sumsub.sns.core.data.source.extensions.a r5 = r5.f35236a
                android.text.Spanned r8 = r5.a(r8)
                goto L_0x0066
            L_0x0065:
                r8 = r2
            L_0x0066:
                com.sumsub.sns.presentation.screen.error.common.b r5 = r7.f35244e
                r7.f35243d = r1
                r7.f35240a = r8
                r7.f35242c = r4
                java.lang.String r4 = "sns_oops_fatal_html"
                java.lang.Object r4 = r5.getString(r4, r7)
                if (r4 != r0) goto L_0x0077
                return r0
            L_0x0077:
                r6 = r1
                r1 = r8
                r8 = r4
                r4 = r6
            L_0x007b:
                java.lang.String r8 = (java.lang.String) r8
                if (r8 == 0) goto L_0x0089
                com.sumsub.sns.presentation.screen.error.common.b r2 = r7.f35244e
                com.sumsub.sns.core.data.source.extensions.a r2 = r2.f35236a
                android.text.Spanned r2 = r2.a(r8)
            L_0x0089:
                com.sumsub.sns.presentation.screen.error.common.b r8 = r7.f35244e
                r7.f35243d = r4
                r7.f35240a = r1
                r7.f35241b = r2
                r7.f35242c = r3
                java.lang.String r3 = "sns_oops_action_goBack"
                java.lang.Object r8 = r8.getString(r3, r7)
                if (r8 != r0) goto L_0x009c
                return r0
            L_0x009c:
                r0 = r2
                r2 = r4
            L_0x009e:
                java.lang.CharSequence r8 = (java.lang.CharSequence) r8
                com.sumsub.sns.presentation.screen.error.common.b$a r8 = r2.a(r1, r0, r8)
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.error.common.b.C0601b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public b(@NotNull com.sumsub.sns.core.data.source.extensions.a aVar, @NotNull com.sumsub.sns.core.data.source.common.a aVar2, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar) {
        super(aVar2, bVar);
        this.f35236a = aVar;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: b */
    public a getDefaultState() {
        return new a((CharSequence) null, (CharSequence) null, (CharSequence) null, 7, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    public void onPrepared() {
        super.onPrepared();
        SNSViewModel.updateState$default(this, false, new C0601b(this, (d<? super C0601b>) null), 1, (Object) null);
    }

    @NotNull
    public n a() {
        return new n.a((Throwable) null, (Object) null, 3, (DefaultConstructorMarker) null);
    }

    @Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u0006\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/sumsub/sns/presentation/screen/error/common/b$a;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "", "title", "subtitle", "goBack", "a", "", "toString", "", "hashCode", "", "other", "", "equals", "Ljava/lang/CharSequence;", "f", "()Ljava/lang/CharSequence;", "b", "e", "c", "d", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements SNSViewModel.SNSViewModelState {

        /* renamed from: a  reason: collision with root package name */
        private final CharSequence f35237a;

        /* renamed from: b  reason: collision with root package name */
        private final CharSequence f35238b;

        /* renamed from: c  reason: collision with root package name */
        private final CharSequence f35239c;

        public a() {
            this((CharSequence) null, (CharSequence) null, (CharSequence) null, 7, (DefaultConstructorMarker) null);
        }

        public a(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
            this.f35237a = charSequence;
            this.f35238b = charSequence2;
            this.f35239c = charSequence3;
        }

        @NotNull
        public final a a(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
            return new a(charSequence, charSequence2, charSequence3);
        }

        public final CharSequence d() {
            return this.f35239c;
        }

        public final CharSequence e() {
            return this.f35238b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f35237a, aVar.f35237a) && Intrinsics.a(this.f35238b, aVar.f35238b) && Intrinsics.a(this.f35239c, aVar.f35239c);
        }

        public final CharSequence f() {
            return this.f35237a;
        }

        public int hashCode() {
            CharSequence charSequence = this.f35237a;
            int i10 = 0;
            int hashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
            CharSequence charSequence2 = this.f35238b;
            int hashCode2 = (hashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
            CharSequence charSequence3 = this.f35239c;
            if (charSequence3 != null) {
                i10 = charSequence3.hashCode();
            }
            return hashCode2 + i10;
        }

        @NotNull
        public String toString() {
            return "ViewState(title=" + this.f35237a + ", subtitle=" + this.f35238b + ", goBack=" + this.f35239c + ')';
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ a(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : charSequence, (i10 & 2) != 0 ? null : charSequence2, (i10 & 4) != 0 ? null : charSequence3);
        }
    }
}
