package oc;

import android.app.Application;
import android.location.LocationManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.geocomply.client.Error;
import com.geocomply.client.GeoComplyClient;
import com.geocomply.client.GeoComplyClientBluetoothListener;
import com.geocomply.client.GeoComplyClientException;
import com.geocomply.client.GeoComplyClientListener;
import com.google.android.gms.common.GoogleApiAvailability;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.GeoComplyRequest;
import com.pokerstars.mpsrv.GeoLocateResponse;
import com.pokerstars.mpsrv.Logger;
import com.pokerstars.mpsrv.PYRAppFeatures;
import com.pokerstars.mpsrv.PYRLocationPermissionMissing;
import com.pokerstars.mpsrv.impl.GeoLocationChecker;
import java.util.Iterator;
import java.util.Set;
import ld.f0;

public class b implements GeoLocationChecker {
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public GeoComplyClient f27558a = null;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private LocationManager f27559b = null;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final Authentication.Listener f27560c = new a();

    /* renamed from: d  reason: collision with root package name */
    private final GeoComplyClientListener f27561d = new C0405b();

    /* renamed from: e  reason: collision with root package name */
    private final GeoComplyClientBluetoothListener f27562e = new c();

    class a extends Authentication.Listener {
        a() {
        }

        public void onLogout(long j10) {
            if (b.this.f27558a != null) {
                b.this.f27558a.invalidateUserSession();
            }
        }
    }

    /* renamed from: oc.b$b  reason: collision with other inner class name */
    class C0405b implements GeoComplyClientListener {
        C0405b() {
        }

        public void onGeolocationAvailable(String str) {
            f0.A0().F0().reportLocationData(str);
        }

        public void onGeolocationFailed(Error error, String str) {
            f0.A0().F0().reportLocationData(str, error.getCode());
        }
    }

    class c implements GeoComplyClientBluetoothListener {
        c() {
        }

        private void a(PYRLocationPermissionMissing pYRLocationPermissionMissing) {
            f0.A0().F0().geoLocationMissingPermissionDetected(pYRLocationPermissionMissing);
        }

        public void onBluetoothDisable(String str) {
            a(PYRLocationPermissionMissing.PYRLPM_BluetoothTurnedOff);
        }

        public void onBluetoothPermissionNotGranted(String str) {
            a(PYRLocationPermissionMissing.PYRLPM_LocationPermission);
        }
    }

    private boolean c() {
        j(true, "createGeoComplyClient()");
        if (this.f27558a == null) {
            try {
                GeoComplyClient.init(e());
                GeoComplyClient instance = GeoComplyClient.getInstance(e());
                this.f27558a = instance;
                instance.setEventListener(this.f27561d);
                this.f27558a.setBluetoothListener(this.f27562e);
                this.f27558a.setDeviceConfigEventListener(new a());
                this.f27559b = (LocationManager) e().getSystemService("location");
            } catch (Throwable th2) {
                j(false, "Failed to init Geocomply client: " + th2.getMessage());
                if (Configuration.isInternalBuild()) {
                    th2.printStackTrace();
                }
                return false;
            }
        }
        return true;
    }

    private int d(@NonNull GeoComplyRequest geoComplyRequest) {
        String str;
        if (this.f27558a == null) {
            return -100;
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Call GeoComplyChecker SDK - requestGeolocation()");
            if (geoComplyRequest.getForceRequest()) {
                str = "forceRequest";
            } else {
                str = "";
            }
            sb2.append(str);
            sb2.append(" with reason ");
            sb2.append(geoComplyRequest.getGeolocationReason());
            j(false, sb2.toString());
            this.f27558a.requestGeolocation();
            return 0;
        } catch (GeoComplyClientException e10) {
            int code = e10.getCode().getCode();
            j(false, "Failed to request Geolocation. GeoComplyChecker code : " + code + " : " + e10.getMessage());
            if (code == 0) {
                return -100;
            }
            return code;
        } catch (Throwable th2) {
            j(false, "Failed to request Geolocation: " + th2.getMessage());
            return -100;
        }
    }

