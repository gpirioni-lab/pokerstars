package s9;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;

public class a {
    public static boolean a(Context context) {
        return ((AccessibilityManager) context.getSystemService("accessibility")).isTouchExplorationEnabled();
    }
}
