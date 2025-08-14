package com.google.android.material.sidesheet;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.R;

public class SideSheetDialog extends SheetDialog<SideSheetCallback> {
    private static final int SIDE_SHEET_DIALOG_DEFAULT_THEME_RES = R.style.Theme_Material3_Light_SideSheetDialog;
    private static final int SIDE_SHEET_DIALOG_THEME_ATTR = R.attr.sideSheetDialogTheme;

    public SideSheetDialog(@NonNull Context context) {
        this(context, 0);
    }

    /* access modifiers changed from: package-private */
    public void addSheetCancelOnHideCallback(Sheet<SideSheetCallback> sheet) {
        sheet.addCallback(new SideSheetCallback() {
            public void onSlide(@NonNull View view, float f10) {
            }

            public void onStateChanged(@NonNull View view, int i10) {
                if (i10 == 5) {
                    SideSheetDialog.this.cancel();
                }
            }
        });
    }

    public /* bridge */ /* synthetic */ void cancel() {
        super.cancel();
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Sheet<SideSheetCallback> getBehaviorFromSheet(@NonNull FrameLayout frameLayout) {
        return SideSheetBehavior.from(frameLayout);
    }

    /* access modifiers changed from: package-private */
    public int getDialogId() {
        return R.id.m3_side_sheet;
    }

    /* access modifiers changed from: package-private */
    public int getLayoutResId() {
        return R.layout.m3_side_sheet_dialog;
    }

    /* access modifiers changed from: package-private */
    public int getStateOnStart() {
        return 3;
    }

    public /* bridge */ /* synthetic */ boolean isDismissWithSheetAnimationEnabled() {
        return super.isDismissWithSheetAnimationEnabled();
    }

    public /* bridge */ /* synthetic */ void setCancelable(boolean z10) {
        super.setCancelable(z10);
    }

    public /* bridge */ /* synthetic */ void setCanceledOnTouchOutside(boolean z10) {
        super.setCanceledOnTouchOutside(z10);
    }

    public /* bridge */ /* synthetic */ void setContentView(int i10) {
        super.setContentView(i10);
    }

    public /* bridge */ /* synthetic */ void setDismissWithSheetAnimationEnabled(boolean z10) {
        super.setDismissWithSheetAnimationEnabled(z10);
    }

    public SideSheetDialog(@NonNull Context context, int i10) {
        super(context, i10, SIDE_SHEET_DIALOG_THEME_ATTR, SIDE_SHEET_DIALOG_DEFAULT_THEME_RES);
    }

    @NonNull
    public SideSheetBehavior<? extends View> getBehavior() {
        Sheet behavior = super.getBehavior();
        if (behavior instanceof SideSheetBehavior) {
            return (SideSheetBehavior) behavior;
        }
        throw new IllegalStateException("The view is not associated with SideSheetBehavior");
    }

    public /* bridge */ /* synthetic */ void setContentView(@Nullable View view) {
        super.setContentView(view);
    }

    public /* bridge */ /* synthetic */ void setContentView(@Nullable View view, @Nullable ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
    }
}
