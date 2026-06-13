package p004B;

import android.view.View;
import android.view.Window;

/* JADX INFO: renamed from: B.Y */
/* JADX INFO: loaded from: classes.dex */
public final class C0046Y extends C0045X {
    @Override // p074T2.AbstractC0776a
    /* JADX INFO: renamed from: J */
    public final void mo144J(boolean z3) {
        Window window = this.f60e;
        if (!z3) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-17));
        } else {
            window.clearFlags(134217728);
            window.addFlags(Integer.MIN_VALUE);
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 16);
        }
    }
}
