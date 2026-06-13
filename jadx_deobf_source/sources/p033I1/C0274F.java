package p033I1;

import android.text.TextUtils;
import android.util.Log;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: I1.F */
/* JADX INFO: loaded from: classes.dex */
public final class C0274F {

    /* JADX INFO: renamed from: d */
    public static final long f558d = TimeUnit.DAYS.toMillis(7);

    /* JADX INFO: renamed from: a */
    public final String f559a;

    /* JADX INFO: renamed from: b */
    public final String f560b;

    /* JADX INFO: renamed from: c */
    public final long f561c;

    public C0274F(String str, String str2, long j3) {
        this.f559a = str;
        this.f560b = str2;
        this.f561c = j3;
    }

    /* JADX INFO: renamed from: a */
    public static String m708a(String str, String str2, long j3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("token", str);
            jSONObject.put("appVersion", str2);
            jSONObject.put("timestamp", j3);
            return jSONObject.toString();
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to encode token: " + e);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static C0274F m709b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("{")) {
            return new C0274F(str, null, 0L);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new C0274F(jSONObject.getString("token"), jSONObject.getString("appVersion"), jSONObject.getLong("timestamp"));
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to parse token: " + e);
            return null;
        }
    }
}
