package com.sumsub.sns.presentation.screen.error.network;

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

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0007B\u0017\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0003\u001a\u00020\u0002H\u0014J\b\u0010\u0005\u001a\u00020\u0004H\u0014J\b\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\u000e"}, d2 = {"Lcom/sumsub/sns/presentation/screen/error/network/b;", "Lcom/sumsub/sns/presentation/screen/error/b;", "Lcom/sumsub/sns/presentation/screen/error/network/b$a;", "b", "", "onPrepared", "Lcom/sumsub/sns/core/data/model/n;", "a", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "<init>", "(Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/dynamic/b;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class b extends com.sumsub.sns.presentation.screen.error.b<a> {

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/error/network/b$a;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.presentation.screen.error.network.SNSNetworkErrorViewModel$onPrepared$1", f = "SNSNetworkErrorViewModel.kt", l = {25, 26, 27}, m = "invokeSuspend")
    /* renamed from: com.sumsub.sns.presentation.screen.error.network.b$b  reason: collision with other inner class name */
    static final class C0604b extends l implements Function2<a, d<? super a>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f35268a;

        /* renamed from: b  reason: collision with root package name */
        Object f35269b;

        /* renamed from: c  reason: collision with root package name */
        int f35270c;

        /* renamed from: d  reason: collision with root package name */
        /* synthetic */ Object f35271d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ b f35272e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0604b(b bVar, d<? super C0604b> dVar) {
            super(2, dVar);
            this.f35272e = bVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull a aVar, d<? super a> dVar) {
            return ((C0604b) create(aVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            C0604b bVar = new C0604b(this.f35272e, dVar);
            bVar.f35271d = obj;
            return bVar;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v10, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: com.sumsub.sns.presentation.screen.error.network.b$a} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x007f A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x0080  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r6.f35270c
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L_0x003d
                if (r1 == r4) goto L_0x0035
                if (r1 == r3) goto L_0x0029
                if (r1 != r2) goto L_0x0021
                java.lang.Object r0 = r6.f35269b
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                java.lang.Object r1 = r6.f35268a
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                java.lang.Object r2 = r6.f35271d
                com.sumsub.sns.presentation.screen.error.network.b$a r2 = (com.sumsub.sns.presentation.screen.error.network.b.a) r2
                sk.u.b(r7)
                goto L_0x0083
            L_0x0021:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L_0x0029:
                java.lang.Object r1 = r6.f35268a
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                java.lang.Object r3 = r6.f35271d
                com.sumsub.sns.presentation.screen.error.network.b$a r3 = (com.sumsub.sns.presentation.screen.error.network.b.a) r3
                sk.u.b(r7)
                goto L_0x006b
            L_0x0035:
                java.lang.Object r1 = r6.f35271d
                com.sumsub.sns.presentation.screen.error.network.b$a r1 = (com.sumsub.sns.presentation.screen.error.network.b.a) r1
                sk.u.b(r7)
                goto L_0x0054
            L_0x003d:
                sk.u.b(r7)
                java.lang.Object r7 = r6.f35271d
                r1 = r7
                com.sumsub.sns.presentation.screen.error.network.b$a r1 = (com.sumsub.sns.presentation.screen.error.network.b.a) r1
                com.sumsub.sns.presentation.screen.error.network.b r7 = r6.f35272e
                r6.f35271d = r1
                r6.f35270c = r4
                java.lang.String r4 = "sns_oops_network_title"
                java.lang.Object r7 = r7.getString(r4, r6)
                if (r7 != r0) goto L_0x0054
                return r0
            L_0x0054:
                java.lang.CharSequence r7 = (java.lang.CharSequence) r7
                com.sumsub.sns.presentation.screen.error.network.b r4 = r6.f35272e
                r6.f35271d = r1
                r6.f35268a = r7
                r6.f35270c = r3
                java.lang.String r3 = "sns_oops_network_html"
                java.lang.Object r3 = r4.getString(r3, r6)
                if (r3 != r0) goto L_0x0067
                return r0
            L_0x0067:
                r5 = r1
                r1 = r7
                r7 = r3
                r3 = r5
            L_0x006b:
                java.lang.CharSequence r7 = (java.lang.CharSequence) r7
                com.sumsub.sns.presentation.screen.error.network.b r4 = r6.f35272e
                r6.f35271d = r3
                r6.f35268a = r1
                r6.f35269b = r7
                r6.f35270c = r2
                java.lang.String r2 = "sns_oops_action_retry"
                java.lang.Object r2 = r4.getString(r2, r6)
                if (r2 != r0) goto L_0x0080
                return r0
            L_0x0080:
                r0 = r7
                r7 = r2
                r2 = r3
            L_0x0083:
                java.lang.CharSequence r7 = (java.lang.CharSequence) r7
                com.sumsub.sns.presentation.screen.error.network.b$a r7 = r2.a(r1, r0, r7)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.error.network.b.C0604b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public b(@NotNull com.sumsub.sns.core.data.source.common.a aVar, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar) {
        super(aVar, bVar);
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
        SNSViewModel.updateState$default(this, false, new C0604b(this, (d<? super C0604b>) null), 1, (Object) null);
    }

    @NotNull
    public n a() {
        return new n.c((Throwable) null, (Object) null, 3, (DefaultConstructorMarker) null);
    }

    @Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u0006\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/sumsub/sns/presentation/screen/error/network/b$a;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "", "title", "subtitle", "retry", "a", "", "toString", "", "hashCode", "", "other", "", "equals", "Ljava/lang/CharSequence;", "f", "()Ljava/lang/CharSequence;", "b", "e", "c", "d", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements SNSViewModel.SNSViewModelState {

        /* renamed from: a  reason: collision with root package name */
        private final CharSequence f35265a;

        /* renamed from: b  reason: collision with root package name */
        private final CharSequence f35266b;

        /* renamed from: c  reason: collision with root package name */
        private final CharSequence f35267c;

        public a() {
            this((CharSequence) null, (CharSequence) null, (CharSequence) null, 7, (DefaultConstructorMarker) null);
        }

        public a(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
            this.f35265a = charSequence;
            this.f35266b = charSequence2;
            this.f35267c = charSequence3;
        }

        @NotNull
        public final a a(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
            return new a(charSequence, charSequence2, charSequence3);
        }

        public final CharSequence d() {
            return this.f35267c;
        }

        public final CharSequence e() {
            return this.f35266b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f35265a, aVar.f35265a) && Intrinsics.a(this.f35266b, aVar.f35266b) && Intrinsics.a(this.f35267c, aVar.f35267c);
        }

        public final CharSequence f() {
            return this.f35265a;
        }

        public int hashCode() {
            CharSequence charSequence = this.f35265a;
            int i10 = 0;
            int hashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
            CharSequence charSequence2 = this.f35266b;
            int hashCode2 = (hashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
            CharSequence charSequence3 = this.f35267c;
            if (charSequence3 != null) {
                i10 = charSequence3.hashCode();
            }
            return hashCode2 + i10;
        }

        @NotNull
        public String toString() {
            return "ViewState(title=" + this.f35265a + ", subtitle=" + this.f35266b + ", retry=" + this.f35267c + ')';
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ a(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : charSequence, (i10 & 2) != 0 ? null : charSequence2, (i10 & 4) != 0 ? null : charSequence3);
        }
    }
}
