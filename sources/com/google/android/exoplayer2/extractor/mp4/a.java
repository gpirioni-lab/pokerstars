package com.google.android.exoplayer2.extractor.mp4;

import com.google.common.base.Function;

public final /* synthetic */ class a implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FragmentedMp4Extractor f16686a;

    public /* synthetic */ a(FragmentedMp4Extractor fragmentedMp4Extractor) {
        this.f16686a = fragmentedMp4Extractor;
    }

    public final Object apply(Object obj) {
        return this.f16686a.modifyTrack((Track) obj);
    }
}
