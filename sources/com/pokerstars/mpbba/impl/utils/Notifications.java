package com.pokerstars.mpbba.impl.utils;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.mpbbaConstants;
import com.pokerstars.mpsrv.Authentication;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class Notifications {
    public static MessageBoxNotificationData DEFAULT_EMPTY_MESSAGE_BOX_DATA = new MessageBoxNotificationData("");
    public static final String GRANT_RESULTS_KEY = "GRANT_RESULTS_KEY";
    public static final String INTENT_DATA_KEY = "INTENT_DATA_KEY";
    public static final String MINI_GAME_TYPE_KEY = "MINI_GAME_TYPE_KEY";
    public static final String NAME_KEY = "NAME_KEY";
    public static final String PARAMS_KEY = "PARAMS_KEY";
    public static final String PERMISSIONS_KEY = "PERMISSIONS_KEY";
    public static final String PERMISSIONS_REQUEST_CODE_KEY = "PERMISSIONS_REQUEST_CODE_KEY";
    public static final String PRESENTATION_ACTION_KEY = "PRESENTATION_ACTION_KEY";
    public static final String RESULT_CODE_KEY = "RESULT_CODE_KEY";
    public static final String URL_KEY = "URL_KEY";
    @Nullable
    private static AuthenticationListener authenticationListener = null;
    private static HashMap<NotificationType, ArrayList<WeakReference<Listener>>> listeners = new HashMap<>();

    private static class AuthenticationListener extends Authentication.Listener {
        private AuthenticationListener() {
        }

        public void onLogout(long j10) {
            Notifications.notify(NotificationType.LOG_OUT, (Bundle) null, (Fragment) null);
        }
    }

    public interface Listener {
        void onNotification(@Nullable Bundle bundle, @Nullable Fragment fragment);
    }

    public static class MessageBoxNotificationData implements Serializable {
        public static final long serialVersionUID = 0;
        private boolean dismissParentOnAck = false;
        @NonNull
        private final String message;
        @NonNull
        private String screenId = mpbbaConstants.PYRScreenId_Unknown;
        @Nullable
        private String title = null;

        public MessageBoxNotificationData(@NonNull String str) {
            this.message = str;
        }

        @NonNull
        public String getMessage() {
            return this.message;
        }

        @NonNull
        public String getScreenId() {
            return this.screenId;
        }

        @Nullable
        public String getTitle() {
            return this.title;
        }

        public boolean isDismissParentOnAck() {
            return this.dismissParentOnAck;
        }

        public MessageBoxNotificationData setDismissParentOnAck(boolean z10) {
            this.dismissParentOnAck = z10;
            return this;
        }

        public MessageBoxNotificationData setScreenId(@NonNull String str) {
            this.screenId = str;
            return this;
        }

        public MessageBoxNotificationData setTitle(@Nullable String str) {
            this.title = str;
            return this;
        }
    }

    public enum NotificationType {
        PRESENTATION_REQUEST,
        PERMISSION_RESPONSE,
        LOG_OUT,
        BROADCAST_MESSAGE,
        GOOGLE_PAY_RESPONSE,
        CONNECTION_STATE_CHANGE,
        PLAID_CLOSED,
        PNR_NAVIGATION,
        REGISTER_STATE_MACHINE
    }

    public enum PresentationActions {
        NONE,
        HANDLE_URL,
        WEB_RMF,
        NETVERIFY,
        MIGRATION,
        DEPOSIT_LIMIT,
        CONTACT_SUPPORT,
        EMAIL_NOT_VERIFIED,
        CHEST_ANIMATION,
        STARS_REWARDS_OPT_IN,
        STARS_REWARDS_INFO,
        OPEN_VIP,
        OPEN_STARS_PIN,
        OPEN_CHEST_WITH_ID,
        OPEN_STARS_REWARDS_CHESTS_LIST,
        OPEN_MINI_GAME,
        OPEN_CASHIER,
        OPEN_MIGRATION_DOWNLOAD_PAGE,
        OPEN_ONE_TIME_PIN,
        AVC_RESULT,
        OPEN_ICE,
        PROMO_AFTER_REGISTRATION,
        SEND_DOCUMENTS,
        CASHIER_DEPOSIT,
        SIGN_UP,
        CASHIER_CASHOUT,
        VERIFY_EMAIL,
        OPEN_TWITCH,
        OPEN_NEW_STARS_WEB_SCREEN,
        LOGIN,
        OPEN_ACCOUNT_MANAGEMENT_SCREEN,
        OPEN_MIGRATION_CONFIRMATION_PAGE,
        LOGOUT_AND_SHOW_MESSAGE,
        GENERIC_MESSAGE,
        OPEN_LIVE_PERSON,
        CASHIER_HISTORY,
        MIT_ID_SCREEN,
        OPEN_ID_SCAN,
        OPEN_TIER_UP_DOWN,
        OPEN_PLAID
    }

    protected static void addAuthenticationListener(@NonNull NotificationType notificationType) {
        PlatformApplication.getInstance().post(new s(notificationType));
    }

    public static synchronized void addListener(@NonNull NotificationType notificationType, @NonNull Listener listener) {
        synchronized (Notifications.class) {
            addAuthenticationListener(notificationType);
            ArrayList arrayList = listeners.get(notificationType);
            if (arrayList == null) {
                arrayList = new ArrayList();
                listeners.put(notificationType, arrayList);
            }
            arrayList.add(new WeakReference(listener));
        }
    }

    public static void addParamsToBundle(@NonNull Bundle bundle, @Nullable String str) {
        bundle.putString(PARAMS_KEY, str);
    }

    private static synchronized ArrayList<Listener> getAvailableListenerListByType(@NonNull NotificationType notificationType) {
        ArrayList<Listener> arrayList;
        synchronized (Notifications.class) {
            arrayList = new ArrayList<>();
            ArrayList arrayList2 = listeners.get(notificationType);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    Listener listener = (Listener) ((WeakReference) it.next()).get();
                    if (listener != null) {
                        arrayList.add(listener);
                    }
                }
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$addAuthenticationListener$0(NotificationType notificationType) {
        boolean z10;
        boolean z11 = true;
        if (notificationType == NotificationType.LOG_OUT) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (authenticationListener != null) {
            z11 = false;
        }
        if (z10 && z11) {
            authenticationListener = new AuthenticationListener();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$notify$1(ArrayList arrayList, Bundle bundle, Fragment fragment) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Listener) it.next()).onNotification(bundle, fragment);
        }
    }

    public static void notify(@NonNull NotificationType notificationType, @Nullable Bundle bundle) {
        notify(notificationType, bundle, (Fragment) null);
    }

    public static void notifyPresentationRequest(@NonNull PresentationActions presentationActions, @Nullable Bundle bundle, @Nullable Fragment fragment) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putSerializable(PRESENTATION_ACTION_KEY, presentationActions);
        notify(NotificationType.PRESENTATION_REQUEST, bundle, fragment);
    }

    public static void notifyShowGenericMessage(@Nullable String str, @NonNull String str2, @NonNull String str3, boolean z10, @Nullable Fragment fragment) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(PRESENTATION_ACTION_KEY, PresentationActions.GENERIC_MESSAGE);
        bundle.putSerializable(PARAMS_KEY, new MessageBoxNotificationData(str2).setTitle(str).setDismissParentOnAck(z10).setScreenId(str3));
        notify(NotificationType.PRESENTATION_REQUEST, bundle, fragment);
    }

    public static synchronized void removeListener(@NonNull NotificationType notificationType, @NonNull Listener listener) {
        synchronized (Notifications.class) {
            ArrayList arrayList = listeners.get(notificationType);
            if (arrayList != null) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    Listener listener2 = (Listener) weakReference.get();
                    if (listener == listener2 || listener2 == null) {
                        arrayList2.add(weakReference);
                    }
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList.remove((WeakReference) it2.next());
                }
            }
        }
    }

    public static void addParamsToBundle(@NonNull Bundle bundle, @Nullable Serializable serializable) {
        bundle.putSerializable(PARAMS_KEY, serializable);
    }

    public static void notify(@NonNull NotificationType notificationType, @Nullable Bundle bundle, @Nullable Fragment fragment) {
        PlatformApplication.getInstance().post(new r(getAvailableListenerListByType(notificationType), bundle, fragment));
    }

    @NonNull
    public static Bundle addParamsToBundle(@Nullable String str) {
        Bundle bundle = new Bundle();
        addParamsToBundle(bundle, str);
        return bundle;
    }
}
