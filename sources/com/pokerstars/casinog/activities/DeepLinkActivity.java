package com.pokerstars.casinog.activities;

import android.app.ActivityManager;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import androidx.lifecycle.k0;
import androidx.lifecycle.m;
import com.pokerstars.mf.g3;
import ff.a;
import gf.n;
import ld.f0;

public class DeepLinkActivity extends d {
    @Nullable
    private Uri s() {
        Intent intent = getIntent();
        if (intent != null) {
            return intent.getData();
        }
        return null;
    }

    private void t(boolean z10) {
        n n10 = a.c().n();
        if (n10 != null) {
            n10.b(this, z10);
        }
    }

    private static boolean u() {
        s activity;
        int i10;
        Fragment p10 = g3.p(g3.o());
        if (p10 == null || (activity = p10.getActivity()) == null) {
            return false;
        }
        int taskId = activity.getTaskId();
        Object systemService = activity.getSystemService("activity");
        if (!(systemService instanceof ActivityManager)) {
            return false;
        }
        for (ActivityManager.AppTask next : ((ActivityManager) systemService).getAppTasks()) {
            ActivityManager.RecentTaskInfo taskInfo = next.getTaskInfo();
            if (taskInfo != null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    i10 = taskInfo.taskId;
                } else {
                    i10 = taskInfo.persistentId;
                }
                if (i10 == taskId) {
                    next.moveToFront();
                    return true;
                }
            }
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Uri s10 = s();
        if (s10 == null || !f0.p0()) {
            t(true);
        } else {
            f0.A0().F1(s10, (Fragment) null);
            if (k0.l().getLifecycle().b() == m.b.CREATED) {
                if (u()) {
                    f0.A0().y1();
                } else {
                    t(false);
                }
            }
        }
        finish();
    }
}
