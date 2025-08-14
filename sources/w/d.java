package w;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.b;
import androidx.lifecycle.d0;
import androidx.lifecycle.u0;
import androidx.lifecycle.x0;
import androidx.lifecycle.y0;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import e.x;
import h.e;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m.i;
import m.k;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010%\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001jB\u0017\u0012\u0006\u0010g\u001a\u00020f\u0012\u0006\u0010S\u001a\u00020R¢\u0006\u0004\bh\u0010iJ\u000f\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0002J\u0010\u0010\b\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\b\u0010\n\u001a\u00020\tH\u0002J\b\u0010\u000b\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\tH\u0002J\b\u0010\u000e\u001a\u0004\u0018\u00010\rJ\u0006\u0010\u000f\u001a\u00020\rJ\b\u0010\u0010\u001a\u0004\u0018\u00010\rJ\b\u0010\u0011\u001a\u0004\u0018\u00010\rJ\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0007J\u0006\u0010\u0016\u001a\u00020\u0014J\u0006\u0010\u0017\u001a\u00020\u0014J\u0006\u0010\u0018\u001a\u00020\u0014J\u0006\u0010\u0019\u001a\u00020\u0014J\u0006\u0010\u001a\u001a\u00020\u0014J\u000e\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\rJ\u0010\u0010\u001d\u001a\u00020\u00022\b\b\u0002\u0010\u001c\u001a\u00020\rJ\u001a\u0010 \u001a\u00020\u00022\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u001eJ\u000e\u0010\"\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\rJ\u0010\u0010$\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010\rJ\u0010\u0010%\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\rH\u0002J\u0006\u0010&\u001a\u00020\u0002J\u000e\u0010(\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\rJ\u000e\u0010+\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)J\u000e\u0010-\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u0014J\u0017\u0010.\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b.\u0010/J\u001e\u00103\u001a\u00020\u00022\u0006\u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020\r2\u0006\u00102\u001a\u00020\u0014J\u001e\u00104\u001a\u00020\u00022\u0006\u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020\r2\u0006\u00102\u001a\u00020\u0014J\u001c\u00105\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001e*\u0004\u0018\u00010\rH\u0002R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u0014068\u0002X\u0004¢\u0006\u0006\n\u0004\b7\u00108R \u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:09068\u0002X\u0004¢\u0006\u0006\n\u0004\b;\u00108R \u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:09068\u0002X\u0004¢\u0006\u0006\n\u0004\b<\u00108R \u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:09068\u0002X\u0004¢\u0006\u0006\n\u0004\b=\u00108R\u0018\u0010>\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010@\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010AR&\u0010B\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u001e068\u0002X\u0004¢\u0006\u0006\n\u0004\bB\u00108R&\u0010C\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u001e068\u0002X\u0004¢\u0006\u0006\n\u0004\bC\u00108R\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020D068\u0002X\u0004¢\u0006\u0006\n\u0004\bE\u00108R\"\u0010G\u001a\u0010\u0012\f\u0012\n F*\u0004\u0018\u00010\r0\r068\u0002X\u0004¢\u0006\u0006\n\u0004\bG\u00108R\u0017\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00140H8F¢\u0006\u0006\u001a\u0004\bI\u0010JR\u001d\u0010L\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:090H8F¢\u0006\u0006\u001a\u0004\b\n\u0010JR\u001d\u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:090H8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010JR\u001d\u0010O\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:090H8F¢\u0006\u0006\u001a\u0004\bN\u0010JR\u0013\u0010*\u001a\u0004\u0018\u00010)8F¢\u0006\u0006\u001a\u0004\bP\u0010QR\u0017\u0010S\u001a\u00020R8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0018\u0010X\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0011\u0010\\\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\bZ\u0010[R#\u0010^\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u001e0H8F¢\u0006\u0006\u001a\u0004\b]\u0010JR#\u0010`\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u001e0H8F¢\u0006\u0006\u001a\u0004\b_\u0010JR\u0016\u0010a\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0017\u0010d\u001a\b\u0012\u0004\u0012\u00020D0H8F¢\u0006\u0006\u001a\u0004\bc\u0010JR\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\r0H8F¢\u0006\u0006\u001a\u0004\be\u0010J¨\u0006k"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTVendorListViewModel;", "Landroidx/lifecycle/b;", "", "clearSelectAllButtonListener", "()Lkotlin/Unit;", "clearSelectedMapFilter", "Landroid/os/Bundle;", "arguments", "extractArgumentsData", "Lorg/json/JSONObject;", "getGeneralVendors", "getGoogleVendors", "getIABVendors", "", "getNotSelectedButtonTextColor", "getPCBackgroundColor", "getSelectedButtonTextColor", "getVendorsConfirmButtonBackgroundColor", "", "mode", "", "initializeData", "isGeneralVendorModeEnabled", "isGoogleVendorModeEnabled", "isIABVendorModeEnabled", "isSelectedFilterMapGVNotEmpty", "isSelectedFilterMapNotEmpty", "isVendorModeEnabled", "newSearchQuery", "onSearchQueryChanged", "", "selectedMap", "onSelectedMapChanged", "newMode", "onVendorModeChanged", "purposeMapString", "populateSelectedMap", "refreshGrantAll", "refreshVendors", "consent", "saveConsent", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "otPublishersHeadlessSDK", "setOTInstance", "isSelected", "updateAllVendorsConsentLocal", "updateSelectAllButtonStatus", "(Ljava/lang/String;)Lkotlin/Unit;", "vendorMode", "id", "isChecked", "updateVendorConsent", "updateVendorDataForAdapter", "convertStringToMap", "Landroidx/lifecycle/d0;", "_allConsentGranted", "Landroidx/lifecycle/d0;", "", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;", "_generalVendors", "_googleVendors", "_iabVendors", "_otPublishersHeadlessSDK", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "_searchQuery", "Ljava/lang/String;", "_selectedFilterMap", "_selectedFilterMapGV", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "_vendorListData", "kotlin.jvm.PlatformType", "_vendorMode", "Landroidx/lifecycle/LiveData;", "getAllConsentGranted", "()Landroidx/lifecycle/LiveData;", "allConsentGranted", "generalVendors", "googleVendors", "getIabVendors", "iabVendors", "getOtPublishersHeadlessSDK", "()Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "Lcom/onetrust/otpublishers/headless/Internal/Preferences/OTSharedPreferenceUtils;", "otSharedPreferenceUtils", "Lcom/onetrust/otpublishers/headless/Internal/Preferences/OTSharedPreferenceUtils;", "getOtSharedPreferenceUtils", "()Lcom/onetrust/otpublishers/headless/Internal/Preferences/OTSharedPreferenceUtils;", "Lcom/onetrust/otpublishers/headless/Public/uiutils/OTVendorUtils;", "otVendorUtils", "Lcom/onetrust/otpublishers/headless/Public/uiutils/OTVendorUtils;", "getSearchQuery", "()Ljava/lang/String;", "searchQuery", "getSelectedFilterMap", "selectedFilterMap", "getSelectedFilterMapGV", "selectedFilterMapGV", "themeMode", "I", "getVendorListData", "vendorListData", "getVendorMode", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;Lcom/onetrust/otpublishers/headless/Internal/Preferences/OTSharedPreferenceUtils;)V", "Factory", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0})
public final class d extends b {
    @NotNull
    public final e C;
    public int I;
    @NotNull
    public String K = "";
    public OTPublishersHeadlessSDK L;
    public OTVendorUtils O;
    @NotNull
    public final d0<k> P = new d0<>();
    @NotNull
    public final d0<String> Q = new d0<>(OTVendorListMode.IAB);
    @NotNull
    public final d0<Boolean> R = new d0<>();
    @NotNull
    public final d0<Map<String, String>> S = new d0<>(new LinkedHashMap());
    @NotNull
    public final d0<Map<String, String>> T = new d0<>(new LinkedHashMap());
    @NotNull
    public final d0<List<i>> X = new d0<>();
    @NotNull
    public final d0<List<i>> Y = new d0<>();
    @NotNull
    public final d0<List<i>> Z = new d0<>();

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTVendorListViewModel$Factory;", "Landroidx/lifecycle/x0$b;", "Landroidx/lifecycle/u0;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/u0;", "Landroid/app/Application;", "application", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0})
    public static final class a implements x0.b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final Application f15935a;

