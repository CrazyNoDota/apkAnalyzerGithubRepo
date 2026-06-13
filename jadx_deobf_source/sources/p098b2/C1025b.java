package p098b2;

import android.util.Log;
import java.nio.ByteBuffer;
import p009C0.C0098d;
import p033I1.C0271C;

/* JADX INFO: renamed from: b2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1025b implements InterfaceC1029f {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2904a;

    /* JADX INFO: renamed from: b */
    public final Object f2905b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f2906c;

    public /* synthetic */ C1025b(Object obj, int i3, Object obj2) {
        this.f2904a = i3;
        this.f2906c = obj;
        this.f2905b = obj2;
    }

    @Override // p098b2.InterfaceC1029f
    /* JADX INFO: renamed from: a */
    public final void mo1254a(ByteBuffer byteBuffer) {
        switch (this.f2904a) {
            case 0:
                C0271C c0271c = (C0271C) this.f2906c;
                try {
                    ((InterfaceC1027d) this.f2905b).mo747f(((InterfaceC1035l) c0271c.f548h).mo2239a(byteBuffer));
                } catch (RuntimeException e) {
                    Log.e("BasicMessageChannel#" + ((String) c0271c.f546f), "Failed to handle message reply", e);
                    return;
                }
                break;
            default:
                C0098d c0098d = (C0098d) this.f2906c;
                InterfaceC1037n interfaceC1037n = (InterfaceC1037n) this.f2905b;
                try {
                    if (byteBuffer == null) {
                        interfaceC1037n.mo1062c();
                    } else {
                        try {
                            interfaceC1037n.mo1061b(((InterfaceC1038o) c0098d.f126i).mo2243c(byteBuffer));
                        } catch (C1032i e3) {
                            interfaceC1037n.mo1060a(e3.f2909f, e3.getMessage(), e3.f2910g);
                        }
                    }
                } catch (RuntimeException e4) {
                    Log.e("MethodChannel#" + ((String) c0098d.f124g), "Failed to handle method call result", e4);
                    return;
                }
                break;
        }
    }
}
