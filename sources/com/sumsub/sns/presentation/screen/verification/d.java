package com.sumsub.sns.presentation.screen.verification;

import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.presentation.base.adapter.SNSDocumentItem;
import com.sumsub.sns.core.presentation.base.adapter.SNSModeratorCommentViewItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00172\u00020\u0001:\u0005\u0003\n\u000b\u0007\u0005B?\b\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0015\u0010\u0016R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u0007\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\n\u0010\bR(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\n\u0010\u0011\"\u0004\b\u0003\u0010\u0012R$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006\"\u0004\b\u0003\u0010\b\u0001\u0004\u0018\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"Lcom/sumsub/sns/presentation/screen/verification/d;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "", "a", "Ljava/lang/CharSequence;", "e", "()Ljava/lang/CharSequence;", "d", "(Ljava/lang/CharSequence;)V", "title", "b", "c", "subtitle", "footer", "", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentItem;", "Ljava/util/List;", "()Ljava/util/List;", "(Ljava/util/List;)V", "documents", "buttonText", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/util/List;Ljava/lang/CharSequence;)V", "f", "Lcom/sumsub/sns/presentation/screen/verification/d$b;", "Lcom/sumsub/sns/presentation/screen/verification/d$c;", "Lcom/sumsub/sns/presentation/screen/verification/d$d;", "Lcom/sumsub/sns/presentation/screen/verification/d$e;", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public abstract class d implements SNSViewModel.SNSViewModelState {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f36156f = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private CharSequence f36157a;

    /* renamed from: b  reason: collision with root package name */
    private CharSequence f36158b;

    /* renamed from: c  reason: collision with root package name */
    private CharSequence f36159c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private List<? extends SNSDocumentItem> f36160d;

    /* renamed from: e  reason: collision with root package name */
    private CharSequence f36161e;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/sumsub/sns/presentation/screen/verification/d$a;", "", "Lcom/sumsub/sns/presentation/screen/verification/d;", "a", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final d a() {
            return new c();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/sumsub/sns/presentation/screen/verification/d$b;", "Lcom/sumsub/sns/presentation/screen/verification/d;", "", "title", "subtitle", "footer", "", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentItem;", "documents", "buttonText", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/util/List;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends d {
        public b(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, @NotNull List<? extends SNSDocumentItem> list, CharSequence charSequence4) {
            super(charSequence, charSequence2, charSequence3, list, charSequence4, (DefaultConstructorMarker) null);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/sumsub/sns/presentation/screen/verification/d$c;", "Lcom/sumsub/sns/presentation/screen/verification/d;", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends d {
        public c() {
            super((CharSequence) null, (CharSequence) null, (CharSequence) null, r.j(), (CharSequence) null, (DefaultConstructorMarker) null);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/sumsub/sns/presentation/screen/verification/d$d;", "Lcom/sumsub/sns/presentation/screen/verification/d;", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSModeratorCommentViewItem;", "viewItem", "", "footer", "<init>", "(Lcom/sumsub/sns/core/presentation/base/adapter/SNSModeratorCommentViewItem;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.presentation.screen.verification.d$d  reason: collision with other inner class name */
    public static final class C0635d extends d {
        public C0635d(@NotNull SNSModeratorCommentViewItem sNSModeratorCommentViewItem, CharSequence charSequence) {
            super((CharSequence) null, (CharSequence) null, charSequence, q.e(sNSModeratorCommentViewItem), (CharSequence) null, (DefaultConstructorMarker) null);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/sumsub/sns/presentation/screen/verification/d$e;", "Lcom/sumsub/sns/presentation/screen/verification/d;", "", "title", "subtitle", "footer", "", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentItem;", "documents", "buttonText", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/util/List;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class e extends d {
        public e(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, @NotNull List<? extends SNSDocumentItem> list, CharSequence charSequence4) {
            super(charSequence, charSequence2, charSequence3, list, charSequence4, (DefaultConstructorMarker) null);
        }
    }

    private d(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, List<? extends SNSDocumentItem> list, CharSequence charSequence4) {
        this.f36157a = charSequence;
        this.f36158b = charSequence2;
        this.f36159c = charSequence3;
        this.f36160d = list;
        this.f36161e = charSequence4;
    }

    public /* synthetic */ d(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, List list, CharSequence charSequence4, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, charSequence2, charSequence3, list, charSequence4);
    }

    public final void a(@NotNull List<? extends SNSDocumentItem> list) {
        this.f36160d = list;
    }

    @NotNull
    public final List<SNSDocumentItem> b() {
        return this.f36160d;
    }

    public final CharSequence c() {
        return this.f36159c;
    }

    public final CharSequence d() {
        return this.f36158b;
    }

    public final CharSequence e() {
        return this.f36157a;
    }

    public final CharSequence a() {
        return this.f36161e;
    }
}
