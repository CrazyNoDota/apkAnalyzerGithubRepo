package b0;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f2759a;

    static {
        m eVar;
        try {
            eVar = new n((WebViewProviderFactoryBoundaryInterface) T2.a.e(WebViewProviderFactoryBoundaryInterface.class, M0.a.p()));
        } catch (ClassNotFoundException unused) {
            eVar = new e();
        } catch (IllegalAccessException e) {
            e = e;
            throw new RuntimeException(e);
        } catch (NoSuchMethodException e3) {
            e = e3;
            throw new RuntimeException(e);
        } catch (InvocationTargetException e4) {
            e = e4;
            throw new RuntimeException(e);
        }
        f2759a = eVar;
    }
}
