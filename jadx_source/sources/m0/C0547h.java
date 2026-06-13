package m0;

import com.google.android.gms.internal.play_billing.AbstractC0244q0;
import com.google.android.gms.internal.play_billing.M;
import com.google.android.gms.internal.play_billing.Y;

/* JADX INFO: renamed from: m0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0547h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4789b;

    public static C0546g a() {
        C0546g c0546g = new C0546g();
        c0546g.f4787b = "";
        return c0546g;
    }

    public final String toString() {
        int i3 = this.f4788a;
        int i4 = AbstractC0244q0.f3058a;
        Y y2 = M.f2910h;
        Integer numValueOf = Integer.valueOf(i3);
        return "Response Code: " + (!y2.containsKey(numValueOf) ? M.f2909g : (M) y2.get(numValueOf)).toString() + ", Debug Message: " + this.f4789b;
    }
}
