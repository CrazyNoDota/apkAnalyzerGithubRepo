package m0;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.internal.play_billing.AbstractC0210f;
import com.google.android.gms.internal.play_billing.AbstractC0244q0;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class v extends O0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f4837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f4838c;

    public v(WeakReference weakReference, r rVar) {
        super("com.android.vending.billing.IInAppBillingGetAlternativeBillingOnlyDialogIntentCallback", 2);
        this.f4837b = weakReference;
        this.f4838c = rVar;
    }

    @Override // O0.a
    public final boolean e(int i3, Parcel parcel, Parcel parcel2) {
        if (i3 != 1) {
            return false;
        }
        Bundle bundle = (Bundle) AbstractC0210f.a(parcel, Bundle.CREATOR);
        AbstractC0210f.b(parcel);
        r rVar = this.f4838c;
        if (bundle == null) {
            rVar.send(6, null);
        } else if (bundle.containsKey("RESPONSE_CODE")) {
            int iA = AbstractC0244q0.a("BillingClient", bundle);
            if (iA != 0) {
                AbstractC0244q0.g("BillingClient", "Unable to launch intent for alternative billing only dialog" + iA);
                rVar.send(iA, bundle);
            } else {
                PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
                if (pendingIntent == null) {
                    AbstractC0244q0.f("BillingClient", "User has acknowledged the alternative billing only dialog before.");
                    rVar.send(0, bundle);
                } else {
                    try {
                        Activity activity = (Activity) this.f4837b.get();
                        Intent intent = new Intent(activity, (Class<?>) ProxyBillingActivityV2.class);
                        intent.putExtra("alternative_billing_only_dialog_result_receiver", rVar);
                        intent.putExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT", pendingIntent);
                        activity.startActivity(intent);
                    } catch (RuntimeException e) {
                        AbstractC0244q0.h("BillingClient", "Runtime error while launching intent for alternative billing only dialog.", e);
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
                        rVar.send(6, bundle2);
                    }
                }
            }
        } else {
            AbstractC0244q0.g("BillingClient", "Response bundle doesn't contain a response code");
            rVar.send(6, bundle);
        }
        return true;
    }
}
