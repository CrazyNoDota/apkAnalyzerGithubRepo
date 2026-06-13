package B;

import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public class X extends T2.a {
    public final Window e;

    public X(Window window) {
        this.e = window;
    }

    @Override // T2.a
    public final void K(boolean z3) {
        Window window = this.e;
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
