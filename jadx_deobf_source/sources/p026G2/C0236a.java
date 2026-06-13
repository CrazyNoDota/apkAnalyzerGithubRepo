package p026G2;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: G2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0236a implements InterfaceC0237b {

    /* JADX INFO: renamed from: a */
    public final AtomicReference f470a;

    public C0236a(C0240e c0240e) {
        this.f470a = new AtomicReference(c0240e);
    }

    @Override // p026G2.InterfaceC0237b
    public final Iterator iterator() {
        InterfaceC0237b interfaceC0237b = (InterfaceC0237b) this.f470a.getAndSet(null);
        if (interfaceC0237b != null) {
            return interfaceC0237b.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
