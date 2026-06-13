package P1;

import A2.i;
import C0.d;
import I1.C;
import M1.c;
import R1.AbstractActivityC0099d;
import android.content.Context;
import android.content.Intent;
import b2.C0184a;
import b2.g;
import b2.m;
import e1.n;

/* JADX INFO: loaded from: classes.dex */
public final class a implements X1.a, m, Y1.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f1345f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AbstractActivityC0099d f1346g;

    @Override // Y1.a
    public final void b() {
        this.f1346g = null;
    }

    @Override // Y1.a
    public final void c() {
        this.f1346g = null;
    }

    @Override // X1.a
    public final void d(C c3) {
        i.e(c3, "binding");
        d dVar = this.f1345f;
        if (dVar != null) {
            dVar.P(null);
        } else {
            i.g("channel");
            throw null;
        }
    }

    @Override // Y1.a
    public final void e(n nVar) {
        i.e(nVar, "binding");
        this.f1346g = (AbstractActivityC0099d) nVar.f3353a;
    }

    @Override // Y1.a
    public final void f(n nVar) {
        i.e(nVar, "binding");
        this.f1346g = (AbstractActivityC0099d) nVar.f3353a;
    }

    @Override // X1.a
    public final void g(C c3) {
        i.e(c3, "flutterPluginBinding");
        i.d((Context) c3.f512f, "flutterPluginBinding.applicationContext");
        d dVar = new d((g) c3.f513g, "restart");
        this.f1345f = dVar;
        dVar.P(this);
    }

    @Override // b2.m
    public final void h(C0184a c0184a, c cVar) {
        i.e(c0184a, "call");
        if (!i.a((String) c0184a.f2767g, "restartApp")) {
            cVar.c();
            return;
        }
        AbstractActivityC0099d abstractActivityC0099d = this.f1346g;
        if (abstractActivityC0099d != null) {
            Intent launchIntentForPackage = abstractActivityC0099d.getPackageManager().getLaunchIntentForPackage(abstractActivityC0099d.getPackageName());
            if (launchIntentForPackage != null) {
                launchIntentForPackage.addFlags(268468224);
            }
            abstractActivityC0099d.startActivity(launchIntentForPackage);
            abstractActivityC0099d.finishAffinity();
        }
        cVar.b("ok");
    }
}
