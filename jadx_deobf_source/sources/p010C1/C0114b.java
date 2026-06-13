package p010C1;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.lang.reflect.InvocationTargetException;
import p003A2.AbstractC0010h;
import p006B1.InterfaceC0075a;
import p014D1.C0147c;
import p128k.AbstractC1664d0;
import p137m1.C1825g;
import p149p1.C1935k;

/* JADX INFO: renamed from: C1.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0114b implements InterfaceC0075a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f164a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f165b;

    public /* synthetic */ C0114b(int i3, Object obj) {
        this.f164a = i3;
        this.f165b = obj;
    }

    @Override // p006B1.InterfaceC0075a
    public final Object get() {
        switch (this.f164a) {
            case 0:
                return new C0147c((C1825g) this.f165b);
            case 1:
                String str = (String) this.f165b;
                try {
                    Class<?> cls = Class.forName(str);
                    if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                        return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
                    }
                    throw new C1935k("Class " + str + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                } catch (ClassNotFoundException unused) {
                    Log.w("ComponentDiscovery", "Class " + str + " is not an found.");
                    return null;
                } catch (IllegalAccessException e) {
                    throw new C1935k(AbstractC1664d0.m3552b("Could not instantiate ", str, "."), e);
                } catch (InstantiationException e3) {
                    throw new C1935k(AbstractC1664d0.m3552b("Could not instantiate ", str, "."), e3);
                } catch (NoSuchMethodException e4) {
                    throw new C1935k(AbstractC0010h.m17l("Could not instantiate ", str), e4);
                } catch (InvocationTargetException e5) {
                    throw new C1935k(AbstractC0010h.m17l("Could not instantiate ", str), e5);
                }
            default:
                return (ComponentRegistrar) this.f165b;
        }
    }
}
