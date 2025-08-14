package com.google.android.play.core.review.testing;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.annotation.NonNull;
import com.google.android.play.core.review.ReviewException;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.ReviewManager;
import com.google.android.play.core.tasks.Task;
import com.google.android.play.core.tasks.Tasks;

public class FakeReviewManager implements ReviewManager {
    private final Context zza;
    private ReviewInfo zzb;

    public FakeReviewManager(Context context) {
        this.zza = context;
    }

    @NonNull
    public Task<Void> launchReviewFlow(@NonNull Activity activity, @NonNull ReviewInfo reviewInfo) {
        if (reviewInfo != this.zzb) {
            return Tasks.zza(new ReviewException(-2));
        }
        return Tasks.zzb((Object) null);
    }

    @NonNull
    public Task<ReviewInfo> requestReviewFlow() {
        int i10;
        Context context = this.zza;
        Intent intent = new Intent();
        if (Build.VERSION.SDK_INT >= 23) {
            i10 = 67108864;
        } else {
            i10 = 0;
        }
        ReviewInfo zzc = ReviewInfo.zzc(PendingIntent.getBroadcast(context, 0, intent, i10), false);
        this.zzb = zzc;
        return Tasks.zzb(zzc);
    }
}
