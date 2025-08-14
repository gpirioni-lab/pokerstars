package com.urbanairship.util;

import android.content.SharedPreferences;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;

public class NotificationIdGenerator {

    /* renamed from: a  reason: collision with root package name */
    private static int f38040a = 1000;

    /* renamed from: b  reason: collision with root package name */
    private static int f38041b = 40;

    private static int a(String str, int i10) {
        return b().getInt(str, i10);
    }

    private static SharedPreferences b() {
        return UAirship.getApplicationContext().getSharedPreferences("com.urbanairship.notificationidgenerator", 0);
    }

    private static void c(String str, int i10) {
        SharedPreferences.Editor edit = b().edit();
        edit.putInt(str, i10);
        edit.apply();
    }

    public static int getRange() {
        return f38041b;
    }

    public static int getStart() {
        return f38040a;
    }

    public static int nextID() {
        int a10 = a("count", f38040a) + 1;
        if (a10 < f38040a + f38041b) {
            UALog.v("Incrementing notification ID count", new Object[0]);
            c("count", a10);
        } else {
            UALog.v("Resetting notification ID count", new Object[0]);
            c("count", f38040a);
        }
        UALog.v("Notification ID: %s", Integer.valueOf(a10));
        return a10;
    }

    public static void setRange(int i10) {
        if (i10 > 50) {
            UALog.e("The maximum number of notifications allowed is %s. Limiting alert id range to conform.", 50);
            i10 = 50;
        }
        c("count", f38040a);
        f38041b = i10;
    }

    public static void setStart(int i10) {
        c("count", i10);
        f38040a = i10;
    }
}
