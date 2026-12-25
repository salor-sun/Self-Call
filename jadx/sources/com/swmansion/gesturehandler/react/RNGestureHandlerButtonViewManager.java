package com.swmansion.gesturehandler.react;

import A8.AbstractC0627d;
import A8.q;
import Na.AbstractC1199u;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.PathEffect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.PaintDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.AbstractC1747g0;
import com.facebook.react.AbstractC2079l;
import com.facebook.react.uimanager.C0;
import com.facebook.react.uimanager.C2113m0;
import com.facebook.react.uimanager.J;
import com.facebook.react.uimanager.ViewGroupManager;
import com.swmansion.reanimated.BuildConfig;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@T5.a(name = RNGestureHandlerButtonViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 >2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0002?@B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0018\u0010\u0012J\u001f\u0010\u001a\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u001a\u0010\u0012J\u001f\u0010\u001d\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001bH\u0017¢\u0006\u0004\b \u0010\u001eJ\u001f\u0010\"\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u001bH\u0017¢\u0006\u0004\b\"\u0010\u001eJ\u001f\u0010$\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u001bH\u0017¢\u0006\u0004\b$\u0010\u001eJ\u001f\u0010&\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u001bH\u0017¢\u0006\u0004\b&\u0010\u001eJ\u001f\u0010(\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u001bH\u0017¢\u0006\u0004\b(\u0010\u001eJ!\u0010*\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b*\u0010+J!\u0010-\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\b\u0010,\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b-\u0010.J!\u00100\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\b\u0010/\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b0\u0010+J\u001f\u00102\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u00101\u001a\u00020\u0013H\u0017¢\u0006\u0004\b2\u0010\u0016J\u001f\u00104\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u00103\u001a\u00020\u000eH\u0017¢\u0006\u0004\b4\u0010\u0012J\u001f\u00106\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u00105\u001a\u00020\u000eH\u0017¢\u0006\u0004\b6\u0010\u0012J\u0017\u00107\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u000109H\u0014¢\u0006\u0004\b:\u0010;R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006A"}, d2 = {"Lcom/swmansion/gesturehandler/react/RNGestureHandlerButtonViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/swmansion/gesturehandler/react/RNGestureHandlerButtonViewManager$a;", "Lv6/o;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/m0;", "context", "createViewInstance", "(Lcom/facebook/react/uimanager/m0;)Lcom/swmansion/gesturehandler/react/RNGestureHandlerButtonViewManager$a;", "view", "", "useDrawableOnForeground", "LMa/D;", "setForeground", "(Lcom/swmansion/gesturehandler/react/RNGestureHandlerButtonViewManager$a;Z)V", "", "backgroundColor", "setBackgroundColor", "(Lcom/swmansion/gesturehandler/react/RNGestureHandlerButtonViewManager$a;I)V", "useBorderlessDrawable", "setBorderless", "enabled", "setEnabled", "", Snapshot.BORDER_RADIUS, "setBorderRadius", "(Lcom/swmansion/gesturehandler/react/RNGestureHandlerButtonViewManager$a;F)V", Snapshot.BORDER_TOP_LEFT_RADIUS, "setBorderTopLeftRadius", Snapshot.BORDER_TOP_RIGHT_RADIUS, "setBorderTopRightRadius", Snapshot.BORDER_BOTTOM_LEFT_RADIUS, "setBorderBottomLeftRadius", Snapshot.BORDER_BOTTOM_RIGHT_RADIUS, "setBorderBottomRightRadius", "borderWidth", "setBorderWidth", "borderColor", "setBorderColor", "(Lcom/swmansion/gesturehandler/react/RNGestureHandlerButtonViewManager$a;Ljava/lang/Integer;)V", "borderStyle", "setBorderStyle", "(Lcom/swmansion/gesturehandler/react/RNGestureHandlerButtonViewManager$a;Ljava/lang/String;)V", "rippleColor", "setRippleColor", "rippleRadius", "setRippleRadius", "exclusive", "setExclusive", "touchSoundDisabled", "setTouchSoundDisabled", "onAfterUpdateTransaction", "(Lcom/swmansion/gesturehandler/react/RNGestureHandlerButtonViewManager$a;)V", "Lcom/facebook/react/uimanager/C0;", "getDelegate", "()Lcom/facebook/react/uimanager/C0;", "mDelegate", "Lcom/facebook/react/uimanager/C0;", "Companion", "a", "b", "react-native-gesture-handler_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class RNGestureHandlerButtonViewManager extends ViewGroupManager<a> implements p302v6.o {
    public static final String REACT_CLASS = "RNGestureHandlerButton";
    private final C0 mDelegate;

    public static final class a extends ViewGroup implements q.e {

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        private static a f33331L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        private static a f33332M;

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private Integer f33334A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private String f33335B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private boolean f33336C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private int f33337D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private boolean f33338E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private long f33339F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        private int f33340G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        private boolean f33341H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        private boolean f33342I;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private Integer f33343q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Integer f33344r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f33345s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f33346t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private float f33347u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private float f33348v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private float f33349w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private float f33350x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private float f33351y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private float f33352z;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public static final C0436a f33329J = new C0436a(null);

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        private static TypedValue f33330K = new TypedValue();

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        private static View.OnClickListener f33333N = new View.OnClickListener() { // from class: com.swmansion.gesturehandler.react.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RNGestureHandlerButtonViewManager.a.n(view);
            }
        };

        /* JADX INFO: renamed from: com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager$a$a, reason: collision with other inner class name */
        public static final class C0436a {
            public /* synthetic */ C0436a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private C0436a() {
            }
        }

        public a(Context context) {
            super(context);
            this.f33335B = "solid";
            this.f33336C = true;
            this.f33339F = -1L;
            this.f33340G = -1;
            setOnClickListener(f33333N);
            setClickable(true);
            setFocusable(true);
            this.f33338E = true;
            setClipChildren(false);
        }

        private final boolean getHasBorderRadii() {
            return (this.f33347u == 0.0f && this.f33348v == 0.0f && this.f33349w == 0.0f && this.f33350x == 0.0f && this.f33351y == 0.0f) ? false : true;
        }

        private final float[] j() {
            float f10 = this.f33348v;
            float f11 = this.f33349w;
            float f12 = this.f33351y;
            float f13 = this.f33350x;
            float[] fArr = {f10, f10, f11, f11, f12, f12, f13, f13};
            ArrayList arrayList = new ArrayList(8);
            for (int i10 = 0; i10 < 8; i10++) {
                float f14 = fArr[i10];
                if (f14 == 0.0f) {
                    f14 = this.f33347u;
                }
                arrayList.add(Float.valueOf(f14));
            }
            return AbstractC1199u.S0(arrayList);
        }

        private final PathEffect k() {
            String str = this.f33335B;
            if (p026bb.n.c(str, "dotted")) {
                float f10 = this.f33352z;
                return new DashPathEffect(new float[]{f10, f10, f10, f10}, 0.0f);
            }
            if (!p026bb.n.c(str, "dashed")) {
                return null;
            }
            float f11 = this.f33352z;
            float f12 = 3;
            return new DashPathEffect(new float[]{f11 * f12, f11 * f12, f11 * f12, f11 * f12}, 0.0f);
        }

        private final Drawable l() {
            PaintDrawable paintDrawable = new PaintDrawable(0);
            if (getHasBorderRadii()) {
                paintDrawable.setCornerRadii(j());
            }
            if (this.f33352z > 0.0f) {
                Paint paint = paintDrawable.getPaint();
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(this.f33352z);
                Integer num = this.f33334A;
                paint.setColor(num != null ? num.intValue() : -16777216);
                paint.setPathEffect(k());
            }
            return paintDrawable;
        }

        private final Drawable m() {
            ColorStateList colorStateList;
            Integer num = this.f33343q;
            if (num != null && num.intValue() == 0) {
                return null;
            }
            int[][] iArr = {new int[]{R.attr.state_enabled}};
            Integer num2 = this.f33344r;
            Integer num3 = this.f33343q;
            if (num3 != null) {
                p026bb.n.d(num3);
                colorStateList = new ColorStateList(iArr, new int[]{num3.intValue()});
            } else {
                getContext().getTheme().resolveAttribute(R.attr.colorControlHighlight, f33330K, true);
                colorStateList = new ColorStateList(iArr, new int[]{f33330K.data});
            }
            RippleDrawable rippleDrawable = new RippleDrawable(colorStateList, null, this.f33346t ? null : new ShapeDrawable(new RectShape()));
            if (num2 != null) {
                rippleDrawable.setRadius((int) J.i(num2.intValue()));
            }
            return rippleDrawable;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void n(View view) {
        }

        private final l o() {
            l lVar = null;
            for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
                if (parent instanceof l) {
                    lVar = (l) parent;
                }
            }
            return lVar;
        }

        private final boolean p(p294uc.i iVar) {
            Iterator it = iVar.iterator();
            while (it.hasNext()) {
                View view = (View) it.next();
                if (view instanceof a) {
                    a aVar = (a) view;
                    if (aVar.f33342I || aVar.isPressed()) {
                        return true;
                    }
                }
                if ((view instanceof ViewGroup) && p(AbstractC1747g0.a((ViewGroup) view))) {
                    return true;
                }
            }
            return false;
        }

        static /* synthetic */ boolean q(a aVar, p294uc.i iVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                iVar = AbstractC1747g0.a(aVar);
            }
            return aVar.p(iVar);
        }

        private final void r() {
            if (f33331L == this) {
                f33331L = null;
                f33332M = this;
            }
        }

        private final boolean s() {
            if (q(this, null, 1, null)) {
                return false;
            }
            a aVar = f33331L;
            if (aVar == null) {
                f33331L = this;
                return true;
            }
            if (this.f33336C) {
                return aVar == this;
            }
            return !(aVar != null ? aVar.f33336C : false);
        }

        private final void u(int i10, Drawable drawable, Drawable drawable2) {
            PaintDrawable paintDrawable = new PaintDrawable(i10);
            if (getHasBorderRadii()) {
                paintDrawable.setCornerRadii(j());
            }
            setBackground(new LayerDrawable(drawable2 != null ? new Drawable[]{paintDrawable, drawable2, drawable} : new Drawable[]{paintDrawable, drawable}));
        }

        @Override // A8.q.e
        public boolean a() {
            return q.e.a.f(this);
        }

        @Override // A8.q.e
        public Boolean b(AbstractC0627d abstractC0627d) {
            return q.e.a.g(this, abstractC0627d);
        }

        @Override // A8.q.e
        public boolean c(MotionEvent motionEvent) {
            p026bb.n.g(motionEvent, "event");
            if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getActionMasked() == 6) {
                return false;
            }
            boolean zS = s();
            if (zS) {
                this.f33342I = true;
            }
            return zS;
        }

        @Override // A8.q.e
        public boolean d() {
            return q.e.a.h(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        public void dispatchDrawableHotspotChanged(float f10, float f11) {
        }

        @Override // android.view.View
        public void drawableHotspotChanged(float f10, float f11) {
            a aVar = f33331L;
            if (aVar == null || aVar == this) {
                super.drawableHotspotChanged(f10, f11);
            }
        }

        @Override // A8.q.e
        public boolean e(View view) {
            return q.e.a.b(this, view);
        }

        @Override // A8.q.e
        public Boolean f(View view, MotionEvent motionEvent) {
            return q.e.a.e(this, view, motionEvent);
        }

        @Override // A8.q.e
        public void g(MotionEvent motionEvent) {
            q.e.a.d(this, motionEvent);
        }

        public final float getBorderBottomLeftRadius() {
            return this.f33350x;
        }

        public final float getBorderBottomRightRadius() {
            return this.f33351y;
        }

        public final Integer getBorderColor() {
            return this.f33334A;
        }

        public final float getBorderRadius() {
            return this.f33347u;
        }

        public final String getBorderStyle() {
            return this.f33335B;
        }

        public final float getBorderTopLeftRadius() {
            return this.f33348v;
        }

        public final float getBorderTopRightRadius() {
            return this.f33349w;
        }

        public final float getBorderWidth() {
            return this.f33352z;
        }

        public final boolean getExclusive() {
            return this.f33336C;
        }

        public final Integer getRippleColor() {
            return this.f33343q;
        }

        public final Integer getRippleRadius() {
            return this.f33344r;
        }

        public final boolean getUseBorderlessDrawable() {
            return this.f33346t;
        }

        public final boolean getUseDrawableOnForeground() {
            return this.f33345s;
        }

        @Override // A8.q.e
        public void h(MotionEvent motionEvent) {
            p026bb.n.g(motionEvent, "event");
            r();
            this.f33342I = false;
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            p026bb.n.g(accessibilityNodeInfo, "info");
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            Object tag = super.getTag(AbstractC2079l.f29612v);
            if (tag instanceof String) {
                accessibilityNodeInfo.setViewIdResourceName((String) tag);
            }
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            p026bb.n.g(motionEvent, "ev");
            if (super.onInterceptTouchEvent(motionEvent)) {
                return true;
            }
            onTouchEvent(motionEvent);
            return isPressed();
        }

        @Override // android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyUp(int i10, KeyEvent keyEvent) {
            this.f33341H = true;
            return super.onKeyUp(i10, keyEvent);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            p026bb.n.g(motionEvent, "event");
            long eventTime = motionEvent.getEventTime();
            int action = motionEvent.getAction();
            a aVar = f33331L;
            if (aVar != null && aVar != this) {
                p026bb.n.d(aVar);
                if (aVar.f33336C) {
                    if (isPressed()) {
                        setPressed(false);
                    }
                    this.f33339F = eventTime;
                    this.f33340G = action;
                    return false;
                }
            }
            if (motionEvent.getAction() == 3) {
                r();
            }
            if (this.f33339F == eventTime && this.f33340G == action && action != 3) {
                return false;
            }
            this.f33339F = eventTime;
            this.f33340G = action;
            return super.onTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public boolean performClick() {
            if (!q(this, null, 1, null)) {
                Context context = getContext();
                p026bb.n.f(context, "getContext(...)");
                if (com.swmansion.gesturehandler.react.a.c(context)) {
                    l lVarO = o();
                    if (lVarO != null) {
                        lVarO.L(this);
                    }
                } else if (this.f33341H) {
                    l lVarO2 = o();
                    if (lVarO2 != null) {
                        lVarO2.L(this);
                    }
                    this.f33341H = false;
                }
                if (f33332M == this) {
                    r();
                    f33332M = null;
                    return super.performClick();
                }
            }
            return false;
        }

        @Override // android.view.View
        public void setBackgroundColor(int i10) {
            this.f33337D = i10;
            this.f33338E = true;
        }

        public final void setBorderBottomLeftRadius(float f10) {
            this.f33350x = f10 * getResources().getDisplayMetrics().density;
            this.f33338E = true;
        }

        public final void setBorderBottomRightRadius(float f10) {
            this.f33351y = f10 * getResources().getDisplayMetrics().density;
            this.f33338E = true;
        }

        public final void setBorderColor(Integer num) {
            this.f33334A = num;
            this.f33338E = true;
        }

        public final void setBorderRadius(float f10) {
            this.f33347u = f10 * getResources().getDisplayMetrics().density;
            this.f33338E = true;
        }

        public final void setBorderStyle(String str) {
            this.f33335B = str;
            this.f33338E = true;
        }

        public final void setBorderTopLeftRadius(float f10) {
            this.f33348v = f10 * getResources().getDisplayMetrics().density;
            this.f33338E = true;
        }

        public final void setBorderTopRightRadius(float f10) {
            this.f33349w = f10 * getResources().getDisplayMetrics().density;
            this.f33338E = true;
        }

        public final void setBorderWidth(float f10) {
            this.f33352z = f10 * getResources().getDisplayMetrics().density;
            this.f33338E = true;
        }

        public final void setExclusive(boolean z10) {
            this.f33336C = z10;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0021  */
        @Override // android.view.View
        public void setPressed(boolean z10) {
            boolean z11;
            if (z10 && s()) {
                f33332M = this;
            }
            if (!this.f33336C) {
                a aVar = f33331L;
                z11 = (aVar == null || !aVar.f33336C) && !q(this, null, 1, null);
            }
            if (!z10 || f33331L == this || z11) {
                this.f33342I = z10;
                super.setPressed(z10);
            }
            if (z10 || f33331L != this) {
                return;
            }
            this.f33342I = false;
        }

        public final void setRippleColor(Integer num) {
            this.f33343q = num;
            this.f33338E = true;
        }

        public final void setRippleRadius(Integer num) {
            this.f33344r = num;
            this.f33338E = true;
        }

        public final void setTouched(boolean z10) {
            this.f33342I = z10;
        }

        public final void setUseBorderlessDrawable(boolean z10) {
            this.f33346t = z10;
        }

        public final void setUseDrawableOnForeground(boolean z10) {
            this.f33345s = z10;
            this.f33338E = true;
        }

        public final void t() {
            if (this.f33338E) {
                this.f33338E = false;
                if (this.f33337D == 0) {
                    setBackground(null);
                }
                setForeground(null);
                Drawable drawableM = m();
                Drawable drawableL = l();
                if (getHasBorderRadii() && (drawableM instanceof RippleDrawable)) {
                    PaintDrawable paintDrawable = new PaintDrawable(-1);
                    paintDrawable.setCornerRadii(j());
                    ((RippleDrawable) drawableM).setDrawableByLayerId(R.id.mask, paintDrawable);
                }
                if (this.f33345s) {
                    setForeground(drawableM);
                    int i10 = this.f33337D;
                    if (i10 != 0) {
                        u(i10, drawableL, null);
                        return;
                    }
                    return;
                }
                int i11 = this.f33337D;
                if (i11 == 0 && this.f33343q == null) {
                    setBackground(new LayerDrawable(new Drawable[]{drawableM, drawableL}));
                } else {
                    u(i11, drawableL, drawableM);
                }
            }
        }
    }

    public RNGestureHandlerButtonViewManager() {
        super(null, 1, null);
        this.mDelegate = new p302v6.n(this);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected C0 getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.InterfaceC2123s
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public a createViewInstance(C2113m0 context) {
        p026bb.n.g(context, "context");
        return new a(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(a view) {
        p026bb.n.g(view, "view");
        super.onAfterUpdateTransaction(view);
        view.t();
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @p162l6.a(name = "backgroundColor")
    public void setBackgroundColor(a view, int backgroundColor) {
        p026bb.n.g(view, "view");
        view.setBackgroundColor(backgroundColor);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @p162l6.a(name = Snapshot.BORDER_BOTTOM_LEFT_RADIUS)
    public void setBorderBottomLeftRadius(a view, float borderBottomLeftRadius) {
        p026bb.n.g(view, "view");
        view.setBorderBottomLeftRadius(borderBottomLeftRadius);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @p162l6.a(name = Snapshot.BORDER_BOTTOM_RIGHT_RADIUS)
    public void setBorderBottomRightRadius(a view, float borderBottomRightRadius) {
        p026bb.n.g(view, "view");
        view.setBorderBottomRightRadius(borderBottomRightRadius);
    }

    @Override // p302v6.o
    @p162l6.a(name = "borderColor")
    public void setBorderColor(a view, Integer borderColor) {
        p026bb.n.g(view, "view");
        view.setBorderColor(borderColor);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @p162l6.a(name = Snapshot.BORDER_RADIUS)
    public void setBorderRadius(a view, float borderRadius) {
        p026bb.n.g(view, "view");
        view.setBorderRadius(borderRadius);
    }

    @Override // p302v6.o
    @p162l6.a(name = "borderStyle")
    public void setBorderStyle(a view, String borderStyle) {
        p026bb.n.g(view, "view");
        view.setBorderStyle(borderStyle);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @p162l6.a(name = Snapshot.BORDER_TOP_LEFT_RADIUS)
    public void setBorderTopLeftRadius(a view, float borderTopLeftRadius) {
        p026bb.n.g(view, "view");
        view.setBorderTopLeftRadius(borderTopLeftRadius);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @p162l6.a(name = Snapshot.BORDER_TOP_RIGHT_RADIUS)
    public void setBorderTopRightRadius(a view, float borderTopRightRadius) {
        p026bb.n.g(view, "view");
        view.setBorderTopRightRadius(borderTopRightRadius);
    }

    @Override // p302v6.o
    @p162l6.a(name = "borderWidth")
    public void setBorderWidth(a view, float borderWidth) {
        p026bb.n.g(view, "view");
        view.setBorderWidth(borderWidth);
    }

    @Override // p302v6.o
    @p162l6.a(name = "borderless")
    public void setBorderless(a view, boolean useBorderlessDrawable) {
        p026bb.n.g(view, "view");
        view.setUseBorderlessDrawable(useBorderlessDrawable);
    }

    @Override // p302v6.o
    @p162l6.a(name = "enabled")
    public void setEnabled(a view, boolean enabled) {
        p026bb.n.g(view, "view");
        view.setEnabled(enabled);
    }

    @Override // p302v6.o
    @p162l6.a(name = "exclusive")
    public void setExclusive(a view, boolean exclusive) {
        p026bb.n.g(view, "view");
        view.setExclusive(exclusive);
    }

    @Override // p302v6.o
    @p162l6.a(name = "foreground")
    public void setForeground(a view, boolean useDrawableOnForeground) {
        p026bb.n.g(view, "view");
        view.setUseDrawableOnForeground(useDrawableOnForeground);
    }

    @Override // p302v6.o
    @p162l6.a(name = "rippleColor")
    public void setRippleColor(a view, Integer rippleColor) {
        p026bb.n.g(view, "view");
        view.setRippleColor(rippleColor);
    }

    @Override // p302v6.o
    @p162l6.a(name = "rippleRadius")
    public void setRippleRadius(a view, int rippleRadius) {
        p026bb.n.g(view, "view");
        view.setRippleRadius(Integer.valueOf(rippleRadius));
    }

    @Override // p302v6.o
    @p162l6.a(name = "touchSoundDisabled")
    public void setTouchSoundDisabled(a view, boolean touchSoundDisabled) {
        p026bb.n.g(view, "view");
        view.setSoundEffectsEnabled(!touchSoundDisabled);
    }
}
