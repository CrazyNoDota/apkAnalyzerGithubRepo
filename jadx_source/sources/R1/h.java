package R1;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.hardware.HardwareBuffer;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class h extends View implements io.flutter.embedding.engine.renderer.l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ImageReader f1501f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Image f1502g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Bitmap f1503h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.j f1504i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1505j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1506k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, int i3, int i4, int i5) {
        super(context, null);
        ImageReader imageReaderF = f(i3, i4);
        this.f1506k = false;
        this.f1501f = imageReaderF;
        this.f1505j = i5;
        setAlpha(0.0f);
    }

    public static ImageReader f(int i3, int i4) {
        if (i3 <= 0) {
            Locale locale = Locale.US;
            Log.w("FlutterImageView", "ImageReader width must be greater than 0, but given width=" + i3 + ", set width=1");
            i3 = 1;
        }
        if (i4 <= 0) {
            Locale locale2 = Locale.US;
            Log.w("FlutterImageView", "ImageReader height must be greater than 0, but given height=" + i4 + ", set height=1");
            i4 = 1;
        }
        return Build.VERSION.SDK_INT >= 29 ? ImageReader.newInstance(i3, i4, 1, 3, 768L) : ImageReader.newInstance(i3, i4, 1, 3);
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public final void a(io.flutter.embedding.engine.renderer.j jVar) {
        if (M.j.b(this.f1505j) == 0) {
            Surface surface = this.f1501f.getSurface();
            jVar.f3764c = surface;
            jVar.f3762a.onSurfaceWindowChanged(surface);
        }
        setAlpha(1.0f);
        this.f1504i = jVar;
        this.f1506k = true;
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public final void c() {
        if (this.f1506k) {
            setAlpha(0.0f);
            e();
            this.f1503h = null;
            Image image = this.f1502g;
            if (image != null) {
                image.close();
                this.f1502g = null;
            }
            invalidate();
            this.f1506k = false;
        }
    }

    public final boolean e() {
        if (!this.f1506k) {
            return false;
        }
        Image imageAcquireLatestImage = this.f1501f.acquireLatestImage();
        if (imageAcquireLatestImage != null) {
            Image image = this.f1502g;
            if (image != null) {
                image.close();
                this.f1502g = null;
            }
            this.f1502g = imageAcquireLatestImage;
            invalidate();
        }
        return imageAcquireLatestImage != null;
    }

    public final void g(int i3, int i4) {
        if (this.f1504i == null) {
            return;
        }
        if (i3 == this.f1501f.getWidth() && i4 == this.f1501f.getHeight()) {
            return;
        }
        Image image = this.f1502g;
        if (image != null) {
            image.close();
            this.f1502g = null;
        }
        this.f1501f.close();
        this.f1501f = f(i3, i4);
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public io.flutter.embedding.engine.renderer.j getAttachedRenderer() {
        return this.f1504i;
    }

    public ImageReader getImageReader() {
        return this.f1501f;
    }

    public Surface getSurface() {
        return this.f1501f.getSurface();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Image image = this.f1502g;
        if (image != null) {
            if (Build.VERSION.SDK_INT >= 29) {
                HardwareBuffer hardwareBuffer = image.getHardwareBuffer();
                this.f1503h = Bitmap.wrapHardwareBuffer(hardwareBuffer, ColorSpace.get(ColorSpace.Named.SRGB));
                hardwareBuffer.close();
            } else {
                Image.Plane[] planes = image.getPlanes();
                if (planes.length == 1) {
                    Image.Plane plane = planes[0];
                    int rowStride = plane.getRowStride() / plane.getPixelStride();
                    int height = this.f1502g.getHeight();
                    Bitmap bitmap = this.f1503h;
                    if (bitmap == null || bitmap.getWidth() != rowStride || this.f1503h.getHeight() != height) {
                        this.f1503h = Bitmap.createBitmap(rowStride, height, Bitmap.Config.ARGB_8888);
                    }
                    ByteBuffer buffer = plane.getBuffer();
                    buffer.rewind();
                    this.f1503h.copyPixelsFromBuffer(buffer);
                }
            }
        }
        Bitmap bitmap2 = this.f1503h;
        if (bitmap2 != null) {
            canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i3, int i4, int i5, int i6) {
        if (!(i3 == this.f1501f.getWidth() && i4 == this.f1501f.getHeight()) && this.f1505j == 1 && this.f1506k) {
            g(i3, i4);
            io.flutter.embedding.engine.renderer.j jVar = this.f1504i;
            Surface surface = this.f1501f.getSurface();
            jVar.f3764c = surface;
            jVar.f3762a.onSurfaceWindowChanged(surface);
        }
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public final void b() {
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public final void d() {
    }
}
