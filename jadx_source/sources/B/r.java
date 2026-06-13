package B;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public final class r implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public W f84a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f85b;

    public r(View view, InterfaceC0012m interfaceC0012m) {
        this.f85b = view;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        W wA = W.a(windowInsets, view);
        if (Build.VERSION.SDK_INT < 30) {
            AbstractC0017s.a(windowInsets, this.f85b);
            if (wA.equals(this.f84a)) {
                throw null;
            }
        }
        this.f84a = wA;
        throw null;
    }
}
