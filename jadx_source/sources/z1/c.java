package z1;

import W0.q;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.util.Pair;
import b0.o;
import b2.C0184a;
import com.google.firebase.iid.FirebaseInstanceId;
import e1.n;
import java.util.concurrent.ThreadPoolExecutor;
import o.C0609b;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements W0.a, W0.g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final FirebaseInstanceId f5600f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f5601g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f5602h;

    public c(FirebaseInstanceId firebaseInstanceId, String str, String str2) {
        this.f5600f = firebaseInstanceId;
        this.f5601g = str;
        this.f5602h = str2;
    }

    @Override // W0.g
    public q a(Object obj) {
        FirebaseInstanceId firebaseInstanceId = this.f5600f;
        String str = this.f5601g;
        String str2 = this.f5602h;
        String str3 = (String) obj;
        C0184a c0184a = FirebaseInstanceId.f3257j;
        String strG = firebaseInstanceId.g();
        String strA = firebaseInstanceId.f3262c.a();
        synchronized (c0184a) {
            String strA2 = h.a(str3, strA, System.currentTimeMillis());
            if (strA2 != null) {
                SharedPreferences.Editor editorEdit = ((SharedPreferences) c0184a.f2767g).edit();
                editorEdit.putString(C0184a.s(strG, str, str2), strA2);
                editorEdit.commit();
            }
        }
        return M0.a.r(new d(str3));
    }

    @Override // W0.a
    public Object m(W0.h hVar) {
        FirebaseInstanceId firebaseInstanceId = this.f5600f;
        String str = this.f5601g;
        String str2 = this.f5602h;
        String strF = firebaseInstanceId.f();
        h hVarI = firebaseInstanceId.i(str, str2);
        if (!firebaseInstanceId.l(hVarI)) {
            return M0.a.r(new d(hVarI.f5615a));
        }
        C0184a c0184a = firebaseInstanceId.e;
        synchronized (c0184a) {
            Pair pair = new Pair(str, str2);
            W0.h hVar2 = (W0.h) ((C0609b) c0184a.f2768h).getOrDefault(pair, null);
            if (hVar2 != null) {
                if (Log.isLoggable("FirebaseInstanceId", 3)) {
                    String strValueOf = String.valueOf(pair);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 29);
                    sb.append("Joining ongoing request for: ");
                    sb.append(strValueOf);
                    Log.d("FirebaseInstanceId", sb.toString());
                }
                return hVar2;
            }
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String strValueOf2 = String.valueOf(pair);
                StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 24);
                sb2.append("Making new request for: ");
                sb2.append(strValueOf2);
                Log.d("FirebaseInstanceId", sb2.toString());
            }
            n nVar = firebaseInstanceId.f3263d;
            nVar.getClass();
            q qVarK = nVar.s(strF, str, str2, new Bundle()).i(a.f5596g, new o(16, nVar)).k(firebaseInstanceId.f3260a, new c(firebaseInstanceId, str, str2, strF));
            qVarK.a(a.f5598i, new C0184a(firebaseInstanceId, hVarI, 19, false));
            q qVarJ = qVarK.j((ThreadPoolExecutor) c0184a.f2767g, new C0184a(c0184a, pair, 20, false));
            ((C0609b) c0184a.f2768h).put(pair, qVarJ);
            return qVarJ;
        }
    }

    public c(FirebaseInstanceId firebaseInstanceId, String str, String str2, String str3) {
        this.f5600f = firebaseInstanceId;
        this.f5601g = str;
        this.f5602h = str2;
    }
}
