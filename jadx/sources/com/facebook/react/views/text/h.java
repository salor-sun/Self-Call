package com.facebook.react.views.text;

import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.C2113m0;
import com.facebook.react.uimanager.G;
import com.facebook.react.uimanager.J;
import com.facebook.react.uimanager.X;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.uimanager.v0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.AbstractC1945c;

/* JADX INFO: loaded from: classes2.dex */
public class h extends d {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final a f30713g0 = new a(null);

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final TextPaint f30714h0 = new TextPaint(1);

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private Spannable f30715c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f30716d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private final com.facebook.yoga.o f30717e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final com.facebook.yoga.b f30718f0;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public h(o oVar) {
        super(oVar);
        this.f30717e0 = new com.facebook.yoga.o() { // from class: com.facebook.react.views.text.f
            @Override // com.facebook.yoga.o
            public final long D(com.facebook.yoga.r rVar, float f10, com.facebook.yoga.p pVar, float f11, com.facebook.yoga.p pVar2) {
                return h.E1(this.f30691a, rVar, f10, pVar, f11, pVar2);
            }
        };
        this.f30718f0 = new com.facebook.yoga.b() { // from class: com.facebook.react.views.text.g
            @Override // com.facebook.yoga.b
            public final float a(com.facebook.yoga.r rVar, float f10, float f11) {
                return h.C1(this.f30712a, rVar, f10, f11);
            }
        };
        B1();
    }

    private final int A1() {
        int i10 = this.f30671J;
        if (getLayoutDirection() == com.facebook.yoga.h.RTL) {
            if (i10 == 3) {
                return 5;
            }
            if (i10 == 5) {
                return 3;
            }
        }
        return i10;
    }

