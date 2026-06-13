package p004B;

import android.view.View;
import android.view.Window;
import p074T2.AbstractC0776a;

/* JADX INFO: renamed from: B.X */
/* JADX INFO: loaded from: classes.dex */
public class C0045X extends AbstractC0776a {

    /* JADX INFO: renamed from: e */
    public final Window f60e;

    public C0045X(Window window) {
        this.f60e = window;
    }

    @Override // p074T2.AbstractC0776a
    /* JADX INFO: renamed from: K */
    public final void mo143K(boolean z3) {
        Window window = this.f60e;
        if (!z3) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
        } else {
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 8192);
        }
    }
}
