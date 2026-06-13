package m0;

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JSONObject f4807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4809d;
    public final String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f4810f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f4811g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4812h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f4813i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f4814j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f4815k;

    public m(String str) {
        this.f4806a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f4807b = jSONObject;
        String strOptString = jSONObject.optString("productId");
        this.f4808c = strOptString;
        String strOptString2 = jSONObject.optString("type");
        this.f4809d = strOptString2;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product id cannot be empty.");
        }
        if (TextUtils.isEmpty(strOptString2)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.e = jSONObject.optString("title");
        this.f4810f = jSONObject.optString("name");
        this.f4811g = jSONObject.optString("description");
        jSONObject.optString("packageDisplayName");
        jSONObject.optString("iconUrl");
        this.f4812h = jSONObject.optString("skuDetailsToken");
        this.f4813i = jSONObject.optString("serializedDocid");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("subscriptionOfferDetails");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                arrayList.add(new l(jSONArrayOptJSONArray.getJSONObject(i3)));
            }
            this.f4814j = arrayList;
        } else {
            this.f4814j = (strOptString2.equals("subs") || strOptString2.equals("play_pass_subs")) ? new ArrayList() : null;
        }
        JSONObject jSONObjectOptJSONObject = this.f4807b.optJSONObject("oneTimePurchaseOfferDetails");
        JSONArray jSONArrayOptJSONArray2 = this.f4807b.optJSONArray("oneTimePurchaseOfferDetailsList");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i4 = 0; i4 < jSONArrayOptJSONArray2.length(); i4++) {
                arrayList2.add(new C0549j(jSONArrayOptJSONArray2.getJSONObject(i4)));
            }
            this.f4815k = arrayList2;
            return;
        }
        if (jSONObjectOptJSONObject == null) {
            this.f4815k = null;
        } else {
            arrayList2.add(new C0549j(jSONObjectOptJSONObject));
            this.f4815k = arrayList2;
        }
    }

    public final C0549j a() {
        ArrayList arrayList = this.f4815k;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        return (C0549j) arrayList.get(0);
    }

    public final String b() {
        return this.f4808c;
    }

    public final String c() {
        return this.f4809d;
    }

    public final String d() {
        return this.f4807b.optString("packageName");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            return TextUtils.equals(this.f4806a, ((m) obj).f4806a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4806a.hashCode();
    }

    public final String toString() {
        return "ProductDetails{jsonString='" + this.f4806a + "', parsedJson=" + this.f4807b.toString() + ", productId='" + this.f4808c + "', productType='" + this.f4809d + "', title='" + this.e + "', productDetailsToken='" + this.f4812h + "', subscriptionOfferDetails=" + String.valueOf(this.f4814j) + "}";
    }
}
