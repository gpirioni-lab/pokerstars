package com.pokerstars.mpbba.api.components.starsweb;

import com.pokerstars.mpbba.api.components.starsweb.StarsWebProperties;
import com.pokerstars.mpbba.impl.components.StarsWebViewContainer;
import com.pokerstars.mpbba.impl.components.WebComponentVisualInterface;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpbba.impl.utils.MiniGamesUtils;
import com.pokerstars.mpsrv.Configuration;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.y;

public final class MiniGamesModule extends BaseStarsWebModule {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    public static final String sound = "sound";
    @NotNull
    private ConfigurationListener configurationListener = new ConfigurationListener();

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final class ConfigurationListener extends Configuration.Listener {
        public ConfigurationListener() {
        }

        public void onSoundSettingUpdated(boolean z10) {
            MiniGamesModule.this.updateProperty(MiniGamesModule.sound, new StarsWebProperties.BooleanProperty(z10), WebComponentsConstants.StarsWebConstants.STARS_MINIGAME_SOUND);
        }
    }

    public void buildFunctions(@NotNull Map<String, Function2<String, String[], Boolean>> map) {
        super.buildFunctions(map);
        map.putAll(n0.k(y.a("launchWithTicket", new MiniGamesModule$buildFunctions$1(this))));
    }

    public void buildProperties(@NotNull Map<String, StarsWebProperties.Property> map) {
        super.buildProperties(map);
        map.putAll(n0.k(y.a(sound, new StarsWebProperties.BooleanProperty(Configuration.isSoundOn()))));
    }

    public void destroy() {
        this.configurationListener.delete();
    }

    public final boolean launchWithTicket(@NotNull String str, @NotNull String[] strArr) {
        StarsWebViewContainer webContainer = getWebContainer();
        if (webContainer == null || strArr.length < 5) {
            return false;
        }
        WebComponentVisualInterface webComponentVisualInterface = webComponentVisualInterface();
        if (webComponentVisualInterface != null) {
            webComponentVisualInterface.close();
        }
        MiniGamesUtils.handleMiniGameTicketRequest(webContainer, strArr[1], strArr[3], strArr[2]);
        return true;
    }

    @NotNull
    public String objectName() {
        return ModelNames.miniGames;
    }
}
