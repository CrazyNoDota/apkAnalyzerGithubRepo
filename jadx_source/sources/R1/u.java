package R1;

import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class u implements w {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b2.g f1557f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f1558g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f1559h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final P2.i f1560i;

    public u(b2.g gVar) {
        HashMap map = new HashMap();
        this.f1559h = map;
        this.f1560i = new P2.i();
        this.f1557f = gVar;
        y yVar = B.f1462a;
        A a3 = new A();
        a3.f1461a = false;
        A a4 = new A[]{a3}[0];
        a4.getClass();
        map.put(4294967556L, a4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02ed  */
    @Override // R1.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(android.view.KeyEvent r30, G0.z r31) {
        /*
            Method dump skipped, instruction units count: 899
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: R1.u.a(android.view.KeyEvent, G0.z):void");
    }

    public final void b(r rVar, final G0.z zVar) {
        long j3;
        long j4;
        byte[] bytes = null;
        b2.f fVar = zVar == null ? null : new b2.f() { // from class: R1.s
            @Override // b2.f
            public final void a(ByteBuffer byteBuffer) {
                Boolean boolValueOf = Boolean.FALSE;
                if (byteBuffer != null) {
                    byteBuffer.rewind();
                    if (byteBuffer.capacity() != 0) {
                        boolValueOf = Boolean.valueOf(byteBuffer.get() != 0);
                    }
                } else {
                    Log.w("KeyEmbedderResponder", "A null reply was received when sending a key event to the framework.");
                }
                zVar.a(boolValueOf.booleanValue());
            }
        };
        try {
            String str = rVar.f1550g;
            if (str != null) {
                bytes = str.getBytes("UTF-8");
            }
            int length = bytes == null ? 0 : bytes.length;
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(length + 56);
            byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocateDirect.putLong(length);
            byteBufferAllocateDirect.putLong(rVar.f1545a);
            int i3 = rVar.f1546b;
            if (i3 == 1) {
                j3 = 0;
            } else if (i3 == 2) {
                j3 = 1;
            } else {
                if (i3 != 3) {
                    throw null;
                }
                j3 = 2;
            }
            byteBufferAllocateDirect.putLong(j3);
            byteBufferAllocateDirect.putLong(rVar.f1547c);
            byteBufferAllocateDirect.putLong(rVar.f1548d);
            byteBufferAllocateDirect.putLong(rVar.e ? 1L : 0L);
            int i4 = rVar.f1549f;
            if (i4 == 1) {
                j4 = 0;
            } else if (i4 == 2) {
                j4 = 1;
            } else if (i4 == 3) {
                j4 = 2;
            } else if (i4 == 4) {
                j4 = 3;
            } else {
                if (i4 != 5) {
                    throw null;
                }
                j4 = 4;
            }
            byteBufferAllocateDirect.putLong(j4);
            if (bytes != null) {
                byteBufferAllocateDirect.put(bytes);
            }
            this.f1557f.s("flutter/keydata", byteBufferAllocateDirect, fVar);
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError("UTF-8 not supported");
        }
    }

    public final void c(boolean z3, Long l3, Long l4, long j3) {
        r rVar = new r();
        rVar.f1545a = j3;
        rVar.f1546b = z3 ? 1 : 2;
        rVar.f1548d = l3.longValue();
        rVar.f1547c = l4.longValue();
        rVar.f1550g = null;
        rVar.e = true;
        rVar.f1549f = 1;
        if (l4.longValue() != 0 && l3.longValue() != 0) {
            if (!z3) {
                l3 = null;
            }
            d(l4, l3);
        }
        b(rVar, null);
    }

    public final void d(Long l3, Long l4) {
        HashMap map = this.f1558g;
        if (l4 != null) {
            if (((Long) map.put(l3, l4)) != null) {
                throw new AssertionError("The key was not empty");
            }
        } else if (((Long) map.remove(l3)) == null) {
            throw new AssertionError("The key was empty");
        }
    }
}
