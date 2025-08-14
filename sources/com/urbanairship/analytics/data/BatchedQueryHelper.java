package com.urbanairship.analytics.data;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.a;
import java.util.List;

public final class BatchedQueryHelper {
    private BatchedQueryHelper() {
    }

    @VisibleForTesting
    static <T> void a(int i10, @NonNull List<T> list, @NonNull a<List<T>> aVar) {
        if (i10 != 0) {
            int ceil = (int) Math.ceil(((double) list.size()) / ((double) i10));
            for (int i11 = 0; i11 < ceil; i11++) {
                int i12 = i11 * i10;
                aVar.accept(list.subList(i12, Math.min(list.size() - i12, i10) + i12));
            }
            return;
        }
        throw new IllegalArgumentException("Failed to run batched! 'batchSize' must be greater than zero.");
    }

    public static <T> void runBatched(@NonNull List<T> list, @NonNull a<List<T>> aVar) {
        a(999, list, aVar);
    }
}
