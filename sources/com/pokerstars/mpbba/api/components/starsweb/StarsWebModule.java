package com.pokerstars.mpbba.api.components.starsweb;

import com.pokerstars.mpbba.api.components.starsweb.StarsWebProperties;
import com.pokerstars.mpbba.impl.components.StarsWebViewContainer;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

public interface StarsWebModule {

    public static final class DefaultImpls {
        public static void detachFromActivity(@NotNull StarsWebModule starsWebModule) {
        }

        public static void onResume(@NotNull StarsWebModule starsWebModule) {
        }
    }

    void createModule();

    void destroy();

    void detachFromActivity();

    @NotNull
    Map<String, Function2<String, String[], Boolean>> functions();

    @NotNull
    StringBuilder getInitStarsWebCommands();

    @NotNull
    String objectName();

    @NotNull
    ArrayList<String> objects();

    void onResume();

    boolean processJavaScriptMessage(@NotNull String str, @NotNull String[] strArr, @NotNull String str2);

    @NotNull
    Map<String, StarsWebProperties.Property> properties();

    void setWebContainer(StarsWebViewContainer starsWebViewContainer);

    void updateProperty(@NotNull String str, @NotNull StarsWebProperties.Property property, String str2);

    @NotNull
    String version();
}
