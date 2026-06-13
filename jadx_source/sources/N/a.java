package N;

import A2.j;
import java.util.Map;
import z2.l;

/* JADX INFO: loaded from: classes.dex */
public final class a extends j implements l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f1208g = new a(1);

    @Override // z2.l
    public final Object j(Object obj) {
        String strValueOf;
        Map.Entry entry = (Map.Entry) obj;
        A2.i.e(entry, "entry");
        Object value = entry.getValue();
        if (value instanceof byte[]) {
            byte[] bArr = (byte[]) value;
            A2.i.e(bArr, "<this>");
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
            A2.i.d(strValueOf, "toString(...)");
        } else {
            strValueOf = String.valueOf(entry.getValue());
        }
        return "  " + ((e) entry.getKey()).f1216a + " = " + strValueOf;
    }
}
