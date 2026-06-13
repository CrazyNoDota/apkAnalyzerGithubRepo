package p136m0;

import com.google.android.gms.internal.play_billing.AbstractC1064D;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p024G0.C0214f;

/* JADX INFO: renamed from: m0.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1802j {

    /* JADX INFO: renamed from: a */
    public final String f5014a;

    /* JADX INFO: renamed from: b */
    public final long f5015b;

    /* JADX INFO: renamed from: c */
    public final String f5016c;

    /* JADX INFO: renamed from: d */
    public final String f5017d;

    /* JADX INFO: renamed from: e */
    public final String f5018e;

    /* JADX INFO: renamed from: f */
    public final C0214f f5019f;

    public C1802j(JSONObject jSONObject) throws JSONException {
        this.f5014a = jSONObject.optString("formattedPrice");
        this.f5015b = jSONObject.optLong("priceAmountMicros");
        this.f5016c = jSONObject.optString("priceCurrencyCode");
        String strOptString = jSONObject.optString("offerIdToken");
        C0214f c0214f = null;
        this.f5017d = true == strOptString.isEmpty() ? null : strOptString;
        jSONObject.optString("offerId").getClass();
        jSONObject.optString("purchaseOptionId").getClass();
        jSONObject.optInt("offerType");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("offerTags");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                arrayList.add(jSONArrayOptJSONArray.getString(i3));
            }
        }
        AbstractC1064D.m2284p(arrayList);
        if (jSONObject.has("fullPriceMicros")) {
            jSONObject.optLong("fullPriceMicros");
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("discountDisplayInfo");
        if (jSONObjectOptJSONObject != null) {
            jSONObjectOptJSONObject.getInt("percentageDiscount");
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("validTimeWindow");
        if (jSONObjectOptJSONObject2 != null) {
            jSONObjectOptJSONObject2.getLong("startTimeMillis");
            jSONObjectOptJSONObject2.getLong("endTimeMillis");
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("limitedQuantityInfo");
        if (jSONObjectOptJSONObject3 != null) {
            jSONObjectOptJSONObject3.getInt("maximumQuantity");
            jSONObjectOptJSONObject3.getInt("remainingQuantity");
        }
        this.f5018e = jSONObject.optString("serializedDocid");
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("preorderDetails");
        if (jSONObjectOptJSONObject4 != null) {
            jSONObjectOptJSONObject4.getLong("preorderReleaseTimeMillis");
            jSONObjectOptJSONObject4.getLong("preorderPresaleEndTimeMillis");
        }
        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("rentalDetails");
        if (jSONObjectOptJSONObject5 != null) {
            jSONObjectOptJSONObject5.getString("rentalPeriod");
            jSONObjectOptJSONObject5.optString("rentalExpirationPeriod").getClass();
        }
        JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("autoPayDetails");
        if (jSONObjectOptJSONObject6 != null) {
            c0214f = new C0214f(17);
            jSONObjectOptJSONObject6.getString("type");
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject6.optJSONArray("balanceThresholds");
            ArrayList arrayList2 = new ArrayList();
            if (jSONArrayOptJSONArray2 != null) {
                for (int i4 = 0; i4 < jSONArrayOptJSONArray2.length(); i4++) {
                    arrayList2.add(Integer.valueOf(jSONArrayOptJSONArray2.getInt(i4)));
                }
            }
            JSONArray jSONArray = jSONObjectOptJSONObject6.getJSONArray("pricingPhases");
            ArrayList arrayList3 = new ArrayList();
            if (jSONArray != null) {
                for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                    JSONObject jSONObjectOptJSONObject7 = jSONArray.optJSONObject(i5);
                    if (jSONObjectOptJSONObject7 != null) {
                        arrayList3.add(new C1803k(jSONObjectOptJSONObject7));
                    }
                }
            }
        }
        this.f5019f = c0214f;
    }
}
