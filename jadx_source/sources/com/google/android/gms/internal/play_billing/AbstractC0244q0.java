package com.google.android.gms.internal.play_billing;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.android.billingclient.api.Purchase;
import m0.C0546g;
import m0.C0547h;
import org.json.JSONException;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0244q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f3058a = Runtime.getRuntime().availableProcessors();

    public static int a(String str, Bundle bundle) {
        if (bundle == null) {
            g(str, "Unexpected null bundle received!");
            return 6;
        }
        Object obj = bundle.get("RESPONSE_CODE");
        if (obj == null) {
            f(str, "getResponseCodeFromBundle() got null response code, assuming OK");
            return 0;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        g(str, "Unexpected type for bundle response code: ".concat(obj.getClass().getName()));
        return 6;
    }

    public static void b(Bundle bundle, String str, long j3) {
        bundle.putString("playBillingLibraryVersion", str);
        bundle.putLong("billingClientSessionId", j3);
    }

    public static Bundle c(boolean z3, boolean z4, boolean z5, String str, long j3) {
        Bundle bundle = new Bundle();
        b(bundle, str, j3);
        if (z3) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        if (z4 && z5) {
            bundle.putBoolean("enablePendingPurchaseForSubscriptions", true);
        }
        return bundle;
    }

    public static C0547h d(Intent intent, String str) {
        if (intent != null) {
            C0546g c0546gA = C0547h.a();
            c0546gA.f4786a = a(str, intent.getExtras());
            c0546gA.f4787b = e(str, intent.getExtras());
            return c0546gA.a();
        }
        g("BillingHelper", "Got null intent!");
        C0546g c0546gA2 = C0547h.a();
        c0546gA2.f4786a = 6;
        c0546gA2.f4787b = "An internal error occurred.";
        return c0546gA2.a();
    }

    public static String e(String str, Bundle bundle) {
        if (bundle == null) {
            g(str, "Unexpected null bundle received!");
            return "";
        }
        Object obj = bundle.get("DEBUG_MESSAGE");
        if (obj == null) {
            f(str, "getDebugMessageFromBundle() got null response code, assuming OK");
            return "";
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        g(str, "Unexpected type for debug message: ".concat(obj.getClass().getName()));
        return "";
    }

    public static void f(String str, String str2) {
        if (Log.isLoggable(str, 2)) {
            if (str2.isEmpty()) {
                Log.v(str, str2);
                return;
            }
            int i3 = 40000;
            while (!str2.isEmpty() && i3 > 0) {
                int iMin = Math.min(str2.length(), Math.min(4000, i3));
                Log.v(str, str2.substring(0, iMin));
                str2 = str2.substring(iMin);
                i3 -= iMin;
            }
        }
    }

    public static void g(String str, String str2) {
        if (Log.isLoggable(str, 5)) {
            Log.w(str, str2);
        }
    }

    public static void h(String str, String str2, Throwable th) {
        try {
            if (Log.isLoggable(str, 5)) {
                if (th == null) {
                    Log.w(str, str2);
                } else {
                    Log.w(str, str2, th);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static Bundle i(C0547h c0547h, int i3) {
        Bundle bundle = new Bundle();
        bundle.putInt("RESPONSE_CODE", c0547h.f4788a);
        bundle.putString("DEBUG_MESSAGE", c0547h.f4789b);
        bundle.putInt("LOG_REASON", i3 - 1);
        return bundle;
    }

    public static Purchase j(String str, String str2) {
        if (str == null || str2 == null) {
            f("BillingHelper", "Received a null purchase data.");
            return null;
        }
        try {
            return new Purchase(str, str2);
        } catch (JSONException e) {
            g("BillingHelper", "Got JSONException while parsing purchase data: ".concat(e.toString()));
            return null;
        }
    }
}
