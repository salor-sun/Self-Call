package com.facebook.react.views.text;

import Na.AbstractC1199u;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.C1734a;
import com.facebook.react.uimanager.C2088a;
import com.facebook.react.uimanager.P;
import com.swmansion.reanimated.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.AbstractC1945c;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\r\n\u0002\b\u0005\b\u0001\u0018\u0000 ]2\u00020\u00012\u00020\u0002:\u0003$\u0012\u0010B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ5\u0010\u0010\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\tJ\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J7\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\"\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0007¢\u0006\u0004\b$\u0010\tJ\u0017\u0010'\u001a\u00020\u00192\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00192\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b)\u0010(J)\u0010.\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u000b2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00192\u0006\u0010&\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0019H\u0016¢\u0006\u0004\b3\u00104J\u001f\u00108\u001a\u00020\u000b2\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u000205H\u0016¢\u0006\u0004\b8\u00109R\u001c\u0010>\u001a\b\u0012\u0004\u0012\u00020;0:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010A\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010@R.\u0010J\u001a\u0004\u0018\u00010B2\b\u0010C\u001a\u0004\u0018\u00010B8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR*\u0010Q\u001a\u00020K2\u0006\u0010C\u001a\u00020K8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR$\u0010X\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u0013\u0010\\\u001a\u0004\u0018\u00010Y8G¢\u0006\u0006\u001a\u0004\bZ\u0010[¨\u0006^"}, d2 = {"Lcom/facebook/react/views/text/PreparedLayoutTextView;", "Landroid/view/ViewGroup;", "Lcom/facebook/react/uimanager/P;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "LMa/D;", "f", "()V", "T", "", "x", "y", "Ljava/lang/Class;", "clazz", "b", "(IILjava/lang/Class;)Ljava/lang/Object;", "c", "(II)I", "g", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "", "changed", "l", "t", "r", "onLayout", "(ZIIII)V", "start", "end", "h", "(II)V", "a", "Landroid/view/MotionEvent;", "event", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "dispatchHoverEvent", "gainFocus", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "onFocusChanged", "(ZILandroid/graphics/Rect;)V", "Landroid/view/KeyEvent;", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "hasOverlappingRendering", "()Z", "", "touchX", "touchY", "d", "(FF)I", "", "Landroid/text/style/ClickableSpan;", "q", "Ljava/util/List;", "clickableSpans", "Lcom/facebook/react/views/text/PreparedLayoutTextView$c;", "Lcom/facebook/react/views/text/PreparedLayoutTextView$c;", "selection", "Lcom/facebook/react/views/text/PreparedLayout;", "value", "s", "Lcom/facebook/react/views/text/PreparedLayout;", "getPreparedLayout", "()Lcom/facebook/react/views/text/PreparedLayout;", "setPreparedLayout", "(Lcom/facebook/react/views/text/PreparedLayout;)V", "preparedLayout", "Ls6/q;", "Ls6/q;", "getOverflow", "()Ls6/q;", "setOverflow", "(Ls6/q;)V", "overflow", "u", "Ljava/lang/Integer;", "getSelectionColor", "()Ljava/lang/Integer;", "setSelectionColor", "(Ljava/lang/Integer;)V", "selectionColor", "", "getText", "()Ljava/lang/CharSequence;", "text", "v", "ReactAndroid_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class PreparedLayoutTextView extends ViewGroup implements P {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final b f30647v = new b(null);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Paint f30648w = new Paint();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private List clickableSpans;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private c selection;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private PreparedLayout preparedLayout;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private p260s6.q overflow;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private Integer selectionColor;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f30654a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static List f30655b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static List f30656c;

        private a() {
        }

        public final void a(Layout layout, Canvas canvas, Path path, Paint paint) {
            p026bb.n.g(layout, "layout");
            p026bb.n.g(canvas, "canvas");
            if (path != null) {
                if (f30655b == null) {
                    f30655b = new ArrayList();
                }
                if (f30656c == null) {
                    f30656c = new ArrayList();
                }
            }
            layout.draw(canvas, f30655b, f30656c, path, paint, 0);
        }
    }

    private static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List b(CharSequence charSequence) {
            if (!(charSequence instanceof Spanned)) {
                return AbstractC1199u.l();
            }
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            while (i10 < charSequence.length()) {
                Spanned spanned = (Spanned) charSequence;
                int iNextSpanTransition = spanned.nextSpanTransition(i10, charSequence.length(), ClickableSpan.class);
                Object[] spans = spanned.getSpans(i10, iNextSpanTransition, ClickableSpan.class);
                p026bb.n.f(spans, "getSpans(...)");
                AbstractC1199u.D(arrayList, spans);
                i10 = iNextSpanTransition;
            }
            return arrayList;
        }

        private b() {
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f30657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f30658b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Path f30659c;

        public c(int i10, int i11, Path path) {
            p026bb.n.g(path, "path");
            this.f30657a = i10;
            this.f30658b = i11;
            this.f30659c = path;
        }

        public final int a() {
            return this.f30658b;
        }

        public final Path b() {
            return this.f30659c;
        }

        public final int c() {
            return this.f30657a;
        }

        public final void d(int i10) {
            this.f30658b = i10;
        }

        public final void e(int i10) {
            this.f30657a = i10;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreparedLayoutTextView(Context context) {
        super(context);
        p026bb.n.g(context, "context");
        this.clickableSpans = AbstractC1199u.l();
        this.overflow = p260s6.q.HIDDEN;
        f();
        setWillNotDraw(false);
    }

    private final Object b(int x10, int y10, Class clazz) {
        int iC = c(x10, y10);
        if (iC < 0) {
            return null;
        }
        CharSequence text = getText();
        Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
        if (spanned == null) {
            return null;
        }
        Object[] spans = spanned.getSpans(iC, iC, clazz);
        p026bb.n.d(spans);
        if (spans.length == 0) {
            return null;
        }
        if (spans.length > 2) {
            throw new IllegalStateException("Check failed.");
        }
        Iterator itA = AbstractC1945c.a(spans);
        while (itA.hasNext()) {
            Object next = itA.next();
            int spanFlags = spanned.getSpanFlags(next);
            int i10 = spanFlags & 18;
            int spanStart = (i10 == 0 && (spanFlags & 17) == 0) ? spanned.getSpanStart(next) + 1 : spanned.getSpanStart(next);
            int spanEnd = (i10 == 0 && (spanFlags & 34) == 0) ? spanned.getSpanEnd(next) - 1 : spanned.getSpanEnd(next);
            if (iC >= spanStart && iC <= spanEnd) {
                return next;
            }
        }
        return null;
    }

    private final int c(int x10, int y10) {
        Layout layout;
        float paragraphRight;
        float lineLeft;
        int paddingLeft = x10 - getPaddingLeft();
        int paddingTop = getPaddingTop();
        PreparedLayout preparedLayout = this.preparedLayout;
        int iC = y10 - (paddingTop + (preparedLayout != null ? p055db.a.c(preparedLayout.getVerticalOffset()) : 0));
        PreparedLayout preparedLayout2 = this.preparedLayout;
        if (preparedLayout2 != null && (layout = preparedLayout2.getLayout()) != null) {
            int lineForVertical = layout.getLineForVertical(iC);
            if (layout.getAlignment() == Layout.Alignment.ALIGN_CENTER) {
                lineLeft = layout.getLineLeft(lineForVertical);
                paragraphRight = layout.getLineRight(lineForVertical);
            } else {
                boolean z10 = layout.getParagraphDirection(lineForVertical) == -1;
                float width = z10 ? layout.getWidth() - layout.getLineMax(lineForVertical) : layout.getParagraphLeft(lineForVertical);
                paragraphRight = z10 ? layout.getParagraphRight(lineForVertical) : layout.getLineMax(lineForVertical);
                lineLeft = width;
            }
            float f10 = paddingLeft;
            if (f10 >= lineLeft && f10 <= paragraphRight) {
                try {
                    return layout.getOffsetForHorizontal(lineForVertical, f10);
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            }
        }
        return -1;
    }

    private final void f() {
        this.clickableSpans = AbstractC1199u.l();
        this.selection = null;
        setPreparedLayout(null);
    }

    public final void a() {
        this.selection = null;
        invalidate();
    }

    @Override // com.facebook.react.uimanager.P
    public int d(float touchX, float touchY) {
        A6.k kVar = (A6.k) b(p055db.a.c(touchX), p055db.a.c(touchY), A6.k.class);
        return kVar != null ? kVar.a() : getId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchHoverEvent(MotionEvent event) {
        p026bb.n.g(event, "event");
        return super.dispatchHoverEvent(event);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent event) {
        p026bb.n.g(event, "event");
        C1734a c1734aL = AbstractC1735a0.l(this);
        return ((c1734aL instanceof n) && ((n) c1734aL).w(event)) || super.dispatchKeyEvent(event);
    }

    public final void g() {
        f();
        C2088a.n(this);
        setOverflow(p260s6.q.HIDDEN);
    }

    public final p260s6.q getOverflow() {
        return this.overflow;
    }

    public final PreparedLayout getPreparedLayout() {
        return this.preparedLayout;
    }

    public final Integer getSelectionColor() {
        return this.selectionColor;
    }

    public final CharSequence getText() {
        Layout layout;
        PreparedLayout preparedLayout = this.preparedLayout;
        if (preparedLayout == null || (layout = preparedLayout.getLayout()) == null) {
            return null;
        }
        return layout.getText();
    }

    public final void h(int start, int end) {
        PreparedLayout preparedLayout = this.preparedLayout;
        if (preparedLayout == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Layout layout = preparedLayout.getLayout();
        if (start < 0 || end > layout.getText().length() || start >= end) {
            throw new IllegalArgumentException("setSelection start and end are not in valid range. start: " + start + ", end: " + end + ", text length: " + layout.getText().length());
        }
        c cVar = this.selection;
        if (cVar == null) {
            Path path = new Path();
            layout.getSelectionPath(start, end, path);
            this.selection = new c(start, end, path);
        } else {
            cVar.e(start);
            cVar.d(end);
            layout.getSelectionPath(start, end, cVar.b());
        }
        invalidate();
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int iC;
        p026bb.n.g(canvas, "canvas");
        if (this.overflow != p260s6.q.VISIBLE) {
            C2088a.a(this, canvas);
        }
        super.onDraw(canvas);
        float paddingLeft = getPaddingLeft();
        float paddingTop = getPaddingTop();
        PreparedLayout preparedLayout = this.preparedLayout;
        canvas.translate(paddingLeft, paddingTop + (preparedLayout != null ? preparedLayout.getVerticalOffset() : 0.0f));
        PreparedLayout preparedLayout2 = this.preparedLayout;
        Layout layout = preparedLayout2 != null ? preparedLayout2.getLayout() : null;
        if (layout != null) {
            if (this.selection != null) {
                Paint paint = f30648w;
                Integer num = this.selectionColor;
                if (num != null) {
                    iC = num.intValue();
                } else {
                    Context context = getContext();
                    p026bb.n.f(context, "getContext(...)");
                    iC = com.facebook.react.views.text.a.c(context);
                }
                paint.setColor(iC);
            }
            if (Build.VERSION.SDK_INT < 34) {
                c cVar = this.selection;
                layout.draw(canvas, cVar != null ? cVar.b() : null, f30648w, 0);
            } else {
                a aVar = a.f30654a;
                c cVar2 = this.selection;
                aVar.a(layout, canvas, cVar2 != null ? cVar2.b() : null, f30648w);
            }
        }
    }

    @Override // android.view.View
    public void onFocusChanged(boolean gainFocus, int direction, Rect previouslyFocusedRect) {
        if (!this.clickableSpans.isEmpty() && !gainFocus) {
            a();
        }
        super.onFocusChanged(gainFocus, direction, previouslyFocusedRect);
        C1734a c1734aL = AbstractC1735a0.l(this);
        if (c1734aL == null || !(c1734aL instanceof n)) {
            return;
        }
        ((n) c1734aL).I(gainFocus, direction, previouslyFocusedRect);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l10, int t10, int r10, int b10) {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        p026bb.n.g(event, "event");
        if (!isEnabled() || this.clickableSpans.isEmpty()) {
            return super.onTouchEvent(event);
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked == 3) {
            a();
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) b((int) event.getX(), (int) event.getY(), ClickableSpan.class);
        if (clickableSpan == null) {
            a();
            return super.onTouchEvent(event);
        }
        if (actionMasked == 0) {
            PreparedLayout preparedLayout = this.preparedLayout;
            if (preparedLayout == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Layout layout = preparedLayout.getLayout();
            CharSequence text = layout.getText();
            p026bb.n.e(text, "null cannot be cast to non-null type android.text.Spanned");
            int spanStart = ((Spanned) text).getSpanStart(clickableSpan);
            CharSequence text2 = layout.getText();
            p026bb.n.e(text2, "null cannot be cast to non-null type android.text.Spanned");
            h(spanStart, ((Spanned) text2).getSpanEnd(clickableSpan));
        } else if (actionMasked == 1) {
            a();
            clickableSpan.onClick(this);
        }
        return true;
    }

    public final void setOverflow(p260s6.q qVar) {
        p026bb.n.g(qVar, "value");
        if (this.overflow != qVar) {
            this.overflow = qVar;
            invalidate();
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    public final void setPreparedLayout(PreparedLayout preparedLayout) {
        List listL;
        Layout layout;
        CharSequence text;
        Layout layout2;
        if (p026bb.n.c(this.preparedLayout, preparedLayout)) {
            return;
        }
        c cVar = this.selection;
        if (cVar != null) {
            if (preparedLayout == null) {
                a();
            } else {
                PreparedLayout preparedLayout2 = this.preparedLayout;
                if (p026bb.n.c(String.valueOf((preparedLayout2 == null || (layout2 = preparedLayout2.getLayout()) == null) ? null : layout2.getText()), preparedLayout.getLayout().getText().toString())) {
                    preparedLayout.getLayout().getSelectionPath(cVar.c(), cVar.a(), cVar.b());
                } else {
                    a();
                }
            }
        }
        if (preparedLayout == null || (layout = preparedLayout.getLayout()) == null || (text = layout.getText()) == null || (listL = f30647v.b(text)) == null) {
            listL = AbstractC1199u.l();
        }
        this.clickableSpans = listL;
        this.preparedLayout = preparedLayout;
        invalidate();
    }

    public final void setSelectionColor(Integer num) {
        this.selectionColor = num;
    }
}
