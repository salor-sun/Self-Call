package Q7;

import B7.k;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f13759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f13760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorStateList f13761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f13762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f13763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13764f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f13765g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f13766h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f13767i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f13768j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f13769k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f13770l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ColorStateList f13771m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f13772n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f13773o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f13774p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Typeface f13775q;

    class a extends W0.h.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f13776a;

        a(f fVar) {
            this.f13776a = fVar;
        }

        @Override // W0.h.e
        public void f(int i10) {
            d.this.f13774p = true;
            this.f13776a.a(i10);
        }

        @Override // W0.h.e
        public void g(Typeface typeface) {
            d dVar = d.this;
            dVar.f13775q = Typeface.create(typeface, dVar.f13763e);
            d.this.f13774p = true;
            this.f13776a.b(d.this.f13775q, false);
        }
    }

    class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f13778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextPaint f13779b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f f13780c;

        b(Context context, TextPaint textPaint, f fVar) {
            this.f13778a = context;
            this.f13779b = textPaint;
            this.f13780c = fVar;
        }

        @Override // Q7.f
        public void a(int i10) {
            this.f13780c.a(i10);
        }

        @Override // Q7.f
        public void b(Typeface typeface, boolean z10) {
            d.this.p(this.f13778a, this.f13779b, typeface);
            this.f13780c.b(typeface, z10);
        }
    }

    public d(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, k.f1933k6);
        l(typedArrayObtainStyledAttributes.getDimension(k.f1942l6, 0.0f));
        k(c.a(context, typedArrayObtainStyledAttributes, k.f1969o6));
        this.f13759a = c.a(context, typedArrayObtainStyledAttributes, k.f1978p6);
        this.f13760b = c.a(context, typedArrayObtainStyledAttributes, k.f1987q6);
        this.f13763e = typedArrayObtainStyledAttributes.getInt(k.f1960n6, 0);
        this.f13764f = typedArrayObtainStyledAttributes.getInt(k.f1951m6, 1);
        int iG = c.g(typedArrayObtainStyledAttributes, k.f2041w6, k.f2032v6);
        this.f13773o = typedArrayObtainStyledAttributes.getResourceId(iG, 0);
        this.f13762d = typedArrayObtainStyledAttributes.getString(iG);
        this.f13765g = typedArrayObtainStyledAttributes.getBoolean(k.f2050x6, false);
        this.f13761c = c.a(context, typedArrayObtainStyledAttributes, k.f1996r6);
        this.f13766h = typedArrayObtainStyledAttributes.getFloat(k.f2005s6, 0.0f);
        this.f13767i = typedArrayObtainStyledAttributes.getFloat(k.f2014t6, 0.0f);
        this.f13768j = typedArrayObtainStyledAttributes.getFloat(k.f2023u6, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i10, k.f1893g4);
        this.f13769k = typedArrayObtainStyledAttributes2.hasValue(k.f1903h4);
        this.f13770l = typedArrayObtainStyledAttributes2.getFloat(k.f1903h4, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    private void d() {
        String str;
        if (this.f13775q == null && (str = this.f13762d) != null) {
            this.f13775q = Typeface.create(str, this.f13763e);
        }
        if (this.f13775q == null) {
            int i10 = this.f13764f;
            if (i10 == 1) {
                this.f13775q = Typeface.SANS_SERIF;
            } else if (i10 == 2) {
                this.f13775q = Typeface.SERIF;
            } else if (i10 != 3) {
                this.f13775q = Typeface.DEFAULT;
            } else {
                this.f13775q = Typeface.MONOSPACE;
            }
            this.f13775q = Typeface.create(this.f13775q, this.f13763e);
        }
    }

    private boolean m(Context context) {
        if (e.a()) {
            return true;
        }
        int i10 = this.f13773o;
        return (i10 != 0 ? W0.h.c(context, i10) : null) != null;
    }

    public Typeface e() {
        d();
        return this.f13775q;
    }

    public Typeface f(Context context) {
        if (this.f13774p) {
            return this.f13775q;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceH = W0.h.h(context, this.f13773o);
                this.f13775q = typefaceH;
                if (typefaceH != null) {
                    this.f13775q = Typeface.create(typefaceH, this.f13763e);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e10) {
                Log.d("TextAppearance", "Error loading font " + this.f13762d, e10);
            }
        }
        d();
        this.f13774p = true;
        return this.f13775q;
    }

    public void g(Context context, f fVar) {
        if (m(context)) {
            f(context);
        } else {
            d();
        }
        int i10 = this.f13773o;
        if (i10 == 0) {
            this.f13774p = true;
        }
        if (this.f13774p) {
            fVar.b(this.f13775q, true);
            return;
        }
        try {
            W0.h.j(context, i10, new a(fVar), null);
        } catch (Resources.NotFoundException unused) {
            this.f13774p = true;
            fVar.a(1);
        } catch (Exception e10) {
            Log.d("TextAppearance", "Error loading font " + this.f13762d, e10);
            this.f13774p = true;
            fVar.a(-3);
        }
    }

    public void h(Context context, TextPaint textPaint, f fVar) {
        p(context, textPaint, e());
        g(context, new b(context, textPaint, fVar));
    }

    public ColorStateList i() {
        return this.f13771m;
    }

    public float j() {
        return this.f13772n;
    }

    public void k(ColorStateList colorStateList) {
        this.f13771m = colorStateList;
    }

    public void l(float f10) {
        this.f13772n = f10;
    }

    public void n(Context context, TextPaint textPaint, f fVar) {
        o(context, textPaint, fVar);
        ColorStateList colorStateList = this.f13771m;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f10 = this.f13768j;
        float f11 = this.f13766h;
        float f12 = this.f13767i;
        ColorStateList colorStateList2 = this.f13761c;
        textPaint.setShadowLayer(f10, f11, f12, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void o(Context context, TextPaint textPaint, f fVar) {
        if (m(context)) {
            p(context, textPaint, f(context));
        } else {
            h(context, textPaint, fVar);
        }
    }

    public void p(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceA = h.a(context, typeface);
        if (typefaceA != null) {
            typeface = typefaceA;
        }
        textPaint.setTypeface(typeface);
        int i10 = this.f13763e & (~typeface.getStyle());
        textPaint.setFakeBoldText((i10 & 1) != 0);
        textPaint.setTextSkewX((i10 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f13772n);
        if (this.f13769k) {
            textPaint.setLetterSpacing(this.f13770l);
        }
    }
}
