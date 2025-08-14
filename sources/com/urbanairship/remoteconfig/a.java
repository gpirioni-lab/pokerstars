package com.urbanairship.remoteconfig;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AppsFlyerProperties;
import com.urbanairship.AirshipComponent;
import com.urbanairship.AirshipConfigOptions;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.actions.FetchDeviceInfoAction;
import com.urbanairship.json.JsonMap;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

class a {

    /* renamed from: a  reason: collision with root package name */
    private SparseArray<Set<AirshipComponent>> f37834a = null;

    a() {
    }

    @NonNull
    private static SparseArray<Set<AirshipComponent>> a(@NonNull Collection<AirshipComponent> collection) {
        SparseArray<Set<AirshipComponent>> sparseArray = new SparseArray<>();
        for (AirshipComponent next : collection) {
            Set set = sparseArray.get(next.getComponentGroup());
            if (set == null) {
                set = new HashSet();
                sparseArray.put(next.getComponentGroup(), set);
            }
            set.add(next);
        }
        return sparseArray;
    }

    @NonNull
    private Collection<? extends AirshipComponent> b(@NonNull String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1693017210:
                if (str.equals(AirshipConfigOptions.FEATURE_ANALYTICS)) {
                    c10 = 0;
                    break;
                }
                break;
            case -1071151692:
                if (str.equals("in_app_v2")) {
                    c10 = 1;
                    break;
                }
                break;
            case -280467183:
                if (str.equals(FetchDeviceInfoAction.NAMED_USER_ID_KEY)) {
                    c10 = 2;
                    break;
                }
                break;
            case -85337091:
                if (str.equals("experiment")) {
                    c10 = 3;
                    break;
                }
                break;
            case 3052376:
                if (str.equals("chat")) {
                    c10 = 4;
                    break;
                }
                break;
            case 3452698:
                if (str.equals(AirshipConfigOptions.FEATURE_PUSH)) {
                    c10 = 5;
                    break;
                }
                break;
            case 238809145:
                if (str.equals("preference_center")) {
                    c10 = 6;
                    break;
                }
                break;
            case 344200471:
                if (str.equals("automation")) {
                    c10 = 7;
                    break;
                }
                break;
            case 536871821:
                if (str.equals(AirshipConfigOptions.FEATURE_MESSAGE_CENTER)) {
                    c10 = 8;
                    break;
                }
                break;
            case 738950403:
                if (str.equals(AppsFlyerProperties.CHANNEL)) {
                    c10 = 9;
                    break;
                }
                break;
            case 951526432:
                if (str.equals("contact")) {
                    c10 = 10;
                    break;
                }
                break;
            case 1901043637:
                if (str.equals("location")) {
                    c10 = 11;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return c(1);
            case 1:
                return c(3);
            case 2:
                return c(5);
            case 3:
                return c(12);
            case 4:
                return c(8);
            case 5:
                return c(0);
            case 6:
                return c(10);
            case 7:
                return c(4);
            case 8:
                return c(2);
            case 9:
                return c(7);
            case 10:
                return c(9);
            case 11:
                return c(6);
            default:
                UALog.v("Unable to find module: %s", str);
                return Collections.emptyList();
        }
    }

    @NonNull
    private Set<AirshipComponent> c(int i10) {
        if (this.f37834a == null) {
            this.f37834a = a(UAirship.shared().getComponents());
        }
        return this.f37834a.get(i10, Collections.emptySet());
    }

    public void d(@NonNull String str, @Nullable JsonMap jsonMap) {
        for (AirshipComponent airshipComponent : b(str)) {
            if (airshipComponent.isComponentEnabled()) {
                airshipComponent.onNewConfig(jsonMap);
            }
        }
    }

    public void e(@NonNull String str, boolean z10) {
        for (AirshipComponent componentEnabled : b(str)) {
            componentEnabled.setComponentEnabled(z10);
        }
    }
}
