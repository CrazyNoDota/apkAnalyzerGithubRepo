package p024G0;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.preference.EditTextPreference;
import androidx.preference.Preference;
import com.google.firebase.components.ComponentRegistrar;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import kz.oigroup.sapar.R;
import p001A0.InterfaceC0001a;
import p003A2.AbstractC0011i;
import p033I1.C0271C;
import p033I1.C0294g;
import p045M.C0510k;
import p047M1.C0515c;
import p060Q.InterfaceC0619a;
import p064R.InterfaceC0637e;
import p067R2.C0680a;
import p067R2.C0681b;
import p067R2.C0691l;
import p070S2.AbstractC0714b;
import p098b2.C1024a;
import p098b2.InterfaceC1036m;
import p123i2.C1427b;
import p130k1.InterfaceC1716k;
import p149p1.C1925a;

/* JADX INFO: renamed from: G0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0214f implements InterfaceC0001a, InterfaceC0619a, InterfaceC0637e, InterfaceC1036m, InterfaceC1716k {

    /* JADX INFO: renamed from: g */
    public static C0214f f405g;

    /* JADX INFO: renamed from: h */
    public static C0214f f406h;

    /* JADX INFO: renamed from: i */
    public static C0214f f407i;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f408f;

    public /* synthetic */ C0214f(int i3) {
        this.f408f = i3;
    }

    /* JADX INFO: renamed from: e */
    public static void m611e(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static C1024a m612j(Context context, String[] strArr, String str, C0271C c0271c) {
        String[] strArrM616o = m616o(context);
        int length = strArrM616o.length;
        int i3 = 0;
        while (true) {
            ZipFile zipFile = null;
            if (i3 >= length) {
                return null;
            }
            String str2 = strArrM616o[i3];
            int i4 = 0;
            while (true) {
                int i5 = i4 + 1;
                if (i4 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i4 = i5;
                }
            }
            if (zipFile != null) {
                int i6 = 0;
                while (true) {
                    int i7 = i6 + 1;
                    if (i6 < 5) {
                        for (String str3 : strArr) {
                            StringBuilder sb = new StringBuilder("lib");
                            char c3 = File.separatorChar;
                            sb.append(c3);
                            sb.append(str3);
                            sb.append(c3);
                            sb.append(str);
                            String string = sb.toString();
                            c0271c.m693i("Looking for %s in APK %s...", string, str2);
                            ZipEntry entry = zipFile.getEntry(string);
                            if (entry != null) {
                                C1024a c1024a = new C1024a(14, false);
                                c1024a.f2902g = zipFile;
                                c1024a.f2903h = entry;
                                return c1024a;
                            }
                        }
                        i6 = i7;
                    } else {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: k */
    public static C0691l m613k(String str, boolean z3) {
        AbstractC0011i.m26e(str, "<this>");
        C0681b c0681b = AbstractC0714b.f1736a;
        C0680a c0680a = new C0680a();
        c0680a.m1274p(str);
        return AbstractC0714b.m1341d(c0680a, z3);
    }

    /* JADX INFO: renamed from: l */
    public static C0691l m614l(File file) {
        String str = C0691l.f1661g;
        String string = file.toString();
        AbstractC0011i.m25d(string, "toString()");
        return m613k(string, false);
    }

    /* JADX INFO: renamed from: m */
    public static String[] m615m(Context context, String str) {
        StringBuilder sb = new StringBuilder("lib");
        char c3 = File.separatorChar;
        sb.append(c3);
        sb.append("([^\\");
        sb.append(c3);
        sb.append("]*)");
        sb.append(c3);
        sb.append(str);
        Pattern patternCompile = Pattern.compile(sb.toString());
        HashSet hashSet = new HashSet();
        for (String str2 : m616o(context)) {
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = new ZipFile(new File(str2), 1).entries();
                while (enumerationEntries.hasMoreElements()) {
                    Matcher matcher = patternCompile.matcher(enumerationEntries.nextElement().getName());
                    if (matcher.matches()) {
                        hashSet.add(matcher.group(1));
                    }
                }
            } catch (IOException unused) {
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    /* JADX INFO: renamed from: o */
    public static String[] m616o(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null || strArr.length == 0) {
            return new String[]{applicationInfo.sourceDir};
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = applicationInfo.sourceDir;
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        return strArr2;
    }

    @Override // p001A0.InterfaceC0001a
    /* JADX INFO: renamed from: a */
    public long mo0a() {
        return System.currentTimeMillis();
    }

    @Override // p130k1.InterfaceC1716k
    /* JADX INFO: renamed from: b */
    public Object mo491b(String str, Provider provider) {
        switch (this.f408f) {
            case 14:
                return provider == null ? KeyAgreement.getInstance(str) : KeyAgreement.getInstance(str, provider);
            default:
                return provider == null ? Mac.getInstance(str) : Mac.getInstance(str, provider);
        }
    }

    @Override // p064R.InterfaceC0637e
    /* JADX INFO: renamed from: c */
    public void mo492c(int i3, Serializable serializable) {
        String str;
        switch (i3) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "RESULT_IO_EXCEPTION";
                break;
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i3 == 6 || i3 == 7 || i3 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    @Override // p060Q.InterfaceC0619a
    /* JADX INFO: renamed from: d */
    public CharSequence mo617d(Preference preference) {
        EditTextPreference editTextPreference = (EditTextPreference) preference;
        editTextPreference.getClass();
        if (TextUtils.isEmpty(null)) {
            return editTextPreference.f2729f.getString(R.string.not_set);
        }
        return null;
    }

    @Override // p064R.InterfaceC0637e
    /* JADX INFO: renamed from: f */
    public void mo494f() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    /* JADX INFO: renamed from: g */
    public String m618g(List list) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(list);
            objectOutputStream.flush();
            return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // p098b2.InterfaceC1036m
    /* JADX INFO: renamed from: h */
    public void mo385h(C1024a c1024a, C0515c c0515c) {
        c0515c.mo1061b(null);
    }

    /* JADX INFO: renamed from: i */
    public void m619i(C1427b c1427b) {
        switch (this.f408f) {
            case 12:
                Log.e("IN_APP_PURCHASE", "userSelectedalternativeBilling handler error: " + c1427b);
                break;
            default:
                Log.e("IN_APP_PURCHASE", "onPurchaseUpdated handler error: " + c1427b);
                break;
        }
    }

    /* JADX INFO: renamed from: n */
    public List m620n(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (C1925a c1925a : componentRegistrar.getComponents()) {
            String str = c1925a.f5361a;
            if (str != null) {
                C0294g c0294g = new C0294g(str, 3, c1925a);
                c1925a = new C1925a(str, c1925a.f5362b, c1925a.f5363c, c1925a.f5364d, c1925a.f5365e, c0294g, c1925a.f5367g);
            }
            arrayList.add(c1925a);
        }
        return arrayList;
    }
}
