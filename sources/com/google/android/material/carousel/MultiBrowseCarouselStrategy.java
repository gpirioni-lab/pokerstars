package com.google.android.material.carousel;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R;
import com.google.android.material.carousel.KeylineState;
import v1.a;

public final class MultiBrowseCarouselStrategy extends CarouselStrategy {
    private static final int[] MEDIUM_COUNTS = {1, 0};
    private static final int[] MEDIUM_COUNTS_COMPACT = {0};
    private static final float MEDIUM_ITEM_FLEX_PERCENTAGE = 0.1f;
    private static final int[] SMALL_COUNTS = {1};
    private final boolean forceCompactArrangement;

    @VisibleForTesting
    static final class Arrangement {
        final float cost;
        final int largeCount;
        float largeSize;
        final int mediumCount;
        float mediumSize;
        final int priority;
        final int smallCount;
        float smallSize;

        Arrangement(int i10, float f10, float f11, float f12, int i11, float f13, int i12, float f14, int i13, float f15) {
            this.priority = i10;
            this.smallSize = a.a(f10, f11, f12);
            this.smallCount = i11;
            this.mediumSize = f13;
            this.mediumCount = i12;
            this.largeSize = f14;
            this.largeCount = i13;
            fit(f15, f11, f12, f14);
            this.cost = cost(f14);
        }

        private float calculateLargeSize(float f10, int i10, float f11, int i11, int i12) {
            if (i10 <= 0) {
                f11 = 0.0f;
            }
            float f12 = ((float) i11) / 2.0f;
            return (f10 - ((((float) i10) + f12) * f11)) / (((float) i12) + f12);
        }

        private float cost(float f10) {
            if (!isValid()) {
                return Float.MAX_VALUE;
            }
            return Math.abs(f10 - this.largeSize) * ((float) this.priority);
        }

        private void fit(float f10, float f11, float f12, float f13) {
            float space = f10 - getSpace();
            int i10 = this.smallCount;
            if (i10 > 0 && space > 0.0f) {
                float f14 = this.smallSize;
                this.smallSize = f14 + Math.min(space / ((float) i10), f12 - f14);
            } else if (i10 > 0 && space < 0.0f) {
                float f15 = this.smallSize;
                this.smallSize = f15 + Math.max(space / ((float) i10), f11 - f15);
            }
            float calculateLargeSize = calculateLargeSize(f10, this.smallCount, this.smallSize, this.mediumCount, this.largeCount);
            this.largeSize = calculateLargeSize;
            float f16 = (this.smallSize + calculateLargeSize) / 2.0f;
            this.mediumSize = f16;
            int i11 = this.mediumCount;
            if (i11 > 0 && calculateLargeSize != f13) {
                float f17 = (f13 - calculateLargeSize) * ((float) this.largeCount);
                float min = Math.min(Math.abs(f17), f16 * 0.1f * ((float) i11));
                if (f17 > 0.0f) {
                    this.mediumSize -= min / ((float) this.mediumCount);
                    this.largeSize += min / ((float) this.largeCount);
                    return;
                }
                this.mediumSize += min / ((float) this.mediumCount);
                this.largeSize -= min / ((float) this.largeCount);
            }
        }

        private float getSpace() {
            return (this.largeSize * ((float) this.largeCount)) + (this.mediumSize * ((float) this.mediumCount)) + (this.smallSize * ((float) this.smallCount));
        }

        private boolean isValid() {
            int i10 = this.largeCount;
            if (i10 > 0 && this.smallCount > 0 && this.mediumCount > 0) {
                float f10 = this.largeSize;
                float f11 = this.mediumSize;
                if (f10 <= f11 || f11 <= this.smallSize) {
                    return false;
                }
                return true;
            } else if (i10 <= 0 || this.smallCount <= 0 || this.largeSize > this.smallSize) {
                return true;
            } else {
                return false;
            }
        }

        @NonNull
        public String toString() {
            return "Arrangement [priority=" + this.priority + ", smallCount=" + this.smallCount + ", smallSize=" + this.smallSize + ", mediumCount=" + this.mediumCount + ", mediumSize=" + this.mediumSize + ", largeCount=" + this.largeCount + ", largeSize=" + this.largeSize + ", cost=" + this.cost + "]";
        }
    }

    public MultiBrowseCarouselStrategy() {
        this(false);
    }

    private static Arrangement findLowestCostArrangement(float f10, float f11, float f12, float f13, int[] iArr, float f14, int[] iArr2, float f15, int[] iArr3) {
        int[] iArr4 = iArr;
        int[] iArr5 = iArr2;
        int i10 = 1;
        Arrangement arrangement = null;
        for (int i11 : iArr3) {
            int length = iArr5.length;
            int i12 = 0;
            while (i12 < length) {
                int i13 = iArr5[i12];
                int length2 = iArr4.length;
                int i14 = 0;
                while (i14 < length2) {
                    Arrangement arrangement2 = r8;
                    int i15 = i14;
                    int i16 = length2;
                    int i17 = i12;
                    int i18 = length;
                    Arrangement arrangement3 = new Arrangement(i10, f11, f12, f13, iArr4[i14], f14, i13, f15, i11, f10);
                    if (arrangement == null || arrangement2.cost < arrangement.cost) {
                        if (arrangement2.cost == 0.0f) {
                            return arrangement2;
                        }
                        arrangement = arrangement2;
                    }
                    i10++;
                    i14 = i15 + 1;
                    length2 = i16;
                    i12 = i17;
                    length = i18;
                }
                int i19 = length;
                i12++;
            }
        }
        return arrangement;
    }

