package p136m0;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.internal.play_billing.AbstractC1152f;
import com.google.android.gms.internal.play_billing.AbstractC1197q0;
import org.json.JSONException;
import org.json.JSONObject;
import p033I1.C0304q;
import p046M0.AbstractC0511a;
import p054O0.AbstractBinderC0595a;
import p098b2.C1024a;
import p115g2.C1383g;
import p123i2.C1431f;
import p123i2.C1434i;
import p123i2.C1437l;

/* JADX INFO: renamed from: m0.u */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC1813u extends AbstractBinderC0595a {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f5062b = 0;

    /* JADX INFO: renamed from: c */
    public final C1024a f5063c;

    /* JADX INFO: renamed from: d */
    public final int f5064d;

    /* JADX INFO: renamed from: e */
    public final Object f5065e;

    public BinderC1813u(C0304q c0304q, C1024a c1024a, int i3) {
        super("com.android.vending.billing.IInAppBillingCreateAlternativeBillingOnlyTokenCallback", 2);
        this.f5065e = c0304q;
        this.f5063c = c1024a;
        this.f5064d = i3;
    }

    @Override // p054O0.AbstractBinderC0595a
    /* JADX INFO: renamed from: e */
    public final boolean mo1138e(int i3, Parcel parcel, Parcel parcel2) {
        switch (this.f5062b) {
            case 0:
                if (i3 != 1) {
                    return false;
                }
                Bundle bundle = (Bundle) AbstractC1152f.m2459a(parcel, Bundle.CREATOR);
                AbstractC1152f.m2460b(parcel);
                int i4 = this.f5064d;
                C1024a c1024a = this.f5063c;
                C0304q c0304q = (C0304q) this.f5065e;
                if (bundle == null) {
                    C1800h c1800h = AbstractC1790H.f4940i;
                    c1024a.m2220B(AbstractC1788F.m3687b(71, 15, c1800h), i4);
                    c0304q.m754d(c1800h);
                    return true;
                }
                int iM2549a = AbstractC1197q0.m2549a("BillingClient", bundle);
                C1800h c1800hM3690a = AbstractC1790H.m3690a(AbstractC1197q0.m2553e("BillingClient", bundle), iM2549a);
                if (iM2549a != 0) {
                    AbstractC1197q0.m2555g("BillingClient", "createAlternativeBillingOnlyReportingDetailsAsync() failed. Response code: " + iM2549a);
                    c1024a.m2220B(AbstractC1788F.m3687b(23, 15, c1800hM3690a), i4);
                    c0304q.m754d(c1800hM3690a);
                    return true;
                }
                try {
                    String strOptString = new JSONObject(bundle.getString("CREATE_ALTERNATIVE_BILLING_ONLY_REPORTING_DETAILS")).optString("externalTransactionToken");
                    c0304q.getClass();
                    C1437l c1437lM1034s = AbstractC0511a.m1034s(c1800hM3690a);
                    C1431f c1431f = new C1431f();
                    c1431f.f3803a = c1437lM1034s;
                    if (strOptString == null) {
                        throw new IllegalStateException("Nonnull field \"externalTransactionToken\" is null.");
                    }
                    c1431f.f3804b = strOptString;
                    ((C1383g) c0304q.f665g).m3049a(c1431f);
                    return true;
                } catch (JSONException e) {
                    AbstractC1197q0.m2556h("BillingClient", "Error when parsing invalid alternative billing only reporting details. \n Exception: ", e);
                    C1800h c1800h2 = AbstractC1790H.f4940i;
                    c1024a.m2220B(AbstractC1788F.m3687b(72, 15, c1800h2), i4);
                    c0304q.m754d(c1800h2);
                    return true;
                }
            case 1:
                if (i3 != 1) {
                    return false;
                }
                Bundle bundle2 = (Bundle) AbstractC1152f.m2459a(parcel, Bundle.CREATOR);
                AbstractC1152f.m2460b(parcel);
                int i5 = this.f5064d;
                C1024a c1024a2 = this.f5063c;
                C0304q c0304q2 = (C0304q) this.f5065e;
                if (bundle2 == null) {
                    C1800h c1800h3 = AbstractC1790H.f4940i;
                    c1024a2.m2220B(AbstractC1788F.m3687b(63, 13, c1800h3), i5);
                    c0304q2.m755e(c1800h3);
                } else {
                    int iM2549a2 = AbstractC1197q0.m2549a("BillingClient", bundle2);
                    String strM2553e = AbstractC1197q0.m2553e("BillingClient", bundle2);
                    C1799g c1799gM3728a = C1800h.m3728a();
                    c1799gM3728a.f5009a = iM2549a2;
                    c1799gM3728a.f5010b = strM2553e;
                    if (iM2549a2 != 0) {
                        AbstractC1197q0.m2555g("BillingClient", "getBillingConfig() failed. Response code: " + iM2549a2);
                        C1800h c1800hM3727a = c1799gM3728a.m3727a();
                        c1024a2.m2220B(AbstractC1788F.m3687b(23, 13, c1800hM3727a), i5);
                        c0304q2.m755e(c1800hM3727a);
                    } else if (bundle2.containsKey("BILLING_CONFIG")) {
                        try {
                            String strOptString2 = new JSONObject(bundle2.getString("BILLING_CONFIG")).optString("countryCode");
                            C1800h c1800hM3727a2 = c1799gM3728a.m3727a();
                            c0304q2.getClass();
                            C1437l c1437lM1034s2 = AbstractC0511a.m1034s(c1800hM3727a2);
                            C1434i c1434i = new C1434i();
                            c1434i.f3809a = c1437lM1034s2;
                            if (strOptString2 == null) {
                                throw new IllegalStateException("Nonnull field \"countryCode\" is null.");
                            }
                            c1434i.f3810b = strOptString2;
                            ((C1383g) c0304q2.f665g).m3049a(c1434i);
                        } catch (JSONException e3) {
                            AbstractC1197q0.m2556h("BillingClient", "Got a JSON exception trying to decode BillingConfig. \n Exception: ", e3);
                            C1800h c1800h4 = AbstractC1790H.f4940i;
                            c1024a2.m2220B(AbstractC1788F.m3687b(65, 13, c1800h4), i5);
                            c0304q2.m755e(c1800h4);
                        }
                    } else {
                        AbstractC1197q0.m2555g("BillingClient", "getBillingConfig() returned a bundle with neither an error nor a billing config response");
                        c1799gM3728a.f5009a = 6;
                        C1800h c1800hM3727a3 = c1799gM3728a.m3727a();
                        c1024a2.m2220B(AbstractC1788F.m3687b(64, 13, c1800hM3727a3), i5);
                        c0304q2.m755e(c1800hM3727a3);
                    }
                }
                parcel2.writeNoException();
                return true;
            default:
                if (i3 != 1) {
                    return false;
                }
                Bundle bundle3 = (Bundle) AbstractC1152f.m2459a(parcel, Bundle.CREATOR);
                AbstractC1152f.m2460b(parcel);
                C0304q c0304q3 = (C0304q) this.f5065e;
                int i6 = this.f5064d;
                C1024a c1024a3 = this.f5063c;
                if (bundle3 == null) {
                    C1800h c1800h5 = AbstractC1790H.f4940i;
                    c1024a3.m2220B(AbstractC1788F.m3687b(67, 14, c1800h5), i6);
                    c0304q3.getClass();
                    ((C1383g) c0304q3.f665g).m3049a(AbstractC0511a.m1034s(c1800h5));
                    return true;
                }
                int iM2549a3 = AbstractC1197q0.m2549a("BillingClient", bundle3);
                C1800h c1800hM3690a2 = AbstractC1790H.m3690a(AbstractC1197q0.m2553e("BillingClient", bundle3), iM2549a3);
                if (iM2549a3 != 0) {
                    AbstractC1197q0.m2555g("BillingClient", "isAlternativeBillingOnlyAvailableAsync() failed. Response code: " + iM2549a3);
                    c1024a3.m2220B(AbstractC1788F.m3687b(23, 14, c1800hM3690a2), i6);
                }
                c0304q3.getClass();
                ((C1383g) c0304q3.f665g).m3049a(AbstractC0511a.m1034s(c1800hM3690a2));
                return true;
        }
    }

    public BinderC1813u(C0304q c0304q, C1024a c1024a, int i3, byte b3) {
        super("com.android.vending.billing.IInAppBillingGetBillingConfigCallback", 2);
        this.f5065e = c0304q;
        this.f5063c = c1024a;
        this.f5064d = i3;
    }

    public BinderC1813u(C0304q c0304q, C1024a c1024a, int i3, char c3) {
        super("com.android.vending.billing.IInAppBillingIsAlternativeBillingOnlyAvailableCallback", 2);
        this.f5065e = c0304q;
        this.f5063c = c1024a;
        this.f5064d = i3;
    }
}
