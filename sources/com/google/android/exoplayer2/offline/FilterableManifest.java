package com.google.android.exoplayer2.offline;

import java.util.List;

@Deprecated
public interface FilterableManifest<T> {
    T copy(List<StreamKey> list);
}
