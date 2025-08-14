package com.geocomply.client;

import com.geocomply.client.IGeoComplyClient;
import java.util.Set;

public interface GeoComplyClientDeviceConfigListener {
    boolean onLocationServicesDisabled(Set<IGeoComplyClient.LocationServiceType> set);
}
