package m0;

import I1.C0042q;
import android.os.Bundle;
import android.os.Parcel;
import b2.C0184a;
import com.google.android.gms.internal.play_billing.AbstractC0210f;
import com.google.android.gms.internal.play_billing.AbstractC0244q0;
import g2.C0340g;
import i2.C0376f;
import i2.C0379i;
import i2.C0382l;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class u extends O0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4834b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0184a f4835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4836d;
    public final Object e;

    public u(C0042q c0042q, C0184a c0184a, int i3) {
        super("com.android.vending.billing.IInAppBillingCreateAlternativeBillingOnlyTokenCallback", 2);
        this.e = c0042q;
        this.f4835c = c0184a;
        this.f4836d = i3;
    }

    @Override // O0.a
    public final boolean e(int i3, Parcel parcel, Parcel parcel2) {
        switch (this.f4834b) {
            case 0:
                if (i3 != 1) {
                    return false;
                }
                Bundle bundle = (Bundle) AbstractC0210f.a(parcel, Bundle.CREATOR);
                AbstractC0210f.b(parcel);
                int i4 = this.f4836d;
                C0184a c0184a = this.f4835c;
                C0042q c0042q = (C0042q) this.e;
                if (bundle == null) {
                    C0547h c0547h = H.f4721i;
                    c0184a.B(F.b(71, 15, c0547h), i4);
                    c0042q.d(c0547h);
                    return true;
                }
                int iA = AbstractC0244q0.a("BillingClient", bundle);
                C0547h c0547hA = H.a(AbstractC0244q0.e("BillingClient", bundle), iA);
                if (iA != 0) {
                    AbstractC0244q0.g("BillingClient", "createAlternativeBillingOnlyReportingDetailsAsync() failed. Response code: " + iA);
                    c0184a.B(F.b(23, 15, c0547hA), i4);
                    c0042q.d(c0547hA);
                    return true;
                }
                try {
                    String strOptString = new JSONObject(bundle.getString("CREATE_ALTERNATIVE_BILLING_ONLY_REPORTING_DETAILS")).optString("externalTransactionToken");
                    c0042q.getClass();
                    C0382l c0382lS = M0.a.s(c0547hA);
                    C0376f c0376f = new C0376f();
                    c0376f.f3641a = c0382lS;
                    if (strOptString == null) {
                        throw new IllegalStateException("Nonnull field \"externalTransactionToken\" is null.");
                    }
                    c0376f.f3642b = strOptString;
                    ((C0340g) c0042q.f627g).a(c0376f);
                    return true;
                } catch (JSONException e) {
                    AbstractC0244q0.h("BillingClient", "Error when parsing invalid alternative billing only reporting details. \n Exception: ", e);
                    C0547h c0547h2 = H.f4721i;
                    c0184a.B(F.b(72, 15, c0547h2), i4);
                    c0042q.d(c0547h2);
                    return true;
                }
            case 1:
                if (i3 != 1) {
                    return false;
                }
                Bundle bundle2 = (Bundle) AbstractC0210f.a(parcel, Bundle.CREATOR);
                AbstractC0210f.b(parcel);
                int i5 = this.f4836d;
                C0184a c0184a2 = this.f4835c;
                C0042q c0042q2 = (C0042q) this.e;
                if (bundle2 == null) {
                    C0547h c0547h3 = H.f4721i;
                    c0184a2.B(F.b(63, 13, c0547h3), i5);
                    c0042q2.e(c0547h3);
                } else {
                    int iA2 = AbstractC0244q0.a("BillingClient", bundle2);
                    String strE = AbstractC0244q0.e("BillingClient", bundle2);
                    C0546g c0546gA = C0547h.a();
                    c0546gA.f4786a = iA2;
                    c0546gA.f4787b = strE;
                    if (iA2 != 0) {
                        AbstractC0244q0.g("BillingClient", "getBillingConfig() failed. Response code: " + iA2);
                        C0547h c0547hA2 = c0546gA.a();
                        c0184a2.B(F.b(23, 13, c0547hA2), i5);
                        c0042q2.e(c0547hA2);
                    } else if (bundle2.containsKey("BILLING_CONFIG")) {
                        try {
                            String strOptString2 = new JSONObject(bundle2.getString("BILLING_CONFIG")).optString("countryCode");
                            C0547h c0547hA3 = c0546gA.a();
                            c0042q2.getClass();
                            C0382l c0382lS2 = M0.a.s(c0547hA3);
                            C0379i c0379i = new C0379i();
                            c0379i.f3647a = c0382lS2;
                            if (strOptString2 == null) {
                                throw new IllegalStateException("Nonnull field \"countryCode\" is null.");
                            }
                            c0379i.f3648b = strOptString2;
                            ((C0340g) c0042q2.f627g).a(c0379i);
                        } catch (JSONException e3) {
                            AbstractC0244q0.h("BillingClient", "Got a JSON exception trying to decode BillingConfig. \n Exception: ", e3);
                            C0547h c0547h4 = H.f4721i;
                            c0184a2.B(F.b(65, 13, c0547h4), i5);
                            c0042q2.e(c0547h4);
                        }
                    } else {
                        AbstractC0244q0.g("BillingClient", "getBillingConfig() returned a bundle with neither an error nor a billing config response");
                        c0546gA.f4786a = 6;
                        C0547h c0547hA4 = c0546gA.a();
                        c0184a2.B(F.b(64, 13, c0547hA4), i5);
                        c0042q2.e(c0547hA4);
                    }
                }
                parcel2.writeNoException();
                return true;
            default:
                if (i3 != 1) {
                    return false;
                }
                Bundle bundle3 = (Bundle) AbstractC0210f.a(parcel, Bundle.CREATOR);
                AbstractC0210f.b(parcel);
                C0042q c0042q3 = (C0042q) this.e;
                int i6 = this.f4836d;
                C0184a c0184a3 = this.f4835c;
                if (bundle3 == null) {
                    C0547h c0547h5 = H.f4721i;
                    c0184a3.B(F.b(67, 14, c0547h5), i6);
                    c0042q3.getClass();
                    ((C0340g) c0042q3.f627g).a(M0.a.s(c0547h5));
                    return true;
                }
                int iA3 = AbstractC0244q0.a("BillingClient", bundle3);
                C0547h c0547hA5 = H.a(AbstractC0244q0.e("BillingClient", bundle3), iA3);
                if (iA3 != 0) {
                    AbstractC0244q0.g("BillingClient", "isAlternativeBillingOnlyAvailableAsync() failed. Response code: " + iA3);
                    c0184a3.B(F.b(23, 14, c0547hA5), i6);
                }
                c0042q3.getClass();
                ((C0340g) c0042q3.f627g).a(M0.a.s(c0547hA5));
                return true;
        }
    }

    public u(C0042q c0042q, C0184a c0184a, int i3, byte b3) {
        super("com.android.vending.billing.IInAppBillingGetBillingConfigCallback", 2);
        this.e = c0042q;
        this.f4835c = c0184a;
        this.f4836d = i3;
    }

    public u(C0042q c0042q, C0184a c0184a, int i3, char c3) {
        super("com.android.vending.billing.IInAppBillingIsAlternativeBillingOnlyAvailableCallback", 2);
        this.e = c0042q;
        this.f4835c = c0184a;
        this.f4836d = i3;
    }
}
