package com.geocomply.internal;

import androidx.annotation.NonNull;
import com.geocomply.workmanager.datatypes.Data;
import java.util.List;

public abstract class CreateCarbonGeoPackageWorker {
    public abstract Data BuildConfig(@NonNull List<Data> list);
}
