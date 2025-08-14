package com.google.android.material.internal;

import android.text.StaticLayout$Builder;
import androidx.annotation.NonNull;

public interface StaticLayoutBuilderConfigurer {
    void configure(@NonNull StaticLayout$Builder staticLayout$Builder);
}
