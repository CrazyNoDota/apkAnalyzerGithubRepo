package p100c0;

import android.app.Activity;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;
import p003A2.AbstractC0011i;
import p003A2.C0007e;
import p104d0.C1313c;
import p104d0.C1314d;
import p121i0.C1413b;

/* JADX INFO: renamed from: c0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1045a {

    /* JADX INFO: renamed from: a */
    public final ClassLoader f2921a;

    public /* synthetic */ C1045a(ClassLoader classLoader) {
        this.f2921a = classLoader;
    }

    /* JADX INFO: renamed from: a */
    public C1314d m2259a(Object obj, C0007e c0007e, Activity activity, C1413b c1413b) throws IllegalAccessException, InvocationTargetException {
        C1313c c1313c = new C1313c(c0007e, c1413b);
        Object objNewProxyInstance = Proxy.newProxyInstance(this.f2921a, new Class[]{m2260b()}, c1313c);
        AbstractC0011i.m25d(objNewProxyInstance, "newProxyInstance(loader,…onsumerClass()), handler)");
        obj.getClass().getMethod("addWindowLayoutInfoListener", Activity.class, m2260b()).invoke(obj, activity, objNewProxyInstance);
        return new C1314d(obj.getClass().getMethod("removeWindowLayoutInfoListener", m2260b()), obj, objNewProxyInstance);
    }

    /* JADX INFO: renamed from: b */
    public Class m2260b() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.f2921a.loadClass("java.util.function.Consumer");
        AbstractC0011i.m25d(clsLoadClass, "loader.loadClass(\"java.util.function.Consumer\")");
        return clsLoadClass;
    }
}
