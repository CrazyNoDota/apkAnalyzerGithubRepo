package B;

import java.lang.reflect.Field;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Field f28a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f29b = false;

    static {
        new WeakHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0034 A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #0 {all -> 0x0037, blocks: (B:15:0x002a, B:17:0x0034), top: B:31:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(android.view.ViewGroup r4, B.C0001b r5) {
        /*
            r0 = 1
            r1 = 0
            if (r5 != 0) goto L43
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 29
            if (r2 < r3) goto Lf
            android.view.View$AccessibilityDelegate r2 = B.AbstractC0022x.a(r4)
            goto L3a
        Lf:
            boolean r2 = B.B.f29b
            if (r2 == 0) goto L15
        L13:
            r2 = r1
            goto L3a
        L15:
            java.lang.reflect.Field r2 = B.B.f28a
            if (r2 != 0) goto L2a
            java.lang.Class<android.view.View> r2 = android.view.View.class
            java.lang.String r3 = "mAccessibilityDelegate"
            java.lang.reflect.Field r2 = r2.getDeclaredField(r3)     // Catch: java.lang.Throwable -> L27
            B.B.f28a = r2     // Catch: java.lang.Throwable -> L27
            r2.setAccessible(r0)     // Catch: java.lang.Throwable -> L27
            goto L2a
        L27:
            B.B.f29b = r0
            goto L13
        L2a:
            java.lang.reflect.Field r2 = B.B.f28a     // Catch: java.lang.Throwable -> L37
            java.lang.Object r2 = r2.get(r4)     // Catch: java.lang.Throwable -> L37
            boolean r3 = r2 instanceof android.view.View.AccessibilityDelegate     // Catch: java.lang.Throwable -> L37
            if (r3 == 0) goto L13
            android.view.View$AccessibilityDelegate r2 = (android.view.View.AccessibilityDelegate) r2     // Catch: java.lang.Throwable -> L37
            goto L3a
        L37:
            B.B.f29b = r0
            goto L13
        L3a:
            boolean r2 = r2 instanceof B.C0000a
            if (r2 == 0) goto L43
            B.b r5 = new B.b
            r5.<init>()
        L43:
            int r2 = r4.getImportantForAccessibility()
            if (r2 != 0) goto L4c
            r4.setImportantForAccessibility(r0)
        L4c:
            if (r5 != 0) goto L4f
            goto L51
        L4f:
            B.a r1 = r5.f62b
        L51:
            r4.setAccessibilityDelegate(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B.B.a(android.view.ViewGroup, B.b):void");
    }
}
