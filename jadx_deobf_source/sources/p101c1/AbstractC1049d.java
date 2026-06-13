package p101c1;

import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import p004B.C0050c;
import p108e1.AbstractC1343s;
import p108e1.C1325a;
import p108e1.C1326b;
import p108e1.C1333i;
import p108e1.C1334j;
import p126j1.EnumC1615r0;
import p133l1.C1767a;

/* JADX INFO: renamed from: c1.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1049d {

    /* JADX INFO: renamed from: a */
    public static final C1334j f2928a;

    /* JADX INFO: renamed from: b */
    public static final C1333i f2929b;

    /* JADX INFO: renamed from: c */
    public static final C1326b f2930c;

    /* JADX INFO: renamed from: d */
    public static final C1325a f2931d;

    /* JADX INFO: renamed from: e */
    public static final Map f2932e;

    static {
        C1767a c1767aM3027b = AbstractC1343s.m3027b("type.googleapis.com/google.crypto.tink.AesSivKey");
        f2928a = new C1334j(C1048c.class);
        f2929b = new C1333i(c1767aM3027b);
        f2930c = new C1326b(C1046a.class);
        f2931d = new C1325a(c1767aM3027b, new C0050c(19));
        HashMap map = new HashMap();
        C1047b c1047b = C1047b.f2924d;
        EnumC1615r0 enumC1615r0 = EnumC1615r0.f4449j;
        map.put(c1047b, enumC1615r0);
        C1047b c1047b2 = C1047b.f2922b;
        EnumC1615r0 enumC1615r02 = EnumC1615r0.f4447h;
        map.put(c1047b2, enumC1615r02);
        C1047b c1047b3 = C1047b.f2923c;
        EnumC1615r0 enumC1615r03 = EnumC1615r0.f4450k;
        map.put(c1047b3, enumC1615r03);
        Collections.unmodifiableMap(map);
        EnumMap enumMap = new EnumMap(EnumC1615r0.class);
        enumMap.put(enumC1615r0, c1047b);
        enumMap.put(enumC1615r02, c1047b2);
        enumMap.put(enumC1615r03, c1047b3);
        enumMap.put(EnumC1615r0.f4448i, c1047b3);
        f2932e = Collections.unmodifiableMap(enumMap);
    }
}
