package p066R1;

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
import io.flutter.embedding.engine.renderer.C1461j;
import io.flutter.embedding.engine.renderer.InterfaceC1463l;
import java.nio.ByteBuffer;
import java.util.Locale;
import p045M.AbstractC0509j;

/* JADX INFO: renamed from: R1.h */
/* JADX INFO: loaded from: classes.dex */
public class C0661h extends View implements InterfaceC1463l {

    /* JADX INFO: renamed from: f */
    public ImageReader f1566f;

    /* JADX INFO: renamed from: g */
    public Image f1567g;

    /* JADX INFO: renamed from: h */
    public Bitmap f1568h;

    /* JADX INFO: renamed from: i */
    public C1461j f1569i;

    /* JADX INFO: renamed from: j */
    public final int f1570j;

    /* JADX INFO: renamed from: k */
    public boolean f1571k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0661h(Context context, int i3, int i4, int i5) {
        super(context, null);
        ImageReader imageReaderM1237f = m1237f(i3, i4);
        this.f1571k = false;
        this.f1566f = imageReaderM1237f;
        this.f1570j = i5;
        setAlpha(0.0f);
    }

    /* JADX INFO: renamed from: f */
    public static ImageReader m1237f(int i3, int i4) {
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

    @Override // io.flutter.embedding.engine.renderer.InterfaceC1463l
    /* JADX INFO: renamed from: a */
    public final void mo1238a(C1461j c1461j) {
        if (AbstractC0509j.m989b(this.f1570j) == 0) {
            Surface surface = this.f1566f.getSurface();
            c1461j.f3936c = surface;
            c1461j.f3934a.onSurfaceWindowChanged(surface);
        }
        setAlpha(1.0f);
        this.f1569i = c1461j;
        this.f1571k = true;
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC1463l
    /* JADX INFO: renamed from: c */
    public final void mo1240c() {
        if (this.f1571k) {
            setAlpha(0.0f);
            m1242e();
            this.f1568h = null;
            Image image = this.f1567g;
            if (image != null) {
                image.close();
                this.f1567g = null;
            }
            invalidate();
            this.f1571k = false;
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m1242e() {
        if (!this.f1571k) {
            return false;
        }
        Image imageAcquireLatestImage = this.f1566f.acquireLatestImage();
        if (imageAcquireLatestImage != null) {
            Image image = this.f1567g;
            if (image != null) {
                image.close();
                this.f1567g = null;
            }
            this.f1567g = imageAcquireLatestImage;
            invalidate();
        }
        return imageAcquireLatestImage != null;
    }

    /* JADX INFO: renamed from: g */
    public final void m1243g(int i3, int i4) {
        if (this.f1569i == null) {
            return;
        }
        if (i3 == this.f1566f.getWidth() && i4 == this.f1566f.getHeight()) {
            return;
        }
        Image image = this.f1567g;
        if (image != null) {
            image.close();
            this.f1567g = null;
        }
        this.f1566f.close();
        this.f1566f = m1237f(i3, i4);
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC1463l
    public C1461j getAttachedRenderer() {
        return this.f1569i;
    }

    public ImageReader getImageReader() {
        return this.f1566f;
    }

    public Surface getSurface() {
        return this.f1566f.getSurface();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Image image = this.f1567g;
        if (image != null) {
            if (Build.VERSION.SDK_INT >= 29) {
                HardwareBuffer hardwareBuffer = image.getHardwareBuffer();
                this.f1568h = Bitmap.wrapHardwareBuffer(hardwareBuffer, ColorSpace.get(ColorSpace.Named.SRGB));
                hardwareBuffer.close();
            } else {
                Image.Plane[] planes = image.getPlanes();
                if (planes.length == 1) {
                    Image.Plane plane = planes[0];
                    int rowStride = plane.getRowStride() / plane.getPixelStride();
                    int height = this.f1567g.getHeight();
                    Bitmap bitmap = this.f1568h;
                    if (bitmap == null || bitmap.getWidth() != rowStride || this.f1568h.getHeight() != height) {
                        this.f1568h = Bitmap.createBitmap(rowStride, height, Bitmap.Config.ARGB_8888);
                    }
                    ByteBuffer buffer = plane.getBuffer();
                    buffer.rewind();
                    this.f1568h.copyPixelsFromBuffer(buffer);
                }
            }
        }
        Bitmap bitmap2 = this.f1568h;
        if (bitmap2 != null) {
            canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i3, int i4, int i5, int i6) {
        if (!(i3 == this.f1566f.getWidth() && i4 == this.f1566f.getHeight()) && this.f1570j == 1 && this.f1571k) {
            m1243g(i3, i4);
            C1461j c1461j = this.f1569i;
            Surface surface = this.f1566f.getSurface();
            c1461j.f3936c = surface;
            c1461j.f3934a.onSurfaceWindowChanged(surface);
        }
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC1463l
    /* JADX INFO: renamed from: b */
    public final void mo1239b() {
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC1463l
    /* JADX INFO: renamed from: d */
    public final void mo1241d() {
    }
}
