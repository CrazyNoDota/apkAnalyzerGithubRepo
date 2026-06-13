package p104d0;

import androidx.window.extensions.WindowExtensionsProvider;
import p003A2.AbstractC0020r;

/* JADX INFO: renamed from: d0.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1315e {
    static {
        AbstractC0020r.m34a(AbstractC1315e.class).m4b();
    }

    /* JADX INFO: renamed from: a */
    public static int m2976a() {
        try {
            return WindowExtensionsProvider.getWindowExtensions().getVendorApiLevel();
        } catch (NoClassDefFoundError | UnsupportedOperationException unused) {
            return 0;
        }
    }
}
