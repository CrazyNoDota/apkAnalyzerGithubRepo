package C0;

import android.os.Bundle;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements W0.a, W0.g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ b f109f = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ b f110g = new b();

    @Override // W0.g
    public W0.q a(Object obj) {
        Bundle bundle = (Bundle) obj;
        int i3 = a.f100h;
        return (bundle == null || !bundle.containsKey("google.messenger")) ? M0.a.r(bundle) : M0.a.r(null);
    }

    @Override // W0.a
    public Object m(W0.h hVar) throws IOException {
        if (hVar.f()) {
            return (Bundle) hVar.c();
        }
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Error making request: ".concat(String.valueOf(hVar.b())));
        }
        throw new IOException("SERVICE_NOT_AVAILABLE", hVar.b());
    }
}
