package W1;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import io.flutter.plugin.platform.i;
import m2.C0568N;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ViewTreeObserver.OnGlobalFocusChangeListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1919f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View.OnFocusChangeListener f1920g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f1921h;

    public a(View.OnFocusChangeListener onFocusChangeListener, b bVar) {
        this.f1920g = onFocusChangeListener;
        this.f1921h = bVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        switch (this.f1919f) {
            case 0:
                b bVar = (b) this.f1921h;
                this.f1920g.onFocusChange(bVar, T2.a.S(bVar, new C0568N(5)));
                break;
            default:
                C0568N c0568n = new C0568N(5);
                i iVar = (i) this.f1921h;
                this.f1920g.onFocusChange(iVar, T2.a.S(iVar, c0568n));
                break;
        }
    }

    public a(i iVar, View.OnFocusChangeListener onFocusChangeListener) {
        this.f1921h = iVar;
        this.f1920g = onFocusChangeListener;
    }
}
