package com.plaid.internal;

import android.content.res.Resources;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonPaneOuterClass$ButtonPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedAsset;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedAssetAppearance;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$Navigation;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering;
import com.plaid.internal.j8;
import com.plaid.link.result.LinkErrorCode;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class t4 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Resources f23297a;

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f23298a;

        static {
            int[] iArr = new int[Pane$PaneRendering.b.values().length];
            iArr[Pane$PaneRendering.b.BUTTON.ordinal()] = 1;
            f23298a = iArr;
        }
    }

    public t4(@NotNull Resources resources) {
        this.f23297a = resources;
    }

    public final Pane$PaneRendering a(String str, String str2, String str3) {
        Pane$PaneRendering.a newBuilder = Pane$PaneRendering.newBuilder();
        newBuilder.a("error_pane_id");
        newBuilder.b("local_error_pane");
        newBuilder.a((Pane$Navigation) Pane$Navigation.newBuilder().b(true).a(false).build());
        ButtonPaneOuterClass$ButtonPane.Rendering.a newBuilder2 = ButtonPaneOuterClass$ButtonPane.Rendering.newBuilder();
        Common$RenderedAssetAppearance.a newBuilder3 = Common$RenderedAssetAppearance.newBuilder();
        Common$RenderedAsset common$RenderedAsset = (Common$RenderedAsset) Common$RenderedAsset.newBuilder().a(f.SDK_ASSET_HEADER_FINAL_ERROR).build();
        newBuilder3.a(common$RenderedAsset);
        newBuilder3.b(common$RenderedAsset);
        newBuilder2.a((Common$RenderedAssetAppearance) newBuilder3.build());
        newBuilder2.b(g9.a(str));
        newBuilder2.a(g9.a(str2));
        newBuilder2.a(Common$ButtonContent.newBuilder().a(g9.a(str3)));
        newBuilder.a((ButtonPaneOuterClass$ButtonPane.Rendering) newBuilder2.build());
        return (Pane$PaneRendering) newBuilder.build();
    }

    public final s4 a(Pane$PaneRendering pane$PaneRendering, String str, String str2, String str3, List<lh> list, LinkErrorCode linkErrorCode) {
        String str4;
        Pane$PaneRendering pane$PaneRendering2 = pane$PaneRendering;
        String str5 = str2;
        lh a10 = lh.CREATOR.a(pane$PaneRendering, str2);
        Pane$PaneRendering.b renderingCase = pane$PaneRendering.getRenderingCase();
        if ((renderingCase == null ? -1 : a.f23298a[renderingCase.ordinal()]) == 1) {
            Common$LocalizedString content = pane$PaneRendering.getButton().getContent();
            if (content == null || (str4 = g9.a(content, this.f23297a, (String) null, 0, 6)) == null) {
                str4 = "";
            }
            return new s4(new j8.i(str2, a10, str3, str4, linkErrorCode.getJson(), list, str), pane$PaneRendering);
        }
        throw new u7("Unsupported local error");
    }
}
