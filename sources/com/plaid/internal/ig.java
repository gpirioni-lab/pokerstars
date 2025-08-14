package com.plaid.internal;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.core.content.a;
import org.jetbrains.annotations.NotNull;

public final class ig {
    @NotNull
    public static final LayoutInflater a(@NotNull ViewGroup viewGroup) {
        return (LayoutInflater) a.getSystemService(viewGroup.getContext(), LayoutInflater.class);
    }
}
