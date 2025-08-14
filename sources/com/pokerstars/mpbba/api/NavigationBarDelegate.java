package com.pokerstars.mpbba.api;

import android.view.View;
import androidx.annotation.Nullable;
import java.util.List;

public interface NavigationBarDelegate {
    public static final NavigationBarDelegate BASIC_NAVIGATION_BA_BAR_DELEGATE = new BasicNavigationBarDelegate();

    public static class BasicNavigationBarDelegate implements NavigationBarDelegate {
        public /* synthetic */ List getLeftButtons() {
            return e.a(this);
        }

        public /* synthetic */ List getRightButtons() {
            return e.b(this);
        }

        public /* synthetic */ String getTitleText() {
            return e.c(this);
        }

        public /* synthetic */ View getTitleView() {
            return e.d(this);
        }
    }

    @Nullable
    List<View> getLeftButtons();

    @Nullable
    List<View> getRightButtons();

    @Nullable
    String getTitleText();

    @Nullable
    View getTitleView();
}
