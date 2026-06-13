package y1;

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f5584b;

    public /* synthetic */ b(c cVar, int i3) {
        this.f5583a = i3;
        this.f5584b = cVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String string;
        switch (this.f5583a) {
            case 0:
                c cVar = this.f5584b;
                synchronized (cVar) {
                    try {
                        h hVar = (h) cVar.f5585a.get();
                        ArrayList arrayListC = hVar.c();
                        hVar.b();
                        JSONArray jSONArray = new JSONArray();
                        for (int i3 = 0; i3 < arrayListC.size(); i3++) {
                            C0739a c0739a = (C0739a) arrayListC.get(i3);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("agent", c0739a.f5581a);
                            jSONObject.put("dates", new JSONArray((Collection) c0739a.f5582b));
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
                c cVar2 = this.f5584b;
                synchronized (cVar2) {
                    ((h) cVar2.f5585a.get()).h(((K1.b) cVar2.f5587c.get()).a(), System.currentTimeMillis());
                    break;
                }
                return null;
        }
    }
}
