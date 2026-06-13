package b2;

import I1.C;
import android.util.Log;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2771c;

    public /* synthetic */ b(Object obj, int i3, Object obj2) {
        this.f2769a = i3;
        this.f2771c = obj;
        this.f2770b = obj2;
    }

    @Override // b2.f
    public final void a(ByteBuffer byteBuffer) {
        switch (this.f2769a) {
            case 0:
                C c3 = (C) this.f2771c;
                try {
                    ((d) this.f2770b).f(((l) c3.f514h).a(byteBuffer));
                } catch (RuntimeException e) {
                    Log.e("BasicMessageChannel#" + ((String) c3.f512f), "Failed to handle message reply", e);
                    return;
                }
                break;
            default:
                C0.d dVar = (C0.d) this.f2771c;
                n nVar = (n) this.f2770b;
                try {
                    if (byteBuffer == null) {
                        nVar.c();
                    } else {
                        try {
                            nVar.b(((o) dVar.f117i).c(byteBuffer));
                        } catch (i e3) {
                            nVar.a(e3.f2774f, e3.getMessage(), e3.f2775g);
                        }
                    }
                } catch (RuntimeException e4) {
                    Log.e("MethodChannel#" + ((String) dVar.f115g), "Failed to handle method call result", e4);
                    return;
                }
                break;
        }
    }
}
