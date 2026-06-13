package io.flutter.embedding.engine.renderer;

import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.InterfaceC1519n;
import io.flutter.view.TextureRegistry$ImageTextureEntry;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import p066R1.C0658e;

/* JADX INFO: renamed from: io.flutter.embedding.engine.renderer.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1461j {

    /* JADX INFO: renamed from: a */
    public final FlutterJNI f3934a;

    /* JADX INFO: renamed from: c */
    public Surface f3936c;

    /* JADX INFO: renamed from: h */
    public final C0658e f3941h;

    /* JADX INFO: renamed from: b */
    public final AtomicLong f3935b = new AtomicLong(0);

    /* JADX INFO: renamed from: d */
    public boolean f3937d = false;

    /* JADX INFO: renamed from: e */
    public final Handler f3938e = new Handler();

    /* JADX INFO: renamed from: f */
    public final HashSet f3939f = new HashSet();

    /* JADX INFO: renamed from: g */
    public final ArrayList f3940g = new ArrayList();

    public C1461j(FlutterJNI flutterJNI) {
        C0658e c0658e = new C0658e(3, this);
        this.f3941h = c0658e;
        this.f3934a = flutterJNI;
        flutterJNI.addIsDisplayingFlutterUiListener(c0658e);
    }

    /* JADX INFO: renamed from: a */
    public final void m3084a(InterfaceC1462k interfaceC1462k) {
        this.f3934a.addIsDisplayingFlutterUiListener(interfaceC1462k);
        if (this.f3937d) {
            interfaceC1462k.mo1215b();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3085b(InterfaceC1519n interfaceC1519n) {
        HashSet hashSet = this.f3939f;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((InterfaceC1519n) ((WeakReference) it.next()).get()) == null) {
                it.remove();
            }
        }
        hashSet.add(new WeakReference(interfaceC1519n));
    }

    /* JADX INFO: renamed from: c */
    public final TextureRegistry$ImageTextureEntry m3086c() {
        FlutterRenderer$ImageTextureRegistryEntry flutterRenderer$ImageTextureRegistryEntry = new FlutterRenderer$ImageTextureRegistryEntry(this, this.f3935b.getAndIncrement());
        flutterRenderer$ImageTextureRegistryEntry.mo3082id();
        this.f3934a.registerImageTexture(flutterRenderer$ImageTextureRegistryEntry.mo3082id(), flutterRenderer$ImageTextureRegistryEntry, false);
        return flutterRenderer$ImageTextureRegistryEntry;
    }

    /* JADX INFO: renamed from: d */
    public final TextureRegistry$SurfaceProducer m3087d(int i3) {
        if (Build.VERSION.SDK_INT < 29) {
            C1458g c1458gM3088e = m3088e();
            return new C1464m(c1458gM3088e.f3909a, this.f3938e, this.f3934a, c1458gM3088e);
        }
        long andIncrement = this.f3935b.getAndIncrement();
        FlutterRenderer$ImageReaderSurfaceProducer flutterRenderer$ImageReaderSurfaceProducer = new FlutterRenderer$ImageReaderSurfaceProducer(this, andIncrement);
        boolean z3 = i3 == 2;
        this.f3934a.registerImageTexture(andIncrement, flutterRenderer$ImageReaderSurfaceProducer, z3);
        if (z3) {
            m3085b(flutterRenderer$ImageReaderSurfaceProducer);
        }
        this.f3940g.add(flutterRenderer$ImageReaderSurfaceProducer);
        return flutterRenderer$ImageReaderSurfaceProducer;
    }

    /* JADX INFO: renamed from: e */
    public final C1458g m3088e() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        long andIncrement = this.f3935b.getAndIncrement();
        surfaceTexture.detachFromGLContext();
        C1458g c1458g = new C1458g(this, andIncrement, surfaceTexture);
        this.f3934a.registerTexture(c1458g.f3909a, c1458g.f3910b);
        m3085b(c1458g);
        return c1458g;
    }

    /* JADX INFO: renamed from: f */
    public final void m3089f(int i3) {
        Iterator it = this.f3939f.iterator();
        while (it.hasNext()) {
            InterfaceC1519n interfaceC1519n = (InterfaceC1519n) ((WeakReference) it.next()).get();
            if (interfaceC1519n != null) {
                interfaceC1519n.onTrimMemory(i3);
            } else {
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m3090g(InterfaceC1462k interfaceC1462k) {
        this.f3934a.removeIsDisplayingFlutterUiListener(interfaceC1462k);
    }

    /* JADX INFO: renamed from: h */
    public final void m3091h(InterfaceC1519n interfaceC1519n) {
        HashSet<WeakReference> hashSet = this.f3939f;
        for (WeakReference weakReference : hashSet) {
            if (weakReference.get() == interfaceC1519n) {
                hashSet.remove(weakReference);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m3092i() {
        Iterator it = this.f3940g.iterator();
        while (it.hasNext()) {
            ((FlutterRenderer$ImageReaderSurfaceProducer) it.next()).getClass();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m3093j() {
        if (this.f3936c != null) {
            this.f3934a.onSurfaceDestroyed();
            if (this.f3937d) {
                this.f3941h.mo1214a();
            }
            this.f3937d = false;
            this.f3936c = null;
        }
    }
}
