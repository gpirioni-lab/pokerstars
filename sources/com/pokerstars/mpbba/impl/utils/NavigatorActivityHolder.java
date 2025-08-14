package com.pokerstars.mpbba.impl.utils;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.impl.NavigatorImpl;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;
import com.pokerstars.mpbba.impl.activities.BaseActivityImpl;
import com.pokerstars.mpbba.impl.activities.FirstNavigatorActivityImpl;
import com.pokerstars.mpbba.impl.utils.NavigatorUtils;
import com.pokerstars.mpsrv.impl.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

public class NavigatorActivityHolder {
    private final NavigatorActivityLifecycleCallbacks appLifecycleTracker = new NavigatorActivityLifecycleCallbacks();
    boolean initDone = false;

    private static class NavigatorActivityLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
        private final HashSet<WeakReference<Activity>> nonDestroyedActivities;
        private final HashMap<String, WeakReference<BaseActivityImpl>> nonDestroyedNavigatorActivities;
        /* access modifiers changed from: private */
        public final HashMap<String, WeakReference<BaseActivityImpl>> resumedActivities;

        private NavigatorActivityLifecycleCallbacks() {
            this.resumedActivities = new HashMap<>();
            this.nonDestroyedNavigatorActivities = new HashMap<>();
            this.nonDestroyedActivities = new HashSet<>();
        }

        private void removeActivity(@NonNull BaseActivityImpl baseActivityImpl) {
            String navigatorActivityId = baseActivityImpl.getNavigatorActivityId();
            Log.log(Log.Level.DEBUG, "NAV", "NavigatorLog removeActivity() %s", navigatorActivityId);
            this.resumedActivities.remove(navigatorActivityId);
        }

        public void clear() {
            this.resumedActivities.clear();
        }

        @Nullable
        public BaseActivityImpl getNavigatorActivity(@Nullable String str) {
            WeakReference weakReference = this.nonDestroyedNavigatorActivities.get(str);
            if (weakReference != null) {
                return (BaseActivityImpl) weakReference.get();
            }
            return null;
        }

        @Nullable
        public BaseActivityImpl getResumedActivity(@Nullable String str) {
            WeakReference weakReference = this.resumedActivities.get(str);
            if (weakReference != null) {
                return (BaseActivityImpl) weakReference.get();
            }
            return null;
        }

        public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
            this.nonDestroyedActivities.add(new WeakReference(activity));
        }

        public void onActivityDestroyed(@NonNull Activity activity) {
            Iterator<WeakReference<Activity>> it = this.nonDestroyedActivities.iterator();
            ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                WeakReference next = it.next();
                if (next.get() == activity) {
                    arrayList.add(next);
                }
            }
            this.nonDestroyedActivities.removeAll(arrayList);
            PlatformApplicationImpl.getInstance().onDestroyedExternalActivity(activity);
            if (activity instanceof BaseActivityImpl) {
                this.nonDestroyedNavigatorActivities.remove(((BaseActivityImpl) activity).getNavigatorActivityId());
            }
        }

        public void onActivityPaused(@NonNull Activity activity) {
            if (activity instanceof BaseActivityImpl) {
                removeActivity((BaseActivityImpl) activity);
            } else {
                PlatformApplicationImpl.getInstance().onPauseExternalActivity(activity);
            }
        }

        public void onActivityResumed(@NonNull Activity activity) {
            if (activity instanceof BaseActivityImpl) {
                BaseActivityImpl baseActivityImpl = (BaseActivityImpl) activity;
                String navigatorActivityId = baseActivityImpl.getNavigatorActivityId();
                if (navigatorActivityId != null) {
                    Log.log(Log.Level.DEBUG, "NAV", "NavigatorLog onActivityResumed() %s", navigatorActivityId);
                    this.resumedActivities.put(navigatorActivityId, new WeakReference(baseActivityImpl));
                    this.nonDestroyedNavigatorActivities.put(navigatorActivityId, new WeakReference(baseActivityImpl));
                    return;
                }
                return;
            }
            PlatformApplicationImpl.getInstance().onResumeExternalActivity(activity);
            PlatformApplicationImpl.getInstance().onPauseNonDestroyedActivities(this.nonDestroyedActivities);
        }

        public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
        }

        public void onActivityStarted(@NonNull Activity activity) {
        }

        public void onActivityStopped(@NonNull Activity activity) {
            if (this.nonDestroyedActivities.size() == 1 && activity == this.nonDestroyedActivities.iterator().next().get()) {
                PlatformApplicationImpl.getInstance().onLastActivityStopped(activity);
            }
        }
    }

    private FirstNavigatorActivityImpl getFirstActivity() {
        for (WeakReference weakReference : this.appLifecycleTracker.resumedActivities.values()) {
            BaseActivityImpl baseActivityImpl = (BaseActivityImpl) weakReference.get();
            if (baseActivityImpl instanceof FirstNavigatorActivityImpl) {
                return (FirstNavigatorActivityImpl) baseActivityImpl;
            }
        }
        return null;
    }

    public synchronized void destroy(@NonNull PlatformApplicationImpl platformApplicationImpl) {
        this.appLifecycleTracker.clear();
        platformApplicationImpl.getApplicationInstance().unregisterActivityLifecycleCallbacks(this.appLifecycleTracker);
        this.initDone = false;
    }

    public void doOperationOnCurrentActivity(NavigatorImpl.NavigatorAction navigatorAction, @Nullable NavigatorUtils.ScreenData screenData) {
        BaseActivityImpl currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.doNavigatorOperation(navigatorAction, screenData);
        }
    }

    @Nullable
    public BaseActivityImpl getCurrentActivity() {
        NavigatorScreenNode currentScreen = PlatformApplicationImpl.navigator().getCurrentScreen();
        BaseActivityImpl baseActivityImpl = null;
        if (currentScreen == null) {
            return null;
        }
        NavigatorUtils.ScreenData screenData = currentScreen.getScreenData();
        if (screenData != null) {
            baseActivityImpl = this.appLifecycleTracker.getResumedActivity(screenData.getActivityId());
        }
        if (baseActivityImpl == null) {
            return getFirstActivity();
        }
        return baseActivityImpl;
    }

    public Fragment getFragmentByActivityIdAndFragmentTag(@Nullable String str, @Nullable String str2) {
        BaseActivityImpl navigatorActivity = this.appLifecycleTracker.getNavigatorActivity(str);
        if (navigatorActivity != null) {
            return navigatorActivity.getSupportFragmentManager().n0(str2);
        }
        return null;
    }

    public boolean hasCurrentActivity() {
        return getCurrentActivity() != null;
    }

    public synchronized void init(@NonNull PlatformApplicationImpl platformApplicationImpl) {
        if (!this.initDone) {
            this.initDone = true;
            platformApplicationImpl.getApplicationInstance().registerActivityLifecycleCallbacks(this.appLifecycleTracker);
        }
    }
}
