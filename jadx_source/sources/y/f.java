package y;

import I1.E;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import m0.y;
import o.C0613f;
import o.C0618k;
import u.AbstractC0698d;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0613f f5548a = new C0613f(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f5549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f5550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0618k f5551d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new i());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f5549b = threadPoolExecutor;
        f5550c = new Object();
        f5551d = new C0618k();
    }

    public static e a(String str, Context context, E e, int i3) {
        C0613f c0613f = f5548a;
        Typeface typeface = (Typeface) c0613f.a(str);
        if (typeface != null) {
            return new e(typeface);
        }
        try {
            y yVarA = b.a(context, e);
            int i4 = 1;
            g[] gVarArr = (g[]) yVarA.f4844b;
            int i5 = yVarA.f4843a;
            if (i5 != 0) {
                i4 = i5 != 1 ? -3 : -2;
            } else if (gVarArr != null && gVarArr.length != 0) {
                int length = gVarArr.length;
                i4 = 0;
                int i6 = 0;
                while (true) {
                    if (i6 >= length) {
                        break;
                    }
                    int i7 = gVarArr[i6].e;
                    if (i7 == 0) {
                        i6++;
                    } else if (i7 >= 0) {
                        i4 = i7;
                    }
                }
            }
            if (i4 != 0) {
                return new e(i4);
            }
            Typeface typefaceG = AbstractC0698d.f5419a.g(context, gVarArr, i3);
            if (typefaceG == null) {
                return new e(-3);
            }
            c0613f.b(str, typefaceG);
            return new e(typefaceG);
        } catch (PackageManager.NameNotFoundException unused) {
            return new e(-1);
        }
    }
}