    private float getExtraSmallSize(@NonNull Context context) {
        return context.getResources().getDimension(R.dimen.m3_carousel_gone_size);
    }

    private float getSmallSizeMax(@NonNull Context context) {
        return context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_max);
    }

    private float getSmallSizeMin(@NonNull Context context) {
        return context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_min);
    }

    private static int maxValue(int[] iArr) {
        int i10 = Integer.MIN_VALUE;
        for (int i11 : iArr) {
            if (i11 > i10) {
                i10 = i11;
            }
        }
        return i10;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public KeylineState onFirstChildMeasuredWithMargins(@NonNull Carousel carousel, @NonNull View view) {
        int[] iArr;
        float f10;
        float containerWidth = (float) carousel.getContainerWidth();
        RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
        float f11 = (float) (qVar.leftMargin + qVar.rightMargin);
        float smallSizeMin = getSmallSizeMin(view.getContext()) + f11;
        float smallSizeMax = getSmallSizeMax(view.getContext()) + f11;
        float measuredWidth = (float) view.getMeasuredWidth();
        float min = Math.min(measuredWidth + f11, containerWidth);
        float a10 = a.a((measuredWidth / 3.0f) + f11, getSmallSizeMin(view.getContext()) + f11, getSmallSizeMax(view.getContext()) + f11);
        float f12 = (min + a10) / 2.0f;
        int[] iArr2 = SMALL_COUNTS;
        if (this.forceCompactArrangement) {
            iArr = MEDIUM_COUNTS_COMPACT;
        } else {
            iArr = MEDIUM_COUNTS;
        }
        int max = (int) Math.max(1.0d, Math.floor((double) (((containerWidth - (((float) maxValue(iArr)) * f12)) - (((float) maxValue(iArr2)) * smallSizeMax)) / min)));
        int ceil = (int) Math.ceil((double) (containerWidth / min));
        int i10 = (ceil - max) + 1;
        int[] iArr3 = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr3[i11] = ceil - i11;
        }
        Arrangement findLowestCostArrangement = findLowestCostArrangement(containerWidth, a10, smallSizeMin, smallSizeMax, iArr2, f12, iArr, min, iArr3);
        float extraSmallSize = getExtraSmallSize(view.getContext()) + f11;
        float f13 = extraSmallSize / 2.0f;
        float f14 = 0.0f - f13;
        float f15 = (findLowestCostArrangement.largeSize / 2.0f) + 0.0f;
        float f16 = findLowestCostArrangement.largeSize;
        float max2 = f15 + (((float) Math.max(0, findLowestCostArrangement.largeCount - 1)) * f16);
        float f17 = (f16 / 2.0f) + max2;
        int i12 = findLowestCostArrangement.mediumCount;
        if (i12 > 0) {
            max2 = (findLowestCostArrangement.mediumSize / 2.0f) + f17;
        }
        if (i12 > 0) {
            f17 = (findLowestCostArrangement.mediumSize / 2.0f) + max2;
        }
        if (findLowestCostArrangement.smallCount > 0) {
            f10 = f17 + (findLowestCostArrangement.smallSize / 2.0f);
        } else {
            f10 = max2;
        }
        float containerWidth2 = ((float) carousel.getContainerWidth()) + f13;
        float childMaskPercentage = CarouselStrategy.getChildMaskPercentage(extraSmallSize, findLowestCostArrangement.largeSize, f11);
        float childMaskPercentage2 = CarouselStrategy.getChildMaskPercentage(findLowestCostArrangement.smallSize, findLowestCostArrangement.largeSize, f11);
        float childMaskPercentage3 = CarouselStrategy.getChildMaskPercentage(findLowestCostArrangement.mediumSize, findLowestCostArrangement.largeSize, f11);
        KeylineState.Builder addKeylineRange = new KeylineState.Builder(findLowestCostArrangement.largeSize).addKeyline(f14, childMaskPercentage, extraSmallSize).addKeylineRange(f15, 0.0f, findLowestCostArrangement.largeSize, findLowestCostArrangement.largeCount, true);
        if (findLowestCostArrangement.mediumCount > 0) {
            addKeylineRange.addKeyline(max2, childMaskPercentage3, findLowestCostArrangement.mediumSize);
        }
        int i13 = findLowestCostArrangement.smallCount;
        if (i13 > 0) {
            addKeylineRange.addKeylineRange(f10, childMaskPercentage2, findLowestCostArrangement.smallSize, i13);
        }
        addKeylineRange.addKeyline(containerWidth2, childMaskPercentage, extraSmallSize);
        return addKeylineRange.build();
    }

    public MultiBrowseCarouselStrategy(boolean z10) {
        this.forceCompactArrangement = z10;
    }
}
