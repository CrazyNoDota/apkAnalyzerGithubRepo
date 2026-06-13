package p130k1;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: k1.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1711f {

    /* JADX INFO: renamed from: a */
    public static final Charset f4740a = Charset.forName("UTF-8");

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e2, code lost:
    
        if (r7 != 4) goto L58;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] m3624a(java.lang.String r15) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p130k1.AbstractC1711f.m3624a(java.lang.String):byte[]");
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m3625b(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = AbstractC1710e.f4739g;
        int i3 = (length / 3) * 4;
        if (length % 3 > 0) {
            i3 += 4;
        }
        byte[] bArr3 = new byte[i3];
        int i4 = 0;
        int i5 = -1;
        int i6 = 0;
        while (true) {
            int i7 = i4 + 3;
            if (i7 > length) {
                break;
            }
            int i8 = (bArr[i4 + 2] & 255) | ((bArr[i4] & 255) << 16) | ((bArr[i4 + 1] & 255) << 8);
            bArr3[i6] = bArr2[(i8 >> 18) & 63];
            bArr3[i6 + 1] = bArr2[(i8 >> 12) & 63];
            bArr3[i6 + 2] = bArr2[(i8 >> 6) & 63];
            bArr3[i6 + 3] = bArr2[i8 & 63];
            int i9 = i6 + 4;
            i5--;
            if (i5 == 0) {
                i6 += 5;
                bArr3[i9] = 10;
                i5 = 19;
            } else {
                i6 = i9;
            }
            i4 = i7;
        }
        if (i4 == length - 1) {
            int i10 = (bArr[i4] & 255) << 4;
            bArr3[i6] = bArr2[(i10 >> 6) & 63];
            bArr3[i6 + 1] = bArr2[i10 & 63];
            bArr3[i6 + 2] = 61;
            bArr3[i6 + 3] = 61;
        } else if (i4 == length - 2) {
            int i11 = ((bArr[i4 + 1] & 255) << 2) | ((bArr[i4] & 255) << 10);
            bArr3[i6] = bArr2[(i11 >> 12) & 63];
            bArr3[i6 + 1] = bArr2[(i11 >> 6) & 63];
            bArr3[i6 + 2] = bArr2[i11 & 63];
            bArr3[i6 + 3] = 61;
        }
        return bArr3;
    }
}
