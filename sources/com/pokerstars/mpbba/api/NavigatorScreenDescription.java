package com.pokerstars.mpbba.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;

public interface NavigatorScreenDescription {
    @NonNull
    ArrayList<? extends NavigatorScreenDescription> getChildren();

    int getCurrentChild();

    @Nullable
    NavigatorScreenDescription getParent();

    @NonNull
    ArrayList<? extends NavigatorScreenDescription> getPushed();

    @Nullable
    String getScreenName();

    @Nullable
    String getScreenTag();

    @NonNull
    ScreenType getType();
}
