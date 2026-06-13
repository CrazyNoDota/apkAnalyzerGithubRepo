package p178y;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p033I1.C0273E;
import p136m0.C1817y;
import p143o.C1896f;
import p143o.C1901k;
import p165u.AbstractC2089d;

/* JADX INFO: renamed from: y.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2152f {

    /* JADX INFO: renamed from: a */
    public static final C1896f f5809a = new C1896f(16);

    /* JADX INFO: renamed from: b */
    public static final ThreadPoolExecutor f5810b;

    /* JADX INFO: renamed from: c */
    public static final Object f5811c;

    /* JADX INFO: renamed from: d */
    public static final C1901k f5812d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new ThreadFactoryC2155i());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f5810b = threadPoolExecutor;
        f5811c = new Object();
        f5812d = new C1901k();
    }

    /* JADX INFO: renamed from: a */
    public static C2151e m3988a(String str, Context context, C0273E c0273e, int i3) {
        C1896f c1896f = f5809a;
        Typeface typeface = (Typeface) c1896f.m3774a(str);
        if (typeface != null) {
            return new C2151e(typeface);
        }
        try {
            C1817y c1817yM3987a = AbstractC2148b.m3987a(context, c0273e);
            int i4 = 1;
            C2153g[] c2153gArr = (C2153g[]) c1817yM3987a.f5073b;
            int i5 = c1817yM3987a.f5072a;
            if (i5 != 0) {
                i4 = i5 != 1 ? -3 : -2;
            } else if (c2153gArr != null && c2153gArr.length != 0) {
                int length = c2153gArr.length;
                i4 = 0;
                int i6 = 0;
                while (true) {
                    if (i6 >= length) {
                        break;
                    }
                    int i7 = c2153gArr[i6].f5817e;
                    if (i7 == 0) {
                        i6++;
                    } else if (i7 >= 0) {
                        i4 = i7;
                    }
                }
            }
            if (i4 != 0) {
                return new C2151e(i4);
            }
            Typeface typefaceMo1042g = AbstractC2089d.f5673a.mo1042g(context, c2153gArr, i3);
            if (typefaceMo1042g == null) {
                return new C2151e(-3);
            }
            c1896f.m3775b(str, typefaceMo1042g);
            return new C2151e(typefaceMo1042g);
        } catch (PackageManager.NameNotFoundException unused) {
            return new C2151e(-1);
        }
    }
}
