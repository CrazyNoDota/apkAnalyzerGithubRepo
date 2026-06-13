package U;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f1850d;

    public Bundle a(String str) {
        if (!this.f1848b) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = (Bundle) this.f1850d;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        Bundle bundle3 = (Bundle) this.f1850d;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = (Bundle) this.f1850d;
        if (bundle4 == null || bundle4.isEmpty()) {
            this.f1850d = null;
        }
        return bundle2;
    }
}
