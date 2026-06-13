package p131k2;

import java.nio.ByteBuffer;
import java.util.List;
import p003A2.AbstractC0011i;
import p098b2.C1040q;
import p098b2.C1041r;
import p154q2.AbstractC1989e;

/* JADX INFO: renamed from: k2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1738b extends C1041r {

    /* JADX INFO: renamed from: e */
    public static final C1738b f4803e = new C1738b(0);

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f4804d;

    public /* synthetic */ C1738b(int i3) {
        this.f4804d = i3;
    }

    @Override // p098b2.C1041r
    /* JADX INFO: renamed from: f */
    public Object mo2255f(byte b3, ByteBuffer byteBuffer) {
        switch (this.f4804d) {
            case 1:
                AbstractC0011i.m26e(byteBuffer, "buffer");
                if (b3 == -127) {
                    Long l3 = (Long) m2254e(byteBuffer);
                    if (l3 != null) {
                        int iLongValue = (int) l3.longValue();
                        EnumC1734M[] enumC1734MArrValues = EnumC1734M.values();
                        int length = enumC1734MArrValues.length;
                        for (int i3 = 0; i3 < length; i3++) {
                            EnumC1734M enumC1734M = enumC1734MArrValues[i3];
                            if (enumC1734M.f4798f == iLongValue) {
                            }
                        }
                    }
                } else if (b3 == -126) {
                    Object objM2254e = m2254e(byteBuffer);
                    List list = objM2254e instanceof List ? (List) objM2254e : null;
                    if (list != null) {
                        String str = (String) list.get(0);
                        Object obj = list.get(1);
                        AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    }
                } else if (b3 == -125) {
                    Object objM2254e2 = m2254e(byteBuffer);
                    List list2 = objM2254e2 instanceof List ? (List) objM2254e2 : null;
                    if (list2 != null) {
                        String str2 = (String) list2.get(0);
                        Object obj2 = list2.get(1);
                        AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.StringListLookupResultType");
                    }
                }
                break;
        }
        return super.mo2255f(b3, byteBuffer);
    }

    @Override // p098b2.C1041r
    /* JADX INFO: renamed from: k */
    public void mo2256k(C1040q c1040q, Object obj) {
        switch (this.f4804d) {
            case 1:
                if (obj instanceof EnumC1734M) {
                    c1040q.write(129);
                    mo2256k(c1040q, Integer.valueOf(((EnumC1734M) obj).f4798f));
                } else if (obj instanceof C1745i) {
                    c1040q.write(130);
                    C1745i c1745i = (C1745i) obj;
                    mo2256k(c1040q, AbstractC1989e.m3823N(c1745i.f4817a, Boolean.valueOf(c1745i.f4818b)));
                } else if (!(obj instanceof C1736O)) {
                    super.mo2256k(c1040q, obj);
                } else {
                    c1040q.write(131);
                    C1736O c1736o = (C1736O) obj;
                    mo2256k(c1040q, AbstractC1989e.m3823N(c1736o.f4799a, c1736o.f4800b));
                }
                break;
            default:
                super.mo2256k(c1040q, obj);
                break;
        }
    }
}
