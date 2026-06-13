package C1;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.lang.reflect.InvocationTargetException;
import k.d0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements B1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f154b;

    public /* synthetic */ b(int i3, Object obj) {
        this.f153a = i3;
        this.f154b = obj;
    }

    @Override // B1.a
    public final Object get() {
        switch (this.f153a) {
            case 0:
                return new D1.c((m1.g) this.f154b);
            case 1:
                String str = (String) this.f154b;
                try {
                    Class<?> cls = Class.forName(str);
                    if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                        return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
                    }
                    throw new p1.k("Class " + str + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                } catch (ClassNotFoundException unused) {
                    Log.w("ComponentDiscovery", "Class " + str + " is not an found.");
                    return null;
                } catch (IllegalAccessException e) {
                    throw new p1.k(d0.b("Could not instantiate ", str, "."), e);
                } catch (InstantiationException e3) {
                    throw new p1.k(d0.b("Could not instantiate ", str, "."), e3);
                } catch (NoSuchMethodException e4) {
                    throw new p1.k(A2.h.l("Could not instantiate ", str), e4);
                } catch (InvocationTargetException e5) {
                    throw new p1.k(A2.h.l("Could not instantiate ", str), e5);
                }
            default:
                return (ComponentRegistrar) this.f154b;
        }
    }
}
