package z1;

import android.text.TextUtils;
import android.util.Log;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f5614d = TimeUnit.DAYS.toMillis(7);
    public static final /* synthetic */ int e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5617c;

    public h(String str, String str2, long j3) {
        this.f5615a = str;
        this.f5616b = str2;
        this.f5617c = j3;
    }

    public static String a(String str, String str2, long j3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("token", str);
            jSONObject.put("appVersion", str2);
            jSONObject.put("timestamp", j3);
            return jSONObject.toString();
        } catch (JSONException e3) {
            String strValueOf = String.valueOf(e3);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 24);
            sb.append("Failed to encode token: ");
            sb.append(strValueOf);
            Log.w("FirebaseInstanceId", sb.toString());
            return null;
        }
    }

    public static h b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("{")) {
            return new h(str, null, 0L);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new h(jSONObject.getString("token"), jSONObject.getString("appVersion"), jSONObject.getLong("timestamp"));
        } catch (JSONException e3) {
            String strValueOf = String.valueOf(e3);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 23);
            sb.append("Failed to parse token: ");
            sb.append(strValueOf);
            Log.w("FirebaseInstanceId", sb.toString());
            return null;
        }
    }
}
