package p082W1;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import io.flutter.plugin.platform.C1487i;
import p074T2.AbstractC0776a;
import p138m2.C1840N;

/* JADX INFO: renamed from: W1.a */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalFocusChangeListenerC0814a implements ViewTreeObserver.OnGlobalFocusChangeListener {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f2010f = 0;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ View.OnFocusChangeListener f2011g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ FrameLayout f2012h;

    public ViewTreeObserverOnGlobalFocusChangeListenerC0814a(View.OnFocusChangeListener onFocusChangeListener, C0815b c0815b) {
        this.f2011g = onFocusChangeListener;
        this.f2012h = c0815b;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        switch (this.f2010f) {
            case 0:
                C0815b c0815b = (C0815b) this.f2012h;
                this.f2011g.onFocusChange(c0815b, AbstractC0776a.m1423S(c0815b, new C1840N(5)));
                break;
            default:
                C1840N c1840n = new C1840N(5);
                C1487i c1487i = (C1487i) this.f2012h;
                this.f2011g.onFocusChange(c1487i, AbstractC0776a.m1423S(c1487i, c1840n));
                break;
        }
    }

    public ViewTreeObserverOnGlobalFocusChangeListenerC0814a(C1487i c1487i, View.OnFocusChangeListener onFocusChangeListener) {
        this.f2012h = c1487i;
        this.f2011g = onFocusChangeListener;
    }
}
