package p009C0;

import android.os.Bundle;
import android.util.Log;
import java.io.IOException;
import p046M0.AbstractC0511a;
import p081W0.AbstractC0804h;
import p081W0.C0813q;
import p081W0.InterfaceC0797a;
import p081W0.InterfaceC0803g;

/* JADX INFO: renamed from: C0.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0096b implements InterfaceC0797a, InterfaceC0803g {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ C0096b f118f = new C0096b();

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ C0096b f119g = new C0096b();

    @Override // p081W0.InterfaceC0803g
    /* JADX INFO: renamed from: a */
    public C0813q mo406a(Object obj) {
        Bundle bundle = (Bundle) obj;
        int i3 = C0095a.f108h;
        return (bundle == null || !bundle.containsKey("google.messenger")) ? AbstractC0511a.m1033r(bundle) : AbstractC0511a.m1033r(null);
    }

    @Override // p081W0.InterfaceC0797a
    /* JADX INFO: renamed from: m */
    public Object mo156m(AbstractC0804h abstractC0804h) throws IOException {
        if (abstractC0804h.mo1493f()) {
            return (Bundle) abstractC0804h.mo1490c();
        }
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Error making request: ".concat(String.valueOf(abstractC0804h.mo1489b())));
        }
        throw new IOException("SERVICE_NOT_AVAILABLE", abstractC0804h.mo1489b());
    }
}
