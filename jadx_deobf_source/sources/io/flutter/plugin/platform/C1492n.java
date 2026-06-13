package io.flutter.plugin.platform;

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
import io.flutter.plugin.editing.C1474j;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p003A2.AbstractC0010h;
import p009C0.C0098d;
import p033I1.C0304q;
import p045M.AbstractC0509j;
import p047M1.C0515c;
import p066R1.AbstractActivityC0657d;
import p066R1.C0650C;
import p074T2.AbstractC0776a;
import p082W1.C0815b;
import p082W1.ViewTreeObserverOnGlobalFocusChangeListenerC0814a;
import p094a2.C0880f;
import p094a2.C0881g;
import p094a2.C0882h;
import p094a2.EnumC0877c;
import p094a2.EnumC0879e;
import p094a2.InterfaceC0883i;
import p138m2.C1832F;
import p183z1.C2186g;

/* JADX INFO: renamed from: io.flutter.plugin.platform.n */
/* JADX INFO: loaded from: classes.dex */
public final class C1492n implements InterfaceC0883i, InterfaceC1486h {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f4051f;

    /* JADX INFO: renamed from: g */
    public Object f4052g;

    public /* synthetic */ C1492n(int i3, Object obj) {
        this.f4051f = i3;
        this.f4052g = obj;
    }

