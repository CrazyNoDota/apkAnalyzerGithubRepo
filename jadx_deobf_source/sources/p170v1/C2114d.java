package p170v1;

import java.util.Date;
import java.util.HashMap;
import p163t1.InterfaceC2076d;
import p163t1.InterfaceC2078f;
import p163t1.InterfaceC2079g;
import p167u1.InterfaceC2102a;

/* JADX INFO: renamed from: v1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2114d implements InterfaceC2102a {

    /* JADX INFO: renamed from: f */
    public static final C2112b f5720f;

    /* JADX INFO: renamed from: g */
    public static final C2112b f5721g;

    /* JADX INFO: renamed from: a */
    public final HashMap f5723a;

    /* JADX INFO: renamed from: b */
    public final HashMap f5724b;

    /* JADX INFO: renamed from: c */
    public final C2111a f5725c;

    /* JADX INFO: renamed from: d */
    public boolean f5726d;

    /* JADX INFO: renamed from: e */
    public static final C2111a f5719e = new C2111a(0);

    /* JADX INFO: renamed from: h */
    public static final C2113c f5722h = new C2113c();

    /* JADX WARN: Type inference failed for: r0v1, types: [v1.b] */
    /* JADX WARN: Type inference failed for: r0v2, types: [v1.b] */
    static {
        final int i3 = 0;
        f5720f = new InterfaceC2078f() { // from class: v1.b
            @Override // p163t1.InterfaceC2073a
            /* JADX INFO: renamed from: a */
            public final void mo742a(Object obj, Object obj2) {
                switch (i3) {
                    case 0:
                        ((InterfaceC2079g) obj2).mo3919a((String) obj);
                        break;
                    default:
                        ((InterfaceC2079g) obj2).mo3920b(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final int i4 = 1;
        f5721g = new InterfaceC2078f() { // from class: v1.b
            @Override // p163t1.InterfaceC2073a
            /* JADX INFO: renamed from: a */
            public final void mo742a(Object obj, Object obj2) {
                switch (i4) {
                    case 0:
                        ((InterfaceC2079g) obj2).mo3919a((String) obj);
                        break;
                    default:
                        ((InterfaceC2079g) obj2).mo3920b(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public C2114d() {
        HashMap map = new HashMap();
        this.f5723a = map;
        HashMap map2 = new HashMap();
        this.f5724b = map2;
        this.f5725c = f5719e;
        this.f5726d = false;
        map2.put(String.class, f5720f);
        map.remove(String.class);
        map2.put(Boolean.class, f5721g);
        map.remove(Boolean.class);
        map2.put(Date.class, f5722h);
        map.remove(Date.class);
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC2102a m3968a(Class cls, InterfaceC2076d interfaceC2076d) {
        this.f5723a.put(cls, interfaceC2076d);
        this.f5724b.remove(cls);
        return this;
    }
}
