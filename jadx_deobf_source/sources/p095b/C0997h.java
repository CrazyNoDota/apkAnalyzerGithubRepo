package p095b;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.C0989z;
import androidx.lifecycle.EnumC0968e;
import androidx.lifecycle.InterfaceC0973j;
import androidx.lifecycle.InterfaceC0974k;
import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import p003A2.AbstractC0011i;
import p021F0.C0178m;
import p040K1.C0448c;

/* JADX INFO: renamed from: b.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0997h implements InterfaceC0973j {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2848a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractActivityC1001l f2849b;

    public /* synthetic */ C0997h(AbstractActivityC1001l abstractActivityC1001l, int i3) {
        this.f2848a = i3;
        this.f2849b = abstractActivityC1001l;
    }

    @Override // androidx.lifecycle.InterfaceC0973j
    /* JADX INFO: renamed from: a */
    public final void mo1460a(InterfaceC0974k interfaceC0974k, EnumC0968e enumC0968e) {
        switch (this.f2848a) {
            case 0:
                if (enumC0968e == EnumC0968e.ON_STOP) {
                    Window window = this.f2849b.getWindow();
                    View viewPeekDecorView = window != null ? window.peekDecorView() : null;
                    if (viewPeekDecorView != null) {
                        viewPeekDecorView.cancelPendingInputEvents();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (enumC0968e == EnumC0968e.ON_DESTROY) {
                    this.f2849b.f2855g.f2920b = null;
                    if (!this.f2849b.isChangingConfigurations()) {
                        C0448c c0448cMo1121d = this.f2849b.mo1121d();
                        for (C0989z c0989z : ((LinkedHashMap) c0448cMo1121d.f1015g).values()) {
                            HashMap map = c0989z.f2723a;
                            if (map != null) {
                                synchronized (map) {
                                    try {
                                        for (Object obj : c0989z.f2723a.values()) {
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
                            LinkedHashSet linkedHashSet = c0989z.f2724b;
                            if (linkedHashSet != null) {
                                synchronized (linkedHashSet) {
                                    try {
                                        for (Closeable closeable : c0989z.f2724b) {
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
                                c0989z.f2724b.clear();
                            }
                            c0989z.m2137a();
                        }
                        ((LinkedHashMap) c0448cMo1121d.f1015g).clear();
                    }
                    ExecutorC1000k executorC1000k = this.f2849b.f2861m;
                    AbstractActivityC1001l abstractActivityC1001l = executorC1000k.f2854i;
                    abstractActivityC1001l.getWindow().getDecorView().removeCallbacks(executorC1000k);
                    abstractActivityC1001l.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(executorC1000k);
                    return;
                }
                return;
            case 2:
                AbstractActivityC1001l abstractActivityC1001l2 = this.f2849b;
                if (abstractActivityC1001l2.f2859k == null) {
                    C0999j c0999j = (C0999j) abstractActivityC1001l2.getLastNonConfigurationInstance();
                    if (c0999j != null) {
                        abstractActivityC1001l2.f2859k = c0999j.f2850a;
                    }
                    if (abstractActivityC1001l2.f2859k == null) {
                        abstractActivityC1001l2.f2859k = new C0448c(29);
                    }
                }
                abstractActivityC1001l2.f2857i.mo2118b(this);
                return;
            default:
                if (enumC0968e != EnumC0968e.ON_CREATE || Build.VERSION.SDK_INT < 33) {
                    return;
                }
                C0178m c0178m = this.f2849b.f2860l;
                OnBackInvokedDispatcher onBackInvokedDispatcherM2185a = AbstractC0998i.m2185a((AbstractActivityC1001l) interfaceC0974k);
                c0178m.getClass();
                AbstractC0011i.m26e(onBackInvokedDispatcherM2185a, "invoker");
                c0178m.f321f = onBackInvokedDispatcherM2185a;
                OnBackInvokedDispatcher onBackInvokedDispatcher = (OnBackInvokedDispatcher) c0178m.f321f;
                OnBackInvokedCallback onBackInvokedCallback = (OnBackInvokedCallback) c0178m.f320e;
                if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
                    return;
                }
                C1004o c1004o = C1004o.f2876a;
                if (c0178m.f316a) {
                    c1004o.m2195c(onBackInvokedDispatcher, onBackInvokedCallback);
                    c0178m.f316a = false;
                    return;
                }
                return;
        }
    }
}
