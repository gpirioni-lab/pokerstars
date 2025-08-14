package s9;

import android.content.Intent;
import android.os.Bundle;
import com.liveperson.infra.i;
import p2.a;
import u7.c;

public class a0 {
    public static void a(String str) {
        try {
            a.b(i.instance.getApplicationContext()).d(new Intent(str));
        } catch (Exception e10) {
            c cVar = c.f17176a;
            r7.a aVar = r7.a.ERR_00000023;
            cVar.e("LocalBroadcast", aVar, "Failed to send broadcast with action: " + str + ". And Reason is: ", e10);
        }
    }

    public static void b(String str, Bundle bundle) {
        Intent intent = new Intent(str);
        intent.putExtras(bundle);
        try {
            a.b(i.instance.getApplicationContext()).d(intent);
        } catch (Exception e10) {
            c cVar = c.f17176a;
            r7.a aVar = r7.a.ERR_00000024;
            cVar.e("LocalBroadcast", aVar, "Failed to send broadcast with action: " + str + " and bundle: " + cVar.m(bundle.toString()) + ". And Reason is: ", e10);
        }
    }
}
