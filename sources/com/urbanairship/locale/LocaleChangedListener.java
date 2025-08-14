package com.urbanairship.locale;

import androidx.annotation.NonNull;
import java.util.Locale;

public interface LocaleChangedListener {
    void onLocaleChanged(@NonNull Locale locale);
}
