package p024G0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import java.util.Locale;
import kz.oigroup.sapar.R;
import p013D0.AbstractC0135f;
import p039K0.AbstractC0443b;
import p045M.C0510k;
import p046M0.C0512b;
import p143o.C1901k;
import p175x.AbstractC2128a;

/* JADX INFO: renamed from: G0.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0218j {

    /* JADX INFO: renamed from: a */
    public static final C1901k f417a = new C1901k();

    /* JADX INFO: renamed from: b */
    public static Locale f418b;

    /* JADX INFO: renamed from: a */
    public static String m621a(Context context) {
        String packageName = context.getPackageName();
        try {
            Context context2 = (Context) C0512b.m1049a(context).f1015g;
            return context2.getPackageManager().getApplicationLabel(context2.getPackageManager().getApplicationInfo(packageName, 0)).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m622b(Context context, int i3) {
        Resources resources = context.getResources();
        String strM621a = m621a(context);
        if (i3 == 1) {
            return resources.getString(R.string.common_google_play_services_install_text, strM621a);
        }
        if (i3 == 2) {
            return AbstractC0443b.m913c(context) ? resources.getString(R.string.common_google_play_services_wear_update_text) : resources.getString(R.string.common_google_play_services_update_text, strM621a);
        }
        if (i3 == 3) {
            return resources.getString(R.string.common_google_play_services_enable_text, strM621a);
        }
        if (i3 == 5) {
            return m624d(context, "common_google_play_services_invalid_account_text", strM621a);
        }
        if (i3 == 7) {
            return m624d(context, "common_google_play_services_network_error_text", strM621a);
        }
        if (i3 == 9) {
            return resources.getString(R.string.common_google_play_services_unsupported_text, strM621a);
        }
        if (i3 == 20) {
            return m624d(context, "common_google_play_services_restricted_profile_text", strM621a);
        }
        switch (i3) {
            case 16:
                return m624d(context, "common_google_play_services_api_unavailable_text", strM621a);
            case 17:
                return m624d(context, "common_google_play_services_sign_in_failed_text", strM621a);
            case 18:
                return resources.getString(R.string.common_google_play_services_updating_text, strM621a);
            default:
                return resources.getString(R.string.common_google_play_services_unknown_issue, strM621a);
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m623c(Context context, int i3) {
        Resources resources = context.getResources();
        switch (i3) {
            case 1:
                return resources.getString(R.string.common_google_play_services_install_title);
            case 2:
                return resources.getString(R.string.common_google_play_services_update_title);
            case 3:
                return resources.getString(R.string.common_google_play_services_enable_title);
            case 4:
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
            case 18:
                return null;
            case 5:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return m625e(context, "common_google_play_services_invalid_account_title");
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return m625e(context, "common_google_play_services_network_error_title");
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
                return null;
            case 9:
                Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
                return null;
            case 10:
                Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
                return null;
            case 11:
                Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
                return null;
            case 12:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                Log.e("GoogleApiAvailability", "Unexpected error code " + i3);
                return null;
            case 16:
                Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
                return null;
            case 17:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return m625e(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return m625e(context, "common_google_play_services_restricted_profile_title");
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m624d(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String strM625e = m625e(context, str);
        if (strM625e == null) {
            strM625e = resources.getString(R.string.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, strM625e, str2);
    }

    /* JADX INFO: renamed from: e */
    public static String m625e(Context context, String str) {
        Resources resourcesForApplication;
        C1901k c1901k = f417a;
        synchronized (c1901k) {
            try {
                Locale locale = AbstractC2128a.m3978a(context.getResources().getConfiguration()).get(0);
                if (!locale.equals(f418b)) {
                    c1901k.clear();
                    f418b = locale;
                }
                String str2 = (String) c1901k.getOrDefault(str, null);
                if (str2 != null) {
                    return str2;
                }
                int i3 = AbstractC0135f.f210c;
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication("com.google.android.gms");
                } catch (PackageManager.NameNotFoundException unused) {
                    resourcesForApplication = null;
                }
                if (resourcesForApplication == null) {
                    return null;
                }
                int identifier = resourcesForApplication.getIdentifier(str, "string", "com.google.android.gms");
                if (identifier == 0) {
                    Log.w("GoogleApiAvailability", "Missing resource: ".concat(str));
                    return null;
                }
                String string = resourcesForApplication.getString(identifier);
                if (TextUtils.isEmpty(string)) {
                    Log.w("GoogleApiAvailability", "Got empty resource: ".concat(str));
                    return null;
                }
                f417a.put(str, string);
                return string;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
