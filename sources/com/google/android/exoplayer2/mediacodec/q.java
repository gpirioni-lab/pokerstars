package com.google.android.exoplayer2.mediacodec;

import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import java.util.Comparator;

public final /* synthetic */ class q implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaCodecUtil.ScoreProvider f16773a;

    public /* synthetic */ q(MediaCodecUtil.ScoreProvider scoreProvider) {
        this.f16773a = scoreProvider;
    }

    public final int compare(Object obj, Object obj2) {
        return MediaCodecUtil.lambda$sortByScore$3(this.f16773a, obj, obj2);
    }
}
