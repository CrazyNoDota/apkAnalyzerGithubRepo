package p154q2;

import p074T2.AbstractC0776a;

/* JADX INFO: renamed from: q2.o */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1999o extends AbstractC0776a {
    /* JADX INFO: renamed from: d0 */
    public static int m3825d0(int i3) {
        if (i3 < 0) {
            return i3;
        }
        if (i3 < 3) {
            return i3 + 1;
        }
        if (i3 < 1073741824) {
            return (int) ((i3 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }
}
