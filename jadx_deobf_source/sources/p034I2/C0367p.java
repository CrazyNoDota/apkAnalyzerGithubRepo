package p034I2;

import p003A2.AbstractC0012j;
import p157r2.InterfaceC2045g;
import p157r2.InterfaceC2047i;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: I2.p */
/* JADX INFO: loaded from: classes.dex */
public final class C0367p extends AbstractC0012j implements InterfaceC2203p {

    /* JADX INFO: renamed from: h */
    public static final C0367p f759h = new C0367p(2, 0);

    /* JADX INFO: renamed from: i */
    public static final C0367p f760i = new C0367p(2, 1);

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f761g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0367p(int i3, int i4) {
        super(i3);
        this.f761g = i4;
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        switch (this.f761g) {
            case 0:
                return ((InterfaceC2047i) obj).mo830d((InterfaceC2045g) obj2);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            default:
                return ((InterfaceC2047i) obj).mo830d((InterfaceC2045g) obj2);
        }
    }
}
