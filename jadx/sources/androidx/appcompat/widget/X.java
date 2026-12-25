package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p225q.C2878x;
import p225q.C2880z;

/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static X f21081i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakHashMap f21083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p225q.f0 f21084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p225q.g0 f21085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WeakHashMap f21086d = new WeakHashMap(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TypedValue f21087e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f21088f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f21089g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final PorterDuff.Mode f21080h = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final a f21082j = new a(6);

    private static class a extends C2880z {
        public a(int i10) {
            super(i10);
        }

        private static int i(int i10, PorterDuff.Mode mode) {
            return ((i10 + 31) * 31) + mode.hashCode();
        }

        PorterDuffColorFilter j(int i10, PorterDuff.Mode mode) {
            return (PorterDuffColorFilter) c(Integer.valueOf(i(i10, mode)));
        }

        PorterDuffColorFilter k(int i10, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return (PorterDuffColorFilter) d(Integer.valueOf(i(i10, mode)), porterDuffColorFilter);
        }
    }

    private interface b {
        Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    public interface c {
        Drawable a(X x10, Context context, int i10);

        ColorStateList b(Context context, int i10);

        boolean c(Context context, int i10, Drawable drawable);

        PorterDuff.Mode d(int i10);

        boolean e(Context context, int i10, Drawable drawable);
    }

    private synchronized boolean a(Context context, long j10, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                return false;
            }
            C2878x c2878x = (C2878x) this.f21086d.get(context);
            if (c2878x == null) {
                c2878x = new C2878x();
                this.f21086d.put(context, c2878x);
            }
            c2878x.j(j10, new WeakReference(constantState));
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void b(Context context, int i10, ColorStateList colorStateList) {
        if (this.f21083a == null) {
            this.f21083a = new WeakHashMap();
        }
        p225q.g0 g0Var = (p225q.g0) this.f21083a.get(context);
        if (g0Var == null) {
            g0Var = new p225q.g0();
            this.f21083a.put(context, g0Var);
        }
        g0Var.c(i10, colorStateList);
    }

    private void c(Context context) {
        if (this.f21088f) {
            return;
        }
        this.f21088f = true;
        Drawable drawableI = i(context, p141k.a.f38446a);
        if (drawableI == null || !p(drawableI)) {
            this.f21088f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    private static long d(TypedValue typedValue) {
        return (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
    }

    private Drawable e(Context context, int i10) {
        if (this.f21087e == null) {
            this.f21087e = new TypedValue();
        }
        TypedValue typedValue = this.f21087e;
        context.getResources().getValue(i10, typedValue, true);
        long jD = d(typedValue);
        Drawable drawableH = h(context, jD);
        if (drawableH != null) {
            return drawableH;
        }
        c cVar = this.f21089g;
        Drawable drawableA = cVar == null ? null : cVar.a(this, context, i10);
        if (drawableA != null) {
            drawableA.setChangingConfigurations(typedValue.changingConfigurations);
            a(context, jD, drawableA);
        }
        return drawableA;
    }

    private static PorterDuffColorFilter f(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return k(colorStateList.getColorForState(iArr, 0), mode);
    }

    public static synchronized X g() {
        try {
            if (f21081i == null) {
                X x10 = new X();
                f21081i = x10;
                o(x10);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f21081i;
    }

    private synchronized Drawable h(Context context, long j10) {
        C2878x c2878x = (C2878x) this.f21086d.get(context);
        if (c2878x == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) c2878x.f(j10);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            c2878x.k(j10);
        }
        return null;
    }

    public static synchronized PorterDuffColorFilter k(int i10, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterJ;
        a aVar = f21082j;
        porterDuffColorFilterJ = aVar.j(i10, mode);
        if (porterDuffColorFilterJ == null) {
            porterDuffColorFilterJ = new PorterDuffColorFilter(i10, mode);
            aVar.k(i10, mode, porterDuffColorFilterJ);
        }
        return porterDuffColorFilterJ;
    }

    private ColorStateList m(Context context, int i10) {
        p225q.g0 g0Var;
        WeakHashMap weakHashMap = this.f21083a;
        if (weakHashMap == null || (g0Var = (p225q.g0) weakHashMap.get(context)) == null) {
            return null;
        }
        return (ColorStateList) g0Var.g(i10);
    }

    private static void o(X x10) {
    }

    private static boolean p(Drawable drawable) {
        return (drawable instanceof androidx.vectordrawable.graphics.drawable.f) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    private Drawable q(Context context, int i10) {
        int next;
        p225q.f0 f0Var = this.f21084b;
        if (f0Var == null || f0Var.isEmpty()) {
            return null;
        }
        p225q.g0 g0Var = this.f21085c;
        if (g0Var != null) {
            String str = (String) g0Var.g(i10);
            if ("appcompat_skip_skip".equals(str) || (str != null && this.f21084b.get(str) == null)) {
                return null;
            }
        } else {
            this.f21085c = new p225q.g0();
        }
        if (this.f21087e == null) {
            this.f21087e = new TypedValue();
        }
        TypedValue typedValue = this.f21087e;
        Resources resources = context.getResources();
        resources.getValue(i10, typedValue, true);
        long jD = d(typedValue);
        Drawable drawableH = h(context, jD);
        if (drawableH != null) {
            return drawableH;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i10);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f21085c.c(i10, name);
                b bVar = (b) this.f21084b.get(name);
                if (bVar != null) {
                    drawableH = bVar.a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableH != null) {
                    drawableH.setChangingConfigurations(typedValue.changingConfigurations);
                    a(context, jD, drawableH);
                }
            } catch (Exception e10) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e10);
            }
        }
        if (drawableH == null) {
            this.f21085c.c(i10, "appcompat_skip_skip");
        }
        return drawableH;
    }

    private Drawable u(Context context, int i10, boolean z10, Drawable drawable) {
        ColorStateList colorStateListL = l(context, i10);
        if (colorStateListL != null) {
            Drawable drawableR = Y0.a.r(drawable.mutate());
            Y0.a.o(drawableR, colorStateListL);
            PorterDuff.Mode modeN = n(i10);
            if (modeN != null) {
                Y0.a.p(drawableR, modeN);
            }
            return drawableR;
        }
        c cVar = this.f21089g;
        if ((cVar == null || !cVar.e(context, i10, drawable)) && !w(context, i10, drawable) && z10) {
            return null;
        }
        return drawable;
    }

    static void v(Drawable drawable, f0 f0Var, int[] iArr) {
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z10 = f0Var.f21237d;
        if (z10 || f0Var.f21236c) {
            drawable.setColorFilter(f(z10 ? f0Var.f21234a : null, f0Var.f21236c ? f0Var.f21235b : f21080h, iArr));
        } else {
            drawable.clearColorFilter();
        }
    }

    public synchronized Drawable i(Context context, int i10) {
        return j(context, i10, false);
    }

    synchronized Drawable j(Context context, int i10, boolean z10) {
        Drawable drawableQ;
        try {
            c(context);
            drawableQ = q(context, i10);
            if (drawableQ == null) {
                drawableQ = e(context, i10);
            }
            if (drawableQ == null) {
                drawableQ = V0.b.d(context, i10);
            }
            if (drawableQ != null) {
                drawableQ = u(context, i10, z10, drawableQ);
            }
            if (drawableQ != null) {
                O.b(drawableQ);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableQ;
    }

    synchronized ColorStateList l(Context context, int i10) {
        ColorStateList colorStateListM;
        colorStateListM = m(context, i10);
        if (colorStateListM == null) {
            c cVar = this.f21089g;
            colorStateListM = cVar == null ? null : cVar.b(context, i10);
            if (colorStateListM != null) {
                b(context, i10, colorStateListM);
            }
        }
        return colorStateListM;
    }

    PorterDuff.Mode n(int i10) {
        c cVar = this.f21089g;
        if (cVar == null) {
            return null;
        }
        return cVar.d(i10);
    }

    public synchronized void r(Context context) {
        C2878x c2878x = (C2878x) this.f21086d.get(context);
        if (c2878x != null) {
            c2878x.c();
        }
    }

    synchronized Drawable s(Context context, r0 r0Var, int i10) {
        try {
            Drawable drawableQ = q(context, i10);
            if (drawableQ == null) {
                drawableQ = r0Var.a(i10);
            }
            if (drawableQ == null) {
                return null;
            }
            return u(context, i10, false, drawableQ);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void t(c cVar) {
        this.f21089g = cVar;
    }

    boolean w(Context context, int i10, Drawable drawable) {
        c cVar = this.f21089g;
        return cVar != null && cVar.c(context, i10, drawable);
    }
}
