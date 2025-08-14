package com.sumsub.sns.presentation.consent;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.x0;
import androidx.lifecycle.a1;
import androidx.lifecycle.b1;
import androidx.lifecycle.x0;
import com.sumsub.internal.R$dimen;
import com.sumsub.internal.R$id;
import com.sumsub.internal.R$layout;
import com.sumsub.sns.core.common.ExtensionsKt;
import com.sumsub.sns.core.common.LifecycleAwareFindView;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.k;
import com.sumsub.sns.core.common.o;
import com.sumsub.sns.core.common.w;
import com.sumsub.sns.core.data.listener.SNSCountryPicker;
import com.sumsub.sns.core.data.listener.SNSDefaultCountryPickerKt;
import com.sumsub.sns.core.data.listener.SNSIconHandler;
import com.sumsub.sns.core.data.model.SNSCompletionResult;
import com.sumsub.sns.core.presentation.BaseFragment;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.widget.SNSCardRadioButton;
import com.sumsub.sns.presentation.consent.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(bv = {}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 32\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b1\u00102J\b\u0010\u0005\u001a\u00020\u0004H\u0014J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014J\u001a\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014J\b\u0010\u0015\u001a\u00020\fH\u0016R\u001b\u0010\u0019\u001a\u00020\u00038TX\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u001a8BX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u001dR\u001d\u0010#\u001a\u0004\u0018\u00010\u001f8BX\u0002¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\"R\u001d\u0010%\u001a\u0004\u0018\u00010\u001f8BX\u0002¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\b\u001b\u0010\"R\u001d\u0010(\u001a\u0004\u0018\u00010&8BX\u0002¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b$\u0010'R\u001d\u0010+\u001a\u0004\u0018\u00010)8BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b \u0010*R\u001e\u00100\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00064"}, d2 = {"Lcom/sumsub/sns/presentation/consent/a;", "Lcom/sumsub/sns/core/presentation/BaseFragment;", "Lcom/sumsub/sns/presentation/consent/b$d;", "Lcom/sumsub/sns/presentation/consent/b;", "", "getLayoutId", "Lcom/sumsub/sns/core/common/o;", "finishReason", "", "onFinishCalled", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "event", "", "handleEvent", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "state", "a", "onDestroyView", "Lsk/m;", "f", "()Lcom/sumsub/sns/presentation/consent/b;", "viewModel", "Landroid/widget/Button;", "b", "Lcom/sumsub/sns/core/common/LifecycleAwareFindView;", "()Landroid/widget/Button;", "button", "Landroid/widget/TextView;", "c", "e", "()Landroid/widget/TextView;", "title", "d", "footer", "Landroid/widget/RadioGroup;", "()Landroid/widget/RadioGroup;", "radioGroup", "Landroid/widget/ImageView;", "()Landroid/widget/ImageView;", "image", "", "Lcom/sumsub/sns/presentation/consent/b$b;", "g", "Ljava/util/List;", "countries", "<init>", "()V", "h", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class a extends BaseFragment<b.d, b> {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final C0596a f35170h = new C0596a((DefaultConstructorMarker) null);

    /* renamed from: i  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f35171i = {n0.j(new e0(a.class, "button", "getButton()Landroid/widget/Button;", 0)), n0.j(new e0(a.class, "title", "getTitle()Landroid/widget/TextView;", 0)), n0.j(new e0(a.class, "footer", "getFooter()Landroid/widget/TextView;", 0)), n0.j(new e0(a.class, "radioGroup", "getRadioGroup()Landroid/widget/RadioGroup;", 0)), n0.j(new e0(a.class, "image", "getImage()Landroid/widget/ImageView;", 0))};
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final m f35172a = x0.c(this, n0.b(b.class), new e(new d(this)), new x0.a(this), new f(this));
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final LifecycleAwareFindView f35173b = w.a(this, R$id.sns_primary_button);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final LifecycleAwareFindView f35174c = w.a(this, R$id.sns_title);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final LifecycleAwareFindView f35175d = w.a(this, R$id.sns_footer);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final LifecycleAwareFindView f35176e = w.a(this, R$id.sns_radiogroup);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final LifecycleAwareFindView f35177f = w.a(this, R$id.sns_icon);

    /* renamed from: g  reason: collision with root package name */
    private List<b.C0597b> f35178g;

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0005\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/sumsub/sns/presentation/consent/a$a;", "", "Lcom/sumsub/sns/presentation/consent/a;", "a", "", "REQUEST_KEY_CONSENT", "Ljava/lang/String;", "TAG", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.presentation.consent.a$a  reason: collision with other inner class name */
    public static final class C0596a {
        private C0596a() {
        }

        public /* synthetic */ C0596a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final a a() {
            return new a();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "a", "(Ljava/lang/String;)V"}, k = 3, mv = {1, 7, 1})
    static final class b extends t implements Function1<String, Unit> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f35179a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(a aVar) {
            super(1);
            this.f35179a = aVar;
        }

        public final void a(@NotNull String str) {
            this.f35179a.getViewModel().a(str);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()V"}, k = 3, mv = {1, 7, 1})
    static final class c extends t implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f35180a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(a aVar) {
            super(0);
            this.f35180a = aVar;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:12:0x0027, code lost:
            if (r0 == null) goto L_0x0029;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void a() {
            /*
                r9 = this;
                com.sumsub.sns.presentation.consent.a r0 = r9.f35180a
                com.sumsub.sns.presentation.consent.b r0 = r0.getViewModel()
                com.sumsub.sns.presentation.consent.b$b r0 = r0.a()
                r1 = 1
                r2 = 0
                if (r0 == 0) goto L_0x0029
                com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem r0 = r0.c()
                if (r0 == 0) goto L_0x0029
                java.lang.String r0 = r0.getCode()
                if (r0 == 0) goto L_0x0029
                int r3 = r0.length()
                if (r3 <= 0) goto L_0x0022
                r3 = 1
                goto L_0x0023
            L_0x0022:
                r3 = 0
            L_0x0023:
                if (r3 == 0) goto L_0x0026
                goto L_0x0027
            L_0x0026:
                r0 = 0
            L_0x0027:
                if (r0 != 0) goto L_0x002b
            L_0x0029:
                java.lang.String r0 = "Other"
            L_0x002b:
                com.sumsub.sns.presentation.consent.a r3 = r9.f35180a
                com.sumsub.sns.presentation.consent.b r3 = r3.getViewModel()
                com.sumsub.sns.core.data.model.b r3 = r3.b()
                if (r3 == 0) goto L_0x003d
                java.lang.String r3 = r3.q()
                if (r3 != 0) goto L_0x003f
            L_0x003d:
                java.lang.String r3 = ""
            L_0x003f:
                com.sumsub.sns.presentation.consent.a r4 = r9.f35180a
                com.sumsub.sns.core.analytics.c r4 = r4.getAnalyticsDelegate()
                com.sumsub.sns.presentation.consent.a r5 = r9.f35180a
                com.sumsub.sns.core.analytics.Screen r5 = r5.getScreen()
                com.sumsub.sns.core.analytics.Control r6 = com.sumsub.sns.core.analytics.Control.AcceptButton
                r7 = 2
                kotlin.Pair[] r7 = new kotlin.Pair[r7]
                java.lang.String r8 = "agreementCountry"
                kotlin.Pair r0 = sk.y.a(r8, r0)
                r7[r2] = r0
                java.lang.String r0 = "agreementTitleKey"
                kotlin.Pair r0 = sk.y.a(r0, r3)
                r7[r1] = r0
                java.util.Map r0 = kotlin.collections.n0.l(r7)
                r4.a(r5, r6, r0)
                com.sumsub.sns.presentation.consent.a r0 = r9.f35180a
                com.sumsub.sns.presentation.consent.b r0 = r0.getViewModel()
                r0.e()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.consent.a.c.a():void");
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/fragment/app/Fragment;", "a", "()Landroidx/fragment/app/Fragment;"}, k = 3, mv = {1, 7, 1})
    public static final class d extends t implements Function0<Fragment> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Fragment f35181a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(Fragment fragment) {
            super(0);
            this.f35181a = fragment;
        }

        @NotNull
        /* renamed from: a */
        public final Fragment invoke() {
            return this.f35181a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/lifecycle/a1;", "a", "()Landroidx/lifecycle/a1;"}, k = 3, mv = {1, 7, 1})
    public static final class e extends t implements Function0<a1> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0 f35182a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(Function0 function0) {
            super(0);
            this.f35182a = function0;
        }

        @NotNull
        /* renamed from: a */
        public final a1 invoke() {
            return ((b1) this.f35182a.invoke()).getViewModelStore();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/x0$b;", "a", "()Landroidx/lifecycle/x0$b;"}, k = 3, mv = {1, 7, 1})
    static final class f extends t implements Function0<x0.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f35183a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(a aVar) {
            super(0);
            this.f35183a = aVar;
        }

        @NotNull
        /* renamed from: a */
        public final x0.b invoke() {
            a aVar = this.f35183a;
            return new c(aVar, aVar.getServiceLocator(), this.f35183a.getArguments());
        }
    }

    private final TextView b() {
        return (TextView) this.f35175d.a(this, f35171i[2]);
    }

    private final ImageView c() {
        return (ImageView) this.f35177f.a(this, f35171i[4]);
    }

    private final RadioGroup d() {
        return (RadioGroup) this.f35176e.a(this, f35171i[3]);
    }

    private final TextView e() {
        return (TextView) this.f35174c.a(this, f35171i[1]);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: f */
    public b getViewModel() {
        return (b) this.f35172a.getValue();
    }

    /* access modifiers changed from: protected */
    public int getLayoutId() {
        return R$layout.sns_fragment_agreement_selector;
    }

    /* access modifiers changed from: protected */
    public void handleEvent(@NotNull SNSViewModel.SNSViewModelEvent sNSViewModelEvent) {
        if (sNSViewModelEvent instanceof b.c) {
            BaseFragment.navigateTo$default(this, com.sumsub.sns.presentation.dialogs.bottomsheet.a.f35218b.a(((b.c) sNSViewModelEvent).b()).forResult("REQUEST_KEY_CONSENT"), (String) null, 2, (Object) null);
        } else {
            super.handleEvent(sNSViewModelEvent);
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.f35178g = null;
    }

    public boolean onFinishCalled(@NotNull o oVar) {
        if (!(oVar instanceof o.c)) {
            return super.onFinishCalled(oVar);
        }
        BaseFragment.finish$default(this, new o.d((SNSCompletionResult) null, 1, (DefaultConstructorMarker) null), (Object) null, (Long) null, 6, (Object) null);
        return false;
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Button a10 = a();
        if (a10 != null) {
            k.a((View) a10, (Function0<Unit>) new c(this));
        }
        ImageView c10 = c();
        if (c10 != null) {
            c10.setImageDrawable(b0.f33428a.getIconHandler().onResolveIcon(requireContext(), SNSIconHandler.SNSCommonIcons.PICTURE_AGREEMENT.getImageName()));
        }
    }

    private final Button a() {
        return (Button) this.f35173b.a(this, f35171i[0]);
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public void handleState(@NotNull b.d dVar, Bundle bundle) {
        int childCount;
        Drawable drawable;
        Button a10 = a();
        if (a10 != null) {
            a10.setText(dVar.f());
        }
        TextView b10 = b();
        if (b10 != null) {
            b10.setText(dVar.h());
        }
        TextView e10 = e();
        if (e10 != null) {
            e10.setText(dVar.j());
        }
        TextView b11 = b();
        if (b11 != null) {
            ExtensionsKt.handleUrlClicks(b11, new b(this));
        }
        Button a11 = a();
        int i10 = 0;
        if (a11 != null) {
            a11.setEnabled(dVar.i() != null);
        }
        TextView b12 = b();
        if (b12 != null) {
            b12.setVisibility(dVar.i() == null ? 4 : 0);
        }
        if (!Intrinsics.a(this.f35178g, dVar.g())) {
            RadioGroup d10 = d();
            if (d10 != null) {
                d10.removeAllViews();
            }
            int i11 = 0;
            for (T next : dVar.g()) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    r.t();
                }
                b.C0597b bVar = (b.C0597b) next;
                SNSCountryPicker.CountryItem c10 = bVar.c();
                SNSCardRadioButton sNSCardRadioButton = new SNSCardRadioButton(requireContext(), (AttributeSet) null, 0, 0, 14, (DefaultConstructorMarker) null);
                sNSCardRadioButton.setText(c10.getName());
                sNSCardRadioButton.setTag(Integer.valueOf(bVar.d()));
                if (c10.getCode().length() == 0) {
                    drawable = b0.f33428a.getIconHandler().onResolveIcon(requireContext(), SNSIconHandler.SNSCommonIcons.COUNTRY_OTHER.getImageName());
                } else {
                    drawable = SNSDefaultCountryPickerKt.getFlagDrawable(c10, requireContext());
                }
                sNSCardRadioButton.setStartDrawable(drawable);
                sNSCardRadioButton.setOnCheckedChangeListener(new wh.a(this, bVar));
                RadioGroup d11 = d();
                if (d11 != null) {
                    RadioGroup.LayoutParams layoutParams = new RadioGroup.LayoutParams(-1, -2);
                    layoutParams.setMargins(0, 0, 0, getResources().getDimensionPixelSize(R$dimen.sns_margin_small_tiny));
                    Unit unit = Unit.f39065a;
                    d11.addView(sNSCardRadioButton, layoutParams);
                }
                i11 = i12;
            }
            RadioGroup d12 = d();
            if (d12 != null && (childCount = d12.getChildCount()) > 0) {
                while (true) {
                    int i13 = i10 + 1;
                    View childAt = d12.getChildAt(i10);
                    SNSCardRadioButton sNSCardRadioButton2 = childAt instanceof SNSCardRadioButton ? (SNSCardRadioButton) childAt : null;
                    if (sNSCardRadioButton2 != null) {
                        sNSCardRadioButton2.setChecked(Intrinsics.a(sNSCardRadioButton2.getTag(), dVar.i()));
                    }
                    if (i13 >= childCount) {
                        break;
                    }
                    i10 = i13;
                }
            }
            this.f35178g = dVar.g();
        }
    }

    /* access modifiers changed from: private */
    public static final void a(a aVar, b.C0597b bVar, CompoundButton compoundButton, boolean z10) {
        if (z10) {
            aVar.getViewModel().a(bVar.d());
        }
    }
}
