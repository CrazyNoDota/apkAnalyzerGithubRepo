package u;

import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.Method;
import o.C0613f;

/* JADX INFO: renamed from: u.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0698d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final M0.a f5419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0613f f5420b;

    static {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 29) {
            f5419a = new i();
        } else if (i3 >= 28) {
            f5419a = new h();
        } else if (i3 >= 26) {
            f5419a = new g();
        } else {
            Method method = C0700f.f5428h;
            if (method == null) {
                Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
            }
            if (method != null) {
                f5419a = new C0700f();
            } else {
                f5419a = new C0699e();
            }
        }
        f5420b = new C0613f(16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Typeface a(android.content.Context r14, t.InterfaceC0680b r15, android.content.res.Resources r16, int r17, java.lang.String r18, int r19, int r20, C0.q r21) {
        /*
            Method dump skipped, instruction units count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u.AbstractC0698d.a(android.content.Context, t.b, android.content.res.Resources, int, java.lang.String, int, int, C0.q):android.graphics.Typeface");
    }

    public static String b(Resources resources, int i3, String str, int i4, int i5) {
        return resources.getResourcePackageName(i3) + '-' + str + '-' + i4 + '-' + i3 + '-' + i5;
    }
}
