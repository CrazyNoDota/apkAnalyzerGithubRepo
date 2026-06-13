package p066R1;

import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import p024G0.C0234z;
import p059P2.C0614i;
import p098b2.InterfaceC1029f;
import p098b2.InterfaceC1030g;

/* JADX INFO: renamed from: R1.u */
/* JADX INFO: loaded from: classes.dex */
public final class C0674u implements InterfaceC0676w {

    /* JADX INFO: renamed from: f */
    public final InterfaceC1030g f1624f;

    /* JADX INFO: renamed from: g */
    public final HashMap f1625g = new HashMap();

    /* JADX INFO: renamed from: h */
    public final HashMap f1626h;

    /* JADX INFO: renamed from: i */
    public final C0614i f1627i;

    public C0674u(InterfaceC1030g interfaceC1030g) {
        HashMap map = new HashMap();
        this.f1626h = map;
        this.f1627i = new C0614i();
        this.f1624f = interfaceC1030g;
        C0678y c0678y = AbstractC0649B.f1524a;
        C0648A c0648a = new C0648A();
        c0648a.f1523a = false;
        C0648A c0648a2 = new C0648A[]{c0648a}[0];
        c0648a2.getClass();
        map.put(4294967556L, c0648a2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02ed  */
    @Override // p066R1.InterfaceC0676w
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo1255a(android.view.KeyEvent r30, p024G0.C0234z r31) {
        /*
            Method dump skipped, instruction units count: 899
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p066R1.C0674u.mo1255a(android.view.KeyEvent, G0.z):void");
    }

    /* JADX INFO: renamed from: b */
    public final void m1256b(C0671r c0671r, final C0234z c0234z) {
        long j3;
        long j4;
        byte[] bytes = null;
        InterfaceC1029f interfaceC1029f = c0234z == null ? null : new InterfaceC1029f() { // from class: R1.s
            @Override // p098b2.InterfaceC1029f
            /* JADX INFO: renamed from: a */
            public final void mo1254a(ByteBuffer byteBuffer) {
                Boolean boolValueOf = Boolean.FALSE;
                if (byteBuffer != null) {
                    byteBuffer.rewind();
                    if (byteBuffer.capacity() != 0) {
                        boolValueOf = Boolean.valueOf(byteBuffer.get() != 0);
                    }
                } else {
                    Log.w("KeyEmbedderResponder", "A null reply was received when sending a key event to the framework.");
                }
                c0234z.m654a(boolValueOf.booleanValue());
            }
        };
        try {
            String str = c0671r.f1617g;
            if (str != null) {
                bytes = str.getBytes("UTF-8");
            }
            int length = bytes == null ? 0 : bytes.length;
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(length + 56);
            byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocateDirect.putLong(length);
            byteBufferAllocateDirect.putLong(c0671r.f1611a);
            int i3 = c0671r.f1612b;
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
            byteBufferAllocateDirect.putLong(c0671r.f1613c);
            byteBufferAllocateDirect.putLong(c0671r.f1614d);
            byteBufferAllocateDirect.putLong(c0671r.f1615e ? 1L : 0L);
            int i4 = c0671r.f1616f;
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
            this.f1624f.mo923s("flutter/keydata", byteBufferAllocateDirect, interfaceC1029f);
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError("UTF-8 not supported");
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m1257c(boolean z3, Long l3, Long l4, long j3) {
        C0671r c0671r = new C0671r();
        c0671r.f1611a = j3;
        c0671r.f1612b = z3 ? 1 : 2;
        c0671r.f1614d = l3.longValue();
        c0671r.f1613c = l4.longValue();
        c0671r.f1617g = null;
        c0671r.f1615e = true;
        c0671r.f1616f = 1;
        if (l4.longValue() != 0 && l3.longValue() != 0) {
            if (!z3) {
                l3 = null;
            }
            m1258d(l4, l3);
        }
        m1256b(c0671r, null);
    }

    /* JADX INFO: renamed from: d */
    public final void m1258d(Long l3, Long l4) {
        HashMap map = this.f1625g;
        if (l4 != null) {
            if (((Long) map.put(l3, l4)) != null) {
                throw new AssertionError("The key was not empty");
            }
        } else if (((Long) map.remove(l3)) == null) {
            throw new AssertionError("The key was empty");
        }
    }
}
