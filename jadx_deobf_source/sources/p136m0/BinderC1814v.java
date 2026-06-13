package p136m0;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.internal.play_billing.AbstractC1152f;
import com.google.android.gms.internal.play_billing.AbstractC1197q0;
import java.lang.ref.WeakReference;
import p054O0.AbstractBinderC0595a;

/* JADX INFO: renamed from: m0.v */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC1814v extends AbstractBinderC0595a {

    /* JADX INFO: renamed from: b */
    public final WeakReference f5066b;

    /* JADX INFO: renamed from: c */
    public final ResultReceiverC1810r f5067c;

    public BinderC1814v(WeakReference weakReference, ResultReceiverC1810r resultReceiverC1810r) {
        super("com.android.vending.billing.IInAppBillingGetAlternativeBillingOnlyDialogIntentCallback", 2);
        this.f5066b = weakReference;
        this.f5067c = resultReceiverC1810r;
    }

    @Override // p054O0.AbstractBinderC0595a
    /* JADX INFO: renamed from: e */
    public final boolean mo1138e(int i3, Parcel parcel, Parcel parcel2) {
        if (i3 != 1) {
            return false;
        }
        Bundle bundle = (Bundle) AbstractC1152f.m2459a(parcel, Bundle.CREATOR);
        AbstractC1152f.m2460b(parcel);
        ResultReceiverC1810r resultReceiverC1810r = this.f5067c;
        if (bundle == null) {
            resultReceiverC1810r.send(6, null);
        } else if (bundle.containsKey("RESPONSE_CODE")) {
            int iM2549a = AbstractC1197q0.m2549a("BillingClient", bundle);
            if (iM2549a != 0) {
                AbstractC1197q0.m2555g("BillingClient", "Unable to launch intent for alternative billing only dialog" + iM2549a);
                resultReceiverC1810r.send(iM2549a, bundle);
            } else {
                PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
                if (pendingIntent == null) {
                    AbstractC1197q0.m2554f("BillingClient", "User has acknowledged the alternative billing only dialog before.");
                    resultReceiverC1810r.send(0, bundle);
                } else {
                    try {
                        Activity activity = (Activity) this.f5066b.get();
                        Intent intent = new Intent(activity, (Class<?>) ProxyBillingActivityV2.class);
                        intent.putExtra("alternative_billing_only_dialog_result_receiver", resultReceiverC1810r);
                        intent.putExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT", pendingIntent);
                        activity.startActivity(intent);
                    } catch (RuntimeException e) {
                        AbstractC1197q0.m2556h("BillingClient", "Runtime error while launching intent for alternative billing only dialog.", e);
                        Bundle bundle2 = new Bundle();
                        bundle2.putInt("RESPONSE_CODE", 6);
                        bundle2.putString("DEBUG_MESSAGE", "An internal error occurred.");
                        bundle2.putInt("INTERNAL_LOG_ERROR_REASON", 75);
                        String name = e.getClass().getName();
                        String message = e.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        bundle2.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", name + ": " + message);
                        resultReceiverC1810r.send(6, bundle2);
                    }
                }
            }
        } else {
            AbstractC1197q0.m2555g("BillingClient", "Response bundle doesn't contain a response code");
            resultReceiverC1810r.send(6, bundle);
        }
        return true;
    }
}
