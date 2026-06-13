package p071T;

import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import io.flutter.plugin.platform.C1480b;
import io.flutter.plugin.platform.InterfaceC1486h;
import io.flutter.view.TextureRegistry$ImageTextureEntry;
import java.util.ArrayList;
import java.util.Collections;
import p008C.AbstractC0079c;

/* JADX INFO: renamed from: T.z */
/* JADX INFO: loaded from: classes.dex */
public final class C0760z implements InterfaceC1486h {

    /* JADX INFO: renamed from: f */
    public int f1880f;

    /* JADX INFO: renamed from: g */
    public int f1881g;

    /* JADX INFO: renamed from: h */
    public Object f1882h;

    /* JADX INFO: renamed from: i */
    public Object f1883i;

    /* JADX INFO: renamed from: j */
    public Object f1884j;

    /* JADX INFO: renamed from: k */
    public final Object f1885k;

    public C0760z(TextureRegistry$ImageTextureEntry textureRegistry$ImageTextureEntry) {
        this.f1880f = 0;
        this.f1881g = 0;
        this.f1884j = new Handler();
        this.f1885k = new C1480b(this);
        if (Build.VERSION.SDK_INT < 29) {
            throw new UnsupportedOperationException("ImageReaderPlatformViewRenderTarget requires API version 29+");
        }
        this.f1882h = textureRegistry$ImageTextureEntry;
    }

    /* JADX INFO: renamed from: a */
    public void m1397a(int i3) {
        RecyclerView recyclerView = (RecyclerView) this.f1885k;
        if (i3 < 0 || i3 >= recyclerView.f2779c0.m1344a()) {
            throw new IndexOutOfBoundsException("Invalid item position " + i3 + "(" + i3 + "). Item count:" + recyclerView.f2779c0.m1344a() + recyclerView.m2158h());
        }
        C0722C c0722c = recyclerView.f2779c0;
        boolean z3 = c0722c.f1763c;
        ArrayList arrayList = (ArrayList) this.f1882h;
        if (arrayList.size() > 0) {
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
        ArrayList arrayList2 = (ArrayList) recyclerView.f2788i.f126i;
        if (arrayList2.size() > 0) {
            RecyclerView.m2151j((View) arrayList2.get(0));
            throw null;
        }
        ArrayList arrayList3 = (ArrayList) this.f1883i;
        if (arrayList3.size() > 0) {
            arrayList3.get(0).getClass();
            throw new ClassCastException();
        }
        int iM440q = recyclerView.f2786h.m440q(i3, 0);
        if (iM440q >= 0) {
            throw null;
        }
        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i3 + "(offset:" + iM440q + ").state:" + c0722c.m1344a() + recyclerView.m2158h());
    }

    @Override // io.flutter.plugin.platform.InterfaceC1486h
    /* JADX INFO: renamed from: b */
    public long mo1398b() {
        return ((TextureRegistry$ImageTextureEntry) this.f1882h).mo3082id();
    }

    /* JADX INFO: renamed from: c */
    public void m1399c() {
        AbstractC0754t abstractC0754t = ((RecyclerView) this.f1885k).f2797n;
        this.f1881g = this.f1880f;
        ArrayList arrayList = (ArrayList) this.f1883i;
        int size = arrayList.size() - 1;
        if (size < 0 || arrayList.size() <= this.f1881g) {
            return;
        }
        if (arrayList.get(size) != null) {
            throw new ClassCastException();
        }
        int[] iArr = RecyclerView.f2750m0;
        throw null;
    }

    @Override // io.flutter.plugin.platform.InterfaceC1486h
    /* JADX INFO: renamed from: e */
    public void mo1400e(int i3, int i4) {
        ImageReader imageReaderNewInstance;
        ImageReader imageReader = (ImageReader) this.f1883i;
        if (imageReader != null && this.f1880f == i3 && this.f1881g == i4) {
            return;
        }
        if (imageReader != null) {
            ((TextureRegistry$ImageTextureEntry) this.f1882h).pushImage(null);
            ((ImageReader) this.f1883i).close();
            this.f1883i = null;
        }
        this.f1880f = i3;
        this.f1881g = i4;
        int i5 = Build.VERSION.SDK_INT;
        Handler handler = (Handler) this.f1884j;
        C1480b c1480b = (C1480b) this.f1885k;
        if (i5 >= 33) {
            AbstractC0079c.m305h();
            ImageReader.Builder builderM300c = AbstractC0079c.m300c(this.f1880f, this.f1881g);
            builderM300c.setMaxImages(4);
            builderM300c.setImageFormat(34);
            builderM300c.setUsage(256L);
            imageReaderNewInstance = builderM300c.build();
            imageReaderNewInstance.setOnImageAvailableListener(c1480b, handler);
        } else {
            if (i5 < 29) {
                throw new UnsupportedOperationException("ImageReaderPlatformViewRenderTarget requires API version 29+");
            }
            imageReaderNewInstance = ImageReader.newInstance(i3, i4, 34, 4, 256L);
            imageReaderNewInstance.setOnImageAvailableListener(c1480b, handler);
        }
        this.f1883i = imageReaderNewInstance;
    }

    @Override // io.flutter.plugin.platform.InterfaceC1486h
    public int getHeight() {
        return this.f1881g;
    }

    @Override // io.flutter.plugin.platform.InterfaceC1486h
    public Surface getSurface() {
        return ((ImageReader) this.f1883i).getSurface();
    }

    @Override // io.flutter.plugin.platform.InterfaceC1486h
    public int getWidth() {
        return this.f1880f;
    }

    @Override // io.flutter.plugin.platform.InterfaceC1486h
    public void release() {
        if (((ImageReader) this.f1883i) != null) {
            ((TextureRegistry$ImageTextureEntry) this.f1882h).pushImage(null);
            ((ImageReader) this.f1883i).close();
            this.f1883i = null;
        }
        this.f1882h = null;
    }

    public C0760z(RecyclerView recyclerView) {
        this.f1885k = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f1882h = arrayList;
        this.f1883i = new ArrayList();
        Collections.unmodifiableList(arrayList);
        this.f1880f = 2;
        this.f1881g = 2;
    }
}
