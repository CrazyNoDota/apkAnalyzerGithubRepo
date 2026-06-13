package m0;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4799d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4800f;

    public k(JSONObject jSONObject) {
        this.f4799d = jSONObject.optString("billingPeriod");
        this.f4798c = jSONObject.optString("priceCurrencyCode");
        this.f4796a = jSONObject.optString("formattedPrice");
        this.f4797b = jSONObject.optLong("priceAmountMicros");
        this.f4800f = jSONObject.optInt("recurrenceMode");
        this.e = jSONObject.optInt("billingCycleCount");
    }
}
