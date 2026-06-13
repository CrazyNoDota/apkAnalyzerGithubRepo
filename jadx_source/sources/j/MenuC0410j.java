package j;

import B.D;
import B.F;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.os.Build;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import k.InterfaceC0467l;
import s.AbstractC0677a;

/* JADX INFO: renamed from: j.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class MenuC0410j implements Menu {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int[] f4128u = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f4130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4132d;
    public b0.o e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f4133f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f4134g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4135h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f4136i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f4137j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4138k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f4139l;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public MenuItemC0411k f4146s;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4140m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4141n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4142o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4143p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArrayList f4144q = new ArrayList();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final CopyOnWriteArrayList f4145r = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f4147t = false;

    public MenuC0410j(Context context) {
        boolean zB;
        boolean z3 = false;
        this.f4129a = context;
        Resources resources = context.getResources();
        this.f4130b = resources;
        this.f4133f = new ArrayList();
        this.f4134g = new ArrayList();
        this.f4135h = true;
        this.f4136i = new ArrayList();
        this.f4137j = new ArrayList();
        this.f4138k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            Method method = F.f30a;
            if (Build.VERSION.SDK_INT >= 28) {
                zB = D.b(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                zB = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (zB) {
                z3 = true;
            }
        }
        this.f4132d = z3;
    }

    public final MenuItemC0411k a(int i3, int i4, int i5, CharSequence charSequence) {
        int i6;
        int i7 = ((-65536) & i5) >> 16;
        if (i7 < 0 || i7 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i8 = (f4128u[i7] << 16) | (65535 & i5);
        MenuItemC0411k menuItemC0411k = new MenuItemC0411k(this, i3, i4, i5, i8, charSequence);
        ArrayList arrayList = this.f4133f;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i6 = 0;
                break;
            }
            if (((MenuItemC0411k) arrayList.get(size)).f4153d <= i8) {
                i6 = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i6, menuItemC0411k);
        o(true);
        return menuItemC0411k;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i3, int i4, int i5, ComponentName componentName, Intent[] intentArr, Intent intent, int i6, MenuItem[] menuItemArr) {
        int i7;
        PackageManager packageManager = this.f4129a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i6 & 1) == 0) {
            removeGroup(i3);
        }
        for (int i8 = 0; i8 < size; i8++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i8);
            int i9 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i9 < 0 ? intent : intentArr[i9]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItemC0411k menuItemC0411kA = a(i3, i4, i5, resolveInfo.loadLabel(packageManager));
            menuItemC0411kA.setIcon(resolveInfo.loadIcon(packageManager));
            menuItemC0411kA.f4155g = intent2;
            if (menuItemArr != null && (i7 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i7] = menuItemC0411kA;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public final void b(InterfaceC0416p interfaceC0416p, Context context) {
        this.f4145r.add(new WeakReference(interfaceC0416p));
        interfaceC0416p.b(context, this);
        this.f4138k = true;
    }

    public final void c(boolean z3) {
        if (this.f4143p) {
            return;
        }
        this.f4143p = true;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f4145r;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC0416p interfaceC0416p = (InterfaceC0416p) weakReference.get();
            if (interfaceC0416p == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                interfaceC0416p.a(this, z3);
            }
        }
        this.f4143p = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        MenuItemC0411k menuItemC0411k = this.f4146s;
        if (menuItemC0411k != null) {
            d(menuItemC0411k);
        }
        this.f4133f.clear();
        o(true);
    }

    public final void clearHeader() {
        this.f4139l = null;
        o(false);
    }

    @Override // android.view.Menu
    public final void close() {
        c(true);
    }

    public boolean d(MenuItemC0411k menuItemC0411k) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f4145r;
        boolean zI = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f4146s == menuItemC0411k) {
            s();
            for (WeakReference weakReference : copyOnWriteArrayList) {
                InterfaceC0416p interfaceC0416p = (InterfaceC0416p) weakReference.get();
                if (interfaceC0416p != null) {
                    zI = interfaceC0416p.i(menuItemC0411k);
                    if (zI) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            r();
            if (zI) {
                this.f4146s = null;
            }
        }
        return zI;
    }

    public boolean e(MenuC0410j menuC0410j, MenuItem menuItem) {
        InterfaceC0467l interfaceC0467l;
        b0.o oVar = this.e;
        if (oVar == null || (interfaceC0467l = ((ActionMenuView) oVar.f2762g).f2199C) == null) {
            return false;
        }
        ((Toolbar) ((b0.n) interfaceC0467l).f2760f).getClass();
        return false;
    }

    public boolean f(MenuItemC0411k menuItemC0411k) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f4145r;
        boolean zE = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        s();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC0416p interfaceC0416p = (InterfaceC0416p) weakReference.get();
            if (interfaceC0416p != null) {
                zE = interfaceC0416p.e(menuItemC0411k);
                if (zE) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        r();
        if (zE) {
            this.f4146s = menuItemC0411k;
        }
        return zE;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i3) {
        MenuItem menuItemFindItem;
        ArrayList arrayList = this.f4133f;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            MenuItemC0411k menuItemC0411k = (MenuItemC0411k) arrayList.get(i4);
            if (menuItemC0411k.f4150a == i3) {
                return menuItemC0411k;
            }
            if (menuItemC0411k.hasSubMenu() && (menuItemFindItem = menuItemC0411k.f4163o.findItem(i3)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public final MenuItemC0411k g(int i3, KeyEvent keyEvent) {
        ArrayList arrayList = this.f4144q;
        arrayList.clear();
        h(arrayList, i3, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (MenuItemC0411k) arrayList.get(0);
        }
        boolean zM = m();
        for (int i4 = 0; i4 < size; i4++) {
            MenuItemC0411k menuItemC0411k = (MenuItemC0411k) arrayList.get(i4);
            char c3 = zM ? menuItemC0411k.f4158j : menuItemC0411k.f4156h;
            char[] cArr = keyData.meta;
            if ((c3 == cArr[0] && (metaState & 2) == 0) || ((c3 == cArr[2] && (metaState & 2) != 0) || (zM && c3 == '\b' && i3 == 67))) {
                return menuItemC0411k;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i3) {
        return (MenuItem) this.f4133f.get(i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(java.util.ArrayList r17, int r18, android.view.KeyEvent r19) {
        /*
            r16 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            boolean r3 = r16.m()
            int r4 = r19.getModifiers()
            android.view.KeyCharacterMap$KeyData r5 = new android.view.KeyCharacterMap$KeyData
            r5.<init>()
            boolean r6 = r2.getKeyData(r5)
            r7 = 67
            if (r6 != 0) goto L1e
            if (r1 == r7) goto L1e
            return
        L1e:
            r6 = r16
            java.util.ArrayList r8 = r6.f4133f
            int r9 = r8.size()
            r10 = 0
            r11 = r10
        L28:
            if (r11 >= r9) goto L7a
            java.lang.Object r12 = r8.get(r11)
            j.k r12 = (j.MenuItemC0411k) r12
            boolean r13 = r12.hasSubMenu()
            if (r13 == 0) goto L3b
            j.t r13 = r12.f4163o
            r13.h(r0, r1, r2)
        L3b:
            if (r3 == 0) goto L40
            char r13 = r12.f4158j
            goto L42
        L40:
            char r13 = r12.f4156h
        L42:
            if (r3 == 0) goto L47
            int r14 = r12.f4159k
            goto L49
        L47:
            int r14 = r12.f4157i
        L49:
            r15 = 69647(0x1100f, float:9.7596E-41)
            r7 = r4 & r15
            r14 = r14 & r15
            if (r7 != r14) goto L69
            if (r13 == 0) goto L69
            char[] r7 = r5.meta
            char r14 = r7[r10]
            if (r13 == r14) goto L6c
            r14 = 2
            char r7 = r7[r14]
            if (r13 == r7) goto L6c
            if (r3 == 0) goto L69
            r7 = 8
            if (r13 != r7) goto L69
            r7 = 67
            if (r1 != r7) goto L77
            goto L6e
        L69:
            r7 = 67
            goto L77
        L6c:
            r7 = 67
        L6e:
            boolean r13 = r12.isEnabled()
            if (r13 == 0) goto L77
            r0.add(r12)
        L77:
            int r11 = r11 + 1
            goto L28
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j.MenuC0410j.h(java.util.ArrayList, int, android.view.KeyEvent):void");
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        ArrayList arrayList = this.f4133f;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((MenuItemC0411k) arrayList.get(i3)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i() {
        ArrayList arrayListK = k();
        if (this.f4138k) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f4145r;
            boolean zD = false;
            for (WeakReference weakReference : copyOnWriteArrayList) {
                InterfaceC0416p interfaceC0416p = (InterfaceC0416p) weakReference.get();
                if (interfaceC0416p == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zD |= interfaceC0416p.d();
                }
            }
            ArrayList arrayList = this.f4136i;
            ArrayList arrayList2 = this.f4137j;
            if (zD) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListK.size();
                for (int i3 = 0; i3 < size; i3++) {
                    MenuItemC0411k menuItemC0411k = (MenuItemC0411k) arrayListK.get(i3);
                    if (menuItemC0411k.d()) {
                        arrayList.add(menuItemC0411k);
                    } else {
                        arrayList2.add(menuItemC0411k);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(k());
            }
            this.f4138k = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i3, KeyEvent keyEvent) {
        return g(i3, keyEvent) != null;
    }

    public final ArrayList k() {
        boolean z3 = this.f4135h;
        ArrayList arrayList = this.f4134g;
        if (!z3) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f4133f;
        int size = arrayList2.size();
        for (int i3 = 0; i3 < size; i3++) {
            MenuItemC0411k menuItemC0411k = (MenuItemC0411k) arrayList2.get(i3);
            if (menuItemC0411k.isVisible()) {
                arrayList.add(menuItemC0411k);
            }
        }
        this.f4135h = false;
        this.f4138k = true;
        return arrayList;
    }

    public boolean l() {
        return this.f4147t;
    }

    public boolean m() {
        return this.f4131c;
    }

    public boolean n() {
        return this.f4132d;
    }

    public final void o(boolean z3) {
        if (this.f4140m) {
            this.f4141n = true;
            if (z3) {
                this.f4142o = true;
                return;
            }
            return;
        }
        if (z3) {
            this.f4135h = true;
            this.f4138k = true;
        }
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f4145r;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        s();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC0416p interfaceC0416p = (InterfaceC0416p) weakReference.get();
            if (interfaceC0416p == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                interfaceC0416p.f();
            }
        }
        r();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean p(android.view.MenuItem r6, j.AbstractC0412l r7, int r8) {
        /*
            r5 = this;
            j.k r6 = (j.MenuItemC0411k) r6
            r0 = 0
            if (r6 == 0) goto Lab
            boolean r1 = r6.isEnabled()
            if (r1 != 0) goto Ld
            goto Lab
        Ld:
            android.view.MenuItem$OnMenuItemClickListener r1 = r6.f4164p
            r2 = 1
            if (r1 == 0) goto L1a
            boolean r1 = r1.onMenuItemClick(r6)
            if (r1 == 0) goto L1a
        L18:
            r1 = r2
            goto L36
        L1a:
            j.j r1 = r6.f4162n
            boolean r3 = r1.e(r1, r6)
            if (r3 == 0) goto L23
            goto L18
        L23:
            android.content.Intent r3 = r6.f4155g
            if (r3 == 0) goto L35
            android.content.Context r1 = r1.f4129a     // Catch: android.content.ActivityNotFoundException -> L2d
            r1.startActivity(r3)     // Catch: android.content.ActivityNotFoundException -> L2d
            goto L18
        L2d:
            r1 = move-exception
            java.lang.String r3 = "MenuItemImpl"
            java.lang.String r4 = "Can't find activity to handle intent; ignoring"
            android.util.Log.e(r3, r4, r1)
        L35:
            r1 = r0
        L36:
            boolean r3 = r6.c()
            if (r3 == 0) goto L47
            boolean r6 = r6.expandActionView()
            r1 = r1 | r6
            if (r1 == 0) goto Laa
            r5.c(r2)
            goto Laa
        L47:
            boolean r3 = r6.hasSubMenu()
            if (r3 != 0) goto L55
            r6 = r8 & 1
            if (r6 != 0) goto Laa
            r5.c(r2)
            goto Laa
        L55:
            r8 = r8 & 4
            if (r8 != 0) goto L5c
            r5.c(r0)
        L5c:
            boolean r8 = r6.hasSubMenu()
            if (r8 != 0) goto L70
            j.t r8 = new j.t
            android.content.Context r3 = r5.f4129a
            r8.<init>(r3, r5, r6)
            r6.f4163o = r8
            java.lang.CharSequence r3 = r6.e
            r8.setHeaderTitle(r3)
        L70:
            j.t r6 = r6.f4163o
            java.util.concurrent.CopyOnWriteArrayList r8 = r5.f4145r
            boolean r3 = r8.isEmpty()
            if (r3 == 0) goto L7b
            goto La4
        L7b:
            if (r7 == 0) goto L81
            boolean r0 = r7.k(r6)
        L81:
            java.util.Iterator r7 = r8.iterator()
        L85:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto La4
            java.lang.Object r3 = r7.next()
            java.lang.ref.WeakReference r3 = (java.lang.ref.WeakReference) r3
            java.lang.Object r4 = r3.get()
            j.p r4 = (j.InterfaceC0416p) r4
            if (r4 != 0) goto L9d
            r8.remove(r3)
            goto L85
        L9d:
            if (r0 != 0) goto L85
            boolean r0 = r4.k(r6)
            goto L85
        La4:
            r1 = r1 | r0
            if (r1 != 0) goto Laa
            r5.c(r2)
        Laa:
            return r1
        Lab:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j.MenuC0410j.p(android.view.MenuItem, j.l, int):boolean");
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i3, int i4) {
        return p(findItem(i3), null, i4);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i3, KeyEvent keyEvent, int i4) {
        MenuItemC0411k menuItemC0411kG = g(i3, keyEvent);
        boolean zP = menuItemC0411kG != null ? p(menuItemC0411kG, null, i4) : false;
        if ((i4 & 2) != 0) {
            c(true);
        }
        return zP;
    }

    public final void q(int i3, CharSequence charSequence, int i4, View view) {
        if (view != null) {
            this.f4139l = null;
        } else {
            if (i3 > 0) {
                this.f4139l = this.f4130b.getText(i3);
            } else if (charSequence != null) {
                this.f4139l = charSequence;
            }
            if (i4 > 0) {
                AbstractC0677a.b(this.f4129a, i4);
            }
        }
        o(false);
    }

    public final void r() {
        this.f4140m = false;
        if (this.f4141n) {
            this.f4141n = false;
            o(this.f4142o);
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i3) {
        ArrayList arrayList = this.f4133f;
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                i5 = -1;
                break;
            } else if (((MenuItemC0411k) arrayList.get(i5)).f4151b == i3) {
                break;
            } else {
                i5++;
            }
        }
        if (i5 >= 0) {
            int size2 = arrayList.size() - i5;
            while (true) {
                int i6 = i4 + 1;
                if (i4 >= size2 || ((MenuItemC0411k) arrayList.get(i5)).f4151b != i3) {
                    break;
                }
                if (i5 >= 0) {
                    ArrayList arrayList2 = this.f4133f;
                    if (i5 < arrayList2.size()) {
                        arrayList2.remove(i5);
                    }
                }
                i4 = i6;
            }
            o(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i3) {
        ArrayList arrayList = this.f4133f;
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                i4 = -1;
                break;
            } else if (((MenuItemC0411k) arrayList.get(i4)).f4150a == i3) {
                break;
            } else {
                i4++;
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList2 = this.f4133f;
            if (i4 >= arrayList2.size()) {
                return;
            }
            arrayList2.remove(i4);
            o(true);
        }
    }

    public final void s() {
        if (this.f4140m) {
            return;
        }
        this.f4140m = true;
        this.f4141n = false;
        this.f4142o = false;
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i3, boolean z3, boolean z4) {
        ArrayList arrayList = this.f4133f;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            MenuItemC0411k menuItemC0411k = (MenuItemC0411k) arrayList.get(i4);
            if (menuItemC0411k.f4151b == i3) {
                menuItemC0411k.f4171x = (menuItemC0411k.f4171x & (-5)) | (z4 ? 4 : 0);
                menuItemC0411k.setCheckable(z3);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z3) {
        this.f4147t = z3;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i3, boolean z3) {
        ArrayList arrayList = this.f4133f;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            MenuItemC0411k menuItemC0411k = (MenuItemC0411k) arrayList.get(i4);
            if (menuItemC0411k.f4151b == i3) {
                menuItemC0411k.setEnabled(z3);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i3, boolean z3) {
        ArrayList arrayList = this.f4133f;
        int size = arrayList.size();
        boolean z4 = false;
        for (int i4 = 0; i4 < size; i4++) {
            MenuItemC0411k menuItemC0411k = (MenuItemC0411k) arrayList.get(i4);
            if (menuItemC0411k.f4151b == i3) {
                int i5 = menuItemC0411k.f4171x;
                int i6 = (i5 & (-9)) | (z3 ? 0 : 8);
                menuItemC0411k.f4171x = i6;
                if (i5 != i6) {
                    z4 = true;
                }
            }
        }
        if (z4) {
            o(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z3) {
        this.f4131c = z3;
        o(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f4133f.size();
    }

    @Override // android.view.Menu
    public final MenuItem add(int i3) {
        return a(0, 0, 0, this.f4130b.getString(i3));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i3) {
        return addSubMenu(0, 0, 0, this.f4130b.getString(i3));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i3, int i4, int i5, CharSequence charSequence) {
        return a(i3, i4, i5, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i3, int i4, int i5, CharSequence charSequence) {
        MenuItemC0411k menuItemC0411kA = a(i3, i4, i5, charSequence);
        SubMenuC0420t subMenuC0420t = new SubMenuC0420t(this.f4129a, this, menuItemC0411kA);
        menuItemC0411kA.f4163o = subMenuC0420t;
        subMenuC0420t.setHeaderTitle(menuItemC0411kA.e);
        return subMenuC0420t;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i3, int i4, int i5, int i6) {
        return a(i3, i4, i5, this.f4130b.getString(i6));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i3, int i4, int i5, int i6) {
        return addSubMenu(i3, i4, i5, this.f4130b.getString(i6));
    }

    public MenuC0410j j() {
        return this;
    }
}
