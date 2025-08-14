package com.pokerstars.mpbba.api.components.starsweb;

import com.pokerstars.mpbba.api.components.starsweb.StarsWebProperties;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpsrv.Configuration;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.y;

public final class SoundModule extends BaseStarsWebModule {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    public static final int soundOff = 0;
    public static final int soundOn = 100;
    @NotNull
    public static final String volume = "volume";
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
            SoundModule soundModule = SoundModule.this;
            soundModule.updateProperty(SoundModule.volume, soundModule.getSoundProperty(z10), WebComponentsConstants.StarsWebConstants.STARS_SOUND);
        }
    }

    /* access modifiers changed from: private */
    public final StarsWebProperties.IntProperty getSoundProperty(boolean z10) {
        return new StarsWebProperties.IntProperty(z10 ? 100 : 0);
    }

    public void buildProperties(@NotNull Map<String, StarsWebProperties.Property> map) {
        super.buildProperties(map);
        map.putAll(n0.k(y.a(volume, getSoundProperty(Configuration.isSoundOn()))));
    }

    public void destroy() {
        this.configurationListener.delete();
    }

    @NotNull
    public String objectName() {
        return ModelNames.sound;
    }
}
