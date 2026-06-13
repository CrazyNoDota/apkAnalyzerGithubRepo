package l;

import a.AbstractC0119a;

/* JADX INFO: renamed from: l.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0519a extends AbstractC0119a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile C0519a f4667b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0522d f4668a = new C0522d();

    public static C0519a K0() {
        if (f4667b != null) {
            return f4667b;
        }
        synchronized (C0519a.class) {
            try {
                if (f4667b == null) {
                    f4667b = new C0519a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f4667b;
    }
}
