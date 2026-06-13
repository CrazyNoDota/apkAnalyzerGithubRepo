package l2;

import I1.C;
import R1.AbstractActivityC0099d;
import android.content.Context;
import android.util.Log;
import e1.n;
import k2.C0507h;

/* JADX INFO: renamed from: l2.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0528f implements X1.a, Y1.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0507h f4681f;

    @Override // Y1.a
    public final void b() {
        C0507h c0507h = this.f4681f;
        if (c0507h == null) {
            Log.wtf("UrlLauncherPlugin", "urlLauncher was never set.");
        } else {
            c0507h.f4601i = null;
        }
    }

    @Override // Y1.a
    public final void c() {
        b();
    }

    @Override // X1.a
    public final void d(C c3) {
        if (this.f4681f == null) {
            Log.wtf("UrlLauncherPlugin", "Already detached from the engine.");
        } else {
            C0507h.y((b2.g) c3.f513g, null);
            this.f4681f = null;
        }
    }

    @Override // Y1.a
    public final void e(n nVar) {
        C0507h c0507h = this.f4681f;
        if (c0507h == null) {
            Log.wtf("UrlLauncherPlugin", "urlLauncher was never set.");
        } else {
            c0507h.f4601i = (AbstractActivityC0099d) nVar.f3353a;
        }
    }

    @Override // Y1.a
    public final void f(n nVar) {
        e(nVar);
    }

    @Override // X1.a
    public final void g(C c3) {
        C0507h c0507h = new C0507h((Context) c3.f512f);
        this.f4681f = c0507h;
        C0507h.y((b2.g) c3.f513g, c0507h);
    }
}
