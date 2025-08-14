package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.Format;
import com.google.common.base.Predicate;

public final /* synthetic */ class f implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DefaultTrackSelector f16971a;

    public /* synthetic */ f(DefaultTrackSelector defaultTrackSelector) {
        this.f16971a = defaultTrackSelector;
    }

    public final boolean apply(Object obj) {
        return this.f16971a.isAudioFormatWithinAudioChannelCountConstraints((Format) obj);
    }
}
