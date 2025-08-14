package com.google.android.play.core.review;

import com.google.android.play.core.review.model.zza;
import com.google.android.play.core.tasks.zzj;
import java.util.Locale;

public class ReviewException extends zzj {
    private final int zza;

    public ReviewException(int i10) {
        super(String.format(Locale.getDefault(), "Review Error(%d): %s", new Object[]{Integer.valueOf(i10), zza.zza(i10)}));
        this.zza = i10;
    }

    public int getErrorCode() {
        return this.zza;
    }
}
