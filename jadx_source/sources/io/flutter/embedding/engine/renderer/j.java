package io.flutter.embedding.engine.renderer;

import R1.C0100e;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.TextureRegistry$ImageTextureEntry;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import io.flutter.view.n;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FlutterJNI f3762a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Surface f3764c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0100e f3768h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicLong f3763b = new AtomicLong(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3765d = false;
    public final Handler e = new Handler();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet f3766f = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f3767g = new ArrayList();

    public j(FlutterJNI flutterJNI) {
        C0100e c0100e = new C0100e(3, this);
        this.f3768h = c0100e;
        this.f3762a = flutterJNI;
        flutterJNI.addIsDisplayingFlutterUiListener(c0100e);
    }

    public final void a(k kVar) {
        this.f3762a.addIsDisplayingFlutterUiListener(kVar);
        if (this.f3765d) {
            kVar.b();
        }
    }

    public final void b(n nVar) {
        HashSet hashSet = this.f3766f;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((n) ((WeakReference) it.next()).get()) == null) {
                it.remove();
            }
        }
        hashSet.add(new WeakReference(nVar));
    }

    public final TextureRegistry$ImageTextureEntry c() {
        FlutterRenderer$ImageTextureRegistryEntry flutterRenderer$ImageTextureRegistryEntry = new FlutterRenderer$ImageTextureRegistryEntry(this, this.f3763b.getAndIncrement());
        flutterRenderer$ImageTextureRegistryEntry.id();
        this.f3762a.registerImageTexture(flutterRenderer$ImageTextureRegistryEntry.id(), flutterRenderer$ImageTextureRegistryEntry, false);
        return flutterRenderer$ImageTextureRegistryEntry;
    }

    public final TextureRegistry$SurfaceProducer d(int i3) {
        if (Build.VERSION.SDK_INT < 29) {
            g gVarE = e();
            return new m(gVarE.f3739a, this.e, this.f3762a, gVarE);
        }
        long andIncrement = this.f3763b.getAndIncrement();
        FlutterRenderer$ImageReaderSurfaceProducer flutterRenderer$ImageReaderSurfaceProducer = new FlutterRenderer$ImageReaderSurfaceProducer(this, andIncrement);
        boolean z3 = i3 == 2;
        this.f3762a.registerImageTexture(andIncrement, flutterRenderer$ImageReaderSurfaceProducer, z3);
        if (z3) {
            b(flutterRenderer$ImageReaderSurfaceProducer);
        }
        this.f3767g.add(flutterRenderer$ImageReaderSurfaceProducer);
        return flutterRenderer$ImageReaderSurfaceProducer;
    }

    public final g e() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        long andIncrement = this.f3763b.getAndIncrement();
        surfaceTexture.detachFromGLContext();
        g gVar = new g(this, andIncrement, surfaceTexture);
        this.f3762a.registerTexture(gVar.f3739a, gVar.f3740b);
        b(gVar);
        return gVar;
    }

    public final void f(int i3) {
        Iterator it = this.f3766f.iterator();
        while (it.hasNext()) {
            n nVar = (n) ((WeakReference) it.next()).get();
            if (nVar != null) {
                nVar.onTrimMemory(i3);
            } else {
                it.remove();
            }
        }
    }

    public final void g(k kVar) {
        this.f3762a.removeIsDisplayingFlutterUiListener(kVar);
    }

    public final void h(n nVar) {
        HashSet<WeakReference> hashSet = this.f3766f;
        for (WeakReference weakReference : hashSet) {
            if (weakReference.get() == nVar) {
                hashSet.remove(weakReference);
                return;
            }
        }
    }

    public final void i() {
        Iterator it = this.f3767g.iterator();
        while (it.hasNext()) {
            ((FlutterRenderer$ImageReaderSurfaceProducer) it.next()).getClass();
        }
    }

    public final void j() {
        if (this.f3764c != null) {
            this.f3762a.onSurfaceDestroyed();
            if (this.f3765d) {
                this.f3768h.a();
            }
            this.f3765d = false;
            this.f3764c = null;
        }
    }
}