    private final void B1() {
        if (Q()) {
            return;
        }
        Y0(this.f30717e0);
        G0(this.f30718f0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float C1(h hVar, com.facebook.yoga.r rVar, float f10, float f11) {
        Spannable spannable = hVar.f30715c0;
        if (spannable == null) {
            throw new IllegalStateException("Spannable element has not been prepared in onBeforeLayout");
        }
        Layout layoutD1 = hVar.D1(spannable, f10, com.facebook.yoga.p.EXACTLY);
        return layoutD1.getLineBaseline(layoutD1.getLineCount() - 1);
    }

    private final Layout D1(Spannable spannable, float f10, com.facebook.yoga.p pVar) {
        Layout.Alignment alignment;
        float fCeil = f10;
        TextPaint textPaint = f30714h0;
        textPaint.setTextSize(this.f30663B.c());
        BoringLayout.Metrics metricsIsBoring = BoringLayout.isBoring(spannable, textPaint);
        float desiredWidth = metricsIsBoring == null ? Layout.getDesiredWidth(spannable, textPaint) : Float.NaN;
        boolean z10 = pVar == com.facebook.yoga.p.UNDEFINED || fCeil < 0.0f;
        int iA1 = A1();
        if (iA1 != 1) {
            alignment = (iA1 == 3 || iA1 != 5) ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
        } else {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        if (metricsIsBoring == null && (z10 || (!com.facebook.yoga.g.a(desiredWidth) && desiredWidth <= fCeil))) {
            StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(spannable, 0, spannable.length(), textPaint, (int) Math.ceil(desiredWidth)).setAlignment(alignment).setLineSpacing(0.0f, 1.0f).setIncludePad(this.f30681T).setBreakStrategy(this.f30672K).setHyphenationFrequency(this.f30673L);
            p026bb.n.f(hyphenationFrequency, "setHyphenationFrequency(...)");
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 26) {
                hyphenationFrequency.setJustificationMode(this.f30674M);
            }
            if (i10 >= 28) {
                hyphenationFrequency.setUseLineSpacingFromFallbacks(true);
            }
            StaticLayout staticLayoutBuild = hyphenationFrequency.build();
            p026bb.n.f(staticLayoutBuild, "build(...)");
            return staticLayoutBuild;
        }
        if (metricsIsBoring != null && (z10 || metricsIsBoring.width <= fCeil)) {
            BoringLayout boringLayoutMake = BoringLayout.make(spannable, textPaint, (int) Math.max(metricsIsBoring.width, 0.0d), alignment, 1.0f, 0.0f, metricsIsBoring, this.f30681T);
            p026bb.n.f(boringLayoutMake, "make(...)");
            return boringLayoutMake;
        }
        Layout.Alignment alignment2 = alignment;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 > 29) {
            fCeil = (float) Math.ceil(fCeil);
        }
        StaticLayout.Builder hyphenationFrequency2 = StaticLayout.Builder.obtain(spannable, 0, spannable.length(), textPaint, (int) fCeil).setAlignment(alignment2).setLineSpacing(0.0f, 1.0f).setIncludePad(this.f30681T).setBreakStrategy(this.f30672K).setHyphenationFrequency(this.f30673L);
        p026bb.n.f(hyphenationFrequency2, "setHyphenationFrequency(...)");
        if (i11 >= 26) {
            hyphenationFrequency2.setJustificationMode(this.f30674M);
        }
        if (i11 >= 28) {
            hyphenationFrequency2.setUseLineSpacingFromFallbacks(true);
        }
        StaticLayout staticLayoutBuild2 = hyphenationFrequency2.build();
        p026bb.n.f(staticLayoutBuild2, "build(...)");
        return staticLayoutBuild2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:61:0x0163  */
    public static final long E1(h hVar, com.facebook.yoga.r rVar, float f10, com.facebook.yoga.p pVar, float f11, com.facebook.yoga.p pVar2) {
        float lineBottom;
        float fCeil = f10;
        Spannable spannable = hVar.f30715c0;
        if (spannable == null) {
            throw new IllegalArgumentException("Spannable element has not been prepared in onBeforeLayout");
        }
        p026bb.n.d(pVar);
        Layout layoutD1 = hVar.D1(spannable, fCeil, pVar);
        int i10 = 0;
        int i11 = 1;
        if (hVar.f30682U) {
            int iC = hVar.f30663B.c();
            int iC2 = hVar.f30663B.c();
            float f12 = iC;
            int iMax = (int) Math.max(hVar.f30683V * f12, J.i(4.0f));
            for (int i12 = -1; iC2 > iMax && ((hVar.f30670I != i12 && layoutD1.getLineCount() > hVar.f30670I) || (pVar2 != com.facebook.yoga.p.UNDEFINED && layoutD1.getHeight() > f11)); i12 = -1) {
                iC2 -= Math.max(i11, (int) J.i(1.0f));
                float f13 = iC2 / f12;
                Iterator itA = AbstractC1945c.a((A6.d[]) spannable.getSpans(i10, spannable.length(), A6.d.class));
                while (itA.hasNext()) {
                    A6.d dVar = (A6.d) itA.next();
                    spannable.setSpan(new A6.d((int) Math.max(dVar.getSize() * f13, iMax)), spannable.getSpanStart(dVar), spannable.getSpanEnd(dVar), spannable.getSpanFlags(dVar));
                    spannable.removeSpan(dVar);
                    i11 = i11;
                    iC2 = iC2;
                }
                layoutD1 = hVar.D1(spannable, fCeil, pVar);
                i10 = 0;
            }
        }
        if (hVar.f30716d0) {
            C2113m0 c2113m0T = hVar.T();
            p026bb.n.d(c2113m0T);
            WritableArray writableArrayA = b.a(spannable, layoutD1, c2113m0T);
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putArray("lines", writableArrayA);
            p026bb.n.f(writableMapCreateMap, "apply(...)");
            if (c2113m0T.hasActiveReactInstance()) {
                ((RCTEventEmitter) c2113m0T.getJSModule(RCTEventEmitter.class)).receiveEvent(hVar.N(), "topTextLayout", writableMapCreateMap);
            } else {
                ReactSoftExceptionLogger.logSoftException("ReactTextShadowNode", new ReactNoCrashSoftException("Cannot get RCTEventEmitter, no CatalystInstance"));
            }
        }
        int i13 = hVar.f30670I;
        int lineCount = i13 == -1 ? layoutD1.getLineCount() : (int) Math.min(i13, layoutD1.getLineCount());
        if (pVar != com.facebook.yoga.p.EXACTLY) {
            float f14 = 0.0f;
            for (int i14 = 0; i14 < lineCount; i14++) {
                float lineWidth = (spannable.length() <= 0 || spannable.charAt(layoutD1.getLineEnd(i14) + (-1)) != '\n') ? layoutD1.getLineWidth(i14) : layoutD1.getLineMax(i14);
                if (lineWidth > f14) {
                    f14 = lineWidth;
                }
            }
            if (pVar != com.facebook.yoga.p.AT_MOST || f14 <= fCeil) {
                fCeil = f14;
            }
        }
        if (Build.VERSION.SDK_INT > 29) {
            fCeil = (float) Math.ceil(fCeil);
        }
        if (pVar2 != com.facebook.yoga.p.EXACTLY) {
            lineBottom = layoutD1.getLineBottom(lineCount - 1);
            if (pVar2 == com.facebook.yoga.p.AT_MOST && lineBottom > f11) {
                lineBottom = f11;
            }
        } else {
            lineBottom = f11;
        }
        return com.facebook.yoga.q.a(fCeil, lineBottom);
    }

    @Override // com.facebook.react.uimanager.Y
    public void A0(v0 v0Var) {
        p026bb.n.g(v0Var, "uiViewOperationQueue");
        super.A0(v0Var);
        Spannable spannable = this.f30715c0;
        if (spannable == null) {
            return;
        }
        v0Var.O(N(), new i(spannable, -1, this.f30688a0, l0(4), l0(1), l0(5), l0(3), A1(), this.f30672K, this.f30674M));
    }

    @Override // com.facebook.react.uimanager.Y, com.facebook.react.uimanager.X
    public Iterable M() {
        Map map = this.f30689b0;
        if (map == null || map.isEmpty()) {
            return null;
        }
        Spannable spannable = this.f30715c0;
        if (spannable == null) {
            throw new IllegalStateException("Spannable element has not been prepared in onBeforeLayout");
        }
        A6.q[] qVarArr = (A6.q[]) spannable.getSpans(0, spannable.length(), A6.q.class);
        ArrayList arrayList = new ArrayList();
        Iterator itA = AbstractC1945c.a(qVarArr);
        while (itA.hasNext()) {
            A6.q qVar = (A6.q) itA.next();
            Map map2 = this.f30689b0;
            X x10 = map2 != null ? (X) map2.get(Integer.valueOf(qVar.b())) : null;
            if (x10 == null) {
                throw new IllegalStateException("Child is null");
            }
            x10.P();
            arrayList.add(x10);
        }
        return arrayList;
    }

    @Override // com.facebook.react.uimanager.Y, com.facebook.react.uimanager.X
    public void a0(G g10) {
        p026bb.n.g(g10, "nativeViewHierarchyOptimizer");
        this.f30715c0 = x1(this, null, true, g10);
        y0();
    }

    @Override // com.facebook.react.uimanager.Y
    public boolean p0() {
        return true;
    }

    @p162l6.a(name = "onTextLayout")
    public final void setShouldNotifyOnTextLayout(boolean z10) {
        this.f30716d0 = z10;
    }

    @Override // com.facebook.react.uimanager.Y
    public boolean v0() {
        return false;
    }

    @Override // com.facebook.react.uimanager.Y
    public void y0() {
        super.y0();
        super.J();
    }
}
