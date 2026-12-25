package com.facebook.react.views.text;

import Na.AbstractC1193n;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.AbstractC1735a0;
import com.facebook.react.AbstractC2079l;
import com.facebook.react.AbstractC2082o;
import com.facebook.react.uimanager.L;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p087g1.B;
import p087g1.C;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends L {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final b f30743y = new b(null);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private a f30744x;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f30745a;

        /* JADX INFO: renamed from: com.facebook.react.views.text.n$a$a, reason: collision with other inner class name */
        public static final class C0418a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f30746a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f30747b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f30748c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f30749d;

            public final String a() {
                return this.f30746a;
            }

            public final int b() {
                return this.f30748c;
            }

            public final int c() {
                return this.f30749d;
            }

            public final int d() {
                return this.f30747b;
            }

            public final void e(String str) {
                this.f30746a = str;
            }

            public final void f(int i10) {
                this.f30748c = i10;
            }

            public final void g(int i10) {
                this.f30749d = i10;
            }

            public final void h(int i10) {
                this.f30747b = i10;
            }
        }

        public static final class b implements Comparator {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Spanned f30750q;

            public b(Spanned spanned) {
                this.f30750q = spanned;
            }

            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Pa.a.d(Integer.valueOf(this.f30750q.getSpanStart((ClickableSpan) obj)), Integer.valueOf(this.f30750q.getSpanStart((ClickableSpan) obj2)));
            }
        }

        public a(Spanned spanned) {
            p026bb.n.g(spanned, "text");
            ArrayList arrayList = new ArrayList();
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
            p026bb.n.d(clickableSpanArr);
            if (clickableSpanArr.length > 1) {
                AbstractC1193n.F(clickableSpanArr, new b(spanned));
            }
            int length = clickableSpanArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                ClickableSpan clickableSpan = clickableSpanArr[i10];
                int spanStart = spanned.getSpanStart(clickableSpan);
                int spanEnd = spanned.getSpanEnd(clickableSpan);
                if (spanStart != spanEnd && spanStart >= 0 && spanEnd >= 0 && spanStart <= spanned.length() && spanEnd <= spanned.length()) {
                    C0418a c0418a = new C0418a();
                    c0418a.e(spanned.subSequence(spanStart, spanEnd).toString());
                    c0418a.h(spanStart);
                    c0418a.f(spanEnd);
                    c0418a.g(i10);
                    arrayList.add(c0418a);
                }
            }
            this.f30745a = arrayList;
        }

        public final C0418a a(int i10) {
            for (C0418a c0418a : this.f30745a) {
                if (c0418a.c() == i10) {
                    return c0418a;
                }
            }
            return null;
        }

        public final C0418a b(int i10, int i11) {
            for (C0418a c0418a : this.f30745a) {
                if (c0418a.d() == i10 && c0418a.b() == i11) {
                    return c0418a;
                }
            }
            return null;
        }

        public final int c() {
            return this.f30745a.size();
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(View view, boolean z10, int i10) {
            p026bb.n.g(view, "view");
            AbstractC1735a0.m0(view, new n(view, z10, i10));
        }

        public final void b(View view, boolean z10, int i10) {
            p026bb.n.g(view, "view");
            if (AbstractC1735a0.M(view)) {
                return;
            }
            if (view.getTag(AbstractC2079l.f29598h) == null && view.getTag(AbstractC2079l.f29599i) == null && view.getTag(AbstractC2079l.f29591a) == null && view.getTag(AbstractC2079l.f29612v) == null && view.getTag(AbstractC2079l.f29593c) == null && view.getTag(AbstractC2079l.f29596f) == null && view.getTag(AbstractC2079l.f29584B) == null) {
                return;
            }
            AbstractC1735a0.m0(view, new n(view, z10, i10));
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(View view, boolean z10, int i10) {
        super(view, z10, i10);
        p026bb.n.g(view, "view");
        this.f30744x = (a) X().getTag(AbstractC2079l.f29596f);
    }

    private final Rect m0(a.C0418a c0418a) {
        if (!(X() instanceof TextView) && !(X() instanceof PreparedLayoutTextView)) {
            return new Rect(0, 0, X().getWidth(), X().getHeight());
        }
        Layout layoutO0 = o0();
        if (layoutO0 == null) {
            return new Rect(0, 0, X().getWidth(), X().getHeight());
        }
        int iD = c0418a.d();
        int iB = c0418a.b();
        int lineForOffset = layoutO0.getLineForOffset(iD);
        int lineEnd = layoutO0.getLineEnd(lineForOffset);
        int lineForOffset2 = layoutO0.getLineForOffset(iB);
        int lineEnd2 = layoutO0.getLineEnd(lineForOffset2);
        if (iD > lineEnd || iB > lineEnd2) {
            return null;
        }
        Rect rect = new Rect();
        double primaryHorizontal = layoutO0.getPrimaryHorizontal(iD);
        boolean z10 = lineForOffset != lineForOffset2;
        layoutO0.getLineBounds(lineForOffset, rect);
        int scrollY = X().getScrollY() + X().getPaddingTop();
        rect.top += scrollY;
        rect.bottom += scrollY;
        rect.left = (int) (((double) rect.left) + ((primaryHorizontal + ((double) X().getPaddingLeft())) - ((double) X().getScrollX())));
        if (z10) {
            return new Rect(rect.left, rect.top, rect.right, rect.bottom);
        }
        return new Rect(rect.left, rect.top, (int) layoutO0.getPrimaryHorizontal(iB), rect.bottom);
    }

    private final Layout o0() {
        if (!(X() instanceof PreparedLayoutTextView)) {
            if (!(X() instanceof TextView)) {
                return null;
            }
            View viewX = X();
            p026bb.n.e(viewX, "null cannot be cast to non-null type android.widget.TextView");
            return ((TextView) viewX).getLayout();
        }
        View viewX2 = X();
        p026bb.n.e(viewX2, "null cannot be cast to non-null type com.facebook.react.views.text.PreparedLayoutTextView");
        PreparedLayout preparedLayout = ((PreparedLayoutTextView) viewX2).getPreparedLayout();
        if (preparedLayout != null) {
            return preparedLayout.getLayout();
        }
        return null;
    }

    private final Spanned p0() {
        Layout layout;
        View viewX = X();
        if (viewX instanceof PreparedLayoutTextView) {
            PreparedLayout preparedLayout = ((PreparedLayoutTextView) viewX).getPreparedLayout();
            CharSequence text = (preparedLayout == null || (layout = preparedLayout.getLayout()) == null) ? null : layout.getText();
            if (text instanceof Spanned) {
                return (Spanned) text;
            }
            return null;
        }
        if (viewX instanceof TextView) {
            CharSequence text2 = ((TextView) viewX).getText();
            if (text2 instanceof Spanned) {
                return (Spanned) text2;
            }
        }
        return null;
    }

    @Override // com.facebook.react.uimanager.L, p185n1.a
    protected int B(float f10, float f11) {
        Spanned spannedP0;
        a.C0418a c0418aB;
        a aVar = this.f30744x;
        if (aVar != null && aVar.c() != 0 && ((X() instanceof TextView) || (X() instanceof PreparedLayoutTextView))) {
            float paddingLeft = f10 - X().getPaddingLeft();
            float paddingTop = f11 - X().getPaddingTop();
            float scrollX = paddingLeft + X().getScrollX();
            float scrollY = paddingTop + X().getScrollY();
            Layout layoutO0 = o0();
            if (layoutO0 == null) {
                return Integer.MIN_VALUE;
            }
            int offsetForHorizontal = layoutO0.getOffsetForHorizontal(layoutO0.getLineForVertical((int) scrollY), scrollX);
            ClickableSpan clickableSpan = (ClickableSpan) n0(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            if (clickableSpan != null && (spannedP0 = p0()) != null && (c0418aB = aVar.b(spannedP0.getSpanStart(clickableSpan), spannedP0.getSpanEnd(clickableSpan))) != null) {
                return c0418aB.c();
            }
        }
        return Integer.MIN_VALUE;
    }

    @Override // com.facebook.react.uimanager.L, p185n1.a
    protected void C(List list) {
        p026bb.n.g(list, "virtualViewIds");
        a aVar = this.f30744x;
        if (aVar == null) {
            return;
        }
        int iC = aVar.c();
        for (int i10 = 0; i10 < iC; i10++) {
            list.add(Integer.valueOf(i10));
        }
    }

    @Override // com.facebook.react.uimanager.L, p185n1.a
    protected boolean J(int i10, int i11, Bundle bundle) {
        a.C0418a c0418aA;
        ClickableSpan clickableSpan;
        a aVar = this.f30744x;
        if (aVar == null || aVar == null || (c0418aA = aVar.a(i10)) == null || (clickableSpan = (ClickableSpan) n0(c0418aA.d(), c0418aA.b(), ClickableSpan.class)) == null || i11 != 16) {
            return false;
        }
        clickableSpan.onClick(X());
        return true;
    }

    @Override // com.facebook.react.uimanager.L, p185n1.a
    protected void N(int i10, B b10) {
        p026bb.n.g(b10, "node");
        a aVar = this.f30744x;
        if (aVar == null) {
            b10.y0("");
            b10.q0(new Rect(0, 0, 1, 1));
            return;
        }
        a.C0418a c0418aA = aVar.a(i10);
        if (c0418aA == null) {
            b10.y0("");
            b10.q0(new Rect(0, 0, 1, 1));
            return;
        }
        Rect rectM0 = m0(c0418aA);
        if (rectM0 == null) {
            b10.y0("");
            b10.q0(new Rect(0, 0, 1, 1));
            return;
        }
        b10.y0(c0418aA.a());
        b10.a(16);
        b10.q0(rectM0);
        b10.V0(X().getResources().getString(AbstractC2082o.f29785A));
        b10.u0(L.d.j(L.d.BUTTON));
    }

    @Override // p185n1.a
    protected void O(int i10, boolean z10) {
        a.C0418a c0418aA;
        ClickableSpan clickableSpan;
        a aVar = this.f30744x;
        if (aVar == null || aVar == null || (c0418aA = aVar.a(i10)) == null || (clickableSpan = (ClickableSpan) n0(c0418aA.d(), c0418aA.b(), ClickableSpan.class)) == null) {
            return;
        }
        if ((clickableSpan instanceof A6.f) && (X() instanceof TextView)) {
            A6.f fVar = (A6.f) clickableSpan;
            fVar.b(z10);
            View viewX = X();
            p026bb.n.e(viewX, "null cannot be cast to non-null type android.widget.TextView");
            fVar.a(((TextView) viewX).getHighlightColor());
            X().invalidate();
            return;
        }
        if (X() instanceof PreparedLayoutTextView) {
            if (z10) {
                View viewX2 = X();
                p026bb.n.e(viewX2, "null cannot be cast to non-null type com.facebook.react.views.text.PreparedLayoutTextView");
                ((PreparedLayoutTextView) viewX2).h(c0418aA.d(), c0418aA.b());
            } else {
                View viewX3 = X();
                p026bb.n.e(viewX3, "null cannot be cast to non-null type com.facebook.react.views.text.PreparedLayoutTextView");
                ((PreparedLayoutTextView) viewX3).a();
            }
        }
    }

    @Override // com.facebook.react.uimanager.L, p185n1.a, androidx.core.view.C1734a
    public C b(View view) {
        p026bb.n.g(view, "host");
        if (this.f30744x != null) {
            return l0(view);
        }
        return null;
    }

    @Override // com.facebook.react.uimanager.L, p185n1.a, androidx.core.view.C1734a
    public void g(View view, B b10) {
        p026bb.n.g(view, "host");
        p026bb.n.g(b10, "info");
        super.g(view, b10);
        if (view instanceof PreparedLayoutTextView) {
            b10.d1(((PreparedLayoutTextView) view).getText());
        }
    }

    protected final Object n0(int i10, int i11, Class cls) {
        Spanned spannedP0 = p0();
        if (spannedP0 == null) {
            return null;
        }
        Object[] spans = spannedP0.getSpans(i10, i11, cls);
        p026bb.n.d(spans);
        if (spans.length == 0) {
            return null;
        }
        return spans[0];
    }
}