    @Override // p094a2.InterfaceC0883i
    /* JADX INFO: renamed from: a */
    public void mo1707a(int i3) {
        View view;
        switch (this.f4051f) {
            case 0:
                C1495q c1495q = (C1495q) this.f4052g;
                if (c1495q.mo2227k(i3)) {
                    view = ((C1477C) c1495q.f4081o.get(Integer.valueOf(i3))).m3141a();
                } else {
                    InterfaceC1485g interfaceC1485g = (InterfaceC1485g) c1495q.f4083q.get(i3);
                    if (interfaceC1485g == null) {
                        Log.e("PlatformViewsController", "Clearing focus on an unknown view with id: " + i3);
                    } else {
                        view = interfaceC1485g.getView();
                    }
                }
                if (view != null) {
                    view.clearFocus();
                } else {
                    Log.e("PlatformViewsController", "Clearing focus on a null view with id: " + i3);
                }
                break;
            default:
                InterfaceC1485g interfaceC1485g2 = (InterfaceC1485g) ((C1494p) this.f4052g).f4061n.get(i3);
                if (interfaceC1485g2 != null) {
                    View view2 = interfaceC1485g2.getView();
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

    @Override // io.flutter.plugin.platform.InterfaceC1486h
    /* JADX INFO: renamed from: b */
    public long mo1398b() {
        return ((TextureRegistry$SurfaceProducer) this.f4052g).mo3081id();
    }

    /* JADX WARN: Type inference failed for: r13v3, types: [io.flutter.plugin.platform.l] */
    @Override // p094a2.InterfaceC0883i
    /* JADX INFO: renamed from: c */
    public long mo1708c(final C0880f c0880f) {
        C1487i c1487i;
        long j3;
        final int i3 = 0;
        int i4 = 20;
        final int i5 = 1;
        final C1495q c1495q = (C1495q) this.f4052g;
        C1495q.m3169a(c1495q, c0880f);
        SparseArray sparseArray = c1495q.f4086t;
        int i6 = c0880f.f2168a;
        if (sparseArray.get(i6) != null) {
            throw new IllegalStateException(AbstractC0010h.m15j("Trying to create an already created platform view, view id: ", i6));
        }
        if (c1495q.f4077k == null) {
            throw new IllegalStateException(AbstractC0010h.m15j("Texture registry is null. This means that platform views controller was detached, view id: ", i6));
        }
        if (c1495q.f4075i == null) {
            throw new IllegalStateException(AbstractC0010h.m15j("Flutter view is null. This means the platform views controller doesn't have an attached view, view id: ", i6));
        }
        InterfaceC1485g interfaceC1485gM3172c = c1495q.m3172c(c0880f, true);
        View view = interfaceC1485gM3172c.getView();
        if (view.getParent() != null) {
            throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
        }
        boolean zM1423S = AbstractC0776a.m1423S(view, new C1832F(i4, C1495q.f4069C));
        double d3 = c0880f.f2171d;
        double d4 = c0880f.f2170c;
        if (zM1423S) {
            if (c0880f.f2175h == 2) {
                C1495q.m3170f(19);
                if (c1495q.f4076j.IsSurfaceControlEnabled()) {
                    throw new IllegalStateException("Trying to create a Hybrid Composition view with HC++ enabled.");
                }
                return -2L;
            }
            if (!c1495q.f4070A) {
                C1495q.m3170f(20);
                InterfaceC1486h interfaceC1486hM3171j = C1495q.m3171j(c1495q.f4077k);
                int iM3179o = c1495q.m3179o(d4);
                int iM3179o2 = c1495q.m3179o(d3);
                Activity activity = c1495q.f4074h;
                ?? r13 = new View.OnFocusChangeListener() { // from class: io.flutter.plugin.platform.l
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view2, boolean z3) {
                        switch (i5) {
                            case 0:
                                C0880f c0880f2 = c0880f;
                                C1495q c1495q2 = c1495q;
                                int i7 = c0880f2.f2168a;
                                if (!z3) {
                                    C1474j c1474j = c1495q2.f4078l;
                                    if (c1474j != null) {
                                        c1474j.m3136b(i7);
                                    }
                                    break;
                                } else {
                                    C0098d c0098d = (C0098d) c1495q2.f4079m.f5876g;
                                    if (c0098d != null) {
                                        c0098d.m416G("viewFocused", Integer.valueOf(i7), null);
                                        break;
                                    }
                                }
                                break;
                            default:
                                C1495q c1495q3 = c1495q;
                                if (!z3) {
                                    c1495q3.getClass();
                                    break;
                                } else {
                                    C2186g c2186g = c1495q3.f4079m;
                                    C0880f c0880f3 = c0880f;
                                    C0098d c0098d2 = (C0098d) c2186g.f5876g;
                                    if (c0098d2 != null) {
                                        c0098d2.m416G("viewFocused", Integer.valueOf(c0880f3.f2168a), null);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                };
                C1503y c1503y = C1477C.f4011i;
                C1477C c1477c = null;
                if (iM3179o != 0 && iM3179o2 != 0) {
                    DisplayManager displayManager = (DisplayManager) activity.getSystemService("display");
                    DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
                    interfaceC1486hM3171j.mo1400e(iM3179o, iM3179o2);
                    StringBuilder sb = new StringBuilder("flutter-vd#");
                    int i7 = c0880f.f2168a;
                    sb.append(i7);
                    VirtualDisplay virtualDisplayCreateVirtualDisplay = displayManager.createVirtualDisplay(sb.toString(), iM3179o, iM3179o2, displayMetrics.densityDpi, interfaceC1486hM3171j.getSurface(), 0, C1477C.f4011i, null);
                    if (virtualDisplayCreateVirtualDisplay != null) {
                        c1477c = new C1477C(activity, c1495q.f4080n, virtualDisplayCreateVirtualDisplay, interfaceC1485gM3172c, interfaceC1486hM3171j, r13, i7);
                    }
                }
                if (c1477c != null) {
                    c1495q.f4081o.put(Integer.valueOf(i6), c1477c);
                    View view2 = interfaceC1485gM3172c.getView();
                    c1495q.f4082p.put(view2.getContext(), view2);
                    return interfaceC1486hM3171j.mo1398b();
                }
                throw new IllegalStateException("Failed creating virtual display for a " + c0880f.f2169b + " with id: " + i6);
            }
        }
        C1495q.m3170f(23);
        int iM3179o3 = c1495q.m3179o(d4);
        int iM3179o4 = c1495q.m3179o(d3);
        if (c1495q.f4070A) {
            c1487i = new C1487i(c1495q.f4074h);
            j3 = -1;
        } else {
            InterfaceC1486h interfaceC1486hM3171j2 = C1495q.m3171j(c1495q.f4077k);
            C1487i c1487i2 = new C1487i(c1495q.f4074h);
            c1487i2.f4039k = interfaceC1486hM3171j2;
            Surface surface = interfaceC1486hM3171j2.getSurface();
            if (surface != null) {
                Canvas canvasLockHardwareCanvas = surface.lockHardwareCanvas();
                try {
                    canvasLockHardwareCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
                } finally {
                    surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
                }
            }
            long jMo1398b = interfaceC1486hM3171j2.mo1398b();
            c1487i = c1487i2;
            j3 = jMo1398b;
        }
        c1487i.setTouchProcessor(c1495q.f4073g);
        InterfaceC1486h interfaceC1486h = c1487i.f4039k;
        if (interfaceC1486h != null) {
            interfaceC1486h.mo1400e(iM3179o3, iM3179o4);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iM3179o3, iM3179o4);
        int iM3179o5 = c1495q.m3179o(c0880f.f2172e);
        int iM3179o6 = c1495q.m3179o(c0880f.f2173f);
        layoutParams.topMargin = iM3179o5;
        layoutParams.leftMargin = iM3179o6;
        c1487i.setLayoutParams(layoutParams);
        View view3 = interfaceC1485gM3172c.getView();
        view3.setLayoutParams(new FrameLayout.LayoutParams(iM3179o3, iM3179o4));
        view3.setImportantForAccessibility(4);
        c1487i.addView(view3);
        c1487i.setOnDescendantFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.flutter.plugin.platform.l
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view22, boolean z3) {
                switch (i3) {
                    case 0:
                        C0880f c0880f2 = c0880f;
                        C1495q c1495q2 = c1495q;
                        int i72 = c0880f2.f2168a;
                        if (!z3) {
                            C1474j c1474j = c1495q2.f4078l;
                            if (c1474j != null) {
                                c1474j.m3136b(i72);
                            }
                            break;
                        } else {
                            C0098d c0098d = (C0098d) c1495q2.f4079m.f5876g;
                            if (c0098d != null) {
                                c0098d.m416G("viewFocused", Integer.valueOf(i72), null);
                                break;
                            }
                        }
                        break;
                    default:
                        C1495q c1495q3 = c1495q;
                        if (!z3) {
                            c1495q3.getClass();
                            break;
                        } else {
                            C2186g c2186g = c1495q3.f4079m;
                            C0880f c0880f3 = c0880f;
                            C0098d c0098d2 = (C0098d) c2186g.f5876g;
                            if (c0098d2 != null) {
                                c0098d2.m416G("viewFocused", Integer.valueOf(c0880f3.f2168a), null);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        c1495q.f4075i.addView(c1487i);
        sparseArray.append(i6, c1487i);
        return j3;
    }

    @Override // p094a2.InterfaceC0883i
    /* JADX INFO: renamed from: d */
    public void mo1709d(boolean z3) {
        ((C1495q) this.f4052g).f4089w = z3;
    }

    @Override // io.flutter.plugin.platform.InterfaceC1486h
    /* JADX INFO: renamed from: e */
    public void mo1400e(int i3, int i4) {
        ((TextureRegistry$SurfaceProducer) this.f4052g).setSize(i3, i4);
    }

    /* JADX INFO: renamed from: f */
    public CharSequence m3144f(EnumC0877c enumC0877c) {
        AbstractActivityC0657d abstractActivityC0657d = ((C1484f) this.f4052g).f4029a;
        ClipboardManager clipboardManager = (ClipboardManager) abstractActivityC0657d.getSystemService("clipboard");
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
                if (enumC0877c != null && enumC0877c != EnumC0877c.f2155f) {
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
                            AssetFileDescriptor assetFileDescriptorOpenTypedAssetFileDescriptor = abstractActivityC0657d.getContentResolver().openTypedAssetFileDescriptor(uri, "text/*", null);
                            CharSequence charSequenceCoerceToText = itemAt.coerceToText(abstractActivityC0657d);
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
    @Override // p094a2.InterfaceC0883i
    /* JADX INFO: renamed from: g */
    public void mo1710g(C0882h c0882h, final C0304q c0304q) {
        InterfaceC1486h interfaceC1486h;
        C1495q c1495q = (C1495q) this.f4052g;
        int iM3179o = c1495q.m3179o(c0882h.f2194b);
        int iM3179o2 = c1495q.m3179o(c0882h.f2195c);
        int i3 = c0882h.f2193a;
        if (!c1495q.mo2227k(i3)) {
            InterfaceC1485g interfaceC1485g = (InterfaceC1485g) c1495q.f4083q.get(i3);
            C1487i c1487i = (C1487i) c1495q.f4086t.get(i3);
            if (interfaceC1485g == null || c1487i == null) {
                Log.e("PlatformViewsController", "Resizing unknown platform view with id: " + i3);
                return;
            }
            if ((iM3179o > c1487i.getRenderTargetWidth() || iM3179o2 > c1487i.getRenderTargetHeight()) && (interfaceC1486h = c1487i.f4039k) != null) {
                interfaceC1486h.mo1400e(iM3179o, iM3179o2);
            }
            ViewGroup.LayoutParams layoutParams = c1487i.getLayoutParams();
            layoutParams.width = iM3179o;
            layoutParams.height = iM3179o2;
            c1487i.setLayoutParams(layoutParams);
            View view = interfaceC1485g.getView();
            if (view != null) {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                layoutParams2.width = iM3179o;
                layoutParams2.height = iM3179o2;
                view.setLayoutParams(layoutParams2);
            }
            int iRound = (int) Math.round(((double) c1487i.getRenderTargetWidth()) / ((double) c1495q.m3175h()));
            int iRound2 = (int) Math.round(((double) c1487i.getRenderTargetHeight()) / ((double) c1495q.m3175h()));
            C0515c c0515c = (C0515c) c0304q.f665g;
            HashMap map = new HashMap();
            map.put("width", Double.valueOf(iRound));
            map.put("height", Double.valueOf(iRound2));
            c0515c.mo1061b(map);
            return;
        }
        final float fM3175h = c1495q.m3175h();
        final C1477C c1477c = (C1477C) c1495q.f4081o.get(Integer.valueOf(i3));
        C1474j c1474j = c1495q.f4078l;
        if (c1474j != null) {
            if (c1474j.f3994e.f83b == 3) {
                c1474j.f4005p = true;
            }
            SingleViewPresentation singleViewPresentation = c1477c.f4012a;
            if (singleViewPresentation != null && singleViewPresentation.getView() != null) {
                c1477c.f4012a.getView().getClass();
            }
        }
        ?? r3 = new Runnable() { // from class: io.flutter.plugin.platform.m
            @Override // java.lang.Runnable
            public final void run() {
                C1495q c1495q2 = (C1495q) this.f4047f.f4052g;
                C1474j c1474j2 = c1495q2.f4078l;
                C1477C c1477c2 = c1477c;
                if (c1474j2 != null) {
                    if (c1474j2.f3994e.f83b == 3) {
                        c1474j2.f4005p = false;
                    }
                    SingleViewPresentation singleViewPresentation2 = c1477c2.f4012a;
                    if (singleViewPresentation2 != null && singleViewPresentation2.getView() != null) {
                        c1477c2.f4012a.getView().getClass();
                    }
                }
                double dM3175h = c1495q2.f4074h == null ? fM3175h : c1495q2.m3175h();
                int iRound3 = (int) Math.round(((double) c1477c2.f4017f.getWidth()) / dM3175h);
                int iRound4 = (int) Math.round(((double) c1477c2.f4017f.getHeight()) / dM3175h);
                C0515c c0515c2 = (C0515c) c0304q.f665g;
                HashMap map2 = new HashMap();
                map2.put("width", Double.valueOf(iRound3));
                map2.put("height", Double.valueOf(iRound4));
                c0515c2.mo1061b(map2);
            }
        };
        int width = c1477c.f4017f.getWidth();
        InterfaceC1486h interfaceC1486h2 = c1477c.f4017f;
        if (iM3179o == width && iM3179o2 == interfaceC1486h2.getHeight()) {
            c1477c.m3141a().postDelayed(r3, 0L);
            return;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            View viewM3141a = c1477c.m3141a();
            interfaceC1486h2.mo1400e(iM3179o, iM3179o2);
            c1477c.f4019h.resize(iM3179o, iM3179o2, c1477c.f4015d);
            c1477c.f4019h.setSurface(interfaceC1486h2.getSurface());
            viewM3141a.postDelayed(r3, 0L);
            return;
        }
        boolean zIsFocused = c1477c.m3141a().isFocused();
        C1500v c1500vDetachState = c1477c.f4012a.detachState();
        c1477c.f4019h.setSurface(null);
        c1477c.f4019h.release();
        DisplayManager displayManager = (DisplayManager) c1477c.f4013b.getSystemService("display");
        interfaceC1486h2.mo1400e(iM3179o, iM3179o2);
        c1477c.f4019h = displayManager.createVirtualDisplay("flutter-vd#" + c1477c.f4016e, iM3179o, iM3179o2, c1477c.f4015d, interfaceC1486h2.getSurface(), 0, C1477C.f4011i, null);
        View viewM3141a2 = c1477c.m3141a();
        viewM3141a2.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1475A(viewM3141a2, (RunnableC1491m) r3));
        SingleViewPresentation singleViewPresentation2 = new SingleViewPresentation(c1477c.f4013b, c1477c.f4019h.getDisplay(), c1477c.f4014c, c1500vDetachState, c1477c.f4018g, zIsFocused);
        singleViewPresentation2.show();
        c1477c.f4012a.cancel();
        c1477c.f4012a = singleViewPresentation2;
    }

    @Override // io.flutter.plugin.platform.InterfaceC1486h
    public int getHeight() {
        return ((TextureRegistry$SurfaceProducer) this.f4052g).getHeight();
    }

    @Override // io.flutter.plugin.platform.InterfaceC1486h
    public Surface getSurface() {
        return ((TextureRegistry$SurfaceProducer) this.f4052g).getSurface();
    }

    @Override // io.flutter.plugin.platform.InterfaceC1486h
    public int getWidth() {
        return ((TextureRegistry$SurfaceProducer) this.f4052g).getWidth();
    }

    @Override // p094a2.InterfaceC0883i
    /* JADX INFO: renamed from: h */
    public void mo1711h(C0880f c0880f) {
        C1495q c1495q = (C1495q) this.f4052g;
        c1495q.getClass();
        C1495q.m3170f(19);
        C1495q.m3169a(c1495q, c0880f);
        if (c1495q.f4076j.IsSurfaceControlEnabled()) {
            throw new IllegalStateException("Trying to create a Hybrid Composition view with HC++ enabled.");
        }
        c1495q.m3172c(c0880f, false);
        C1495q.m3170f(19);
        if (c1495q.f4076j.IsSurfaceControlEnabled()) {
            throw new IllegalStateException("Trying to create a Hybrid Composition view with HC++ enabled.");
        }
    }

    @Override // p094a2.InterfaceC0883i
    /* JADX INFO: renamed from: i */
    public void mo1712i(int i3, double d3, double d4) {
        C1495q c1495q = (C1495q) this.f4052g;
        if (c1495q.mo2227k(i3)) {
            return;
        }
        C1487i c1487i = (C1487i) c1495q.f4086t.get(i3);
        if (c1487i == null) {
            Log.e("PlatformViewsController", "Setting offset for unknown platform view with id: " + i3);
        } else {
            int iM3179o = c1495q.m3179o(d3);
            int iM3179o2 = c1495q.m3179o(d4);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) c1487i.getLayoutParams();
            layoutParams.topMargin = iM3179o;
            layoutParams.leftMargin = iM3179o2;
            c1487i.setLayoutParams(layoutParams);
        }
    }

    @Override // p094a2.InterfaceC0883i
    /* JADX INFO: renamed from: j */
    public void mo1713j(int i3, int i4) {
        View view;
        switch (this.f4051f) {
            case 0:
                if (i4 != 0 && i4 != 1) {
                    throw new IllegalStateException("Trying to set unknown direction value: " + i4 + "(view id: " + i3 + ")");
                }
                C1495q c1495q = (C1495q) this.f4052g;
                if (c1495q.mo2227k(i3)) {
                    view = ((C1477C) c1495q.f4081o.get(Integer.valueOf(i3))).m3141a();
                } else {
                    InterfaceC1485g interfaceC1485g = (InterfaceC1485g) c1495q.f4083q.get(i3);
                    if (interfaceC1485g == null) {
                        Log.e("PlatformViewsController", "Setting direction to an unknown view with id: " + i3);
                        return;
                    }
                    view = interfaceC1485g.getView();
                }
                if (view != null) {
                    view.setLayoutDirection(i4);
                    return;
                }
                Log.e("PlatformViewsController", "Setting direction to a null view with id: " + i3);
                return;
            default:
                InterfaceC1485g interfaceC1485g2 = (InterfaceC1485g) ((C1494p) this.f4052g).f4061n.get(i3);
                if (interfaceC1485g2 == null) {
                    Log.e("PlatformViewsController2", "Setting direction to an unknown view with id: " + i3);
                    return;
                }
                View view2 = interfaceC1485g2.getView();
                if (view2 != null) {
                    view2.setLayoutDirection(i4);
                    return;
                }
                Log.e("PlatformViewsController2", "Setting direction to a null view with id: " + i3);
                return;
        }
    }

    /* JADX INFO: renamed from: k */
    public void m3145k(ArrayList arrayList) {
        C1484f c1484f = (C1484f) this.f4052g;
        c1484f.getClass();
        int i3 = arrayList.isEmpty() ? 5894 : 1798;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            int iOrdinal = ((EnumC0879e) arrayList.get(i4)).ordinal();
            if (iOrdinal == 0) {
                i3 &= -5;
            } else if (iOrdinal == 1) {
                i3 &= -515;
            }
        }
        c1484f.f4033e = i3;
        c1484f.m3143b();
    }

    @Override // p094a2.InterfaceC0883i
    /* JADX INFO: renamed from: l */
    public void mo1714l(int i3) {
        ViewTreeObserverOnGlobalFocusChangeListenerC0814a viewTreeObserverOnGlobalFocusChangeListenerC0814a;
        switch (this.f4051f) {
            case 0:
                C1495q c1495q = (C1495q) this.f4052g;
                InterfaceC1485g interfaceC1485g = (InterfaceC1485g) c1495q.f4083q.get(i3);
                if (interfaceC1485g != null) {
                    if (interfaceC1485g.getView() != null) {
                        View view = interfaceC1485g.getView();
                        ViewGroup viewGroup = (ViewGroup) view.getParent();
                        if (viewGroup != null) {
                            viewGroup.removeView(view);
                        }
                    }
                    c1495q.f4083q.remove(i3);
                    if (!c1495q.mo2227k(i3)) {
                        SparseArray sparseArray = c1495q.f4086t;
                        C1487i c1487i = (C1487i) sparseArray.get(i3);
                        if (c1487i == null) {
                            SparseArray sparseArray2 = c1495q.f4084r;
                            C0815b c0815b = (C0815b) sparseArray2.get(i3);
                            if (c0815b != null) {
                                c0815b.removeAllViews();
                                c0815b.m1510a();
                                ViewGroup viewGroup2 = (ViewGroup) c0815b.getParent();
                                if (viewGroup2 != null) {
                                    viewGroup2.removeView(c0815b);
                                }
                                sparseArray2.remove(i3);
                            }
                        } else {
                            c1487i.removeAllViews();
                            InterfaceC1486h interfaceC1486h = c1487i.f4039k;
                            if (interfaceC1486h != null) {
                                interfaceC1486h.release();
                                c1487i.f4039k = null;
                            }
                            ViewTreeObserver viewTreeObserver = c1487i.getViewTreeObserver();
                            if (viewTreeObserver.isAlive() && (viewTreeObserverOnGlobalFocusChangeListenerC0814a = c1487i.f4040l) != null) {
                                c1487i.f4040l = null;
                                viewTreeObserver.removeOnGlobalFocusChangeListener(viewTreeObserverOnGlobalFocusChangeListenerC0814a);
                            }
                            ViewGroup viewGroup3 = (ViewGroup) c1487i.getParent();
                            if (viewGroup3 != null) {
                                viewGroup3.removeView(c1487i);
                            }
                            sparseArray.remove(i3);
                        }
                    } else {
                        HashMap map = c1495q.f4081o;
                        C1477C c1477c = (C1477C) map.get(Integer.valueOf(i3));
                        View viewM3141a = c1477c.m3141a();
                        if (viewM3141a != null) {
                            c1495q.f4082p.remove(viewM3141a.getContext());
                        }
                        c1477c.f4012a.cancel();
                        c1477c.f4012a.detachState();
                        c1477c.f4019h.release();
                        c1477c.f4017f.release();
                        map.remove(Integer.valueOf(i3));
                    }
                } else {
                    Log.e("PlatformViewsController", "Disposing unknown platform view with id: " + i3);
                }
                break;
            default:
                C1494p c1494p = (C1494p) this.f4052g;
                InterfaceC1485g interfaceC1485g2 = (InterfaceC1485g) c1494p.f4061n.get(i3);
                if (interfaceC1485g2 != null) {
                    if (interfaceC1485g2.getView() != null) {
                        View view2 = interfaceC1485g2.getView();
                        ViewGroup viewGroup4 = (ViewGroup) view2.getParent();
                        if (viewGroup4 != null) {
                            viewGroup4.removeView(view2);
                        }
                    }
                    c1494p.f4061n.remove(i3);
                    SparseArray sparseArray3 = c1494p.f4062o;
                    C0815b c0815b2 = (C0815b) sparseArray3.get(i3);
                    if (c0815b2 != null) {
                        c0815b2.removeAllViews();
                        c0815b2.m1510a();
                        ViewGroup viewGroup5 = (ViewGroup) c0815b2.getParent();
                        if (viewGroup5 != null) {
                            viewGroup5.removeView(c0815b2);
                        }
                        sparseArray3.remove(i3);
                    }
                } else {
                    Log.e("PlatformViewsController2", "Disposing unknown platform view with id: " + i3);
                }
                break;
        }
    }

    /* JADX INFO: renamed from: m */
    public void m3146m(int i3) {
        View decorView = ((C1484f) this.f4052g).f4029a.getWindow().getDecorView();
        int iM989b = AbstractC0509j.m989b(i3);
        if (iM989b == 0) {
            decorView.performHapticFeedback(0);
            return;
        }
        if (iM989b == 1) {
            decorView.performHapticFeedback(1);
            return;
        }
        if (iM989b == 2) {
            decorView.performHapticFeedback(3);
        } else if (iM989b == 3) {
            decorView.performHapticFeedback(6);
        } else {
            if (iM989b != 4) {
                return;
            }
            decorView.performHapticFeedback(4);
        }
    }

    @Override // p094a2.InterfaceC0883i
    /* JADX INFO: renamed from: o */
    public void mo1715o(C0881g c0881g) {
        switch (this.f4051f) {
            case 0:
                C1495q c1495q = (C1495q) this.f4052g;
                float f2 = c1495q.f4074h.getResources().getDisplayMetrics().density;
                int i3 = c0881g.f2177a;
                if (!c1495q.mo2227k(i3)) {
                    InterfaceC1485g interfaceC1485g = (InterfaceC1485g) c1495q.f4083q.get(i3);
                    if (interfaceC1485g == null) {
                        Log.e("PlatformViewsController", "Sending touch to an unknown view with id: " + i3);
                    } else {
                        View view = interfaceC1485g.getView();
                        if (view == null) {
                            Log.e("PlatformViewsController", "Sending touch to a null view with id: " + i3);
                        } else {
                            view.dispatchTouchEvent(c1495q.m3178m(f2, c0881g, false));
                        }
                    }
                    break;
                } else {
                    C1477C c1477c = (C1477C) c1495q.f4081o.get(Integer.valueOf(i3));
                    MotionEvent motionEventM3178m = c1495q.m3178m(f2, c0881g, true);
                    SingleViewPresentation singleViewPresentation = c1477c.f4012a;
                    if (singleViewPresentation != null) {
                        singleViewPresentation.dispatchTouchEvent(motionEventM3178m);
                        break;
                    }
                }
                break;
            default:
                C1494p c1494p = (C1494p) this.f4052g;
                float f3 = c1494p.f4055h.getResources().getDisplayMetrics().density;
                SparseArray sparseArray = c1494p.f4061n;
                int i4 = c0881g.f2177a;
                InterfaceC1485g interfaceC1485g2 = (InterfaceC1485g) sparseArray.get(i4);
                if (interfaceC1485g2 == null) {
                    Log.e("PlatformViewsController2", "Sending touch to an unknown view with id: " + i4);
                } else {
                    View view2 = interfaceC1485g2.getView();
                    if (view2 == null) {
                        Log.e("PlatformViewsController2", "Sending touch to a null view with id: " + i4);
                    } else {
                        MotionEvent motionEventM4034A = c1494p.f4063p.m4034A(new C0650C(c0881g.f2192p));
                        List<List> list = (List) c0881g.f2183g;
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
                        int i5 = c0881g.f2181e;
                        MotionEvent.PointerCoords[] pointerCoordsArr = (MotionEvent.PointerCoords[]) arrayList.toArray(new MotionEvent.PointerCoords[i5]);
                        if (motionEventM4034A == null) {
                            List<List> list3 = (List) c0881g.f2182f;
                            ArrayList arrayList2 = new ArrayList();
                            for (List list4 : list3) {
                                MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
                                pointerProperties.id = ((Integer) list4.get(0)).intValue();
                                pointerProperties.toolType = ((Integer) list4.get(1)).intValue();
                                arrayList2.add(pointerProperties);
                            }
                            motionEventM4034A = MotionEvent.obtain(c0881g.f2178b.longValue(), c0881g.f2179c.longValue(), c0881g.f2180d, c0881g.f2181e, (MotionEvent.PointerProperties[]) arrayList2.toArray(new MotionEvent.PointerProperties[i5]), pointerCoordsArr, c0881g.f2184h, c0881g.f2185i, c0881g.f2186j, c0881g.f2187k, c0881g.f2188l, c0881g.f2189m, c0881g.f2190n, c0881g.f2191o);
                        } else if (pointerCoordsArr.length >= 1) {
                            motionEventM4034A.offsetLocation(pointerCoordsArr[0].x - motionEventM4034A.getX(), pointerCoordsArr[0].y - motionEventM4034A.getY());
                        }
                        view2.dispatchTouchEvent(motionEventM4034A);
                    }
                }
                break;
        }
    }

    @Override // io.flutter.plugin.platform.InterfaceC1486h
    public void release() {
        ((TextureRegistry$SurfaceProducer) this.f4052g).release();
        this.f4052g = null;
    }

    @Override // io.flutter.plugin.platform.InterfaceC1486h
    public void scheduleFrame() {
        ((TextureRegistry$SurfaceProducer) this.f4052g).scheduleFrame();
    }

    public C1492n(int i3) {
        this.f4051f = i3;
        switch (i3) {
            case 4:
                break;
            default:
                this.f4052g = new HashMap();
                break;
        }
    }
}
