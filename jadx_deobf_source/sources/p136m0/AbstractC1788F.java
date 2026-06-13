package p136m0;

import com.google.android.gms.internal.play_billing.AbstractC1197q0;
import com.google.android.gms.internal.play_billing.C1107R1;
import com.google.android.gms.internal.play_billing.C1110S1;
import com.google.android.gms.internal.play_billing.C1113T1;
import com.google.android.gms.internal.play_billing.C1116U1;
import com.google.android.gms.internal.play_billing.C1119V1;
import com.google.android.gms.internal.play_billing.C1122W1;

/* JADX INFO: renamed from: m0.F */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1788F {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f4925a = 0;

    static {
        int i3 = InterfaceC1789G.f4926e;
    }

    /* JADX INFO: renamed from: a */
    public static String m3686a(Exception exc) {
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
            int i3 = AbstractC1197q0.f3199a;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable th) {
            AbstractC1197q0.m2556h("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static C1110S1 m3687b(int i3, int i4, C1800h c1800h) {
        try {
            C1107R1 c1107r1M2390r = C1110S1.m2390r();
            C1119V1 c1119v1M2407r = C1122W1.m2407r();
            c1119v1M2407r.m2401e(c1800h.f5011a);
            String str = c1800h.f5012b;
            c1119v1M2407r.m2515d();
            C1122W1.m2404o((C1122W1) c1119v1M2407r.f3162g, str);
            c1119v1M2407r.m2402f(i3);
            c1107r1M2390r.m2382e(c1119v1M2407r);
            c1107r1M2390r.m2383f(i4);
            return (C1110S1) c1107r1M2390r.m2513b();
        } catch (Exception e) {
            AbstractC1197q0.m2556h("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static C1110S1 m3688c(int i3, int i4, C1800h c1800h, String str) {
        try {
            C1119V1 c1119v1M2407r = C1122W1.m2407r();
            c1119v1M2407r.m2401e(c1800h.f5011a);
            String str2 = c1800h.f5012b;
            c1119v1M2407r.m2515d();
            C1122W1.m2404o((C1122W1) c1119v1M2407r.f3162g, str2);
            c1119v1M2407r.m2402f(i3);
            if (str != null) {
                c1119v1M2407r.m2515d();
                C1122W1.m2403n((C1122W1) c1119v1M2407r.f3162g, str);
            }
            C1107R1 c1107r1M2390r = C1110S1.m2390r();
            c1107r1M2390r.m2382e(c1119v1M2407r);
            c1107r1M2390r.m2383f(i4);
            return (C1110S1) c1107r1M2390r.m2513b();
        } catch (Throwable th) {
            AbstractC1197q0.m2556h("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static C1116U1 m3689d(int i3) {
        try {
            C1113T1 c1113t1M2397q = C1116U1.m2397q();
            c1113t1M2397q.m2515d();
            C1116U1.m2396p((C1116U1) c1113t1M2397q.f3162g, i3);
            return (C1116U1) c1113t1M2397q.m2513b();
        } catch (Exception e) {
            AbstractC1197q0.m2556h("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
