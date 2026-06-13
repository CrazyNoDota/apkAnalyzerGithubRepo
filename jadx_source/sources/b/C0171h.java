package b;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.z;
import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: b.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0171h implements androidx.lifecycle.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0175l f2716b;

    public /* synthetic */ C0171h(AbstractActivityC0175l abstractActivityC0175l, int i3) {
        this.f2715a = i3;
        this.f2716b = abstractActivityC0175l;
    }

    @Override // androidx.lifecycle.j
    public final void a(androidx.lifecycle.k kVar, androidx.lifecycle.e eVar) {
        switch (this.f2715a) {
            case 0:
                if (eVar == androidx.lifecycle.e.ON_STOP) {
                    Window window = this.f2716b.getWindow();
                    View viewPeekDecorView = window != null ? window.peekDecorView() : null;
                    if (viewPeekDecorView != null) {
                        viewPeekDecorView.cancelPendingInputEvents();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (eVar == androidx.lifecycle.e.ON_DESTROY) {
                    this.f2716b.f2722g.f2785b = null;
                    if (!this.f2716b.isChangingConfigurations()) {
                        K1.c cVarD = this.f2716b.d();
                        for (z zVar : ((LinkedHashMap) cVarD.f970g).values()) {
                            HashMap map = zVar.f2596a;
                            if (map != null) {
                                synchronized (map) {
                                    try {
                                        for (Object obj : zVar.f2596a.values()) {
                                            if (obj instanceof Closeable) {
                                                try {
                                                    ((Closeable) obj).close();
                                                } catch (IOException e) {
                                                    throw new RuntimeException(e);
                                                }
                                            }
                                        }
                                    } finally {
                                    }
                                }
                            }
                            LinkedHashSet linkedHashSet = zVar.f2597b;
                            if (linkedHashSet != null) {
                                synchronized (linkedHashSet) {
                                    try {
                                        for (Closeable closeable : zVar.f2597b) {
                                            if (closeable != null) {
                                                try {
                                                    closeable.close();
                                                } catch (IOException e3) {
                                                    throw new RuntimeException(e3);
                                                }
                                            }
                                        }
                                    } finally {
                                    }
                                }
                                zVar.f2597b.clear();
                            }
                            zVar.a();
                        }
                        ((LinkedHashMap) cVarD.f970g).clear();
                    }
                    ExecutorC0174k executorC0174k = this.f2716b.f2728m;
                    AbstractActivityC0175l abstractActivityC0175l = executorC0174k.f2721i;
                    abstractActivityC0175l.getWindow().getDecorView().removeCallbacks(executorC0174k);
                    abstractActivityC0175l.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(executorC0174k);
                    return;
                }
                return;
            case 2:
                AbstractActivityC0175l abstractActivityC0175l2 = this.f2716b;
                if (abstractActivityC0175l2.f2726k == null) {
                    C0173j c0173j = (C0173j) abstractActivityC0175l2.getLastNonConfigurationInstance();
                    if (c0173j != null) {
                        abstractActivityC0175l2.f2726k = c0173j.f2717a;
                    }
                    if (abstractActivityC0175l2.f2726k == null) {
                        abstractActivityC0175l2.f2726k = new K1.c(29);
                    }
                }
                abstractActivityC0175l2.f2724i.b(this);
                return;
            default:
                if (eVar != androidx.lifecycle.e.ON_CREATE || Build.VERSION.SDK_INT < 33) {
                    return;
                }
                F0.m mVar = this.f2716b.f2727l;
                OnBackInvokedDispatcher onBackInvokedDispatcherA = AbstractC0172i.a((AbstractActivityC0175l) kVar);
                mVar.getClass();
                A2.i.e(onBackInvokedDispatcherA, "invoker");
                mVar.f299f = onBackInvokedDispatcherA;
                OnBackInvokedDispatcher onBackInvokedDispatcher = (OnBackInvokedDispatcher) mVar.f299f;
                OnBackInvokedCallback onBackInvokedCallback = (OnBackInvokedCallback) mVar.e;
                if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
                    return;
                }
                C0178o c0178o = C0178o.f2742a;
                if (mVar.f295a) {
                    c0178o.c(onBackInvokedDispatcher, onBackInvokedCallback);
                    mVar.f295a = false;
                    return;
                }
                return;
        }
    }
}
