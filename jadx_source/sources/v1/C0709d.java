package v1;

import java.util.Date;
import java.util.HashMap;
import t1.InterfaceC0690d;
import t1.InterfaceC0692f;
import t1.InterfaceC0693g;
import u1.InterfaceC0701a;

/* JADX INFO: renamed from: v1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0709d implements InterfaceC0701a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0707b f5464f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0707b f5465g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f5467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f5468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0706a f5469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5470d;
    public static final C0706a e = new C0706a(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0708c f5466h = new C0708c();

    /* JADX WARN: Type inference failed for: r0v1, types: [v1.b] */
    /* JADX WARN: Type inference failed for: r0v2, types: [v1.b] */
    static {
        final int i3 = 0;
        f5464f = new InterfaceC0692f() { // from class: v1.b
            @Override // t1.InterfaceC0687a
            public final void a(Object obj, Object obj2) {
                switch (i3) {
                    case 0:
                        ((InterfaceC0693g) obj2).a((String) obj);
                        break;
                    default:
                        ((InterfaceC0693g) obj2).b(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final int i4 = 1;
        f5465g = new InterfaceC0692f() { // from class: v1.b
            @Override // t1.InterfaceC0687a
            public final void a(Object obj, Object obj2) {
                switch (i4) {
                    case 0:
                        ((InterfaceC0693g) obj2).a((String) obj);
                        break;
                    default:
                        ((InterfaceC0693g) obj2).b(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public C0709d() {
        HashMap map = new HashMap();
        this.f5467a = map;
        HashMap map2 = new HashMap();
        this.f5468b = map2;
        this.f5469c = e;
        this.f5470d = false;
        map2.put(String.class, f5464f);
        map.remove(String.class);
        map2.put(Boolean.class, f5465g);
        map.remove(Boolean.class);
        map2.put(Date.class, f5466h);
        map.remove(Date.class);
    }

    public final InterfaceC0701a a(Class cls, InterfaceC0690d interfaceC0690d) {
        this.f5467a.put(cls, interfaceC0690d);
        this.f5468b.remove(cls);
        return this;
    }
}
