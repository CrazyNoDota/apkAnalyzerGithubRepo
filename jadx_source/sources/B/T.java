package B;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public final class T extends Q {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f54q = 0;

    static {
        W.a(WindowInsets.CONSUMED, null);
    }

    public T(W w, WindowInsets windowInsets) {
        super(w, windowInsets);
    }

    @Override // B.N, B.U
    public boolean m(int i3) {
        return this.f46c.isVisible(V.a(i3));
    }

    @Override // B.N, B.U
    public final void d(View view) {
    }
}
