package p004B;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import p074T2.AbstractC0776a;

/* JADX INFO: renamed from: B.Z */
/* JADX INFO: loaded from: classes.dex */
public final class C0047Z extends AbstractC0776a {

    /* JADX INFO: renamed from: e */
    public final WindowInsetsController f61e;

    /* JADX INFO: renamed from: f */
    public final Window f62f;

    public C0047Z(Window window) {
        this.f61e = window.getInsetsController();
        this.f62f = window;
    }

    @Override // p074T2.AbstractC0776a
    /* JADX INFO: renamed from: J */
    public final void mo144J(boolean z3) {
        Window window = this.f62f;
        if (z3) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            this.f61e.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
        }
        this.f61e.setSystemBarsAppearance(0, 16);
    }

    @Override // p074T2.AbstractC0776a
    /* JADX INFO: renamed from: K */
    public final void mo143K(boolean z3) {
        Window window = this.f62f;
        if (z3) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            this.f61e.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
        }
        this.f61e.setSystemBarsAppearance(0, 8);
    }
}
