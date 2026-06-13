package p090Z0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;

/* JADX INFO: renamed from: Z0.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0867a {

    /* JADX INFO: renamed from: a */
    public static final int[] f2137a = m1569c(new byte[]{101, 120, 112, 97, 110, 100, 32, 51, 50, 45, 98, 121, 116, 101, 32, 107});

    /* JADX INFO: renamed from: a */
    public static void m1567a(int i3, int i4, int i5, int i6, int[] iArr) {
        int i7 = iArr[i3] + iArr[i4];
        iArr[i3] = i7;
        int i8 = i7 ^ iArr[i6];
        int i9 = (i8 >>> (-16)) | (i8 << 16);
        iArr[i6] = i9;
        int i10 = iArr[i5] + i9;
        iArr[i5] = i10;
        int i11 = iArr[i4] ^ i10;
        int i12 = (i11 >>> (-12)) | (i11 << 12);
        iArr[i4] = i12;
        int i13 = iArr[i3] + i12;
        iArr[i3] = i13;
        int i14 = iArr[i6] ^ i13;
        int i15 = (i14 >>> (-8)) | (i14 << 8);
        iArr[i6] = i15;
        int i16 = iArr[i5] + i15;
        iArr[i5] = i16;
        int i17 = iArr[i4] ^ i16;
        iArr[i4] = (i17 >>> (-7)) | (i17 << 7);
    }

    /* JADX INFO: renamed from: b */
    public static void m1568b(int[] iArr) {
        for (int i3 = 0; i3 < 10; i3++) {
            m1567a(0, 4, 8, 12, iArr);
            m1567a(1, 5, 9, 13, iArr);
            m1567a(2, 6, 10, 14, iArr);
            m1567a(3, 7, 11, 15, iArr);
            m1567a(0, 5, 10, 15, iArr);
            m1567a(1, 6, 11, 12, iArr);
            m1567a(2, 7, 8, 13, iArr);
            m1567a(3, 4, 9, 14, iArr);
        }
    }

    /* JADX INFO: renamed from: c */
    public static int[] m1569c(byte[] bArr) {
        IntBuffer intBufferAsIntBuffer = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        intBufferAsIntBuffer.get(iArr);
        return iArr;
    }
}
