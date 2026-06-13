package m0;

import com.google.android.gms.internal.play_billing.AbstractC0244q0;
import com.google.android.gms.internal.play_billing.R1;
import com.google.android.gms.internal.play_billing.S1;
import com.google.android.gms.internal.play_billing.T1;
import com.google.android.gms.internal.play_billing.U1;
import com.google.android.gms.internal.play_billing.V1;
import com.google.android.gms.internal.play_billing.W1;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f4708a = 0;

    static {
        int i3 = G.e;
    }

    public static String a(Exception exc) {
        if (exc == null) {
            return null;
        }
        try {
            String simpleName = exc.getClass().getSimpleName();
            String message = exc.getMessage();
            if (message == null) {
                message = "";
            }
            String str = simpleName + ":" + message;
            int i3 = AbstractC0244q0.f3058a;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable th) {
            AbstractC0244q0.h("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static S1 b(int i3, int i4, C0547h c0547h) {
        try {
            R1 r1R = S1.r();
            V1 v1R = W1.r();
            v1R.e(c0547h.f4788a);
            String str = c0547h.f4789b;
            v1R.d();
            W1.o((W1) v1R.f3021g, str);
            v1R.f(i3);
            r1R.e(v1R);
            r1R.f(i4);
            return (S1) r1R.b();
        } catch (Exception e) {
            AbstractC0244q0.h("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }

    public static S1 c(int i3, int i4, C0547h c0547h, String str) {
        try {
            V1 v1R = W1.r();
            v1R.e(c0547h.f4788a);
            String str2 = c0547h.f4789b;
            v1R.d();
            W1.o((W1) v1R.f3021g, str2);
            v1R.f(i3);
            if (str != null) {
                v1R.d();
                W1.n((W1) v1R.f3021g, str);
            }
            R1 r1R = S1.r();
            r1R.e(v1R);
            r1R.f(i4);
            return (S1) r1R.b();
        } catch (Throwable th) {
            AbstractC0244q0.h("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static U1 d(int i3) {
        try {
            T1 t1Q = U1.q();
            t1Q.d();
            U1.p((U1) t1Q.f3021g, i3);
            return (U1) t1Q.b();
        } catch (Exception e) {
            AbstractC0244q0.h("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
