package p018E1;

import android.content.Context;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.Log;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;
import p003A2.AbstractC0010h;
import p006B1.InterfaceC0075a;
import p010C1.C0118f;
import p024G0.AbstractC0223o;

/* JADX INFO: renamed from: E1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0160d {

    /* JADX INFO: renamed from: d */
    public static final Pattern f256d = Pattern.compile("[0-9]+s");

    /* JADX INFO: renamed from: e */
    public static final Charset f257e = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public final Context f258a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0075a f259b;

    /* JADX INFO: renamed from: c */
    public final C0161e f260c = new C0161e();

    public C0160d(Context context, InterfaceC0075a interfaceC0075a) {
        this.f258a = context;
        this.f259b = interfaceC0075a;
    }

    /* JADX INFO: renamed from: a */
    public static URL m522a(String str) {
        try {
            return new URL("https://firebaseinstallations.googleapis.com/v1/" + str);
        } catch (MalformedURLException e) {
            throw new C0118f(e.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m523b(HttpURLConnection httpURLConnection, String str, String str2, String str3) {
        StringBuilder sb;
        InputStream errorStream = httpURLConnection.getErrorStream();
        String str4 = null;
        if (errorStream != null) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, f257e));
            try {
                sb = new StringBuilder();
            } catch (IOException unused) {
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (IOException unused2) {
                }
                throw th;
            }
            try {
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                    sb.append('\n');
                    bufferedReader.close();
                }
                bufferedReader.close();
            } catch (IOException unused3) {
            }
            str4 = String.format("Error when communicating with the Firebase Installations server API. HTTP response: [%d %s: %s]", Integer.valueOf(httpURLConnection.getResponseCode()), httpURLConnection.getResponseMessage(), sb);
        }
        if (TextUtils.isEmpty(str4)) {
            return;
        }
        Log.w("Firebase-Installations", str4);
        Log.w("Firebase-Installations", "Firebase options used while communicating with Firebase server APIs: " + str2 + ", " + str3 + (TextUtils.isEmpty(str) ? "" : AbstractC0010h.m17l(", ", str)));
    }

    /* JADX INFO: renamed from: d */
    public static long m524d(String str) {
        AbstractC0223o.m631a("Invalid Expiration Timestamp.", f256d.matcher(str).matches());
        if (str == null || str.length() == 0) {
            return 0L;
        }
        return Long.parseLong(str.substring(0, str.length() - 1));
    }

    /* JADX INFO: renamed from: e */
    public static C0157a m525e(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, f257e));
        C0158b c0158bM521a = C0159c.m521a();
        jsonReader.beginObject();
        String strNextString = null;
        String strNextString2 = null;
        String strNextString3 = null;
        C0159c c0159c = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("name")) {
                strNextString = jsonReader.nextString();
            } else if (strNextName.equals("fid")) {
                strNextString2 = jsonReader.nextString();
            } else if (strNextName.equals("refreshToken")) {
                strNextString3 = jsonReader.nextString();
            } else if (strNextName.equals("authToken")) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    if (strNextName2.equals("token")) {
                        c0158bM521a.f251b = jsonReader.nextString();
                    } else if (strNextName2.equals("expiresIn")) {
                        c0158bM521a.f252c = Long.valueOf(m524d(jsonReader.nextString()));
                    } else {
                        jsonReader.skipValue();
                    }
                }
                C0159c c0159cM518a = c0158bM521a.m518a();
                jsonReader.endObject();
                c0159c = c0159cM518a;
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return new C0157a(strNextString, strNextString2, strNextString3, c0159c, 1);
    }

    /* JADX INFO: renamed from: f */
    public static C0159c m526f(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, f257e));
        C0158b c0158bM521a = C0159c.m521a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("token")) {
                c0158bM521a.f251b = jsonReader.nextString();
            } else if (strNextName.equals("expiresIn")) {
                c0158bM521a.f252c = Long.valueOf(m524d(jsonReader.nextString()));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        c0158bM521a.f250a = 1;
        return c0158bM521a.m518a();
    }

    /* JADX INFO: renamed from: g */
    public static void m527g(HttpURLConnection httpURLConnection, String str, String str2) throws IOException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fid", str);
            jSONObject.put("appId", str2);
            jSONObject.put("authVersion", "FIS_v2");
            jSONObject.put("sdkVersion", "a:17.2.0");
            m529i(httpURLConnection, jSONObject.toString().getBytes("UTF-8"));
        } catch (JSONException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m528h(HttpURLConnection httpURLConnection) throws IOException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sdkVersion", "a:17.2.0");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("installation", jSONObject);
            m529i(httpURLConnection, jSONObject2.toString().getBytes("UTF-8"));
        } catch (JSONException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m529i(HttpURLConnection httpURLConnection, byte[] bArr) throws IOException {
        OutputStream outputStream = httpURLConnection.getOutputStream();
        if (outputStream == null) {
            throw new IOException("Cannot send request to FIS servers. No OutputStream available.");
        }
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
        try {
            gZIPOutputStream.write(bArr);
        } finally {
            try {
                gZIPOutputStream.close();
                outputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ab A[Catch: NameNotFoundException -> 0x00c4, TryCatch #2 {NameNotFoundException -> 0x00c4, blocks: (B:15:0x006a, B:17:0x0084, B:23:0x008e, B:29:0x009b, B:32:0x00ab, B:35:0x00c6, B:37:0x00d0, B:38:0x00e9), top: B:48:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c6 A[Catch: NameNotFoundException -> 0x00c4, TryCatch #2 {NameNotFoundException -> 0x00c4, blocks: (B:15:0x006a, B:17:0x0084, B:23:0x008e, B:29:0x009b, B:32:0x00ab, B:35:0x00c6, B:37:0x00d0, B:38:0x00e9), top: B:48:0x006a }] */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.net.HttpURLConnection m530c(java.net.URL r10, java.lang.String r11) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p018E1.C0160d.m530c(java.net.URL, java.lang.String):java.net.HttpURLConnection");
    }
}
