package p021F0;

import p054O0.HandlerC0599e;

/* JADX INFO: renamed from: F0.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0174i implements InterfaceC0167b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0169d f300a;

    public C0174i(C0169d c0169d) {
        this.f300a = c0169d;
    }

    @Override // p021F0.InterfaceC0167b
    /* JADX INFO: renamed from: a */
    public final void mo540a(boolean z3) {
        HandlerC0599e handlerC0599e = this.f300a.f298m;
        handlerC0599e.sendMessage(handlerC0599e.obtainMessage(1, Boolean.valueOf(z3)));
    }
}
