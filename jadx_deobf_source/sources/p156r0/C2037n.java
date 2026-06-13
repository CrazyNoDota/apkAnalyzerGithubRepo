package p156r0;

import java.util.Set;
import p033I1.C0273E;
import p144o0.C1905c;
import p144o0.InterfaceC1907e;
import p144o0.InterfaceC1908f;

/* JADX INFO: renamed from: r0.n */
/* JADX INFO: loaded from: classes.dex */
public final class C2037n implements InterfaceC1908f {

    /* JADX INFO: renamed from: a */
    public final Set f5610a;

    /* JADX INFO: renamed from: b */
    public final C2032i f5611b;

    /* JADX INFO: renamed from: c */
    public final C2038o f5612c;

    public C2037n(Set set, C2032i c2032i, C2038o c2038o) {
        this.f5610a = set;
        this.f5611b = c2032i;
        this.f5612c = c2038o;
    }

    /* JADX INFO: renamed from: a */
    public final C0273E m3895a(String str, C1905c c1905c, InterfaceC1907e interfaceC1907e) {
        Set set = this.f5610a;
        if (set.contains(c1905c)) {
            return new C0273E(this.f5611b, str, c1905c, interfaceC1907e, this.f5612c, 4);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", c1905c, set));
    }
}
