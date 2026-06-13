package p136m0;

import android.os.Parcel;
import com.google.android.gms.internal.play_billing.AbstractC1152f;
import com.google.android.gms.internal.play_billing.AbstractC1197q0;
import com.google.android.gms.internal.play_billing.C1156g;
import com.google.android.gms.internal.play_billing.C1211t2;
import com.google.android.gms.internal.play_billing.C1215u2;
import com.google.android.gms.internal.play_billing.C1219v2;
import com.google.android.gms.internal.play_billing.C1223w2;
import com.google.android.gms.internal.play_billing.InterfaceC1164i;
import p013D0.C0130a;
import p024G0.AbstractC0223o;
import p045M.C0510k;

/* JADX INFO: renamed from: m0.y */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1817y {

    /* JADX INFO: renamed from: a */
    public int f5072a;

    /* JADX INFO: renamed from: b */
    public final Object f5073b;

    public /* synthetic */ C1817y(int i3, Object obj) {
        this.f5073b = obj;
        this.f5072a = i3;
    }

    /* JADX INFO: renamed from: a */
    public void m3736a(C1215u2 c1215u2) {
        String str;
        C1785C c1785c = (C1785C) this.f5073b;
        int i3 = this.f5072a;
        c1785c.getClass();
        try {
            if (c1785c.f4922H == null) {
                throw null;
            }
            InterfaceC1164i interfaceC1164i = c1785c.f4922H;
            String packageName = c1785c.f4920F.getPackageName();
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
                case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                    str = "START_CONNECTION";
                    break;
                case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                    str = "QUERY_PRODUCT_DETAILS_ASYNC";
                    break;
                default:
                    str = "QUERY_SKU_DETAILS_ASYNC";
                    break;
            }
            BinderC1818z binderC1818z = new BinderC1818z(c1215u2);
            C1156g c1156g = (C1156g) interfaceC1164i;
            Parcel parcelM2455a = c1156g.m2455a();
            parcelM2455a.writeString(packageName);
            parcelM2455a.writeString(str);
            int i4 = AbstractC1152f.f3144a;
            parcelM2455a.writeStrongBinder(binderC1818z);
            c1156g.m2457c(parcelM2455a, 1);
        } catch (Exception e) {
            c1785c.m3678Q(107, 28, AbstractC1790H.f4931E);
            AbstractC1197q0.m2556h("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            c1215u2.f3237d = true;
            C1223w2 c1223w2 = c1215u2.f3235b;
            if (c1223w2 != null) {
                C1219v2 c1219v2 = c1223w2.f3247g;
                c1219v2.getClass();
                if (C1211t2.f3224k.mo2495C(c1219v2, null, 0)) {
                    C1211t2.m2584c(c1219v2);
                    c1215u2.f3234a = null;
                    c1215u2.f3235b = null;
                    c1215u2.f3236c = null;
                }
            }
        }
    }

    public /* synthetic */ C1817y(int i3, Object[] objArr) {
        this.f5072a = i3;
        this.f5073b = objArr;
    }

    public C1817y(C0130a c0130a, int i3) {
        AbstractC0223o.m636f(c0130a);
        this.f5073b = c0130a;
        this.f5072a = i3;
    }

    public C1817y(int i3) {
        if (i3 > 0) {
            this.f5073b = new Object[i3];
            return;
        }
        throw new IllegalArgumentException("The max pool size must be > 0");
    }
}
