package p098b2;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: b2.t */
/* JADX INFO: loaded from: classes.dex */
public final class C1043t implements InterfaceC1035l {

    /* JADX INFO: renamed from: a */
    public static final Charset f2917a = Charset.forName("UTF8");

    /* JADX INFO: renamed from: b */
    public static final C1043t f2918b = new C1043t();

    /* JADX INFO: renamed from: c */
    public static String m2257c(ByteBuffer byteBuffer) {
        byte[] bArrArray;
        int iArrayOffset;
        if (byteBuffer == null) {
            return null;
        }
        int iRemaining = byteBuffer.remaining();
        if (byteBuffer.hasArray()) {
            bArrArray = byteBuffer.array();
            iArrayOffset = byteBuffer.arrayOffset();
        } else {
            bArrArray = new byte[iRemaining];
            byteBuffer.get(bArrArray);
            iArrayOffset = 0;
        }
        return new String(bArrArray, iArrayOffset, iRemaining, f2917a);
    }

    /* JADX INFO: renamed from: d */
    public static ByteBuffer m2258d(String str) {
        if (str == null) {
            return null;
        }
        byte[] bytes = str.getBytes(f2917a);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bytes.length);
        byteBufferAllocateDirect.put(bytes);
        return byteBufferAllocateDirect;
    }

    @Override // p098b2.InterfaceC1035l
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo2239a(ByteBuffer byteBuffer) {
        return m2257c(byteBuffer);
    }

    @Override // p098b2.InterfaceC1035l
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ ByteBuffer mo2240b(Object obj) {
        return m2258d((String) obj);
    }
}
