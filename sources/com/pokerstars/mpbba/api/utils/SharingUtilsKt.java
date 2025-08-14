package com.pokerstars.mpbba.api.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import org.jetbrains.annotations.NotNull;

public final class SharingUtilsKt {
    public static final void shareImageWithText(@NotNull Activity activity, @NotNull Context context, @NotNull File file, @NotNull String str, @NotNull String str2) {
        File file2 = new File(file + "/" + str);
        String packageName = context.getPackageName();
        Uri uriForFile = FileProvider.getUriForFile(context, packageName + ".srv_provider", file2);
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", str2);
        intent.putExtra("android.intent.extra.STREAM", uriForFile);
        intent.addFlags(1);
        intent.setType("image/*");
        activity.startActivity(Intent.createChooser(intent, (CharSequence) null));
    }
}
