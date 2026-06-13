package p073T1;

import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import p098b2.InterfaceC1029f;

/* JADX INFO: renamed from: T1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0770g implements InterfaceC1029f {

    /* JADX INFO: renamed from: a */
    public final FlutterJNI f1907a;

    /* JADX INFO: renamed from: b */
    public final int f1908b;

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f1909c = new AtomicBoolean(false);

    public C0770g(FlutterJNI flutterJNI, int i3) {
        this.f1907a = flutterJNI;
        this.f1908b = i3;
    }

    @Override // p098b2.InterfaceC1029f
    /* JADX INFO: renamed from: a */
    public final void mo1254a(ByteBuffer byteBuffer) {
        if (this.f1909c.getAndSet(true)) {
            throw new IllegalStateException("Reply already submitted");
        }
        int i3 = this.f1908b;
        FlutterJNI flutterJNI = this.f1907a;
        if (byteBuffer == null) {
            flutterJNI.invokePlatformMessageEmptyResponseCallback(i3);
        } else {
            flutterJNI.invokePlatformMessageResponseCallback(i3, byteBuffer, byteBuffer.position());
        }
    }
}
