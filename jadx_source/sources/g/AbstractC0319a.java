package g;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.util.WeakHashMap;
import k.N;

/* JADX INFO: renamed from: g.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0319a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f3434a = null;

    static {
        new ThreadLocal();
        new WeakHashMap(0);
    }

    public static Drawable a(Context context, int i3) {
        return N.b().c(context, i3);
    }
}
