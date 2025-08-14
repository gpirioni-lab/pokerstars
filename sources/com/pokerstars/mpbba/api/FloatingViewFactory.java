package com.pokerstars.mpbba.api;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public interface FloatingViewFactory {
    @Nullable
    String getStyleName();

    View getView(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup);
}
