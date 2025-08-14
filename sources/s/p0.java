package s;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.o;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import m.i;
import m.k;
import org.jetbrains.annotations.NotNull;
import r.c;
import r.x;
import x.d;

@Metadata(bv = {}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001&BO\u0012\u0006\u0010\"\u001a\u00020!\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0018\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00060\u001b\u0012\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00060\u0017¢\u0006\u0004\b$\u0010%J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\bH\u0016J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\bH\u0016R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00060\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR&\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00060\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGeneralAdapter;", "Landroidx/recyclerview/widget/o;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGeneralAdapter$VendorViewHolder;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "onAttachedToRecyclerView", "", "getItemCount", "holder", "position", "onBindViewHolder", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/LayoutInflater;", "", "isGeneralToggleEnabled", "Z", "Lkotlin/Function1;", "", "onItemClicked", "Lkotlin/jvm/functions/Function1;", "Lkotlin/Function2;", "onItemToggleCheckedChange", "Lkotlin/jvm/functions/Function2;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "vendorListData", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "<init>", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "VendorViewHolder", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0})
public final class p0 extends o<i, a> {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final k f14491f;

    /* renamed from: g  reason: collision with root package name */
    public final OTConfiguration f14492g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f14493h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final Function2<String, Boolean, Unit> f14494i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public final Function1<String, Unit> f14495j;

    /* renamed from: k  reason: collision with root package name */
    public LayoutInflater f14496k;

    @Metadata(bv = {}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u0006\u0010\u0010\u001a\u00020\u0004\u0012\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u0016\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00060\u0012¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u0004H\u0002R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00060\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R&\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGeneralAdapter$VendorViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;", "item", "", "isLastItem", "", "bind", "configureColors", "configurePoweredByLogo", "configureSwitchToggle", "isOn", "setToggleColor", "Lcom/onetrust/otpublishers/headless/databinding/OtGoogleVendorListItemBinding;", "binding", "Lcom/onetrust/otpublishers/headless/databinding/OtGoogleVendorListItemBinding;", "isGeneralToggleEnabled", "Z", "Lkotlin/Function1;", "", "onItemClicked", "Lkotlin/jvm/functions/Function1;", "Lkotlin/Function2;", "onItemToggleCheckedChange", "Lkotlin/jvm/functions/Function2;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "vendorListData", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "<init>", "(Lcom/onetrust/otpublishers/headless/databinding/OtGoogleVendorListItemBinding;Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0})
    public static final class a extends RecyclerView.f0 {
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public final d f14497d;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public final k f14498e;

        /* renamed from: f  reason: collision with root package name */
        public final OTConfiguration f14499f;

        /* renamed from: g  reason: collision with root package name */
        public final boolean f14500g;
        @NotNull

        /* renamed from: h  reason: collision with root package name */
        public final Function2<String, Boolean, Unit> f14501h;
        @NotNull

        /* renamed from: i  reason: collision with root package name */
        public final Function1<String, Unit> f14502i;

        public a(@NotNull d dVar, @NotNull k kVar, OTConfiguration oTConfiguration, boolean z10, @NotNull Function2<? super String, ? super Boolean, Unit> function2, @NotNull Function1<? super String, Unit> function1) {
            super(dVar.a());
            this.f14497d = dVar;
            this.f14498e = kVar;
            this.f14499f = oTConfiguration;
            this.f14500g = z10;
            this.f14501h = function2;
            this.f14502i = function1;
        }

        public static final void o(a aVar, i iVar, View view) {
            aVar.f14502i.invoke(iVar.f12194a);
        }

        public static final void p(a aVar, i iVar, CompoundButton compoundButton, boolean z10) {
            aVar.f14501h.invoke(iVar.f12194a, Boolean.valueOf(z10));
            aVar.q(z10);
        }

        public final void m(i iVar) {
            SwitchCompat switchCompat = this.f14497d.f16037c;
            switchCompat.setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) null);
            int ordinal = iVar.f12196c.ordinal();
            if (ordinal == 0) {
                switchCompat.setChecked(true);
                q(true);
            } else if (ordinal == 1) {
                switchCompat.setChecked(false);
                q(false);
            } else if (ordinal == 2) {
                switchCompat.setVisibility(8);
            } else if (ordinal == 3) {
                switchCompat.setChecked(true);
                q(true);
                switchCompat.setEnabled(false);
                switchCompat.setAlpha(0.5f);
            }
            switchCompat.setOnCheckedChangeListener(new o0(this, iVar));
            switchCompat.setContentDescription(this.f14498e.f12219q);
        }

        public final void n(i iVar, boolean z10) {
            int i10;
            int i11;
            boolean z11;
            int i12;
            int i13;
            d dVar = this.f14497d;
            RelativeLayout relativeLayout = dVar.f16041g;
            boolean z12 = !z10;
            if (z12) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            relativeLayout.setVisibility(i10);
            View view = dVar.f16039e;
            if (z12) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            view.setVisibility(i11);
            SwitchCompat switchCompat = dVar.f16037c;
            if (z10 || !this.f14500g) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z11) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            switchCompat.setVisibility(i12);
            TextView textView = dVar.f16040f;
            if (z10) {
                i13 = 0;
            } else {
                i13 = 8;
            }
            textView.setVisibility(i13);
            if (z10 || iVar == null) {
                TextView textView2 = this.f14497d.f16040f;
                x xVar = this.f14498e.f12224v;
                if (xVar == null || !xVar.f14135i) {
                    textView2.setVisibility(8);
                    return;
                }
                c cVar = xVar.f14138l;
                textView2.setTextColor(Color.parseColor(cVar.f14001c));
                t.d.h(textView2, cVar.f13999a.f14060b);
                t.d.d(textView2, cVar.f13999a, this.f14499f);
                return;
            }
            dVar.f16036b.setVisibility(0);
            dVar.f16038d.setText(iVar.f12195b);
            dVar.f16038d.setLabelFor(fd.d.switchButton);
            dVar.f16041g.setOnClickListener((View.OnClickListener) null);
            dVar.f16041g.setOnClickListener(new n0(this, iVar));
            d dVar2 = this.f14497d;
            t.d.b(dVar2.f16038d, this.f14498e.f12213k, (String) null, (OTConfiguration) null, false, 6);
            e.x.C(dVar2.f16036b, this.f14498e.f12225w);
            e.x.l(dVar2.f16039e, this.f14498e.f12207e);
            m(iVar);
        }

        public final void q(boolean z10) {
            String str;
            SwitchCompat switchCompat = this.f14497d.f16037c;
            if (z10) {
                str = this.f14498e.f12209g;
            } else {
                str = this.f14498e.f12210h;
            }
            e.x.q(switchCompat, this.f14498e.f12208f, str);
        }
    }

    public p0(@NotNull k kVar, OTConfiguration oTConfiguration, boolean z10, @NotNull Function2<? super String, ? super Boolean, Unit> function2, @NotNull Function1<? super String, Unit> function1) {
        super(new k0());
        this.f14491f = kVar;
        this.f14492g = oTConfiguration;
        this.f14493h = z10;
        this.f14494i = function2;
        this.f14495j = function1;
    }

    /* renamed from: E */
    public void onBindViewHolder(@NotNull a aVar, int i10) {
        i iVar = (i) z.k0(getCurrentList(), i10);
        boolean z10 = true;
        if (i10 != getItemCount() - 1) {
            z10 = false;
        }
        aVar.n(iVar, z10);
    }

    public int getItemCount() {
        return super.getItemCount() + 1;
    }

    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.f14496k = LayoutInflater.from(recyclerView.getContext());
    }

    public RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        LayoutInflater layoutInflater = this.f14496k;
        if (layoutInflater == null) {
            layoutInflater = null;
        }
        return new a(d.b(layoutInflater, viewGroup, false), this.f14491f, this.f14492g, this.f14493h, this.f14494i, this.f14495j);
    }
}
