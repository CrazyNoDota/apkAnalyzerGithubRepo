package com.google.android.gms.internal.play_billing;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.android.billingclient.api.Purchase;
import org.json.JSONException;
import p136m0.C1799g;
import p136m0.C1800h;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.q0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1197q0 {

    /* JADX INFO: renamed from: a */
    public static final int f3199a = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: a */
    public static int m2549a(String str, Bundle bundle) {
        if (bundle == null) {
            m2555g(str, "Unexpected null bundle received!");
            return 6;
        }
        Object obj = bundle.get("RESPONSE_CODE");
        if (obj == null) {
            m2554f(str, "getResponseCodeFromBundle() got null response code, assuming OK");
            return 0;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        m2555g(str, "Unexpected type for bundle response code: ".concat(obj.getClass().getName()));
        return 6;
    }

    /* JADX INFO: renamed from: b */
    public static void m2550b(Bundle bundle, String str, long j3) {
        bundle.putString("playBillingLibraryVersion", str);
        bundle.putLong("billingClientSessionId", j3);
    }

    /* JADX INFO: renamed from: c */
    public static Bundle m2551c(boolean z3, boolean z4, boolean z5, String str, long j3) {
        Bundle bundle = new Bundle();
        m2550b(bundle, str, j3);
        if (z3) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        if (z4 && z5) {
            bundle.putBoolean("enablePendingPurchaseForSubscriptions", true);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: d */
    public static C1800h m2552d(Intent intent, String str) {
        if (intent != null) {
            C1799g c1799gM3728a = C1800h.m3728a();
            c1799gM3728a.f5009a = m2549a(str, intent.getExtras());
            c1799gM3728a.f5010b = m2553e(str, intent.getExtras());
            return c1799gM3728a.m3727a();
        }
        m2555g("BillingHelper", "Got null intent!");
        C1799g c1799gM3728a2 = C1800h.m3728a();
        c1799gM3728a2.f5009a = 6;
        c1799gM3728a2.f5010b = "An internal error occurred.";
        return c1799gM3728a2.m3727a();
    }

    /* JADX INFO: renamed from: e */
    public static String m2553e(String str, Bundle bundle) {
        if (bundle == null) {
            m2555g(str, "Unexpected null bundle received!");
            return "";
        }
        Object obj = bundle.get("DEBUG_MESSAGE");
        if (obj == null) {
            m2554f(str, "getDebugMessageFromBundle() got null response code, assuming OK");
            return "";
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        m2555g(str, "Unexpected type for debug message: ".concat(obj.getClass().getName()));
        return "";
    }

    /* JADX INFO: renamed from: f */
    public static void m2554f(String str, String str2) {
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

    /* JADX INFO: renamed from: g */
    public static void m2555g(String str, String str2) {
        if (Log.isLoggable(str, 5)) {
            Log.w(str, str2);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m2556h(String str, String str2, Throwable th) {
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

    /* JADX INFO: renamed from: i */
    public static Bundle m2557i(C1800h c1800h, int i3) {
        Bundle bundle = new Bundle();
        bundle.putInt("RESPONSE_CODE", c1800h.f5011a);
        bundle.putString("DEBUG_MESSAGE", c1800h.f5012b);
        bundle.putInt("LOG_REASON", i3 - 1);
        return bundle;
    }

    /* JADX INFO: renamed from: j */
    public static Purchase m2558j(String str, String str2) {
        if (str == null || str2 == null) {
            m2554f("BillingHelper", "Received a null purchase data.");
            return null;
        }
        try {
            return new Purchase(str, str2);
        } catch (JSONException e) {
            m2555g("BillingHelper", "Got JSONException while parsing purchase data: ".concat(e.toString()));
            return null;
        }
    }
}
