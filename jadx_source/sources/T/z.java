package T;

import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import io.flutter.plugin.platform.C0398b;
import io.flutter.view.TextureRegistry$ImageTextureEntry;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class z implements io.flutter.plugin.platform.h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1794f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1795g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f1796h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f1797i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f1798j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f1799k;

    public z(TextureRegistry$ImageTextureEntry textureRegistry$ImageTextureEntry) {
        this.f1794f = 0;
        this.f1795g = 0;
        this.f1798j = new Handler();
        this.f1799k = new C0398b(this);
        if (Build.VERSION.SDK_INT < 29) {
            throw new UnsupportedOperationException("ImageReaderPlatformViewRenderTarget requires API version 29+");
        }
        this.f1796h = textureRegistry$ImageTextureEntry;
    }

    public void a(int i3) {
        RecyclerView recyclerView = (RecyclerView) this.f1799k;
        if (i3 < 0 || i3 >= recyclerView.f2651c0.a()) {
            throw new IndexOutOfBoundsException("Invalid item position " + i3 + "(" + i3 + "). Item count:" + recyclerView.f2651c0.a() + recyclerView.h());
        }
        C c3 = recyclerView.f2651c0;
        boolean z3 = c3.f1687c;
        ArrayList arrayList = (ArrayList) this.f1796h;
        if (arrayList.size() > 0) {
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
        ArrayList arrayList2 = (ArrayList) recyclerView.f2659i.f117i;
        if (arrayList2.size() > 0) {
            RecyclerView.j((View) arrayList2.get(0));
            throw null;
        }
        ArrayList arrayList3 = (ArrayList) this.f1797i;
        if (arrayList3.size() > 0) {
            arrayList3.get(0).getClass();
            throw new ClassCastException();
        }
        int iQ = recyclerView.f2657h.q(i3, 0);
        if (iQ >= 0) {
            throw null;
        }
        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i3 + "(offset:" + iQ + ").state:" + c3.a() + recyclerView.h());
    }

    @Override // io.flutter.plugin.platform.h
    public long b() {
        return ((TextureRegistry$ImageTextureEntry) this.f1796h).id();
    }

    public void c() {
        t tVar = ((RecyclerView) this.f1799k).f2667n;
        this.f1795g = this.f1794f;
        ArrayList arrayList = (ArrayList) this.f1797i;
        int size = arrayList.size() - 1;
        if (size < 0 || arrayList.size() <= this.f1795g) {
            return;
        }
        if (arrayList.get(size) != null) {
            throw new ClassCastException();
        }
        int[] iArr = RecyclerView.f2623m0;
        throw null;
    }

    @Override // io.flutter.plugin.platform.h
    public void e(int i3, int i4) {
        ImageReader imageReaderNewInstance;
        ImageReader imageReader = (ImageReader) this.f1797i;
        if (imageReader != null && this.f1794f == i3 && this.f1795g == i4) {
            return;
        }
        if (imageReader != null) {
            ((TextureRegistry$ImageTextureEntry) this.f1796h).pushImage(null);
            ((ImageReader) this.f1797i).close();
            this.f1797i = null;
        }
        this.f1794f = i3;
        this.f1795g = i4;
        int i5 = Build.VERSION.SDK_INT;
        Handler handler = (Handler) this.f1798j;
        C0398b c0398b = (C0398b) this.f1799k;
        if (i5 >= 33) {
            C.c.h();
            ImageReader.Builder builderC = C.c.c(this.f1794f, this.f1795g);
            builderC.setMaxImages(4);
            builderC.setImageFormat(34);
            builderC.setUsage(256L);
            imageReaderNewInstance = builderC.build();
            imageReaderNewInstance.setOnImageAvailableListener(c0398b, handler);
        } else {
            if (i5 < 29) {
                throw new UnsupportedOperationException("ImageReaderPlatformViewRenderTarget requires API version 29+");
            }
            imageReaderNewInstance = ImageReader.newInstance(i3, i4, 34, 4, 256L);
            imageReaderNewInstance.setOnImageAvailableListener(c0398b, handler);
        }
        this.f1797i = imageReaderNewInstance;
    }

    @Override // io.flutter.plugin.platform.h
    public int getHeight() {
        return this.f1795g;
    }

    @Override // io.flutter.plugin.platform.h
    public Surface getSurface() {
        return ((ImageReader) this.f1797i).getSurface();
    }

    @Override // io.flutter.plugin.platform.h
    public int getWidth() {
        return this.f1794f;
    }

    @Override // io.flutter.plugin.platform.h
    public void release() {
        if (((ImageReader) this.f1797i) != null) {
            ((TextureRegistry$ImageTextureEntry) this.f1796h).pushImage(null);
            ((ImageReader) this.f1797i).close();
            this.f1797i = null;
        }
        this.f1796h = null;
    }

    public z(RecyclerView recyclerView) {
        this.f1799k = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f1796h = arrayList;
        this.f1797i = new ArrayList();
        Collections.unmodifiableList(arrayList);
        this.f1794f = 2;
        this.f1795g = 2;
    }
}
