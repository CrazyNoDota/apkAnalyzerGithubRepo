package p136m0;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p004B.C0059l;
import p071T.C0729J;

/* JADX INFO: renamed from: m0.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1804l {

    /* JADX INFO: renamed from: a */
    public final String f5026a;

    /* JADX INFO: renamed from: b */
    public final String f5027b;

    /* JADX INFO: renamed from: c */
    public final String f5028c;

    /* JADX INFO: renamed from: d */
    public final C0729J f5029d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f5030e;

    /* JADX INFO: renamed from: f */
    public final C0059l f5031f;

    public C1804l(JSONObject jSONObject) throws JSONException {
        this.f5026a = jSONObject.optString("basePlanId");
        String strOptString = jSONObject.optString("offerId");
        this.f5027b = true == strOptString.isEmpty() ? null : strOptString;
        this.f5028c = jSONObject.getString("offerIdToken");
        JSONArray jSONArray = jSONObject.getJSONArray("pricingPhases");
        C0729J c0729j = new C0729J();
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new C1803k(jSONObjectOptJSONObject));
                }
            }
        }
        c0729j.f1779a = arrayList;
        this.f5029d = c0729j;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("installmentPlanDetails");
        this.f5031f = jSONObjectOptJSONObject2 != null ? new C0059l(jSONObjectOptJSONObject2) : null;
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("transitionPlanDetails");
        if (jSONObjectOptJSONObject3 != null) {
            jSONObjectOptJSONObject3.getString("productId");
            jSONObjectOptJSONObject3.optString("title");
            jSONObjectOptJSONObject3.optString("name");
            jSONObjectOptJSONObject3.optString("description");
            jSONObjectOptJSONObject3.optString("basePlanId");
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("pricingPhase");
            if (jSONObjectOptJSONObject4 != null) {
                jSONObjectOptJSONObject4.optString("billingPeriod");
                jSONObjectOptJSONObject4.optString("priceCurrencyCode");
                jSONObjectOptJSONObject4.optString("formattedPrice");
                jSONObjectOptJSONObject4.optLong("priceAmountMicros");
                jSONObjectOptJSONObject4.optInt("recurrenceMode");
                jSONObjectOptJSONObject4.optInt("billingCycleCount");
            }
        }
        ArrayList arrayList2 = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("offerTags");
        if (jSONArrayOptJSONArray != null) {
            for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                arrayList2.add(jSONArrayOptJSONArray.getString(i4));
            }
        }
        this.f5030e = arrayList2;
    }
}
