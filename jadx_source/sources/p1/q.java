package p1;

import java.util.Set;
import m1.C0551b;
import x1.C0727a;

/* JADX INFO: loaded from: classes.dex */
public final class q implements x1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f5159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x1.b f5160b;

    public q(Set set, x1.b bVar) {
        this.f5159a = set;
        this.f5160b = bVar;
    }

    @Override // x1.b
    public final void a(C0727a c0727a) {
        if (this.f5159a.contains(C0551b.class)) {
            this.f5160b.a(c0727a);
            return;
        }
        throw new H0.b("Attempting to publish an undeclared event " + c0727a + ".");
    }
}
