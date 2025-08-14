package com.google.android.exoplayer2.ui;

import com.google.android.exoplayer2.ui.TrackSelectionView;
import java.util.Comparator;

public final /* synthetic */ class k0 implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Comparator f17002a;

    public /* synthetic */ k0(Comparator comparator) {
        this.f17002a = comparator;
    }

    public final int compare(Object obj, Object obj2) {
        return this.f17002a.compare(((TrackSelectionView.TrackInfo) obj).getFormat(), ((TrackSelectionView.TrackInfo) obj2).getFormat());
    }
}
