package d;

import androidx.annotation.NonNull;
import b.c;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTEventListener;
import java.util.HashSet;
import java.util.Iterator;

public class a {

    /* renamed from: a  reason: collision with root package name */
    public HashSet<OTEventListener> f10788a = new HashSet<>();

    public void a(@NonNull b bVar) {
        int size = this.f10788a.size();
        if (size > 0) {
            OTLogger.a(4, "EventListenerSetter", "Sending oneTrustDataEventListener callback. oneTrustEventListener size = " + size);
            Iterator<OTEventListener> it = this.f10788a.iterator();
            while (it.hasNext()) {
                OTEventListener next = it.next();
                String str = bVar.f10792d;
                switch (bVar.f10789a) {
                    case 1:
                        next.onShowBanner(bVar.f10794f);
                        break;
                    case 2:
                        next.onHideBanner();
                        break;
                    case 3:
                        next.onBannerClickedAcceptAll();
                        break;
                    case 4:
                        next.onBannerClickedRejectAll();
                        break;
                    case 5:
                        next.onShowPreferenceCenter(bVar.f10794f);
                        break;
                    case 6:
                        next.onHidePreferenceCenter();
                        break;
                    case 7:
                        next.onPreferenceCenterPurposeConsentChanged(bVar.f10790b, bVar.f10791c);
                        break;
                    case 8:
                        next.onPreferenceCenterAcceptAll();
                        break;
                    case 9:
                        next.onPreferenceCenterRejectAll();
                        break;
                    case 10:
                        next.onPreferenceCenterConfirmChoices();
                        break;
                    case 11:
                        next.onPreferenceCenterPurposeLegitimateInterestChanged(bVar.f10790b, bVar.f10791c);
                        break;
                    case 12:
                        next.onShowVendorList();
                        break;
                    case 13:
                        next.onHideVendorList();
                        break;
                    case 14:
                        next.onVendorConfirmChoices();
                        break;
                    case 15:
                        if (!c.o(bVar.f10793e)) {
                            next.onVendorListVendorConsentChanged(bVar.f10793e, bVar.f10790b, bVar.f10791c);
                            break;
                        } else {
                            next.onVendorListVendorConsentChanged(bVar.f10790b, bVar.f10791c);
                            break;
                        }
                    case 16:
                        next.onVendorListVendorLegitimateInterestChanged(bVar.f10790b, bVar.f10791c);
                        break;
                    case 17:
                        next.allSDKViewsDismissed(str);
                        break;
                    case 18:
                        next.onSDKNoAction(str);
                        break;
                    case 19:
                        next.onVendorListAcceptAll();
                        break;
                    case 20:
                        next.onVendorListRejectAll();
                        break;
                    case 24:
                        next.onSdkListSdkConsentChanged(bVar.f10790b, bVar.f10791c);
                        break;
                    case 25:
                        next.onShowSdkList();
                        break;
                    case 26:
                        next.onHideSdkList();
                        break;
                }
            }
            return;
        }
        OTLogger.a(3, "EventListenerSetter", "Empty callback set. No oneTrustEventListener callback.");
    }
}