        public a(@NotNull Application application) {
            this.f15935a = application;
        }

        @NotNull
        public <T extends u0> T create(@NotNull Class<T> cls) {
            return new d(this.f15935a, new e((Context) this.f15935a));
        }

        public /* synthetic */ u0 create(Class cls, o2.a aVar) {
            return y0.b(this, cls, aVar);
        }
    }

    public d(@NotNull Application application, @NotNull e eVar) {
        super(application);
        this.C = eVar;
    }

    public static final void F(d dVar, String str, boolean z10) {
        if (Intrinsics.a(x.d(dVar.Q), str)) {
            dVar.R.setValue(Boolean.valueOf(z10));
        }
    }

    @NotNull
    public final String C() {
        boolean z10;
        String str = ((k) x.d(this.P)).f12203a;
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!(true ^ z10)) {
            str = null;
        }
        if (str != null) {
            return str;
        }
        if (this.I == 11) {
            return "#2F2F2F";
        }
        return "#FFFFFF";
    }

    public final Map<String, String> D(String str) {
        if ((str == null || str.length() == 0) || Intrinsics.a(str, "{}")) {
            return null;
        }
        String[] strArr = (String[]) s.O0(str.substring(1, str.length() - 1), new String[]{","}, false, 0, 6, (Object) null).toArray(new String[0]);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String O0 : strArr) {
            String[] strArr2 = (String[]) s.O0(O0, new String[]{"="}, false, 0, 6, (Object) null).toArray(new String[0]);
            String str2 = strArr2[0];
            int length = str2.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = Intrinsics.b(str2.charAt(!z10 ? i10 : length), 32) <= 0;
                if (!z10) {
                    if (!z11) {
                        z10 = true;
                    } else {
                        i10++;
                    }
                } else if (!z11) {
                    break;
                } else {
                    length--;
                }
            }
            String obj = str2.subSequence(i10, length + 1).toString();
            String str3 = strArr2[1];
            int length2 = str3.length() - 1;
            int i11 = 0;
            boolean z12 = false;
            while (i11 <= length2) {
                boolean z13 = Intrinsics.b(str3.charAt(!z12 ? i11 : length2), 32) <= 0;
                if (!z12) {
                    if (!z13) {
                        z12 = true;
                    } else {
                        i11++;
                    }
                } else if (!z13) {
                    break;
                } else {
                    length2--;
                }
            }
            linkedHashMap.put(obj, str3.subSequence(i11, length2 + 1).toString());
        }
        return linkedHashMap;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: m.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: m.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: m.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v0, resolved type: m.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: m.i} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:41:? A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void E(@org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull java.lang.String r7, boolean r8) {
        /*
            r5 = this;
            int r0 = r6.hashCode()
            r1 = 0
            r2 = -1240244679(0xffffffffb6135e39, float:-2.1959552E-6)
            if (r0 == r2) goto L_0x002d
            r2 = -80148248(0xfffffffffb3908e8, float:-9.6075556E35)
            if (r0 == r2) goto L_0x0021
            r2 = 104010(0x1964a, float:1.45749E-40)
            if (r0 == r2) goto L_0x0015
            goto L_0x0035
        L_0x0015:
            java.lang.String r0 = "iab"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x001e
            goto L_0x0035
        L_0x001e:
            androidx.lifecycle.d0<java.util.List<m.i>> r6 = r5.X
            goto L_0x0039
        L_0x0021:
            java.lang.String r0 = "general"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x002a
            goto L_0x0035
        L_0x002a:
            androidx.lifecycle.d0<java.util.List<m.i>> r6 = r5.Z
            goto L_0x0039
        L_0x002d:
            java.lang.String r0 = "google"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x0037
        L_0x0035:
            r6 = r1
            goto L_0x0039
        L_0x0037:
            androidx.lifecycle.d0<java.util.List<m.i>> r6 = r5.Y
        L_0x0039:
            if (r6 == 0) goto L_0x0080
            java.lang.Object r0 = r6.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L_0x0048
            java.util.List r0 = kotlin.collections.z.V0(r0)
            goto L_0x0049
        L_0x0048:
            r0 = r1
        L_0x0049:
            if (r0 == 0) goto L_0x0067
            java.util.Iterator r2 = r0.iterator()
        L_0x004f:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0065
            java.lang.Object r3 = r2.next()
            r4 = r3
            m.i r4 = (m.i) r4
            java.lang.String r4 = r4.f12194a
            boolean r4 = kotlin.jvm.internal.Intrinsics.a(r4, r7)
            if (r4 == 0) goto L_0x004f
            r1 = r3
        L_0x0065:
            m.i r1 = (m.i) r1
        L_0x0067:
            if (r1 != 0) goto L_0x006a
            goto L_0x0076
        L_0x006a:
            r7 = 1
            if (r8 != r7) goto L_0x0070
            m.j r7 = m.j.Grant
            goto L_0x0074
        L_0x0070:
            if (r8 != 0) goto L_0x007a
            m.j r7 = m.j.Deny
        L_0x0074:
            r1.f12196c = r7
        L_0x0076:
            r6.setValue(r0)
            goto L_0x0080
        L_0x007a:
            sk.r r6 = new sk.r
            r6.<init>()
            throw r6
        L_0x0080:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: w.d.E(java.lang.String, java.lang.String, boolean):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:102:0x02f7  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x028e  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x02bb  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x02c2  */
    @androidx.annotation.RequiresApi
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean G(int r38) {
        /*
            r37 = this;
            r1 = r37
            java.lang.String r0 = "PCenterBackText"
            r2 = r38
            r1.I = r2
            v.f r2 = new v.f
            r2.<init>()
            v.c r3 = new v.c
            r3.<init>()
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r4 = r1.L
            java.lang.String r5 = "PcButtonColor"
            r6 = 6
            java.lang.String r7 = "PCenterVendorsListText"
            java.lang.String r8 = "PcTextColor"
            r9 = 0
            if (r4 == 0) goto L_0x0173
            android.app.Application r10 = r37.B()
            int r11 = r1.I
            r2.f15686q = r10     // Catch:{ JSONException -> 0x014b }
            org.json.JSONObject r10 = r4.getPreferenceCenterData()     // Catch:{ JSONException -> 0x014b }
            r2.f15670a = r10     // Catch:{ JSONException -> 0x014b }
            if (r10 != 0) goto L_0x0030
            goto L_0x0166
        L_0x0030:
            r.b0 r10 = new r.b0     // Catch:{ JSONException -> 0x014b }
            android.content.Context r12 = r2.f15686q     // Catch:{ JSONException -> 0x014b }
            r10.<init>(r12)     // Catch:{ JSONException -> 0x014b }
            r.d0 r10 = r10.g(r11)     // Catch:{ JSONException -> 0x014b }
            r2.f15671b = r10     // Catch:{ JSONException -> 0x014b }
            if (r10 == 0) goto L_0x0043
            r.y r10 = r10.f14034r     // Catch:{ JSONException -> 0x014b }
            r2.f15672c = r10     // Catch:{ JSONException -> 0x014b }
        L_0x0043:
            r2.f()     // Catch:{ JSONException -> 0x014b }
            r.y r10 = r2.f15672c     // Catch:{ JSONException -> 0x014b }
            r.c r10 = r10.f14153a     // Catch:{ JSONException -> 0x014b }
            org.json.JSONObject r12 = r2.f15670a     // Catch:{ JSONException -> 0x014b }
            java.lang.String r13 = r10.f14001c     // Catch:{ JSONException -> 0x014b }
            java.lang.String r12 = v.f.b(r12, r13, r8)     // Catch:{ JSONException -> 0x014b }
            r10.f14001c = r12     // Catch:{ JSONException -> 0x014b }
            java.lang.String r12 = r10.f14003e     // Catch:{ JSONException -> 0x014b }
            org.json.JSONObject r13 = r2.f15670a     // Catch:{ JSONException -> 0x014b }
            java.lang.String r12 = v.f.a(r7, r12, r13)     // Catch:{ JSONException -> 0x014b }
            r10.f14003e = r12     // Catch:{ JSONException -> 0x014b }
            r.y r12 = r2.f15672c     // Catch:{ JSONException -> 0x014b }
            r12.f14153a = r10     // Catch:{ JSONException -> 0x014b }
            org.json.JSONObject r10 = r2.f15670a     // Catch:{ JSONException -> 0x014b }
            r.d0 r12 = r2.f15671b     // Catch:{ JSONException -> 0x014b }
            r.c r12 = r12.f14027k     // Catch:{ JSONException -> 0x014b }
            r.c r10 = r2.d(r10, r12, r7, r9)     // Catch:{ JSONException -> 0x014b }
            r2.f15673d = r10     // Catch:{ JSONException -> 0x014b }
            org.json.JSONObject r10 = r2.f15670a     // Catch:{ JSONException -> 0x014b }
            r.d0 r12 = r2.f15671b     // Catch:{ JSONException -> 0x014b }
            r.c r12 = r12.f14028l     // Catch:{ JSONException -> 0x014b }
            java.lang.String r13 = "PCenterAllowAllConsentText"
            r.c r10 = r2.d(r10, r12, r13, r9)     // Catch:{ JSONException -> 0x014b }
            r2.f15674e = r10     // Catch:{ JSONException -> 0x014b }
            r.d0 r10 = r2.f15671b     // Catch:{ JSONException -> 0x014b }
            r.a r12 = r10.f14030n     // Catch:{ JSONException -> 0x014b }
            java.lang.String r10 = r10.f14017a     // Catch:{ JSONException -> 0x014b }
            r.a r10 = r2.c(r12, r10)     // Catch:{ JSONException -> 0x014b }
            r2.f15675f = r10     // Catch:{ JSONException -> 0x014b }
            r.d0 r10 = r2.f15671b     // Catch:{ JSONException -> 0x014b }
            r.f r10 = r10.f14031o     // Catch:{ JSONException -> 0x014b }
            java.lang.String r12 = "PreferenceCenterConfirmText"
            r.f r10 = r2.e(r10, r12)     // Catch:{ JSONException -> 0x014b }
            r2.f15676g = r10     // Catch:{ JSONException -> 0x014b }
            r.d0 r10 = r2.f15671b     // Catch:{ JSONException -> 0x014b }
            java.lang.String r10 = r10.f14017a     // Catch:{ JSONException -> 0x014b }
            boolean r10 = b.c.o(r10)     // Catch:{ JSONException -> 0x014b }
            if (r10 != 0) goto L_0x00c4
            r.d0 r10 = r2.f15671b     // Catch:{ JSONException -> 0x014b }
            java.lang.String r10 = r10.f14017a     // Catch:{ JSONException -> 0x014b }
            org.json.JSONObject r12 = r2.f15670a     // Catch:{ JSONException -> 0x014b }
            java.lang.String r13 = "PcBackgroundColor"
            java.lang.String r12 = r12.optString(r13)     // Catch:{ JSONException -> 0x014b }
            boolean r13 = b.c.o(r10)     // Catch:{ JSONException -> 0x014b }
            if (r13 != 0) goto L_0x00b1
            goto L_0x00c2
        L_0x00b1:
            boolean r10 = b.c.o(r12)     // Catch:{ JSONException -> 0x014b }
            if (r10 != 0) goto L_0x00b9
            r10 = r12
            goto L_0x00c2
        L_0x00b9:
            r10 = 11
            if (r11 != r10) goto L_0x00c0
            java.lang.String r10 = "#2F2F2F"
            goto L_0x00c2
        L_0x00c0:
            java.lang.String r10 = "#FFFFFF"
        L_0x00c2:
            r2.f15677h = r10     // Catch:{ JSONException -> 0x014b }
        L_0x00c4:
            r.d0 r10 = r2.f15671b     // Catch:{ JSONException -> 0x014b }
            java.lang.String r10 = r10.f14025i     // Catch:{ JSONException -> 0x014b }
            boolean r10 = b.c.o(r10)     // Catch:{ JSONException -> 0x014b }
            if (r10 != 0) goto L_0x00d3
            r.d0 r10 = r2.f15671b     // Catch:{ JSONException -> 0x014b }
            java.lang.String r10 = r10.f14025i     // Catch:{ JSONException -> 0x014b }
            goto L_0x00d9
        L_0x00d3:
            org.json.JSONObject r10 = r2.f15670a     // Catch:{ JSONException -> 0x014b }
            java.lang.String r10 = r10.optString(r8)     // Catch:{ JSONException -> 0x014b }
        L_0x00d9:
            r2.f15683n = r10     // Catch:{ JSONException -> 0x014b }
            r.d0 r10 = r2.f15671b     // Catch:{ JSONException -> 0x014b }
            java.lang.String r10 = r10.f14018b     // Catch:{ JSONException -> 0x014b }
            if (r10 == 0) goto L_0x00e8
            boolean r11 = b.c.o(r10)     // Catch:{ JSONException -> 0x014b }
            if (r11 != 0) goto L_0x00e8
            goto L_0x00ea
        L_0x00e8:
            java.lang.String r10 = "#E8E8E8"
        L_0x00ea:
            r2.f15684o = r10     // Catch:{ JSONException -> 0x014b }
            r.d0 r10 = r2.f15671b     // Catch:{ JSONException -> 0x014b }
            java.lang.String r10 = r10.f14033q     // Catch:{ JSONException -> 0x014b }
            boolean r10 = b.c.o(r10)     // Catch:{ JSONException -> 0x014b }
            if (r10 != 0) goto L_0x00fb
            r.d0 r10 = r2.f15671b     // Catch:{ JSONException -> 0x014b }
            java.lang.String r10 = r10.f14033q     // Catch:{ JSONException -> 0x014b }
            goto L_0x0101
        L_0x00fb:
            org.json.JSONObject r10 = r2.f15670a     // Catch:{ JSONException -> 0x014b }
            java.lang.String r10 = r10.optString(r8)     // Catch:{ JSONException -> 0x014b }
        L_0x0101:
            r2.f15685p = r10     // Catch:{ JSONException -> 0x014b }
            org.json.JSONObject r10 = r2.f15670a     // Catch:{ JSONException -> 0x014b }
            boolean r10 = r10.has(r0)     // Catch:{ JSONException -> 0x014b }
            if (r10 == 0) goto L_0x0117
            r.d0 r10 = r2.f15671b     // Catch:{ JSONException -> 0x014b }
            r.n r10 = r10.f14035s     // Catch:{ JSONException -> 0x014b }
            org.json.JSONObject r11 = r2.f15670a     // Catch:{ JSONException -> 0x014b }
            java.lang.String r0 = r11.optString(r0)     // Catch:{ JSONException -> 0x014b }
            r10.f14063a = r0     // Catch:{ JSONException -> 0x014b }
        L_0x0117:
            r.d0 r0 = r2.f15671b     // Catch:{ JSONException -> 0x014b }
            java.lang.String r10 = r0.f14021e     // Catch:{ JSONException -> 0x014b }
            r2.f15680k = r10     // Catch:{ JSONException -> 0x014b }
            java.lang.String r10 = r0.f14019c     // Catch:{ JSONException -> 0x014b }
            r2.f15678i = r10     // Catch:{ JSONException -> 0x014b }
            java.lang.String r10 = r0.f14020d     // Catch:{ JSONException -> 0x014b }
            r2.f15679j = r10     // Catch:{ JSONException -> 0x014b }
            java.lang.String r0 = r0.f14022f     // Catch:{ JSONException -> 0x014b }
            boolean r0 = b.c.o(r0)     // Catch:{ JSONException -> 0x014b }
            if (r0 != 0) goto L_0x0132
            r.d0 r0 = r2.f15671b     // Catch:{ JSONException -> 0x014b }
            java.lang.String r0 = r0.f14022f     // Catch:{ JSONException -> 0x014b }
            goto L_0x0138
        L_0x0132:
            org.json.JSONObject r0 = r2.f15670a     // Catch:{ JSONException -> 0x014b }
            java.lang.String r0 = r0.getString(r5)     // Catch:{ JSONException -> 0x014b }
        L_0x0138:
            r2.f15681l = r0     // Catch:{ JSONException -> 0x014b }
            r.d0 r0 = r2.f15671b     // Catch:{ JSONException -> 0x014b }
            java.lang.String r0 = r0.f14023g     // Catch:{ JSONException -> 0x014b }
            r2.f15682m = r0     // Catch:{ JSONException -> 0x014b }
            org.json.JSONObject r0 = r2.f15670a     // Catch:{ JSONException -> 0x014b }
            java.lang.String r10 = "BConsentText"
            java.lang.String r0 = r0.optString(r10)     // Catch:{ JSONException -> 0x014b }
            r2.f15687r = r0     // Catch:{ JSONException -> 0x014b }
            goto L_0x0166
        L_0x014b:
            r0 = move-exception
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "Error in ui property object, error message = "
            r10.append(r11)
            java.lang.String r0 = r0.getMessage()
            r10.append(r0)
            java.lang.String r0 = r10.toString()
            java.lang.String r10 = "VLDataConfig"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r6, r10, r0)
        L_0x0166:
            android.app.Application r0 = r37.B()
            int r10 = r1.I
            boolean r0 = r3.m(r4, r0, r10)
            if (r0 != 0) goto L_0x0173
            return r9
        L_0x0173:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r4 = "themeMode = "
            r0.append(r4)
            int r4 = r1.I
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            r4 = 3
            java.lang.String r10 = "VendorsList"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r10, r0)
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r0 = r1.L
            if (r0 == 0) goto L_0x0196
            org.json.JSONObject r0 = r0.getPreferenceCenterData()
            r10 = r0
            goto L_0x0197
        L_0x0196:
            r10 = 0
        L_0x0197:
            h.e r0 = r1.C
            androidx.lifecycle.d0<m.k> r11 = r1.P
            java.lang.String r13 = r2.f15677h
            r.d0 r14 = r2.f15671b
            java.lang.String r15 = r2.f15681l
            java.lang.String r12 = r2.f15682m
            java.lang.String r4 = r2.f15684o
            java.lang.String r6 = r2.f15680k
            java.lang.String r9 = r2.f15678i
            java.lang.String r1 = r2.f15679j
            r36 = r11
            r.f r11 = r2.f15676g
            r18 = r12
            if (r10 == 0) goto L_0x01bc
            java.lang.String r12 = "PcButtonTextColor"
            java.lang.String r12 = e.x.B(r10, r12)
            r22 = r12
            goto L_0x01be
        L_0x01bc:
            r22 = 0
        L_0x01be:
            r.c r12 = r2.f15673d
            if (r10 == 0) goto L_0x01c9
            java.lang.String r8 = e.x.B(r10, r8)
            r24 = r8
            goto L_0x01cb
        L_0x01c9:
            r24 = 0
        L_0x01cb:
            h.b r0 = r0.f11543b
            boolean r25 = r0.d()
            r.a r8 = r2.f15675f
            r19 = r12
            java.lang.String r12 = ""
            if (r10 == 0) goto L_0x01f6
            java.lang.String r0 = "PCIABVendorsText"
            boolean r20 = r10.has(r0)
            if (r20 == 0) goto L_0x01e8
            java.lang.String r0 = r10.getString(r0)
        L_0x01e5:
            r27 = r0
            goto L_0x01f8
        L_0x01e8:
            boolean r0 = r10.has(r7)
            if (r0 == 0) goto L_0x01f3
            java.lang.String r0 = r10.getString(r7)
            goto L_0x01e5
        L_0x01f3:
            r27 = r12
            goto L_0x01f8
        L_0x01f6:
            r27 = 0
        L_0x01f8:
            android.content.Context r0 = r2.f15686q
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r26 = r8
            java.lang.String r8 = "com.onetrust.otpublishers.headless.preference"
            r7.append(r8)
            r21 = r11
            java.lang.String r11 = "OTT_DEFAULT_USER"
            r7.append(r11)
            java.lang.String r7 = r7.toString()
            r20 = r1
            r1 = 0
            android.content.SharedPreferences r7 = r0.getSharedPreferences(r7, r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r8)
            r1.append(r11)
            java.lang.String r1 = r1.toString()
            r8 = 0
            android.content.SharedPreferences r1 = r0.getSharedPreferences(r1, r8)
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            java.lang.String r11 = r11.toString()
            r23 = r9
            java.lang.String r9 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r1 = r1.getString(r9, r11)
            boolean r1 = e.x.v(r1, r8)
            r9 = 1
            if (r1 == 0) goto L_0x024e
            java.lang.String r1 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r1 = r7.getString(r1, r12)
            h.f r8 = new h.f
            r8.<init>(r0, r7, r1)
            r0 = 1
            goto L_0x0250
        L_0x024e:
            r0 = 0
            r8 = 0
        L_0x0250:
            if (r0 == 0) goto L_0x0253
            r7 = r8
        L_0x0253:
            java.lang.String r0 = "OT_MOBILE_DATA"
            java.lang.String r0 = r7.getString(r0, r12)     // Catch:{ JSONException -> 0x0265 }
            boolean r1 = b.c.o(r0)     // Catch:{ JSONException -> 0x0265 }
            if (r1 != 0) goto L_0x0281
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0265 }
            r1.<init>(r0)     // Catch:{ JSONException -> 0x0265 }
            goto L_0x0286
        L_0x0265:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r7 = "error while getting mobile data json, err: "
            r1.append(r7)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "OneTrust"
            r7 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r1, r0)
        L_0x0281:
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
        L_0x0286:
            java.lang.String r0 = "preferenceCenterData"
            boolean r7 = r1.has(r0)
            if (r7 == 0) goto L_0x02b3
            org.json.JSONObject r0 = r1.getJSONObject(r0)
            java.lang.String r1 = "googleVendors"
            boolean r7 = r0.has(r1)
            if (r7 == 0) goto L_0x02b3
            org.json.JSONObject r0 = r0.getJSONObject(r1)
            java.lang.String r1 = "general"
            boolean r7 = r0.has(r1)
            if (r7 == 0) goto L_0x02b3
            org.json.JSONObject r0 = r0.getJSONObject(r1)
            java.lang.String r1 = "text"
            java.lang.String r0 = r0.getString(r1)
            r28 = r0
            goto L_0x02b5
        L_0x02b3:
            r28 = r12
        L_0x02b5:
            java.lang.String r0 = r2.f15687r
            java.lang.String r1 = r2.f15685p
            if (r10 == 0) goto L_0x02c2
            java.lang.String r5 = e.x.B(r10, r5)
            r31 = r5
            goto L_0x02c4
        L_0x02c2:
            r31 = 0
        L_0x02c4:
            r.y r5 = r2.f15672c
            r32 = r5
            r.c r5 = r2.f15674e
            r33 = r5
            r.x r3 = r3.f15646u
            r34 = r3
            java.lang.String r2 = r2.f15683n
            r35 = r2
            m.k r2 = new m.k
            r3 = r18
            r5 = r19
            r12 = r2
            r16 = r3
            r17 = r4
            r18 = r6
            r19 = r23
            r23 = r5
            r29 = r0
            r30 = r1
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35)
            r1 = r36
            r1.setValue(r2)
            r1 = r37
            com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils r0 = r1.O
            if (r0 == 0) goto L_0x02ff
            w.c r2 = new w.c
            r2.<init>(r1)
            r0.setSelectAllButtonListener(r2)
        L_0x02ff:
            r37.f()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: w.d.G(int):boolean");
    }

    public final boolean H() {
        return r.B(OTVendorListMode.GENERAL, (String) x.d(this.Q), true);
    }

    public final boolean I() {
        return r.B(OTVendorListMode.IAB, (String) x.d(this.Q), true);
    }

    public final boolean J() {
        return !((Map) x.d(this.S)).isEmpty();
    }

    public final void a(@NotNull Map<String, String> map) {
        (I() ? this.S : this.T).setValue(map);
        f();
    }

    public final void b(@NotNull String str) {
        this.K = str;
        f();
    }

    public final void c(@NotNull String str) {
        this.Q.setValue(str);
    }

    public final boolean c() {
        return r.B(OTVendorListMode.GOOGLE, (String) x.d(this.Q), true);
    }

    /* JADX WARNING: Removed duplicated region for block: B:111:0x01ac  */
    /* JADX WARNING: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00fd  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f() {
        /*
            r9 = this;
            androidx.lifecycle.d0<java.lang.String> r0 = r9.Q
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "google"
            java.lang.String r2 = "general"
            r3 = 0
            r4 = 0
            r5 = 1
            if (r0 == 0) goto L_0x00ee
            int r6 = r0.hashCode()
            r7 = -1240244679(0xffffffffb6135e39, float:-2.1959552E-6)
            if (r6 == r7) goto L_0x00c4
            r7 = -80148248(0xfffffffffb3908e8, float:-9.6075556E35)
            if (r6 == r7) goto L_0x0073
            r7 = 104010(0x1964a, float:1.45749E-40)
            if (r6 == r7) goto L_0x0026
            goto L_0x00ee
        L_0x0026:
            java.lang.String r6 = "iab"
            boolean r0 = r0.equals(r6)
            if (r0 == 0) goto L_0x00ee
            boolean r0 = r9.J()
            if (r0 == 0) goto L_0x004f
            com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils r0 = r9.O
            if (r0 == 0) goto L_0x0058
            androidx.lifecycle.d0<java.util.Map<java.lang.String, java.lang.String>> r7 = r9.S
            java.lang.Object r7 = e.x.d(r7)
            java.util.Map r7 = (java.util.Map) r7
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r8 = r9.L
            if (r8 == 0) goto L_0x0049
            org.json.JSONObject r6 = r8.getVendorListUI(r6)
            goto L_0x004a
        L_0x0049:
            r6 = r3
        L_0x004a:
            org.json.JSONObject r0 = r0.getVendorsByPurpose(r7, r6)
            goto L_0x0059
        L_0x004f:
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r0 = r9.L
            if (r0 == 0) goto L_0x0058
            org.json.JSONObject r0 = r0.getVendorListUI(r6)
            goto L_0x0059
        L_0x0058:
            r0 = r3
        L_0x0059:
            if (r0 == 0) goto L_0x0063
            java.lang.String r6 = r9.K
            org.json.JSONObject r0 = e.x.k(r0, r6, r0, r4)
            if (r0 != 0) goto L_0x0068
        L_0x0063:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
        L_0x0068:
            androidx.lifecycle.d0<java.util.List<m.i>> r6 = r9.X
            java.util.List r7 = e.x.i(r0, r4)
            r6.setValue(r7)
            goto L_0x00f3
        L_0x0073:
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x007b
            goto L_0x00ee
        L_0x007b:
            androidx.lifecycle.d0<java.util.Map<java.lang.String, java.lang.String>> r0 = r9.T
            java.lang.Object r0 = e.x.d(r0)
            java.util.Map r0 = (java.util.Map) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ r5
            if (r0 == 0) goto L_0x00a1
            androidx.lifecycle.d0<java.util.Map<java.lang.String, java.lang.String>> r0 = r9.T
            java.lang.Object r0 = e.x.d(r0)
            java.util.Map r0 = (java.util.Map) r0
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r6 = r9.L
            if (r6 == 0) goto L_0x009b
            org.json.JSONObject r6 = r6.getVendorListUI(r2)
            goto L_0x009c
        L_0x009b:
            r6 = r3
        L_0x009c:
            org.json.JSONObject r0 = h.b.b(r0, r6)
            goto L_0x00ab
        L_0x00a1:
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r0 = r9.L
            if (r0 == 0) goto L_0x00aa
            org.json.JSONObject r0 = r0.getVendorListUI(r2)
            goto L_0x00ab
        L_0x00aa:
            r0 = r3
        L_0x00ab:
            if (r0 == 0) goto L_0x00b5
            java.lang.String r6 = r9.K
            org.json.JSONObject r0 = e.x.k(r0, r6, r0, r5)
            if (r0 != 0) goto L_0x00ba
        L_0x00b5:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
        L_0x00ba:
            androidx.lifecycle.d0<java.util.List<m.i>> r6 = r9.Z
            java.util.List r7 = e.x.i(r0, r5)
            r6.setValue(r7)
            goto L_0x00f3
        L_0x00c4:
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x00cb
            goto L_0x00ee
        L_0x00cb:
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r0 = r9.L
            if (r0 == 0) goto L_0x00d4
            org.json.JSONObject r0 = r0.getVendorListUI(r1)
            goto L_0x00d5
        L_0x00d4:
            r0 = r3
        L_0x00d5:
            if (r0 == 0) goto L_0x00df
            java.lang.String r6 = r9.K
            org.json.JSONObject r0 = e.x.k(r0, r6, r0, r4)
            if (r0 != 0) goto L_0x00e4
        L_0x00df:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
        L_0x00e4:
            androidx.lifecycle.d0<java.util.List<m.i>> r6 = r9.Y
            java.util.List r7 = e.x.i(r0, r4)
            r6.setValue(r7)
            goto L_0x00f3
        L_0x00ee:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
        L_0x00f3:
            androidx.lifecycle.d0<java.lang.String> r6 = r9.Q
            java.lang.Object r6 = r6.getValue()
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto L_0x01b8
            com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils r7 = r9.O
            if (r7 == 0) goto L_0x0104
            r7.setFilteredList(r6, r0, r5)
        L_0x0104:
            androidx.lifecycle.d0<java.lang.Boolean> r0 = r9.R
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r6, r1)
            if (r1 == 0) goto L_0x013f
            androidx.lifecycle.d0<java.util.List<m.i>> r1 = r9.Y
            java.lang.Object r1 = r1.getValue()
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L_0x01a9
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L_0x011d
            goto L_0x0139
        L_0x011d:
            java.util.Iterator r1 = r1.iterator()
        L_0x0121:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0139
            java.lang.Object r2 = r1.next()
            m.i r2 = (m.i) r2
            m.j r2 = r2.f12196c
            m.j r6 = m.j.Deny
            if (r2 != r6) goto L_0x0135
            r2 = 1
            goto L_0x0136
        L_0x0135:
            r2 = 0
        L_0x0136:
            if (r2 == 0) goto L_0x0121
            r4 = 1
        L_0x0139:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r4)
            goto L_0x01aa
        L_0x013f:
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r6, r2)
            if (r1 == 0) goto L_0x0177
            androidx.lifecycle.d0<java.util.List<m.i>> r1 = r9.Z
            java.lang.Object r1 = r1.getValue()
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L_0x01a9
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L_0x0156
            goto L_0x0172
        L_0x0156:
            java.util.Iterator r1 = r1.iterator()
        L_0x015a:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0172
            java.lang.Object r2 = r1.next()
            m.i r2 = (m.i) r2
            m.j r2 = r2.f12196c
            m.j r6 = m.j.Deny
            if (r2 != r6) goto L_0x016e
            r2 = 1
            goto L_0x016f
        L_0x016e:
            r2 = 0
        L_0x016f:
            if (r2 == 0) goto L_0x015a
            r4 = 1
        L_0x0172:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r4)
            goto L_0x01aa
        L_0x0177:
            androidx.lifecycle.d0<java.util.List<m.i>> r1 = r9.X
            java.lang.Object r1 = r1.getValue()
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L_0x01a9
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L_0x0188
            goto L_0x01a4
        L_0x0188:
            java.util.Iterator r1 = r1.iterator()
        L_0x018c:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x01a4
            java.lang.Object r2 = r1.next()
            m.i r2 = (m.i) r2
            m.j r2 = r2.f12196c
            m.j r6 = m.j.Deny
            if (r2 != r6) goto L_0x01a0
            r2 = 1
            goto L_0x01a1
        L_0x01a0:
            r2 = 0
        L_0x01a1:
            if (r2 == 0) goto L_0x018c
            r4 = 1
        L_0x01a4:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r4)
            goto L_0x01aa
        L_0x01a9:
            r1 = r3
        L_0x01aa:
            if (r1 == 0) goto L_0x01b5
            boolean r1 = r1.booleanValue()
            r1 = r1 ^ r5
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r1)
        L_0x01b5:
            r0.setValue(r3)
        L_0x01b8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: w.d.f():void");
    }
}
