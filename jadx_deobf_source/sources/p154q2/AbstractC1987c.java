package p154q2;

import p003A2.AbstractC0011i;
import p091a.AbstractC0872a;

/* JADX INFO: renamed from: q2.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1987c extends AbstractC0872a {
    /* JADX INFO: renamed from: K0 */
    public static void m3815K0(int i3, int i4, int i5, byte[] bArr, byte[] bArr2) {
        AbstractC0011i.m26e(bArr, "<this>");
        AbstractC0011i.m26e(bArr2, "destination");
        System.arraycopy(bArr, i4, bArr2, i3, i5 - i4);
    }

    /* JADX INFO: renamed from: L0 */
    public static final void m3816L0(int i3, int i4, int i5, Object[] objArr, Object[] objArr2) {
        AbstractC0011i.m26e(objArr, "<this>");
        AbstractC0011i.m26e(objArr2, "destination");
        System.arraycopy(objArr, i4, objArr2, i3, i5 - i4);
    }
}
