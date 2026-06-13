package B;

import android.view.WindowInsets;
import u.C0697c;

/* JADX INFO: loaded from: classes.dex */
public class K extends M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowInsets.Builder f40a = J.h();

    @Override // B.M
    public W b() {
        a();
        W wA = W.a(this.f40a.build(), null);
        wA.f57a.n(null);
        return wA;
    }

    @Override // B.M
    public void c(C0697c c0697c) {
        this.f40a.setStableInsets(c0697c.c());
    }

    @Override // B.M
    public void d(C0697c c0697c) {
        this.f40a.setSystemWindowInsets(c0697c.c());
    }
}
