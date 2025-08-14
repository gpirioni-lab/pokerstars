package com.sumsub.sns.core.android;

import android.app.Activity;
import android.content.DialogInterface;
import androidx.appcompat.app.c;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.sumsub.sns.core.common.h;
import dh.d;
import dh.e;
import dh.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJP\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¨\u0006\u0010"}, d2 = {"Lcom/sumsub/sns/core/android/b;", "", "Landroid/app/Activity;", "activity", "", "message", "settingsButton", "cancelButton", "Lkotlin/Function0;", "", "onCancelCallback", "onPositiveCallback", "Landroidx/appcompat/app/c;", "a", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b f33405a = new b();

    private b() {
    }

    public static /* synthetic */ c a(b bVar, Activity activity, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Function0 function0, Function0 function02, int i10, Object obj) {
        return bVar.a(activity, charSequence, charSequence2, charSequence3, (i10 & 16) != 0 ? null : function0, (i10 & 32) != 0 ? null : function02);
    }

    @NotNull
    public final c a(@NotNull Activity activity, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Function0<Unit> function0, Function0<Unit> function02) {
        return new MaterialAlertDialogBuilder(activity).setMessage(charSequence).setNegativeButton(charSequence3, (DialogInterface.OnClickListener) new d(function0)).setPositiveButton(charSequence2, (DialogInterface.OnClickListener) new e(function02, activity)).setOnCancelListener((DialogInterface.OnCancelListener) new f(function0)).create();
    }

    /* access modifiers changed from: private */
    public static final void a(Function0 function0, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* access modifiers changed from: private */
    public static final void a(Function0 function0, Activity activity, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        if (function0 != null) {
            function0.invoke();
        } else {
            h.a(activity);
        }
    }

    /* access modifiers changed from: private */
    public static final void a(Function0 function0, DialogInterface dialogInterface) {
        dialogInterface.dismiss();
        if (function0 != null) {
            function0.invoke();
        }
    }
}
