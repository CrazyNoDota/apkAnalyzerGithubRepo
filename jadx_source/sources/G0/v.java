package G0;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Uri f414d = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f417c;

    public v(String str, boolean z3) {
        o.c(str);
        this.f415a = str;
        o.c("com.google.android.gms");
        this.f416b = "com.google.android.gms";
        this.f417c = z3;
    }

    public final Intent a(Context context) {
        Bundle bundleCall;
        String str = this.f415a;
        if (str == null) {
            return new Intent().setComponent(null);
        }
        if (this.f417c) {
            Bundle bundle = new Bundle();
            bundle.putString("serviceActionBundleKey", str);
            try {
                bundleCall = context.getContentResolver().call(f414d, "serviceIntentCall", (String) null, bundle);
            } catch (IllegalArgumentException e) {
                Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e.toString()));
                bundleCall = null;
            }
            intent = bundleCall != null ? (Intent) bundleCall.getParcelable("serviceResponseIntentKey") : null;
            if (intent == null) {
                Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: ".concat(String.valueOf(str)));
            }
        }
        return intent == null ? new Intent(str).setPackage(this.f416b) : intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return o.h(this.f415a, vVar.f415a) && o.h(this.f416b, vVar.f416b) && o.h(null, null) && this.f417c == vVar.f417c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f415a, this.f416b, null, 4225, Boolean.valueOf(this.f417c)});
    }

    public final String toString() {
        String str = this.f415a;
        if (str != null) {
            return str;
        }
        o.f(null);
        throw null;
    }
}
