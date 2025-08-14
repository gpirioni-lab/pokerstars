package com.urbanairship.push;

import android.content.Context;
import androidx.core.util.a;
import com.urbanairship.permission.PermissionsActivity;
import com.urbanairship.push.f;

public final /* synthetic */ class e implements f.c {
    public final void a(Context context, String str, a aVar) {
        PermissionsActivity.requestPermission(context, str, aVar);
    }
}
