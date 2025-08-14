package com.urbanairship.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public interface ConfigParser {
    boolean getBoolean(@NonNull String str, boolean z10);

    int getColor(@NonNull String str, int i10);

    int getCount();

    int getDrawableResourceId(@NonNull String str);

    int getInt(@NonNull String str, int i10);

    long getLong(@NonNull String str, long j10);

    @Nullable
    String getName(int i10) throws IndexOutOfBoundsException;

    int getRawResourceId(@NonNull String str);

    @Nullable
    String getString(@NonNull String str);

    @NonNull
    String getString(@NonNull String str, @NonNull String str2);

    @Nullable
    String[] getStringArray(@NonNull String str);
}
