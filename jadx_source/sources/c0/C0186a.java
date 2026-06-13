package c0;

import A2.e;
import A2.i;
import android.app.Activity;
import d0.C0300c;
import d0.C0301d;
import i0.C0360b;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;

/* JADX INFO: renamed from: c0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0186a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClassLoader f2786a;

    public /* synthetic */ C0186a(ClassLoader classLoader) {
        this.f2786a = classLoader;
    }

    public C0301d a(Object obj, e eVar, Activity activity, C0360b c0360b) throws IllegalAccessException, InvocationTargetException {
        C0300c c0300c = new C0300c(eVar, c0360b);
        Object objNewProxyInstance = Proxy.newProxyInstance(this.f2786a, new Class[]{b()}, c0300c);
        i.d(objNewProxyInstance, "newProxyInstance(loader,…onsumerClass()), handler)");
        obj.getClass().getMethod("addWindowLayoutInfoListener", Activity.class, b()).invoke(obj, activity, objNewProxyInstance);
        return new C0301d(obj.getClass().getMethod("removeWindowLayoutInfoListener", b()), obj, objNewProxyInstance);
    }

    public Class b() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.f2786a.loadClass("java.util.function.Consumer");
        i.d(clsLoadClass, "loader.loadClass(\"java.util.function.Consumer\")");
        return clsLoadClass;
    }
}
