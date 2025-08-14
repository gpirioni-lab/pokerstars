package com.pokerstars.mpbba.api.components.starsweb;

import androidx.fragment.app.Fragment;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.pokerstars.mpbba.api.components.starsweb.StarsWebModule;
import com.pokerstars.mpbba.api.components.starsweb.StarsWebProperties;
import com.pokerstars.mpbba.impl.components.StarsWebViewContainer;
import com.pokerstars.mpbba.impl.components.WebComponentVisualInterface;
import com.urbanairship.json.matchers.VersionMatcher;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import sk.y;

public abstract class BaseStarsWebModule implements StarsWebModule {
    @NotNull
    private HashMap<String, Function2<String, String[], Boolean>> functions = new HashMap<>();
    @NotNull
    private ArrayList<String> objects = new ArrayList<>();
    @NotNull
    private HashMap<String, StarsWebProperties.Property> properties = new HashMap<>();
    @NotNull
    private WeakReference<StarsWebViewContainer> starsWebContainer = new WeakReference<>((Object) null);

    private final String getPropertiesString(StarsWebProperties.Property[] propertyArr) {
        StringBuilder sb2 = new StringBuilder();
        if (propertyArr != null) {
            int length = propertyArr.length;
            boolean z10 = true;
            int i10 = 0;
            while (i10 < length) {
                StarsWebProperties.Property property = propertyArr[i10];
                if (!z10) {
                    sb2.append(",");
                }
                String value = property.getValue();
                if (value == null) {
                    value = "null";
                }
                sb2.append(value);
                i10++;
                z10 = false;
            }
        }
        return sb2.toString();
    }

    public void buildFunctions(@NotNull Map<String, Function2<String, String[], Boolean>> map) {
    }

    public void buildObjects(@NotNull ArrayList<String> arrayList) {
    }

    public void buildProperties(@NotNull Map<String, StarsWebProperties.Property> map) {
        map.putAll(n0.k(y.a(VersionMatcher.ALTERNATE_VERSION_KEY, new StarsWebProperties.StringProperty(version()))));
    }

    public void createModule() {
        this.properties.clear();
        functions().clear();
        this.objects.clear();
        buildProperties(this.properties);
        buildFunctions(this.functions);
        buildObjects(this.objects);
    }

    public void destroy() {
        setWebContainer((StarsWebViewContainer) null);
    }

    public void detachFromActivity() {
        StarsWebModule.DefaultImpls.detachFromActivity(this);
    }

    public final void dispatchEventToStars(@NotNull String str, String str2) {
        StarsWebViewContainer webContainer = getWebContainer();
        if (webContainer != null) {
            webContainer.dispatchEventToStars(str, str2);
        }
    }

    public final void executeCommand(@NotNull String str) {
        StarsWebViewContainer webContainer = getWebContainer();
        if (webContainer != null) {
            webContainer.executeCommand(str);
        }
    }

    public final void executeJsFunction(@NotNull String str, StarsWebProperties.Property[] propertyArr) {
        String objectName = objectName();
        String propertiesString = getPropertiesString(propertyArr);
        executeCommand(objectName + "." + str + "(" + propertiesString + ");");
    }

    public final void executeSetCommand(@NotNull String str) {
        String setCommand = getSetCommand(str);
        if (setCommand != null) {
            executeCommand(setCommand);
        }
    }

    public final Fragment getFragment() {
        WebComponentVisualInterface webComponentVisualInterface = webComponentVisualInterface();
        if (webComponentVisualInterface != null) {
            return webComponentVisualInterface.getFragment();
        }
        return null;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final HashMap<String, Function2<String, String[], Boolean>> getFunctions() {
        return this.functions;
    }

    @NotNull
    public StringBuilder getInitStarsWebCommands() {
        StringBuilder sb2 = new StringBuilder();
        String objectName = objectName();
        sb2.append("starsweb.$client.createObjIfNull(\"" + objectName + "\");");
        for (String str : objects()) {
            sb2.append("starsweb.$client.createObjIfNull(\"" + objectName + "." + str + "\");");
        }
        for (String setCommand : properties().keySet()) {
            String setCommand2 = getSetCommand(setCommand);
            if (setCommand2 != null) {
                sb2.append(setCommand2);
            }
        }
        for (String str2 : functions().keySet()) {
            sb2.append("starsweb.$client.initClientFunction(\"" + objectName + "." + str2 + "\");");
        }
        return sb2;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final ArrayList<String> getObjects() {
        return this.objects;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final HashMap<String, StarsWebProperties.Property> getProperties() {
        return this.properties;
    }

    public final String getSetCommand(@NotNull String str) {
        StarsWebProperties.Property property = properties().get(str);
        if (property == null) {
            return null;
        }
        String objectName = objectName();
        String value = property.getValue();
        return objectName + "." + str + "=" + value + ";";
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final WeakReference<StarsWebViewContainer> getStarsWebContainer() {
        return this.starsWebContainer;
    }

    public final StarsWebViewContainer getWebContainer() {
        return this.starsWebContainer.get();
    }

    @NotNull
    public ArrayList<String> objects() {
        return this.objects;
    }

    public void onResume() {
        StarsWebModule.DefaultImpls.onResume(this);
    }

    public boolean processJavaScriptMessage(@NotNull String str, @NotNull String[] strArr, @NotNull String str2) {
        boolean z10;
        Function2 function2;
        String str3 = objectName() + ".";
        if (strArr.length == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!(!z10) || !r.R(strArr[0], str3, false, 2, (Object) null) || (function2 = functions().get(strArr[0].substring(str3.length()))) == null) {
            return false;
        }
        return ((Boolean) function2.invoke(str, strArr)).booleanValue();
    }

    /* access modifiers changed from: protected */
    public final void setFunctions(@NotNull HashMap<String, Function2<String, String[], Boolean>> hashMap) {
        this.functions = hashMap;
    }

    /* access modifiers changed from: protected */
    public final void setObjects(@NotNull ArrayList<String> arrayList) {
        this.objects = arrayList;
    }

    /* access modifiers changed from: protected */
    public final void setProperties(@NotNull HashMap<String, StarsWebProperties.Property> hashMap) {
        this.properties = hashMap;
    }

    /* access modifiers changed from: protected */
    public final void setStarsWebContainer(@NotNull WeakReference<StarsWebViewContainer> weakReference) {
        this.starsWebContainer = weakReference;
    }

    public void setWebContainer(StarsWebViewContainer starsWebViewContainer) {
        this.starsWebContainer = new WeakReference<>(starsWebViewContainer);
    }

    public void updateProperty(@NotNull String str, @NotNull StarsWebProperties.Property property, String str2) {
        properties().put(str, property);
        executeSetCommand(str);
        if (str2 != null) {
            dispatchEventToStars(str2, (String) null);
        }
    }

    @NotNull
    public String version() {
        return IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
    }

    public final WebComponentVisualInterface webComponentVisualInterface() {
        StarsWebViewContainer webContainer = getWebContainer();
        if (webContainer != null) {
            return webContainer.getWebComponentVisualInterface();
        }
        return null;
    }

    @NotNull
    public HashMap<String, Function2<String, String[], Boolean>> functions() {
        return this.functions;
    }

    @NotNull
    public HashMap<String, StarsWebProperties.Property> properties() {
        return this.properties;
    }
}
