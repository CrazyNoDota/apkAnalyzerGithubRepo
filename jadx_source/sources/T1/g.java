package T1;

import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class g implements b2.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FlutterJNI f1821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f1823c = new AtomicBoolean(false);

    public g(FlutterJNI flutterJNI, int i3) {
        this.f1821a = flutterJNI;
        this.f1822b = i3;
    }

    @Override // b2.f
    public final void a(ByteBuffer byteBuffer) {
        if (this.f1823c.getAndSet(true)) {
            throw new IllegalStateException("Reply already submitted");
        }
        int i3 = this.f1822b;
        FlutterJNI flutterJNI = this.f1821a;
        if (byteBuffer == null) {
            flutterJNI.invokePlatformMessageEmptyResponseCallback(i3);
        } else {
            flutterJNI.invokePlatformMessageResponseCallback(i3, byteBuffer, byteBuffer.position());
        }
    }
}
