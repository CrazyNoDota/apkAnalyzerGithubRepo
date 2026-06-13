package p098b2;

import android.util.Log;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: b2.s */
/* JADX INFO: loaded from: classes.dex */
public final class C1042s implements InterfaceC1038o {

    /* JADX INFO: renamed from: a */
    public static final C1042s f2916a;

    static {
        C1041r c1041r = C1041r.f2913a;
        f2916a = new C1042s();
    }

    @Override // p098b2.InterfaceC1038o
    /* JADX INFO: renamed from: a */
    public final ByteBuffer mo2241a(Object obj) throws IOException {
        C1040q c1040q = new C1040q();
        c1040q.write(0);
        C1041r.f2913a.mo2256k(c1040q, obj);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(c1040q.size());
        byteBufferAllocateDirect.put(c1040q.m2247a(), 0, c1040q.size());
        return byteBufferAllocateDirect;
    }

    @Override // p098b2.InterfaceC1038o
    /* JADX INFO: renamed from: b */
    public final C1024a mo2242b(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.nativeOrder());
        C1041r c1041r = C1041r.f2913a;
        Object objM2254e = c1041r.m2254e(byteBuffer);
        Object objM2254e2 = c1041r.m2254e(byteBuffer);
        if (!(objM2254e instanceof String) || byteBuffer.hasRemaining()) {
            throw new IllegalArgumentException("Method call corrupted");
        }
        return new C1024a((String) objM2254e, objM2254e2, 1, false);
    }

    @Override // p098b2.InterfaceC1038o
    /* JADX INFO: renamed from: c */
    public final Object mo2243c(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.nativeOrder());
        byte b3 = byteBuffer.get();
        if (b3 != 0) {
            if (b3 == 1) {
            }
            throw new IllegalArgumentException("Envelope corrupted");
        }
        Object objM2254e = C1041r.f2913a.m2254e(byteBuffer);
        if (!byteBuffer.hasRemaining()) {
            return objM2254e;
        }
        C1041r c1041r = C1041r.f2913a;
        Object objM2254e2 = c1041r.m2254e(byteBuffer);
        Object objM2254e3 = c1041r.m2254e(byteBuffer);
        Object objM2254e4 = c1041r.m2254e(byteBuffer);
        if ((objM2254e2 instanceof String) && ((objM2254e3 == null || (objM2254e3 instanceof String)) && !byteBuffer.hasRemaining())) {
            throw new C1032i((String) objM2254e2, (String) objM2254e3, objM2254e4);
        }
        throw new IllegalArgumentException("Envelope corrupted");
    }

    @Override // p098b2.InterfaceC1038o
    /* JADX INFO: renamed from: d */
    public final ByteBuffer mo2244d(C1024a c1024a) {
        C1040q c1040q = new C1040q();
        C1041r c1041r = C1041r.f2913a;
        c1041r.mo2256k(c1040q, (String) c1024a.f2902g);
        c1041r.mo2256k(c1040q, c1024a.f2903h);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(c1040q.size());
        byteBufferAllocateDirect.put(c1040q.m2247a(), 0, c1040q.size());
        return byteBufferAllocateDirect;
    }

    @Override // p098b2.InterfaceC1038o
    /* JADX INFO: renamed from: e */
    public final ByteBuffer mo2245e(String str, String str2) throws IOException {
        C1040q c1040q = new C1040q();
        c1040q.write(1);
        C1041r c1041r = C1041r.f2913a;
        c1041r.mo2256k(c1040q, "error");
        c1041r.mo2256k(c1040q, str);
        c1040q.write(0);
        c1041r.mo2256k(c1040q, str2);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(c1040q.size());
        byteBufferAllocateDirect.put(c1040q.m2247a(), 0, c1040q.size());
        return byteBufferAllocateDirect;
    }

    @Override // p098b2.InterfaceC1038o
    /* JADX INFO: renamed from: f */
    public final ByteBuffer mo2246f(String str, String str2, Object obj) throws IOException {
        C1040q c1040q = new C1040q();
        c1040q.write(1);
        C1041r c1041r = C1041r.f2913a;
        c1041r.mo2256k(c1040q, str);
        c1041r.mo2256k(c1040q, str2);
        if (obj instanceof Throwable) {
            c1041r.mo2256k(c1040q, Log.getStackTraceString((Throwable) obj));
        } else {
            c1041r.mo2256k(c1040q, obj);
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(c1040q.size());
        byteBufferAllocateDirect.put(c1040q.m2247a(), 0, c1040q.size());
        return byteBufferAllocateDirect;
    }
}
