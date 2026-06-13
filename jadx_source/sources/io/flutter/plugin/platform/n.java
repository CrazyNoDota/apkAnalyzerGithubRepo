package io.flutter.plugin.platform;

import I1.C0042q;
import R1.AbstractActivityC0099d;
import a2.C0127f;
import a2.C0128g;
import a2.C0129h;
import a2.EnumC0124c;
import a2.EnumC0126e;
import a2.InterfaceC0130i;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.res.AssetFileDescriptor;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.net.Uri;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import m2.C0560F;

/* JADX INFO: loaded from: classes.dex */
public final class n implements InterfaceC0130i, h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f3872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f3873g;

    public /* synthetic */ n(int i3, Object obj) {
        this.f3872f = i3;
        this.f3873g = obj;
    }

    @Override // a2.InterfaceC0130i
    public void a(int i3) {
        View view;
        switch (this.f3872f) {
            case 0:
                q qVar = (q) this.f3873g;
                if (qVar.k(i3)) {
                    view = ((C) qVar.f3902o.get(Integer.valueOf(i3))).a();
                } else {
                    g gVar = (g) qVar.f3904q.get(i3);
                    if (gVar == null) {
                        Log.e("PlatformViewsController", "Clearing focus on an unknown view with id: " + i3);
                    } else {
                        view = gVar.getView();
                    }
                }
                if (view != null) {
                    view.clearFocus();
                } else {
                    Log.e("PlatformViewsController", "Clearing focus on a null view with id: " + i3);
                }
                break;
            default:
                g gVar2 = (g) ((p) this.f3873g).f3882n.get(i3);
                if (gVar2 != null) {
                    View view2 = gVar2.getView();
                    if (view2 != null) {
                        view2.clearFocus();
                    } else {
                        Log.e("PlatformViewsController2", "Clearing focus on a null view with id: " + i3);
                    }
                } else {
                    Log.e("PlatformViewsController2", "Clearing focus on an unknown view with id: " + i3);
                }
                break;
        }
    }

    @Override // io.flutter.plugin.platform.h
    public long b() {
        return ((TextureRegistry$SurfaceProducer) this.f3873g).id();
    }

    /* JADX WARN: Type inference failed for: r13v3, types: [io.flutter.plugin.platform.l] */
    @Override // a2.InterfaceC0130i
    public long c(final C0127f c0127f) {
        i iVar;
        long j3;
        final int i3 = 0;
        int i4 = 20;
        final int i5 = 1;
        final q qVar = (q) this.f3873g;
        q.a(qVar, c0127f);
        SparseArray sparseArray = qVar.f3907t;
        int i6 = c0127f.f2068a;
        if (sparseArray.get(i6) != null) {
            throw new IllegalStateException(A2.h.j("Trying to create an already created platform view, view id: ", i6));
        }
        if (qVar.f3898k == null) {
            throw new IllegalStateException(A2.h.j("Texture registry is null. This means that platform views controller was detached, view id: ", i6));
        }
        if (qVar.f3896i == null) {
            throw new IllegalStateException(A2.h.j("Flutter view is null. This means the platform views controller doesn't have an attached view, view id: ", i6));
        }
        g gVarC = qVar.c(c0127f, true);
        View view = gVarC.getView();
        if (view.getParent() != null) {
            throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
        }
        boolean zS = T2.a.S(view, new C0560F(i4, q.f3890C));
        double d3 = c0127f.f2071d;
        double d4 = c0127f.f2070c;
        if (zS) {
            if (c0127f.f2074h == 2) {
                q.f(19);
                if (qVar.f3897j.IsSurfaceControlEnabled()) {
                    throw new IllegalStateException("Trying to create a Hybrid Composition view with HC++ enabled.");
                }
                return -2L;
            }
            if (!qVar.f3891A) {
                q.f(20);
                h hVarJ = q.j(qVar.f3898k);
                int iO = qVar.o(d4);
                int iO2 = qVar.o(d3);
                Activity activity = qVar.f3895h;
                ?? r13 = new View.OnFocusChangeListener() { // from class: io.flutter.plugin.platform.l
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view2, boolean z3) {
                        switch (i5) {
                            case 0:
                                C0127f c0127f2 = c0127f;
                                q qVar2 = qVar;
                                int i7 = c0127f2.f2068a;
                                if (!z3) {
                                    io.flutter.plugin.editing.j jVar = qVar2.f3899l;
                                    if (jVar != null) {
                                        jVar.b(i7);
                                    }
                                    break;
                                } else {
                                    C0.d dVar = (C0.d) qVar2.f3900m.f5612g;
                                    if (dVar != null) {
                                        dVar.G("viewFocused", Integer.valueOf(i7), null);
                                        break;
                                    }
                                }
                                break;
                            default:
                                q qVar3 = qVar;
                                if (!z3) {
                                    qVar3.getClass();
                                    break;
                                } else {
                                    z1.g gVar = qVar3.f3900m;
                                    C0127f c0127f3 = c0127f;
                                    C0.d dVar2 = (C0.d) gVar.f5612g;
                                    if (dVar2 != null) {
                                        dVar2.G("viewFocused", Integer.valueOf(c0127f3.f2068a), null);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                };
                y yVar = C.f3834i;
                C c3 = null;
                if (iO != 0 && iO2 != 0) {
                    DisplayManager displayManager = (DisplayManager) activity.getSystemService("display");
                    DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
                    hVarJ.e(iO, iO2);
                    StringBuilder sb = new StringBuilder("flutter-vd#");
                    int i7 = c0127f.f2068a;
                    sb.append(i7);
                    VirtualDisplay virtualDisplayCreateVirtualDisplay = displayManager.createVirtualDisplay(sb.toString(), iO, iO2, displayMetrics.densityDpi, hVarJ.getSurface(), 0, C.f3834i, null);
                    if (virtualDisplayCreateVirtualDisplay != null) {
                        c3 = new C(activity, qVar.f3901n, virtualDisplayCreateVirtualDisplay, gVarC, hVarJ, r13, i7);
                    }
                }
                if (c3 != null) {
                    qVar.f3902o.put(Integer.valueOf(i6), c3);
                    View view2 = gVarC.getView();
                    qVar.f3903p.put(view2.getContext(), view2);
                    return hVarJ.b();
                }
                throw new IllegalStateException("Failed creating virtual display for a " + c0127f.f2069b + " with id: " + i6);
            }
        }
        q.f(23);
        int iO3 = qVar.o(d4);
        int iO4 = qVar.o(d3);
        if (qVar.f3891A) {
            iVar = new i(qVar.f3895h);
            j3 = -1;
        } else {
            h hVarJ2 = q.j(qVar.f3898k);
            i iVar2 = new i(qVar.f3895h);
            iVar2.f3860k = hVarJ2;
            Surface surface = hVarJ2.getSurface();
            if (surface != null) {
                Canvas canvasLockHardwareCanvas = surface.lockHardwareCanvas();
                try {
                    canvasLockHardwareCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
                } finally {
                    surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
                }
            }
            long jB = hVarJ2.b();
            iVar = iVar2;
            j3 = jB;
        }
        iVar.setTouchProcessor(qVar.f3894g);
        h hVar = iVar.f3860k;
        if (hVar != null) {
            hVar.e(iO3, iO4);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iO3, iO4);
        int iO5 = qVar.o(c0127f.e);
        int iO6 = qVar.o(c0127f.f2072f);
        layoutParams.topMargin = iO5;
        layoutParams.leftMargin = iO6;
        iVar.setLayoutParams(layoutParams);
        View view3 = gVarC.getView();
        view3.setLayoutParams(new FrameLayout.LayoutParams(iO3, iO4));
        view3.setImportantForAccessibility(4);
        iVar.addView(view3);
        iVar.setOnDescendantFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.flutter.plugin.platform.l
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view22, boolean z3) {
                switch (i3) {
                    case 0:
                        C0127f c0127f2 = c0127f;
                        q qVar2 = qVar;
                        int i72 = c0127f2.f2068a;
                        if (!z3) {
                            io.flutter.plugin.editing.j jVar = qVar2.f3899l;
                            if (jVar != null) {
                                jVar.b(i72);
                            }
                            break;
                        } else {
                            C0.d dVar = (C0.d) qVar2.f3900m.f5612g;
                            if (dVar != null) {
                                dVar.G("viewFocused", Integer.valueOf(i72), null);
                                break;
                            }
                        }
                        break;
                    default:
                        q qVar3 = qVar;
                        if (!z3) {
                            qVar3.getClass();
                            break;
                        } else {
                            z1.g gVar = qVar3.f3900m;
                            C0127f c0127f3 = c0127f;
                            C0.d dVar2 = (C0.d) gVar.f5612g;
                            if (dVar2 != null) {
                                dVar2.G("viewFocused", Integer.valueOf(c0127f3.f2068a), null);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        qVar.f3896i.addView(iVar);
        sparseArray.append(i6, iVar);
        return j3;
    }

    @Override // a2.InterfaceC0130i
    public void d(boolean z3) {
        ((q) this.f3873g).w = z3;
    }

    @Override // io.flutter.plugin.platform.h
    public void e(int i3, int i4) {
        ((TextureRegistry$SurfaceProducer) this.f3873g).setSize(i3, i4);
    }

    public CharSequence f(EnumC0124c enumC0124c) {
        AbstractActivityC0099d abstractActivityC0099d = ((f) this.f3873g).f3851a;
        ClipboardManager clipboardManager = (ClipboardManager) abstractActivityC0099d.getSystemService("clipboard");
        CharSequence charSequence = null;
        if (!clipboardManager.hasPrimaryClip()) {
            return null;
        }
        try {
            try {
                ClipData primaryClip = clipboardManager.getPrimaryClip();
                if (primaryClip == null) {
                    return null;
                }
                if (enumC0124c != null && enumC0124c != EnumC0124c.f2056f) {
                    return null;
                }
                ClipData.Item itemAt = primaryClip.getItemAt(0);
                CharSequence text = itemAt.getText();
                if (text != null) {
                    return text;
                }
                try {
                    Uri uri = itemAt.getUri();
                    if (uri == null) {
                        Log.w("PlatformPlugin", "Clipboard item contained no textual content nor a URI to retrieve it from.");
                    } else {
                        String scheme = uri.getScheme();
                        if (scheme.equals("content")) {
                            AssetFileDescriptor assetFileDescriptorOpenTypedAssetFileDescriptor = abstractActivityC0099d.getContentResolver().openTypedAssetFileDescriptor(uri, "text/*", null);
                            CharSequence charSequenceCoerceToText = itemAt.coerceToText(abstractActivityC0099d);
                            if (assetFileDescriptorOpenTypedAssetFileDescriptor != null) {
                                try {
                                    assetFileDescriptorOpenTypedAssetFileDescriptor.close();
                                } catch (IOException e) {
                                    charSequence = charSequenceCoerceToText;
                                    e = e;
                                }
                            }
                            charSequence = charSequenceCoerceToText;
                        } else {
                            Log.w("PlatformPlugin", "Clipboard item contains a Uri with scheme '" + scheme + "'that is unhandled.");
                        }
                    }
                    return charSequence;
                } catch (IOException e3) {
                    e = e3;
                    charSequence = text;
                }
            } catch (IOException e4) {
                e = e4;
            }
            Log.w("PlatformPlugin", "Failed to close AssetFileDescriptor while trying to read text from URI.", e);
            return charSequence;
        } catch (FileNotFoundException unused) {
            Log.w("PlatformPlugin", "Clipboard text was unable to be received from content URI.");
            return null;
        } catch (SecurityException e5) {
            Log.w("PlatformPlugin", "Attempted to get clipboard data that requires additional permission(s).\nSee the exception details for which permission(s) are required, and consider adding them to your Android Manifest as described in:\nhttps://developer.android.com/guide/topics/permissions/overview", e5);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v8, types: [io.flutter.plugin.platform.m, java.lang.Runnable] */
    @Override // a2.InterfaceC0130i
    public void g(C0129h c0129h, final C0042q c0042q) {
        h hVar;
        q qVar = (q) this.f3873g;
        int iO = qVar.o(c0129h.f2092b);
        int iO2 = qVar.o(c0129h.f2093c);
        int i3 = c0129h.f2091a;
        if (!qVar.k(i3)) {
            g gVar = (g) qVar.f3904q.get(i3);
            i iVar = (i) qVar.f3907t.get(i3);
            if (gVar == null || iVar == null) {
                Log.e("PlatformViewsController", "Resizing unknown platform view with id: " + i3);
                return;
            }
            if ((iO > iVar.getRenderTargetWidth() || iO2 > iVar.getRenderTargetHeight()) && (hVar = iVar.f3860k) != null) {
                hVar.e(iO, iO2);
            }
            ViewGroup.LayoutParams layoutParams = iVar.getLayoutParams();
            layoutParams.width = iO;
            layoutParams.height = iO2;
            iVar.setLayoutParams(layoutParams);
            View view = gVar.getView();
            if (view != null) {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                layoutParams2.width = iO;
                layoutParams2.height = iO2;
                view.setLayoutParams(layoutParams2);
            }
            int iRound = (int) Math.round(((double) iVar.getRenderTargetWidth()) / ((double) qVar.h()));
            int iRound2 = (int) Math.round(((double) iVar.getRenderTargetHeight()) / ((double) qVar.h()));
            M1.c cVar = (M1.c) c0042q.f627g;
            HashMap map = new HashMap();
            map.put("width", Double.valueOf(iRound));
            map.put("height", Double.valueOf(iRound2));
            cVar.b(map);
            return;
        }
        final float fH = qVar.h();
        final C c3 = (C) qVar.f3902o.get(Integer.valueOf(i3));
        io.flutter.plugin.editing.j jVar = qVar.f3899l;
        if (jVar != null) {
            if (jVar.e.f77b == 3) {
                jVar.f3828p = true;
            }
            SingleViewPresentation singleViewPresentation = c3.f3835a;
            if (singleViewPresentation != null && singleViewPresentation.getView() != null) {
                c3.f3835a.getView().getClass();
            }
        }
        ?? r3 = new Runnable() { // from class: io.flutter.plugin.platform.m
            @Override // java.lang.Runnable
            public final void run() {
                q qVar2 = (q) this.f3868f.f3873g;
                io.flutter.plugin.editing.j jVar2 = qVar2.f3899l;
                C c4 = c3;
                if (jVar2 != null) {
                    if (jVar2.e.f77b == 3) {
                        jVar2.f3828p = false;
                    }
                    SingleViewPresentation singleViewPresentation2 = c4.f3835a;
                    if (singleViewPresentation2 != null && singleViewPresentation2.getView() != null) {
                        c4.f3835a.getView().getClass();
                    }
                }
                double dH = qVar2.f3895h == null ? fH : qVar2.h();
                int iRound3 = (int) Math.round(((double) c4.f3839f.getWidth()) / dH);
                int iRound4 = (int) Math.round(((double) c4.f3839f.getHeight()) / dH);
                M1.c cVar2 = (M1.c) c0042q.f627g;
                HashMap map2 = new HashMap();
                map2.put("width", Double.valueOf(iRound3));
                map2.put("height", Double.valueOf(iRound4));
                cVar2.b(map2);
            }
        };
        int width = c3.f3839f.getWidth();
        h hVar2 = c3.f3839f;
        if (iO == width && iO2 == hVar2.getHeight()) {
            c3.a().postDelayed(r3, 0L);
            return;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            View viewA = c3.a();
            hVar2.e(iO, iO2);
            c3.f3841h.resize(iO, iO2, c3.f3838d);
            c3.f3841h.setSurface(hVar2.getSurface());
            viewA.postDelayed(r3, 0L);
            return;
        }
        boolean zIsFocused = c3.a().isFocused();
        v vVarDetachState = c3.f3835a.detachState();
        c3.f3841h.setSurface(null);
        c3.f3841h.release();
        DisplayManager displayManager = (DisplayManager) c3.f3836b.getSystemService("display");
        hVar2.e(iO, iO2);
        c3.f3841h = displayManager.createVirtualDisplay("flutter-vd#" + c3.e, iO, iO2, c3.f3838d, hVar2.getSurface(), 0, C.f3834i, null);
        View viewA2 = c3.a();
        viewA2.addOnAttachStateChangeListener(new A(viewA2, (m) r3));
        SingleViewPresentation singleViewPresentation2 = new SingleViewPresentation(c3.f3836b, c3.f3841h.getDisplay(), c3.f3837c, vVarDetachState, c3.f3840g, zIsFocused);
        singleViewPresentation2.show();
        c3.f3835a.cancel();
        c3.f3835a = singleViewPresentation2;
    }

    @Override // io.flutter.plugin.platform.h
    public int getHeight() {
        return ((TextureRegistry$SurfaceProducer) this.f3873g).getHeight();
    }

    @Override // io.flutter.plugin.platform.h
    public Surface getSurface() {
        return ((TextureRegistry$SurfaceProducer) this.f3873g).getSurface();
    }

    @Override // io.flutter.plugin.platform.h
    public int getWidth() {
        return ((TextureRegistry$SurfaceProducer) this.f3873g).getWidth();
    }

    @Override // a2.InterfaceC0130i
    public void h(C0127f c0127f) {
        q qVar = (q) this.f3873g;
        qVar.getClass();
        q.f(19);
        q.a(qVar, c0127f);
        if (qVar.f3897j.IsSurfaceControlEnabled()) {
            throw new IllegalStateException("Trying to create a Hybrid Composition view with HC++ enabled.");
        }
        qVar.c(c0127f, false);
        q.f(19);
        if (qVar.f3897j.IsSurfaceControlEnabled()) {
            throw new IllegalStateException("Trying to create a Hybrid Composition view with HC++ enabled.");
        }
    }

    @Override // a2.InterfaceC0130i
    public void i(int i3, double d3, double d4) {
        q qVar = (q) this.f3873g;
        if (qVar.k(i3)) {
            return;
        }
        i iVar = (i) qVar.f3907t.get(i3);
        if (iVar == null) {
            Log.e("PlatformViewsController", "Setting offset for unknown platform view with id: " + i3);
        } else {
            int iO = qVar.o(d3);
            int iO2 = qVar.o(d4);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) iVar.getLayoutParams();
            layoutParams.topMargin = iO;
            layoutParams.leftMargin = iO2;
            iVar.setLayoutParams(layoutParams);
        }
    }

    @Override // a2.InterfaceC0130i
    public void j(int i3, int i4) {
        View view;
        switch (this.f3872f) {
            case 0:
                if (i4 != 0 && i4 != 1) {
                    throw new IllegalStateException("Trying to set unknown direction value: " + i4 + "(view id: " + i3 + ")");
                }
                q qVar = (q) this.f3873g;
                if (qVar.k(i3)) {
                    view = ((C) qVar.f3902o.get(Integer.valueOf(i3))).a();
                } else {
                    g gVar = (g) qVar.f3904q.get(i3);
                    if (gVar == null) {
                        Log.e("PlatformViewsController", "Setting direction to an unknown view with id: " + i3);
                        return;
                    }
                    view = gVar.getView();
                }
                if (view != null) {
                    view.setLayoutDirection(i4);
                    return;
                }
                Log.e("PlatformViewsController", "Setting direction to a null view with id: " + i3);
                return;
            default:
                g gVar2 = (g) ((p) this.f3873g).f3882n.get(i3);
                if (gVar2 == null) {
                    Log.e("PlatformViewsController2", "Setting direction to an unknown view with id: " + i3);
                    return;
                }
                View view2 = gVar2.getView();
                if (view2 != null) {
                    view2.setLayoutDirection(i4);
                    return;
                }
                Log.e("PlatformViewsController2", "Setting direction to a null view with id: " + i3);
                return;
        }
    }

    public void k(ArrayList arrayList) {
        f fVar = (f) this.f3873g;
        fVar.getClass();
        int i3 = arrayList.isEmpty() ? 5894 : 1798;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            int iOrdinal = ((EnumC0126e) arrayList.get(i4)).ordinal();
            if (iOrdinal == 0) {
                i3 &= -5;
            } else if (iOrdinal == 1) {
                i3 &= -515;
            }
        }
        fVar.e = i3;
        fVar.b();
    }

    @Override // a2.InterfaceC0130i
    public void l(int i3) {
        W1.a aVar;
        switch (this.f3872f) {
            case 0:
                q qVar = (q) this.f3873g;
                g gVar = (g) qVar.f3904q.get(i3);
                if (gVar != null) {
                    if (gVar.getView() != null) {
                        View view = gVar.getView();
                        ViewGroup viewGroup = (ViewGroup) view.getParent();
                        if (viewGroup != null) {
                            viewGroup.removeView(view);
                        }
                    }
                    qVar.f3904q.remove(i3);
                    if (!qVar.k(i3)) {
                        SparseArray sparseArray = qVar.f3907t;
                        i iVar = (i) sparseArray.get(i3);
                        if (iVar == null) {
                            SparseArray sparseArray2 = qVar.f3905r;
                            W1.b bVar = (W1.b) sparseArray2.get(i3);
                            if (bVar != null) {
                                bVar.removeAllViews();
                                bVar.a();
                                ViewGroup viewGroup2 = (ViewGroup) bVar.getParent();
                                if (viewGroup2 != null) {
                                    viewGroup2.removeView(bVar);
                                }
                                sparseArray2.remove(i3);
                            }
                        } else {
                            iVar.removeAllViews();
                            h hVar = iVar.f3860k;
                            if (hVar != null) {
                                hVar.release();
                                iVar.f3860k = null;
                            }
                            ViewTreeObserver viewTreeObserver = iVar.getViewTreeObserver();
                            if (viewTreeObserver.isAlive() && (aVar = iVar.f3861l) != null) {
                                iVar.f3861l = null;
                                viewTreeObserver.removeOnGlobalFocusChangeListener(aVar);
                            }
                            ViewGroup viewGroup3 = (ViewGroup) iVar.getParent();
                            if (viewGroup3 != null) {
                                viewGroup3.removeView(iVar);
                            }
                            sparseArray.remove(i3);
                        }
                    } else {
                        HashMap map = qVar.f3902o;
                        C c3 = (C) map.get(Integer.valueOf(i3));
                        View viewA = c3.a();
                        if (viewA != null) {
                            qVar.f3903p.remove(viewA.getContext());
                        }
                        c3.f3835a.cancel();
                        c3.f3835a.detachState();
                        c3.f3841h.release();
                        c3.f3839f.release();
                        map.remove(Integer.valueOf(i3));
                    }
                } else {
                    Log.e("PlatformViewsController", "Disposing unknown platform view with id: " + i3);
                }
                break;
            default:
                p pVar = (p) this.f3873g;
                g gVar2 = (g) pVar.f3882n.get(i3);
                if (gVar2 != null) {
                    if (gVar2.getView() != null) {
                        View view2 = gVar2.getView();
                        ViewGroup viewGroup4 = (ViewGroup) view2.getParent();
                        if (viewGroup4 != null) {
                            viewGroup4.removeView(view2);
                        }
                    }
                    pVar.f3882n.remove(i3);
                    SparseArray sparseArray3 = pVar.f3883o;
                    W1.b bVar2 = (W1.b) sparseArray3.get(i3);
                    if (bVar2 != null) {
                        bVar2.removeAllViews();
                        bVar2.a();
                        ViewGroup viewGroup5 = (ViewGroup) bVar2.getParent();
                        if (viewGroup5 != null) {
                            viewGroup5.removeView(bVar2);
                        }
                        sparseArray3.remove(i3);
                    }
                } else {
                    Log.e("PlatformViewsController2", "Disposing unknown platform view with id: " + i3);
                }
                break;
        }
    }

    public void m(int i3) {
        View decorView = ((f) this.f3873g).f3851a.getWindow().getDecorView();
        int iB = M.j.b(i3);
        if (iB == 0) {
            decorView.performHapticFeedback(0);
            return;
        }
        if (iB == 1) {
            decorView.performHapticFeedback(1);
            return;
        }
        if (iB == 2) {
            decorView.performHapticFeedback(3);
        } else if (iB == 3) {
            decorView.performHapticFeedback(6);
        } else {
            if (iB != 4) {
                return;
            }
            decorView.performHapticFeedback(4);
        }
    }

    @Override // a2.InterfaceC0130i
    public void o(C0128g c0128g) {
        switch (this.f3872f) {
            case 0:
                q qVar = (q) this.f3873g;
                float f2 = qVar.f3895h.getResources().getDisplayMetrics().density;
                int i3 = c0128g.f2076a;
                if (!qVar.k(i3)) {
                    g gVar = (g) qVar.f3904q.get(i3);
                    if (gVar == null) {
                        Log.e("PlatformViewsController", "Sending touch to an unknown view with id: " + i3);
                    } else {
                        View view = gVar.getView();
                        if (view == null) {
                            Log.e("PlatformViewsController", "Sending touch to a null view with id: " + i3);
                        } else {
                            view.dispatchTouchEvent(qVar.m(f2, c0128g, false));
                        }
                    }
                    break;
                } else {
                    C c3 = (C) qVar.f3902o.get(Integer.valueOf(i3));
                    MotionEvent motionEventM = qVar.m(f2, c0128g, true);
                    SingleViewPresentation singleViewPresentation = c3.f3835a;
                    if (singleViewPresentation != null) {
                        singleViewPresentation.dispatchTouchEvent(motionEventM);
                        break;
                    }
                }
                break;
            default:
                p pVar = (p) this.f3873g;
                float f3 = pVar.f3876h.getResources().getDisplayMetrics().density;
                SparseArray sparseArray = pVar.f3882n;
                int i4 = c0128g.f2076a;
                g gVar2 = (g) sparseArray.get(i4);
                if (gVar2 == null) {
                    Log.e("PlatformViewsController2", "Sending touch to an unknown view with id: " + i4);
                } else {
                    View view2 = gVar2.getView();
                    if (view2 == null) {
                        Log.e("PlatformViewsController2", "Sending touch to a null view with id: " + i4);
                    } else {
                        MotionEvent motionEventA = pVar.f3884p.A(new R1.C(c0128g.f2090p));
                        List<List> list = (List) c0128g.f2081g;
                        ArrayList arrayList = new ArrayList();
                        for (List list2 : list) {
                            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
                            pointerCoords.orientation = (float) ((Double) list2.get(0)).doubleValue();
                            pointerCoords.pressure = (float) ((Double) list2.get(1)).doubleValue();
                            pointerCoords.size = (float) ((Double) list2.get(2)).doubleValue();
                            double d3 = f3;
                            pointerCoords.toolMajor = (float) (((Double) list2.get(3)).doubleValue() * d3);
                            pointerCoords.toolMinor = (float) (((Double) list2.get(4)).doubleValue() * d3);
                            pointerCoords.touchMajor = (float) (((Double) list2.get(5)).doubleValue() * d3);
                            pointerCoords.touchMinor = (float) (((Double) list2.get(6)).doubleValue() * d3);
                            pointerCoords.x = (float) (((Double) list2.get(7)).doubleValue() * d3);
                            pointerCoords.y = (float) (((Double) list2.get(8)).doubleValue() * d3);
                            arrayList.add(pointerCoords);
                        }
                        int i5 = c0128g.e;
                        MotionEvent.PointerCoords[] pointerCoordsArr = (MotionEvent.PointerCoords[]) arrayList.toArray(new MotionEvent.PointerCoords[i5]);
                        if (motionEventA == null) {
                            List<List> list3 = (List) c0128g.f2080f;
                            ArrayList arrayList2 = new ArrayList();
                            for (List list4 : list3) {
                                MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
                                pointerProperties.id = ((Integer) list4.get(0)).intValue();
                                pointerProperties.toolType = ((Integer) list4.get(1)).intValue();
                                arrayList2.add(pointerProperties);
                            }
                            motionEventA = MotionEvent.obtain(c0128g.f2077b.longValue(), c0128g.f2078c.longValue(), c0128g.f2079d, c0128g.e, (MotionEvent.PointerProperties[]) arrayList2.toArray(new MotionEvent.PointerProperties[i5]), pointerCoordsArr, c0128g.f2082h, c0128g.f2083i, c0128g.f2084j, c0128g.f2085k, c0128g.f2086l, c0128g.f2087m, c0128g.f2088n, c0128g.f2089o);
                        } else if (pointerCoordsArr.length >= 1) {
                            motionEventA.offsetLocation(pointerCoordsArr[0].x - motionEventA.getX(), pointerCoordsArr[0].y - motionEventA.getY());
                        }
                        view2.dispatchTouchEvent(motionEventA);
                    }
                }
                break;
        }
    }

    @Override // io.flutter.plugin.platform.h
    public void release() {
        ((TextureRegistry$SurfaceProducer) this.f3873g).release();
        this.f3873g = null;
    }

    @Override // io.flutter.plugin.platform.h
    public void scheduleFrame() {
        ((TextureRegistry$SurfaceProducer) this.f3873g).scheduleFrame();
    }

    public n(int i3) {
        this.f3872f = i3;
        switch (i3) {
            case 4:
                break;
            default:
                this.f3873g = new HashMap();
                break;
        }
    }
}
