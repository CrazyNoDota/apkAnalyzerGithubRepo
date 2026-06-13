package p052N2;

import p034I2.InterfaceC0372u;
import p157r2.InterfaceC2047i;

/* JADX INFO: renamed from: N2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0557e implements InterfaceC0372u {

    /* JADX INFO: renamed from: f */
    public final InterfaceC2047i f1293f;

    public C0557e(InterfaceC2047i interfaceC2047i) {
        this.f1293f = interfaceC2047i;
    }

    @Override // p034I2.InterfaceC0372u
    /* JADX INFO: renamed from: j */
    public final InterfaceC2047i mo810j() {
        return this.f1293f;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.f1293f + ')';
    }
}
