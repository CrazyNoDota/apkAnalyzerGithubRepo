package p152q0;

import java.util.ArrayList;

/* JADX INFO: renamed from: q0.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1959i extends AbstractC1965o {

    /* JADX INFO: renamed from: a */
    public final ArrayList f5462a;

    public C1959i(ArrayList arrayList) {
        this.f5462a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1965o)) {
            return false;
        }
        return this.f5462a.equals(((C1959i) ((AbstractC1965o) obj)).f5462a);
    }

    public final int hashCode() {
        return this.f5462a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "BatchedLogRequest{logRequests=" + this.f5462a + "}";
    }
}
