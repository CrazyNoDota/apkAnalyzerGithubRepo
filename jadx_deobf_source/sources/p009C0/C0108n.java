package p009C0;

import android.os.Bundle;
import android.util.Log;
import p081W0.C0805i;

/* JADX INFO: renamed from: C0.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0108n {

    /* JADX INFO: renamed from: a */
    public final int f147a;

    /* JADX INFO: renamed from: b */
    public final C0805i f148b = new C0805i();

    /* JADX INFO: renamed from: c */
    public final int f149c;

    /* JADX INFO: renamed from: d */
    public final Bundle f150d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f151e;

    public C0108n(int i3, int i4, Bundle bundle, int i5) {
        this.f151e = i5;
        this.f147a = i3;
        this.f149c = i4;
        this.f150d = bundle;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m455a() {
        switch (this.f151e) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m456b(C0109o c0109o) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Failing " + toString() + " with " + c0109o.toString());
        }
        this.f148b.m1494a(c0109o);
    }

    /* JADX INFO: renamed from: c */
    public final void m457c(Bundle bundle) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Finishing " + toString() + " with " + String.valueOf(bundle));
        }
        this.f148b.m1495b(bundle);
    }

    public final String toString() {
        return "Request { what=" + this.f149c + " id=" + this.f147a + " oneWay=" + m455a() + "}";
    }
}
