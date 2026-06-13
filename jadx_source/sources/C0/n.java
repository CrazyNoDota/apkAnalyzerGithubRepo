package C0;

import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W0.i f138b = new W0.i();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f140d;
    public final /* synthetic */ int e;

    public n(int i3, int i4, Bundle bundle, int i5) {
        this.e = i5;
        this.f137a = i3;
        this.f139c = i4;
        this.f140d = bundle;
    }

    public final boolean a() {
        switch (this.e) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    public final void b(o oVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Failing " + toString() + " with " + oVar.toString());
        }
        this.f138b.a(oVar);
    }

    public final void c(Bundle bundle) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Finishing " + toString() + " with " + String.valueOf(bundle));
        }
        this.f138b.b(bundle);
    }

    public final String toString() {
        return "Request { what=" + this.f139c + " id=" + this.f137a + " oneWay=" + a() + "}";
    }
}
