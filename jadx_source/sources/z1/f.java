package z1;

import I1.x;
import W0.j;
import W0.q;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import b0.o;
import b2.C0184a;
import com.google.firebase.iid.FirebaseInstanceId;
import e1.n;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class f implements A1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FirebaseInstanceId f5608a;

    public f(FirebaseInstanceId firebaseInstanceId) {
        this.f5608a = firebaseInstanceId;
    }

    public final void a(String str) throws IOException {
        FirebaseInstanceId firebaseInstanceId = this.f5608a;
        FirebaseInstanceId.d(firebaseInstanceId.f3261b);
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IOException("MAIN_THREAD");
        }
        String strF = firebaseInstanceId.f();
        n nVar = firebaseInstanceId.f3263d;
        nVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("delete", "1");
        firebaseInstanceId.a(nVar.s(strF, str, "*", bundle).i(a.f5596g, new o(16, nVar)));
        C0184a c0184a = FirebaseInstanceId.f3257j;
        String strG = firebaseInstanceId.g();
        synchronized (c0184a) {
            String strS = C0184a.s(strG, str, "*");
            SharedPreferences.Editor editorEdit = ((SharedPreferences) c0184a.f2767g).edit();
            editorEdit.remove(strS);
            editorEdit.commit();
        }
    }

    public final q b() {
        FirebaseInstanceId firebaseInstanceId = this.f5608a;
        String strH = firebaseInstanceId.h();
        if (strH != null) {
            return M0.a.r(strH);
        }
        m1.g gVar = firebaseInstanceId.f3261b;
        FirebaseInstanceId.d(gVar);
        String strC = x.c(gVar);
        return M0.a.r(null).j(firebaseInstanceId.f3260a, new c(firebaseInstanceId, strC, "*")).i(j.f1901a, e.f5606i);
    }
}
