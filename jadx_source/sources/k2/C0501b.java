package k2;

import java.nio.ByteBuffer;
import java.util.List;
import q2.AbstractC0646e;

/* JADX INFO: renamed from: k2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0501b extends b2.r {
    public static final C0501b e = new C0501b(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4589d;

    public /* synthetic */ C0501b(int i3) {
        this.f4589d = i3;
    }

    @Override // b2.r
    public Object f(byte b3, ByteBuffer byteBuffer) {
        switch (this.f4589d) {
            case 1:
                A2.i.e(byteBuffer, "buffer");
                if (b3 == -127) {
                    Long l3 = (Long) e(byteBuffer);
                    if (l3 != null) {
                        int iLongValue = (int) l3.longValue();
                        EnumC0497M[] enumC0497MArrValues = EnumC0497M.values();
                        int length = enumC0497MArrValues.length;
                        for (int i3 = 0; i3 < length; i3++) {
                            EnumC0497M enumC0497M = enumC0497MArrValues[i3];
                            if (enumC0497M.f4584f == iLongValue) {
                            }
                        }
                    }
                } else if (b3 == -126) {
                    Object objE = e(byteBuffer);
                    List list = objE instanceof List ? (List) objE : null;
                    if (list != null) {
                        String str = (String) list.get(0);
                        Object obj = list.get(1);
                        A2.i.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    }
                } else if (b3 == -125) {
                    Object objE2 = e(byteBuffer);
                    List list2 = objE2 instanceof List ? (List) objE2 : null;
                    if (list2 != null) {
                        String str2 = (String) list2.get(0);
                        Object obj2 = list2.get(1);
                        A2.i.c(obj2, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.StringListLookupResultType");
                    }
                }
                break;
        }
        return super.f(b3, byteBuffer);
    }

    @Override // b2.r
    public void k(b2.q qVar, Object obj) {
        switch (this.f4589d) {
            case 1:
                if (obj instanceof EnumC0497M) {
                    qVar.write(129);
                    k(qVar, Integer.valueOf(((EnumC0497M) obj).f4584f));
                } else if (obj instanceof C0508i) {
                    qVar.write(130);
                    C0508i c0508i = (C0508i) obj;
                    k(qVar, AbstractC0646e.N(c0508i.f4602a, Boolean.valueOf(c0508i.f4603b)));
                } else if (!(obj instanceof C0499O)) {
                    super.k(qVar, obj);
                } else {
                    qVar.write(131);
                    C0499O c0499o = (C0499O) obj;
                    k(qVar, AbstractC0646e.N(c0499o.f4585a, c0499o.f4586b));
                }
                break;
            default:
                super.k(qVar, obj);
                break;
        }
    }
}
