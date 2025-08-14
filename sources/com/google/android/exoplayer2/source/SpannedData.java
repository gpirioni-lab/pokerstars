package com.google.android.exoplayer2.source;

import android.util.SparseArray;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Consumer;

@Deprecated
final class SpannedData<V> {
    private int memoizedReadIndex;
    private final Consumer<V> removeCallback;
    private final SparseArray<V> spans;

    public SpannedData() {
        this(new a0());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$0(Object obj) {
    }

    public void appendSpan(int i10, V v10) {
        boolean z10;
        boolean z11 = false;
        if (this.memoizedReadIndex == -1) {
            if (this.spans.size() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            Assertions.checkState(z10);
            this.memoizedReadIndex = 0;
        }
        if (this.spans.size() > 0) {
            SparseArray<V> sparseArray = this.spans;
            int keyAt = sparseArray.keyAt(sparseArray.size() - 1);
            if (i10 >= keyAt) {
                z11 = true;
            }
            Assertions.checkArgument(z11);
            if (keyAt == i10) {
                Consumer<V> consumer = this.removeCallback;
                SparseArray<V> sparseArray2 = this.spans;
                consumer.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.spans.append(i10, v10);
    }

    public void clear() {
        for (int i10 = 0; i10 < this.spans.size(); i10++) {
            this.removeCallback.accept(this.spans.valueAt(i10));
        }
        this.memoizedReadIndex = -1;
        this.spans.clear();
    }

    public void discardFrom(int i10) {
        int i11;
        int size = this.spans.size() - 1;
        while (size >= 0 && i10 < this.spans.keyAt(size)) {
            this.removeCallback.accept(this.spans.valueAt(size));
            this.spans.removeAt(size);
            size--;
        }
        if (this.spans.size() > 0) {
            i11 = Math.min(this.memoizedReadIndex, this.spans.size() - 1);
        } else {
            i11 = -1;
        }
        this.memoizedReadIndex = i11;
    }

    public void discardTo(int i10) {
        int i11 = 0;
        while (i11 < this.spans.size() - 1) {
            int i12 = i11 + 1;
            if (i10 >= this.spans.keyAt(i12)) {
                this.removeCallback.accept(this.spans.valueAt(i11));
                this.spans.removeAt(i11);
                int i13 = this.memoizedReadIndex;
                if (i13 > 0) {
                    this.memoizedReadIndex = i13 - 1;
                }
                i11 = i12;
            } else {
                return;
            }
        }
    }

    public V get(int i10) {
        if (this.memoizedReadIndex == -1) {
            this.memoizedReadIndex = 0;
        }
        while (true) {
            int i11 = this.memoizedReadIndex;
            if (i11 > 0 && i10 < this.spans.keyAt(i11)) {
                this.memoizedReadIndex--;
            }
        }
        while (this.memoizedReadIndex < this.spans.size() - 1 && i10 >= this.spans.keyAt(this.memoizedReadIndex + 1)) {
            this.memoizedReadIndex++;
        }
        return this.spans.valueAt(this.memoizedReadIndex);
    }

    public V getEndValue() {
        SparseArray<V> sparseArray = this.spans;
        return sparseArray.valueAt(sparseArray.size() - 1);
    }

    public boolean isEmpty() {
        return this.spans.size() == 0;
    }

    public SpannedData(Consumer<V> consumer) {
        this.spans = new SparseArray<>();
        this.removeCallback = consumer;
        this.memoizedReadIndex = -1;
    }
}
