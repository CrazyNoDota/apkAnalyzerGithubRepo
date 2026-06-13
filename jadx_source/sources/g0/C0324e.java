package g0;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.layout.WindowLayoutComponent;
import c0.C0186a;
import d0.AbstractC0302e;

/* JADX INFO: renamed from: g0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0324e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClassLoader f3450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0186a f3451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0186a f3452c;

    public C0324e(ClassLoader classLoader, C0186a c0186a) {
        this.f3450a = classLoader;
        this.f3451b = c0186a;
        this.f3452c = new C0186a(classLoader);
    }

    public final WindowLayoutComponent a() {
        C0186a c0186a = this.f3452c;
        c0186a.getClass();
        boolean zB = false;
        try {
            A2.i.d(c0186a.f2786a.loadClass("androidx.window.extensions.WindowExtensionsProvider"), "loader.loadClass(WindowE…XTENSIONS_PROVIDER_CLASS)");
            if (M0.a.K("WindowExtensionsProvider#getWindowExtensions is not valid", new N.d(3, c0186a)) && M0.a.K("WindowExtensions#getWindowLayoutComponent is not valid", new C0323d(this, 3)) && M0.a.K("FoldingFeature class is not valid", new C0323d(this, 0))) {
                int iA = AbstractC0302e.a();
                if (iA == 1) {
                    zB = b();
                } else if (2 <= iA && iA <= Integer.MAX_VALUE && b()) {
                    if (M0.a.K("WindowLayoutComponent#addWindowLayoutInfoListener(" + Context.class.getName() + ", androidx.window.extensions.core.util.function.Consumer) is not valid", new C0323d(this, 2))) {
                        zB = true;
                    }
                }
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        if (!zB) {
            return null;
        }
        try {
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (UnsupportedOperationException unused2) {
            return null;
        }
    }

    public final boolean b() {
        return M0.a.K("WindowLayoutComponent#addWindowLayoutInfoListener(" + Activity.class.getName() + ", java.util.function.Consumer) is not valid", new C0323d(this, 1));
    }
}
