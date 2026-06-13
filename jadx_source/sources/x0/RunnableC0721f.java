package x0;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.Objects;
import m2.C0560F;
import y0.C0736h;
import y0.InterfaceC0732d;
import z0.C0743a;
import z0.InterfaceC0744b;
import z0.InterfaceC0745c;

/* JADX INFO: renamed from: x0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0721f implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0725j f5513f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r0.i f5514g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f5515h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Runnable f5516i;

    public /* synthetic */ RunnableC0721f(C0725j c0725j, r0.i iVar, int i3, Runnable runnable) {
        this.f5513f = c0725j;
        this.f5514g = iVar;
        this.f5515h = i3;
        this.f5516i = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final r0.i iVar = this.f5514g;
        final int i3 = this.f5515h;
        Runnable runnable = this.f5516i;
        final C0725j c0725j = this.f5513f;
        InterfaceC0745c interfaceC0745c = c0725j.f5530f;
        try {
            try {
                InterfaceC0732d interfaceC0732d = c0725j.f5528c;
                Objects.requireNonNull(interfaceC0732d);
                ((C0736h) interfaceC0745c).g(new C0560F(24, interfaceC0732d));
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) c0725j.f5526a.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                    ((C0736h) interfaceC0745c).g(new InterfaceC0744b() { // from class: x0.g
                        @Override // z0.InterfaceC0744b
                        public final Object e() {
                            c0725j.f5529d.a(iVar, i3 + 1, false);
                            return null;
                        }
                    });
                } else {
                    c0725j.a(iVar, i3);
                }
            } catch (C0743a unused) {
                c0725j.f5529d.a(iVar, i3 + 1, false);
            }
            runnable.run();
        } catch (Throwable th) {
            runnable.run();
            throw th;
        }
    }
}
