package p136m0;

import org.json.JSONObject;

/* JADX INFO: renamed from: m0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1803k {

    /* JADX INFO: renamed from: a */
    public final String f5020a;

    /* JADX INFO: renamed from: b */
    public final long f5021b;

    /* JADX INFO: renamed from: c */
    public final String f5022c;

    /* JADX INFO: renamed from: d */
    public final String f5023d;

    /* JADX INFO: renamed from: e */
    public final int f5024e;

    /* JADX INFO: renamed from: f */
    public final int f5025f;

    public C1803k(JSONObject jSONObject) {
        this.f5023d = jSONObject.optString("billingPeriod");
        this.f5022c = jSONObject.optString("priceCurrencyCode");
        this.f5020a = jSONObject.optString("formattedPrice");
        this.f5021b = jSONObject.optLong("priceAmountMicros");
        this.f5025f = jSONObject.optInt("recurrenceMode");
        this.f5024e = jSONObject.optInt("billingCycleCount");
    }
}
