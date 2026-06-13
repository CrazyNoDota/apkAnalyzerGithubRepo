package r0;

import I1.E;
import java.util.Set;
import o0.C0622c;
import o0.InterfaceC0624e;

/* JADX INFO: loaded from: classes.dex */
public final class n implements o0.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f5359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f5360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f5361c;

    public n(Set set, i iVar, o oVar) {
        this.f5359a = set;
        this.f5360b = iVar;
        this.f5361c = oVar;
    }

    public final E a(String str, C0622c c0622c, InterfaceC0624e interfaceC0624e) {
        Set set = this.f5359a;
        if (set.contains(c0622c)) {
            return new E(this.f5360b, str, c0622c, interfaceC0624e, this.f5361c, 4);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", c0622c, set));
    }
}
