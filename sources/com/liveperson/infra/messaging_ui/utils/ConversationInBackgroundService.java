package com.liveperson.infra.messaging_ui.utils;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import r7.a;
import sa.n0;
import u7.c;
import w7.b;

public class ConversationInBackgroundService extends Service {

    /* renamed from: a  reason: collision with root package name */
    private String f18333a;

    private void a(String str) {
        b.e().j("hide_closed_conversations", str);
        n0.b().a().f28010a.d(str);
        n0.b().a().q(str);
    }

    @Nullable
    public IBinder onBind(Intent intent) {
        return null;
    }

    public void onDestroy() {
        super.onDestroy();
        c.f17176a.a("ConversationInBackgroundService", "ConversationInBackground Service Destroyed");
    }

    public int onStartCommand(Intent intent, int i10, int i11) {
        c.f17176a.a("ConversationInBackgroundService", "ConversationInBackground Service Started");
        this.f18333a = intent.getStringExtra("bundle_brand_id");
        return 2;
    }

    public void onTaskRemoved(Intent intent) {
        c.f17176a.a("ConversationInBackgroundService", "ConversationInBackground Service killed");
        try {
            if (!TextUtils.isEmpty(this.f18333a)) {
                a(this.f18333a);
            }
            stopSelf();
        } catch (Exception unused) {
            c.f17176a.d("ConversationInBackgroundService", a.ERR_00000109, "Failed to clear conversation data on app kill");
        }
    }
}
