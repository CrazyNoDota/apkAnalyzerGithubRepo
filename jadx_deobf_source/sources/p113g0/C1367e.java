package p113g0;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.layout.WindowLayoutComponent;
import p003A2.AbstractC0011i;
import p046M0.AbstractC0511a;
import p049N.C0541d;
import p100c0.C1045a;
import p104d0.AbstractC1315e;

/* JADX INFO: renamed from: g0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1367e {

    /* JADX INFO: renamed from: a */
    public final ClassLoader f3604a;

    /* JADX INFO: renamed from: b */
    public final C1045a f3605b;

    /* JADX INFO: renamed from: c */
    public final C1045a f3606c;

    public C1367e(ClassLoader classLoader, C1045a c1045a) {
        this.f3604a = classLoader;
        this.f3605b = c1045a;
        this.f3606c = new C1045a(classLoader);
    }

    /* JADX INFO: renamed from: a */
    public final WindowLayoutComponent m3042a() {
        C1045a c1045a = this.f3606c;
        c1045a.getClass();
        boolean zM3043b = false;
        try {
            AbstractC0011i.m25d(c1045a.f2921a.loadClass("androidx.window.extensions.WindowExtensionsProvider"), "loader.loadClass(WindowE…XTENSIONS_PROVIDER_CLASS)");
            if (AbstractC0511a.m1020K("WindowExtensionsProvider#getWindowExtensions is not valid", new C0541d(3, c1045a)) && AbstractC0511a.m1020K("WindowExtensions#getWindowLayoutComponent is not valid", new C1366d(this, 3)) && AbstractC0511a.m1020K("FoldingFeature class is not valid", new C1366d(this, 0))) {
                int iM2976a = AbstractC1315e.m2976a();
                if (iM2976a == 1) {
                    zM3043b = m3043b();
                } else if (2 <= iM2976a && iM2976a <= Integer.MAX_VALUE && m3043b()) {
                    if (AbstractC0511a.m1020K("WindowLayoutComponent#addWindowLayoutInfoListener(" + Context.class.getName() + ", androidx.window.extensions.core.util.function.Consumer) is not valid", new C1366d(this, 2))) {
                        zM3043b = true;
                    }
                }
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        if (!zM3043b) {
            return null;
        }
        try {
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (UnsupportedOperationException unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m3043b() {
        return AbstractC0511a.m1020K("WindowLayoutComponent#addWindowLayoutInfoListener(" + Activity.class.getName() + ", java.util.function.Consumer) is not valid", new C1366d(this, 1));
    }
}
