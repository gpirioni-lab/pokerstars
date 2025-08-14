package androidx.core.view.accessibility;

import android.view.accessibility.AccessibilityManager;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

public final class c {

    @RequiresApi
    static class a {
        static boolean a(AccessibilityManager accessibilityManager, b bVar) {
            return accessibilityManager.addTouchExplorationStateChangeListener(new C0052c(bVar));
        }

        static boolean b(AccessibilityManager accessibilityManager, b bVar) {
            return accessibilityManager.removeTouchExplorationStateChangeListener(new C0052c(bVar));
        }
    }

    public interface b {
        void onTouchExplorationStateChanged(boolean z10);
    }

    @RequiresApi
    /* renamed from: androidx.core.view.accessibility.c$c  reason: collision with other inner class name */
    private static final class C0052c implements AccessibilityManager.TouchExplorationStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final b f4689a;

        C0052c(@NonNull b bVar) {
            this.f4689a = bVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0052c)) {
                return false;
            }
            return this.f4689a.equals(((C0052c) obj).f4689a);
        }

        public int hashCode() {
            return this.f4689a.hashCode();
        }

        public void onTouchExplorationStateChanged(boolean z10) {
            this.f4689a.onTouchExplorationStateChanged(z10);
        }
    }

    public static boolean a(@NonNull AccessibilityManager accessibilityManager, @NonNull b bVar) {
        return a.a(accessibilityManager, bVar);
    }

    public static boolean b(@NonNull AccessibilityManager accessibilityManager, @NonNull b bVar) {
        return a.b(accessibilityManager, bVar);
    }
}