    private Application e() {
        return f0.A0().getApplicationInstance();
    }

    private boolean f() {
        Iterator<String> it = com.pokerstars.mpsrv.impl.a.a().iterator();
        while (it.hasNext()) {
            if (androidx.core.content.a.checkSelfPermission(e(), it.next()) != 0) {
                return false;
            }
        }
        return true;
    }

    private boolean g(String str, String str2, String str3, String str4, String str5, GeoLocateResponse geoLocateResponse) {
        try {
            this.f27558a.setUserId(str3);
            this.f27558a.setGeolocationReason(str2);
            this.f27558a.setLicense(str);
            if (!this.f27558a.getCurrentUserSessionID().equals(str5)) {
                this.f27558a.setUserSessionID(str5);
            }
            if (TextUtils.isEmpty(str4)) {
                return true;
            }
            this.f27558a.setUserPhoneNumber(str4);
            return true;
        } catch (GeoComplyClientException e10) {
            geoLocateResponse.setRetCode(e10.getCode().getCode());
            j(false, "Failed to init Geocomply client. GeoComplyChecker code : " + geoLocateResponse.getRetCode() + " : " + e10.getMessage());
            if (geoLocateResponse.getRetCode() == 0) {
                geoLocateResponse.setRetCode(-100);
            }
            return false;
        } catch (Throwable th2) {
            geoLocateResponse.setRetCode(-100);
            j(false, "Failed to init Geocomply client: " + th2.getMessage());
            return false;
        }
    }

    private boolean h() {
        LocationManager locationManager = this.f27559b;
        boolean z10 = false;
        if (locationManager == null) {
            return false;
        }
        for (String next : locationManager.getAllProviders()) {
            if (!this.f27559b.isProviderEnabled(next)) {
                z10 = true;
            } else if (next.equals("gps") || next.equals("network")) {
                return true;
            }
        }
        return !z10;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean i(Set set) {
        return true;
    }

    private static void j(boolean z10, String str) {
        Logger.log(z10, GeoLocationChecker.class.getSimpleName() + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + str);
    }

    public boolean canGeoLocate(@NonNull GeoLocateResponse geoLocateResponse, boolean z10) {
        if (Configuration.isAppFeatureEnabled(PYRAppFeatures.PYRAF_GeoComplyDisabled)) {
            geoLocateResponse.setRetCode(Error.REQUEST_CANCELED.getCode());
            return false;
        } else if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(e()) != 0) {
            geoLocateResponse.setRetCode(Error.GOOGLE_PLAY_SERVICE_NOT_FOUND.getCode());
            return false;
        } else if (!f()) {
            if (z10) {
                geoLocateResponse.setRetCode(Error.REQUEST_CANCELED.getCode());
            } else {
                geoLocateResponse.setLocationPermissionMissing(PYRLocationPermissionMissing.PYRLPM_LocationPermission);
            }
            return false;
        } else if (!c()) {
            geoLocateResponse.setRetCode(-100);
            return false;
        } else if (z10 || h()) {
            return true;
        } else {
            geoLocateResponse.setLocationPermissionMissing(PYRLocationPermissionMissing.PYRLPM_LocationTurnedOff);
            return false;
        }
    }

    @NonNull
    public GeoLocateResponse geoLocate(@NonNull GeoComplyRequest geoComplyRequest) {
        j(true, "start geoLocate()");
        GeoLocateResponse geoLocateResponse = new GeoLocateResponse();
        if (canGeoLocate(geoLocateResponse, geoComplyRequest.getForceRequest())) {
            if (g(geoComplyRequest.getLicense(), geoComplyRequest.getGeolocationReason(), geoComplyRequest.getUserId(), geoComplyRequest.getPhone(), geoComplyRequest.getSessionId(), geoLocateResponse)) {
                geoLocateResponse.setRetCode(d(geoComplyRequest));
            }
        }
        return geoLocateResponse;
    }
}
