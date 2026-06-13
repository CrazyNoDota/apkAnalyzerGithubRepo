package p183z1;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import com.google.firebase.iid.FirebaseInstanceId;
import java.io.IOException;
import p002A1.InterfaceC0002a;
import p033I1.C0311x;
import p046M0.AbstractC0511a;
import p081W0.AbstractC0806j;
import p081W0.C0813q;
import p096b0.C1022o;
import p098b2.C1024a;
import p108e1.C1338n;
import p137m1.C1825g;

/* JADX INFO: renamed from: z1.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2185f implements InterfaceC0002a {

    /* JADX INFO: renamed from: a */
    public final FirebaseInstanceId f5872a;

    public C2185f(FirebaseInstanceId firebaseInstanceId) {
        this.f5872a = firebaseInstanceId;
    }

    /* JADX INFO: renamed from: a */
    public final void m4025a(String str) throws IOException {
        FirebaseInstanceId firebaseInstanceId = this.f5872a;
        FirebaseInstanceId.m2943d(firebaseInstanceId.f3408b);
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IOException("MAIN_THREAD");
        }
        String strM2947f = firebaseInstanceId.m2947f();
        C1338n c1338n = firebaseInstanceId.f3410d;
        c1338n.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("delete", "1");
        firebaseInstanceId.m2945a(c1338n.m3024s(strM2947f, str, "*", bundle).m1502i(ExecutorC2180a.f5860g, new C1022o(16, c1338n)));
        C1024a c1024a = FirebaseInstanceId.f3404j;
        String strM2948g = firebaseInstanceId.m2948g();
        synchronized (c1024a) {
            String strM2218s = C1024a.m2218s(strM2948g, str, "*");
            SharedPreferences.Editor editorEdit = ((SharedPreferences) c1024a.f2902g).edit();
            editorEdit.remove(strM2218s);
            editorEdit.commit();
        }
    }

    /* JADX INFO: renamed from: b */
    public final C0813q m4026b() {
        FirebaseInstanceId firebaseInstanceId = this.f5872a;
        String strM2949h = firebaseInstanceId.m2949h();
        if (strM2949h != null) {
            return AbstractC0511a.m1033r(strM2949h);
        }
        C1825g c1825g = firebaseInstanceId.f3408b;
        FirebaseInstanceId.m2943d(c1825g);
        String strM764c = C0311x.m764c(c1825g);
        return AbstractC0511a.m1033r(null).m1503j(firebaseInstanceId.f3407a, new C2182c(firebaseInstanceId, strM764c, "*")).m1502i(AbstractC0806j.f1991a, C2184e.f5870i);
    }
}
