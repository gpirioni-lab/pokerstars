package u;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import androidx.fragment.app.x0;
import androidx.lifecycle.b1;
import androidx.lifecycle.l;
import androidx.lifecycle.x0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import e.x;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.n0;
import m.h;
import n.k;
import o2.a;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import s.r;
import s.t;
import sk.m;
import sk.q;
import w.b;

@Metadata(bv = {}, d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\\B\u0007¢\u0006\u0004\bZ\u0010[J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J$\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u001a\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0017J\u0012\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u0004H\u0016J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0002H\u0016J\u0010\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J\b\u0010\u0019\u001a\u00020\u0004H\u0002J\b\u0010\u001a\u001a\u00020\u0004H\u0002J\u0010\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J\u0018\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J\b\u0010\u001f\u001a\u00020\u0004H\u0002J\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0016H\u0002J\u001b\u0010\"\u001a\u00020\u00042\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0016H\u0002J\u0010\u0010&\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J\b\u0010'\u001a\u00020\u0004H\u0002J\u0010\u0010(\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J\u0010\u0010)\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J\u0010\u0010*\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J\b\u0010+\u001a\u00020\u0004H\u0002J\u0016\u0010/\u001a\u00020\u00042\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,H\u0002J\b\u00100\u001a\u00020\u0004H\u0002J\u0010\u00103\u001a\u00020\u00162\u0006\u00102\u001a\u000201H\u0003J\u000e\u00106\u001a\u00020\u00042\u0006\u00105\u001a\u000204J\u000e\u00109\u001a\u00020\u00042\u0006\u00108\u001a\u000207J\b\u0010:\u001a\u00020\u0004H\u0002J\b\u0010;\u001a\u00020\u0004H\u0002R\u0018\u0010=\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020<8BX\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0018\u0010C\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010F\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u0010HR\u0016\u0010J\u001a\u00020I8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010O\u001a\u0004\u0018\u0001078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010R\u001a\u00020Q8\u0002X\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u001b\u0010Y\u001a\u00020T8BX\u0002¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X¨\u0006]"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/fragment/OTSDKListFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "Landroid/app/Dialog;", "onCreateDialog", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "onDestroyView", "outState", "onSaveInstanceState", "", "isChecked", "allowAllOnClick", "closeSearchView", "closeViews", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;", "sdkListData", "configureAllowAllToggle", "configureAllowAllToggleColor", "configureAllowAllVisibility", "isVisible", "isEmptySelected", "configureFilterButton", "(Ljava/lang/Boolean;)V", "isOn", "configureFilterButtonColor", "configureHeaderElements", "configureSearchBar", "configureSearchbarColors", "configureUIElements", "initializeAdapter", "initializeClickListeners", "", "", "currentSelectedCategories", "initializeOtSdkListFilterFragment", "initializeRecyclerview", "", "themeMode", "initializeViewModel", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "otPublishersHeadlessSDK", "setOTInstance", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKListItemAdapter$OTSdkListener;", "listener", "setSdkClickListener", "setSearchQuery", "showOTSdkListFilterFragment", "Lcom/onetrust/otpublishers/headless/databinding/FragmentOtSdkListBinding;", "_binding", "Lcom/onetrust/otpublishers/headless/databinding/FragmentOtSdkListBinding;", "getBinding", "()Lcom/onetrust/otpublishers/headless/databinding/FragmentOtSdkListBinding;", "binding", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "bottomSheetDialog", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTSdkListFilterFragment;", "otSdkListFilterFragment", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTSdkListFilterFragment;", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKAdapter;", "sdkAdapter", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKAdapter;", "sdkListener", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKListItemAdapter$OTSdkListener;", "Lcom/onetrust/otpublishers/headless/UI/Helper/UIUtils;", "uiUtils", "Lcom/onetrust/otpublishers/headless/UI/Helper/UIUtils;", "Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTSDKListViewModel;", "viewModel$delegate", "Lsk/m;", "getViewModel", "()Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTSDKListViewModel;", "viewModel", "<init>", "()V", "Companion", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0})
public final class a1 extends BottomSheetDialogFragment {
    @NotNull
    public static final a X = new a();
    public x.b I;
    @NotNull
    public final m K;
    public OTPublishersHeadlessSDK L;
    public OTConfiguration O;
    @NotNull
    public final k P = new k();
    public t Q;
    public r R;
    public BottomSheetDialog S;
    public f1 T;

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/fragment/OTSDKListFragment$Companion;", "", "", "fragmentTag", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTSDKListFragment;", "newInstance", "LOG_TAG", "Ljava/lang/String;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"com/onetrust/otpublishers/headless/UI/fragment/OTSDKListFragment$configureSearchBar$1$1", "Landroidx/appcompat/widget/SearchView$m;", "", "query", "", "b", "newText", "a", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0})
    public static final class b implements SearchView.m {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ a1 f15095a;

        public b(a1 a1Var) {
            this.f15095a = a1Var;
        }

        public boolean a(@NotNull String str) {
            boolean z10;
            if (str.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.f15095a.T0().a("");
            } else {
                this.f15095a.T0().a(str);
            }
            return false;
        }

        public boolean b(@NotNull String str) {
            this.f15095a.T0().a(str);
            return false;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class c extends kotlin.jvm.internal.t implements Function0<Fragment> {

        /* renamed from: l  reason: collision with root package name */
        public final /* synthetic */ Fragment f15096l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.f15096l = fragment;
        }

        public Object invoke() {
            return this.f15096l;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/lifecycle/b1;", "invoke", "()Landroidx/lifecycle/b1;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class d extends kotlin.jvm.internal.t implements Function0<b1> {

        /* renamed from: l  reason: collision with root package name */
        public final /* synthetic */ Function0 f15097l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(Function0 function0) {
            super(0);
            this.f15097l = function0;
        }

        public Object invoke() {
            return (b1) this.f15097l.invoke();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/lifecycle/a1;", "invoke", "()Landroidx/lifecycle/a1;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class e extends kotlin.jvm.internal.t implements Function0<androidx.lifecycle.a1> {

        /* renamed from: l  reason: collision with root package name */
        public final /* synthetic */ m f15098l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(m mVar) {
            super(0);
            this.f15098l = mVar;
        }

        public Object invoke() {
            return x0.d(this.f15098l).getViewModelStore();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Lo2/a;", "invoke", "()Lo2/a;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class f extends kotlin.jvm.internal.t implements Function0<o2.a> {

        /* renamed from: l  reason: collision with root package name */
        public final /* synthetic */ m f15099l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public f(Function0 function0, m mVar) {
            super(0);
            this.f15099l = mVar;
        }

        public Object invoke() {
            b1 a10 = x0.d(this.f15099l);
            o2.a aVar = null;
            l lVar = a10 instanceof l ? (l) a10 : null;
            if (lVar != null) {
                aVar = lVar.getDefaultViewModelCreationExtras();
            }
            return aVar == null ? a.C0185a.f13160b : aVar;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/x0$b;", "invoke", "()Landroidx/lifecycle/x0$b;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class g extends kotlin.jvm.internal.t implements Function0<x0.b> {

        /* renamed from: l  reason: collision with root package name */
        public final /* synthetic */ a1 f15100l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public g(a1 a1Var) {
            super(0);
            this.f15100l = a1Var;
        }

        public Object invoke() {
            return new b.a(this.f15100l.requireActivity().getApplication());
        }
    }

    public a1() {
        g gVar = new g(this);
        m b10 = o.b(q.NONE, new d(new c(this)));
        this.K = androidx.fragment.app.x0.c(this, n0.b(w.b.class), new e(b10), new f((Function0) null, b10), gVar);
    }

    public static final void B0(a1 a1Var, DialogInterface dialogInterface) {
        BottomSheetDialog bottomSheetDialog;
        a1Var.S = (BottomSheetDialog) dialogInterface;
        a1Var.P.n(a1Var.getActivity(), a1Var.S);
        BottomSheetDialog bottomSheetDialog2 = a1Var.S;
        if (bottomSheetDialog2 != null) {
            bottomSheetDialog2.setCancelable(false);
        }
        BottomSheetDialog bottomSheetDialog3 = a1Var.S;
        if (bottomSheetDialog3 != null) {
            bottomSheetDialog3.setCanceledOnTouchOutside(false);
        }
        if (a1Var.requireArguments().containsKey("SDK_LIST_VIEW_TITLE") && (bottomSheetDialog = a1Var.S) != null) {
            bottomSheetDialog.setTitle((CharSequence) a1Var.requireArguments().getString("SDK_LIST_VIEW_TITLE"));
        }
        BottomSheetDialog bottomSheetDialog4 = a1Var.S;
        if (bottomSheetDialog4 != null) {
            bottomSheetDialog4.setOnKeyListener(new q0(a1Var));
        }
    }

    public static final void C0(a1 a1Var, View view) {
        a1Var.a();
    }

    public static final void D0(a1 a1Var, Boolean bool) {
        a1Var.I.f16031b.f16056f.setChecked(bool.booleanValue());
    }

    public static final void E0(a1 a1Var, List list) {
        a1Var.z0(list);
    }

    public static final void F0(a1 a1Var, List list, boolean z10) {
        w.b T0 = a1Var.T0();
        T0.getClass();
        T0.f15929f0.setValue(list);
        a1Var.T0().Q = z10;
        a1Var.T0().b();
        a1Var.y0(Boolean.valueOf(z10));
        boolean c10 = a1Var.T0().c();
        if (!Boolean.parseBoolean(a1Var.T0().L)) {
            c10 = false;
        }
        a1Var.J0(c10);
    }

    public static final void G0(a1 a1Var, h hVar) {
        a1Var.R = new r(hVar, a1Var.O, a1Var.T0().L, a1Var.T0().O, a1Var.T0().P, new b1(a1Var), new c1(a1Var));
        a1Var.I.f16031b.f16054d.setAdapter(a1Var.R);
        a1Var.I.f16031b.f16054d.setItemAnimator((RecyclerView.m) null);
        a1Var.A0(hVar);
        x.b bVar = a1Var.I;
        x.l(bVar.f16032c, hVar.f12180c);
        x.l(bVar.f16031b.f16058h, hVar.f12180c);
        bVar.f16031b.f16055e.setText(hVar.f12191n.f14003e);
        if (!b.c.o(hVar.f12191n.f14001c)) {
            bVar.f16031b.f16055e.setTextColor(Color.parseColor(hVar.f12191n.f14001c));
        }
        a1Var.K0(bVar.f16031b.f16056f.isChecked(), hVar);
        w.b T0 = a1Var.T0();
        boolean z10 = false;
        if (Boolean.parseBoolean(T0.L) && (!w.b.C(T0, (String) null, 1) || T0.c())) {
            z10 = true;
        }
        a1Var.J0(z10);
        x.f fVar = a1Var.I.f16031b;
        fVar.f16059i.setBackgroundColor(Color.parseColor(hVar.f12180c));
        fVar.f16057g.setTextColor(Color.parseColor(hVar.f12188k.f14001c));
        x.l(fVar.f16057g, hVar.f12180c);
        fVar.f16052b.setContentDescription(hVar.f12192o.f14167n.a());
        x.p(fVar.f16052b, hVar.f12179b);
        a1Var.y0((Boolean) null);
        a1Var.b();
        a1Var.O0(hVar);
    }

    public static final void H0(a1 a1Var, h hVar, CompoundButton compoundButton, boolean z10) {
        a1Var.K0(z10, hVar);
    }

    public static final void I0(a1 a1Var, x.f fVar, View view) {
        boolean isChecked = fVar.f16056f.isChecked();
        w.b T0 = a1Var.T0();
        T0.Y.clear();
        T0.Z.clear();
        for (m.f fVar2 : (Iterable) x.d(T0.f15930g0)) {
            T0.Y.add(fVar2.f12169a);
            String c10 = T0.T.c(fVar2.f12169a);
            if (c10 != null) {
                T0.Z.put(c10, T0.Y);
            }
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = T0.I;
        if (oTPublishersHeadlessSDK != null) {
            List<String> list = T0.Y;
            JSONArray jSONArray = new JSONArray();
            for (String put : list) {
                jSONArray.put(put);
            }
            oTPublishersHeadlessSDK.updateAllSDKConsentStatus(jSONArray, isChecked);
        }
        T0.b();
    }

    public static final boolean M0(a1 a1Var) {
        a1Var.T0().a("");
        return false;
    }

    public static final boolean N0(a1 a1Var, DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (i10 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        a1Var.a();
        return true;
    }

    public static final void P0(a1 a1Var) {
        a1Var.I.f16031b.f16060j.D(a1Var.T0().S, true);
    }

    public static final void Q0(a1 a1Var, View view) {
        f1 f1Var = a1Var.T;
        f1 f1Var2 = null;
        if (f1Var == null) {
            f1Var = null;
        }
        if (!f1Var.isAdded()) {
            f1 f1Var3 = a1Var.T;
            if (f1Var3 != null) {
                f1Var2 = f1Var3;
            }
            f1Var2.show(a1Var.requireActivity().getSupportFragmentManager(), OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
        }
    }

    public static final void R0(a1 a1Var, List list) {
        r rVar = a1Var.R;
        if (rVar != null) {
            rVar.submitList(list);
        }
    }

    public final void A0(h hVar) {
        SwitchCompat switchCompat = this.I.f16031b.f16056f;
        switchCompat.setContentDescription(hVar.f12187j);
        switchCompat.setOnCheckedChangeListener(new o0(this, hVar));
    }

    public final void J0(boolean z10) {
        int i10;
        x.f fVar = this.I.f16031b;
        SwitchCompat switchCompat = fVar.f16056f;
        int i11 = 0;
        if (z10) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        switchCompat.setVisibility(i10);
        TextView textView = fVar.f16055e;
        if (!z10) {
            i11 = 8;
        }
        textView.setVisibility(i11);
    }

    public final void K0(boolean z10, h hVar) {
        String str;
        k kVar;
        String str2;
        Context context;
        SwitchCompat switchCompat;
        x.f fVar = this.I.f16031b;
        if (z10) {
            kVar = this.P;
            context = requireContext();
            switchCompat = fVar.f16056f;
            str2 = hVar.f12186i;
            str = hVar.f12184g;
        } else {
            kVar = this.P;
            context = requireContext();
            switchCompat = fVar.f16056f;
            str2 = hVar.f12186i;
            str = hVar.f12185h;
        }
        kVar.m(context, switchCompat, str2, str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:78:0x01b0 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x01b2  */
    @androidx.annotation.RequiresApi
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean L0(int r28) {
        /*
            r27 = this;
            r0 = r27
            r1 = r28
            w.b r2 = r27.T0()
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r3 = r0.L
            if (r3 != 0) goto L_0x0017
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r3 = new com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK
            android.content.Context r4 = r27.getContext()
            r3.<init>(r4)
            r0.L = r3
        L_0x0017:
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r3 = r0.L
            r2.getClass()
            r2.I = r3
            r4 = 0
            if (r3 == 0) goto L_0x0026
            org.json.JSONObject r3 = r3.getPreferenceCenterData()
            goto L_0x0027
        L_0x0026:
            r3 = r4
        L_0x0027:
            r6 = 0
            if (r3 != 0) goto L_0x002b
            goto L_0x0098
        L_0x002b:
            r.b0 r7 = new r.b0
            android.app.Application r8 = r2.B()
            r7.<init>(r8)
            r.z r8 = r7.e(r1)
            r.l r9 = r8.f14168o
            java.lang.String r10 = "PCenterCookieListFilterAria"
            boolean r11 = r3.has(r10)
            r12 = 2
            if (r11 == 0) goto L_0x0049
            java.lang.String r10 = e.x.h(r3, r10, r4, r12)
            r9.f14056a = r10
        L_0x0049:
            java.lang.String r10 = "PCVendorListFilterUnselectedAriaLabel"
            boolean r11 = r3.has(r10)
            if (r11 == 0) goto L_0x0057
            java.lang.String r10 = e.x.h(r3, r10, r4, r12)
            r9.f14058c = r10
        L_0x0057:
            java.lang.String r10 = "PCVendorListFilterSelectedAriaLabel"
            boolean r11 = r3.has(r10)
            if (r11 == 0) goto L_0x0065
            java.lang.String r10 = e.x.h(r3, r10, r4, r12)
            r9.f14057b = r10
        L_0x0065:
            java.lang.String r9 = "PCenterCookieListSearch"
            boolean r10 = r3.has(r9)
            if (r10 == 0) goto L_0x0075
            r.a r10 = r8.f14162i
            java.lang.String r9 = e.x.h(r3, r9, r4, r12)
            r10.f13983i = r9
        L_0x0075:
            java.lang.String r9 = "PCenterBackText"
            boolean r10 = r3.has(r9)
            if (r10 == 0) goto L_0x0085
            r.n r10 = r8.f14167n
            java.lang.String r9 = e.x.h(r3, r9, r4, r12)
            r10.f14063a = r9
        L_0x0085:
            v.c r9 = new v.c
            r9.<init>()
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r10 = r2.I
            if (r10 == 0) goto L_0x009d
            android.app.Application r11 = r2.B()
            boolean r10 = r9.m(r10, r11, r1)
            if (r10 != 0) goto L_0x009d
        L_0x0098:
            r26 = r2
            r13 = 0
            goto L_0x01ae
        L_0x009d:
            v.a r10 = new v.a
            r10.<init>(r1)
            r.d0 r1 = r7.g(r1)
            v.f r7 = new v.f
            r7.<init>()
            androidx.lifecycle.d0<m.h> r15 = r2.f15931h0
            m.h r14 = new m.h
            java.lang.String r11 = "PCShowCookieDescription"
            boolean r11 = e.x.x(r3, r11, r6, r12)
            java.lang.String r13 = r8.f14158e
            if (r13 == 0) goto L_0x00c2
            int r13 = r13.length()
            if (r13 != 0) goto L_0x00c0
            goto L_0x00c2
        L_0x00c0:
            r13 = 0
            goto L_0x00c3
        L_0x00c2:
            r13 = 1
        L_0x00c3:
            java.lang.String r6 = "#FFFFFF"
            java.lang.String r5 = "#696969"
            java.lang.String r4 = "PcTextColor"
            if (r13 != 0) goto L_0x00d9
            java.lang.String r13 = r8.f14158e
            r17 = r15
            r15 = 0
            java.lang.String r0 = e.x.h(r3, r4, r15, r12)
            java.lang.String r0 = r10.b(r13, r0, r5, r6)
            goto L_0x00dc
        L_0x00d9:
            r17 = r15
            r0 = 0
        L_0x00dc:
            java.lang.String r13 = r8.f14154a
            if (r13 == 0) goto L_0x00e9
            int r13 = r13.length()
            if (r13 != 0) goto L_0x00e7
            goto L_0x00e9
        L_0x00e7:
            r13 = 0
            goto L_0x00ea
        L_0x00e9:
            r13 = 1
        L_0x00ea:
            if (r13 != 0) goto L_0x00fc
            java.lang.String r13 = r8.f14154a
            java.lang.String r15 = "PcBackgroundColor"
            r26 = r2
            r2 = 0
            java.lang.String r15 = e.x.h(r3, r15, r2, r12)
            java.lang.String r2 = r10.b(r13, r15, r5, r6)
            goto L_0x00ff
        L_0x00fc:
            r26 = r2
            r2 = 0
        L_0x00ff:
            java.lang.String r13 = r8.f14156c
            if (r13 == 0) goto L_0x010c
            int r13 = r13.length()
            if (r13 != 0) goto L_0x010a
            goto L_0x010c
        L_0x010a:
            r13 = 0
            goto L_0x010d
        L_0x010c:
            r13 = 1
        L_0x010d:
            if (r13 != 0) goto L_0x0124
            java.lang.String r13 = r8.f14156c
            java.lang.String r15 = "PcButtonColor"
            r28 = r2
            r2 = 0
            java.lang.String r15 = e.x.h(r3, r15, r2, r12)
            java.lang.String r2 = "#6CC04A"
            java.lang.String r12 = "#80BE5A"
            java.lang.String r2 = r10.b(r13, r15, r2, r12)
            r13 = r2
            goto L_0x0127
        L_0x0124:
            r28 = r2
            r13 = 0
        L_0x0127:
            java.lang.String r2 = r8.f14157d
            if (r2 == 0) goto L_0x0134
            int r2 = r2.length()
            if (r2 != 0) goto L_0x0132
            goto L_0x0134
        L_0x0132:
            r2 = 0
            goto L_0x0135
        L_0x0134:
            r2 = 1
        L_0x0135:
            if (r2 != 0) goto L_0x0146
            java.lang.String r2 = r8.f14157d
            r24 = r13
            r12 = 2
            r15 = 0
            java.lang.String r13 = e.x.h(r3, r4, r15, r12)
            java.lang.String r2 = r10.b(r2, r13, r5, r6)
            goto L_0x014a
        L_0x0146:
            r24 = r13
            r15 = 0
            r2 = r15
        L_0x014a:
            java.lang.String r5 = r8.f14155b
            java.lang.String r4 = r10.c(r5, r4, r15)
            if (r1 == 0) goto L_0x0155
            java.lang.String r5 = r1.f14019c
            goto L_0x0156
        L_0x0155:
            r5 = 0
        L_0x0156:
            if (r1 == 0) goto L_0x015b
            java.lang.String r6 = r1.f14020d
            goto L_0x015c
        L_0x015b:
            r6 = 0
        L_0x015c:
            if (r1 == 0) goto L_0x0161
            java.lang.String r1 = r1.f14021e
            goto L_0x0162
        L_0x0161:
            r1 = 0
        L_0x0162:
            java.lang.String r10 = "BConsentText"
            r12 = 2
            r13 = 0
            java.lang.String r19 = e.x.h(r3, r10, r13, r12)
            r.c r10 = r8.f14159f
            java.lang.String r12 = "Name"
            r13 = 1
            r.c r20 = r7.d(r3, r10, r12, r13)
            r.c r10 = r8.f14160g
            java.lang.String r12 = "Description"
            r.c r21 = r7.d(r3, r10, r12, r13)
            r.a r10 = r8.f14162i
            java.lang.String r12 = r8.f14154a
            r.a r22 = r7.c(r10, r12)
            r.c r10 = r8.f14161h
            java.lang.String r12 = "PCenterAllowAllConsentText"
            r13 = 0
            r.c r23 = r7.d(r3, r10, r12, r13)
            r.x r3 = r9.f15646u
            r25 = r3
            r9 = r14
            r10 = r11
            r11 = r0
            r12 = r28
            r13 = r24
            r0 = r14
            r14 = r2
            r2 = r17
            r15 = r4
            r16 = r5
            r17 = r6
            r18 = r1
            r24 = r8
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r2.setValue(r0)
            r26.b()
            r13 = 1
        L_0x01ae:
            if (r13 != 0) goto L_0x01b2
            r0 = 0
            return r0
        L_0x01b2:
            r0 = r26
            androidx.lifecycle.d0<java.util.List<java.lang.String>> r1 = r0.f15929f0
            androidx.lifecycle.v r2 = r27.getViewLifecycleOwner()
            u.v0 r3 = new u.v0
            r4 = r27
            r3.<init>(r4)
            r1.observe(r2, r3)
            androidx.lifecycle.d0<m.h> r1 = r0.f15931h0
            androidx.lifecycle.v r2 = r27.getViewLifecycleOwner()
            u.w0 r3 = new u.w0
            r3.<init>(r4)
            r1.observe(r2, r3)
            androidx.lifecycle.d0<java.util.List<m.f>> r1 = r0.f15930g0
            androidx.lifecycle.v r2 = r27.getViewLifecycleOwner()
            u.x0 r3 = new u.x0
            r3.<init>(r4)
            r1.observe(r2, r3)
            androidx.lifecycle.d0<java.lang.Boolean> r0 = r0.f15932i0
            androidx.lifecycle.v r1 = r27.getViewLifecycleOwner()
            u.y0 r2 = new u.y0
            r2.<init>(r4)
            r0.observe(r1, r2)
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: u.a1.L0(int):boolean");
    }

    public final void O0(h hVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        SearchView searchView = this.I.f16031b.f16060j;
        if (hVar.f12190m.f13983i.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            searchView.setQueryHint(hVar.f12190m.f13983i);
        }
        EditText editText = (EditText) searchView.findViewById(c0.f.D);
        String str = hVar.f12190m.f13976b;
        if (str == null || str.length() == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            editText.setTextColor(Color.parseColor(hVar.f12190m.f13976b));
        }
        String str2 = hVar.f12190m.f13977c;
        if (str2 == null || str2.length() == 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (!z12) {
            editText.setHintTextColor(Color.parseColor(hVar.f12190m.f13977c));
        }
        String str3 = hVar.f12190m.f13978d;
        if (str3 == null || str3.length() == 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (!z13) {
            ((ImageView) searchView.findViewById(c0.f.B)).setColorFilter(Color.parseColor(hVar.f12190m.f13978d), PorterDuff.Mode.SRC_IN);
        }
        String str4 = hVar.f12190m.f13980f;
        if (str4 == null || str4.length() == 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        if (!z14) {
            ((ImageView) searchView.findViewById(c0.f.f8309y)).setColorFilter(Color.parseColor(hVar.f12190m.f13980f), PorterDuff.Mode.SRC_IN);
        }
        View findViewById = searchView.findViewById(c0.f.f8310z);
        findViewById.setBackgroundResource(fd.c.ot_search_border);
        r.a aVar = hVar.f12190m;
        String str5 = aVar.f13981g;
        if (str5 == null || str5.length() == 0) {
            z15 = true;
        } else {
            z15 = false;
        }
        String str6 = null;
        if (!(!z15)) {
            str5 = null;
        }
        if (str5 == null) {
            str5 = SessionDescription.SUPPORTED_SDP_VERSION;
        }
        String str7 = aVar.f13979e;
        if (str7 == null || str7.length() == 0) {
            z16 = true;
        } else {
            z16 = false;
        }
        if (!(!z16)) {
            str7 = null;
        }
        if (str7 == null) {
            str7 = hVar.f12180c;
        }
        String str8 = aVar.f13975a;
        if (str8 == null || str8.length() == 0) {
            z17 = true;
        } else {
            z17 = false;
        }
        if (!(!z17)) {
            str8 = null;
        }
        if (str8 == null) {
            str8 = "#2D6B6767";
        }
        String str9 = aVar.f13982h;
        if (str9 == null || str9.length() == 0) {
            z18 = true;
        } else {
            z18 = false;
        }
        if (true ^ z18) {
            str6 = str9;
        }
        if (str6 == null) {
            str6 = "20";
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setStroke(Integer.parseInt(str5), Color.parseColor(str7));
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor(str8));
        gradientDrawable.setCornerRadius(Float.parseFloat(str6));
        findViewById.setBackground(gradientDrawable);
    }

    public final void S0(boolean z10) {
        String str;
        ImageView imageView = this.I.f16031b.f16053c;
        if (T0().f15931h0.getValue() != null) {
            if (z10) {
                str = ((h) x.d(T0().f15931h0)).f12181d;
            } else {
                str = ((h) x.d(T0().f15931h0)).f12182e;
            }
            x.p(imageView, str);
        }
    }

    public final w.b T0() {
        return (w.b) this.K.getValue();
    }

    public final void a() {
        boolean z10;
        boolean z11;
        dismiss();
        T0().a();
        w.b T0 = T0();
        for (String str : T0.Z.keySet()) {
            JSONArray e10 = T0.T.e(str);
            int length = e10.length();
            int i10 = 0;
            int i11 = 0;
            for (int i12 = 0; i12 < length; i12++) {
                String obj = e10.get(i12).toString();
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = T0.I;
                if (oTPublishersHeadlessSDK == null || oTPublishersHeadlessSDK.getConsentStatusForSDKId(obj) != 0) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    i10++;
                    if (i10 == e10.length()) {
                        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = T0.I;
                        if (oTPublishersHeadlessSDK2 != null) {
                            oTPublishersHeadlessSDK2.updatePurposeConsent(str, false, true);
                        }
                        i10 = 0;
                    }
                } else {
                    OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = T0.I;
                    if (oTPublishersHeadlessSDK3 == null || 1 != oTPublishersHeadlessSDK3.getConsentStatusForSDKId(obj)) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    if (z11 && (i11 = i11 + 1) == e10.length()) {
                        OTPublishersHeadlessSDK oTPublishersHeadlessSDK4 = T0.I;
                        if (oTPublishersHeadlessSDK4 != null) {
                            oTPublishersHeadlessSDK4.updatePurposeConsent(str, true, true);
                        }
                        i11 = 0;
                    }
                }
            }
        }
        t tVar = this.Q;
        if (tVar != null) {
            tVar.a();
        }
    }

    public final void b() {
        SearchView searchView = this.I.f16031b.f16060j;
        searchView.setIconifiedByDefault(false);
        searchView.onActionViewExpanded();
        searchView.clearFocus();
        searchView.setOnQueryTextListener(new b(this));
        searchView.setOnCloseListener(new p0(this));
    }

    public final void d() {
        x.f fVar = this.I.f16031b;
        fVar.f16052b.setOnClickListener(new s0(this));
        fVar.f16053c.setOnClickListener(new t0(this));
        fVar.f16056f.setOnClickListener(new u0(this, fVar));
    }

    public final void e() {
        new Handler(Looper.getMainLooper()).post(new r0(this));
    }

    public void onConfigurationChanged(@NotNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.P.n(requireActivity(), this.S);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        w.b T0 = T0();
        Bundle arguments = getArguments();
        T0.getClass();
        if (arguments != null) {
            T0.O = arguments.getString("ALWAYS_ACTIVE_TEXT", "Always Active");
            T0.P = arguments.getString("ALWAYS_ACTIVE_TEXT_COLOR");
            T0.L = arguments.getString("sdkLevelOptOutShow");
            T0.b(arguments.getString("OT_GROUP_ID_LIST"));
        }
        s activity = getActivity();
        if (v.b.i(activity, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG)) {
            SharedPreferences sharedPreferences = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", str);
            if (b.c.o(string)) {
                string = str;
            }
            if (!string.equals(OTThemeConstants.OT_SDK_UI_THEME)) {
                String string2 = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", str);
                if (!b.c.o(string2)) {
                    str = string2;
                }
                if (!str.equals(OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR_LANDSCAPE_FULL_SCREEN)) {
                    return;
                }
            }
            OTLogger.a(3, "OneTrust", "set theme to OT defined theme ");
            setStyle(0, fd.g.OTSDKTheme);
        }
    }

    @NotNull
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        onCreateDialog.setOnShowListener(new n0(this));
        return onCreateDialog;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0078, code lost:
        r2 = fd.d.view2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0080, code lost:
        r2 = fd.d.view3;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.View onCreateView(@org.jetbrains.annotations.NotNull android.view.LayoutInflater r20, android.view.ViewGroup r21, android.os.Bundle r22) {
        /*
            r19 = this;
            r0 = r19
            n.k r1 = r0.P
            android.content.Context r2 = r19.requireContext()
            int r3 = fd.e.fragment_ot_sdk_list
            r4 = r20
            r5 = r21
            android.view.View r1 = r1.c(r2, r4, r5, r3)
            int r2 = fd.d.H2
            android.view.View r3 = r1.findViewById(r2)
            java.lang.String r4 = "Missing required view with ID: "
            if (r3 == 0) goto L_0x00ad
            int r2 = fd.d.back_from_sdklist
            android.view.View r5 = r3.findViewById(r2)
            r8 = r5
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            if (r8 == 0) goto L_0x009b
            int r2 = fd.d.filter_sdk
            android.view.View r5 = r3.findViewById(r2)
            r9 = r5
            android.widget.ImageView r9 = (android.widget.ImageView) r9
            if (r9 == 0) goto L_0x009b
            int r2 = fd.d.rv_sdk_list
            android.view.View r5 = r3.findViewById(r2)
            r10 = r5
            androidx.recyclerview.widget.RecyclerView r10 = (androidx.recyclerview.widget.RecyclerView) r10
            if (r10 == 0) goto L_0x009b
            int r2 = fd.d.sdk_allow_all_title
            android.view.View r5 = r3.findViewById(r2)
            r11 = r5
            android.widget.TextView r11 = (android.widget.TextView) r11
            if (r11 == 0) goto L_0x009b
            int r2 = fd.d.sdk_allow_all_toggle
            android.view.View r5 = r3.findViewById(r2)
            r12 = r5
            androidx.appcompat.widget.SwitchCompat r12 = (androidx.appcompat.widget.SwitchCompat) r12
            if (r12 == 0) goto L_0x009b
            int r2 = fd.d.sdk_list_page_title
            android.view.View r5 = r3.findViewById(r2)
            r13 = r5
            android.widget.TextView r13 = (android.widget.TextView) r13
            if (r13 == 0) goto L_0x009b
            r14 = r3
            android.widget.RelativeLayout r14 = (android.widget.RelativeLayout) r14
            int r2 = fd.d.sdk_title
            android.view.View r5 = r3.findViewById(r2)
            r15 = r5
            android.widget.TextView r15 = (android.widget.TextView) r15
            if (r15 == 0) goto L_0x009b
            int r2 = fd.d.search_sdk
            android.view.View r5 = r3.findViewById(r2)
            r16 = r5
            androidx.appcompat.widget.SearchView r16 = (androidx.appcompat.widget.SearchView) r16
            if (r16 == 0) goto L_0x009b
            int r2 = fd.d.view2
            android.view.View r17 = r3.findViewById(r2)
            if (r17 == 0) goto L_0x009b
            int r2 = fd.d.view3
            android.view.View r18 = r3.findViewById(r2)
            if (r18 == 0) goto L_0x009b
            x.f r2 = new x.f
            r6 = r2
            r7 = r14
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            androidx.coordinatorlayout.widget.CoordinatorLayout r1 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r1
            x.b r3 = new x.b
            r3.<init>(r1, r2, r1)
            r0.I = r3
            androidx.coordinatorlayout.widget.CoordinatorLayout r1 = r3.f16030a
            return r1
        L_0x009b:
            android.content.res.Resources r1 = r3.getResources()
            java.lang.String r1 = r1.getResourceName(r2)
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r1 = r4.concat(r1)
            r2.<init>(r1)
            throw r2
        L_0x00ad:
            android.content.res.Resources r1 = r1.getResources()
            java.lang.String r1 = r1.getResourceName(r2)
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r1 = r4.concat(r1)
            r2.<init>(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: u.a1.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.I = null;
    }

    public void onSaveInstanceState(@NotNull Bundle bundle) {
        bundle.putInt("NAV_FROM_PCDETAILS", T0().Q ^ true ? 1 : 0);
        super.onSaveInstanceState(bundle);
    }

    @RequiresApi
    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (bundle != null && bundle.containsKey("NAV_FROM_PCDETAILS")) {
            int i10 = bundle.getInt("NAV_FROM_PCDETAILS");
            w.b T0 = T0();
            boolean z10 = true;
            if (i10 != 1) {
                z10 = false;
            }
            T0.K = z10;
            bundle.remove("NAV_FROM_PCDETAILS");
        }
        if (!L0(k.b(requireContext(), this.O))) {
            dismiss();
            return;
        }
        d();
        this.I.f16031b.f16054d.setLayoutManager(new LinearLayoutManager(requireContext()));
        e();
    }

    public final void y0(Boolean bool) {
        String str;
        String str2;
        x.f fVar = this.I.f16031b;
        r.l lVar = ((h) x.d(T0().f15931h0)).f12192o.f14168o;
        if (bool != null) {
            bool.booleanValue();
            S0(bool.booleanValue());
            if (bool.booleanValue()) {
                str2 = lVar.c();
            } else {
                str2 = lVar.b();
            }
            ImageView imageView = fVar.f16053c;
            imageView.setContentDescription(str2 + lVar.a());
            return;
        }
        S0(T0().K);
        if (T0().K) {
            str = lVar.b();
        } else {
            str = lVar.c();
        }
        ImageView imageView2 = fVar.f16053c;
        imageView2.setContentDescription(str + lVar.a());
    }

    public final void z0(List<String> list) {
        OTConfiguration oTConfiguration = this.O;
        f1 f1Var = new f1();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
        f1Var.setArguments(bundle);
        f1Var.Y = Collections.unmodifiableList(list);
        f1Var.Z = Collections.unmodifiableList(list);
        f1Var.f15128g0 = oTConfiguration;
        this.T = f1Var;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = T0().I;
        f1 f1Var2 = null;
        if (oTPublishersHeadlessSDK != null) {
            f1 f1Var3 = this.T;
            if (f1Var3 == null) {
                f1Var3 = null;
            }
            f1Var3.T = oTPublishersHeadlessSDK;
        }
        f1 f1Var4 = this.T;
        if (f1Var4 != null) {
            f1Var2 = f1Var4;
        }
        f1Var2.X = new z0(this);
    }
}
