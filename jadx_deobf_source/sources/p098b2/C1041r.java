package p098b2;

import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p045M.C0510k;

/* JADX INFO: renamed from: b2.r */
/* JADX INFO: loaded from: classes.dex */
public class C1041r implements InterfaceC1035l {

    /* JADX INFO: renamed from: a */
    public static final C1041r f2913a = new C1041r();

    /* JADX INFO: renamed from: b */
    public static final boolean f2914b;

    /* JADX INFO: renamed from: c */
    public static final Charset f2915c;

    static {
        f2914b = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN;
        f2915c = Charset.forName("UTF8");
    }

    /* JADX INFO: renamed from: c */
    public static final void m2248c(ByteBuffer byteBuffer, int i3) {
        int iPosition = byteBuffer.position() % i3;
        if (iPosition != 0) {
            byteBuffer.position((byteBuffer.position() + i3) - iPosition);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final int m2249d(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            throw new IllegalArgumentException("Message corrupted");
        }
        int i3 = byteBuffer.get() & 255;
        return i3 < 254 ? i3 : i3 == 254 ? byteBuffer.getChar() : byteBuffer.getInt();
    }

    /* JADX INFO: renamed from: g */
    public static final void m2250g(C1040q c1040q, int i3) {
        int size = c1040q.size() % i3;
        if (size != 0) {
            for (int i4 = 0; i4 < i3 - size; i4++) {
                c1040q.write(0);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m2251h(C1040q c1040q, int i3) {
        if (f2914b) {
            c1040q.write(i3);
            c1040q.write(i3 >>> 8);
            c1040q.write(i3 >>> 16);
            c1040q.write(i3 >>> 24);
            return;
        }
        c1040q.write(i3 >>> 24);
        c1040q.write(i3 >>> 16);
        c1040q.write(i3 >>> 8);
        c1040q.write(i3);
    }

    /* JADX INFO: renamed from: i */
    public static final void m2252i(C1040q c1040q, long j3) {
        if (f2914b) {
            c1040q.write((byte) j3);
            c1040q.write((byte) (j3 >>> 8));
            c1040q.write((byte) (j3 >>> 16));
            c1040q.write((byte) (j3 >>> 24));
            c1040q.write((byte) (j3 >>> 32));
            c1040q.write((byte) (j3 >>> 40));
            c1040q.write((byte) (j3 >>> 48));
            c1040q.write((byte) (j3 >>> 56));
            return;
        }
        c1040q.write((byte) (j3 >>> 56));
        c1040q.write((byte) (j3 >>> 48));
        c1040q.write((byte) (j3 >>> 40));
        c1040q.write((byte) (j3 >>> 32));
        c1040q.write((byte) (j3 >>> 24));
        c1040q.write((byte) (j3 >>> 16));
        c1040q.write((byte) (j3 >>> 8));
        c1040q.write((byte) j3);
    }

    /* JADX INFO: renamed from: j */
    public static final void m2253j(C1040q c1040q, int i3) {
        if (i3 < 254) {
            c1040q.write(i3);
            return;
        }
        if (i3 > 65535) {
            c1040q.write(255);
            m2251h(c1040q, i3);
            return;
        }
        c1040q.write(254);
        if (f2914b) {
            c1040q.write(i3);
            c1040q.write(i3 >>> 8);
        } else {
            c1040q.write(i3 >>> 8);
            c1040q.write(i3);
        }
    }

    @Override // p098b2.InterfaceC1035l
    /* JADX INFO: renamed from: a */
    public final Object mo2239a(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        byteBuffer.order(ByteOrder.nativeOrder());
        Object objM2254e = m2254e(byteBuffer);
        if (byteBuffer.hasRemaining()) {
            throw new IllegalArgumentException("Message corrupted");
        }
        return objM2254e;
    }

    @Override // p098b2.InterfaceC1035l
    /* JADX INFO: renamed from: b */
    public final ByteBuffer mo2240b(Object obj) {
        if (obj == null) {
            return null;
        }
        C1040q c1040q = new C1040q();
        mo2256k(c1040q, obj);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(c1040q.size());
        byteBufferAllocateDirect.put(c1040q.m2247a(), 0, c1040q.size());
        return byteBufferAllocateDirect;
    }

    /* JADX INFO: renamed from: e */
    public final Object m2254e(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            return mo2255f(byteBuffer.get(), byteBuffer);
        }
        throw new IllegalArgumentException("Message corrupted");
    }

    /* JADX INFO: renamed from: f */
    public Object mo2255f(byte b3, ByteBuffer byteBuffer) {
        Object bigInteger;
        Charset charset = f2915c;
        int i3 = 0;
        switch (b3) {
            case 0:
                return null;
            case 1:
                return Boolean.TRUE;
            case 2:
                return Boolean.FALSE;
            case 3:
                return Integer.valueOf(byteBuffer.getInt());
            case 4:
                return Long.valueOf(byteBuffer.getLong());
            case 5:
                byte[] bArr = new byte[m2249d(byteBuffer)];
                byteBuffer.get(bArr);
                bigInteger = new BigInteger(new String(bArr, charset), 16);
                break;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                m2248c(byteBuffer, 8);
                return Double.valueOf(byteBuffer.getDouble());
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                byte[] bArr2 = new byte[m2249d(byteBuffer)];
                byteBuffer.get(bArr2);
                bigInteger = new String(bArr2, charset);
                break;
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                byte[] bArr3 = new byte[m2249d(byteBuffer)];
                byteBuffer.get(bArr3);
                return bArr3;
            case 9:
                int iM2249d = m2249d(byteBuffer);
                int[] iArr = new int[iM2249d];
                m2248c(byteBuffer, 4);
                byteBuffer.asIntBuffer().get(iArr);
                byteBuffer.position((iM2249d * 4) + byteBuffer.position());
                return iArr;
            case 10:
                int iM2249d2 = m2249d(byteBuffer);
                long[] jArr = new long[iM2249d2];
                m2248c(byteBuffer, 8);
                byteBuffer.asLongBuffer().get(jArr);
                byteBuffer.position((iM2249d2 * 8) + byteBuffer.position());
                return jArr;
            case 11:
                int iM2249d3 = m2249d(byteBuffer);
                double[] dArr = new double[iM2249d3];
                m2248c(byteBuffer, 8);
                byteBuffer.asDoubleBuffer().get(dArr);
                byteBuffer.position((iM2249d3 * 8) + byteBuffer.position());
                return dArr;
            case 12:
                int iM2249d4 = m2249d(byteBuffer);
                ArrayList arrayList = new ArrayList(iM2249d4);
                while (i3 < iM2249d4) {
                    arrayList.add(m2254e(byteBuffer));
                    i3++;
                }
                return arrayList;
            case 13:
                int iM2249d5 = m2249d(byteBuffer);
                HashMap map = new HashMap();
                while (i3 < iM2249d5) {
                    map.put(m2254e(byteBuffer), m2254e(byteBuffer));
                    i3++;
                }
                return map;
            case 14:
                int iM2249d6 = m2249d(byteBuffer);
                float[] fArr = new float[iM2249d6];
                m2248c(byteBuffer, 4);
                byteBuffer.asFloatBuffer().get(fArr);
                byteBuffer.position((iM2249d6 * 4) + byteBuffer.position());
                return fArr;
            default:
                throw new IllegalArgumentException("Message corrupted");
        }
        return bigInteger;
    }

    /* JADX INFO: renamed from: k */
    public void mo2256k(C1040q c1040q, Object obj) {
        int i3 = 0;
        if (obj == null || obj.equals(null)) {
            c1040q.write(0);
            return;
        }
        if (obj instanceof Boolean) {
            c1040q.write(((Boolean) obj).booleanValue() ? 1 : 2);
            return;
        }
        boolean z3 = obj instanceof Number;
        Charset charset = f2915c;
        if (z3) {
            if ((obj instanceof Integer) || (obj instanceof Short) || (obj instanceof Byte)) {
                c1040q.write(3);
                m2251h(c1040q, ((Number) obj).intValue());
                return;
            }
            if (obj instanceof Long) {
                c1040q.write(4);
                m2252i(c1040q, ((Long) obj).longValue());
                return;
            }
            if ((obj instanceof Float) || (obj instanceof Double)) {
                c1040q.write(6);
                m2250g(c1040q, 8);
                m2252i(c1040q, Double.doubleToLongBits(((Number) obj).doubleValue()));
                return;
            } else {
                if (!(obj instanceof BigInteger)) {
                    throw new IllegalArgumentException("Unsupported Number type: " + obj.getClass());
                }
                c1040q.write(5);
                byte[] bytes = ((BigInteger) obj).toString(16).getBytes(charset);
                m2253j(c1040q, bytes.length);
                c1040q.write(bytes, 0, bytes.length);
                return;
            }
        }
        if (obj instanceof CharSequence) {
            c1040q.write(7);
            byte[] bytes2 = obj.toString().getBytes(charset);
            m2253j(c1040q, bytes2.length);
            c1040q.write(bytes2, 0, bytes2.length);
            return;
        }
        if (obj instanceof byte[]) {
            c1040q.write(8);
            byte[] bArr = (byte[]) obj;
            m2253j(c1040q, bArr.length);
            c1040q.write(bArr, 0, bArr.length);
            return;
        }
        if (obj instanceof int[]) {
            c1040q.write(9);
            int[] iArr = (int[]) obj;
            m2253j(c1040q, iArr.length);
            m2250g(c1040q, 4);
            int length = iArr.length;
            while (i3 < length) {
                m2251h(c1040q, iArr[i3]);
                i3++;
            }
            return;
        }
        if (obj instanceof long[]) {
            c1040q.write(10);
            long[] jArr = (long[]) obj;
            m2253j(c1040q, jArr.length);
            m2250g(c1040q, 8);
            int length2 = jArr.length;
            while (i3 < length2) {
                m2252i(c1040q, jArr[i3]);
                i3++;
            }
            return;
        }
        if (obj instanceof double[]) {
            c1040q.write(11);
            double[] dArr = (double[]) obj;
            m2253j(c1040q, dArr.length);
            m2250g(c1040q, 8);
            int length3 = dArr.length;
            while (i3 < length3) {
                m2252i(c1040q, Double.doubleToLongBits(dArr[i3]));
                i3++;
            }
            return;
        }
        if (obj instanceof List) {
            c1040q.write(12);
            List list = (List) obj;
            m2253j(c1040q, list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                mo2256k(c1040q, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            c1040q.write(13);
            Map map = (Map) obj;
            m2253j(c1040q, map.size());
            for (Map.Entry entry : map.entrySet()) {
                mo2256k(c1040q, entry.getKey());
                mo2256k(c1040q, entry.getValue());
            }
            return;
        }
        if (!(obj instanceof float[])) {
            throw new IllegalArgumentException("Unsupported value: '" + obj + "' of type '" + obj.getClass() + "'");
        }
        c1040q.write(14);
        float[] fArr = (float[]) obj;
        m2253j(c1040q, fArr.length);
        m2250g(c1040q, 4);
        int length4 = fArr.length;
        while (i3 < length4) {
            m2251h(c1040q, Float.floatToIntBits(fArr[i3]));
            i3++;
        }
    }
}
