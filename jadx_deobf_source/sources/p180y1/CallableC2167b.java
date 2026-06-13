package p180y1;

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;
import p040K1.C0447b;

/* JADX INFO: renamed from: y1.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CallableC2167b implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5846a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2168c f5847b;

    public /* synthetic */ CallableC2167b(C2168c c2168c, int i3) {
        this.f5846a = i3;
        this.f5847b = c2168c;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String string;
        switch (this.f5846a) {
            case 0:
                C2168c c2168c = this.f5847b;
                synchronized (c2168c) {
                    try {
                        C2173h c2173h = (C2173h) c2168c.f5848a.get();
                        ArrayList arrayListM4008c = c2173h.m4008c();
                        c2173h.m4007b();
                        JSONArray jSONArray = new JSONArray();
                        for (int i3 = 0; i3 < arrayListM4008c.size(); i3++) {
                            C2166a c2166a = (C2166a) arrayListM4008c.get(i3);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("agent", c2166a.f5844a);
                            jSONObject.put("dates", new JSONArray((Collection) c2166a.f5845b));
                            jSONArray.put(jSONObject);
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("heartbeats", jSONArray);
                        jSONObject2.put("version", "2");
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                        try {
                            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                            try {
                                gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                                gZIPOutputStream.close();
                                base64OutputStream.close();
                                string = byteArrayOutputStream.toString("UTF-8");
                            } finally {
                                try {
                                    break;
                                } catch (Throwable th) {
                                }
                            }
                        } finally {
                            try {
                                break;
                            } catch (Throwable th2) {
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return string;
            default:
                C2168c c2168c2 = this.f5847b;
                synchronized (c2168c2) {
                    ((C2173h) c2168c2.f5848a.get()).m4013h(((C0447b) c2168c2.f5850c.get()).m915a(), System.currentTimeMillis());
                    break;
                }
                return null;
        }
    }
}
