package cf;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.google.gson.JsonArray;

public final /* synthetic */ class k2 implements TabLayoutMediator.TabConfigurationStrategy {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ JsonArray f29807a;

    public /* synthetic */ k2(JsonArray jsonArray) {
        this.f29807a = jsonArray;
    }

    public final void onConfigureTab(TabLayout.Tab tab, int i10) {
        m2.G(this.f29807a, tab, i10);
    }
}
