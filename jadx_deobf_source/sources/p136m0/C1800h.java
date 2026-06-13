package p136m0;

import com.google.android.gms.internal.play_billing.AbstractC1197q0;
import com.google.android.gms.internal.play_billing.C1126Y;
import com.google.android.gms.internal.play_billing.EnumC1091M;

/* JADX INFO: renamed from: m0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1800h {

    /* JADX INFO: renamed from: a */
    public int f5011a;

    /* JADX INFO: renamed from: b */
    public String f5012b;

    /* JADX INFO: renamed from: a */
    public static C1799g m3728a() {
        C1799g c1799g = new C1799g();
        c1799g.f5010b = "";
        return c1799g;
    }

    public final String toString() {
        int i3 = this.f5011a;
        int i4 = AbstractC1197q0.f3199a;
        C1126Y c1126y = EnumC1091M.f3049h;
        Integer numValueOf = Integer.valueOf(i3);
        return "Response Code: " + (!c1126y.containsKey(numValueOf) ? EnumC1091M.f3048g : (EnumC1091M) c1126y.get(numValueOf)).toString() + ", Debug Message: " + this.f5012b;
    }
}
