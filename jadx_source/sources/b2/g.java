package b2;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public interface g {
    void b(String str, e eVar, G0.f fVar);

    void e(String str, ByteBuffer byteBuffer);

    default G0.f l() {
        return m(new k());
    }

    G0.f m(k kVar);

    void s(String str, ByteBuffer byteBuffer, f fVar);

    void u(String str, e eVar);
}
