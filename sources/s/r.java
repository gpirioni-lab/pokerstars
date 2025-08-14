package s;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.o;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import e.x;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import m.f;
import m.h;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import r.c;
import t.d;
import x.e;

@Metadata(bv = {}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001(Be\u0012\u0006\u0010$\u001a\u00020#\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011\u0012\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00060\u001c\u0012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\u0004\b&\u0010'J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\bH\u0016J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\bH\u0016R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR&\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00060\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\"\u001a\u0004\u0018\u00010\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0013R\u0014\u0010$\u001a\u00020#8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKAdapter;", "Landroidx/recyclerview/widget/o;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKItem;", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKAdapter$SDKViewHolder;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "onAttachedToRecyclerView", "", "getItemCount", "holder", "position", "onBindViewHolder", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "", "alwaysActiveText", "Ljava/lang/String;", "alwaysActiveTextColor", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/LayoutInflater;", "Lkotlin/Function1;", "", "isAlwaysActiveGroup", "Lkotlin/jvm/functions/Function1;", "Lkotlin/Function2;", "onItemCheckedChange", "Lkotlin/jvm/functions/Function2;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "sdkLevelOptOut", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;", "sdkListData", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;", "<init>", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "SDKViewHolder", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0})
public final class r extends o<f, a> {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final h f14507f;

    /* renamed from: g  reason: collision with root package name */
    public final OTConfiguration f14508g;

    /* renamed from: h  reason: collision with root package name */
    public final String f14509h;

    /* renamed from: i  reason: collision with root package name */
    public final String f14510i;

    /* renamed from: j  reason: collision with root package name */
    public final String f14511j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public final Function2<String, Boolean, Unit> f14512k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public final Function1<String, Boolean> f14513l;

    /* renamed from: m  reason: collision with root package name */
    public LayoutInflater f14514m;

    @Metadata(bv = {}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010!\u001a\u00020 \u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000f\u0012\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u0019\u0012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00040\u0016¢\u0006\u0004\b#\u0010$J\u0018\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0004H\u0002R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00040\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R&\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0011R\u0014\u0010!\u001a\u00020 8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKAdapter$SDKViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKItem;", "item", "", "isLastItem", "", "bind", "configureDescription", "configureName", "configureOTLogoProperty", "configureSdkToggleVisibility", "configureToggles", "isOn", "setToggleColor", "", "alwaysActiveText", "Ljava/lang/String;", "alwaysActiveTextColor", "Lcom/onetrust/otpublishers/headless/databinding/OtSdkListItemBinding;", "binding", "Lcom/onetrust/otpublishers/headless/databinding/OtSdkListItemBinding;", "Lkotlin/Function1;", "isAlwaysActiveGroup", "Lkotlin/jvm/functions/Function1;", "Lkotlin/Function2;", "onItemCheckedChange", "Lkotlin/jvm/functions/Function2;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "sdkLevelOptOut", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;", "sdkListData", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;", "<init>", "(Lcom/onetrust/otpublishers/headless/databinding/OtSdkListItemBinding;Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0})
    public static final class a extends RecyclerView.f0 {
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public final e f14515d;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public final h f14516e;

        /* renamed from: f  reason: collision with root package name */
        public final OTConfiguration f14517f;

        /* renamed from: g  reason: collision with root package name */
        public final String f14518g;

        /* renamed from: h  reason: collision with root package name */
        public final String f14519h;

        /* renamed from: i  reason: collision with root package name */
        public final String f14520i;
        @NotNull

        /* renamed from: j  reason: collision with root package name */
        public final Function2<String, Boolean, Unit> f14521j;
        @NotNull

        /* renamed from: k  reason: collision with root package name */
        public final Function1<String, Boolean> f14522k;

        public a(@NotNull e eVar, @NotNull h hVar, OTConfiguration oTConfiguration, String str, String str2, String str3, @NotNull Function2<? super String, ? super Boolean, Unit> function2, @NotNull Function1<? super String, Boolean> function1) {
            super(eVar.a());
            this.f14515d = eVar;
            this.f14516e = hVar;
            this.f14517f = oTConfiguration;
            this.f14518g = str;
            this.f14519h = str2;
            this.f14520i = str3;
            this.f14521j = function2;
            this.f14522k = function1;
        }

        public static final void n(a aVar, f fVar, CompoundButton compoundButton, boolean z10) {
            String str;
            aVar.f14521j.invoke(fVar.f12169a, Boolean.valueOf(z10));
            SwitchCompat switchCompat = aVar.f14515d.f16048g;
            if (z10) {
                str = aVar.f14516e.f12184g;
            } else {
                str = aVar.f14516e.f12185h;
            }
            x.q(switchCompat, aVar.f14516e.f12186i, str);
        }

        public final void m(f fVar) {
            e eVar = this.f14515d;
            eVar.f16048g.setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) null);
            eVar.f16045d.setVisibility(8);
            eVar.f16048g.setContentDescription(this.f14516e.f12187j);
            eVar.f16048g.setOnCheckedChangeListener(new q(this, fVar));
        }
    }

    public r(@NotNull h hVar, OTConfiguration oTConfiguration, String str, String str2, String str3, @NotNull Function2<? super String, ? super Boolean, Unit> function2, @NotNull Function1<? super String, Boolean> function1) {
        super(new s());
        this.f14507f = hVar;
        this.f14508g = oTConfiguration;
        this.f14509h = str;
        this.f14510i = str2;
        this.f14511j = str3;
        this.f14512k = function2;
        this.f14513l = function1;
    }

    /* renamed from: E */
    public void onBindViewHolder(@NotNull a aVar, int i10) {
        boolean z10;
        int i11;
        int i12;
        boolean z11;
        boolean z12;
        int i13;
        boolean z13;
        String str;
        String str2;
        SwitchCompat switchCompat;
        a aVar2 = aVar;
        int i14 = i10;
        f fVar = (f) z.k0(getCurrentList(), i14);
        boolean z14 = true;
        if (i14 == getItemCount() - 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        e eVar = aVar2.f14515d;
        RelativeLayout relativeLayout = eVar.f16044c;
        if (!z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        relativeLayout.setVisibility(i11);
        TextView textView = eVar.f16050i;
        if (z10) {
            i12 = 0;
        } else {
            i12 = 8;
        }
        textView.setVisibility(i12);
        if (z10 || fVar == null) {
            TextView textView2 = aVar2.f14515d.f16050i;
            r.x xVar = aVar2.f14516e.f12193p;
            if (xVar == null || !xVar.f14135i) {
                textView2.setVisibility(8);
                return;
            }
            c cVar = xVar.f14138l;
            textView2.setTextColor(Color.parseColor(cVar.f14001c));
            d.h(textView2, cVar.f13999a.f14060b);
            d.d(textView2, cVar.f13999a, aVar2.f14517f);
            return;
        }
        TextView textView3 = aVar2.f14515d.f16047f;
        textView3.setText(fVar.f12170b);
        d.b(textView3, aVar2.f14516e.f12188k, (String) null, (OTConfiguration) null, false, 6);
        TextView textView4 = aVar2.f14515d.f16046e;
        String str3 = fVar.f12171c;
        if (str3 == null || str3.length() == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11 || !aVar2.f14516e.f12178a || Intrinsics.a("null", fVar.f12171c)) {
            z12 = false;
        } else {
            d.a(textView4, fVar.f12171c);
            z12 = true;
        }
        if (z12) {
            i13 = 0;
        } else {
            i13 = 8;
        }
        textView4.setVisibility(i13);
        d.b(textView4, aVar2.f14516e.f12189l, (String) null, (OTConfiguration) null, false, 6);
        aVar2.m(fVar);
        eVar.f16047f.setLabelFor(fd.d.switchButton);
        x.l(eVar.f16049h, aVar2.f14516e.f12183f);
        eVar.f16048g.setVisibility(0);
        if (Boolean.parseBoolean(aVar2.f14518g)) {
            e eVar2 = aVar2.f14515d;
            Context context = eVar2.f16042a.getContext();
            new JSONObject();
            h.f fVar2 = null;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
            Boolean bool = Boolean.FALSE;
            String str4 = "";
            if (x.v(sharedPreferences2.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                fVar2 = new h.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", str4));
                z13 = true;
            } else {
                z13 = false;
            }
            if (z13) {
                sharedPreferences = fVar2;
            }
            SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
            if (x.v(new h.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                new h.f(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", str4));
            }
            String str5 = fVar.f12169a;
            try {
                JSONObject jSONObject = new JSONObject(sharedPreferences.getString("OTT_INTERNAL_SDK_GROUP_MAP", str4));
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (jSONObject.get(next).toString().contains(str5)) {
                        str4 = next;
                    }
                }
            } catch (JSONException e10) {
                OTLogger.a(6, "SdkListHelper", "Error while fetching groupId by sdkId : " + e10.getMessage());
            }
            if (str4 != null) {
                if (!aVar2.f14522k.invoke(str4).booleanValue()) {
                    eVar2.f16043b.setVisibility(8);
                    int ordinal = fVar.f12172d.ordinal();
                    if (ordinal == 0) {
                        eVar2.f16048g.setChecked(true);
                        switchCompat = eVar2.f16048g;
                        h hVar = aVar2.f14516e;
                        str = hVar.f12186i;
                        str2 = hVar.f12184g;
                    } else if (ordinal == 1) {
                        eVar2.f16048g.setChecked(false);
                        switchCompat = eVar2.f16048g;
                        h hVar2 = aVar2.f14516e;
                        str = hVar2.f12186i;
                        str2 = hVar2.f12185h;
                    } else if (ordinal == 2) {
                        eVar2.f16048g.setVisibility(8);
                        return;
                    } else {
                        return;
                    }
                    x.q(switchCompat, str, str2);
                    return;
                }
                eVar2.f16048g.setVisibility(8);
                eVar2.f16043b.setVisibility(0);
                eVar2.f16043b.setText(aVar2.f14519h);
                String str6 = aVar2.f14520i;
                if (!(str6 == null || str6.length() == 0)) {
                    z14 = false;
                }
                if (!z14) {
                    eVar2.f16043b.setTextColor(Color.parseColor(aVar2.f14520i));
                    return;
                }
                return;
            }
            return;
        }
        eVar.f16048g.setVisibility(8);
        eVar.f16043b.setVisibility(8);
    }

    public int getItemCount() {
        return getCurrentList().size() + 1;
    }

    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.f14514m = LayoutInflater.from(recyclerView.getContext());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0067, code lost:
        r2 = fd.d.view3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public androidx.recyclerview.widget.RecyclerView.f0 onCreateViewHolder(android.view.ViewGroup r24, int r25) {
        /*
            r23 = this;
            r0 = r23
            s.r$a r10 = new s.r$a
            android.view.LayoutInflater r1 = r0.f14514m
            if (r1 != 0) goto L_0x0009
            r1 = 0
        L_0x0009:
            int r2 = fd.e.ot_sdk_list_item
            r3 = 0
            r4 = r24
            android.view.View r1 = r1.inflate(r2, r4, r3)
            int r2 = fd.d.alwaysActiveTextSdk
            android.view.View r3 = r1.findViewById(r2)
            r13 = r3
            android.widget.TextView r13 = (android.widget.TextView) r13
            if (r13 == 0) goto L_0x0096
            int r2 = fd.d.item_layout
            android.view.View r3 = r1.findViewById(r2)
            r14 = r3
            android.widget.RelativeLayout r14 = (android.widget.RelativeLayout) r14
            if (r14 == 0) goto L_0x0096
            int r2 = fd.d.legit_int_switchButton
            android.view.View r3 = r1.findViewById(r2)
            r15 = r3
            androidx.appcompat.widget.SwitchCompat r15 = (androidx.appcompat.widget.SwitchCompat) r15
            if (r15 == 0) goto L_0x0096
            int r2 = fd.d.sdk_description
            android.view.View r3 = r1.findViewById(r2)
            r16 = r3
            android.widget.TextView r16 = (android.widget.TextView) r16
            if (r16 == 0) goto L_0x0096
            r17 = r1
            android.widget.FrameLayout r17 = (android.widget.FrameLayout) r17
            int r2 = fd.d.sdk_name
            android.view.View r3 = r1.findViewById(r2)
            r18 = r3
            android.widget.TextView r18 = (android.widget.TextView) r18
            if (r18 == 0) goto L_0x0096
            int r2 = fd.d.show_more
            android.view.View r3 = r1.findViewById(r2)
            r19 = r3
            android.widget.ImageView r19 = (android.widget.ImageView) r19
            if (r19 == 0) goto L_0x0096
            int r2 = fd.d.switchButton
            android.view.View r3 = r1.findViewById(r2)
            r20 = r3
            androidx.appcompat.widget.SwitchCompat r20 = (androidx.appcompat.widget.SwitchCompat) r20
            if (r20 == 0) goto L_0x0096
            int r2 = fd.d.view3
            android.view.View r21 = r1.findViewById(r2)
            if (r21 == 0) goto L_0x0096
            int r2 = fd.d.view_powered_by_logo
            android.view.View r3 = r1.findViewById(r2)
            r22 = r3
            android.widget.TextView r22 = (android.widget.TextView) r22
            if (r22 == 0) goto L_0x0096
            x.e r2 = new x.e
            r11 = r2
            r12 = r17
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            m.h r3 = r0.f14507f
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r4 = r0.f14508g
            java.lang.String r5 = r0.f14509h
            java.lang.String r6 = r0.f14510i
            java.lang.String r7 = r0.f14511j
            kotlin.jvm.functions.Function2<java.lang.String, java.lang.Boolean, kotlin.Unit> r8 = r0.f14512k
            kotlin.jvm.functions.Function1<java.lang.String, java.lang.Boolean> r9 = r0.f14513l
            r1 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
        L_0x0096:
            android.content.res.Resources r1 = r1.getResources()
            java.lang.String r1 = r1.getResourceName(r2)
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r3 = "Missing required view with ID: "
            java.lang.String r1 = r3.concat(r1)
            r2.<init>(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: s.r.onCreateViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$f0");
    }
}
