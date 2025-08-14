package s9;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

public class u0 {
    public static void a(Activity activity) {
        if (activity != null) {
            View currentFocus = activity.getCurrentFocus();
            if (currentFocus == null) {
                activity.getWindow().setSoftInputMode(2);
            } else {
                ((InputMethodManager) activity.getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
            }
        }
    }
}
