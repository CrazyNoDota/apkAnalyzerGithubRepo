package q2;

import a.AbstractC0119a;

/* JADX INFO: renamed from: q2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0644c extends AbstractC0119a {
    public static void K0(int i3, int i4, int i5, byte[] bArr, byte[] bArr2) {
        A2.i.e(bArr, "<this>");
        A2.i.e(bArr2, "destination");
        System.arraycopy(bArr, i4, bArr2, i3, i5 - i4);
    }

    public static final void L0(int i3, int i4, int i5, Object[] objArr, Object[] objArr2) {
        A2.i.e(objArr, "<this>");
        A2.i.e(objArr2, "destination");
        System.arraycopy(objArr, i4, objArr2, i3, i5 - i4);
    }
}
