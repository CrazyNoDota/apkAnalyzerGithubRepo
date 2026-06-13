package p149p1;

import p006B1.InterfaceC0075a;

/* JADX INFO: renamed from: p1.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1936l implements InterfaceC0075a {

    /* JADX INFO: renamed from: c */
    public static final Object f5388c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile Object f5389a = f5388c;

    /* JADX INFO: renamed from: b */
    public volatile InterfaceC0075a f5390b;

    public C1936l(InterfaceC0075a interfaceC0075a) {
        this.f5390b = interfaceC0075a;
    }

    @Override // p006B1.InterfaceC0075a
    public final Object get() {
        Object obj = this.f5389a;
        Object obj2 = f5388c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.f5389a;
                    if (obj == obj2) {
                        obj = this.f5390b.get();
                        this.f5389a = obj;
                        this.f5390b = null;
                    }
                } finally {
                }
            }
        }
        return obj;
    }
}
