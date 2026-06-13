package io.flutter.plugin.editing;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.DynamicLayout;
import android.text.Editable;
import android.text.Layout;
import android.text.Selection;
import android.text.TextPaint;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.InputMethodManager;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import p009C0.C0098d;
import p066R1.C0668o;
import p096b0.C1022o;
import p183z1.C2186g;

/* JADX INFO: renamed from: io.flutter.plugin.editing.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1467c extends BaseInputConnection implements InterfaceC1469e {

    /* JADX INFO: renamed from: a */
    public final C0668o f3951a;

    /* JADX INFO: renamed from: b */
    public final int f3952b;

    /* JADX INFO: renamed from: c */
    public final C2186g f3953c;

    /* JADX INFO: renamed from: d */
    public final C1470f f3954d;

    /* JADX INFO: renamed from: e */
    public final EditorInfo f3955e;

    /* JADX INFO: renamed from: f */
    public ExtractedTextRequest f3956f;

    /* JADX INFO: renamed from: g */
    public boolean f3957g;

    /* JADX INFO: renamed from: h */
    public CursorAnchorInfo.Builder f3958h;

    /* JADX INFO: renamed from: i */
    public final ExtractedText f3959i;

    /* JADX INFO: renamed from: j */
    public final InputMethodManager f3960j;

    /* JADX INFO: renamed from: k */
    public final DynamicLayout f3961k;

    /* JADX INFO: renamed from: l */
    public final C1022o f3962l;

    /* JADX INFO: renamed from: m */
    public final C0098d f3963m;

    /* JADX INFO: renamed from: n */
    public int f3964n;

    public C1467c(C0668o c0668o, int i3, C2186g c2186g, C0098d c0098d, C1470f c1470f, EditorInfo editorInfo) {
        FlutterJNI flutterJNI = new FlutterJNI();
        super(c0668o, true);
        this.f3957g = false;
        this.f3959i = new ExtractedText();
        this.f3964n = 0;
        this.f3951a = c0668o;
        this.f3952b = i3;
        this.f3953c = c2186g;
        this.f3954d = c1470f;
        c1470f.m3099a(this);
        this.f3955e = editorInfo;
        this.f3963m = c0098d;
        this.f3962l = new C1022o(4, flutterJNI);
        this.f3961k = new DynamicLayout(c1470f, new TextPaint(), Integer.MAX_VALUE, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.f3960j = (InputMethodManager) c0668o.getContext().getSystemService("input_method");
    }

    @Override // io.flutter.plugin.editing.InterfaceC1469e
    /* JADX INFO: renamed from: a */
    public final void mo3094a(boolean z3) {
        C1470f c1470f = this.f3954d;
        c1470f.getClass();
        this.f3960j.updateSelection(this.f3951a, Selection.getSelectionStart(c1470f), Selection.getSelectionEnd(c1470f), BaseInputConnection.getComposingSpanStart(c1470f), BaseInputConnection.getComposingSpanEnd(c1470f));
        ExtractedTextRequest extractedTextRequest = this.f3956f;
        InputMethodManager inputMethodManager = this.f3960j;
        C0668o c0668o = this.f3951a;
        if (extractedTextRequest != null) {
            inputMethodManager.updateExtractedText(c0668o, extractedTextRequest.token, m3096c(extractedTextRequest));
        }
        if (this.f3957g) {
            inputMethodManager.updateCursorAnchorInfo(c0668o, m3095b());
        }
    }

    /* JADX INFO: renamed from: b */
    public final CursorAnchorInfo m3095b() {
        CursorAnchorInfo.Builder builder = this.f3958h;
        if (builder == null) {
            this.f3958h = new CursorAnchorInfo.Builder();
        } else {
            builder.reset();
        }
        CursorAnchorInfo.Builder builder2 = this.f3958h;
        C1470f c1470f = this.f3954d;
        c1470f.getClass();
        int selectionStart = Selection.getSelectionStart(c1470f);
        c1470f.getClass();
        builder2.setSelectionRange(selectionStart, Selection.getSelectionEnd(c1470f));
        c1470f.getClass();
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(c1470f);
        c1470f.getClass();
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(c1470f);
        if (composingSpanStart < 0 || composingSpanEnd <= composingSpanStart) {
            this.f3958h.setComposingText(-1, "");
        } else {
            this.f3958h.setComposingText(composingSpanStart, c1470f.toString().subSequence(composingSpanStart, composingSpanEnd));
        }
        return this.f3958h.build();
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        this.f3954d.m3100b();
        this.f3964n++;
        return super.beginBatchEdit();
    }

    /* JADX INFO: renamed from: c */
    public final ExtractedText m3096c(ExtractedTextRequest extractedTextRequest) {
        ExtractedText extractedText = this.f3959i;
        extractedText.startOffset = 0;
        extractedText.partialStartOffset = -1;
        extractedText.partialEndOffset = -1;
        CharSequence string = this.f3954d;
        string.getClass();
        extractedText.selectionStart = Selection.getSelectionStart(string);
        string.getClass();
        extractedText.selectionEnd = Selection.getSelectionEnd(string);
        if (extractedTextRequest == null || (extractedTextRequest.flags & 1) == 0) {
            string = string.toString();
        }
        extractedText.text = string;
        return extractedText;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final void closeConnection() {
        super.closeConnection();
        this.f3954d.m3103e(this);
        while (this.f3964n > 0) {
            endBatchEdit();
            this.f3964n--;
        }
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i3, Bundle bundle) {
        int i4;
        if (Build.VERSION.SDK_INT >= 25 && (i3 & 1) != 0) {
            try {
                inputContentInfo.requestPermission();
                if (inputContentInfo.getDescription().getMimeTypeCount() > 0) {
                    inputContentInfo.requestPermission();
                    Uri contentUri = inputContentInfo.getContentUri();
                    String mimeType = inputContentInfo.getDescription().getMimeType(0);
                    Context context = this.f3951a.getContext();
                    if (contentUri != null) {
                        try {
                            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(contentUri);
                            if (inputStreamOpenInputStream != null) {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                byte[] bArr = new byte[65536];
                                while (true) {
                                    try {
                                        i4 = inputStreamOpenInputStream.read(bArr);
                                    } catch (IOException unused) {
                                        i4 = -1;
                                    }
                                    if (i4 == -1) {
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        HashMap map = new HashMap();
                                        map.put("mimeType", mimeType);
                                        map.put("data", byteArray);
                                        map.put("uri", contentUri.toString());
                                        C2186g c2186g = this.f3953c;
                                        c2186g.getClass();
                                        ((C0098d) c2186g.f5876g).m416G("TextInputClient.performAction", Arrays.asList(Integer.valueOf(this.f3952b), "TextInputAction.commitContent", map), null);
                                        inputContentInfo.releasePermission();
                                        return true;
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i4);
                                }
                            }
                        } catch (FileNotFoundException unused2) {
                            inputContentInfo.releasePermission();
                            return false;
                        }
                    }
                    inputContentInfo.releasePermission();
                }
            } catch (Exception unused3) {
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:164:0x028b, code lost:
    
        r14 = r14 + r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x003f A[ADDED_TO_REGION, EDGE_INSN: B:197:0x003f->B:18:0x003f BREAK  A[LOOP:2: B:63:0x00fe->B:200:?], REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x01ad A[ADDED_TO_REGION, EDGE_INSN: B:207:0x01ad->B:108:0x01ad BREAK  A[LOOP:4: B:143:0x0232->B:210:?], REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0177 A[ADDED_TO_REGION] */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m3097d(boolean r17, boolean r18) {
        /*
            Method dump skipped, instruction units count: 742
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugin.editing.C1467c.m3097d(boolean, boolean):boolean");
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i3, int i4) {
        C1470f c1470f = this.f3954d;
        c1470f.getClass();
        if (Selection.getSelectionStart(c1470f) == -1) {
            return true;
        }
        return super.deleteSurroundingText(i3, i4);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m3098e(boolean z3, boolean z4) {
        C1470f c1470f = this.f3954d;
        int selectionStart = Selection.getSelectionStart(c1470f);
        int selectionEnd = Selection.getSelectionEnd(c1470f);
        boolean z5 = false;
        if (selectionStart < 0 || selectionEnd < 0) {
            return false;
        }
        if (selectionStart == selectionEnd && !z4) {
            z5 = true;
        }
        beginBatchEdit();
        DynamicLayout dynamicLayout = this.f3961k;
        if (z5) {
            if (z3) {
                Selection.moveUp(c1470f, dynamicLayout);
            } else {
                Selection.moveDown(c1470f, dynamicLayout);
            }
            int selectionStart2 = Selection.getSelectionStart(c1470f);
            setSelection(selectionStart2, selectionStart2);
        } else {
            if (z3) {
                Selection.extendUp(c1470f, dynamicLayout);
            } else {
                Selection.extendDown(c1470f, dynamicLayout);
            }
            setSelection(Selection.getSelectionStart(c1470f), Selection.getSelectionEnd(c1470f));
        }
        endBatchEdit();
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        boolean zEndBatchEdit = super.endBatchEdit();
        this.f3964n--;
        this.f3954d.m3101c();
        return zEndBatchEdit;
    }

    @Override // android.view.inputmethod.BaseInputConnection
    public final Editable getEditable() {
        return this.f3954d;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i3) {
        this.f3956f = (i3 & 1) != 0 ? extractedTextRequest : null;
        return m3096c(extractedTextRequest);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i3) {
        beginBatchEdit();
        boolean z3 = true;
        C1470f c1470f = this.f3954d;
        if (i3 == 16908319) {
            setSelection(0, c1470f.length());
        } else {
            C0668o c0668o = this.f3951a;
            if (i3 == 16908320) {
                int selectionStart = Selection.getSelectionStart(c1470f);
                int selectionEnd = Selection.getSelectionEnd(c1470f);
                if (selectionStart != selectionEnd) {
                    int iMin = Math.min(selectionStart, selectionEnd);
                    int iMax = Math.max(selectionStart, selectionEnd);
                    ((ClipboardManager) c0668o.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text label?", c1470f.subSequence(iMin, iMax)));
                    c1470f.delete(iMin, iMax);
                    setSelection(iMin, iMin);
                }
            } else if (i3 == 16908321) {
                int selectionStart2 = Selection.getSelectionStart(c1470f);
                int selectionEnd2 = Selection.getSelectionEnd(c1470f);
                if (selectionStart2 != selectionEnd2) {
                    ((ClipboardManager) c0668o.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text label?", c1470f.subSequence(Math.min(selectionStart2, selectionEnd2), Math.max(selectionStart2, selectionEnd2))));
                }
            } else if (i3 == 16908322) {
                ClipData primaryClip = ((ClipboardManager) c0668o.getContext().getSystemService("clipboard")).getPrimaryClip();
                if (primaryClip != null) {
                    CharSequence charSequenceCoerceToText = primaryClip.getItemAt(0).coerceToText(c0668o.getContext());
                    int iMax2 = Math.max(0, Selection.getSelectionStart(c1470f));
                    int iMax3 = Math.max(0, Selection.getSelectionEnd(c1470f));
                    int iMin2 = Math.min(iMax2, iMax3);
                    int iMax4 = Math.max(iMax2, iMax3);
                    if (iMin2 != iMax4) {
                        c1470f.delete(iMin2, iMax4);
                    }
                    c1470f.insert(iMin2, charSequenceCoerceToText);
                    int length = charSequenceCoerceToText.length() + iMin2;
                    setSelection(length, length);
                }
            } else {
                z3 = false;
            }
        }
        endBatchEdit();
        return z3;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i3) {
        int i4 = this.f3952b;
        C2186g c2186g = this.f3953c;
        if (i3 == 0) {
            c2186g.getClass();
            ((C0098d) c2186g.f5876g).m416G("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i4), "TextInputAction.unspecified"), null);
        } else if (i3 == 1) {
            c2186g.getClass();
            ((C0098d) c2186g.f5876g).m416G("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i4), "TextInputAction.newline"), null);
        } else if (i3 == 2) {
            c2186g.getClass();
            ((C0098d) c2186g.f5876g).m416G("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i4), "TextInputAction.go"), null);
        } else if (i3 == 3) {
            c2186g.getClass();
            ((C0098d) c2186g.f5876g).m416G("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i4), "TextInputAction.search"), null);
        } else if (i3 == 4) {
            c2186g.getClass();
            ((C0098d) c2186g.f5876g).m416G("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i4), "TextInputAction.send"), null);
        } else if (i3 == 5) {
            c2186g.getClass();
            ((C0098d) c2186g.f5876g).m416G("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i4), "TextInputAction.next"), null);
        } else if (i3 != 7) {
            c2186g.getClass();
            ((C0098d) c2186g.f5876g).m416G("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i4), "TextInputAction.done"), null);
        } else {
            c2186g.getClass();
            ((C0098d) c2186g.f5876g).m416G("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i4), "TextInputAction.previous"), null);
        }
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        C2186g c2186g = this.f3953c;
        c2186g.getClass();
        HashMap map = new HashMap();
        map.put("action", str);
        if (bundle != null) {
            HashMap map2 = new HashMap();
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj instanceof byte[]) {
                    map2.put(str2, bundle.getByteArray(str2));
                } else if (obj instanceof Byte) {
                    map2.put(str2, Byte.valueOf(bundle.getByte(str2)));
                } else if (obj instanceof char[]) {
                    map2.put(str2, bundle.getCharArray(str2));
                } else if (obj instanceof Character) {
                    map2.put(str2, Character.valueOf(bundle.getChar(str2)));
                } else if (obj instanceof CharSequence[]) {
                    map2.put(str2, bundle.getCharSequenceArray(str2));
                } else if (obj instanceof CharSequence) {
                    map2.put(str2, bundle.getCharSequence(str2));
                } else if (obj instanceof float[]) {
                    map2.put(str2, bundle.getFloatArray(str2));
                } else if (obj instanceof Float) {
                    map2.put(str2, Float.valueOf(bundle.getFloat(str2)));
                }
            }
            map.put("data", map2);
        }
        ((C0098d) c2186g.f5876g).m416G("TextInputClient.performPrivateCommand", Arrays.asList(Integer.valueOf(this.f3952b), map), null);
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i3) {
        if ((i3 & 1) != 0) {
            this.f3960j.updateCursorAnchorInfo(this.f3951a, m3095b());
        }
        this.f3957g = (i3 & 2) != 0;
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        return this.f3963m.m414D(keyEvent);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i3) {
        beginBatchEdit();
        boolean zCommitText = charSequence.length() == 0 ? super.commitText(charSequence, i3) : super.setComposingText(charSequence, i3);
        endBatchEdit();
        return zCommitText;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean setSelection(int i3, int i4) {
        beginBatchEdit();
        boolean selection = super.setSelection(i3, i4);
        endBatchEdit();
        return selection;
    }
}
