package C0;

import Na.AbstractC1199u;
import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.List;
import p338y0.P0;

/* JADX INFO: loaded from: classes.dex */
public final class A implements InputConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f2282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f2283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private G f2285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2287f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f2288g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f2289h = true;

    public A(G g10, r rVar, boolean z10) {
        this.f2282a = rVar;
        this.f2283b = z10;
        this.f2285d = g10;
    }

    private final void a(n nVar) {
        b();
        try {
            this.f2288g.add(nVar);
        } finally {
            c();
        }
    }

    private final boolean b() {
        this.f2284c++;
        return true;
    }

    private final boolean c() {
        int i10 = this.f2284c - 1;
        this.f2284c = i10;
        if (i10 == 0 && !this.f2288g.isEmpty()) {
            this.f2282a.e(AbstractC1199u.W0(this.f2288g));
            this.f2288g.clear();
        }
        return this.f2284c > 0;
    }

    private final void d(int i10) {
        sendKeyEvent(new KeyEvent(0, i10));
        sendKeyEvent(new KeyEvent(1, i10));
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean beginBatchEdit() {
        boolean z10 = this.f2289h;
        return z10 ? b() : z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean clearMetaKeyStates(int i10) {
        boolean z10 = this.f2289h;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public void closeConnection() {
        this.f2288g.clear();
        this.f2284c = 0;
        this.f2289h = false;
        this.f2282a.b(this);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z10 = this.f2289h;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitContent(InputContentInfo inputContentInfo, int i10, Bundle bundle) {
        boolean z10 = this.f2289h;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z10 = this.f2289h;
        return z10 ? this.f2283b : z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitText(CharSequence charSequence, int i10) {
        boolean z10 = this.f2289h;
        if (z10) {
            a(new C0690a(String.valueOf(charSequence), i10));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i10, int i11) {
        boolean z10 = this.f2289h;
        if (!z10) {
            return z10;
        }
        a(new C0701l(i10, i11));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        boolean z10 = this.f2289h;
        if (!z10) {
            return z10;
        }
        a(new C0702m(i10, i11));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean endBatchEdit() {
        return c();
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean finishComposingText() {
        boolean z10 = this.f2289h;
        if (!z10) {
            return z10;
        }
        a(new o());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public int getCursorCapsMode(int i10) {
        return TextUtils.getCapsMode(this.f2285d.h(), P0.j(this.f2285d.g()), i10);
    }

    @Override // android.view.inputmethod.InputConnection
    public ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i10) {
        boolean z10 = (i10 & 1) != 0;
        this.f2287f = z10;
        if (z10) {
            this.f2286e = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return u.a(this.f2285d);
    }

    @Override // android.view.inputmethod.InputConnection
    public Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getSelectedText(int i10) {
        if (P0.f(this.f2285d.g())) {
            return null;
        }
        return H.a(this.f2285d).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getTextAfterCursor(int i10, int i11) {
        return H.b(this.f2285d, i10).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getTextBeforeCursor(int i10, int i11) {
        return H.c(this.f2285d, i10).toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.inputmethod.InputConnection
    public boolean performContextMenuAction(int i10) {
        boolean z10 = this.f2289h;
        if (z10) {
            z10 = false;
            switch (i10) {
                case R.id.selectAll:
                    a(new D(0, this.f2285d.h().length()));
                    break;
                case R.id.cut:
                    d(277);
                    break;
                case R.id.copy:
                    d(278);
                    break;
                case R.id.paste:
                    d(279);
                    break;
            }
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performEditorAction(int i10) {
        int iA;
        boolean z10 = this.f2289h;
        if (!z10) {
            return z10;
        }
        if (i10 != 0) {
            switch (i10) {
                case 2:
                    iA = p.f2353b.c();
                    break;
                case 3:
                    iA = p.f2353b.g();
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    iA = p.f2353b.h();
                    break;
                case 5:
                    iA = p.f2353b.d();
                    break;
                case 6:
                    iA = p.f2353b.b();
                    break;
                case 7:
                    iA = p.f2353b.f();
                    break;
                default:
                    Log.w("RecordingIC", "IME sends unsupported Editor Action: " + i10);
                    iA = p.f2353b.a();
                    break;
            }
        } else {
            iA = p.f2353b.a();
        }
        this.f2282a.d(iA);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z10 = this.f2289h;
        if (z10) {
            return true;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean reportFullscreenMode(boolean z10) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean requestCursorUpdates(int i10) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14 = this.f2289h;
        if (!z14) {
            return z14;
        }
        boolean z15 = false;
        boolean z16 = (i10 & 1) != 0;
        boolean z17 = (i10 & 2) != 0;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33) {
            boolean z18 = (i10 & 16) != 0;
            boolean z19 = (i10 & 8) != 0;
            boolean z20 = (i10 & 4) != 0;
            if (i11 >= 34 && (i10 & 32) != 0) {
                z15 = true;
            }
            if (z18 || z19 || z20 || z15) {
                z11 = z15;
                z10 = z20;
                z13 = z19;
                z12 = z18;
            } else if (i11 >= 34) {
                z12 = true;
                z13 = true;
                z10 = true;
                z11 = true;
            } else {
                z11 = z15;
                z12 = true;
                z13 = true;
                z10 = true;
            }
        } else {
            z10 = false;
            z11 = false;
            z12 = true;
            z13 = true;
        }
        this.f2282a.c(z16, z17, z12, z13, z10, z11);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z10 = this.f2289h;
        if (!z10) {
            return z10;
        }
        this.f2282a.a(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingRegion(int i10, int i11) {
        boolean z10 = this.f2289h;
        if (z10) {
            a(new B(i10, i11));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingText(CharSequence charSequence, int i10) {
        boolean z10 = this.f2289h;
        if (z10) {
            a(new C(String.valueOf(charSequence), i10));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setSelection(int i10, int i11) {
        boolean z10 = this.f2289h;
        if (!z10) {
            return z10;
        }
        a(new D(i10, i11));
        return true;
    }
}
