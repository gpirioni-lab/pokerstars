package com.sumsub.sns.geo.presentation;

import com.sumsub.sns.core.data.model.g;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0003\b\t\u0005\u000f\u0010\u0011B9\b\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\b\u0010\u0006\u0001\u0007\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Lcom/sumsub/sns/geo/presentation/f;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "", "a", "Ljava/lang/CharSequence;", "d", "()Ljava/lang/CharSequence;", "title", "b", "c", "subtitle", "primaryButton", "secondaryButton", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "e", "f", "g", "Lcom/sumsub/sns/geo/presentation/f$a;", "Lcom/sumsub/sns/geo/presentation/f$b;", "Lcom/sumsub/sns/geo/presentation/f$c;", "Lcom/sumsub/sns/geo/presentation/f$d;", "Lcom/sumsub/sns/geo/presentation/f$e;", "Lcom/sumsub/sns/geo/presentation/f$f;", "Lcom/sumsub/sns/geo/presentation/f$g;", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public abstract class f implements SNSViewModel.SNSViewModelState {

    /* renamed from: a  reason: collision with root package name */
    private final CharSequence f35155a;

    /* renamed from: b  reason: collision with root package name */
    private final CharSequence f35156b;

    /* renamed from: c  reason: collision with root package name */
    private final CharSequence f35157c;

    /* renamed from: d  reason: collision with root package name */
    private final CharSequence f35158d;

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0007\u0018\u00002\u00020\u0001B9\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u000e"}, d2 = {"Lcom/sumsub/sns/geo/presentation/f$a;", "Lcom/sumsub/sns/geo/presentation/f;", "Lcom/sumsub/sns/core/data/model/g$a;", "e", "Lcom/sumsub/sns/core/data/model/g$a;", "()Lcom/sumsub/sns/core/data/model/g$a;", "result", "", "title", "subtitle", "primaryButton", "secondaryButton", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lcom/sumsub/sns/core/data/model/g$a;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends f {

        /* renamed from: e  reason: collision with root package name */
        private final g.a f35159e;

        public a(CharSequence charSequence, CharSequence charSequence2, g.a aVar, CharSequence charSequence3, CharSequence charSequence4) {
            super(charSequence, charSequence2, charSequence3, charSequence4, (DefaultConstructorMarker) null);
            this.f35159e = aVar;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\n\u0018\u00002\u00020\u0001BE\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/geo/presentation/f$b;", "Lcom/sumsub/sns/geo/presentation/f;", "", "e", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "icon", "", "Ljava/lang/CharSequence;", "()Ljava/lang/CharSequence;", "hint", "title", "subtitle", "primaryButton", "secondaryButton", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends f {
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private final String f35160e;

        /* renamed from: f  reason: collision with root package name */
        private final CharSequence f35161f;

        public b(CharSequence charSequence, CharSequence charSequence2, @NotNull String str, CharSequence charSequence3, CharSequence charSequence4, CharSequence charSequence5) {
            super(charSequence, charSequence2, charSequence4, charSequence5, (DefaultConstructorMarker) null);
            this.f35160e = str;
            this.f35161f = charSequence3;
        }

        public final CharSequence e() {
            return this.f35161f;
        }

        @NotNull
        public final String f() {
            return this.f35160e;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/sumsub/sns/geo/presentation/f$c;", "Lcom/sumsub/sns/geo/presentation/f;", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends f {
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public static final c f35162e = new c();

        private c() {
            super((CharSequence) null, (CharSequence) null, (CharSequence) null, (CharSequence) null, 15, (DefaultConstructorMarker) null);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0007\u0018\u00002\u00020\u0001BO\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0019\u0010\u001aR&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u0012\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0017\u0010\u0013\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0004\u0010\u0012¨\u0006\u001b"}, d2 = {"Lcom/sumsub/sns/geo/presentation/f$d;", "Lcom/sumsub/sns/geo/presentation/f;", "", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "e", "Ljava/util/List;", "g", "()Ljava/util/List;", "getFormItems$annotations", "()V", "formItems", "", "f", "Ljava/lang/String;", "()Ljava/lang/String;", "currentCountry", "Lcom/sumsub/sns/core/data/model/e;", "Lcom/sumsub/sns/core/data/model/e;", "()Lcom/sumsub/sns/core/data/model/e;", "appConfig", "", "title", "subtitle", "primaryButton", "secondaryButton", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/util/List;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/e;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class d extends f {
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private final List<FormItem> f35163e;

        /* renamed from: f  reason: collision with root package name */
        private final String f35164f;
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        private final com.sumsub.sns.core.data.model.e f35165g;

        public d(CharSequence charSequence, CharSequence charSequence2, @NotNull List<? extends FormItem> list, String str, @NotNull com.sumsub.sns.core.data.model.e eVar, CharSequence charSequence3, CharSequence charSequence4) {
            super(charSequence, charSequence2, charSequence3, charSequence4, (DefaultConstructorMarker) null);
            this.f35163e = list;
            this.f35164f = str;
            this.f35165g = eVar;
        }

        @NotNull
        public final List<FormItem> g() {
            return this.f35163e;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/sumsub/sns/geo/presentation/f$e;", "Lcom/sumsub/sns/geo/presentation/f;", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class e extends f {
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public static final e f35166e = new e();

        private e() {
            super((CharSequence) null, (CharSequence) null, (CharSequence) null, (CharSequence) null, (DefaultConstructorMarker) null);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\n\u0018\u00002\u00020\u0001BE\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/geo/presentation/f$f;", "Lcom/sumsub/sns/geo/presentation/f;", "", "e", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "icon", "", "Ljava/lang/CharSequence;", "()Ljava/lang/CharSequence;", "hint", "title", "subtitle", "primaryButton", "secondaryButton", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.geo.presentation.f$f  reason: collision with other inner class name */
    public static final class C0595f extends f {
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private final String f35167e;

        /* renamed from: f  reason: collision with root package name */
        private final CharSequence f35168f;

        public C0595f(CharSequence charSequence, CharSequence charSequence2, @NotNull String str, CharSequence charSequence3, CharSequence charSequence4, CharSequence charSequence5) {
            super(charSequence, charSequence2, charSequence4, charSequence5, (DefaultConstructorMarker) null);
            this.f35167e = str;
            this.f35168f = charSequence3;
        }

        public final CharSequence e() {
            return this.f35168f;
        }

        @NotNull
        public final String f() {
            return this.f35167e;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0007\u0018\u00002\u00020\u0001B7\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u000e"}, d2 = {"Lcom/sumsub/sns/geo/presentation/f$g;", "Lcom/sumsub/sns/geo/presentation/f;", "", "e", "Ljava/lang/String;", "()Ljava/lang/String;", "icon", "", "title", "subtitle", "primaryButton", "secondaryButton", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class g extends f {
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private final String f35169e;

        public g(CharSequence charSequence, CharSequence charSequence2, @NotNull String str, CharSequence charSequence3, CharSequence charSequence4) {
            super(charSequence, charSequence2, charSequence3, charSequence4, (DefaultConstructorMarker) null);
            this.f35169e = str;
        }

        @NotNull
        public final String e() {
            return this.f35169e;
        }
    }

    private f(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4) {
        this.f35155a = charSequence;
        this.f35156b = charSequence2;
        this.f35157c = charSequence3;
        this.f35158d = charSequence4;
    }

    public /* synthetic */ f(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, charSequence2, charSequence3, charSequence4);
    }

    public final CharSequence a() {
        return this.f35157c;
    }

    public final CharSequence b() {
        return this.f35158d;
    }

    public final CharSequence c() {
        return this.f35156b;
    }

    public final CharSequence d() {
        return this.f35155a;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : charSequence, (i10 & 2) != 0 ? null : charSequence2, (i10 & 4) != 0 ? null : charSequence3, (i10 & 8) != 0 ? null : charSequence4, (DefaultConstructorMarker) null);
    }
}
