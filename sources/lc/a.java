package lc;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.ngapp.activity.UpdaterActivity;
import gf.n;
import org.jetbrains.annotations.NotNull;

public final class a implements n {
    public void a(@NotNull Activity activity) {
        Intent intent = new Intent(activity.getApplicationContext(), UpdaterActivity.class);
        intent.setFlags(268468224);
        intent.setData(activity.getIntent().getData());
        activity.startActivity(intent);
        activity.setResult(0);
        activity.finish();
        Runtime.getRuntime().exit(0);
    }

    public void b(@NotNull Activity activity, boolean z10) {
        Uri data = activity.getIntent().getData();
        Intent intent = new Intent(activity.getApplicationContext(), UpdaterActivity.class);
        if (z10) {
            intent.setFlags(268468224);
        }
        intent.setData(data);
        activity.startActivity(intent);
    }
}
