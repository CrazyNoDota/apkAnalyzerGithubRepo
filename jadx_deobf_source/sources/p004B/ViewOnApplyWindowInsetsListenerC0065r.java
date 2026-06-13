package p004B;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: renamed from: B.r */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnApplyWindowInsetsListenerC0065r implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a */
    public C0044W f91a = null;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f92b;

    public ViewOnApplyWindowInsetsListenerC0065r(View view, InterfaceC0060m interfaceC0060m) {
        this.f92b = view;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        C0044W c0044wM142a = C0044W.m142a(windowInsets, view);
        if (Build.VERSION.SDK_INT < 30) {
            AbstractC0066s.m226a(windowInsets, this.f92b);
            if (c0044wM142a.equals(this.f91a)) {
                throw null;
            }
        }
        this.f91a = c0044wM142a;
        throw null;
    }
}
