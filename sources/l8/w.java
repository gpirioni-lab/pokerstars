package l8;

import android.view.View;
import gb.v3;
import gb.z3;
import org.json.JSONException;
import org.json.JSONObject;
import r7.a;
import sa.n0;
import u7.c;
import y7.y;

public class w extends i0 {

    /* renamed from: z  reason: collision with root package name */
    private String f18704z;

    public w(View view, z3.c cVar) {
        super(view, cVar);
        this.f26483d.setText(String.format(view.getResources().getString(y.lpmessaging_ui_secure_form_consumer_submitted_message), new Object[]{this.f18704z}));
    }

    public void Y() {
    }

    public void n0(String str, boolean z10) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            v3 b10 = n0.b().a().f28012c.f25830e.b(jSONObject.getString("invitationId"));
            if (b10 != null) {
                this.f18704z = b10.e();
            } else {
                this.f18704z = jSONObject.getString("formTitle");
            }
        } catch (JSONException e10) {
            c cVar = c.f17176a;
            a aVar = a.ERR_0000010D;
            cVar.e("AmsConsumerFormSubmissionViewHolder", aVar, "Error parsing message JSON. Original text: " + cVar.m(str), e10);
        }
        this.f26483d.setText(String.format(this.itemView.getResources().getString(y.lpmessaging_ui_secure_form_consumer_submitted_message), new Object[]{this.f18704z}));
    }
}
