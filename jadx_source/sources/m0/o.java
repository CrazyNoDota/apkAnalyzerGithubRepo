package m0;

import java.util.Objects;
import k.d0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4820c;

    public o(JSONObject jSONObject) {
        this.f4818a = jSONObject.optString("productId");
        this.f4819b = jSONObject.optString("productType");
        String strOptString = jSONObject.optString("offerToken");
        this.f4820c = true == strOptString.isEmpty() ? null : strOptString;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f4818a.equals(oVar.f4818a) && this.f4819b.equals(oVar.f4819b) && Objects.equals(this.f4820c, oVar.f4820c);
    }

    public final int hashCode() {
        return Objects.hash(this.f4818a, this.f4819b, this.f4820c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{id: ");
        sb.append(this.f4818a);
        sb.append(", type: ");
        sb.append(this.f4819b);
        sb.append(", offer token: ");
        return d0.c(sb, this.f4820c, "}");
    }
}
