package p136m0;

import java.util.Objects;
import org.json.JSONObject;
import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: m0.A */
/* JADX INFO: loaded from: classes.dex */
public final class C1783A {

    /* JADX INFO: renamed from: a */
    public final String f4916a;

    /* JADX INFO: renamed from: b */
    public final String f4917b;

    /* JADX INFO: renamed from: c */
    public final String f4918c;

    public /* synthetic */ C1783A(JSONObject jSONObject) {
        this.f4916a = jSONObject.optString("productId");
        this.f4917b = jSONObject.optString("productType");
        String strOptString = jSONObject.optString("offerToken");
        this.f4918c = true == strOptString.isEmpty() ? null : strOptString;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1783A)) {
            return false;
        }
        C1783A c1783a = (C1783A) obj;
        return this.f4916a.equals(c1783a.f4916a) && this.f4917b.equals(c1783a.f4917b) && Objects.equals(this.f4918c, c1783a.f4918c);
    }

    public final int hashCode() {
        return Objects.hash(this.f4916a, this.f4917b, this.f4918c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{id: ");
        sb.append(this.f4916a);
        sb.append(", type: ");
        sb.append(this.f4917b);
        sb.append(", offer token: ");
        return AbstractC1664d0.m3553c(sb, this.f4918c, "}");
    }
}
