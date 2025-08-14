package com.pokerstars.mpbba.api;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpsrv.Error;

public interface LoadingScreenInterface {
    @NonNull
    View onCreateView(@NonNull Fragment fragment, @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle);

    void onDestroy(@NonNull Fragment fragment);

    void onError(@NonNull Fragment fragment, @NonNull Error error);

    void onFragmentFocusChanged(@NonNull Fragment fragment, boolean z10);

    void onPause(@NonNull Fragment fragment);

    void onResume(@NonNull Fragment fragment);

    void onViewCreated(@NonNull View view, @Nullable Bundle bundle, @NonNull Fragment fragment);

    void showLoadingViewVisible(@NonNull Fragment fragment, @NonNull View view, boolean z10);
}
