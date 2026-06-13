package p136m0;

import java.util.Objects;
import org.json.JSONObject;
import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: m0.o */
/* JADX INFO: loaded from: classes.dex */
public final class C1807o {

    /* JADX INFO: renamed from: a */
    public final String f5045a;

    /* JADX INFO: renamed from: b */
    public final String f5046b;

    /* JADX INFO: renamed from: c */
    public final String f5047c;

    public C1807o(JSONObject jSONObject) {
        this.f5045a = jSONObject.optString("productId");
        this.f5046b = jSONObject.optString("productType");
        String strOptString = jSONObject.optString("offerToken");
        this.f5047c = true == strOptString.isEmpty() ? null : strOptString;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1807o)) {
            return false;
        }
        C1807o c1807o = (C1807o) obj;
        return this.f5045a.equals(c1807o.f5045a) && this.f5046b.equals(c1807o.f5046b) && Objects.equals(this.f5047c, c1807o.f5047c);
    }

    public final int hashCode() {
        return Objects.hash(this.f5045a, this.f5046b, this.f5047c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{id: ");
        sb.append(this.f5045a);
        sb.append(", type: ");
        sb.append(this.f5046b);
        sb.append(", offer token: ");
        return AbstractC1664d0.m3553c(sb, this.f5047c, "}");
    }
}
