package com.plaid.internal;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedInstitution;
import com.plaid.internal.core.ui_components.PlaidInstitutionHeaderItem;
import org.jetbrains.annotations.NotNull;

public final class kc {
    public static final void a(@NotNull PlaidInstitutionHeaderItem plaidInstitutionHeaderItem, Common$RenderedInstitution common$RenderedInstitution) {
        if (common$RenderedInstitution == null) {
            plaidInstitutionHeaderItem.setVisibility(8);
            return;
        }
        plaidInstitutionHeaderItem.setVisibility(0);
        Common$LocalizedString name = common$RenderedInstitution.getName();
        String str = null;
        if (name != null) {
            Resources resources = plaidInstitutionHeaderItem.getResources();
            Context context = plaidInstitutionHeaderItem.getContext();
            if (context != null) {
                str = context.getPackageName();
            }
            str = g9.a(name, resources, str, 0, 4);
        }
        plaidInstitutionHeaderItem.setTitle(str);
        plaidInstitutionHeaderItem.setSubtitle(common$RenderedInstitution.getBrandUrl());
        if (common$RenderedInstitution.getPrimaryColor().length() > 1) {
            plaidInstitutionHeaderItem.setIconColor(Color.parseColor(common$RenderedInstitution.getPrimaryColor()));
        }
        p5.a(plaidInstitutionHeaderItem.getPlaidListItemImage(), common$RenderedInstitution.getLogo());
    }
}
