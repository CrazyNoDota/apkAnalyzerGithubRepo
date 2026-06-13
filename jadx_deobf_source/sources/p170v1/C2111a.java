package p170v1;

import java.util.Map;
import p163t1.C2074b;
import p163t1.InterfaceC2076d;
import p163t1.InterfaceC2077e;
import p173w1.C2124f;

/* JADX INFO: renamed from: v1.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2111a implements InterfaceC2076d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5716a;

    @Override // p163t1.InterfaceC2073a
    /* JADX INFO: renamed from: a */
    public final void mo742a(Object obj, Object obj2) {
        switch (this.f5716a) {
            case 0:
                throw new C2074b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                InterfaceC2077e interfaceC2077e = (InterfaceC2077e) obj2;
                interfaceC2077e.mo3916c(C2124f.f5745g, entry.getKey());
                interfaceC2077e.mo3916c(C2124f.f5746h, entry.getValue());
                return;
            default:
                throw new C2074b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
