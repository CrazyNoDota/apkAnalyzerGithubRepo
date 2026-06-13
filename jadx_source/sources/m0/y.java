package m0;

import android.os.Parcel;
import com.google.android.gms.internal.play_billing.AbstractC0210f;
import com.google.android.gms.internal.play_billing.AbstractC0244q0;
import com.google.android.gms.internal.play_billing.C0213g;
import com.google.android.gms.internal.play_billing.InterfaceC0219i;
import com.google.android.gms.internal.play_billing.t2;
import com.google.android.gms.internal.play_billing.u2;
import com.google.android.gms.internal.play_billing.v2;
import com.google.android.gms.internal.play_billing.w2;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4844b;

    public /* synthetic */ y(int i3, Object obj) {
        this.f4844b = obj;
        this.f4843a = i3;
    }

    public void a(u2 u2Var) {
        String str;
        C c3 = (C) this.f4844b;
        int i3 = this.f4843a;
        c3.getClass();
        try {
            if (c3.f4705H == null) {
                throw null;
            }
            InterfaceC0219i interfaceC0219i = c3.f4705H;
            String packageName = c3.f4703F.getPackageName();
            switch (i3) {
                case 2:
                    str = "LAUNCH_BILLING_FLOW";
                    break;
                case 3:
                    str = "ACKNOWLEDGE_PURCHASE";
                    break;
                case 4:
                    str = "CONSUME_ASYNC";
                    break;
                case 5:
                    str = "IS_FEATURE_SUPPORTED";
                    break;
                case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                    str = "START_CONNECTION";
                    break;
                case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                    str = "QUERY_PRODUCT_DETAILS_ASYNC";
                    break;
                default:
                    str = "QUERY_SKU_DETAILS_ASYNC";
                    break;
            }
            z zVar = new z(u2Var);
            C0213g c0213g = (C0213g) interfaceC0219i;
            Parcel parcelA = c0213g.a();
            parcelA.writeString(packageName);
            parcelA.writeString(str);
            int i4 = AbstractC0210f.f3003a;
            parcelA.writeStrongBinder(zVar);
            c0213g.c(parcelA, 1);
        } catch (Exception e) {
            c3.Q(107, 28, H.f4713E);
            AbstractC0244q0.h("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            u2Var.f3096d = true;
            w2 w2Var = u2Var.f3094b;
            if (w2Var != null) {
                v2 v2Var = w2Var.f3106g;
                v2Var.getClass();
                if (t2.f3083k.C(v2Var, null, 0)) {
                    t2.c(v2Var);
                    u2Var.f3093a = null;
                    u2Var.f3094b = null;
                    u2Var.f3095c = null;
                }
            }
        }
    }

    public /* synthetic */ y(int i3, Object[] objArr) {
        this.f4843a = i3;
        this.f4844b = objArr;
    }

    public y(D0.a aVar, int i3) {
        G0.o.f(aVar);
        this.f4844b = aVar;
        this.f4843a = i3;
    }

    public y(int i3) {
        if (i3 > 0) {
            this.f4844b = new Object[i3];
            return;
        }
        throw new IllegalArgumentException("The max pool size must be > 0");
    }
}
