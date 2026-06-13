package p183z1;

import com.google.firebase.iid.Registrar;
import p081W0.AbstractC0804h;
import p081W0.InterfaceC0797a;
import p108e1.C1338n;
import p149p1.InterfaceC1927c;

/* JADX INFO: renamed from: z1.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2184e implements InterfaceC1927c, InterfaceC0797a {

    /* JADX INFO: renamed from: g */
    public static final C2184e f5868g = new C2184e(0);

    /* JADX INFO: renamed from: h */
    public static final C2184e f5869h = new C2184e(1);

    /* JADX INFO: renamed from: i */
    public static final C2184e f5870i = new C2184e(2);

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f5871f;

    public /* synthetic */ C2184e(int i3) {
        this.f5871f = i3;
    }

    @Override // p149p1.InterfaceC1927c
    /* JADX INFO: renamed from: d */
    public Object mo154d(C1338n c1338n) {
        switch (this.f5871f) {
            case 0:
                return Registrar.lambda$getComponents$0$Registrar(c1338n);
            default:
                return Registrar.lambda$getComponents$1$Registrar(c1338n);
        }
    }

    @Override // p081W0.InterfaceC0797a
    /* JADX INFO: renamed from: m */
    public Object mo156m(AbstractC0804h abstractC0804h) {
        return ((C2183d) abstractC0804h.mo1490c()).f5867a;
    }
}
