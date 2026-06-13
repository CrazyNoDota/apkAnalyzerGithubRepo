package p096b0;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import p046M0.AbstractC0511a;
import p074T2.AbstractC0776a;

/* JADX INFO: renamed from: b0.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1019l {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC1020m f2894a;

    static {
        InterfaceC1020m c1012e;
        try {
            c1012e = new C1021n((WebViewProviderFactoryBoundaryInterface) AbstractC0776a.m1438e(WebViewProviderFactoryBoundaryInterface.class, AbstractC0511a.m1032p()));
        } catch (ClassNotFoundException unused) {
            c1012e = new C1012e();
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
        f2894a = c1012e;
    }
}
