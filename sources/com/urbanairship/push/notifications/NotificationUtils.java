package com.urbanairship.push.notifications;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.AirshipExecutors;
import com.urbanairship.UALog;
import com.urbanairship.util.ImageUtils;
import java.net.URL;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class NotificationUtils {

    class a implements Callable<Bitmap> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f37689a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ URL f37690b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f37691c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f37692d;

        a(Context context, URL url, int i10, int i11) {
            this.f37689a = context;
            this.f37690b = url;
            this.f37691c = i10;
            this.f37692d = i11;
        }

        @Nullable
        /* renamed from: a */
        public Bitmap call() throws Exception {
            return ImageUtils.fetchScaledBitmap(this.f37689a, this.f37690b, this.f37691c, this.f37692d);
        }
    }

    @Nullable
    public static Bitmap fetchBigImage(@NonNull Context context, @NonNull URL url) {
        UALog.d("Fetching notification image at URL: %s", url);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        Future submit = AirshipExecutors.threadPoolExecutor().submit(new a(context, url, (int) (((double) Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels)) * 0.75d), (int) TypedValue.applyDimension(1, 240.0f, displayMetrics)));
        try {
            return (Bitmap) submit.get(7, TimeUnit.SECONDS);
        } catch (InterruptedException | ExecutionException e10) {
            UALog.e("Failed to create big picture style, unable to fetch image: %s", e10);
            return null;
        } catch (TimeoutException unused) {
            submit.cancel(true);
            UALog.e("Big picture took longer than %s seconds to fetch.", 7L);
            return null;
        }
    }
}
