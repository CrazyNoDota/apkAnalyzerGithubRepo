package io.flutter.view;

import I1.C;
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
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class g extends AccessibilityNodeProvider {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f4032z = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f4033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0.d f4034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AccessibilityManager f4035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AccessibilityViewEmbedder f4036d;
    public final io.flutter.plugin.platform.j e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ContentResolver f4037f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f4038g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f4039h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f4040i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Integer f4041j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Integer f4042k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4043l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f4044m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public f f4045n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public f f4046o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public f f4047p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArrayList f4048q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4049r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public C.k f4050s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f4051t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4052u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final a f4053v;
    public final b w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final c f4054x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final H.a f4055y;

    public g(View view, C0.d dVar, AccessibilityManager accessibilityManager, ContentResolver contentResolver, io.flutter.plugin.platform.j jVar) {
        AccessibilityViewEmbedder accessibilityViewEmbedder = new AccessibilityViewEmbedder(view, 65536);
        this.f4038g = new HashMap();
        this.f4039h = new HashMap();
        this.f4043l = 0;
        this.f4048q = new ArrayList();
        this.f4049r = 0;
        this.f4051t = false;
        this.f4052u = false;
        this.f4053v = new a(this);
        b bVar = new b(this);
        this.w = bVar;
        H.a aVar = new H.a(this, new Handler(), 2);
        this.f4055y = aVar;
        this.f4033a = view;
        this.f4034b = dVar;
        this.f4035c = accessibilityManager;
        this.f4037f = contentResolver;
        this.f4036d = accessibilityViewEmbedder;
        this.e = jVar;
        bVar.onAccessibilityStateChanged(accessibilityManager.isEnabled());
        accessibilityManager.addAccessibilityStateChangeListener(bVar);
        c cVar = new c(this, accessibilityManager);
        this.f4054x = cVar;
        cVar.onTouchExplorationStateChanged(accessibilityManager.isTouchExplorationEnabled());
        accessibilityManager.addTouchExplorationStateChangeListener(cVar);
        this.f4043l |= 128;
        aVar.onChange(false, null);
        contentResolver.registerContentObserver(Settings.Global.getUriFor("transition_animation_scale"), false, aVar);
        if (Build.VERSION.SDK_INT >= 31 && view != null && view.getResources() != null) {
            int i3 = view.getResources().getConfiguration().fontWeightAdjustment;
            if (i3 == Integer.MAX_VALUE || i3 < 300) {
                this.f4043l &= -9;
            } else {
                this.f4043l |= 8;
            }
            ((FlutterJNI) dVar.f115g).setAccessibilityFeatures(this.f4043l);
        }
        jVar.e(this);
    }

    public static String d(ByteBuffer byteBuffer, String[] strArr) {
        int i3 = byteBuffer.getInt();
        if (i3 == -1) {
            return null;
        }
        return strArr[i3];
    }

    public final boolean a(View view, View view2, AccessibilityEvent accessibilityEvent) {
        Integer recordFlutterId;
        AccessibilityViewEmbedder accessibilityViewEmbedder = this.f4036d;
        if (!accessibilityViewEmbedder.requestSendAccessibilityEvent(view, view2, accessibilityEvent) || (recordFlutterId = accessibilityViewEmbedder.getRecordFlutterId(view, accessibilityEvent)) == null) {
            return false;
        }
        int eventType = accessibilityEvent.getEventType();
        if (eventType == 8) {
            this.f4042k = recordFlutterId;
            this.f4045n = null;
            return true;
        }
        if (eventType == 128) {
            this.f4047p = null;
            return true;
        }
        if (eventType == 32768) {
            this.f4041j = recordFlutterId;
            this.f4040i = null;
            return true;
        }
        if (eventType != 65536) {
            return true;
        }
        this.f4042k = null;
        this.f4041j = null;
        return true;
    }

    public final e b(int i3) {
        HashMap map = this.f4039h;
        e eVar = (e) map.get(Integer.valueOf(i3));
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e();
        eVar2.f3979c = -1;
        eVar2.f3978b = i3;
        eVar2.f3977a = 267386881 + i3;
        map.put(Integer.valueOf(i3), eVar2);
        return eVar2;
    }

    public final f c(int i3) {
        HashMap map = this.f4038g;
        f fVar = (f) map.get(Integer.valueOf(i3));
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = new f(this);
        fVar2.f4008b = i3;
        map.put(Integer.valueOf(i3), fVar2);
        return fVar2;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i3) {
        int i4;
        j(true);
        AccessibilityViewEmbedder accessibilityViewEmbedder = this.f4036d;
        if (i3 >= 65536) {
            return accessibilityViewEmbedder.createAccessibilityNodeInfo(i3);
        }
        HashMap map = this.f4038g;
        View view = this.f4033a;
        if (i3 == -1) {
            AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(view);
            view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
            if (map.containsKey(0)) {
                accessibilityNodeInfoObtain.addChild(view, 0);
            }
            accessibilityNodeInfoObtain.setImportantForAccessibility(false);
            return accessibilityNodeInfoObtain;
        }
        f fVar = (f) map.get(Integer.valueOf(i3));
        if (fVar == null) {
            return null;
        }
        int i5 = fVar.f4015i;
        io.flutter.plugin.platform.j jVar = this.e;
        if (i5 != -1 && jVar.k(fVar.f4015i)) {
            View viewN = jVar.n(fVar.f4015i);
            if (viewN == null) {
                return null;
            }
            return accessibilityViewEmbedder.getRootNode(viewN, fVar.f4008b, f.d(fVar));
        }
        AccessibilityNodeInfo accessibilityNodeInfoObtain2 = AccessibilityNodeInfo.obtain(view, i3);
        int i6 = Build.VERSION.SDK_INT;
        accessibilityNodeInfoObtain2.setImportantForAccessibility((fVar.D(12) || (f.t(fVar) == null && fVar.f4011d == 0)) ? false : true);
        accessibilityNodeInfoObtain2.setViewIdResourceName("");
        if (fVar.f4021o != null) {
            accessibilityNodeInfoObtain2.setViewIdResourceName(fVar.f4021o);
        }
        accessibilityNodeInfoObtain2.setPackageName(view.getContext().getPackageName());
        accessibilityNodeInfoObtain2.setClassName("android.view.View");
        accessibilityNodeInfoObtain2.setSource(view, i3);
        accessibilityNodeInfoObtain2.setFocusable(fVar.F());
        f fVar2 = this.f4045n;
        if (fVar2 != null) {
            accessibilityNodeInfoObtain2.setFocused(fVar2.f4008b == i3);
        }
        f fVar3 = this.f4040i;
        if (fVar3 != null) {
            accessibilityNodeInfoObtain2.setAccessibilityFocused(fVar3.f4008b == i3);
        }
        if (fVar.D(5)) {
            accessibilityNodeInfoObtain2.setPassword(fVar.D(11));
            if (!fVar.D(21)) {
                accessibilityNodeInfoObtain2.setClassName("android.widget.EditText");
            }
            accessibilityNodeInfoObtain2.setEditable(!fVar.D(21));
            if (fVar.f4013g != -1 && fVar.f4014h != -1) {
                accessibilityNodeInfoObtain2.setTextSelection(fVar.f4013g, fVar.f4014h);
            }
            f fVar4 = this.f4040i;
            if (fVar4 != null && fVar4.f4008b == i3) {
                accessibilityNodeInfoObtain2.setLiveRegion(1);
            }
            if (f.j(fVar, d.f3966p)) {
                accessibilityNodeInfoObtain2.addAction(256);
                i4 = 1;
            } else {
                i4 = 0;
            }
            if (f.j(fVar, d.f3967q)) {
                accessibilityNodeInfoObtain2.addAction(512);
                i4 = 1;
            }
            if (f.j(fVar, d.f3975z)) {
                accessibilityNodeInfoObtain2.addAction(256);
                i4 |= 2;
            }
            if (f.j(fVar, d.f3952A)) {
                accessibilityNodeInfoObtain2.addAction(512);
                i4 |= 2;
            }
            accessibilityNodeInfoObtain2.setMovementGranularities(i4);
            if (fVar.e >= 0) {
                accessibilityNodeInfoObtain2.setMaxTextLength(fVar.e + ((fVar.f4024r == null ? 0 : fVar.f4024r.length()) - fVar.f4012f));
            }
        }
        if (f.j(fVar, d.f3968r)) {
            accessibilityNodeInfoObtain2.addAction(131072);
        }
        if (f.j(fVar, d.f3969s)) {
            accessibilityNodeInfoObtain2.addAction(16384);
        }
        if (f.j(fVar, d.f3970t)) {
            accessibilityNodeInfoObtain2.addAction(65536);
        }
        if (f.j(fVar, d.f3971u)) {
            accessibilityNodeInfoObtain2.addAction(32768);
        }
        if (f.j(fVar, d.f3953B)) {
            accessibilityNodeInfoObtain2.addAction(2097152);
        }
        if (fVar.D(4)) {
            accessibilityNodeInfoObtain2.setClassName("android.widget.Button");
        }
        if (fVar.D(15)) {
            accessibilityNodeInfoObtain2.setClassName("android.widget.ImageView");
        }
        if (f.j(fVar, d.f3974y)) {
            accessibilityNodeInfoObtain2.setDismissable(true);
            accessibilityNodeInfoObtain2.addAction(1048576);
        }
        if (fVar.f3997R != null) {
            accessibilityNodeInfoObtain2.setParent(view, fVar.f3997R.f4008b);
        } else {
            accessibilityNodeInfoObtain2.setParent(view);
        }
        if (fVar.f3984D != -1) {
            accessibilityNodeInfoObtain2.setTraversalAfter(view, fVar.f3984D);
        }
        Rect rectD = f.d(fVar);
        if (fVar.f3997R != null) {
            Rect rectD2 = f.d(fVar.f3997R);
            Rect rect = new Rect(rectD);
            rect.offset(-rectD2.left, -rectD2.top);
            accessibilityNodeInfoObtain2.setBoundsInParent(rect);
        } else {
            accessibilityNodeInfoObtain2.setBoundsInParent(rectD);
        }
        Rect rect2 = new Rect(rectD);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        rect2.offset(iArr[0], iArr[1]);
        accessibilityNodeInfoObtain2.setBoundsInScreen(rect2);
        accessibilityNodeInfoObtain2.setVisibleToUser(true);
        accessibilityNodeInfoObtain2.setEnabled(!fVar.D(7) || fVar.D(8));
        if (f.j(fVar, d.f3957g)) {
            if (fVar.f4001V != null) {
                accessibilityNodeInfoObtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, fVar.f4001V.e));
                accessibilityNodeInfoObtain2.setClickable(true);
            } else {
                accessibilityNodeInfoObtain2.addAction(16);
                accessibilityNodeInfoObtain2.setClickable(true);
            }
        } else if (fVar.D(24)) {
            accessibilityNodeInfoObtain2.addAction(16);
            accessibilityNodeInfoObtain2.setClickable(true);
        }
        if (f.j(fVar, d.f3958h)) {
            if (fVar.f4002W != null) {
                accessibilityNodeInfoObtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, fVar.f4002W.e));
                accessibilityNodeInfoObtain2.setLongClickable(true);
            } else {
                accessibilityNodeInfoObtain2.addAction(32);
                accessibilityNodeInfoObtain2.setLongClickable(true);
            }
        }
        d dVar = d.f3959i;
        boolean zJ = f.j(fVar, dVar);
        d dVar2 = d.f3962l;
        d dVar3 = d.f3961k;
        d dVar4 = d.f3960j;
        if (zJ || f.j(fVar, dVar3) || f.j(fVar, dVar4) || f.j(fVar, dVar2)) {
            accessibilityNodeInfoObtain2.setScrollable(true);
            if (fVar.D(19)) {
                if (f.j(fVar, dVar) || f.j(fVar, dVar4)) {
                    if (k(fVar)) {
                        accessibilityNodeInfoObtain2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(0, fVar.f4016j, false));
                    } else {
                        accessibilityNodeInfoObtain2.setClassName("android.widget.HorizontalScrollView");
                    }
                } else if (k(fVar)) {
                    accessibilityNodeInfoObtain2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(fVar.f4016j, 0, false));
                } else {
                    accessibilityNodeInfoObtain2.setClassName("android.widget.ScrollView");
                }
            }
            if (f.j(fVar, dVar) || f.j(fVar, dVar3)) {
                accessibilityNodeInfoObtain2.addAction(4096);
            }
            if (f.j(fVar, dVar4) || f.j(fVar, dVar2)) {
                accessibilityNodeInfoObtain2.addAction(8192);
            }
        }
        d dVar5 = d.f3963m;
        boolean zJ2 = f.j(fVar, dVar5);
        d dVar6 = d.f3964n;
        if (zJ2 || f.j(fVar, dVar6)) {
            accessibilityNodeInfoObtain2.setClassName("android.widget.SeekBar");
            if (f.j(fVar, dVar5)) {
                accessibilityNodeInfoObtain2.addAction(4096);
            }
            if (f.j(fVar, dVar6)) {
                accessibilityNodeInfoObtain2.addAction(8192);
            }
        }
        if (fVar.D(16)) {
            accessibilityNodeInfoObtain2.setLiveRegion(1);
        }
        if (fVar.D(5)) {
            accessibilityNodeInfoObtain2.setText(f.r(fVar));
            if (i6 >= 28) {
                accessibilityNodeInfoObtain2.setHintText(f.s(fVar));
            }
        } else if (!fVar.D(12)) {
            CharSequence charSequenceT = f.t(fVar);
            if (i6 < 28 && fVar.f4031z != null) {
                charSequenceT = ((Object) (charSequenceT != null ? charSequenceT : "")) + "\n" + fVar.f4031z;
            }
            if (charSequenceT != null) {
                accessibilityNodeInfoObtain2.setContentDescription(charSequenceT);
            }
        }
        if (i6 >= 28 && fVar.f4031z != null) {
            accessibilityNodeInfoObtain2.setTooltipText(fVar.f4031z);
            if (f.t(fVar) == null) {
                accessibilityNodeInfoObtain2.setContentDescription(fVar.f4031z);
            }
        }
        boolean zD = fVar.D(1);
        boolean zD2 = fVar.D(17);
        accessibilityNodeInfoObtain2.setCheckable(zD || zD2);
        if (zD) {
            accessibilityNodeInfoObtain2.setChecked(fVar.D(2));
            if (fVar.D(9)) {
                accessibilityNodeInfoObtain2.setClassName("android.widget.RadioButton");
            } else {
                accessibilityNodeInfoObtain2.setClassName("android.widget.CheckBox");
            }
        } else if (zD2) {
            accessibilityNodeInfoObtain2.setChecked(fVar.D(18));
            accessibilityNodeInfoObtain2.setClassName("android.widget.Switch");
        }
        accessibilityNodeInfoObtain2.setSelected(fVar.D(3));
        if (i6 >= 36 && fVar.D(27)) {
            accessibilityNodeInfoObtain2.setExpandedState(fVar.D(28) ? 3 : 1);
            if (f.j(fVar, d.f3954C)) {
                accessibilityNodeInfoObtain2.addAction(262144);
            }
            if (f.j(fVar, d.f3955D)) {
                accessibilityNodeInfoObtain2.addAction(524288);
            }
        }
        if (i6 >= 28) {
            accessibilityNodeInfoObtain2.setHeading(fVar.f3983C > 0);
        }
        f fVar5 = this.f4040i;
        if (fVar5 == null || fVar5.f4008b != i3) {
            accessibilityNodeInfoObtain2.addAction(64);
        } else {
            accessibilityNodeInfoObtain2.addAction(128);
        }
        if (fVar.f4000U != null) {
            for (e eVar : fVar.f4000U) {
                accessibilityNodeInfoObtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(eVar.f3977a, eVar.f3980d));
            }
        }
        for (f fVar6 : fVar.f3998S) {
            if (!fVar6.D(14)) {
                if (fVar6.f4015i != -1) {
                    View viewN2 = jVar.n(fVar6.f4015i);
                    if (!jVar.k(fVar6.f4015i)) {
                        viewN2.setImportantForAccessibility(0);
                        accessibilityNodeInfoObtain2.addChild(viewN2);
                    }
                }
                accessibilityNodeInfoObtain2.addChild(view, fVar6.f4008b);
            }
        }
        return accessibilityNodeInfoObtain2;
    }

    public final AccessibilityEvent e(int i3, int i4) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i4);
        View view = this.f4033a;
        accessibilityEventObtain.setPackageName(view.getContext().getPackageName());
        accessibilityEventObtain.setSource(view, i3);
        return accessibilityEventObtain;
    }

    public final boolean f(MotionEvent motionEvent, boolean z3) {
        f fVarE;
        if (!this.f4035c.isTouchExplorationEnabled()) {
            return false;
        }
        HashMap map = this.f4038g;
        if (map.isEmpty()) {
            return false;
        }
        f fVarE2 = ((f) map.get(0)).E(new float[]{motionEvent.getX(), motionEvent.getY(), 0.0f, 1.0f}, z3);
        if (fVarE2 != null && fVarE2.f4015i != -1) {
            if (z3) {
                return false;
            }
            return this.f4036d.onAccessibilityHoverEvent(fVarE2.f4008b, motionEvent);
        }
        if (motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (!map.isEmpty() && (fVarE = ((f) map.get(0)).E(new float[]{x2, y2, 0.0f, 1.0f}, z3)) != this.f4047p) {
                if (fVarE != null) {
                    h(fVarE.f4008b, 128);
                }
                f fVar = this.f4047p;
                if (fVar != null) {
                    h(fVar.f4008b, 256);
                }
                this.f4047p = fVarE;
            }
        } else {
            if (motionEvent.getAction() != 10) {
                motionEvent.toString();
                return false;
            }
            f fVar2 = this.f4047p;
            if (fVar2 != null) {
                h(fVar2.f4008b, 256);
                this.f4047p = null;
            }
        }
        return true;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int i3) {
        if (i3 == 1) {
            f fVar = this.f4045n;
            if (fVar != null) {
                return createAccessibilityNodeInfo(fVar.f4008b);
            }
            Integer num = this.f4042k;
            if (num != null) {
                return createAccessibilityNodeInfo(num.intValue());
            }
        } else if (i3 != 2) {
            return null;
        }
        f fVar2 = this.f4040i;
        if (fVar2 != null) {
            return createAccessibilityNodeInfo(fVar2.f4008b);
        }
        Integer num2 = this.f4041j;
        if (num2 != null) {
            return createAccessibilityNodeInfo(num2.intValue());
        }
        return null;
    }

    public final boolean g(f fVar, int i3, Bundle bundle, boolean z3) {
        int i4;
        int i5 = bundle.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
        boolean z4 = bundle.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
        int i6 = fVar.f4013g;
        int i7 = fVar.f4014h;
        if (i7 >= 0 && i6 >= 0) {
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 4) {
                        if (i5 == 8 || i5 == 16) {
                            if (z3) {
                                fVar.f4014h = fVar.f4024r.length();
                            } else {
                                fVar.f4014h = 0;
                            }
                        }
                    } else if (z3 && i7 < fVar.f4024r.length()) {
                        Matcher matcher = Pattern.compile("(?!^)(\\n)").matcher(fVar.f4024r.substring(fVar.f4014h));
                        if (matcher.find()) {
                            fVar.f4014h += matcher.start(1);
                        } else {
                            fVar.f4014h = fVar.f4024r.length();
                        }
                    } else if (!z3 && fVar.f4014h > 0) {
                        Matcher matcher2 = Pattern.compile("(?s:.*)(\\n)").matcher(fVar.f4024r.substring(0, fVar.f4014h));
                        if (matcher2.find()) {
                            fVar.f4014h = matcher2.start(1);
                        } else {
                            fVar.f4014h = 0;
                        }
                    }
                } else if (z3 && i7 < fVar.f4024r.length()) {
                    Matcher matcher3 = Pattern.compile("\\p{L}(\\b)").matcher(fVar.f4024r.substring(fVar.f4014h));
                    matcher3.find();
                    if (matcher3.find()) {
                        fVar.f4014h += matcher3.start(1);
                    } else {
                        fVar.f4014h = fVar.f4024r.length();
                    }
                } else if (!z3 && fVar.f4014h > 0) {
                    Matcher matcher4 = Pattern.compile("(?s:.*)(\\b)\\p{L}").matcher(fVar.f4024r.substring(0, fVar.f4014h));
                    if (matcher4.find()) {
                        fVar.f4014h = matcher4.start(1);
                    }
                }
            } else if (z3 && i7 < fVar.f4024r.length()) {
                fVar.f4014h++;
            } else if (!z3 && (i4 = fVar.f4014h) > 0) {
                fVar.f4014h = i4 - 1;
            }
            if (!z4) {
                fVar.f4013g = fVar.f4014h;
            }
        }
        if (i6 != fVar.f4013g || i7 != fVar.f4014h) {
            String str = fVar.f4024r;
            if (str == null) {
                str = "";
            }
            AccessibilityEvent accessibilityEventE = e(fVar.f4008b, 8192);
            accessibilityEventE.getText().add(str);
            accessibilityEventE.setFromIndex(fVar.f4013g);
            accessibilityEventE.setToIndex(fVar.f4014h);
            accessibilityEventE.setItemCount(str.length());
            i(accessibilityEventE);
        }
        C0.d dVar = this.f4034b;
        if (i5 == 1) {
            if (z3) {
                d dVar2 = d.f3966p;
                if (f.j(fVar, dVar2)) {
                    dVar.n(i3, dVar2, Boolean.valueOf(z4));
                    return true;
                }
            }
            if (!z3) {
                d dVar3 = d.f3967q;
                if (f.j(fVar, dVar3)) {
                    dVar.n(i3, dVar3, Boolean.valueOf(z4));
                    return true;
                }
            }
        } else if (i5 == 2) {
            if (z3) {
                d dVar4 = d.f3975z;
                if (f.j(fVar, dVar4)) {
                    dVar.n(i3, dVar4, Boolean.valueOf(z4));
                    return true;
                }
            }
            if (!z3) {
                d dVar5 = d.f3952A;
                if (f.j(fVar, dVar5)) {
                    dVar.n(i3, dVar5, Boolean.valueOf(z4));
                    return true;
                }
            }
        } else if (i5 == 4 || i5 == 8 || i5 == 16) {
            return true;
        }
        return false;
    }

    public final void h(int i3, int i4) {
        if (this.f4035c.isEnabled()) {
            i(e(i3, i4));
        }
    }

    public final void i(AccessibilityEvent accessibilityEvent) {
        if (this.f4035c.isEnabled()) {
            View view = this.f4033a;
            view.getParent().requestSendAccessibilityEvent(view, accessibilityEvent);
        }
    }

    public final void j(boolean z3) {
        if (this.f4051t == z3) {
            return;
        }
        this.f4051t = z3;
        if (z3) {
            this.f4043l |= 1;
        } else {
            this.f4043l &= -2;
        }
        ((FlutterJNI) this.f4034b.f115g).setAccessibilityFeatures(this.f4043l);
    }

    public final boolean k(f fVar) {
        if (fVar.f4016j > 0) {
            f fVar2 = this.f4040i;
            f fVar3 = null;
            if (fVar2 != null) {
                f fVar4 = fVar2.f3997R;
                while (true) {
                    if (fVar4 == null) {
                        fVar4 = null;
                        break;
                    }
                    if (fVar4 == fVar) {
                        break;
                    }
                    fVar4 = fVar4.f3997R;
                }
                if (fVar4 == null) {
                }
                return true;
            }
            f fVar5 = this.f4040i;
            if (fVar5 != null) {
                f fVar6 = fVar5.f3997R;
                while (true) {
                    if (fVar6 == null) {
                        break;
                    }
                    if (fVar6.D(19)) {
                        fVar3 = fVar6;
                        break;
                    }
                    fVar6 = fVar6.f3997R;
                }
                if (fVar3 != null) {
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
            boolean zPerformAction = this.f4036d.performAction(i3, i4, bundle);
            if (zPerformAction && i4 == 128) {
                this.f4041j = null;
            }
            return zPerformAction;
        }
        HashMap map = this.f4038g;
        f fVar = (f) map.get(Integer.valueOf(i3));
        if (fVar == null) {
            return false;
        }
        d dVar = d.f3963m;
        d dVar2 = d.f3964n;
        C0.d dVar3 = this.f4034b;
        switch (i4) {
            case 16:
                dVar3.m(i3, d.f3957g);
                return true;
            case 32:
                dVar3.m(i3, d.f3958h);
                return true;
            case 64:
                if (this.f4040i == null) {
                    this.f4033a.invalidate();
                }
                this.f4040i = fVar;
                dVar3.m(i3, d.f3972v);
                HashMap map2 = new HashMap();
                map2.put("type", "didGainFocus");
                map2.put("nodeId", Integer.valueOf(fVar.f4008b));
                ((C) dVar3.f116h).o(map2, null);
                h(i3, 32768);
                if (f.j(fVar, dVar) || f.j(fVar, dVar2)) {
                    h(i3, 4);
                }
                return true;
            case 128:
                f fVar2 = this.f4040i;
                if (fVar2 != null && fVar2.f4008b == i3) {
                    this.f4040i = null;
                }
                Integer num = this.f4041j;
                if (num != null && num.intValue() == i3) {
                    this.f4041j = null;
                }
                dVar3.m(i3, d.w);
                h(i3, 65536);
                return true;
            case 256:
                return g(fVar, i3, bundle, true);
            case 512:
                return g(fVar, i3, bundle, false);
            case 4096:
                d dVar4 = d.f3961k;
                if (f.j(fVar, dVar4)) {
                    dVar3.m(i3, dVar4);
                } else {
                    d dVar5 = d.f3959i;
                    if (f.j(fVar, dVar5)) {
                        dVar3.m(i3, dVar5);
                    } else {
                        if (!f.j(fVar, dVar)) {
                            return false;
                        }
                        fVar.f4024r = fVar.f4026t;
                        fVar.f4025s = fVar.f4027u;
                        h(i3, 4);
                        dVar3.m(i3, dVar);
                    }
                }
                return true;
            case 8192:
                d dVar6 = d.f3962l;
                if (f.j(fVar, dVar6)) {
                    dVar3.m(i3, dVar6);
                } else {
                    d dVar7 = d.f3960j;
                    if (f.j(fVar, dVar7)) {
                        dVar3.m(i3, dVar7);
                    } else {
                        if (!f.j(fVar, dVar2)) {
                            return false;
                        }
                        fVar.f4024r = fVar.f4028v;
                        fVar.f4025s = fVar.w;
                        h(i3, 4);
                        dVar3.m(i3, dVar2);
                    }
                }
                return true;
            case 16384:
                dVar3.m(i3, d.f3969s);
                return true;
            case 32768:
                dVar3.m(i3, d.f3971u);
                return true;
            case 65536:
                dVar3.m(i3, d.f3970t);
                return true;
            case 131072:
                HashMap map3 = new HashMap();
                if (bundle != null && bundle.containsKey("ACTION_ARGUMENT_SELECTION_START_INT") && bundle.containsKey("ACTION_ARGUMENT_SELECTION_END_INT")) {
                    map3.put("base", Integer.valueOf(bundle.getInt("ACTION_ARGUMENT_SELECTION_START_INT")));
                    map3.put("extent", Integer.valueOf(bundle.getInt("ACTION_ARGUMENT_SELECTION_END_INT")));
                } else {
                    map3.put("base", Integer.valueOf(fVar.f4014h));
                    map3.put("extent", Integer.valueOf(fVar.f4014h));
                }
                dVar3.n(i3, d.f3968r, map3);
                f fVar3 = (f) map.get(Integer.valueOf(i3));
                fVar3.f4013g = ((Integer) map3.get("base")).intValue();
                fVar3.f4014h = ((Integer) map3.get("extent")).intValue();
                return true;
            case 262144:
                dVar3.m(i3, d.f3954C);
                return true;
            case 524288:
                dVar3.m(i3, d.f3955D);
                return true;
            case 1048576:
                dVar3.m(i3, d.f3974y);
                return true;
            case 2097152:
                String string = (bundle == null || !bundle.containsKey("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE")) ? "" : bundle.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE");
                dVar3.n(i3, d.f3953B, string);
                fVar.f4024r = string;
                fVar.f4025s = null;
                return true;
            case R.id.accessibilityActionShowOnScreen:
                dVar3.m(i3, d.f3965o);
                return true;
            default:
                e eVar = (e) this.f4039h.get(Integer.valueOf(i4 - 267386881));
                if (eVar == null) {
                    return false;
                }
                dVar3.n(i3, d.f3973x, Integer.valueOf(eVar.f3978b));
                return true;
        }
    }
}
