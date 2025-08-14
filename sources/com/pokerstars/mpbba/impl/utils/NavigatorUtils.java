package com.pokerstars.mpbba.impl.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.d;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.FragmentTagDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.api.ScreenType;
import com.pokerstars.mpbba.impl.NavigatorImpl;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;
import com.pokerstars.mpbba.impl.activities.BaseActivityImpl;
import com.pokerstars.mpbba.impl.activities.BaseActivityImplLandscape;
import com.pokerstars.mpbba.impl.activities.BaseActivityImplPortrait;
import com.pokerstars.mpbba.impl.activities.BaseActivityImplSensor;
import com.pokerstars.mpbba.impl.activities.DialogActivityImpl;
import com.pokerstars.mpbba.impl.activities.ModalActivityImpl;
import com.pokerstars.mpbba.impl.activities.ModalActivityImplLandscape;
import com.pokerstars.mpbba.impl.activities.ModalActivityImplPortrait;
import com.pokerstars.mpbba.impl.activities.ModalActivityImplSensor;
import com.pokerstars.mpbba.impl.activities.OverlayActivityImpl;
import com.pokerstars.mpsrv.Configuration;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class NavigatorUtils {
    public static final String LAST_GENERATED_ACTIVITY_ID = "lastGeneratedActivityId";
    public static final String LAST_GENERATED_FRAGMENT_ID = "lastGeneratedFragmentId";
    private static final HashMap<ScreenType, Class<?>[]> mapScreenRequestToActivityClass;

    /* renamed from: com.pokerstars.mpbba.impl.utils.NavigatorUtils$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$pokerstars$mpbba$api$ScreenType;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|(3:13|14|16)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(16:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|16) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.pokerstars.mpbba.api.ScreenType[] r0 = com.pokerstars.mpbba.api.ScreenType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$pokerstars$mpbba$api$ScreenType = r0
                com.pokerstars.mpbba.api.ScreenType r1 = com.pokerstars.mpbba.api.ScreenType.TOP_LEVEL     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$ScreenType     // Catch:{ NoSuchFieldError -> 0x001d }
                com.pokerstars.mpbba.api.ScreenType r1 = com.pokerstars.mpbba.api.ScreenType.PRIMARY     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$ScreenType     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.pokerstars.mpbba.api.ScreenType r1 = com.pokerstars.mpbba.api.ScreenType.SECONDARY     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$ScreenType     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.pokerstars.mpbba.api.ScreenType r1 = com.pokerstars.mpbba.api.ScreenType.MODAL     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$ScreenType     // Catch:{ NoSuchFieldError -> 0x003e }
                com.pokerstars.mpbba.api.ScreenType r1 = com.pokerstars.mpbba.api.ScreenType.DIALOG     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$ScreenType     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.pokerstars.mpbba.api.ScreenType r1 = com.pokerstars.mpbba.api.ScreenType.OVERLAY     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$ScreenType     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.pokerstars.mpbba.api.ScreenType r1 = com.pokerstars.mpbba.api.ScreenType.UPDATE_NAVIGATION_OPERATION     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpbba.impl.utils.NavigatorUtils.AnonymousClass1.<clinit>():void");
        }
    }

    public static abstract class PerformWhenDoneRunnable {
        protected WeakReference<BaseActivityImpl> activityWeakReference = new WeakReference<>((Object) null);

        /* access modifiers changed from: protected */
        @Nullable
        public BaseActivityImpl getActivity() {
            return this.activityWeakReference.get();
        }

        /* access modifiers changed from: protected */
        public abstract void run(ScreenData screenData);
    }

    public static class ScreenData {
        /* access modifiers changed from: private */
        @Nullable
        public final Class<? extends BaseActivityImpl> activityClass;
        @Nullable
        private String activityId;
        @Nullable
        private final Navigator.AnimationType animationType;
        @NonNull
        private Bundle data;
        @Nullable
        private Fragment fragment;
        @Nullable
        private Navigator.OnCompletedListener onCompletedListener;
        @Nullable
        private PerformWhenDoneRunnable performWhenDoneRunnable;
        private int priority;
        @Nullable
        private String screenId;
        @Nullable
        private final String screenName;
        @Nullable
        private final Object screenObject;
        @Nullable
        private final String tag;
        @Nullable
        private Runnable task;
        @NonNull
        private final ScreenType type;

        public ScreenData(@NonNull ScreenType screenType, Navigator.AnimationType animationType2, @Nullable Fragment fragment2, Navigator.DialogPriority dialogPriority) {
            this(screenType, fragment2, (Fragment) null, (Class<? extends BaseActivityImpl>) null, animationType2, (Bundle) null, dialogPriority, (Object) null);
        }

        @Nullable
        public static String getTagForFragment(@Nullable Fragment fragment2, boolean z10) {
            if (fragment2 == null) {
                return null;
            }
            String tagFromFragment = NavigatorUtils.getTagFromFragment(fragment2);
            if (tagFromFragment != null) {
                return tagFromFragment;
            }
            String fragmentTagFromPendingRequests = PlatformApplicationImpl.navigator().getFragmentTagFromPendingRequests(fragment2);
            if (fragmentTagFromPendingRequests != null) {
                return fragmentTagFromPendingRequests;
            }
            if (z10) {
                return NavigatorUtils.createFragmentTag(fragment2);
            }
            return null;
        }

        public static boolean isPresentRequestType(ScreenType screenType) {
            switch (AnonymousClass1.$SwitchMap$com$pokerstars$mpbba$api$ScreenType[screenType.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    return true;
                default:
                    return false;
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$getPerformWhenDoneRunnable$0(BaseActivityImpl baseActivityImpl) {
            PerformWhenDoneRunnable performWhenDoneRunnable2 = this.performWhenDoneRunnable;
            if (performWhenDoneRunnable2 != null) {
                performWhenDoneRunnable2.activityWeakReference = new WeakReference<>(baseActivityImpl);
                this.performWhenDoneRunnable.run(this);
                this.performWhenDoneRunnable = null;
            }
        }

        public static boolean usesParent(ScreenType screenType) {
            int i10 = AnonymousClass1.$SwitchMap$com$pokerstars$mpbba$api$ScreenType[screenType.ordinal()];
            return i10 == 3 || i10 == 5;
        }

        public boolean equals(Object obj) {
            if (obj instanceof ScreenData) {
                ScreenData screenData = (ScreenData) obj;
                if (this.type.equals(screenData.type)) {
                    if (AnonymousClass1.$SwitchMap$com$pokerstars$mpbba$api$ScreenType[this.type.ordinal()] == 7 && NavigatorBundleUtils.getUpdateScreenAction(getData()) != NavigatorBundleUtils.getUpdateScreenAction(screenData.getData())) {
                        return false;
                    }
                    String str = this.tag;
                    if (str != null) {
                        return str.equals(screenData.tag);
                    }
                    if (this == obj) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }

        @Nullable
        public String getActivityId() {
            return this.activityId;
        }

        @Nullable
        public Navigator.AnimationType getAnimationType() {
            return this.animationType;
        }

        @NonNull
        public Bundle getData() {
            return this.data;
        }

        @Nullable
        public Fragment getFragment() {
            return this.fragment;
        }

        @Nullable
        public Navigator.OnCompletedListener getOnCompletedListener() {
            return this.onCompletedListener;
        }

        @Nullable
        public String getParentFragmentTag() {
            return NavigatorBundleUtils.getParentFragmentTag(this.data);
        }

        @NonNull
        public Runnable getPerformWhenDoneRunnable(@NonNull BaseActivityImpl baseActivityImpl) {
            return new q(this, baseActivityImpl);
        }

        public int getPriority() {
            return this.priority;
        }

        @Nullable
        public String getScreenId() {
            return this.screenId;
        }

        @Nullable
        public String getScreenName() {
            return this.screenName;
        }

        @Nullable
        public Object getScreenObject() {
            return this.screenObject;
        }

        @Nullable
        public String getTag() {
            return this.tag;
        }

        @Nullable
        public Runnable getTask() {
            return this.task;
        }

        @NonNull
        public ScreenType getType() {
            return this.type;
        }

        public boolean hasFragment(Fragment fragment2) {
            return this.fragment == fragment2;
        }

        public boolean hasResetData() {
            return NavigatorBundleUtils.hasResetActivities(this.data);
        }

        public int hashCode() {
            return super.hashCode();
        }

        public void setActivityId(@Nullable String str) {
            this.activityId = str;
        }

        public void setData(@NonNull Bundle bundle) {
            this.data = bundle;
        }

        public void setOnCompletedListener(@Nullable Navigator.OnCompletedListener onCompletedListener2) {
            this.onCompletedListener = onCompletedListener2;
        }

        public void setPerformWhenDoneRunnable(@Nullable PerformWhenDoneRunnable performWhenDoneRunnable2) {
            this.performWhenDoneRunnable = performWhenDoneRunnable2;
        }

        public void setPriority(int i10) {
            this.priority = i10;
        }

        public void setScreenId(@Nullable String str) {
            this.screenId = str;
        }

        @NonNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Type: ");
            sb2.append(this.type.name());
            sb2.append(" Tag: ");
            sb2.append(this.tag);
            if (this.fragment != null) {
                sb2.append(" Fragment: ");
                sb2.append(this.fragment.getClass().getName());
            }
            if (this.screenId != null) {
                sb2.append(" Screen ID: ");
                sb2.append(this.screenId);
            }
            sb2.append(" Act: ");
            sb2.append(this.activityId);
            int i10 = AnonymousClass1.$SwitchMap$com$pokerstars$mpbba$api$ScreenType[this.type.ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 4 || i10 == 5 || i10 == 6) {
                if (this.animationType != null) {
                    sb2.append(" Anim: ");
                    sb2.append(this.animationType.name());
                }
                sb2.append(" Orient: ");
                sb2.append(NavigatorBundleUtils.getOrientation(this.data));
            } else if (i10 == 7) {
                sb2.append(" Operation: ");
                sb2.append(NavigatorBundleUtils.getUpdateScreenAction(this.data));
            }
            String parentFragmentTag = getParentFragmentTag();
            if (parentFragmentTag != null) {
                sb2.append(" Parent: ");
                sb2.append(parentFragmentTag);
            }
            sb2.append(" Priority: ");
            sb2.append(this.priority);
            return sb2.toString();
        }

        public Fragment useFragment() {
            Fragment fragment2 = this.fragment;
            this.fragment = null;
            return fragment2;
        }

        public ScreenData(@NonNull ScreenType screenType, Class<? extends BaseActivityImpl> cls, Navigator.AnimationType animationType2, @Nullable Fragment fragment2, Navigator.DialogPriority dialogPriority) {
            this(screenType, fragment2, (Fragment) null, cls, animationType2, (Bundle) null, dialogPriority, (Object) null);
        }

        public ScreenData(@NonNull ScreenType screenType, @Nullable Fragment fragment2, Fragment fragment3, Class<? extends BaseActivityImpl> cls, Navigator.AnimationType animationType2, @Nullable Bundle bundle, Navigator.DialogPriority dialogPriority, @Nullable Object obj) {
            this(screenType, animationType2, fragment2, fragment3, bundle, getTagForFragment(fragment2, true), dialogPriority, cls, obj);
        }

        public ScreenData(@NonNull Fragment fragment2, NavigatorImpl.UpdateScreenAction updateScreenAction) {
            this(ScreenType.UPDATE_NAVIGATION_OPERATION, Navigator.AnimationType.DEFAULT, fragment2, (Fragment) null, NavigatorBundleUtils.setUpdateScreenAction((Bundle) null, updateScreenAction), getTagForFragment(fragment2, true), (Navigator.DialogPriority) null, (Class<? extends BaseActivityImpl>) null, (Object) null);
        }

        public ScreenData(@Nullable Runnable runnable) {
            this(ScreenType.TASK, (Navigator.AnimationType) null, (Fragment) null, (Fragment) null, (Bundle) null, NavigatorUtils.createFragmentTag((Fragment) null), (Navigator.DialogPriority) null, (Class<? extends BaseActivityImpl>) null, (Object) null);
            this.task = runnable;
        }

        public ScreenData(@NonNull ScreenType screenType, @Nullable Navigator.AnimationType animationType2, @Nullable Fragment fragment2, @Nullable Fragment fragment3, @Nullable Bundle bundle, @Nullable String str, @Nullable Navigator.DialogPriority dialogPriority, @Nullable Class<? extends BaseActivityImpl> cls, @Nullable Object obj) {
            this.priority = Navigator.DialogPriority.NONE.ordinal();
            String str2 = null;
            this.activityId = null;
            this.data = new Bundle();
            this.performWhenDoneRunnable = null;
            this.onCompletedListener = null;
            this.task = null;
            if (!isPresentRequestType(screenType) || fragment2 != null) {
                this.animationType = animationType2;
                this.activityClass = cls;
                this.fragment = fragment2;
                if (fragment2 != null) {
                    fragment2.setRetainInstance(true);
                }
                if (fragment3 != null && usesParent(screenType)) {
                    bundle = NavigatorBundleUtils.setParentFragmentTag(bundle, NavigatorUtils.getTagFromFragment(fragment3));
                }
                if (bundle != null) {
                    this.data = bundle;
                }
                FragmentDelegate fragmentDelegate = fragment2 instanceof FragmentDelegate ? (FragmentDelegate) fragment2 : null;
                if (fragmentDelegate != null) {
                    NavigatorBundleUtils.setOrientation(this.data, fragmentDelegate.getScreenOrientation());
                }
                this.type = screenType;
                this.tag = str;
                this.screenName = fragmentDelegate != null ? fragmentDelegate.getScreenName() : str2;
                if (dialogPriority != null) {
                    this.priority = dialogPriority.ordinal();
                }
                this.screenObject = obj;
                return;
            }
            throw new IllegalArgumentException("Screen request " + screenType.name() + " requires fragment");
        }
    }

    static {
        Class<OverlayActivityImpl> cls = OverlayActivityImpl.class;
        Class<DialogActivityImpl> cls2 = DialogActivityImpl.class;
        HashMap<ScreenType, Class<?>[]> hashMap = new HashMap<>();
        mapScreenRequestToActivityClass = hashMap;
        Class[] clsArr = {BaseActivityImpl.class, BaseActivityImplSensor.class, BaseActivityImplPortrait.class, BaseActivityImplLandscape.class};
        Class[] clsArr2 = {ModalActivityImpl.class, ModalActivityImplSensor.class, ModalActivityImplPortrait.class, ModalActivityImplLandscape.class};
        Class[] clsArr3 = {cls2, cls2, cls2, cls2};
        Class[] clsArr4 = {cls, cls, cls, cls};
        int length = FragmentDelegate.ScreenOrientation.values().length;
        if (4 == length && 4 == length) {
            hashMap.put(ScreenType.TOP_LEVEL, clsArr);
            hashMap.put(ScreenType.PRIMARY, clsArr);
            hashMap.put(ScreenType.MODAL, clsArr2);
            hashMap.put(ScreenType.OVERLAY, clsArr4);
            hashMap.put(ScreenType.DIALOG, clsArr3);
            return;
        }
        throw new RuntimeException("Mismatch between ScreenOrientation number of values and size of arrays (arrays size should be " + length + ")");
    }

    public static void checkUniqueCustomFragmentTag(@Nullable Fragment fragment) {
        if (Configuration.isInternalBuild() && fragment != null && fragment.getTag() == null && (fragment instanceof FragmentTagDelegate) && "".equals(((FragmentTagDelegate) fragment).getUniqueCustomFragmentTag())) {
            Throwable th2 = new Throwable();
            th2.printStackTrace();
            StringWriter stringWriter = new StringWriter();
            th2.printStackTrace(new PrintWriter(stringWriter));
            PlatformApplication instance = PlatformApplication.getInstance();
            instance.showDeveloperWarning("Empty String from getUniqueCustomFragmentTag() " + fragment.getClass().getName(), "Navigator", stringWriter.toString());
        }
    }

    public static synchronized String createActivityId() {
        String str;
        synchronized (NavigatorUtils.class) {
            str = "Act" + generatedId(LAST_GENERATED_ACTIVITY_ID);
        }
        return str;
    }

    /* access modifiers changed from: private */
    @Nullable
    public static synchronized String createFragmentTag(@Nullable Fragment fragment) {
        String str;
        synchronized (NavigatorUtils.class) {
            str = null;
            if (fragment instanceof FragmentTagDelegate) {
                str = ((FragmentTagDelegate) fragment).getUniqueCustomFragmentTag();
            }
            if (TextUtils.isEmpty(str)) {
                str = "Frg" + generatedId(LAST_GENERATED_FRAGMENT_ID);
            }
        }
        return str;
    }

    public static synchronized long generatedId(String str) {
        long j10;
        synchronized (NavigatorUtils.class) {
            SharedPreferences sharedPreferences = getSharedPreferences();
            j10 = sharedPreferences.getLong(str, 0) + 1;
            sharedPreferences.edit().putLong(str, j10).apply();
        }
        return j10;
    }

    public static Intent getNewActivityIntent(@NonNull Activity activity, @NonNull ScreenData screenData, @NonNull FragmentDelegate.ScreenOrientation screenOrientation, boolean z10, @Nullable Bundle bundle) {
        ScreenType type = screenData.getType();
        Class[] clsArr = (Class[]) mapScreenRequestToActivityClass.get(type);
        if (clsArr != null) {
            Class b10 = screenData.activityClass;
            if (b10 == null) {
                b10 = clsArr[screenOrientation.ordinal()];
            }
            Intent intent = new Intent(activity, b10);
            intent.putExtras(NavigatorBundleUtils.setScreenDataInfo(bundle, screenData));
            if (z10) {
                intent.addFlags(335544320);
            }
            return intent;
        }
        throw new IllegalArgumentException("Type " + type.name() + "should not open new activity");
    }

    private static SharedPreferences getSharedPreferences() {
        Context applicationContext = PlatformApplication.getInstance().getApplicationContext();
        return applicationContext.getSharedPreferences(applicationContext.getPackageName() + "NavigatorUtils", 0);
    }

    @Nullable
    public static String getTagFromFragment(@Nullable Fragment fragment) {
        if (fragment == null) {
            return null;
        }
        String tag = fragment.getTag();
        if (tag != null || !(fragment instanceof FragmentTagDelegate)) {
            return tag;
        }
        return ((FragmentTagDelegate) fragment).getUniqueCustomFragmentTag();
    }

    public static class FragmentsToDataMap extends ArrayList<d<WeakReference<Fragment>, Object>> {
        static final long serialVersionUID = 1;

        @Nullable
        private String getFragmentTag(@NonNull d<WeakReference<Fragment>, Object> dVar) {
            F f10 = dVar.f4668a;
            if (f10 != null) {
                return NavigatorUtils.getTagFromFragment((Fragment) ((WeakReference) f10).get());
            }
            return null;
        }

        public void addData(Fragment fragment, Object obj) {
            add(new d(new WeakReference(fragment), obj));
        }

        @Nullable
        public Object getDataForFragment(@Nullable Fragment fragment) {
            if (fragment == null) {
                return null;
            }
            Iterator it = iterator();
            while (it.hasNext()) {
                d dVar = (d) it.next();
                F f10 = dVar.f4668a;
                if (f10 != null && fragment == ((WeakReference) f10).get()) {
                    return dVar.f4669b;
                }
            }
            return null;
        }

        public void removeDataForFragment(@Nullable Fragment fragment) {
            Iterator it = iterator();
            while (it.hasNext()) {
                F f10 = ((d) it.next()).f4668a;
                if (f10 != null && fragment == ((WeakReference) f10).get()) {
                    it.remove();
                }
            }
        }

        public void removeDataForTag(@Nullable String str) {
            if (str != null) {
                Iterator it = iterator();
                while (it.hasNext()) {
                    if (str.equals(getFragmentTag((d) it.next()))) {
                        it.remove();
                    }
                }
            }
        }

        public void removeInvalidFragments() {
            Iterator it = iterator();
            while (it.hasNext()) {
                F f10 = ((d) it.next()).f4668a;
                if (f10 != null && ((WeakReference) f10).get() == null) {
                    it.remove();
                }
            }
        }

        @Nullable
        public Object getDataForFragment(@Nullable String str) {
            if (str == null) {
                return null;
            }
            Iterator it = iterator();
            while (it.hasNext()) {
                d dVar = (d) it.next();
                if (str.equals(getFragmentTag(dVar))) {
                    return dVar.f4669b;
                }
            }
            return null;
        }
    }
}
