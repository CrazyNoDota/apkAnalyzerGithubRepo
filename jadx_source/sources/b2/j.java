package b2;

import java.nio.ByteBuffer;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes.dex */
public final class j implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f2776a = new j();

    @Override // b2.l
    public final Object a(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        try {
            t.f2783b.getClass();
            JSONTokener jSONTokener = new JSONTokener(t.c(byteBuffer));
            Object objNextValue = jSONTokener.nextValue();
            if (jSONTokener.more()) {
                throw new IllegalArgumentException("Invalid JSON");
            }
            return objNextValue;
        } catch (JSONException e) {
            throw new IllegalArgumentException("Invalid JSON", e);
        }
    }

    @Override // b2.l
    public final ByteBuffer b(Object obj) {
        if (obj == null) {
            return null;
        }
        Object objV = T2.a.V(obj);
        if (objV instanceof String) {
            t tVar = t.f2783b;
            String strQuote = JSONObject.quote((String) objV);
            tVar.getClass();
            return t.d(strQuote);
        }
        t tVar2 = t.f2783b;
        String string = objV.toString();
        tVar2.getClass();
        return t.d(string);
    }
}
