package p024G0;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import java.util.Arrays;

/* JADX INFO: renamed from: G0.v */
/* JADX INFO: loaded from: classes.dex */
public final class C0230v {

    /* JADX INFO: renamed from: d */
    public static final Uri f444d = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* JADX INFO: renamed from: a */
    public final String f445a;

    /* JADX INFO: renamed from: b */
    public final String f446b;

    /* JADX INFO: renamed from: c */
    public final boolean f447c;

    public C0230v(String str, boolean z3) {
        AbstractC0223o.m633c(str);
        this.f445a = str;
        AbstractC0223o.m633c("com.google.android.gms");
        this.f446b = "com.google.android.gms";
        this.f447c = z3;
    }

    /* JADX INFO: renamed from: a */
    public final Intent m639a(Context context) {
        Bundle bundleCall;
        String str = this.f445a;
        if (str == null) {
            return new Intent().setComponent(null);
        }
        if (this.f447c) {
            Bundle bundle = new Bundle();
            bundle.putString("serviceActionBundleKey", str);
            try {
                bundleCall = context.getContentResolver().call(f444d, "serviceIntentCall", (String) null, bundle);
            } catch (IllegalArgumentException e) {
                Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e.toString()));
                bundleCall = null;
            }
            intent = bundleCall != null ? (Intent) bundleCall.getParcelable("serviceResponseIntentKey") : null;
            if (intent == null) {
                Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: ".concat(String.valueOf(str)));
            }
        }
        return intent == null ? new Intent(str).setPackage(this.f446b) : intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0230v)) {
            return false;
        }
        C0230v c0230v = (C0230v) obj;
        return AbstractC0223o.m638h(this.f445a, c0230v.f445a) && AbstractC0223o.m638h(this.f446b, c0230v.f446b) && AbstractC0223o.m638h(null, null) && this.f447c == c0230v.f447c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f445a, this.f446b, null, 4225, Boolean.valueOf(this.f447c)});
    }

    public final String toString() {
        String str = this.f445a;
        if (str != null) {
            return str;
        }
        AbstractC0223o.m636f(null);
        throw null;
    }
}
