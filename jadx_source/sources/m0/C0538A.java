package m0;

import java.util.Objects;
import k.d0;
import org.json.JSONObject;

/* JADX INFO: renamed from: m0.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0538A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4701c;

    public /* synthetic */ C0538A(JSONObject jSONObject) {
        this.f4699a = jSONObject.optString("productId");
        this.f4700b = jSONObject.optString("productType");
        String strOptString = jSONObject.optString("offerToken");
        this.f4701c = true == strOptString.isEmpty() ? null : strOptString;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0538A)) {
            return false;
        }
        C0538A c0538a = (C0538A) obj;
        return this.f4699a.equals(c0538a.f4699a) && this.f4700b.equals(c0538a.f4700b) && Objects.equals(this.f4701c, c0538a.f4701c);
    }

    public final int hashCode() {
        return Objects.hash(this.f4699a, this.f4700b, this.f4701c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{id: ");
        sb.append(this.f4699a);
        sb.append(", type: ");
        sb.append(this.f4700b);
        sb.append(", offer token: ");
        return d0.c(sb, this.f4701c, "}");
    }
}
