package p098b2;

import java.nio.ByteBuffer;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import p074T2.AbstractC0776a;

/* JADX INFO: renamed from: b2.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1034k implements InterfaceC1038o {

    /* JADX INFO: renamed from: a */
    public static final C1034k f2912a = new C1034k();

    @Override // p098b2.InterfaceC1038o
    /* JADX INFO: renamed from: a */
    public ByteBuffer mo2241a(Object obj) {
        JSONArray jSONArrayPut = new JSONArray().put(AbstractC0776a.m1426V(obj));
        if (jSONArrayPut == null) {
            return null;
        }
        Object objM1426V = AbstractC0776a.m1426V(jSONArrayPut);
        if (objM1426V instanceof String) {
            C1043t c1043t = C1043t.f2918b;
            String strQuote = JSONObject.quote((String) objM1426V);
            c1043t.getClass();
            return C1043t.m2258d(strQuote);
        }
        C1043t c1043t2 = C1043t.f2918b;
        String string = objM1426V.toString();
        c1043t2.getClass();
        return C1043t.m2258d(string);
    }

    @Override // p098b2.InterfaceC1038o
    /* JADX INFO: renamed from: b */
    public C1024a mo2242b(ByteBuffer byteBuffer) {
        Object objNextValue;
        Object obj = null;
        if (byteBuffer == null) {
            objNextValue = null;
        } else {
            try {
                try {
                    C1043t.f2918b.getClass();
                    JSONTokener jSONTokener = new JSONTokener(C1043t.m2257c(byteBuffer));
                    objNextValue = jSONTokener.nextValue();
                    if (jSONTokener.more()) {
                        throw new IllegalArgumentException("Invalid JSON");
                    }
                } catch (JSONException e) {
                    throw new IllegalArgumentException("Invalid JSON", e);
                }
            } catch (JSONException e3) {
                throw new IllegalArgumentException("Invalid JSON", e3);
            }
        }
        if (objNextValue instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) objNextValue;
            Object obj2 = jSONObject.get("method");
            Object objOpt = jSONObject.opt("args");
            if (objOpt != JSONObject.NULL) {
                obj = objOpt;
            }
            if (obj2 instanceof String) {
                return new C1024a((String) obj2, obj, 1, false);
            }
        }
        throw new IllegalArgumentException("Invalid method call: " + objNextValue);
    }

    @Override // p098b2.InterfaceC1038o
    /* JADX INFO: renamed from: c */
    public Object mo2243c(ByteBuffer byteBuffer) {
        Object objNextValue;
        Object obj = null;
        if (byteBuffer == null) {
            objNextValue = null;
        } else {
            try {
                try {
                    C1043t.f2918b.getClass();
                    JSONTokener jSONTokener = new JSONTokener(C1043t.m2257c(byteBuffer));
                    objNextValue = jSONTokener.nextValue();
                    if (jSONTokener.more()) {
                        throw new IllegalArgumentException("Invalid JSON");
                    }
                } catch (JSONException e) {
                    throw new IllegalArgumentException("Invalid JSON", e);
                }
            } catch (JSONException e3) {
                throw new IllegalArgumentException("Invalid JSON", e3);
            }
        }
        if (objNextValue instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) objNextValue;
            if (jSONArray.length() == 1) {
                Object objOpt = jSONArray.opt(0);
                if (objOpt == JSONObject.NULL) {
                    return null;
                }
                return objOpt;
            }
            if (jSONArray.length() == 3) {
                Object obj2 = jSONArray.get(0);
                Object objOpt2 = jSONArray.opt(1);
                Object obj3 = JSONObject.NULL;
                if (objOpt2 == obj3) {
                    objOpt2 = null;
                }
                Object objOpt3 = jSONArray.opt(2);
                if (objOpt3 != obj3) {
                    obj = objOpt3;
                }
                if ((obj2 instanceof String) && (objOpt2 == null || (objOpt2 instanceof String))) {
                    throw new C1032i((String) obj2, (String) objOpt2, obj);
                }
            }
        }
        throw new IllegalArgumentException("Invalid envelope: " + objNextValue);
    }

    @Override // p098b2.InterfaceC1038o
    /* JADX INFO: renamed from: d */
    public ByteBuffer mo2244d(C1024a c1024a) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", (String) c1024a.f2902g);
            jSONObject.put("args", AbstractC0776a.m1426V(c1024a.f2903h));
            Object objM1426V = AbstractC0776a.m1426V(jSONObject);
            if (objM1426V instanceof String) {
                C1043t c1043t = C1043t.f2918b;
                String strQuote = JSONObject.quote((String) objM1426V);
                c1043t.getClass();
                return C1043t.m2258d(strQuote);
            }
            C1043t c1043t2 = C1043t.f2918b;
            String string = objM1426V.toString();
            c1043t2.getClass();
            return C1043t.m2258d(string);
        } catch (JSONException e) {
            throw new IllegalArgumentException("Invalid JSON", e);
        }
    }

    @Override // p098b2.InterfaceC1038o
    /* JADX INFO: renamed from: e */
    public ByteBuffer mo2245e(String str, String str2) {
        JSONArray jSONArrayPut = new JSONArray().put("error").put(AbstractC0776a.m1426V(str)).put(JSONObject.NULL).put(AbstractC0776a.m1426V(str2));
        if (jSONArrayPut == null) {
            return null;
        }
        Object objM1426V = AbstractC0776a.m1426V(jSONArrayPut);
        if (objM1426V instanceof String) {
            C1043t c1043t = C1043t.f2918b;
            String strQuote = JSONObject.quote((String) objM1426V);
            c1043t.getClass();
            return C1043t.m2258d(strQuote);
        }
        C1043t c1043t2 = C1043t.f2918b;
        String string = objM1426V.toString();
        c1043t2.getClass();
        return C1043t.m2258d(string);
    }

    @Override // p098b2.InterfaceC1038o
    /* JADX INFO: renamed from: f */
    public ByteBuffer mo2246f(String str, String str2, Object obj) {
        JSONArray jSONArrayPut = new JSONArray().put(str).put(AbstractC0776a.m1426V(str2)).put(AbstractC0776a.m1426V(obj));
        if (jSONArrayPut == null) {
            return null;
        }
        Object objM1426V = AbstractC0776a.m1426V(jSONArrayPut);
        if (objM1426V instanceof String) {
            C1043t c1043t = C1043t.f2918b;
            String strQuote = JSONObject.quote((String) objM1426V);
            c1043t.getClass();
            return C1043t.m2258d(strQuote);
        }
        C1043t c1043t2 = C1043t.f2918b;
        String string = objM1426V.toString();
        c1043t2.getClass();
        return C1043t.m2258d(string);
    }
}
