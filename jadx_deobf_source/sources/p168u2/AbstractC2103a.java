package p168u2;

import java.lang.reflect.Method;
import p003A2.AbstractC0011i;

/* JADX INFO: renamed from: u2.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2103a {

    /* JADX INFO: renamed from: a */
    public static final Method f5715a;

    static {
        Method method;
        Method[] methods = Throwable.class.getMethods();
        AbstractC0011i.m23b(methods);
        int length = methods.length;
        int i3 = 0;
        while (true) {
            method = null;
            if (i3 >= length) {
                break;
            }
            Method method2 = methods[i3];
            if (AbstractC0011i.m22a(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                AbstractC0011i.m25d(parameterTypes, "getParameterTypes(...)");
                if (AbstractC0011i.m22a(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                    method = method2;
                    break;
                }
            }
            i3++;
        }
        f5715a = method;
        int length2 = methods.length;
        for (int i4 = 0; i4 < length2 && !AbstractC0011i.m22a(methods[i4].getName(), "getSuppressed"); i4++) {
        }
    }
}
