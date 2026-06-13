package I2;

import r2.InterfaceC0673g;
import r2.InterfaceC0675i;

/* JADX INFO: renamed from: I2.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0060p extends A2.j implements z2.p {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0060p f717h = new C0060p(2, 0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0060p f718i = new C0060p(2, 1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f719g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0060p(int i3, int i4) {
        super(i3);
        this.f719g = i4;
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        switch (this.f719g) {
            case 0:
                return ((InterfaceC0675i) obj).d((InterfaceC0673g) obj2);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            default:
                return ((InterfaceC0675i) obj).d((InterfaceC0673g) obj2);
        }
    }
}
