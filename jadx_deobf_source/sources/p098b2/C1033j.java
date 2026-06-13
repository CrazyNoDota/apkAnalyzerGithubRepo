package p098b2;

import java.nio.ByteBuffer;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import p074T2.AbstractC0776a;

/* JADX INFO: renamed from: b2.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1033j implements InterfaceC1035l {

    /* JADX INFO: renamed from: a */
    public static final C1033j f2911a = new C1033j();

    @Override // p098b2.InterfaceC1035l
    /* JADX INFO: renamed from: a */
    public final Object mo2239a(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        try {
            C1043t.f2918b.getClass();
            JSONTokener jSONTokener = new JSONTokener(C1043t.m2257c(byteBuffer));
            Object objNextValue = jSONTokener.nextValue();
            if (jSONTokener.more()) {
                throw new IllegalArgumentException("Invalid JSON");
            }
            return objNextValue;
        } catch (JSONException e) {
            throw new IllegalArgumentException("Invalid JSON", e);
        }
    }

    @Override // p098b2.InterfaceC1035l
    /* JADX INFO: renamed from: b */
    public final ByteBuffer mo2240b(Object obj) {
        if (obj == null) {
            return null;
        }
        Object objM1426V = AbstractC0776a.m1426V(obj);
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
