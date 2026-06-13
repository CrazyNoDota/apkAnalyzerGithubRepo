package p075U;

import android.os.Bundle;

/* JADX INFO: renamed from: U.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0781e {

    /* JADX INFO: renamed from: a */
    public boolean f1933a;

    /* JADX INFO: renamed from: b */
    public boolean f1934b;

    /* JADX INFO: renamed from: c */
    public Object f1935c;

    /* JADX INFO: renamed from: d */
    public Object f1936d;

    /* JADX INFO: renamed from: a */
    public Bundle m1462a(String str) {
        if (!this.f1934b) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = (Bundle) this.f1936d;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        Bundle bundle3 = (Bundle) this.f1936d;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = (Bundle) this.f1936d;
        if (bundle4 == null || bundle4.isEmpty()) {
            this.f1936d = null;
        }
        return bundle2;
    }
}
