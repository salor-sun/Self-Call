package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* JADX INFO: renamed from: androidx.appcompat.widget.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1666k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final PorterDuff.Mode f21264b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static C1666k f21265c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private X f21266a;

    /* JADX INFO: renamed from: androidx.appcompat.widget.k$a */
    class a implements X.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f21267a = {p099h.e.f36171R, p099h.e.f36169P, p099h.e.f36173a};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f21268b = {p099h.e.f36187o, p099h.e.f36155B, p099h.e.f36192t, p099h.e.f36188p, p099h.e.f36189q, p099h.e.f36191s, p099h.e.f36190r};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f21269c = {p099h.e.f36168O, p099h.e.f36170Q, p099h.e.f36183k, p099h.e.f36164K, p099h.e.f36165L, p099h.e.f36166M, p099h.e.f36167N};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f21270d = {p099h.e.f36195w, p099h.e.f36181i, p099h.e.f36194v};

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f21271e = {p099h.e.f36163J, p099h.e.f36172S};

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[] f21272f = {p099h.e.f36175c, p099h.e.f36179g, p099h.e.f36176d, p099h.e.f36180h};

        a() {
        }

        private boolean f(int[] iArr, int i10) {
            for (int i11 : iArr) {
                if (i11 == i10) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList g(Context context) {
            return h(context, 0);
        }

        private ColorStateList h(Context context, int i10) {
            int iC = d0.c(context, p099h.a.f36125t);
            return new ColorStateList(new int[][]{d0.f21212b, d0.f21215e, d0.f21213c, d0.f21219i}, new int[]{d0.b(context, p099h.a.f36123r), X0.a.g(iC, i10), X0.a.g(iC, i10), i10});
        }

        private ColorStateList i(Context context) {
            return h(context, d0.c(context, p099h.a.f36122q));
        }

        private ColorStateList j(Context context) {
            return h(context, d0.c(context, p099h.a.f36123r));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListE = d0.e(context, p099h.a.f36128w);
            if (colorStateListE == null || !colorStateListE.isStateful()) {
                iArr[0] = d0.f21212b;
                iArr2[0] = d0.b(context, p099h.a.f36128w);
                iArr[1] = d0.f21216f;
                iArr2[1] = d0.c(context, p099h.a.f36124s);
                iArr[2] = d0.f21219i;
                iArr2[2] = d0.c(context, p099h.a.f36128w);
            } else {
                int[] iArr3 = d0.f21212b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListE.getColorForState(iArr3, 0);
                iArr[1] = d0.f21216f;
                iArr2[1] = d0.c(context, p099h.a.f36124s);
                iArr[2] = d0.f21219i;
                iArr2[2] = colorStateListE.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        private LayerDrawable l(X x10, Context context, int i10) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i10);
            Drawable drawableI = x10.i(context, p099h.e.f36159F);
            Drawable drawableI2 = x10.i(context, p099h.e.f36160G);
            if ((drawableI instanceof BitmapDrawable) && drawableI.getIntrinsicWidth() == dimensionPixelSize && drawableI.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableI;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableI.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableI.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableI2 instanceof BitmapDrawable) && drawableI2.getIntrinsicWidth() == dimensionPixelSize && drawableI2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableI2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableI2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableI2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        private void m(Drawable drawable, int i10, PorterDuff.Mode mode) {
            Drawable drawableMutate = drawable.mutate();
            if (mode == null) {
                mode = C1666k.f21264b;
            }
            drawableMutate.setColorFilter(C1666k.e(i10, mode));
        }

        @Override // androidx.appcompat.widget.X.c
        public Drawable a(X x10, Context context, int i10) {
            if (i10 == p099h.e.f36182j) {
                return new LayerDrawable(new Drawable[]{x10.i(context, p099h.e.f36181i), x10.i(context, p099h.e.f36183k)});
            }
            if (i10 == p099h.e.f36197y) {
                return l(x10, context, p099h.d.f36147g);
            }
            if (i10 == p099h.e.f36196x) {
                return l(x10, context, p099h.d.f36148h);
            }
            if (i10 == p099h.e.f36198z) {
                return l(x10, context, p099h.d.f36149i);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.X.c
        public ColorStateList b(Context context, int i10) {
            if (i10 == p099h.e.f36185m) {
                return p113i.a.a(context, p099h.c.f36137e);
            }
            if (i10 == p099h.e.f36162I) {
                return p113i.a.a(context, p099h.c.f36140h);
            }
            if (i10 == p099h.e.f36161H) {
                return k(context);
            }
            if (i10 == p099h.e.f36178f) {
                return j(context);
            }
            if (i10 == p099h.e.f36174b) {
                return g(context);
            }
            if (i10 == p099h.e.f36177e) {
                return i(context);
            }
            if (i10 == p099h.e.f36157D || i10 == p099h.e.f36158E) {
                return p113i.a.a(context, p099h.c.f36139g);
            }
            if (f(this.f21268b, i10)) {
                return d0.e(context, p099h.a.f36126u);
            }
            if (f(this.f21271e, i10)) {
                return p113i.a.a(context, p099h.c.f36136d);
            }
            if (f(this.f21272f, i10)) {
                return p113i.a.a(context, p099h.c.f36135c);
            }
            if (i10 == p099h.e.f36154A) {
                return p113i.a.a(context, p099h.c.f36138f);
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0050  */
        /* JADX WARN: Code duplicated, block: B:25:0x0061  */
        /* JADX WARN: Code duplicated, block: B:27:0x0065 A[RETURN] */
        @Override // androidx.appcompat.widget.X.c
        public boolean c(Context context, int i10, Drawable drawable) {
            int i11;
            boolean z10;
            int iRound;
            Drawable drawableMutate;
            PorterDuff.Mode mode = C1666k.f21264b;
            if (!f(this.f21267a, i10)) {
                if (f(this.f21269c, i10)) {
                    i11 = p099h.a.f36124s;
                } else {
                    if (f(this.f21270d, i10)) {
                        mode = PorterDuff.Mode.MULTIPLY;
                    } else {
                        if (i10 == p099h.e.f36193u) {
                            iRound = Math.round(40.8f);
                            i11 = 16842800;
                            mode = mode;
                        } else if (i10 != p099h.e.f36184l) {
                            i11 = 0;
                            z10 = false;
                            iRound = -1;
                        }
                        z10 = true;
                    }
                    mode = mode;
                    iRound = -1;
                    i11 = 16842801;
                    z10 = true;
                }
                if (z10) {
                    return false;
                }
                drawableMutate = drawable.mutate();
                drawableMutate.setColorFilter(C1666k.e(d0.c(context, i11), mode));
                if (iRound != -1) {
                    drawableMutate.setAlpha(iRound);
                }
                return true;
            }
            i11 = p099h.a.f36126u;
            z10 = true;
            iRound = -1;
            if (z10) {
                return false;
            }
            drawableMutate = drawable.mutate();
            drawableMutate.setColorFilter(C1666k.e(d0.c(context, i11), mode));
            if (iRound != -1) {
                drawableMutate.setAlpha(iRound);
            }
            return true;
        }

        @Override // androidx.appcompat.widget.X.c
        public PorterDuff.Mode d(int i10) {
            if (i10 == p099h.e.f36161H) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.X.c
        public boolean e(Context context, int i10, Drawable drawable) {
            if (i10 == p099h.e.f36156C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                m(layerDrawable.findDrawableByLayerId(R.id.background), d0.c(context, p099h.a.f36126u), C1666k.f21264b);
                m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), d0.c(context, p099h.a.f36126u), C1666k.f21264b);
                m(layerDrawable.findDrawableByLayerId(R.id.progress), d0.c(context, p099h.a.f36124s), C1666k.f21264b);
                return true;
            }
            if (i10 != p099h.e.f36197y && i10 != p099h.e.f36196x && i10 != p099h.e.f36198z) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m(layerDrawable2.findDrawableByLayerId(R.id.background), d0.b(context, p099h.a.f36126u), C1666k.f21264b);
            m(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), d0.c(context, p099h.a.f36124s), C1666k.f21264b);
            m(layerDrawable2.findDrawableByLayerId(R.id.progress), d0.c(context, p099h.a.f36124s), C1666k.f21264b);
            return true;
        }
    }

    public static synchronized C1666k b() {
        try {
            if (f21265c == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f21265c;
    }

    public static synchronized PorterDuffColorFilter e(int i10, PorterDuff.Mode mode) {
        return X.k(i10, mode);
    }

    public static synchronized void h() {
        if (f21265c == null) {
            C1666k c1666k = new C1666k();
            f21265c = c1666k;
            c1666k.f21266a = X.g();
            f21265c.f21266a.t(new a());
        }
    }

    static void i(Drawable drawable, f0 f0Var, int[] iArr) {
        X.v(drawable, f0Var, iArr);
    }

    public synchronized Drawable c(Context context, int i10) {
        return this.f21266a.i(context, i10);
    }

    synchronized Drawable d(Context context, int i10, boolean z10) {
        return this.f21266a.j(context, i10, z10);
    }

    synchronized ColorStateList f(Context context, int i10) {
        return this.f21266a.l(context, i10);
    }

    public synchronized void g(Context context) {
        this.f21266a.r(context);
    }
}
