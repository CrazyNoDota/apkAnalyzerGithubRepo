package p136m0;

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: m0.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1805m {

    /* JADX INFO: renamed from: a */
    public final String f5032a;

    /* JADX INFO: renamed from: b */
    public final JSONObject f5033b;

    /* JADX INFO: renamed from: c */
    public final String f5034c;

    /* JADX INFO: renamed from: d */
    public final String f5035d;

    /* JADX INFO: renamed from: e */
    public final String f5036e;

    /* JADX INFO: renamed from: f */
    public final String f5037f;

    /* JADX INFO: renamed from: g */
    public final String f5038g;

    /* JADX INFO: renamed from: h */
    public final String f5039h;

    /* JADX INFO: renamed from: i */
    public final String f5040i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f5041j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f5042k;

    public C1805m(String str) {
        this.f5032a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f5033b = jSONObject;
        String strOptString = jSONObject.optString("productId");
        this.f5034c = strOptString;
        String strOptString2 = jSONObject.optString("type");
        this.f5035d = strOptString2;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product id cannot be empty.");
        }
        if (TextUtils.isEmpty(strOptString2)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.f5036e = jSONObject.optString("title");
        this.f5037f = jSONObject.optString("name");
        this.f5038g = jSONObject.optString("description");
        jSONObject.optString("packageDisplayName");
        jSONObject.optString("iconUrl");
        this.f5039h = jSONObject.optString("skuDetailsToken");
        this.f5040i = jSONObject.optString("serializedDocid");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("subscriptionOfferDetails");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                arrayList.add(new C1804l(jSONArrayOptJSONArray.getJSONObject(i3)));
            }
            this.f5041j = arrayList;
        } else {
            this.f5041j = (strOptString2.equals("subs") || strOptString2.equals("play_pass_subs")) ? new ArrayList() : null;
        }
        JSONObject jSONObjectOptJSONObject = this.f5033b.optJSONObject("oneTimePurchaseOfferDetails");
        JSONArray jSONArrayOptJSONArray2 = this.f5033b.optJSONArray("oneTimePurchaseOfferDetailsList");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i4 = 0; i4 < jSONArrayOptJSONArray2.length(); i4++) {
                arrayList2.add(new C1802j(jSONArrayOptJSONArray2.getJSONObject(i4)));
            }
            this.f5042k = arrayList2;
            return;
        }
        if (jSONObjectOptJSONObject == null) {
            this.f5042k = null;
        } else {
            arrayList2.add(new C1802j(jSONObjectOptJSONObject));
            this.f5042k = arrayList2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C1802j m3729a() {
        ArrayList arrayList = this.f5042k;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        return (C1802j) arrayList.get(0);
    }

    /* JADX INFO: renamed from: b */
    public final String m3730b() {
        return this.f5034c;
    }

    /* JADX INFO: renamed from: c */
    public final String m3731c() {
        return this.f5035d;
    }

    /* JADX INFO: renamed from: d */
    public final String m3732d() {
        return this.f5033b.optString("packageName");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1805m) {
            return TextUtils.equals(this.f5032a, ((C1805m) obj).f5032a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5032a.hashCode();
    }

    public final String toString() {
        return "ProductDetails{jsonString='" + this.f5032a + "', parsedJson=" + this.f5033b.toString() + ", productId='" + this.f5034c + "', productType='" + this.f5035d + "', title='" + this.f5036e + "', productDetailsToken='" + this.f5039h + "', subscriptionOfferDetails=" + String.valueOf(this.f5041j) + "}";
    }
}
