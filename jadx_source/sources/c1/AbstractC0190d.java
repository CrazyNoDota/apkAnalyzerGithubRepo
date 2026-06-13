package c1;

import B.C0002c;
import e1.C0312a;
import e1.C0313b;
import e1.i;
import e1.j;
import e1.s;
import j1.r0;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: c1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0190d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f2793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f2794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0313b f2795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0312a f2796d;
    public static final Map e;

    static {
        l1.a aVarB = s.b("type.googleapis.com/google.crypto.tink.AesSivKey");
        f2793a = new j(C0189c.class);
        f2794b = new i(aVarB);
        f2795c = new C0313b(C0187a.class);
        f2796d = new C0312a(aVarB, new C0002c(19));
        HashMap map = new HashMap();
        C0188b c0188b = C0188b.f2789d;
        r0 r0Var = r0.f4251j;
        map.put(c0188b, r0Var);
        C0188b c0188b2 = C0188b.f2787b;
        r0 r0Var2 = r0.f4249h;
        map.put(c0188b2, r0Var2);
        C0188b c0188b3 = C0188b.f2788c;
        r0 r0Var3 = r0.f4252k;
        map.put(c0188b3, r0Var3);
        Collections.unmodifiableMap(map);
        EnumMap enumMap = new EnumMap(r0.class);
        enumMap.put(r0Var, c0188b);
        enumMap.put(r0Var2, c0188b2);
        enumMap.put(r0Var3, c0188b3);
        enumMap.put(r0.f4250i, c0188b3);
        e = Collections.unmodifiableMap(enumMap);
    }
}
