package p033I1;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p046M0.AbstractC0511a;
import p158s.AbstractC2049a;

/* JADX INFO: renamed from: I1.G */
/* JADX INFO: loaded from: classes.dex */
public final class C0275G {

    /* JADX INFO: renamed from: b */
    public static C0275G f562b;

    /* JADX INFO: renamed from: a */
    public SharedPreferences f563a;

    public C0275G(Context context) {
        boolean zIsEmpty;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.f563a = sharedPreferences;
        File file = new File(AbstractC2049a.m3901c(context), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (file.createNewFile()) {
                synchronized (this) {
                    zIsEmpty = sharedPreferences.getAll().isEmpty();
                }
                if (zIsEmpty) {
                    return;
                }
                Log.i("FirebaseMessaging", "App restored, clearing state");
                synchronized (this) {
                    sharedPreferences.edit().clear().commit();
                }
            }
        } catch (IOException e) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m710a(String str, String str2) {
        return str + "|T|" + str2 + "|*";
    }

    /* JADX INFO: renamed from: c */
    public static C0275G m711c() {
        if (f562b == null) {
            f562b = new C0275G();
        }
        return f562b;
    }

    /* JADX INFO: renamed from: e */
    public static ArrayList m712e(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            Object objM713f = jSONArray.get(i3);
            if (objM713f instanceof JSONArray) {
                objM713f = m712e((JSONArray) objM713f);
            } else if (objM713f instanceof JSONObject) {
                objM713f = m713f((JSONObject) objM713f);
            }
            arrayList.add(objM713f);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public static HashMap m713f(JSONObject jSONObject) throws JSONException {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objM713f = jSONObject.get(next);
            if (objM713f instanceof JSONArray) {
                objM713f = m712e((JSONArray) objM713f);
            } else if (objM713f instanceof JSONObject) {
                objM713f = m713f((JSONObject) objM713f);
            }
            map.put(next, objM713f);
        }
        return map;
    }

    /* JADX INFO: renamed from: b */
    public HashMap m714b(String str) {
        String string = m715d().getString(str, null);
        if (string != null) {
            try {
                HashMap map = new HashMap(1);
                HashMap mapM713f = m713f(new JSONObject(string));
                mapM713f.put("to", str);
                map.put("message", mapM713f);
                return map;
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public SharedPreferences m715d() {
        if (this.f563a == null) {
            this.f563a = AbstractC0511a.f1193e.getSharedPreferences("io.flutter.plugins.firebase.messaging", 0);
        }
        return this.f563a;
    }

    /* JADX INFO: renamed from: g */
    public void m716g(String str) {
        m715d().edit().remove(str).apply();
        String string = m715d().getString("notification_ids", "");
        if (string.isEmpty()) {
            return;
        }
        m715d().edit().putString("notification_ids", string.replace(str.concat(","), "")).apply();
    }
}
