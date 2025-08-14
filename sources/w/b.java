package w;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.d0;
import androidx.lifecycle.u0;
import androidx.lifecycle.x0;
import androidx.lifecycle.y0;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import e.d;
import e.l;
import e.x;
import e.z;
import h.e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.p;
import m.f;
import m.g;
import m.h;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(bv = {}, d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002rsB\u0017\u0012\u0006\u0010o\u001a\u00020n\u0012\u0006\u0010W\u001a\u00020V¢\u0006\u0004\bp\u0010qJ\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rJ\n\u0010\u0011\u001a\u0004\u0018\u00010\rH\u0002J\u0006\u0010\u0012\u001a\u00020\u0002J(\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002J\u0010\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u000fH\u0007J\u0006\u0010\u001c\u001a\u00020\u0017J\u0012\u0010\u001d\u001a\u00020\u00172\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\rJ\u0010\u0010\u001f\u001a\u00020\u00022\b\b\u0002\u0010\u001e\u001a\u00020\rJ\u0014\u0010\"\u001a\u00020\u00022\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0 J\b\u0010#\u001a\u00020\u0002H\u0002J\u0018\u0010$\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\u000e\u0010'\u001a\u00020\u00022\u0006\u0010&\u001a\u00020%J\u0012\u0010)\u001a\u00020\u00022\b\u0010(\u001a\u0004\u0018\u00010\rH\u0002J\u000e\u0010+\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u0017J\u0006\u0010,\u001a\u00020\u0002J\u0016\u0010.\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u0017R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00170/8\u0002X\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00102\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R \u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040 0/8\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u00101R\u001a\u00107\u001a\b\u0012\u0004\u0012\u0002060/8\u0002X\u0004¢\u0006\u0006\n\u0004\b7\u00101R\u0016\u00108\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R \u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0 0/8\u0002X\u0004¢\u0006\u0006\n\u0004\b:\u00101R\u001c\u0010<\u001a\b\u0012\u0004\u0012\u00020\r0;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010=R$\u0010>\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b>\u00109\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010C\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bC\u00109\u001a\u0004\bD\u0010@\"\u0004\bE\u0010BR\u0018\u0010F\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u00109R\u0014\u0010H\u001a\u00020G8\u0002X\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0017\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00170J8F¢\u0006\u0006\u001a\u0004\bK\u0010LR\"\u0010M\u001a\u00020\u00178\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bM\u0010O\"\u0004\bP\u0010QR\"\u0010R\u001a\u00020\u00178\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bR\u0010N\u001a\u0004\bR\u0010O\"\u0004\bS\u0010QR\u0013\u0010&\u001a\u0004\u0018\u00010%8F¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0017\u0010W\u001a\u00020V8\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u001d\u0010[\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040 0J8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010LR$\u0010\\\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\\\u00109\u001a\u0004\b]\u0010@\"\u0004\b^\u0010BR\u0017\u0010`\u001a\b\u0012\u0004\u0012\u0002060J8F¢\u0006\u0006\u001a\u0004\b_\u0010LR\u0014\u0010b\u001a\u00020a8\u0002X\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0011\u0010e\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\bd\u0010@R\u001d\u0010g\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0 0J8F¢\u0006\u0006\u001a\u0004\bf\u0010LR&\u0010i\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0 0h8\u0002X\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u001a\u0010l\u001a\b\u0012\u0004\u0012\u00020\r0k8\u0002X\u0004¢\u0006\u0006\n\u0004\bl\u0010m¨\u0006t"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTSDKListViewModel;", "Landroidx/lifecycle/b;", "", "clearSelectedCategories", "determineGroupsToBeUpdated", "Landroid/os/Bundle;", "arguments", "extractArgumentsData", "Lorg/json/JSONObject;", "pcData", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTSDKListUIProperty;", "otSdkListUIProperty", "extractingPCData", "", "sdkId", "", "getConsentStatus", "getParentId", "getSdkItems", "groupId", "Lorg/json/JSONArray;", "sdkIds", "statusCount", "", "status", "getStatusCount", "themeMode", "initializeData", "isAllowAllVisible", "isAlwaysActiveGroup", "query", "onSearchQueryChanged", "", "selectedList", "onSelectedCategoriesChanged", "refreshGrantAll", "sdkGroupLengthCheck", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "otPublishersHeadlessSDK", "setOTInstance", "selectedCategoriesText", "setSelectedCategories", "isChecked", "updateAllSdkConsents", "updateCategoryConsentBasedOnSDK", "id", "updateSDKConsentStatus", "Landroidx/lifecycle/d0;", "_isAllSdksGranted", "Landroidx/lifecycle/d0;", "_otPublishersHeadlessSDK", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKItem;", "_sdkItems", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;", "_sdkListData", "_searchQuery", "Ljava/lang/String;", "_selectedCategories", "", "allCategories", "[Ljava/lang/String;", "alwaysActiveText", "getAlwaysActiveText", "()Ljava/lang/String;", "setAlwaysActiveText", "(Ljava/lang/String;)V", "alwaysActiveTextColor", "getAlwaysActiveTextColor", "setAlwaysActiveTextColor", "childGroup", "Lcom/onetrust/otpublishers/headless/Internal/Helper/CustomGroupDetails;", "customGroupDetails", "Lcom/onetrust/otpublishers/headless/Internal/Helper/CustomGroupDetails;", "Landroidx/lifecycle/LiveData;", "isAllSdksGranted", "()Landroidx/lifecycle/LiveData;", "isEmptySelectionOnFilter", "Z", "()Z", "setEmptySelectionOnFilter", "(Z)V", "isFilteredSDKList", "setFilteredSDKList", "getOtPublishersHeadlessSDK", "()Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "Lcom/onetrust/otpublishers/headless/Internal/Preferences/OTSharedPreferenceUtils;", "otSharedPreferenceUtils", "Lcom/onetrust/otpublishers/headless/Internal/Preferences/OTSharedPreferenceUtils;", "getOtSharedPreferenceUtils", "()Lcom/onetrust/otpublishers/headless/Internal/Preferences/OTSharedPreferenceUtils;", "sdkItems", "sdkLevelOptOut", "getSdkLevelOptOut", "setSdkLevelOptOut", "getSdkListData", "sdkListData", "Lcom/onetrust/otpublishers/headless/Internal/Helper/SdkListHelper;", "sdkListHelper", "Lcom/onetrust/otpublishers/headless/Internal/Helper/SdkListHelper;", "getSearchQuery", "searchQuery", "getSelectedCategories", "selectedCategories", "", "selectedGroups", "Ljava/util/Map;", "", "selectedSdkItems", "Ljava/util/List;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;Lcom/onetrust/otpublishers/headless/Internal/Preferences/OTSharedPreferenceUtils;)V", "Companion", "Factory", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0})
public final class b extends androidx.lifecycle.b {
    @NotNull
    public final e C;
    public OTPublishersHeadlessSDK I;
    public boolean K = true;
    public String L;
    public String O;
    public String P;
    public boolean Q;
    public String R;
    @NotNull
    public String S = "";
    @NotNull
    public final z T = new z(B());
    @NotNull
    public final l X = new l(B());
    @NotNull
    public final List<String> Y = new ArrayList();
    @NotNull
    public final Map<String, List<String>> Z = new LinkedHashMap();
    @NotNull

    /* renamed from: a0  reason: collision with root package name */
    public String[] f15928a0 = new String[0];
    @NotNull

    /* renamed from: f0  reason: collision with root package name */
    public final d0<List<String>> f15929f0 = new d0<>(r.j());
    @NotNull

    /* renamed from: g0  reason: collision with root package name */
    public final d0<List<f>> f15930g0 = new d0<>(r.j());
    @NotNull

    /* renamed from: h0  reason: collision with root package name */
    public final d0<h> f15931h0 = new d0<>();
    @NotNull

    /* renamed from: i0  reason: collision with root package name */
    public final d0<Boolean> f15932i0 = new d0<>();

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTSDKListViewModel$Factory;", "Landroidx/lifecycle/x0$b;", "Landroidx/lifecycle/u0;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/u0;", "Landroid/app/Application;", "application", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0})
    public static final class a implements x0.b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final Application f15933a;

        public a(@NotNull Application application) {
            this.f15933a = application;
        }

        @NotNull
        public <T extends u0> T create(@NotNull Class<T> cls) {
            return new b(this.f15933a, new e((Context) this.f15933a));
        }

        public /* synthetic */ u0 create(Class cls, o2.a aVar) {
            return y0.b(this, cls, aVar);
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* renamed from: w.b$b  reason: collision with other inner class name */
    public /* synthetic */ class C0214b extends p implements Function1<String, Integer> {
        public C0214b(Object obj) {
            super(1, obj, b.class, "getConsentStatus", "getConsentStatus(Ljava/lang/String;)I", 0);
        }

        public Object invoke(Object obj) {
            b bVar = (b) this.receiver;
            bVar.getClass();
            return Integer.valueOf(bVar.I.getConsentStatusForSDKId((String) obj));
        }
    }

    public b(@NotNull Application application, @NotNull e eVar) {
        super(application);
        this.C = eVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0021 A[Catch:{ Exception -> 0x0027 }] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0024 A[Catch:{ Exception -> 0x0027 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean C(w.b r3, java.lang.String r4, int r5) {
        /*
            r4 = 1
            r5 = r5 & r4
            r0 = 0
            r1 = 0
            if (r5 == 0) goto L_0x0045
            java.lang.String r5 = r3.R
            if (r5 != 0) goto L_0x000c
            r1 = r5
            goto L_0x0045
        L_0x000c:
            e.l r2 = r3.X     // Catch:{ Exception -> 0x0027 }
            java.lang.String r5 = r2.b(r5)     // Catch:{ Exception -> 0x0027 }
            if (r5 == 0) goto L_0x001d
            int r2 = r5.length()     // Catch:{ Exception -> 0x0027 }
            if (r2 != 0) goto L_0x001b
            goto L_0x001d
        L_0x001b:
            r2 = 0
            goto L_0x001e
        L_0x001d:
            r2 = 1
        L_0x001e:
            r4 = r4 ^ r2
            if (r4 == 0) goto L_0x0022
            r1 = r5
        L_0x0022:
            if (r1 != 0) goto L_0x0045
            java.lang.String r1 = r3.R     // Catch:{ Exception -> 0x0027 }
            goto L_0x0045
        L_0x0027:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r1 = "Error on getting parent child JSON. Error message = "
            r5.append(r1)
            java.lang.String r4 = r4.getMessage()
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r5 = 6
            java.lang.String r1 = "OTSDKListFragment"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r5, r1, r4)
            java.lang.String r1 = ""
        L_0x0045:
            if (r1 != 0) goto L_0x0048
            goto L_0x004e
        L_0x0048:
            h.e r3 = r3.C
            boolean r0 = r3.g(r1)
        L_0x004e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: w.b.C(w.b, java.lang.String, int):boolean");
    }

    public final void a() {
        this.f15929f0.setValue(r.j());
    }

    public final void a(@NotNull String str) {
        this.S = str;
        b();
    }

    public final void b() {
        JSONObject preferenceCenterData;
        d dVar = new d(B());
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.I;
        if (oTPublishersHeadlessSDK != null && (preferenceCenterData = oTPublishersHeadlessSDK.getPreferenceCenterData()) != null) {
            JSONArray jSONArray = new JSONArray();
            try {
                jSONArray = preferenceCenterData.getJSONArray("Groups");
            } catch (Exception unused) {
            }
            if (jSONArray != null) {
                JSONArray b10 = dVar.b((List) x.d(this.f15929f0), jSONArray);
                C0214b bVar = new C0214b(this);
                ArrayList arrayList = new ArrayList();
                int length = b10.length();
                boolean z10 = false;
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObject = b10.getJSONObject(i10);
                    String g10 = x.g(jSONObject, "SdkId", "-1");
                    int intValue = ((Number) bVar.invoke(g10)).intValue();
                    arrayList.add(new f(g10, x.h(jSONObject, "Name", (String) null, 2), x.B(jSONObject, "Description"), intValue != 0 ? intValue != 1 ? g.NoToggle : g.Grant : g.Deny));
                }
                d0<List<f>> d0Var = this.f15930g0;
                if (this.S.length() > 0) {
                    z10 = true;
                }
                if (z10) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object next : arrayList) {
                        if (s.U(((f) next).f12170b, this.S, true)) {
                            arrayList2.add(next);
                        }
                    }
                    arrayList = arrayList2;
                }
                d0Var.setValue(arrayList);
                d();
            }
        }
    }

    public final void b(String str) {
        if (!(str == null || str.length() == 0)) {
            String L2 = r.L(r.L(str, "[", "", false, 4, (Object) null), "]", "", false, 4, (Object) null);
            int length = L2.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = Intrinsics.b(L2.charAt(!z10 ? i10 : length), 32) <= 0;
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
            this.f15928a0 = (String[]) s.O0(L2.subSequence(i10, length + 1).toString(), new String[]{","}, false, 0, 6, (Object) null).toArray(new String[0]);
            ArrayList arrayList = new ArrayList();
            for (String str2 : this.f15928a0) {
                int length2 = str2.length() - 1;
                int i11 = 0;
                boolean z12 = false;
                while (i11 <= length2) {
                    boolean z13 = Intrinsics.b(str2.charAt(!z12 ? i11 : length2), 32) <= 0;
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
                arrayList.add(str2.subSequence(i11, length2 + 1).toString());
                int length3 = str2.length() - 1;
                int i12 = 0;
                boolean z14 = false;
                while (i12 <= length3) {
                    boolean z15 = Intrinsics.b(str2.charAt(!z14 ? i12 : length3), 32) <= 0;
                    if (!z14) {
                        if (!z15) {
                            z14 = true;
                        } else {
                            i12++;
                        }
                    } else if (!z15) {
                        break;
                    } else {
                        length3--;
                    }
                }
                this.R = str2.subSequence(i12, length3 + 1).toString();
            }
            this.f15929f0.setValue(arrayList);
        }
    }

    public final boolean c() {
        Collection value = this.f15929f0.getValue();
        List r02 = value == null || value.isEmpty() ? m.r0(this.f15928a0) : this.f15929f0.getValue();
        int size = r02.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!this.C.g((String) r02.get(i10))) {
                return true;
            }
        }
        return false;
    }

    public final void d() {
        boolean z10;
        d0<Boolean> d0Var = this.f15932i0;
        Iterable iterable = (Iterable) x.d(this.f15930g0);
        boolean z11 = false;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((f) it.next()).f12172d == g.Deny) {
                        z10 = true;
                        continue;
                    } else {
                        z10 = false;
                        continue;
                    }
                    if (z10) {
                        z11 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        d0Var.setValue(Boolean.valueOf(!z11));
    }
}
