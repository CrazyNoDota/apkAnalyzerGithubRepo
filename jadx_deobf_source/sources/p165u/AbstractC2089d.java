package p165u;

import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.Method;
import p046M0.AbstractC0511a;
import p143o.C1896f;

/* JADX INFO: renamed from: u.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2089d {

    /* JADX INFO: renamed from: a */
    public static final AbstractC0511a f5673a;

    /* JADX INFO: renamed from: b */
    public static final C1896f f5674b;

    static {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 29) {
            f5673a = new C2094i();
        } else if (i3 >= 28) {
            f5673a = new C2093h();
        } else if (i3 >= 26) {
            f5673a = new C2092g();
        } else {
            Method method = C2091f.f5682h;
            if (method == null) {
                Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
            }
            if (method != null) {
                f5673a = new C2091f();
            } else {
                f5673a = new C2090e();
            }
        }
        f5674b = new C1896f(16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Typeface m3933a(android.content.Context r14, p161t.InterfaceC2066b r15, android.content.res.Resources r16, int r17, java.lang.String r18, int r19, int r20, p009C0.C0111q r21) {
        /*
            Method dump skipped, instruction units count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p165u.AbstractC2089d.m3933a(android.content.Context, t.b, android.content.res.Resources, int, java.lang.String, int, int, C0.q):android.graphics.Typeface");
    }

    /* JADX INFO: renamed from: b */
    public static String m3934b(Resources resources, int i3, String str, int i4, int i5) {
        return resources.getResourcePackageName(i3) + '-' + str + '-' + i4 + '-' + i3 + '-' + i5;
    }
}
