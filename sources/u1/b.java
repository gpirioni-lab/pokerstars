package u1;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public interface b extends MenuItem {
    @Nullable
    androidx.core.view.b a();

    @NonNull
    b b(@Nullable androidx.core.view.b bVar);

    boolean collapseActionView();

    boolean expandActionView();

    @Nullable
    View getActionView();

    int getAlphabeticModifiers();

    @Nullable
    CharSequence getContentDescription();

    @Nullable
    ColorStateList getIconTintList();

    @Nullable
    PorterDuff.Mode getIconTintMode();

    int getNumericModifiers();

    @Nullable
    CharSequence getTooltipText();

    boolean isActionViewExpanded();

    @NonNull
    MenuItem setActionView(int i10);

    @NonNull
    MenuItem setActionView(@Nullable View view);

    @NonNull
    MenuItem setAlphabeticShortcut(char c10, int i10);

    @NonNull
    b setContentDescription(@Nullable CharSequence charSequence);

    @NonNull
    MenuItem setIconTintList(@Nullable ColorStateList colorStateList);

    @NonNull
    MenuItem setIconTintMode(@Nullable PorterDuff.Mode mode);

    @NonNull
    MenuItem setNumericShortcut(char c10, int i10);

    @NonNull
    MenuItem setShortcut(char c10, char c11, int i10, int i11);

    void setShowAsAction(int i10);

    @NonNull
    MenuItem setShowAsActionFlags(int i10);

    @NonNull
    b setTooltipText(@Nullable CharSequence charSequence);
}
