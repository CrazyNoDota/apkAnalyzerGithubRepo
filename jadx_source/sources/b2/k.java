package b2;

import java.nio.ByteBuffer;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes.dex */
public final class k implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f2777a = new k();

    @Override // b2.o
    public ByteBuffer a(Object obj) {
        JSONArray jSONArrayPut = new JSONArray().put(T2.a.V(obj));
        if (jSONArrayPut == null) {
            return null;
        }
        Object objV = T2.a.V(jSONArrayPut);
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

    @Override // b2.o
    public C0184a b(ByteBuffer byteBuffer) {
        Object objNextValue;
        Object obj = null;
        if (byteBuffer == null) {
            objNextValue = null;
        } else {
            try {
                try {
                    t.f2783b.getClass();
                    JSONTokener jSONTokener = new JSONTokener(t.c(byteBuffer));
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
                return new C0184a((String) obj2, obj, 1, false);
            }
        }
        throw new IllegalArgumentException("Invalid method call: " + objNextValue);
    }

    @Override // b2.o
    public Object c(ByteBuffer byteBuffer) {
        Object objNextValue;
        Object obj = null;
        if (byteBuffer == null) {
            objNextValue = null;
        } else {
            try {
                try {
                    t.f2783b.getClass();
                    JSONTokener jSONTokener = new JSONTokener(t.c(byteBuffer));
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
                    throw new i((String) obj2, (String) objOpt2, obj);
                }
            }
        }
        throw new IllegalArgumentException("Invalid envelope: " + objNextValue);
    }

    @Override // b2.o
    public ByteBuffer d(C0184a c0184a) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", (String) c0184a.f2767g);
            jSONObject.put("args", T2.a.V(c0184a.f2768h));
            Object objV = T2.a.V(jSONObject);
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
        } catch (JSONException e) {
            throw new IllegalArgumentException("Invalid JSON", e);
        }
    }

    @Override // b2.o
    public ByteBuffer e(String str, String str2) {
        JSONArray jSONArrayPut = new JSONArray().put("error").put(T2.a.V(str)).put(JSONObject.NULL).put(T2.a.V(str2));
        if (jSONArrayPut == null) {
            return null;
        }
        Object objV = T2.a.V(jSONArrayPut);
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

    @Override // b2.o
    public ByteBuffer f(String str, String str2, Object obj) {
        JSONArray jSONArrayPut = new JSONArray().put(str).put(T2.a.V(str2)).put(T2.a.V(obj));
        if (jSONArrayPut == null) {
            return null;
        }
        Object objV = T2.a.V(jSONArrayPut);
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
