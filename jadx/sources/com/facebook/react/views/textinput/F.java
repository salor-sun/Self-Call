package com.facebook.react.views.textinput;

import android.text.Spannable;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.core.view.AbstractC1735a0;
import com.facebook.react.AbstractC2083p;
import com.facebook.react.uimanager.C2113m0;
import com.facebook.react.uimanager.v0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class F extends com.facebook.react.views.text.d implements com.facebook.yoga.o {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final a f30826h0 = new a(null);

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f30827c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private EditText f30828d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private p f30829e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private String f30830f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private String f30831g0;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        G5.b.a("ReactTextInputShadowNode", G5.a.ERROR);
    }

    public /* synthetic */ F(com.facebook.react.views.text.o oVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : oVar);
    }

    private final EditText y1() {
        return new EditText(new androidx.appcompat.view.d(T(), AbstractC2083p.f29834g));
    }

    @Override // com.facebook.react.uimanager.Y
    public void A0(v0 v0Var) {
        p026bb.n.g(v0Var, "uiViewOperationQueue");
        super.A0(v0Var);
        if (this.f30827c0 != -1) {
            Spannable spannableX1 = x1(this, this.f30830f0, false, null);
            p026bb.n.f(spannableX1, "spannedFromShadowNode(...)");
            v0Var.O(N(), new com.facebook.react.views.text.i(spannableX1, this.f30827c0, this.f30688a0, l0(0), l0(1), l0(2), l0(3), this.f30671J, this.f30672K, this.f30674M));
        }
    }

    @Override // com.facebook.yoga.o
    public long D(com.facebook.yoga.r rVar, float f10, com.facebook.yoga.p pVar, float f11, com.facebook.yoga.p pVar2) {
        p026bb.n.g(rVar, "node");
        p026bb.n.g(pVar, "widthMode");
        p026bb.n.g(pVar2, "heightMode");
        EditText editText = this.f30828d0;
        if (editText == null) {
            throw new IllegalStateException("Required value was null.");
        }
        p pVar3 = this.f30829e0;
        if (pVar3 == null) {
            editText.setTextSize(0, this.f30663B.c());
            int i10 = this.f30670I;
            if (i10 != -1) {
                editText.setLines(i10);
            }
            int breakStrategy = editText.getBreakStrategy();
            int i11 = this.f30672K;
            if (breakStrategy != i11) {
                editText.setBreakStrategy(i11);
            }
        } else if (pVar3 != null) {
            pVar3.a(editText);
        }
        editText.setHint(this.f30831g0);
        editText.measure(com.facebook.react.views.view.c.a(f10, pVar), com.facebook.react.views.view.c.a(f11, pVar2));
        return com.facebook.yoga.q.b(editText.getMeasuredWidth(), editText.getMeasuredHeight());
    }

    @Override // com.facebook.react.uimanager.Y, com.facebook.react.uimanager.X
    public void l(int i10, float f10) {
        super.l(i10, f10);
        y0();
    }

    @Override // com.facebook.react.uimanager.Y, com.facebook.react.uimanager.X
    public void r(C2113m0 c2113m0) {
        p026bb.n.g(c2113m0, "themedContext");
        super.r(c2113m0);
        EditText editTextY1 = y1();
        K0(4, AbstractC1735a0.E(editTextY1));
        K0(1, editTextY1.getPaddingTop());
        K0(5, AbstractC1735a0.D(editTextY1));
        K0(3, editTextY1.getPaddingBottom());
        this.f30828d0 = editTextY1;
        editTextY1.setPadding(0, 0, 0, 0);
        EditText editText = this.f30828d0;
        if (editText != null) {
            editText.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        }
    }

    @p162l6.a(name = "mostRecentEventCount")
    public final void setMostRecentEventCount(int i10) {
        this.f30827c0 = i10;
    }

    @p162l6.a(name = "placeholder")
    public final void setPlaceholder(String str) {
        this.f30831g0 = str;
        y0();
    }

    @p162l6.a(name = "text")
    public final void setText(String str) {
        this.f30830f0 = str;
        y0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002a, code lost:
    
        if (r4.equals("simple") == false) goto L21;
     */
    @Override // com.facebook.react.views.text.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setTextBreakStrategy(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L52
            int r1 = r4.hashCode()
            r2 = -1924829944(0xffffffff8d456d08, float:-6.0836553E-31)
            if (r1 == r2) goto L2d
            r2 = -902286926(0xffffffffca3831b2, float:-3017836.5)
            if (r1 == r2) goto L24
            r2 = 336871677(0x141440fd, float:7.484907E-27)
            if (r1 == r2) goto L17
            goto L35
        L17:
            java.lang.String r1 = "highQuality"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L20
            goto L35
        L20:
            r4 = 1
            r3.f30672K = r4
            return
        L24:
            java.lang.String r1 = "simple"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L52
            goto L35
        L2d:
            java.lang.String r1 = "balanced"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L4e
        L35:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Invalid textBreakStrategy: "
            r1.append(r2)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            java.lang.String r1 = "ReactNative"
            p146k4.a.I(r1, r4)
            r3.f30672K = r0
            return
        L4e:
            r4 = 2
            r3.f30672K = r4
            return
        L52:
            r3.f30672K = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.textinput.F.setTextBreakStrategy(java.lang.String):void");
    }

    @Override // com.facebook.react.uimanager.Y, com.facebook.react.uimanager.X
    public void u(Object obj) {
        p026bb.n.g(obj, "data");
        A5.a.a(obj instanceof p);
        this.f30829e0 = (p) obj;
        J();
    }

    @Override // com.facebook.react.uimanager.Y
    public boolean v0() {
        return true;
    }

    @Override // com.facebook.react.uimanager.Y
    public boolean w0() {
        return true;
    }

    public F(com.facebook.react.views.text.o oVar) {
        super(oVar);
        this.f30827c0 = -1;
        this.f30672K = 1;
        Y0(this);
    }
}
