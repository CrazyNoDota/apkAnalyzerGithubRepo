package p183z1;

import android.text.TextUtils;
import android.util.Log;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: z1.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2187h {

    /* JADX INFO: renamed from: d */
    public static final long f5878d = TimeUnit.DAYS.toMillis(7);

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f5879e = 0;

    /* JADX INFO: renamed from: a */
    public final String f5880a;

    /* JADX INFO: renamed from: b */
    public final String f5881b;

    /* JADX INFO: renamed from: c */
    public final long f5882c;

    public C2187h(String str, String str2, long j3) {
        this.f5880a = str;
        this.f5881b = str2;
        this.f5882c = j3;
    }

    /* JADX INFO: renamed from: a */
    public static String m4048a(String str, String str2, long j3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("token", str);
            jSONObject.put("appVersion", str2);
            jSONObject.put("timestamp", j3);
            return jSONObject.toString();
        } catch (JSONException e) {
            String strValueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 24);
            sb.append("Failed to encode token: ");
            sb.append(strValueOf);
            Log.w("FirebaseInstanceId", sb.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static C2187h m4049b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("{")) {
            return new C2187h(str, null, 0L);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new C2187h(jSONObject.getString("token"), jSONObject.getString("appVersion"), jSONObject.getLong("timestamp"));
        } catch (JSONException e) {
            String strValueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 23);
            sb.append("Failed to parse token: ");
            sb.append(strValueOf);
            Log.w("FirebaseInstanceId", sb.toString());
            return null;
        }
    }
}
