package io.flutter.view;

import android.R;
import android.content.ContentResolver;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.platform.InterfaceC1488j;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p008C.C0087k;
import p009C0.C0098d;
import p027H.C0243a;
import p033I1.C0271C;

/* JADX INFO: renamed from: io.flutter.view.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1512g extends AccessibilityNodeProvider {

    /* JADX INFO: renamed from: z */
    public static final /* synthetic */ int f4217z = 0;

    /* JADX INFO: renamed from: a */
    public final View f4218a;

    /* JADX INFO: renamed from: b */
    public final C0098d f4219b;

    /* JADX INFO: renamed from: c */
    public final AccessibilityManager f4220c;

    /* JADX INFO: renamed from: d */
    public final AccessibilityViewEmbedder f4221d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC1488j f4222e;

    /* JADX INFO: renamed from: f */
    public final ContentResolver f4223f;

    /* JADX INFO: renamed from: g */
    public final HashMap f4224g;

    /* JADX INFO: renamed from: h */
    public final HashMap f4225h;

    /* JADX INFO: renamed from: i */
    public C1511f f4226i;

    /* JADX INFO: renamed from: j */
    public Integer f4227j;

    /* JADX INFO: renamed from: k */
    public Integer f4228k;

    /* JADX INFO: renamed from: l */
    public int f4229l;

    /* JADX INFO: renamed from: m */
    public String f4230m;

    /* JADX INFO: renamed from: n */
    public C1511f f4231n;

    /* JADX INFO: renamed from: o */
    public C1511f f4232o;

    /* JADX INFO: renamed from: p */
    public C1511f f4233p;

    /* JADX INFO: renamed from: q */
    public final ArrayList f4234q;

    /* JADX INFO: renamed from: r */
    public int f4235r;

    /* JADX INFO: renamed from: s */
    public C0087k f4236s;

    /* JADX INFO: renamed from: t */
    public boolean f4237t;

    /* JADX INFO: renamed from: u */
    public boolean f4238u;

    /* JADX INFO: renamed from: v */
    public final C1506a f4239v;

    /* JADX INFO: renamed from: w */
    public final AccessibilityManagerAccessibilityStateChangeListenerC1507b f4240w;

    /* JADX INFO: renamed from: x */
    public final AccessibilityManagerTouchExplorationStateChangeListenerC1508c f4241x;

    /* JADX INFO: renamed from: y */
    public final C0243a f4242y;

    public C1512g(View view, C0098d c0098d, AccessibilityManager accessibilityManager, ContentResolver contentResolver, InterfaceC1488j interfaceC1488j) {
        AccessibilityViewEmbedder accessibilityViewEmbedder = new AccessibilityViewEmbedder(view, 65536);
        this.f4224g = new HashMap();
        this.f4225h = new HashMap();
        this.f4229l = 0;
        this.f4234q = new ArrayList();
        this.f4235r = 0;
        this.f4237t = false;
        this.f4238u = false;
        this.f4239v = new C1506a(this);
        AccessibilityManagerAccessibilityStateChangeListenerC1507b accessibilityManagerAccessibilityStateChangeListenerC1507b = new AccessibilityManagerAccessibilityStateChangeListenerC1507b(this);
        this.f4240w = accessibilityManagerAccessibilityStateChangeListenerC1507b;
        C0243a c0243a = new C0243a(this, new Handler(), 2);
        this.f4242y = c0243a;
        this.f4218a = view;
        this.f4219b = c0098d;
        this.f4220c = accessibilityManager;
        this.f4223f = contentResolver;
        this.f4221d = accessibilityViewEmbedder;
        this.f4222e = interfaceC1488j;
        accessibilityManagerAccessibilityStateChangeListenerC1507b.onAccessibilityStateChanged(accessibilityManager.isEnabled());
        accessibilityManager.addAccessibilityStateChangeListener(accessibilityManagerAccessibilityStateChangeListenerC1507b);
        AccessibilityManagerTouchExplorationStateChangeListenerC1508c accessibilityManagerTouchExplorationStateChangeListenerC1508c = new AccessibilityManagerTouchExplorationStateChangeListenerC1508c(this, accessibilityManager);
        this.f4241x = accessibilityManagerTouchExplorationStateChangeListenerC1508c;
        accessibilityManagerTouchExplorationStateChangeListenerC1508c.onTouchExplorationStateChanged(accessibilityManager.isTouchExplorationEnabled());
        accessibilityManager.addTouchExplorationStateChangeListener(accessibilityManagerTouchExplorationStateChangeListenerC1508c);
        this.f4229l |= 128;
        c0243a.onChange(false, null);
        contentResolver.registerContentObserver(Settings.Global.getUriFor("transition_animation_scale"), false, c0243a);
        if (Build.VERSION.SDK_INT >= 31 && view != null && view.getResources() != null) {
            int i3 = view.getResources().getConfiguration().fontWeightAdjustment;
            if (i3 == Integer.MAX_VALUE || i3 < 300) {
                this.f4229l &= -9;
            } else {
                this.f4229l |= 8;
            }
            ((FlutterJNI) c0098d.f124g).setAccessibilityFeatures(this.f4229l);
        }
        interfaceC1488j.mo2226e(this);
    }

    /* JADX INFO: renamed from: d */
    public static String m3223d(ByteBuffer byteBuffer, String[] strArr) {
        int i3 = byteBuffer.getInt();
        if (i3 == -1) {
            return null;
        }
        return strArr[i3];
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3224a(View view, View view2, AccessibilityEvent accessibilityEvent) {
        Integer recordFlutterId;
        AccessibilityViewEmbedder accessibilityViewEmbedder = this.f4221d;
        if (!accessibilityViewEmbedder.requestSendAccessibilityEvent(view, view2, accessibilityEvent) || (recordFlutterId = accessibilityViewEmbedder.getRecordFlutterId(view, accessibilityEvent)) == null) {
            return false;
        }
        int eventType = accessibilityEvent.getEventType();
        if (eventType == 8) {
            this.f4228k = recordFlutterId;
            this.f4231n = null;
            return true;
        }
        if (eventType == 128) {
            this.f4233p = null;
            return true;
        }
        if (eventType == 32768) {
            this.f4227j = recordFlutterId;
            this.f4226i = null;
            return true;
        }
        if (eventType != 65536) {
            return true;
        }
        this.f4228k = null;
        this.f4227j = null;
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final C1510e m3225b(int i3) {
        HashMap map = this.f4225h;
        C1510e c1510e = (C1510e) map.get(Integer.valueOf(i3));
        if (c1510e != null) {
            return c1510e;
        }
        C1510e c1510e2 = new C1510e();
        c1510e2.f4160c = -1;
        c1510e2.f4159b = i3;
        c1510e2.f4158a = 267386881 + i3;
        map.put(Integer.valueOf(i3), c1510e2);
        return c1510e2;
    }

    /* JADX INFO: renamed from: c */
    public final C1511f m3226c(int i3) {
        HashMap map = this.f4224g;
        C1511f c1511f = (C1511f) map.get(Integer.valueOf(i3));
        if (c1511f != null) {
            return c1511f;
        }
        C1511f c1511f2 = new C1511f(this);
        c1511f2.f4191b = i3;
        map.put(Integer.valueOf(i3), c1511f2);
        return c1511f2;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i3) {
        int i4;
        m3232j(true);
        AccessibilityViewEmbedder accessibilityViewEmbedder = this.f4221d;
        if (i3 >= 65536) {
            return accessibilityViewEmbedder.createAccessibilityNodeInfo(i3);
        }
        HashMap map = this.f4224g;
        View view = this.f4218a;
        if (i3 == -1) {
            AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(view);
            view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
            if (map.containsKey(0)) {
                accessibilityNodeInfoObtain.addChild(view, 0);
            }
            accessibilityNodeInfoObtain.setImportantForAccessibility(false);
            return accessibilityNodeInfoObtain;
        }
        C1511f c1511f = (C1511f) map.get(Integer.valueOf(i3));
        if (c1511f == null) {
            return null;
        }
        int i5 = c1511f.f4199i;
        InterfaceC1488j interfaceC1488j = this.f4222e;
        if (i5 != -1 && interfaceC1488j.mo2227k(c1511f.f4199i)) {
            View viewMo2228n = interfaceC1488j.mo2228n(c1511f.f4199i);
            if (viewMo2228n == null) {
                return null;
            }
            return accessibilityViewEmbedder.getRootNode(viewMo2228n, c1511f.f4191b, C1511f.m3194d(c1511f));
        }
        AccessibilityNodeInfo accessibilityNodeInfoObtain2 = AccessibilityNodeInfo.obtain(view, i3);
        int i6 = Build.VERSION.SDK_INT;
        accessibilityNodeInfoObtain2.setImportantForAccessibility((c1511f.m3218D(12) || (C1511f.m3210t(c1511f) == null && c1511f.f4194d == 0)) ? false : true);
        accessibilityNodeInfoObtain2.setViewIdResourceName("");
        if (c1511f.f4205o != null) {
            accessibilityNodeInfoObtain2.setViewIdResourceName(c1511f.f4205o);
        }
        accessibilityNodeInfoObtain2.setPackageName(view.getContext().getPackageName());
        accessibilityNodeInfoObtain2.setClassName("android.view.View");
        accessibilityNodeInfoObtain2.setSource(view, i3);
        accessibilityNodeInfoObtain2.setFocusable(c1511f.m3220F());
        C1511f c1511f2 = this.f4231n;
        if (c1511f2 != null) {
            accessibilityNodeInfoObtain2.setFocused(c1511f2.f4191b == i3);
        }
        C1511f c1511f3 = this.f4226i;
        if (c1511f3 != null) {
            accessibilityNodeInfoObtain2.setAccessibilityFocused(c1511f3.f4191b == i3);
        }
        if (c1511f.m3218D(5)) {
            accessibilityNodeInfoObtain2.setPassword(c1511f.m3218D(11));
            if (!c1511f.m3218D(21)) {
                accessibilityNodeInfoObtain2.setClassName("android.widget.EditText");
            }
            accessibilityNodeInfoObtain2.setEditable(!c1511f.m3218D(21));
            if (c1511f.f4197g != -1 && c1511f.f4198h != -1) {
                accessibilityNodeInfoObtain2.setTextSelection(c1511f.f4197g, c1511f.f4198h);
            }
            C1511f c1511f4 = this.f4226i;
            if (c1511f4 != null && c1511f4.f4191b == i3) {
                accessibilityNodeInfoObtain2.setLiveRegion(1);
            }
            if (C1511f.m3200j(c1511f, EnumC1509d.f4146p)) {
                accessibilityNodeInfoObtain2.addAction(256);
                i4 = 1;
            } else {
                i4 = 0;
            }
            if (C1511f.m3200j(c1511f, EnumC1509d.f4147q)) {
                accessibilityNodeInfoObtain2.addAction(512);
                i4 = 1;
            }
            if (C1511f.m3200j(c1511f, EnumC1509d.f4156z)) {
                accessibilityNodeInfoObtain2.addAction(256);
                i4 |= 2;
            }
            if (C1511f.m3200j(c1511f, EnumC1509d.f4132A)) {
                accessibilityNodeInfoObtain2.addAction(512);
                i4 |= 2;
            }
            accessibilityNodeInfoObtain2.setMovementGranularities(i4);
            if (c1511f.f4195e >= 0) {
                accessibilityNodeInfoObtain2.setMaxTextLength(c1511f.f4195e + ((c1511f.f4208r == null ? 0 : c1511f.f4208r.length()) - c1511f.f4196f));
            }
        }
        if (C1511f.m3200j(c1511f, EnumC1509d.f4148r)) {
            accessibilityNodeInfoObtain2.addAction(131072);
        }
        if (C1511f.m3200j(c1511f, EnumC1509d.f4149s)) {
            accessibilityNodeInfoObtain2.addAction(16384);
        }
        if (C1511f.m3200j(c1511f, EnumC1509d.f4150t)) {
            accessibilityNodeInfoObtain2.addAction(65536);
        }
        if (C1511f.m3200j(c1511f, EnumC1509d.f4151u)) {
            accessibilityNodeInfoObtain2.addAction(32768);
        }
        if (C1511f.m3200j(c1511f, EnumC1509d.f4133B)) {
            accessibilityNodeInfoObtain2.addAction(2097152);
        }
        if (c1511f.m3218D(4)) {
            accessibilityNodeInfoObtain2.setClassName("android.widget.Button");
        }
        if (c1511f.m3218D(15)) {
            accessibilityNodeInfoObtain2.setClassName("android.widget.ImageView");
        }
        if (C1511f.m3200j(c1511f, EnumC1509d.f4155y)) {
            accessibilityNodeInfoObtain2.setDismissable(true);
            accessibilityNodeInfoObtain2.addAction(1048576);
        }
        if (c1511f.f4180R != null) {
            accessibilityNodeInfoObtain2.setParent(view, c1511f.f4180R.f4191b);
        } else {
            accessibilityNodeInfoObtain2.setParent(view);
        }
        if (c1511f.f4166D != -1) {
            accessibilityNodeInfoObtain2.setTraversalAfter(view, c1511f.f4166D);
        }
        Rect rectM3194d = C1511f.m3194d(c1511f);
        if (c1511f.f4180R != null) {
            Rect rectM3194d2 = C1511f.m3194d(c1511f.f4180R);
            Rect rect = new Rect(rectM3194d);
            rect.offset(-rectM3194d2.left, -rectM3194d2.top);
            accessibilityNodeInfoObtain2.setBoundsInParent(rect);
        } else {
            accessibilityNodeInfoObtain2.setBoundsInParent(rectM3194d);
        }
        Rect rect2 = new Rect(rectM3194d);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        rect2.offset(iArr[0], iArr[1]);
        accessibilityNodeInfoObtain2.setBoundsInScreen(rect2);
        accessibilityNodeInfoObtain2.setVisibleToUser(true);
        accessibilityNodeInfoObtain2.setEnabled(!c1511f.m3218D(7) || c1511f.m3218D(8));
        if (C1511f.m3200j(c1511f, EnumC1509d.f4137g)) {
            if (c1511f.f4184V != null) {
                accessibilityNodeInfoObtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, c1511f.f4184V.f4162e));
                accessibilityNodeInfoObtain2.setClickable(true);
            } else {
                accessibilityNodeInfoObtain2.addAction(16);
                accessibilityNodeInfoObtain2.setClickable(true);
            }
        } else if (c1511f.m3218D(24)) {
            accessibilityNodeInfoObtain2.addAction(16);
            accessibilityNodeInfoObtain2.setClickable(true);
        }
        if (C1511f.m3200j(c1511f, EnumC1509d.f4138h)) {
            if (c1511f.f4185W != null) {
                accessibilityNodeInfoObtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, c1511f.f4185W.f4162e));
                accessibilityNodeInfoObtain2.setLongClickable(true);
            } else {
                accessibilityNodeInfoObtain2.addAction(32);
                accessibilityNodeInfoObtain2.setLongClickable(true);
            }
        }
        EnumC1509d enumC1509d = EnumC1509d.f4139i;
        boolean zM3200j = C1511f.m3200j(c1511f, enumC1509d);
        EnumC1509d enumC1509d2 = EnumC1509d.f4142l;
        EnumC1509d enumC1509d3 = EnumC1509d.f4141k;
        EnumC1509d enumC1509d4 = EnumC1509d.f4140j;
        if (zM3200j || C1511f.m3200j(c1511f, enumC1509d3) || C1511f.m3200j(c1511f, enumC1509d4) || C1511f.m3200j(c1511f, enumC1509d2)) {
            accessibilityNodeInfoObtain2.setScrollable(true);
            if (c1511f.m3218D(19)) {
                if (C1511f.m3200j(c1511f, enumC1509d) || C1511f.m3200j(c1511f, enumC1509d4)) {
                    if (m3233k(c1511f)) {
                        accessibilityNodeInfoObtain2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(0, c1511f.f4200j, false));
                    } else {
                        accessibilityNodeInfoObtain2.setClassName("android.widget.HorizontalScrollView");
                    }
                } else if (m3233k(c1511f)) {
                    accessibilityNodeInfoObtain2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(c1511f.f4200j, 0, false));
                } else {
                    accessibilityNodeInfoObtain2.setClassName("android.widget.ScrollView");
                }
            }
            if (C1511f.m3200j(c1511f, enumC1509d) || C1511f.m3200j(c1511f, enumC1509d3)) {
                accessibilityNodeInfoObtain2.addAction(4096);
            }
            if (C1511f.m3200j(c1511f, enumC1509d4) || C1511f.m3200j(c1511f, enumC1509d2)) {
                accessibilityNodeInfoObtain2.addAction(8192);
            }
        }
        EnumC1509d enumC1509d5 = EnumC1509d.f4143m;
        boolean zM3200j2 = C1511f.m3200j(c1511f, enumC1509d5);
        EnumC1509d enumC1509d6 = EnumC1509d.f4144n;
        if (zM3200j2 || C1511f.m3200j(c1511f, enumC1509d6)) {
            accessibilityNodeInfoObtain2.setClassName("android.widget.SeekBar");
            if (C1511f.m3200j(c1511f, enumC1509d5)) {
                accessibilityNodeInfoObtain2.addAction(4096);
            }
            if (C1511f.m3200j(c1511f, enumC1509d6)) {
                accessibilityNodeInfoObtain2.addAction(8192);
            }
        }
        if (c1511f.m3218D(16)) {
            accessibilityNodeInfoObtain2.setLiveRegion(1);
        }
        if (c1511f.m3218D(5)) {
            accessibilityNodeInfoObtain2.setText(C1511f.m3208r(c1511f));
            if (i6 >= 28) {
                accessibilityNodeInfoObtain2.setHintText(C1511f.m3209s(c1511f));
            }
        } else if (!c1511f.m3218D(12)) {
            CharSequence charSequenceM3210t = C1511f.m3210t(c1511f);
            if (i6 < 28 && c1511f.f4216z != null) {
                charSequenceM3210t = ((Object) (charSequenceM3210t != null ? charSequenceM3210t : "")) + "\n" + c1511f.f4216z;
            }
            if (charSequenceM3210t != null) {
                accessibilityNodeInfoObtain2.setContentDescription(charSequenceM3210t);
            }
        }
        if (i6 >= 28 && c1511f.f4216z != null) {
            accessibilityNodeInfoObtain2.setTooltipText(c1511f.f4216z);
            if (C1511f.m3210t(c1511f) == null) {
                accessibilityNodeInfoObtain2.setContentDescription(c1511f.f4216z);
            }
        }
        boolean zM3218D = c1511f.m3218D(1);
        boolean zM3218D2 = c1511f.m3218D(17);
        accessibilityNodeInfoObtain2.setCheckable(zM3218D || zM3218D2);
        if (zM3218D) {
            accessibilityNodeInfoObtain2.setChecked(c1511f.m3218D(2));
            if (c1511f.m3218D(9)) {
                accessibilityNodeInfoObtain2.setClassName("android.widget.RadioButton");
            } else {
                accessibilityNodeInfoObtain2.setClassName("android.widget.CheckBox");
            }
        } else if (zM3218D2) {
            accessibilityNodeInfoObtain2.setChecked(c1511f.m3218D(18));
            accessibilityNodeInfoObtain2.setClassName("android.widget.Switch");
        }
        accessibilityNodeInfoObtain2.setSelected(c1511f.m3218D(3));
        if (i6 >= 36 && c1511f.m3218D(27)) {
            accessibilityNodeInfoObtain2.setExpandedState(c1511f.m3218D(28) ? 3 : 1);
            if (C1511f.m3200j(c1511f, EnumC1509d.f4134C)) {
                accessibilityNodeInfoObtain2.addAction(262144);
            }
            if (C1511f.m3200j(c1511f, EnumC1509d.f4135D)) {
                accessibilityNodeInfoObtain2.addAction(524288);
            }
        }
        if (i6 >= 28) {
            accessibilityNodeInfoObtain2.setHeading(c1511f.f4165C > 0);
        }
        C1511f c1511f5 = this.f4226i;
        if (c1511f5 == null || c1511f5.f4191b != i3) {
            accessibilityNodeInfoObtain2.addAction(64);
        } else {
            accessibilityNodeInfoObtain2.addAction(128);
        }
        if (c1511f.f4183U != null) {
            for (C1510e c1510e : c1511f.f4183U) {
                accessibilityNodeInfoObtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(c1510e.f4158a, c1510e.f4161d));
            }
        }
        for (C1511f c1511f6 : c1511f.f4181S) {
            if (!c1511f6.m3218D(14)) {
                if (c1511f6.f4199i != -1) {
                    View viewMo2228n2 = interfaceC1488j.mo2228n(c1511f6.f4199i);
                    if (!interfaceC1488j.mo2227k(c1511f6.f4199i)) {
                        viewMo2228n2.setImportantForAccessibility(0);
                        accessibilityNodeInfoObtain2.addChild(viewMo2228n2);
                    }
                }
                accessibilityNodeInfoObtain2.addChild(view, c1511f6.f4191b);
            }
        }
        return accessibilityNodeInfoObtain2;
    }

    /* JADX INFO: renamed from: e */
    public final AccessibilityEvent m3227e(int i3, int i4) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i4);
        View view = this.f4218a;
        accessibilityEventObtain.setPackageName(view.getContext().getPackageName());
        accessibilityEventObtain.setSource(view, i3);
        return accessibilityEventObtain;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m3228f(MotionEvent motionEvent, boolean z3) {
        C1511f c1511fM3219E;
        if (!this.f4220c.isTouchExplorationEnabled()) {
            return false;
        }
        HashMap map = this.f4224g;
        if (map.isEmpty()) {
            return false;
        }
        C1511f c1511fM3219E2 = ((C1511f) map.get(0)).m3219E(new float[]{motionEvent.getX(), motionEvent.getY(), 0.0f, 1.0f}, z3);
        if (c1511fM3219E2 != null && c1511fM3219E2.f4199i != -1) {
            if (z3) {
                return false;
            }
            return this.f4221d.onAccessibilityHoverEvent(c1511fM3219E2.f4191b, motionEvent);
        }
        if (motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (!map.isEmpty() && (c1511fM3219E = ((C1511f) map.get(0)).m3219E(new float[]{x2, y2, 0.0f, 1.0f}, z3)) != this.f4233p) {
                if (c1511fM3219E != null) {
                    m3230h(c1511fM3219E.f4191b, 128);
                }
                C1511f c1511f = this.f4233p;
                if (c1511f != null) {
                    m3230h(c1511f.f4191b, 256);
                }
                this.f4233p = c1511fM3219E;
            }
        } else {
            if (motionEvent.getAction() != 10) {
                motionEvent.toString();
                return false;
            }
            C1511f c1511f2 = this.f4233p;
            if (c1511f2 != null) {
                m3230h(c1511f2.f4191b, 256);
                this.f4233p = null;
            }
        }
        return true;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int i3) {
        if (i3 == 1) {
            C1511f c1511f = this.f4231n;
            if (c1511f != null) {
                return createAccessibilityNodeInfo(c1511f.f4191b);
            }
            Integer num = this.f4228k;
            if (num != null) {
                return createAccessibilityNodeInfo(num.intValue());
            }
        } else if (i3 != 2) {
            return null;
        }
        C1511f c1511f2 = this.f4226i;
        if (c1511f2 != null) {
            return createAccessibilityNodeInfo(c1511f2.f4191b);
        }
        Integer num2 = this.f4227j;
        if (num2 != null) {
            return createAccessibilityNodeInfo(num2.intValue());
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m3229g(C1511f c1511f, int i3, Bundle bundle, boolean z3) {
        int i4;
        int i5 = bundle.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
        boolean z4 = bundle.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
        int i6 = c1511f.f4197g;
        int i7 = c1511f.f4198h;
        if (i7 >= 0 && i6 >= 0) {
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 4) {
                        if (i5 == 8 || i5 == 16) {
                            if (z3) {
                                c1511f.f4198h = c1511f.f4208r.length();
                            } else {
                                c1511f.f4198h = 0;
                            }
                        }
                    } else if (z3 && i7 < c1511f.f4208r.length()) {
                        Matcher matcher = Pattern.compile("(?!^)(\\n)").matcher(c1511f.f4208r.substring(c1511f.f4198h));
                        if (matcher.find()) {
                            c1511f.f4198h += matcher.start(1);
                        } else {
                            c1511f.f4198h = c1511f.f4208r.length();
                        }
                    } else if (!z3 && c1511f.f4198h > 0) {
                        Matcher matcher2 = Pattern.compile("(?s:.*)(\\n)").matcher(c1511f.f4208r.substring(0, c1511f.f4198h));
                        if (matcher2.find()) {
                            c1511f.f4198h = matcher2.start(1);
                        } else {
                            c1511f.f4198h = 0;
                        }
                    }
                } else if (z3 && i7 < c1511f.f4208r.length()) {
                    Matcher matcher3 = Pattern.compile("\\p{L}(\\b)").matcher(c1511f.f4208r.substring(c1511f.f4198h));
                    matcher3.find();
                    if (matcher3.find()) {
                        c1511f.f4198h += matcher3.start(1);
                    } else {
                        c1511f.f4198h = c1511f.f4208r.length();
                    }
                } else if (!z3 && c1511f.f4198h > 0) {
                    Matcher matcher4 = Pattern.compile("(?s:.*)(\\b)\\p{L}").matcher(c1511f.f4208r.substring(0, c1511f.f4198h));
                    if (matcher4.find()) {
                        c1511f.f4198h = matcher4.start(1);
                    }
                }
            } else if (z3 && i7 < c1511f.f4208r.length()) {
                c1511f.f4198h++;
            } else if (!z3 && (i4 = c1511f.f4198h) > 0) {
                c1511f.f4198h = i4 - 1;
            }
            if (!z4) {
                c1511f.f4197g = c1511f.f4198h;
            }
        }
        if (i6 != c1511f.f4197g || i7 != c1511f.f4198h) {
            String str = c1511f.f4208r;
            if (str == null) {
                str = "";
            }
            AccessibilityEvent accessibilityEventM3227e = m3227e(c1511f.f4191b, 8192);
            accessibilityEventM3227e.getText().add(str);
            accessibilityEventM3227e.setFromIndex(c1511f.f4197g);
            accessibilityEventM3227e.setToIndex(c1511f.f4198h);
            accessibilityEventM3227e.setItemCount(str.length());
            m3231i(accessibilityEventM3227e);
        }
        C0098d c0098d = this.f4219b;
        if (i5 == 1) {
            if (z3) {
                EnumC1509d enumC1509d = EnumC1509d.f4146p;
                if (C1511f.m3200j(c1511f, enumC1509d)) {
                    c0098d.m437n(i3, enumC1509d, Boolean.valueOf(z4));
                    return true;
                }
            }
            if (!z3) {
                EnumC1509d enumC1509d2 = EnumC1509d.f4147q;
                if (C1511f.m3200j(c1511f, enumC1509d2)) {
                    c0098d.m437n(i3, enumC1509d2, Boolean.valueOf(z4));
                    return true;
                }
            }
        } else if (i5 == 2) {
            if (z3) {
                EnumC1509d enumC1509d3 = EnumC1509d.f4156z;
                if (C1511f.m3200j(c1511f, enumC1509d3)) {
                    c0098d.m437n(i3, enumC1509d3, Boolean.valueOf(z4));
                    return true;
                }
            }
            if (!z3) {
                EnumC1509d enumC1509d4 = EnumC1509d.f4132A;
                if (C1511f.m3200j(c1511f, enumC1509d4)) {
                    c0098d.m437n(i3, enumC1509d4, Boolean.valueOf(z4));
                    return true;
                }
            }
        } else if (i5 == 4 || i5 == 8 || i5 == 16) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final void m3230h(int i3, int i4) {
        if (this.f4220c.isEnabled()) {
            m3231i(m3227e(i3, i4));
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m3231i(AccessibilityEvent accessibilityEvent) {
        if (this.f4220c.isEnabled()) {
            View view = this.f4218a;
            view.getParent().requestSendAccessibilityEvent(view, accessibilityEvent);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m3232j(boolean z3) {
        if (this.f4237t == z3) {
            return;
        }
        this.f4237t = z3;
        if (z3) {
            this.f4229l |= 1;
        } else {
            this.f4229l &= -2;
        }
        ((FlutterJNI) this.f4219b.f124g).setAccessibilityFeatures(this.f4229l);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m3233k(C1511f c1511f) {
        if (c1511f.f4200j > 0) {
            C1511f c1511f2 = this.f4226i;
            C1511f c1511f3 = null;
            if (c1511f2 != null) {
                C1511f c1511f4 = c1511f2.f4180R;
                while (true) {
                    if (c1511f4 == null) {
                        c1511f4 = null;
                        break;
                    }
                    if (c1511f4 == c1511f) {
                        break;
                    }
                    c1511f4 = c1511f4.f4180R;
                }
                if (c1511f4 == null) {
                }
                return true;
            }
            C1511f c1511f5 = this.f4226i;
            if (c1511f5 != null) {
                C1511f c1511f6 = c1511f5.f4180R;
                while (true) {
                    if (c1511f6 == null) {
                        break;
                    }
                    if (c1511f6.m3218D(19)) {
                        c1511f3 = c1511f6;
                        break;
                    }
                    c1511f6 = c1511f6.f4180R;
                }
                if (c1511f3 != null) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int i3, int i4, Bundle bundle) {
        if (i3 >= 65536) {
            boolean zPerformAction = this.f4221d.performAction(i3, i4, bundle);
            if (zPerformAction && i4 == 128) {
                this.f4227j = null;
            }
            return zPerformAction;
        }
        HashMap map = this.f4224g;
        C1511f c1511f = (C1511f) map.get(Integer.valueOf(i3));
        if (c1511f == null) {
            return false;
        }
        EnumC1509d enumC1509d = EnumC1509d.f4143m;
        EnumC1509d enumC1509d2 = EnumC1509d.f4144n;
        C0098d c0098d = this.f4219b;
        switch (i4) {
            case 16:
                c0098d.m436m(i3, EnumC1509d.f4137g);
                return true;
            case 32:
                c0098d.m436m(i3, EnumC1509d.f4138h);
                return true;
            case 64:
                if (this.f4226i == null) {
                    this.f4218a.invalidate();
                }
                this.f4226i = c1511f;
                c0098d.m436m(i3, EnumC1509d.f4152v);
                HashMap map2 = new HashMap();
                map2.put("type", "didGainFocus");
                map2.put("nodeId", Integer.valueOf(c1511f.f4191b));
                ((C0271C) c0098d.f125h).m699o(map2, null);
                m3230h(i3, 32768);
                if (C1511f.m3200j(c1511f, enumC1509d) || C1511f.m3200j(c1511f, enumC1509d2)) {
                    m3230h(i3, 4);
                }
                return true;
            case 128:
                C1511f c1511f2 = this.f4226i;
                if (c1511f2 != null && c1511f2.f4191b == i3) {
                    this.f4226i = null;
                }
                Integer num = this.f4227j;
                if (num != null && num.intValue() == i3) {
                    this.f4227j = null;
                }
                c0098d.m436m(i3, EnumC1509d.f4153w);
                m3230h(i3, 65536);
                return true;
            case 256:
                return m3229g(c1511f, i3, bundle, true);
            case 512:
                return m3229g(c1511f, i3, bundle, false);
            case 4096:
                EnumC1509d enumC1509d3 = EnumC1509d.f4141k;
                if (C1511f.m3200j(c1511f, enumC1509d3)) {
                    c0098d.m436m(i3, enumC1509d3);
                } else {
                    EnumC1509d enumC1509d4 = EnumC1509d.f4139i;
                    if (C1511f.m3200j(c1511f, enumC1509d4)) {
                        c0098d.m436m(i3, enumC1509d4);
                    } else {
                        if (!C1511f.m3200j(c1511f, enumC1509d)) {
                            return false;
                        }
                        c1511f.f4208r = c1511f.f4210t;
                        c1511f.f4209s = c1511f.f4211u;
                        m3230h(i3, 4);
                        c0098d.m436m(i3, enumC1509d);
                    }
                }
                return true;
            case 8192:
                EnumC1509d enumC1509d5 = EnumC1509d.f4142l;
                if (C1511f.m3200j(c1511f, enumC1509d5)) {
                    c0098d.m436m(i3, enumC1509d5);
                } else {
                    EnumC1509d enumC1509d6 = EnumC1509d.f4140j;
                    if (C1511f.m3200j(c1511f, enumC1509d6)) {
                        c0098d.m436m(i3, enumC1509d6);
                    } else {
                        if (!C1511f.m3200j(c1511f, enumC1509d2)) {
                            return false;
                        }
                        c1511f.f4208r = c1511f.f4212v;
                        c1511f.f4209s = c1511f.f4213w;
                        m3230h(i3, 4);
                        c0098d.m436m(i3, enumC1509d2);
                    }
                }
                return true;
            case 16384:
                c0098d.m436m(i3, EnumC1509d.f4149s);
                return true;
            case 32768:
                c0098d.m436m(i3, EnumC1509d.f4151u);
                return true;
            case 65536:
                c0098d.m436m(i3, EnumC1509d.f4150t);
                return true;
            case 131072:
                HashMap map3 = new HashMap();
                if (bundle != null && bundle.containsKey("ACTION_ARGUMENT_SELECTION_START_INT") && bundle.containsKey("ACTION_ARGUMENT_SELECTION_END_INT")) {
                    map3.put("base", Integer.valueOf(bundle.getInt("ACTION_ARGUMENT_SELECTION_START_INT")));
                    map3.put("extent", Integer.valueOf(bundle.getInt("ACTION_ARGUMENT_SELECTION_END_INT")));
                } else {
                    map3.put("base", Integer.valueOf(c1511f.f4198h));
                    map3.put("extent", Integer.valueOf(c1511f.f4198h));
                }
                c0098d.m437n(i3, EnumC1509d.f4148r, map3);
                C1511f c1511f3 = (C1511f) map.get(Integer.valueOf(i3));
                c1511f3.f4197g = ((Integer) map3.get("base")).intValue();
                c1511f3.f4198h = ((Integer) map3.get("extent")).intValue();
                return true;
            case 262144:
                c0098d.m436m(i3, EnumC1509d.f4134C);
                return true;
            case 524288:
                c0098d.m436m(i3, EnumC1509d.f4135D);
                return true;
            case 1048576:
                c0098d.m436m(i3, EnumC1509d.f4155y);
                return true;
            case 2097152:
                String string = (bundle == null || !bundle.containsKey("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE")) ? "" : bundle.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE");
                c0098d.m437n(i3, EnumC1509d.f4133B, string);
                c1511f.f4208r = string;
                c1511f.f4209s = null;
                return true;
            case R.id.accessibilityActionShowOnScreen:
                c0098d.m436m(i3, EnumC1509d.f4145o);
                return true;
            default:
                C1510e c1510e = (C1510e) this.f4225h.get(Integer.valueOf(i4 - 267386881));
                if (c1510e == null) {
                    return false;
                }
                c0098d.m437n(i3, EnumC1509d.f4154x, Integer.valueOf(c1510e.f4159b));
                return true;
        }
    }
}
