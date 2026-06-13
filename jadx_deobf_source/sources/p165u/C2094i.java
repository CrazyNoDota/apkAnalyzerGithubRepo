package p165u;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import p046M0.AbstractC0511a;
import p161t.C2067c;
import p161t.C2068d;
import p178y.C2153g;

/* JADX INFO: renamed from: u.i */
/* JADX INFO: loaded from: classes.dex */
public final class C2094i extends AbstractC0511a {
    /* JADX INFO: renamed from: N */
    public static Font m3947N(FontFamily fontFamily, int i3) {
        FontStyle fontStyle = new FontStyle((i3 & 1) != 0 ? 700 : 400, (i3 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iM3948O = m3948O(fontStyle, font.getStyle());
        for (int i4 = 1; i4 < fontFamily.getSize(); i4++) {
            Font font2 = fontFamily.getFont(i4);
            int iM3948O2 = m3948O(fontStyle, font2.getStyle());
            if (iM3948O2 < iM3948O) {
                font = font2;
                iM3948O = iM3948O2;
            }
        }
        return font;
    }

    /* JADX INFO: renamed from: O */
    public static int m3948O(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // p046M0.AbstractC0511a
    /* JADX INFO: renamed from: f */
    public final Typeface mo1041f(Context context, C2067c c2067c, Resources resources, int i3) {
        try {
            FontFamily.Builder builder = null;
            for (C2068d c2068d : c2067c.f5643a) {
                try {
                    Font fontBuild = new Font.Builder(resources, c2068d.f5649f).setWeight(c2068d.f5645b).setSlant(c2068d.f5646c ? 1 : 0).setTtcIndex(c2068d.f5648e).setFontVariationSettings(c2068d.f5647d).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(m3947N(fontFamilyBuild, i3).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // p046M0.AbstractC0511a
    /* JADX INFO: renamed from: g */
    public final Typeface mo1042g(Context context, C2153g[] c2153gArr, int i3) {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily.Builder builder = null;
            for (C2153g c2153g : c2153gArr) {
                try {
                    parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(c2153g.f5813a, "r", null);
                } catch (IOException unused) {
                }
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                    }
                } else {
                    try {
                        Font fontBuild = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(c2153g.f5815c).setSlant(c2153g.f5816d ? 1 : 0).setTtcIndex(c2153g.f5814b).build();
                        if (builder == null) {
                            builder = new FontFamily.Builder(fontBuild);
                        } else {
                            builder.addFont(fontBuild);
                        }
                    } catch (Throwable th) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                parcelFileDescriptorOpenFileDescriptor.close();
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(m3947N(fontFamilyBuild, i3).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // p046M0.AbstractC0511a
    /* JADX INFO: renamed from: h */
    public final Typeface mo1043h(Context context, InputStream inputStream) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override // p046M0.AbstractC0511a
    /* JADX INFO: renamed from: i */
    public final Typeface mo1044i(Context context, Resources resources, int i3, String str, int i4) {
        try {
            Font fontBuild = new Font.Builder(resources, i3).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // p046M0.AbstractC0511a
    /* JADX INFO: renamed from: q */
    public final C2153g mo1047q(C2153g[] c2153gArr, int i3) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }
}
