package p176x0;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.Objects;
import p138m2.C1832F;
import p156r0.C2032i;
import p179y0.C2163h;
import p179y0.InterfaceC2159d;
import p182z0.C2177a;
import p182z0.InterfaceC2178b;
import p182z0.InterfaceC2179c;

/* JADX INFO: renamed from: x0.f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2138f implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C2142j f5772f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C2032i f5773g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ int f5774h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ Runnable f5775i;

    public /* synthetic */ RunnableC2138f(C2142j c2142j, C2032i c2032i, int i3, Runnable runnable) {
        this.f5772f = c2142j;
        this.f5773g = c2032i;
        this.f5774h = i3;
        this.f5775i = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final C2032i c2032i = this.f5773g;
        final int i3 = this.f5774h;
        Runnable runnable = this.f5775i;
        final C2142j c2142j = this.f5772f;
        InterfaceC2179c interfaceC2179c = c2142j.f5790f;
        try {
            try {
                InterfaceC2159d interfaceC2159d = c2142j.f5787c;
                Objects.requireNonNull(interfaceC2159d);
                ((C2163h) interfaceC2179c).m3996g(new C1832F(24, interfaceC2159d));
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) c2142j.f5785a.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                    ((C2163h) interfaceC2179c).m3996g(new InterfaceC2178b() { // from class: x0.g
                        @Override // p182z0.InterfaceC2178b
                        /* JADX INFO: renamed from: e */
                        public final Object mo746e() {
                            c2142j.f5788d.m3985a(c2032i, i3 + 1, false);
                            return null;
                        }
                    });
                } else {
                    c2142j.m3986a(c2032i, i3);
                }
            } catch (C2177a unused) {
                c2142j.f5788d.m3985a(c2032i, i3 + 1, false);
            }
            runnable.run();
        } catch (Throwable th) {
            runnable.run();
            throw th;
        }
    }
}
