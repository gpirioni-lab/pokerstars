package com.pokerstars.mpbba.api;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.R;
import com.pokerstars.mpsrv.Error;

public class LoadingScreenDefault implements LoadingScreenInterface {
    @NonNull
    public View onCreateView(@NonNull Fragment fragment, @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.web_screen_loading_layout, viewGroup, false);
    }

    public /* synthetic */ void onDestroy(Fragment fragment) {
        d.a(this, fragment);
    }

    public /* synthetic */ void onError(Fragment fragment, Error error) {
        d.b(this, fragment, error);
    }

    public /* synthetic */ void onFragmentFocusChanged(Fragment fragment, boolean z10) {
        d.c(this, fragment, z10);
    }

    public /* synthetic */ void onPause(Fragment fragment) {
        d.d(this, fragment);
    }

    public /* synthetic */ void onResume(Fragment fragment) {
        d.e(this, fragment);
    }

    public /* synthetic */ void onViewCreated(View view, Bundle bundle, Fragment fragment) {
        d.f(this, view, bundle, fragment);
    }

    public void showLoadingViewVisible(@NonNull Fragment fragment, @NonNull View view, boolean z10) {
        view.setVisibility(z10 ? 0 : 8);
    }
}
