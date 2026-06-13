package p049N;

import java.util.Map;
import p003A2.AbstractC0011i;
import p003A2.AbstractC0012j;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: N.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0538a extends AbstractC0012j implements InterfaceC2199l {

    /* JADX INFO: renamed from: g */
    public static final C0538a f1258g = new C0538a(1);

    @Override // p184z2.InterfaceC2199l
    /* JADX INFO: renamed from: j */
    public final Object mo32j(Object obj) {
        String strValueOf;
        Map.Entry entry = (Map.Entry) obj;
        AbstractC0011i.m26e(entry, "entry");
        Object value = entry.getValue();
        if (value instanceof byte[]) {
            byte[] bArr = (byte[]) value;
            AbstractC0011i.m26e(bArr, "<this>");
            StringBuilder sb = new StringBuilder();
            sb.append((CharSequence) "[");
            int i3 = 0;
            for (byte b3 : bArr) {
                i3++;
                if (i3 > 1) {
                    sb.append((CharSequence) ", ");
                }
                sb.append((CharSequence) String.valueOf((int) b3));
            }
            sb.append((CharSequence) "]");
            strValueOf = sb.toString();
            AbstractC0011i.m25d(strValueOf, "toString(...)");
        } else {
            strValueOf = String.valueOf(entry.getValue());
        }
        return "  " + ((C0542e) entry.getKey()).f1266a + " = " + strValueOf;
    }
}
