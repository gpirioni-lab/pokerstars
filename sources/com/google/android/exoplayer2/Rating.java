package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.util.Util;

@Deprecated
public abstract class Rating implements Bundleable {
    public static final Bundleable.Creator<Rating> CREATOR = new d3();
    static final String FIELD_RATING_TYPE = Util.intToStringMaxRadix(0);
    static final int RATING_TYPE_HEART = 0;
    static final int RATING_TYPE_PERCENTAGE = 1;
    static final int RATING_TYPE_STAR = 2;
    static final int RATING_TYPE_THUMB = 3;
    static final int RATING_TYPE_UNSET = -1;
    static final float RATING_UNSET = -1.0f;

    Rating() {
    }

    /* access modifiers changed from: private */
    public static Rating fromBundle(Bundle bundle) {
        int i10 = bundle.getInt(FIELD_RATING_TYPE, -1);
        if (i10 == 0) {
            return HeartRating.CREATOR.fromBundle(bundle);
        }
        if (i10 == 1) {
            return PercentageRating.CREATOR.fromBundle(bundle);
        }
        if (i10 == 2) {
            return StarRating.CREATOR.fromBundle(bundle);
        }
        if (i10 == 3) {
            return ThumbRating.CREATOR.fromBundle(bundle);
        }
        throw new IllegalArgumentException("Unknown RatingType: " + i10);
    }

    public abstract boolean isRated();
}
