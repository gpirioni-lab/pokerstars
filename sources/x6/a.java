package x6;

import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.tracing.ComponentMonitor;

public final /* synthetic */ class a implements ComponentFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f18882a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Component f18883b;

    public /* synthetic */ a(String str, Component component) {
        this.f18882a = str;
        this.f18883b = component;
    }

    public final Object create(ComponentContainer componentContainer) {
        return ComponentMonitor.lambda$processRegistrar$0(this.f18882a, this.f18883b, componentContainer);
    }
}
