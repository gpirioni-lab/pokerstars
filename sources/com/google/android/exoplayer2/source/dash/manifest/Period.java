package com.google.android.exoplayer2.source.dash.manifest;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

@Deprecated
public class Period {
    public final List<AdaptationSet> adaptationSets;
    @Nullable
    public final Descriptor assetIdentifier;
    public final List<EventStream> eventStreams;
    @Nullable

    /* renamed from: id  reason: collision with root package name */
    public final String f16895id;
    public final long startMs;

    public Period(@Nullable String str, long j10, List<AdaptationSet> list) {
        this(str, j10, list, Collections.emptyList(), (Descriptor) null);
    }

    public int getAdaptationSetIndex(int i10) {
        int size = this.adaptationSets.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.adaptationSets.get(i11).type == i10) {
                return i11;
            }
        }
        return -1;
    }

    public Period(@Nullable String str, long j10, List<AdaptationSet> list, List<EventStream> list2) {
        this(str, j10, list, list2, (Descriptor) null);
    }

    public Period(@Nullable String str, long j10, List<AdaptationSet> list, List<EventStream> list2, @Nullable Descriptor descriptor) {
        this.f16895id = str;
        this.startMs = j10;
        this.adaptationSets = Collections.unmodifiableList(list);
        this.eventStreams = Collections.unmodifiableList(list2);
        this.assetIdentifier = descriptor;
    }
}
