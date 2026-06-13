package v1;

import java.util.Map;
import t1.C0688b;
import t1.InterfaceC0690d;
import t1.InterfaceC0691e;
import w1.f;

/* JADX INFO: renamed from: v1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0706a implements InterfaceC0690d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5461a;

    @Override // t1.InterfaceC0687a
    public final void a(Object obj, Object obj2) {
        switch (this.f5461a) {
            case 0:
                throw new C0688b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                InterfaceC0691e interfaceC0691e = (InterfaceC0691e) obj2;
                interfaceC0691e.c(f.f5487g, entry.getKey());
                interfaceC0691e.c(f.f5488h, entry.getValue());
                return;
            default:
                throw new C0688b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
