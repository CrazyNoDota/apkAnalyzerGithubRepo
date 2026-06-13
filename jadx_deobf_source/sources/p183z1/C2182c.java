package p183z1;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.util.Pair;
import com.google.firebase.iid.FirebaseInstanceId;
import java.util.concurrent.ThreadPoolExecutor;
import p046M0.AbstractC0511a;
import p081W0.AbstractC0804h;
import p081W0.C0813q;
import p081W0.InterfaceC0797a;
import p081W0.InterfaceC0803g;
import p096b0.C1022o;
import p098b2.C1024a;
import p108e1.C1338n;
import p143o.C1892b;

/* JADX INFO: renamed from: z1.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2182c implements InterfaceC0797a, InterfaceC0803g {

    /* JADX INFO: renamed from: f */
    public final FirebaseInstanceId f5864f;

    /* JADX INFO: renamed from: g */
    public final String f5865g;

    /* JADX INFO: renamed from: h */
    public final String f5866h;

    public C2182c(FirebaseInstanceId firebaseInstanceId, String str, String str2) {
        this.f5864f = firebaseInstanceId;
        this.f5865g = str;
        this.f5866h = str2;
    }

    @Override // p081W0.InterfaceC0803g
    /* JADX INFO: renamed from: a */
    public C0813q mo406a(Object obj) {
        FirebaseInstanceId firebaseInstanceId = this.f5864f;
        String str = this.f5865g;
        String str2 = this.f5866h;
        String str3 = (String) obj;
        C1024a c1024a = FirebaseInstanceId.f3404j;
        String strM2948g = firebaseInstanceId.m2948g();
        String strM765a = firebaseInstanceId.f3409c.m765a();
        synchronized (c1024a) {
            String strM4048a = C2187h.m4048a(str3, strM765a, System.currentTimeMillis());
            if (strM4048a != null) {
                SharedPreferences.Editor editorEdit = ((SharedPreferences) c1024a.f2902g).edit();
                editorEdit.putString(C1024a.m2218s(strM2948g, str, str2), strM4048a);
                editorEdit.commit();
            }
        }
        return AbstractC0511a.m1033r(new C2183d(str3));
    }

    @Override // p081W0.InterfaceC0797a
    /* JADX INFO: renamed from: m */
    public Object mo156m(AbstractC0804h abstractC0804h) {
        FirebaseInstanceId firebaseInstanceId = this.f5864f;
        String str = this.f5865g;
        String str2 = this.f5866h;
        String strM2947f = firebaseInstanceId.m2947f();
        C2187h c2187hM2950i = firebaseInstanceId.m2950i(str, str2);
        if (!firebaseInstanceId.m2953l(c2187hM2950i)) {
            return AbstractC0511a.m1033r(new C2183d(c2187hM2950i.f5880a));
        }
        C1024a c1024a = firebaseInstanceId.f3411e;
        synchronized (c1024a) {
            Pair pair = new Pair(str, str2);
            AbstractC0804h abstractC0804h2 = (AbstractC0804h) ((C1892b) c1024a.f2903h).getOrDefault(pair, null);
            if (abstractC0804h2 != null) {
                if (Log.isLoggable("FirebaseInstanceId", 3)) {
                    String strValueOf = String.valueOf(pair);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 29);
                    sb.append("Joining ongoing request for: ");
                    sb.append(strValueOf);
                    Log.d("FirebaseInstanceId", sb.toString());
                }
                return abstractC0804h2;
            }
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String strValueOf2 = String.valueOf(pair);
                StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 24);
                sb2.append("Making new request for: ");
                sb2.append(strValueOf2);
                Log.d("FirebaseInstanceId", sb2.toString());
            }
            C1338n c1338n = firebaseInstanceId.f3410d;
            c1338n.getClass();
            C0813q c0813qM1504k = c1338n.m3024s(strM2947f, str, str2, new Bundle()).m1502i(ExecutorC2180a.f5860g, new C1022o(16, c1338n)).m1504k(firebaseInstanceId.f3407a, new C2182c(firebaseInstanceId, str, str2, strM2947f));
            c0813qM1504k.mo1488a(ExecutorC2180a.f5862i, new C1024a(firebaseInstanceId, c2187hM2950i, 19, false));
            C0813q c0813qM1503j = c0813qM1504k.m1503j((ThreadPoolExecutor) c1024a.f2902g, new C1024a(c1024a, pair, 20, false));
            ((C1892b) c1024a.f2903h).put(pair, c0813qM1503j);
            return c0813qM1503j;
        }
    }

    public C2182c(FirebaseInstanceId firebaseInstanceId, String str, String str2, String str3) {
        this.f5864f = firebaseInstanceId;
        this.f5865g = str;
        this.f5866h = str2;
    }
}
