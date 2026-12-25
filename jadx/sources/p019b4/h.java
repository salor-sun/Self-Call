package p019b4;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.Base64;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Stack;

/* JADX INFO: loaded from: classes.dex */
class h {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static HashSet f26847i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Canvas f26848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f26849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p019b4.g f26850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C0363h f26851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Stack f26852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Stack f26853f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Stack f26854g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b4.b.q f26855h = null;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f26856a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f26857b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f26858c;

        static {
            int[] iArr = new int[b4.g.E.d.values().length];
            f26858c = iArr;
            try {
                iArr[b4.g.E.d.Miter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26858c[b4.g.E.d.Round.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26858c[b4.g.E.d.Bevel.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b4.g.E.c.values().length];
            f26857b = iArr2;
            try {
                iArr2[b4.g.E.c.Butt.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26857b[b4.g.E.c.Round.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26857b[b4.g.E.c.Square.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[b4.e.a.values().length];
            f26856a = iArr3;
            try {
                iArr3[b4.e.a.xMidYMin.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f26856a[b4.e.a.xMidYMid.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f26856a[b4.e.a.xMidYMax.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f26856a[b4.e.a.xMaxYMin.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f26856a[b4.e.a.xMaxYMid.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f26856a[b4.e.a.xMaxYMax.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f26856a[b4.e.a.xMinYMid.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f26856a[b4.e.a.xMinYMax.ordinal()] = 8;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    private class b implements p019b4.g.InterfaceC1915x {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f26860b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f26861c;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f26866h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List f26859a = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f26862d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f26863e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f26864f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f26865g = -1;

        b(p019b4.g.C1914w c1914w) {
            if (c1914w == null) {
                return;
            }
            c1914w.h(this);
            if (this.f26866h) {
                this.f26862d.b((c) this.f26859a.get(this.f26865g));
                this.f26859a.set(this.f26865g, this.f26862d);
                this.f26866h = false;
            }
            c cVar = this.f26862d;
            if (cVar != null) {
                this.f26859a.add(cVar);
            }
        }

        @Override // p019b4.g.InterfaceC1915x
        public void a(float f10, float f11, float f12, float f13) {
            this.f26862d.a(f10, f11);
            this.f26859a.add(this.f26862d);
            this.f26862d = h.this.new c(f12, f13, f12 - f10, f13 - f11);
            this.f26866h = false;
        }

        @Override // p019b4.g.InterfaceC1915x
        public void b(float f10, float f11) {
            if (this.f26866h) {
                this.f26862d.b((c) this.f26859a.get(this.f26865g));
                this.f26859a.set(this.f26865g, this.f26862d);
                this.f26866h = false;
            }
            c cVar = this.f26862d;
            if (cVar != null) {
                this.f26859a.add(cVar);
            }
            this.f26860b = f10;
            this.f26861c = f11;
            this.f26862d = h.this.new c(f10, f11, 0.0f, 0.0f);
            this.f26865g = this.f26859a.size();
        }

        @Override // p019b4.g.InterfaceC1915x
        public void c(float f10, float f11, float f12, float f13, float f14, float f15) {
            if (this.f26864f || this.f26863e) {
                this.f26862d.a(f10, f11);
                this.f26859a.add(this.f26862d);
                this.f26863e = false;
            }
            this.f26862d = h.this.new c(f14, f15, f14 - f12, f15 - f13);
            this.f26866h = false;
        }

        @Override // p019b4.g.InterfaceC1915x
        public void close() {
            this.f26859a.add(this.f26862d);
            e(this.f26860b, this.f26861c);
            this.f26866h = true;
        }

        @Override // p019b4.g.InterfaceC1915x
        public void d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            this.f26863e = true;
            this.f26864f = false;
            c cVar = this.f26862d;
            h.h(cVar.f26868a, cVar.f26869b, f10, f11, f12, z10, z11, f13, f14, this);
            this.f26864f = true;
            this.f26866h = false;
        }

        @Override // p019b4.g.InterfaceC1915x
        public void e(float f10, float f11) {
            this.f26862d.a(f10, f11);
            this.f26859a.add(this.f26862d);
            h hVar = h.this;
            c cVar = this.f26862d;
            this.f26862d = hVar.new c(f10, f11, f10 - cVar.f26868a, f11 - cVar.f26869b);
            this.f26866h = false;
        }

        List f() {
            return this.f26859a;
        }
    }

    private class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f26868a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f26869b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f26870c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f26871d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f26872e = false;

        c(float f10, float f11, float f12, float f13) {
            this.f26870c = 0.0f;
            this.f26871d = 0.0f;
            this.f26868a = f10;
            this.f26869b = f11;
            double dSqrt = Math.sqrt((f12 * f12) + (f13 * f13));
            if (dSqrt != 0.0d) {
                this.f26870c = (float) (((double) f12) / dSqrt);
                this.f26871d = (float) (((double) f13) / dSqrt);
            }
        }

        void a(float f10, float f11) {
            float f12 = f10 - this.f26868a;
            float f13 = f11 - this.f26869b;
            double dSqrt = Math.sqrt((f12 * f12) + (f13 * f13));
            if (dSqrt != 0.0d) {
                f12 = (float) (((double) f12) / dSqrt);
                f13 = (float) (((double) f13) / dSqrt);
            }
            float f14 = this.f26870c;
            if (f12 != (-f14) || f13 != (-this.f26871d)) {
                this.f26870c = f14 + f12;
                this.f26871d += f13;
            } else {
                this.f26872e = true;
                this.f26870c = -f13;
                this.f26871d = f12;
            }
        }

        void b(c cVar) {
            float f10 = cVar.f26870c;
            float f11 = this.f26870c;
            if (f10 == (-f11)) {
                float f12 = cVar.f26871d;
                if (f12 == (-this.f26871d)) {
                    this.f26872e = true;
                    this.f26870c = -f12;
                    this.f26871d = cVar.f26870c;
                    return;
                }
            }
            this.f26870c = f11 + f10;
            this.f26871d += cVar.f26871d;
        }

        public String toString() {
            return "(" + this.f26868a + "," + this.f26869b + " " + this.f26870c + "," + this.f26871d + ")";
        }
    }

    private class d implements p019b4.g.InterfaceC1915x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Path f26874a = new Path();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f26875b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f26876c;

        d(p019b4.g.C1914w c1914w) {
            if (c1914w == null) {
                return;
            }
            c1914w.h(this);
        }

        @Override // p019b4.g.InterfaceC1915x
        public void a(float f10, float f11, float f12, float f13) {
            this.f26874a.quadTo(f10, f11, f12, f13);
            this.f26875b = f12;
            this.f26876c = f13;
        }

        @Override // p019b4.g.InterfaceC1915x
        public void b(float f10, float f11) {
            this.f26874a.moveTo(f10, f11);
            this.f26875b = f10;
            this.f26876c = f11;
        }

        @Override // p019b4.g.InterfaceC1915x
        public void c(float f10, float f11, float f12, float f13, float f14, float f15) {
            this.f26874a.cubicTo(f10, f11, f12, f13, f14, f15);
            this.f26875b = f14;
            this.f26876c = f15;
        }

        @Override // p019b4.g.InterfaceC1915x
        public void close() {
            this.f26874a.close();
        }

        @Override // p019b4.g.InterfaceC1915x
        public void d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            h.h(this.f26875b, this.f26876c, f10, f11, f12, z10, z11, f13, f14, this);
            this.f26875b = f13;
            this.f26876c = f14;
        }

        @Override // p019b4.g.InterfaceC1915x
        public void e(float f10, float f11) {
            this.f26874a.lineTo(f10, f11);
            this.f26875b = f10;
            this.f26876c = f11;
        }

        Path f() {
            return this.f26874a;
        }
    }

    private class e extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Path f26878e;

        e(Path path, float f10, float f11) {
            super(f10, f11);
            this.f26878e = path;
        }

        @Override // b4.h.f, b4.h.j
        public void b(String str) {
            String str2;
            if (h.this.Y0()) {
                if (h.this.f26851d.f26888b) {
                    str2 = str;
                    h.this.f26848a.drawTextOnPath(str2, this.f26878e, this.f26880b, this.f26881c, h.this.f26851d.f26890d);
                } else {
                    str2 = str;
                }
                if (h.this.f26851d.f26889c) {
                    h.this.f26848a.drawTextOnPath(str2, this.f26878e, this.f26880b, this.f26881c, h.this.f26851d.f26891e);
                }
            } else {
                str2 = str;
            }
            this.f26880b += h.this.f26851d.f26890d.measureText(str2);
        }
    }

    private class f extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f26880b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f26881c;

        f(float f10, float f11) {
            super(h.this, null);
            this.f26880b = f10;
            this.f26881c = f11;
        }

        @Override // b4.h.j
        public void b(String str) {
            h.y("TextSequence render", new Object[0]);
            if (h.this.Y0()) {
                if (h.this.f26851d.f26888b) {
                    h.this.f26848a.drawText(str, this.f26880b, this.f26881c, h.this.f26851d.f26890d);
                }
                if (h.this.f26851d.f26889c) {
                    h.this.f26848a.drawText(str, this.f26880b, this.f26881c, h.this.f26851d.f26891e);
                }
            }
            this.f26880b += h.this.f26851d.f26890d.measureText(str);
        }
    }

    private class g extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f26883b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f26884c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Path f26885d;

        g(float f10, float f11, Path path) {
            super(h.this, null);
            this.f26883b = f10;
            this.f26884c = f11;
            this.f26885d = path;
        }

        @Override // b4.h.j
        public boolean a(b4.g.Y y10) {
            if (!(y10 instanceof b4.g.Z)) {
                return true;
            }
            h.Z0("Using <textPath> elements in a clip path is not supported.", new Object[0]);
            return false;
        }

        @Override // b4.h.j
        public void b(String str) {
            String str2;
            if (h.this.Y0()) {
                Path path = new Path();
                str2 = str;
                h.this.f26851d.f26890d.getTextPath(str2, 0, str.length(), this.f26883b, this.f26884c, path);
                this.f26885d.addPath(path);
            } else {
                str2 = str;
            }
            this.f26883b += h.this.f26851d.f26890d.measureText(str2);
        }
    }

    private class i extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f26896b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f26897c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        RectF f26898d;

        i(float f10, float f11) {
            super(h.this, null);
            this.f26898d = new RectF();
            this.f26896b = f10;
            this.f26897c = f11;
        }

        @Override // b4.h.j
        public boolean a(b4.g.Y y10) {
            if (!(y10 instanceof b4.g.Z)) {
                return true;
            }
            b4.g.Z z10 = (b4.g.Z) y10;
            b4.g.N nS = y10.f26737a.s(z10.f26750o);
            if (nS == null) {
                h.F("TextPath path reference '%s' not found", z10.f26750o);
                return false;
            }
            p019b4.g.C1913v c1913v = (p019b4.g.C1913v) nS;
            Path pathF = h.this.new d(c1913v.f26832o).f();
            Matrix matrix = c1913v.f26804n;
            if (matrix != null) {
                pathF.transform(matrix);
            }
            RectF rectF = new RectF();
            pathF.computeBounds(rectF, true);
            this.f26898d.union(rectF);
            return false;
        }

        @Override // b4.h.j
        public void b(String str) {
            if (h.this.Y0()) {
                Rect rect = new Rect();
                h.this.f26851d.f26890d.getTextBounds(str, 0, str.length(), rect);
                RectF rectF = new RectF(rect);
                rectF.offset(this.f26896b, this.f26897c);
                this.f26898d.union(rectF);
            }
            this.f26896b += h.this.f26851d.f26890d.measureText(str);
        }
    }

    private abstract class j {
        private j() {
        }

        public boolean a(b4.g.Y y10) {
            return true;
        }

        public abstract void b(String str);

        /* synthetic */ j(h hVar, a aVar) {
            this();
        }
    }

    h(Canvas canvas, float f10) {
        this.f26848a = canvas;
        this.f26849b = f10;
    }

    private boolean A() {
        Boolean bool = this.f26851d.f26887a.f26653Q;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    private void A0(b4.g.N n10) {
        if (n10 instanceof p019b4.g.InterfaceC1911t) {
            return;
        }
        S0();
        u(n10);
        if (n10 instanceof b4.g.F) {
            x0((b4.g.F) n10);
        } else if (n10 instanceof b4.g.e0) {
            E0((b4.g.e0) n10);
        } else if (n10 instanceof b4.g.S) {
            B0((b4.g.S) n10);
        } else if (n10 instanceof p019b4.g.C1904m) {
            q0((p019b4.g.C1904m) n10);
        } else if (n10 instanceof p019b4.g.C1906o) {
            r0((p019b4.g.C1906o) n10);
        } else if (n10 instanceof p019b4.g.C1913v) {
            t0((p019b4.g.C1913v) n10);
        } else if (n10 instanceof b4.g.B) {
            w0((b4.g.B) n10);
        } else if (n10 instanceof p019b4.g.C1896d) {
            o0((p019b4.g.C1896d) n10);
        } else if (n10 instanceof p019b4.g.C1900i) {
            p0((p019b4.g.C1900i) n10);
        } else if (n10 instanceof p019b4.g.C1908q) {
            s0((p019b4.g.C1908q) n10);
        } else if (n10 instanceof b4.g.A) {
            v0((b4.g.A) n10);
        } else if (n10 instanceof p019b4.g.C1917z) {
            u0((p019b4.g.C1917z) n10);
        } else if (n10 instanceof b4.g.W) {
            D0((b4.g.W) n10);
        }
        R0();
    }

    private void B(b4.g.K k10, Path path) {
        b4.g.O o10 = this.f26851d.f26887a.f26667r;
        if (o10 instanceof p019b4.g.C1912u) {
            b4.g.N nS = this.f26850c.s(((p019b4.g.C1912u) o10).f26830q);
            if (nS instanceof p019b4.g.C1916y) {
                L(k10, path, (p019b4.g.C1916y) nS);
                return;
            }
        }
        this.f26848a.drawPath(path, this.f26851d.f26890d);
    }

    private void B0(b4.g.S s10) {
        y("Switch render", new Object[0]);
        W0(this.f26851d, s10);
        if (A()) {
            Matrix matrix = s10.f26805o;
            if (matrix != null) {
                this.f26848a.concat(matrix);
            }
            p(s10);
            boolean zM0 = m0();
            K0(s10);
            if (zM0) {
                j0(s10);
            }
            U0(s10);
        }
    }

    private void C(Path path) {
        C0363h c0363h = this.f26851d;
        if (c0363h.f26887a.f26664b0 != b4.g.E.i.NonScalingStroke) {
            this.f26848a.drawPath(path, c0363h.f26891e);
            return;
        }
        Matrix matrix = this.f26848a.getMatrix();
        Path path2 = new Path();
        path.transform(matrix, path2);
        this.f26848a.setMatrix(new Matrix());
        Shader shader = this.f26851d.f26891e.getShader();
        Matrix matrix2 = new Matrix();
        if (shader != null) {
            shader.getLocalMatrix(matrix2);
            Matrix matrix3 = new Matrix(matrix2);
            matrix3.postConcat(matrix);
            shader.setLocalMatrix(matrix3);
        }
        this.f26848a.drawPath(path2, this.f26851d.f26891e);
        this.f26848a.setMatrix(matrix);
        if (shader != null) {
            shader.setLocalMatrix(matrix2);
        }
    }

    private void C0(b4.g.T t10, p019b4.g.C1894b c1894b) {
        y("Symbol render", new Object[0]);
        if (c1894b.f26760c == 0.0f || c1894b.f26761d == 0.0f) {
            return;
        }
        p019b4.e eVar = t10.f26739o;
        if (eVar == null) {
            eVar = p019b4.e.f26594e;
        }
        W0(this.f26851d, t10);
        C0363h c0363h = this.f26851d;
        c0363h.f26892f = c1894b;
        if (!c0363h.f26887a.f26648L.booleanValue()) {
            p019b4.g.C1894b c1894b2 = this.f26851d.f26892f;
            O0(c1894b2.f26758a, c1894b2.f26759b, c1894b2.f26760c, c1894b2.f26761d);
        }
        p019b4.g.C1894b c1894b3 = t10.f26745p;
        if (c1894b3 != null) {
            this.f26848a.concat(o(this.f26851d.f26892f, c1894b3, eVar));
            this.f26851d.f26893g = t10.f26745p;
        } else {
            Canvas canvas = this.f26848a;
            p019b4.g.C1894b c1894b4 = this.f26851d.f26892f;
            canvas.translate(c1894b4.f26758a, c1894b4.f26759b);
        }
        boolean zM0 = m0();
        F0(t10, true);
        if (zM0) {
            j0(t10);
        }
        U0(t10);
    }

    private float D(float f10, float f11, float f12, float f13) {
        return (f10 * f12) + (f11 * f13);
    }

    private void D0(b4.g.W w10) {
        y("Text render", new Object[0]);
        W0(this.f26851d, w10);
        if (A()) {
            Matrix matrix = w10.f26749s;
            if (matrix != null) {
                this.f26848a.concat(matrix);
            }
            List list = w10.f26754o;
            float fH = 0.0f;
            float fG = (list == null || list.size() == 0) ? 0.0f : ((p019b4.g.C1907p) w10.f26754o.get(0)).g(this);
            List list2 = w10.f26755p;
            float fH2 = (list2 == null || list2.size() == 0) ? 0.0f : ((p019b4.g.C1907p) w10.f26755p.get(0)).h(this);
            List list3 = w10.f26756q;
            float fG2 = (list3 == null || list3.size() == 0) ? 0.0f : ((p019b4.g.C1907p) w10.f26756q.get(0)).g(this);
            List list4 = w10.f26757r;
            if (list4 != null && list4.size() != 0) {
                fH = ((p019b4.g.C1907p) w10.f26757r.get(0)).h(this);
            }
            b4.g.E.f fVarO = O();
            if (fVarO != b4.g.E.f.Start) {
                float fN = n(w10);
                if (fVarO == b4.g.E.f.Middle) {
                    fN /= 2.0f;
                }
                fG -= fN;
            }
            if (w10.f26727h == null) {
                i iVar = new i(fG, fH2);
                E(w10, iVar);
                RectF rectF = iVar.f26898d;
                w10.f26727h = new p019b4.g.C1894b(rectF.left, rectF.top, rectF.width(), iVar.f26898d.height());
            }
            U0(w10);
            r(w10);
            p(w10);
            boolean zM0 = m0();
            E(w10, new f(fG + fG2, fH2 + fH));
            if (zM0) {
                j0(w10);
            }
        }
    }

    private void E(b4.g.Y y10, j jVar) {
        if (A()) {
            Iterator it = y10.f26716i.iterator();
            boolean z10 = true;
            while (it.hasNext()) {
                b4.g.N n10 = (b4.g.N) it.next();
                if (n10 instanceof b4.g.c0) {
                    jVar.b(T0(((b4.g.c0) n10).f26766c, z10, !it.hasNext()));
                } else {
                    l0(n10, jVar);
                }
                z10 = false;
            }
        }
    }

    private void E0(b4.g.e0 e0Var) {
        y("Use render", new Object[0]);
        p019b4.g.C1907p c1907p = e0Var.f26785s;
        if (c1907p == null || !c1907p.j()) {
            p019b4.g.C1907p c1907p2 = e0Var.f26786t;
            if (c1907p2 == null || !c1907p2.j()) {
                W0(this.f26851d, e0Var);
                if (A()) {
                    b4.g.N nS = e0Var.f26737a.s(e0Var.f26782p);
                    if (nS == null) {
                        F("Use reference '%s' not found", e0Var.f26782p);
                        return;
                    }
                    Matrix matrix = e0Var.f26805o;
                    if (matrix != null) {
                        this.f26848a.concat(matrix);
                    }
                    p019b4.g.C1907p c1907p3 = e0Var.f26783q;
                    float fG = c1907p3 != null ? c1907p3.g(this) : 0.0f;
                    p019b4.g.C1907p c1907p4 = e0Var.f26784r;
                    this.f26848a.translate(fG, c1907p4 != null ? c1907p4.h(this) : 0.0f);
                    p(e0Var);
                    boolean zM0 = m0();
                    i0(e0Var);
                    if (nS instanceof b4.g.F) {
                        p019b4.g.C1894b c1894bF0 = f0(null, null, e0Var.f26785s, e0Var.f26786t);
                        S0();
                        y0((b4.g.F) nS, c1894bF0);
                        R0();
                    } else if (nS instanceof b4.g.T) {
                        p019b4.g.C1907p c1907p5 = e0Var.f26785s;
                        if (c1907p5 == null) {
                            c1907p5 = new p019b4.g.C1907p(100.0f, b4.g.d0.percent);
                        }
                        p019b4.g.C1907p c1907p6 = e0Var.f26786t;
                        if (c1907p6 == null) {
                            c1907p6 = new p019b4.g.C1907p(100.0f, b4.g.d0.percent);
                        }
                        p019b4.g.C1894b c1894bF1 = f0(null, null, c1907p5, c1907p6);
                        S0();
                        C0((b4.g.T) nS, c1894bF1);
                        R0();
                    } else {
                        A0(nS);
                    }
                    h0();
                    if (zM0) {
                        j0(e0Var);
                    }
                    U0(e0Var);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void F(String str, Object... objArr) {
        Log.e("SVGAndroidRenderer", String.format(str, objArr));
    }

    private void F0(b4.g.J j10, boolean z10) {
        if (z10) {
            i0(j10);
        }
        Iterator it = j10.e().iterator();
        while (it.hasNext()) {
            A0((b4.g.N) it.next());
        }
        if (z10) {
            h0();
        }
    }

    private void G(b4.g.Y y10, StringBuilder sb2) {
        Iterator it = y10.f26716i.iterator();
        boolean z10 = true;
        while (it.hasNext()) {
            b4.g.N n10 = (b4.g.N) it.next();
            if (n10 instanceof b4.g.Y) {
                G((b4.g.Y) n10, sb2);
            } else if (n10 instanceof b4.g.c0) {
                sb2.append(T0(((b4.g.c0) n10).f26766c, z10, !it.hasNext()));
            }
            z10 = false;
        }
    }

    private void H(p019b4.g.AbstractC1901j abstractC1901j, String str) {
        b4.g.N nS = abstractC1901j.f26737a.s(str);
        if (nS == null) {
            Z0("Gradient reference '%s' not found", str);
            return;
        }
        if (!(nS instanceof p019b4.g.AbstractC1901j)) {
            F("Gradient href attributes must point to other gradient elements", new Object[0]);
            return;
        }
        if (nS == abstractC1901j) {
            F("Circular reference in gradient href attribute '%s'", str);
            return;
        }
        p019b4.g.AbstractC1901j abstractC1901j2 = (p019b4.g.AbstractC1901j) nS;
        if (abstractC1901j.f26796i == null) {
            abstractC1901j.f26796i = abstractC1901j2.f26796i;
        }
        if (abstractC1901j.f26797j == null) {
            abstractC1901j.f26797j = abstractC1901j2.f26797j;
        }
        if (abstractC1901j.f26798k == null) {
            abstractC1901j.f26798k = abstractC1901j2.f26798k;
        }
        if (abstractC1901j.f26795h.isEmpty()) {
            abstractC1901j.f26795h = abstractC1901j2.f26795h;
        }
        try {
            if (abstractC1901j instanceof b4.g.M) {
                I((b4.g.M) abstractC1901j, (b4.g.M) nS);
            } else {
                J((b4.g.Q) abstractC1901j, (b4.g.Q) nS);
            }
        } catch (ClassCastException unused) {
        }
        String str2 = abstractC1901j2.f26799l;
        if (str2 != null) {
            H(abstractC1901j, str2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0101, code lost:
    
        if (r7 != 8) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void H0(p019b4.g.C1909r r12, b4.h.c r13) {
        /*
            Method dump skipped, instruction units count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p019b4.h.H0(b4.g$r, b4.h$c):void");
    }

    private void I(b4.g.M m10, b4.g.M m11) {
        if (m10.f26733m == null) {
            m10.f26733m = m11.f26733m;
        }
        if (m10.f26734n == null) {
            m10.f26734n = m11.f26734n;
        }
        if (m10.f26735o == null) {
            m10.f26735o = m11.f26735o;
        }
        if (m10.f26736p == null) {
            m10.f26736p = m11.f26736p;
        }
    }

    private void I0(p019b4.g.AbstractC1903l abstractC1903l) {
        p019b4.g.C1909r c1909r;
        p019b4.g.C1909r c1909r2;
        p019b4.g.C1909r c1909r3;
        List listK;
        int size;
        b4.g.E e10 = this.f26851d.f26887a;
        String str = e10.f26650N;
        if (str == null && e10.f26651O == null && e10.f26652P == null) {
            return;
        }
        if (str == null) {
            c1909r = null;
        } else {
            b4.g.N nS = abstractC1903l.f26737a.s(str);
            if (nS != null) {
                c1909r = (p019b4.g.C1909r) nS;
            } else {
                F("Marker reference '%s' not found", this.f26851d.f26887a.f26650N);
                c1909r = null;
            }
        }
        String str2 = this.f26851d.f26887a.f26651O;
        if (str2 == null) {
            c1909r2 = null;
        } else {
            b4.g.N nS2 = abstractC1903l.f26737a.s(str2);
            if (nS2 != null) {
                c1909r2 = (p019b4.g.C1909r) nS2;
            } else {
                F("Marker reference '%s' not found", this.f26851d.f26887a.f26651O);
                c1909r2 = null;
            }
        }
        String str3 = this.f26851d.f26887a.f26652P;
        if (str3 == null) {
            c1909r3 = null;
        } else {
            b4.g.N nS3 = abstractC1903l.f26737a.s(str3);
            if (nS3 != null) {
                c1909r3 = (p019b4.g.C1909r) nS3;
            } else {
                F("Marker reference '%s' not found", this.f26851d.f26887a.f26652P);
                c1909r3 = null;
            }
        }
        if (abstractC1903l instanceof p019b4.g.C1913v) {
            listK = new b(((p019b4.g.C1913v) abstractC1903l).f26832o).f();
        } else {
            listK = abstractC1903l instanceof p019b4.g.C1908q ? k((p019b4.g.C1908q) abstractC1903l) : l((p019b4.g.C1917z) abstractC1903l);
        }
        if (listK == null || (size = listK.size()) == 0) {
            return;
        }
        b4.g.E e11 = this.f26851d.f26887a;
        e11.f26652P = null;
        e11.f26651O = null;
        e11.f26650N = null;
        if (c1909r != null) {
            H0(c1909r, (c) listK.get(0));
        }
        if (c1909r2 != null && listK.size() > 2) {
            c cVarN0 = (c) listK.get(0);
            c cVar = (c) listK.get(1);
            int i10 = 1;
            while (i10 < size - 1) {
                i10++;
                c cVar2 = (c) listK.get(i10);
                cVarN0 = cVar.f26872e ? n0(cVarN0, cVar, cVar2) : cVar;
                H0(c1909r2, cVarN0);
                cVar = cVar2;
            }
        }
        if (c1909r3 != null) {
            H0(c1909r3, (c) listK.get(size - 1));
        }
    }

    private void J(b4.g.Q q10, b4.g.Q q11) {
        if (q10.f26740m == null) {
            q10.f26740m = q11.f26740m;
        }
        if (q10.f26741n == null) {
            q10.f26741n = q11.f26741n;
        }
        if (q10.f26742o == null) {
            q10.f26742o = q11.f26742o;
        }
        if (q10.f26743p == null) {
            q10.f26743p = q11.f26743p;
        }
        if (q10.f26744q == null) {
            q10.f26744q = q11.f26744q;
        }
    }

    private void J0(p019b4.g.C1910s c1910s, b4.g.K k10, p019b4.g.C1894b c1894b) {
        float fG;
        float fH;
        y("Mask render", new Object[0]);
        Boolean bool = c1910s.f26824o;
        if (bool == null || !bool.booleanValue()) {
            p019b4.g.C1907p c1907p = c1910s.f26828s;
            float f10 = c1907p != null ? c1907p.f(this, 1.0f) : 1.2f;
            p019b4.g.C1907p c1907p2 = c1910s.f26829t;
            float f11 = c1907p2 != null ? c1907p2.f(this, 1.0f) : 1.2f;
            fG = f10 * c1894b.f26760c;
            fH = f11 * c1894b.f26761d;
        } else {
            p019b4.g.C1907p c1907p3 = c1910s.f26828s;
            fG = c1907p3 != null ? c1907p3.g(this) : c1894b.f26760c;
            p019b4.g.C1907p c1907p4 = c1910s.f26829t;
            fH = c1907p4 != null ? c1907p4.h(this) : c1894b.f26761d;
        }
        if (fG == 0.0f || fH == 0.0f) {
            return;
        }
        S0();
        C0363h c0363hM = M(c1910s);
        this.f26851d = c0363hM;
        c0363hM.f26887a.f26639C = Float.valueOf(1.0f);
        boolean zM0 = m0();
        this.f26848a.save();
        Boolean bool2 = c1910s.f26825p;
        if (bool2 != null && !bool2.booleanValue()) {
            this.f26848a.translate(c1894b.f26758a, c1894b.f26759b);
            this.f26848a.scale(c1894b.f26760c, c1894b.f26761d);
        }
        F0(c1910s, false);
        this.f26848a.restore();
        if (zM0) {
            k0(k10, c1894b);
        }
        R0();
    }

    private void K(p019b4.g.C1916y c1916y, String str) {
        b4.g.N nS = c1916y.f26737a.s(str);
        if (nS == null) {
            Z0("Pattern reference '%s' not found", str);
            return;
        }
        if (!(nS instanceof p019b4.g.C1916y)) {
            F("Pattern href attributes must point to other pattern elements", new Object[0]);
            return;
        }
        if (nS == c1916y) {
            F("Circular reference in pattern href attribute '%s'", str);
            return;
        }
        p019b4.g.C1916y c1916y2 = (p019b4.g.C1916y) nS;
        if (c1916y.f26838q == null) {
            c1916y.f26838q = c1916y2.f26838q;
        }
        if (c1916y.f26839r == null) {
            c1916y.f26839r = c1916y2.f26839r;
        }
        if (c1916y.f26840s == null) {
            c1916y.f26840s = c1916y2.f26840s;
        }
        if (c1916y.f26841t == null) {
            c1916y.f26841t = c1916y2.f26841t;
        }
        if (c1916y.f26842u == null) {
            c1916y.f26842u = c1916y2.f26842u;
        }
        if (c1916y.f26843v == null) {
            c1916y.f26843v = c1916y2.f26843v;
        }
        if (c1916y.f26844w == null) {
            c1916y.f26844w = c1916y2.f26844w;
        }
        if (c1916y.f26716i.isEmpty()) {
            c1916y.f26716i = c1916y2.f26716i;
        }
        if (c1916y.f26745p == null) {
            c1916y.f26745p = c1916y2.f26745p;
        }
        if (c1916y.f26739o == null) {
            c1916y.f26739o = c1916y2.f26739o;
        }
        String str2 = c1916y2.f26845x;
        if (str2 != null) {
            K(c1916y, str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void K0(b4.g.S s10) {
        Set setA;
        String language = Locale.getDefault().getLanguage();
        p019b4.g.k();
        for (b4.g.N n10 : s10.e()) {
            if (n10 instanceof b4.g.G) {
                b4.g.G g10 = (b4.g.G) n10;
                if (g10.b() == null && ((setA = g10.a()) == null || (!setA.isEmpty() && setA.contains(language)))) {
                    Set setG = g10.g();
                    if (setG != null) {
                        if (f26847i == null) {
                            V();
                        }
                        if (setG.isEmpty() || !f26847i.containsAll(setG)) {
                        }
                    }
                    Set setM = g10.m();
                    if (setM != null) {
                        setM.isEmpty();
                    } else {
                        Set setN = g10.n();
                        if (setN == null) {
                            A0(n10);
                            return;
                        }
                        setN.isEmpty();
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x015a  */
    private void L(b4.g.K k10, Path path, p019b4.g.C1916y c1916y) {
        float fG;
        float fH;
        float fH2;
        float fG2;
        boolean z10;
        boolean z11;
        Boolean bool = c1916y.f26838q;
        boolean z12 = bool != null && bool.booleanValue();
        String str = c1916y.f26845x;
        if (str != null) {
            K(c1916y, str);
        }
        if (z12) {
            p019b4.g.C1907p c1907p = c1916y.f26841t;
            fG = c1907p != null ? c1907p.g(this) : 0.0f;
            p019b4.g.C1907p c1907p2 = c1916y.f26842u;
            fH2 = c1907p2 != null ? c1907p2.h(this) : 0.0f;
            p019b4.g.C1907p c1907p3 = c1916y.f26843v;
            fG2 = c1907p3 != null ? c1907p3.g(this) : 0.0f;
            p019b4.g.C1907p c1907p4 = c1916y.f26844w;
            fH = c1907p4 != null ? c1907p4.h(this) : 0.0f;
        } else {
            p019b4.g.C1907p c1907p5 = c1916y.f26841t;
            float f10 = c1907p5 != null ? c1907p5.f(this, 1.0f) : 0.0f;
            p019b4.g.C1907p c1907p6 = c1916y.f26842u;
            float f11 = c1907p6 != null ? c1907p6.f(this, 1.0f) : 0.0f;
            p019b4.g.C1907p c1907p7 = c1916y.f26843v;
            float f12 = c1907p7 != null ? c1907p7.f(this, 1.0f) : 0.0f;
            p019b4.g.C1907p c1907p8 = c1916y.f26844w;
            float f13 = c1907p8 != null ? c1907p8.f(this, 1.0f) : 0.0f;
            p019b4.g.C1894b c1894b = k10.f26727h;
            float f14 = c1894b.f26758a;
            float f15 = c1894b.f26760c;
            fG = (f10 * f15) + f14;
            float f16 = c1894b.f26759b;
            float f17 = c1894b.f26761d;
            float f18 = f12 * f15;
            fH = f13 * f17;
            fH2 = (f11 * f17) + f16;
            fG2 = f18;
        }
        if (fG2 == 0.0f || fH == 0.0f) {
            return;
        }
        p019b4.e eVar = c1916y.f26739o;
        if (eVar == null) {
            eVar = p019b4.e.f26594e;
        }
        S0();
        this.f26848a.clipPath(path);
        C0363h c0363h = new C0363h();
        V0(c0363h, b4.g.E.c());
        c0363h.f26887a.f26648L = Boolean.FALSE;
        this.f26851d = N(c1916y, c0363h);
        p019b4.g.C1894b c1894b2 = k10.f26727h;
        Matrix matrix = c1916y.f26840s;
        if (matrix != null) {
            this.f26848a.concat(matrix);
            Matrix matrix2 = new Matrix();
            if (c1916y.f26840s.invert(matrix2)) {
                p019b4.g.C1894b c1894b3 = k10.f26727h;
                float f19 = c1894b3.f26758a;
                float f20 = c1894b3.f26759b;
                float fB = c1894b3.b();
                p019b4.g.C1894b c1894b4 = k10.f26727h;
                z10 = false;
                float f21 = c1894b4.f26759b;
                float fB2 = c1894b4.b();
                z11 = true;
                float fC = k10.f26727h.c();
                p019b4.g.C1894b c1894b5 = k10.f26727h;
                float[] fArr = {f19, f20, fB, f21, fB2, fC, c1894b5.f26758a, c1894b5.c()};
                matrix2.mapPoints(fArr);
                float f22 = fArr[0];
                float f23 = fArr[1];
                RectF rectF = new RectF(f22, f23, f22, f23);
                for (int i10 = 2; i10 <= 6; i10 += 2) {
                    float f24 = fArr[i10];
                    if (f24 < rectF.left) {
                        rectF.left = f24;
                    }
                    if (f24 > rectF.right) {
                        rectF.right = f24;
                    }
                    float f25 = fArr[i10 + 1];
                    if (f25 < rectF.top) {
                        rectF.top = f25;
                    }
                    if (f25 > rectF.bottom) {
                        rectF.bottom = f25;
                    }
                }
                float f26 = rectF.left;
                float f27 = rectF.top;
                c1894b2 = new p019b4.g.C1894b(f26, f27, rectF.right - f26, rectF.bottom - f27);
            } else {
                z10 = false;
                z11 = true;
            }
        } else {
            z10 = false;
            z11 = true;
        }
        float fFloor = fG + (((float) Math.floor((c1894b2.f26758a - fG) / fG2)) * fG2);
        float fB3 = c1894b2.b();
        float fC2 = c1894b2.c();
        p019b4.g.C1894b c1894b6 = new p019b4.g.C1894b(0.0f, 0.0f, fG2, fH);
        boolean zM0 = m0();
        for (float fFloor2 = fH2 + (((float) Math.floor((c1894b2.f26759b - fH2) / fH)) * fH); fFloor2 < fC2; fFloor2 += fH) {
            float f28 = fFloor;
            while (f28 < fB3) {
                c1894b6.f26758a = f28;
                c1894b6.f26759b = fFloor2;
                S0();
                if (!this.f26851d.f26887a.f26648L.booleanValue()) {
                    O0(c1894b6.f26758a, c1894b6.f26759b, c1894b6.f26760c, c1894b6.f26761d);
                }
                p019b4.g.C1894b c1894b7 = c1916y.f26745p;
                if (c1894b7 != null) {
                    this.f26848a.concat(o(c1894b6, c1894b7, eVar));
                } else {
                    Boolean bool2 = c1916y.f26839r;
                    boolean z13 = (bool2 == null || bool2.booleanValue()) ? z11 : z10;
                    this.f26848a.translate(f28, fFloor2);
                    if (!z13) {
                        Canvas canvas = this.f26848a;
                        p019b4.g.C1894b c1894b8 = k10.f26727h;
                        canvas.scale(c1894b8.f26760c, c1894b8.f26761d);
                    }
                }
                Iterator it = c1916y.f26716i.iterator();
                while (it.hasNext()) {
                    A0((b4.g.N) it.next());
                }
                R0();
                f28 += fG2;
                fFloor = fFloor;
            }
        }
        if (zM0) {
            j0(c1916y);
        }
        R0();
    }

    private void L0(b4.g.Z z10) {
        y("TextPath render", new Object[0]);
        W0(this.f26851d, z10);
        if (A() && Y0()) {
            b4.g.N nS = z10.f26737a.s(z10.f26750o);
            if (nS == null) {
                F("TextPath reference '%s' not found", z10.f26750o);
                return;
            }
            p019b4.g.C1913v c1913v = (p019b4.g.C1913v) nS;
            Path pathF = new d(c1913v.f26832o).f();
            Matrix matrix = c1913v.f26804n;
            if (matrix != null) {
                pathF.transform(matrix);
            }
            PathMeasure pathMeasure = new PathMeasure(pathF, false);
            p019b4.g.C1907p c1907p = z10.f26751p;
            float f10 = c1907p != null ? c1907p.f(this, pathMeasure.getLength()) : 0.0f;
            b4.g.E.f fVarO = O();
            if (fVarO != b4.g.E.f.Start) {
                float fN = n(z10);
                if (fVarO == b4.g.E.f.Middle) {
                    fN /= 2.0f;
                }
                f10 -= fN;
            }
            r((b4.g.K) z10.d());
            boolean zM0 = m0();
            E(z10, new e(pathF, f10, 0.0f));
            if (zM0) {
                j0(z10);
            }
        }
    }

    private C0363h M(b4.g.N n10) {
        C0363h c0363h = new C0363h();
        V0(c0363h, b4.g.E.c());
        return N(n10, c0363h);
    }

    private boolean M0() {
        return this.f26851d.f26887a.f26639C.floatValue() < 1.0f || this.f26851d.f26887a.f26659W != null;
    }

    private C0363h N(b4.g.N n10, C0363h c0363h) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (n10 instanceof b4.g.L) {
                arrayList.add(0, (b4.g.L) n10);
            }
            Object obj = n10.f26738b;
            if (obj == null) {
                break;
            }
            n10 = (b4.g.N) obj;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            W0(c0363h, (b4.g.L) it.next());
        }
        C0363h c0363h2 = this.f26851d;
        c0363h.f26893g = c0363h2.f26893g;
        c0363h.f26892f = c0363h2.f26892f;
        return c0363h;
    }

    private void N0() {
        this.f26851d = new C0363h();
        this.f26852e = new Stack();
        V0(this.f26851d, b4.g.E.c());
        C0363h c0363h = this.f26851d;
        c0363h.f26892f = null;
        c0363h.f26894h = false;
        this.f26852e.push(new C0363h(c0363h));
        this.f26854g = new Stack();
        this.f26853f = new Stack();
    }

    private b4.g.E.f O() {
        b4.g.E.f fVar;
        b4.g.E e10 = this.f26851d.f26887a;
        if (e10.f26646J == b4.g.E.h.LTR || (fVar = e10.f26647K) == b4.g.E.f.Middle) {
            return e10.f26647K;
        }
        b4.g.E.f fVar2 = b4.g.E.f.Start;
        return fVar == fVar2 ? b4.g.E.f.End : fVar2;
    }

    private void O0(float f10, float f11, float f12, float f13) {
        float fG = f12 + f10;
        float fH = f13 + f11;
        p019b4.g.C1895c c1895c = this.f26851d.f26887a.f26649M;
        if (c1895c != null) {
            f10 += c1895c.f26765d.g(this);
            f11 += this.f26851d.f26887a.f26649M.f26762a.h(this);
            fG -= this.f26851d.f26887a.f26649M.f26763b.g(this);
            fH -= this.f26851d.f26887a.f26649M.f26764c.h(this);
        }
        this.f26848a.clipRect(f10, f11, fG, fH);
    }

    private Path.FillType P() {
        b4.g.E.a aVar = this.f26851d.f26887a.f26658V;
        return (aVar == null || aVar != b4.g.E.a.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    private void P0(C0363h c0363h, boolean z10, b4.g.O o10) {
        int i10;
        b4.g.E e10 = c0363h.f26887a;
        float fFloatValue = (z10 ? e10.f26669t : e10.f26671v).floatValue();
        if (o10 instanceof p019b4.g.C1898f) {
            i10 = ((p019b4.g.C1898f) o10).f26789q;
        } else if (!(o10 instanceof p019b4.g.C0362g)) {
            return;
        } else {
            i10 = c0363h.f26887a.f26640D.f26789q;
        }
        int iX = x(i10, fFloatValue);
        if (z10) {
            c0363h.f26890d.setColor(iX);
        } else {
            c0363h.f26891e.setColor(iX);
        }
    }

    private void Q0(boolean z10, b4.g.C c10) {
        if (z10) {
            if (W(c10.f26730e, 2147483648L)) {
                C0363h c0363h = this.f26851d;
                b4.g.E e10 = c0363h.f26887a;
                b4.g.O o10 = c10.f26730e.f26660X;
                e10.f26667r = o10;
                c0363h.f26888b = o10 != null;
            }
            if (W(c10.f26730e, 4294967296L)) {
                this.f26851d.f26887a.f26669t = c10.f26730e.f26661Y;
            }
            if (W(c10.f26730e, 6442450944L)) {
                C0363h c0363h2 = this.f26851d;
                P0(c0363h2, z10, c0363h2.f26887a.f26667r);
                return;
            }
            return;
        }
        if (W(c10.f26730e, 2147483648L)) {
            C0363h c0363h3 = this.f26851d;
            b4.g.E e11 = c0363h3.f26887a;
            b4.g.O o11 = c10.f26730e.f26660X;
            e11.f26670u = o11;
            c0363h3.f26889c = o11 != null;
        }
        if (W(c10.f26730e, 4294967296L)) {
            this.f26851d.f26887a.f26671v = c10.f26730e.f26661Y;
        }
        if (W(c10.f26730e, 6442450944L)) {
            C0363h c0363h4 = this.f26851d;
            P0(c0363h4, z10, c0363h4.f26887a.f26670u);
        }
    }

    private void R0() {
        this.f26848a.restore();
        this.f26851d = (C0363h) this.f26852e.pop();
    }

    private void S0() {
        this.f26848a.save();
        this.f26852e.push(this.f26851d);
        this.f26851d = new C0363h(this.f26851d);
    }

    private String T0(String str, boolean z10, boolean z11) {
        if (this.f26851d.f26894h) {
            return str.replaceAll("[\\n\\t]", " ");
        }
        String strReplaceAll = str.replaceAll("\\n", "").replaceAll("\\t", " ");
        if (z10) {
            strReplaceAll = strReplaceAll.replaceAll("^\\s+", "");
        }
        if (z11) {
            strReplaceAll = strReplaceAll.replaceAll("\\s+$", "");
        }
        return strReplaceAll.replaceAll("\\s{2,}", " ");
    }

    private Path.FillType U() {
        b4.g.E.a aVar = this.f26851d.f26887a.f26668s;
        return (aVar == null || aVar != b4.g.E.a.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    private void U0(b4.g.K k10) {
        if (k10.f26738b == null || k10.f26727h == null) {
            return;
        }
        Matrix matrix = new Matrix();
        if (((Matrix) this.f26854g.peek()).invert(matrix)) {
            p019b4.g.C1894b c1894b = k10.f26727h;
            float f10 = c1894b.f26758a;
            float f11 = c1894b.f26759b;
            float fB = c1894b.b();
            p019b4.g.C1894b c1894b2 = k10.f26727h;
            float f12 = c1894b2.f26759b;
            float fB2 = c1894b2.b();
            float fC = k10.f26727h.c();
            p019b4.g.C1894b c1894b3 = k10.f26727h;
            float[] fArr = {f10, f11, fB, f12, fB2, fC, c1894b3.f26758a, c1894b3.c()};
            matrix.preConcat(this.f26848a.getMatrix());
            matrix.mapPoints(fArr);
            float f13 = fArr[0];
            float f14 = fArr[1];
            RectF rectF = new RectF(f13, f14, f13, f14);
            for (int i10 = 2; i10 <= 6; i10 += 2) {
                float f15 = fArr[i10];
                if (f15 < rectF.left) {
                    rectF.left = f15;
                }
                if (f15 > rectF.right) {
                    rectF.right = f15;
                }
                float f16 = fArr[i10 + 1];
                if (f16 < rectF.top) {
                    rectF.top = f16;
                }
                if (f16 > rectF.bottom) {
                    rectF.bottom = f16;
                }
            }
            b4.g.K k11 = (b4.g.K) this.f26853f.peek();
            p019b4.g.C1894b c1894b4 = k11.f26727h;
            if (c1894b4 == null) {
                k11.f26727h = p019b4.g.C1894b.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
            } else {
                c1894b4.e(p019b4.g.C1894b.a(rectF.left, rectF.top, rectF.right, rectF.bottom));
            }
        }
    }

    private static synchronized void V() {
        HashSet hashSet = new HashSet();
        f26847i = hashSet;
        hashSet.add("Structure");
        f26847i.add("BasicStructure");
        f26847i.add("ConditionalProcessing");
        f26847i.add("Image");
        f26847i.add("Style");
        f26847i.add("ViewportAttribute");
        f26847i.add("Shape");
        f26847i.add("BasicText");
        f26847i.add("PaintAttribute");
        f26847i.add("BasicPaintAttribute");
        f26847i.add("OpacityAttribute");
        f26847i.add("BasicGraphicsAttribute");
        f26847i.add("Marker");
        f26847i.add("Gradient");
        f26847i.add("Pattern");
        f26847i.add("Clip");
        f26847i.add("BasicClip");
        f26847i.add("Mask");
        f26847i.add("View");
    }

    private void V0(C0363h c0363h, b4.g.E e10) {
        if (W(e10, 4096L)) {
            c0363h.f26887a.f26640D = e10.f26640D;
        }
        if (W(e10, 2048L)) {
            c0363h.f26887a.f26639C = e10.f26639C;
        }
        if (W(e10, 1L)) {
            c0363h.f26887a.f26667r = e10.f26667r;
            b4.g.O o10 = e10.f26667r;
            c0363h.f26888b = (o10 == null || o10 == p019b4.g.C1898f.f26788s) ? false : true;
        }
        if (W(e10, 4L)) {
            c0363h.f26887a.f26669t = e10.f26669t;
        }
        if (W(e10, 6149L)) {
            P0(c0363h, true, c0363h.f26887a.f26667r);
        }
        if (W(e10, 2L)) {
            c0363h.f26887a.f26668s = e10.f26668s;
        }
        if (W(e10, 8L)) {
            c0363h.f26887a.f26670u = e10.f26670u;
            b4.g.O o11 = e10.f26670u;
            c0363h.f26889c = (o11 == null || o11 == p019b4.g.C1898f.f26788s) ? false : true;
        }
        if (W(e10, 16L)) {
            c0363h.f26887a.f26671v = e10.f26671v;
        }
        if (W(e10, 6168L)) {
            P0(c0363h, false, c0363h.f26887a.f26670u);
        }
        if (W(e10, 34359738368L)) {
            c0363h.f26887a.f26664b0 = e10.f26664b0;
        }
        if (W(e10, 32L)) {
            b4.g.E e11 = c0363h.f26887a;
            p019b4.g.C1907p c1907p = e10.f26672w;
            e11.f26672w = c1907p;
            c0363h.f26891e.setStrokeWidth(c1907p.e(this));
        }
        if (W(e10, 64L)) {
            c0363h.f26887a.f26673x = e10.f26673x;
            int i10 = a.f26857b[e10.f26673x.ordinal()];
            if (i10 == 1) {
                c0363h.f26891e.setStrokeCap(Paint.Cap.BUTT);
            } else if (i10 == 2) {
                c0363h.f26891e.setStrokeCap(Paint.Cap.ROUND);
            } else if (i10 == 3) {
                c0363h.f26891e.setStrokeCap(Paint.Cap.SQUARE);
            }
        }
        if (W(e10, 128L)) {
            c0363h.f26887a.f26674y = e10.f26674y;
            int i11 = a.f26858c[e10.f26674y.ordinal()];
            if (i11 == 1) {
                c0363h.f26891e.setStrokeJoin(Paint.Join.MITER);
            } else if (i11 == 2) {
                c0363h.f26891e.setStrokeJoin(Paint.Join.ROUND);
            } else if (i11 == 3) {
                c0363h.f26891e.setStrokeJoin(Paint.Join.BEVEL);
            }
        }
        if (W(e10, 256L)) {
            c0363h.f26887a.f26675z = e10.f26675z;
            c0363h.f26891e.setStrokeMiter(e10.f26675z.floatValue());
        }
        if (W(e10, 512L)) {
            c0363h.f26887a.f26637A = e10.f26637A;
        }
        if (W(e10, 1024L)) {
            c0363h.f26887a.f26638B = e10.f26638B;
        }
        Typeface typefaceT = null;
        if (W(e10, 1536L)) {
            p019b4.g.C1907p[] c1907pArr = c0363h.f26887a.f26637A;
            if (c1907pArr == null) {
                c0363h.f26891e.setPathEffect(null);
            } else {
                int length = c1907pArr.length;
                int i12 = length % 2 == 0 ? length : length * 2;
                float[] fArr = new float[i12];
                float f10 = 0.0f;
                for (int i13 = 0; i13 < i12; i13++) {
                    float fE = c0363h.f26887a.f26637A[i13 % length].e(this);
                    fArr[i13] = fE;
                    f10 += fE;
                }
                if (f10 == 0.0f) {
                    c0363h.f26891e.setPathEffect(null);
                } else {
                    float fE2 = c0363h.f26887a.f26638B.e(this);
                    if (fE2 < 0.0f) {
                        fE2 = (fE2 % f10) + f10;
                    }
                    c0363h.f26891e.setPathEffect(new DashPathEffect(fArr, fE2));
                }
            }
        }
        if (W(e10, 16384L)) {
            float fQ = Q();
            c0363h.f26887a.f26642F = e10.f26642F;
            c0363h.f26890d.setTextSize(e10.f26642F.f(this, fQ));
            c0363h.f26891e.setTextSize(e10.f26642F.f(this, fQ));
        }
        if (W(e10, 8192L)) {
            c0363h.f26887a.f26641E = e10.f26641E;
        }
        if (W(e10, 32768L)) {
            if (e10.f26643G.intValue() == -1 && c0363h.f26887a.f26643G.intValue() > 100) {
                b4.g.E e12 = c0363h.f26887a;
                e12.f26643G = Integer.valueOf(e12.f26643G.intValue() - 100);
            } else if (e10.f26643G.intValue() != 1 || c0363h.f26887a.f26643G.intValue() >= 900) {
                c0363h.f26887a.f26643G = e10.f26643G;
            } else {
                b4.g.E e13 = c0363h.f26887a;
                e13.f26643G = Integer.valueOf(e13.f26643G.intValue() + 100);
            }
        }
        if (W(e10, 65536L)) {
            c0363h.f26887a.f26644H = e10.f26644H;
        }
        if (W(e10, 106496L)) {
            if (c0363h.f26887a.f26641E != null && this.f26850c != null) {
                p019b4.g.k();
                for (String str : c0363h.f26887a.f26641E) {
                    b4.g.E e14 = c0363h.f26887a;
                    typefaceT = t(str, e14.f26643G, e14.f26644H);
                    if (typefaceT != null) {
                        break;
                    }
                }
            }
            if (typefaceT == null) {
                b4.g.E e15 = c0363h.f26887a;
                typefaceT = t("serif", e15.f26643G, e15.f26644H);
            }
            c0363h.f26890d.setTypeface(typefaceT);
            c0363h.f26891e.setTypeface(typefaceT);
        }
        if (W(e10, 131072L)) {
            c0363h.f26887a.f26645I = e10.f26645I;
            Paint paint = c0363h.f26890d;
            b4.g.E.EnumC0361g enumC0361g = e10.f26645I;
            b4.g.E.EnumC0361g enumC0361g2 = b4.g.E.EnumC0361g.LineThrough;
            paint.setStrikeThruText(enumC0361g == enumC0361g2);
            Paint paint2 = c0363h.f26890d;
            b4.g.E.EnumC0361g enumC0361g3 = e10.f26645I;
            b4.g.E.EnumC0361g enumC0361g4 = b4.g.E.EnumC0361g.Underline;
            paint2.setUnderlineText(enumC0361g3 == enumC0361g4);
            c0363h.f26891e.setStrikeThruText(e10.f26645I == enumC0361g2);
            c0363h.f26891e.setUnderlineText(e10.f26645I == enumC0361g4);
        }
        if (W(e10, 68719476736L)) {
            c0363h.f26887a.f26646J = e10.f26646J;
        }
        if (W(e10, 262144L)) {
            c0363h.f26887a.f26647K = e10.f26647K;
        }
        if (W(e10, 524288L)) {
            c0363h.f26887a.f26648L = e10.f26648L;
        }
        if (W(e10, 2097152L)) {
            c0363h.f26887a.f26650N = e10.f26650N;
        }
        if (W(e10, 4194304L)) {
            c0363h.f26887a.f26651O = e10.f26651O;
        }
        if (W(e10, 8388608L)) {
            c0363h.f26887a.f26652P = e10.f26652P;
        }
        if (W(e10, 16777216L)) {
            c0363h.f26887a.f26653Q = e10.f26653Q;
        }
        if (W(e10, 33554432L)) {
            c0363h.f26887a.f26654R = e10.f26654R;
        }
        if (W(e10, 1048576L)) {
            c0363h.f26887a.f26649M = e10.f26649M;
        }
        if (W(e10, 268435456L)) {
            c0363h.f26887a.f26657U = e10.f26657U;
        }
        if (W(e10, 536870912L)) {
            c0363h.f26887a.f26658V = e10.f26658V;
        }
        if (W(e10, 1073741824L)) {
            c0363h.f26887a.f26659W = e10.f26659W;
        }
        if (W(e10, 67108864L)) {
            c0363h.f26887a.f26655S = e10.f26655S;
        }
        if (W(e10, 134217728L)) {
            c0363h.f26887a.f26656T = e10.f26656T;
        }
        if (W(e10, 8589934592L)) {
            c0363h.f26887a.f26662Z = e10.f26662Z;
        }
        if (W(e10, 17179869184L)) {
            c0363h.f26887a.f26663a0 = e10.f26663a0;
        }
        if (W(e10, 137438953472L)) {
            c0363h.f26887a.f26665c0 = e10.f26665c0;
        }
    }

    private boolean W(b4.g.E e10, long j10) {
        return (e10.f26666q & j10) != 0;
    }

    private void W0(C0363h c0363h, b4.g.L l10) {
        c0363h.f26887a.d(l10.f26738b == null);
        b4.g.E e10 = l10.f26730e;
        if (e10 != null) {
            V0(c0363h, e10);
        }
        if (this.f26850c.n()) {
            for (b4.b.p pVar : this.f26850c.d()) {
                if (p019b4.b.l(this.f26855h, pVar.f26573a, l10)) {
                    V0(c0363h, pVar.f26574b);
                }
            }
        }
        b4.g.E e11 = l10.f26731f;
        if (e11 != null) {
            V0(c0363h, e11);
        }
    }

    private void X(boolean z10, p019b4.g.C1894b c1894b, b4.g.M m10) {
        float f10;
        float f11;
        float f12;
        float f13;
        String str = m10.f26799l;
        if (str != null) {
            H(m10, str);
        }
        Boolean bool = m10.f26796i;
        int i10 = 0;
        boolean z11 = bool != null && bool.booleanValue();
        C0363h c0363h = this.f26851d;
        Paint paint = z10 ? c0363h.f26890d : c0363h.f26891e;
        if (z11) {
            p019b4.g.C1894b c1894bS = S();
            p019b4.g.C1907p c1907p = m10.f26733m;
            float fG = c1907p != null ? c1907p.g(this) : 0.0f;
            p019b4.g.C1907p c1907p2 = m10.f26734n;
            f10 = c1907p2 != null ? c1907p2.h(this) : 0.0f;
            p019b4.g.C1907p c1907p3 = m10.f26735o;
            float fG2 = c1907p3 != null ? c1907p3.g(this) : c1894bS.f26760c;
            p019b4.g.C1907p c1907p4 = m10.f26736p;
            f13 = fG2;
            f11 = fG;
            f12 = c1907p4 != null ? c1907p4.h(this) : 0.0f;
        } else {
            p019b4.g.C1907p c1907p5 = m10.f26733m;
            float f14 = c1907p5 != null ? c1907p5.f(this, 1.0f) : 0.0f;
            p019b4.g.C1907p c1907p6 = m10.f26734n;
            f10 = c1907p6 != null ? c1907p6.f(this, 1.0f) : 0.0f;
            p019b4.g.C1907p c1907p7 = m10.f26735o;
            float f15 = c1907p7 != null ? c1907p7.f(this, 1.0f) : 1.0f;
            p019b4.g.C1907p c1907p8 = m10.f26736p;
            f11 = f14;
            f12 = c1907p8 != null ? c1907p8.f(this, 1.0f) : 0.0f;
            f13 = f15;
        }
        float f16 = f10;
        S0();
        this.f26851d = M(m10);
        Matrix matrix = new Matrix();
        if (!z11) {
            matrix.preTranslate(c1894b.f26758a, c1894b.f26759b);
            matrix.preScale(c1894b.f26760c, c1894b.f26761d);
        }
        Matrix matrix2 = m10.f26797j;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        int size = m10.f26795h.size();
        if (size == 0) {
            R0();
            if (z10) {
                this.f26851d.f26888b = false;
                return;
            } else {
                this.f26851d.f26889c = false;
                return;
            }
        }
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        Iterator it = m10.f26795h.iterator();
        float f17 = -1.0f;
        while (it.hasNext()) {
            b4.g.D d10 = (b4.g.D) ((b4.g.N) it.next());
            Float f18 = d10.f26636h;
            float fFloatValue = f18 != null ? f18.floatValue() : 0.0f;
            if (i10 == 0 || fFloatValue >= f17) {
                fArr[i10] = fFloatValue;
                f17 = fFloatValue;
            } else {
                fArr[i10] = f17;
            }
            S0();
            W0(this.f26851d, d10);
            b4.g.E e10 = this.f26851d.f26887a;
            p019b4.g.C1898f c1898f = (p019b4.g.C1898f) e10.f26655S;
            if (c1898f == null) {
                c1898f = p019b4.g.C1898f.f26787r;
            }
            iArr[i10] = x(c1898f.f26789q, e10.f26656T.floatValue());
            i10++;
            R0();
        }
        if ((f11 == f13 && f16 == f12) || size == 1) {
            R0();
            paint.setColor(iArr[size - 1]);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        p019b4.g.EnumC1902k enumC1902k = m10.f26798k;
        if (enumC1902k != null) {
            if (enumC1902k == p019b4.g.EnumC1902k.reflect) {
                tileMode = Shader.TileMode.MIRROR;
            } else if (enumC1902k == p019b4.g.EnumC1902k.repeat) {
                tileMode = Shader.TileMode.REPEAT;
            }
        }
        Shader.TileMode tileMode2 = tileMode;
        R0();
        LinearGradient linearGradient = new LinearGradient(f11, f16, f13, f12, iArr, fArr, tileMode2);
        linearGradient.setLocalMatrix(matrix);
        paint.setShader(linearGradient);
        paint.setAlpha(w(this.f26851d.f26887a.f26669t.floatValue()));
    }

    private void X0() {
        int iX;
        b4.g.E e10 = this.f26851d.f26887a;
        b4.g.O o10 = e10.f26662Z;
        if (o10 instanceof p019b4.g.C1898f) {
            iX = ((p019b4.g.C1898f) o10).f26789q;
        } else if (!(o10 instanceof p019b4.g.C0362g)) {
            return;
        } else {
            iX = e10.f26640D.f26789q;
        }
        Float f10 = e10.f26663a0;
        if (f10 != null) {
            iX = x(iX, f10.floatValue());
        }
        this.f26848a.drawColor(iX);
    }

    private Path Y(p019b4.g.C1896d c1896d) {
        p019b4.g.C1907p c1907p = c1896d.f26768o;
        float fG = c1907p != null ? c1907p.g(this) : 0.0f;
        p019b4.g.C1907p c1907p2 = c1896d.f26769p;
        float fH = c1907p2 != null ? c1907p2.h(this) : 0.0f;
        float fE = c1896d.f26770q.e(this);
        float f10 = fG - fE;
        float f11 = fH - fE;
        float f12 = fG + fE;
        float f13 = fH + fE;
        if (c1896d.f26727h == null) {
            float f14 = 2.0f * fE;
            c1896d.f26727h = new p019b4.g.C1894b(f10, f11, f14, f14);
        }
        float f15 = fE * 0.5522848f;
        Path path = new Path();
        path.moveTo(fG, f11);
        float f16 = fG + f15;
        float f17 = fH - f15;
        path.cubicTo(f16, f11, f12, f17, f12, fH);
        float f18 = fH + f15;
        path.cubicTo(f12, f18, f16, f13, fG, f13);
        float f19 = fG - f15;
        path.cubicTo(f19, f13, f10, f18, f10, fH);
        path.cubicTo(f10, f17, f19, f11, fG, f11);
        path.close();
        return path;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Y0() {
        Boolean bool = this.f26851d.f26887a.f26654R;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    private Path Z(p019b4.g.C1900i c1900i) {
        p019b4.g.C1907p c1907p = c1900i.f26791o;
        float fG = c1907p != null ? c1907p.g(this) : 0.0f;
        p019b4.g.C1907p c1907p2 = c1900i.f26792p;
        float fH = c1907p2 != null ? c1907p2.h(this) : 0.0f;
        float fG2 = c1900i.f26793q.g(this);
        float fH2 = c1900i.f26794r.h(this);
        float f10 = fG - fG2;
        float f11 = fH - fH2;
        float f12 = fG + fG2;
        float f13 = fH + fH2;
        if (c1900i.f26727h == null) {
            c1900i.f26727h = new p019b4.g.C1894b(f10, f11, fG2 * 2.0f, 2.0f * fH2);
        }
        float f14 = fG2 * 0.5522848f;
        float f15 = fH2 * 0.5522848f;
        Path path = new Path();
        path.moveTo(fG, f11);
        float f16 = fG + f14;
        float f17 = fH - f15;
        path.cubicTo(f16, f11, f12, f17, f12, fH);
        float f18 = fH + f15;
        path.cubicTo(f12, f18, f16, f13, fG, f13);
        float f19 = fG - f14;
        path.cubicTo(f19, f13, f10, f18, f10, fH);
        path.cubicTo(f10, f17, f19, f11, fG, f11);
        path.close();
        return path;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void Z0(String str, Object... objArr) {
        Log.w("SVGAndroidRenderer", String.format(str, objArr));
    }

    private Path a0(p019b4.g.C1908q c1908q) {
        p019b4.g.C1907p c1907p = c1908q.f26814o;
        float fG = c1907p == null ? 0.0f : c1907p.g(this);
        p019b4.g.C1907p c1907p2 = c1908q.f26815p;
        float fH = c1907p2 == null ? 0.0f : c1907p2.h(this);
        p019b4.g.C1907p c1907p3 = c1908q.f26816q;
        float fG2 = c1907p3 == null ? 0.0f : c1907p3.g(this);
        p019b4.g.C1907p c1907p4 = c1908q.f26817r;
        float fH2 = c1907p4 != null ? c1907p4.h(this) : 0.0f;
        if (c1908q.f26727h == null) {
            c1908q.f26727h = new p019b4.g.C1894b(Math.min(fG, fG2), Math.min(fH, fH2), Math.abs(fG2 - fG), Math.abs(fH2 - fH));
        }
        Path path = new Path();
        path.moveTo(fG, fH);
        path.lineTo(fG2, fH2);
        return path;
    }

    private Path b0(p019b4.g.C1917z c1917z) {
        Path path = new Path();
        float[] fArr = c1917z.f26846o;
        path.moveTo(fArr[0], fArr[1]);
        int i10 = 2;
        while (true) {
            float[] fArr2 = c1917z.f26846o;
            if (i10 >= fArr2.length) {
                break;
            }
            path.lineTo(fArr2[i10], fArr2[i10 + 1]);
            i10 += 2;
        }
        if (c1917z instanceof b4.g.A) {
            path.close();
        }
        if (c1917z.f26727h == null) {
            c1917z.f26727h = m(path);
        }
        return path;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    /* JADX WARN: Code duplicated, block: B:21:0x0059  */
    /* JADX WARN: Code duplicated, block: B:24:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0081  */
    private Path c0(b4.g.B b10) {
        float fG;
        float fH;
        float fMin;
        p019b4.g.C1907p c1907p;
        float fG2;
        p019b4.g.C1907p c1907p2;
        float fH2;
        float fG3;
        float fH3;
        float f10;
        float f11;
        Path path;
        p019b4.g.C1907p c1907p3 = b10.f26634s;
        if (c1907p3 == null && b10.f26635t == null) {
            fG = 0.0f;
        } else {
            if (c1907p3 != null) {
                if (b10.f26635t == null) {
                    fG = c1907p3.g(this);
                } else {
                    fG = c1907p3.g(this);
                    fH = b10.f26635t.h(this);
                }
                fMin = Math.min(fG, b10.f26632q.g(this) / 2.0f);
                float fMin2 = Math.min(fH, b10.f26633r.h(this) / 2.0f);
                c1907p = b10.f26630o;
                if (c1907p != null) {
                    fG2 = c1907p.g(this);
                } else {
                    fG2 = 0.0f;
                }
                c1907p2 = b10.f26631p;
                if (c1907p2 != null) {
                    fH2 = c1907p2.h(this);
                } else {
                    fH2 = 0.0f;
                }
                fG3 = b10.f26632q.g(this);
                fH3 = b10.f26633r.h(this);
                if (b10.f26727h == null) {
                    b10.f26727h = new p019b4.g.C1894b(fG2, fH2, fG3, fH3);
                }
                f10 = fG3 + fG2;
                f11 = fH2 + fH3;
                path = new Path();
                if (fMin != 0.0f || fMin2 == 0.0f) {
                    path.moveTo(fG2, fH2);
                    path.lineTo(f10, fH2);
                    path.lineTo(f10, f11);
                    path.lineTo(fG2, f11);
                    path.lineTo(fG2, fH2);
                } else {
                    float f12 = fMin * 0.5522848f;
                    float f13 = 0.5522848f * fMin2;
                    float f14 = fH2 + fMin2;
                    path.moveTo(fG2, f14);
                    float f15 = f14 - f13;
                    float f16 = fG2 + fMin;
                    float f17 = f16 - f12;
                    path.cubicTo(fG2, f15, f17, fH2, f16, fH2);
                    float f18 = f10 - fMin;
                    path.lineTo(f18, fH2);
                    float f19 = f18 + f12;
                    path.cubicTo(f19, fH2, f10, f15, f10, f14);
                    float f20 = f11 - fMin2;
                    path.lineTo(f10, f20);
                    float f21 = f20 + f13;
                    path.cubicTo(f10, f21, f19, f11, f18, f11);
                    path.lineTo(f16, f11);
                    float f22 = fG2;
                    path.cubicTo(f17, f11, f22, f21, fG2, f20);
                    path.lineTo(f22, f14);
                }
                path.close();
                return path;
            }
            fG = b10.f26635t.h(this);
        }
        fH = fG;
        fMin = Math.min(fG, b10.f26632q.g(this) / 2.0f);
        float fMin3 = Math.min(fH, b10.f26633r.h(this) / 2.0f);
        c1907p = b10.f26630o;
        if (c1907p != null) {
            fG2 = c1907p.g(this);
        } else {
            fG2 = 0.0f;
        }
        c1907p2 = b10.f26631p;
        if (c1907p2 != null) {
            fH2 = c1907p2.h(this);
        } else {
            fH2 = 0.0f;
        }
        fG3 = b10.f26632q.g(this);
        fH3 = b10.f26633r.h(this);
        if (b10.f26727h == null) {
            b10.f26727h = new p019b4.g.C1894b(fG2, fH2, fG3, fH3);
        }
        f10 = fG3 + fG2;
        f11 = fH2 + fH3;
        path = new Path();
        if (fMin != 0.0f) {
            path.moveTo(fG2, fH2);
            path.lineTo(f10, fH2);
            path.lineTo(f10, f11);
            path.lineTo(fG2, f11);
            path.lineTo(fG2, fH2);
        } else {
            path.moveTo(fG2, fH2);
            path.lineTo(f10, fH2);
            path.lineTo(f10, f11);
            path.lineTo(fG2, f11);
            path.lineTo(fG2, fH2);
        }
        path.close();
        return path;
    }

    private Path d0(b4.g.W w10) {
        List list = w10.f26754o;
        float fH = 0.0f;
        float fG = (list == null || list.size() == 0) ? 0.0f : ((p019b4.g.C1907p) w10.f26754o.get(0)).g(this);
        List list2 = w10.f26755p;
        float fH2 = (list2 == null || list2.size() == 0) ? 0.0f : ((p019b4.g.C1907p) w10.f26755p.get(0)).h(this);
        List list3 = w10.f26756q;
        float fG2 = (list3 == null || list3.size() == 0) ? 0.0f : ((p019b4.g.C1907p) w10.f26756q.get(0)).g(this);
        List list4 = w10.f26757r;
        if (list4 != null && list4.size() != 0) {
            fH = ((p019b4.g.C1907p) w10.f26757r.get(0)).h(this);
        }
        if (this.f26851d.f26887a.f26647K != b4.g.E.f.Start) {
            float fN = n(w10);
            if (this.f26851d.f26887a.f26647K == b4.g.E.f.Middle) {
                fN /= 2.0f;
            }
            fG -= fN;
        }
        if (w10.f26727h == null) {
            i iVar = new i(fG, fH2);
            E(w10, iVar);
            RectF rectF = iVar.f26898d;
            w10.f26727h = new p019b4.g.C1894b(rectF.left, rectF.top, rectF.width(), iVar.f26898d.height());
        }
        Path path = new Path();
        E(w10, new g(fG + fG2, fH2 + fH, path));
        return path;
    }

    private void e0(boolean z10, p019b4.g.C1894b c1894b, b4.g.Q q10) {
        float f10;
        float f11;
        float f12;
        String str = q10.f26799l;
        if (str != null) {
            H(q10, str);
        }
        Boolean bool = q10.f26796i;
        int i10 = 0;
        boolean z11 = bool != null && bool.booleanValue();
        C0363h c0363h = this.f26851d;
        Paint paint = z10 ? c0363h.f26890d : c0363h.f26891e;
        if (z11) {
            p019b4.g.C1907p c1907p = new p019b4.g.C1907p(50.0f, b4.g.d0.percent);
            p019b4.g.C1907p c1907p2 = q10.f26740m;
            float fG = c1907p2 != null ? c1907p2.g(this) : c1907p.g(this);
            p019b4.g.C1907p c1907p3 = q10.f26741n;
            float fH = c1907p3 != null ? c1907p3.h(this) : c1907p.h(this);
            p019b4.g.C1907p c1907p4 = q10.f26742o;
            f11 = c1907p4 != null ? c1907p4.e(this) : c1907p.e(this);
            f10 = fG;
            f12 = fH;
        } else {
            p019b4.g.C1907p c1907p5 = q10.f26740m;
            float f13 = c1907p5 != null ? c1907p5.f(this, 1.0f) : 0.5f;
            p019b4.g.C1907p c1907p6 = q10.f26741n;
            float f14 = c1907p6 != null ? c1907p6.f(this, 1.0f) : 0.5f;
            p019b4.g.C1907p c1907p7 = q10.f26742o;
            f10 = f13;
            f11 = c1907p7 != null ? c1907p7.f(this, 1.0f) : 0.5f;
            f12 = f14;
        }
        S0();
        this.f26851d = M(q10);
        Matrix matrix = new Matrix();
        if (!z11) {
            matrix.preTranslate(c1894b.f26758a, c1894b.f26759b);
            matrix.preScale(c1894b.f26760c, c1894b.f26761d);
        }
        Matrix matrix2 = q10.f26797j;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        int size = q10.f26795h.size();
        if (size == 0) {
            R0();
            if (z10) {
                this.f26851d.f26888b = false;
                return;
            } else {
                this.f26851d.f26889c = false;
                return;
            }
        }
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        Iterator it = q10.f26795h.iterator();
        float f15 = -1.0f;
        while (it.hasNext()) {
            b4.g.D d10 = (b4.g.D) ((b4.g.N) it.next());
            Float f16 = d10.f26636h;
            float fFloatValue = f16 != null ? f16.floatValue() : 0.0f;
            if (i10 == 0 || fFloatValue >= f15) {
                fArr[i10] = fFloatValue;
                f15 = fFloatValue;
            } else {
                fArr[i10] = f15;
            }
            S0();
            W0(this.f26851d, d10);
            b4.g.E e10 = this.f26851d.f26887a;
            p019b4.g.C1898f c1898f = (p019b4.g.C1898f) e10.f26655S;
            if (c1898f == null) {
                c1898f = p019b4.g.C1898f.f26787r;
            }
            iArr[i10] = x(c1898f.f26789q, e10.f26656T.floatValue());
            i10++;
            R0();
        }
        if (f11 == 0.0f || size == 1) {
            R0();
            paint.setColor(iArr[size - 1]);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        p019b4.g.EnumC1902k enumC1902k = q10.f26798k;
        if (enumC1902k != null) {
            if (enumC1902k == p019b4.g.EnumC1902k.reflect) {
                tileMode = Shader.TileMode.MIRROR;
            } else if (enumC1902k == p019b4.g.EnumC1902k.repeat) {
                tileMode = Shader.TileMode.REPEAT;
            }
        }
        Shader.TileMode tileMode2 = tileMode;
        R0();
        RadialGradient radialGradient = new RadialGradient(f10, f12, f11, iArr, fArr, tileMode2);
        radialGradient.setLocalMatrix(matrix);
        paint.setShader(radialGradient);
        paint.setAlpha(w(this.f26851d.f26887a.f26669t.floatValue()));
    }

    private p019b4.g.C1894b f0(p019b4.g.C1907p c1907p, p019b4.g.C1907p c1907p2, p019b4.g.C1907p c1907p3, p019b4.g.C1907p c1907p4) {
        float fG = c1907p != null ? c1907p.g(this) : 0.0f;
        float fH = c1907p2 != null ? c1907p2.h(this) : 0.0f;
        p019b4.g.C1894b c1894bS = S();
        return new p019b4.g.C1894b(fG, fH, c1907p3 != null ? c1907p3.g(this) : c1894bS.f26760c, c1907p4 != null ? c1907p4.h(this) : c1894bS.f26761d);
    }

    private Path g0(b4.g.K k10, boolean z10) {
        Path pathD0;
        Path pathJ;
        this.f26852e.push(this.f26851d);
        C0363h c0363h = new C0363h(this.f26851d);
        this.f26851d = c0363h;
        W0(c0363h, k10);
        if (!A() || !Y0()) {
            this.f26851d = (C0363h) this.f26852e.pop();
            return null;
        }
        if (k10 instanceof b4.g.e0) {
            if (!z10) {
                F("<use> elements inside a <clipPath> cannot reference another <use>", new Object[0]);
            }
            b4.g.e0 e0Var = (b4.g.e0) k10;
            b4.g.N nS = k10.f26737a.s(e0Var.f26782p);
            if (nS == null) {
                F("Use reference '%s' not found", e0Var.f26782p);
                this.f26851d = (C0363h) this.f26852e.pop();
                return null;
            }
            if (!(nS instanceof b4.g.K)) {
                this.f26851d = (C0363h) this.f26852e.pop();
                return null;
            }
            pathD0 = g0((b4.g.K) nS, false);
            if (pathD0 == null) {
                return null;
            }
            if (e0Var.f26727h == null) {
                e0Var.f26727h = m(pathD0);
            }
            Matrix matrix = e0Var.f26805o;
            if (matrix != null) {
                pathD0.transform(matrix);
            }
        } else if (k10 instanceof p019b4.g.AbstractC1903l) {
            p019b4.g.AbstractC1903l abstractC1903l = (p019b4.g.AbstractC1903l) k10;
            if (k10 instanceof p019b4.g.C1913v) {
                pathD0 = new d(((p019b4.g.C1913v) k10).f26832o).f();
                if (k10.f26727h == null) {
                    k10.f26727h = m(pathD0);
                }
            } else if (k10 instanceof b4.g.B) {
                pathD0 = c0((b4.g.B) k10);
            } else if (k10 instanceof p019b4.g.C1896d) {
                pathD0 = Y((p019b4.g.C1896d) k10);
            } else if (k10 instanceof p019b4.g.C1900i) {
                pathD0 = Z((p019b4.g.C1900i) k10);
            } else {
                pathD0 = k10 instanceof p019b4.g.C1917z ? b0((p019b4.g.C1917z) k10) : null;
            }
            if (pathD0 == null) {
                return null;
            }
            if (abstractC1903l.f26727h == null) {
                abstractC1903l.f26727h = m(pathD0);
            }
            Matrix matrix2 = abstractC1903l.f26804n;
            if (matrix2 != null) {
                pathD0.transform(matrix2);
            }
            pathD0.setFillType(P());
        } else {
            if (!(k10 instanceof b4.g.W)) {
                F("Invalid %s element found in clipPath definition", k10.o());
                return null;
            }
            b4.g.W w10 = (b4.g.W) k10;
            pathD0 = d0(w10);
            if (pathD0 == null) {
                return null;
            }
            Matrix matrix3 = w10.f26749s;
            if (matrix3 != null) {
                pathD0.transform(matrix3);
            }
            pathD0.setFillType(P());
        }
        if (this.f26851d.f26887a.f26657U != null && (pathJ = j(k10, k10.f26727h)) != null) {
            pathD0.op(pathJ, Path.Op.INTERSECT);
        }
        this.f26851d = (C0363h) this.f26852e.pop();
        return pathD0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h(float f10, float f11, float f12, float f13, float f14, boolean z10, boolean z11, float f15, float f16, p019b4.g.InterfaceC1915x interfaceC1915x) {
        if (f10 == f15 && f11 == f16) {
            return;
        }
        if (f12 == 0.0f || f13 == 0.0f) {
            interfaceC1915x.e(f15, f16);
            return;
        }
        float fAbs = Math.abs(f12);
        float fAbs2 = Math.abs(f13);
        double radians = Math.toRadians(((double) f14) % 360.0d);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d10 = ((double) (f10 - f15)) / 2.0d;
        double d11 = ((double) (f11 - f16)) / 2.0d;
        double d12 = (dCos * d10) + (dSin * d11);
        double d13 = ((-dSin) * d10) + (dCos * d11);
        double d14 = fAbs * fAbs;
        double d15 = fAbs2 * fAbs2;
        double d16 = d12 * d12;
        double d17 = d13 * d13;
        double d18 = (d16 / d14) + (d17 / d15);
        if (d18 > 0.99999d) {
            double dSqrt = Math.sqrt(d18) * 1.00001d;
            fAbs = (float) (((double) fAbs) * dSqrt);
            fAbs2 = (float) (dSqrt * ((double) fAbs2));
            d14 = fAbs * fAbs;
            d15 = fAbs2 * fAbs2;
        }
        double d19 = z10 == z11 ? -1.0d : 1.0d;
        double d20 = d14 * d15;
        double d21 = d14 * d17;
        double d22 = d15 * d16;
        double d23 = ((d20 - d21) - d22) / (d21 + d22);
        if (d23 < 0.0d) {
            d23 = 0.0d;
        }
        double dSqrt2 = d19 * Math.sqrt(d23);
        double d24 = fAbs;
        double d25 = fAbs2;
        double d26 = ((d24 * d13) / d25) * dSqrt2;
        double d27 = (-((d25 * d12) / d24)) * dSqrt2;
        double d28 = (((double) (f10 + f15)) / 2.0d) + ((dCos * d26) - (dSin * d27));
        double d29 = (((double) (f11 + f16)) / 2.0d) + (dSin * d26) + (dCos * d27);
        double d30 = (d12 - d26) / d24;
        double d31 = (d13 - d27) / d25;
        double d32 = ((-d12) - d26) / d24;
        double d33 = ((-d13) - d27) / d25;
        double d34 = (d30 * d30) + (d31 * d31);
        double dAcos = (d31 < 0.0d ? -1.0d : 1.0d) * Math.acos(d30 / Math.sqrt(d34));
        double dV = ((d30 * d33) - (d31 * d32) < 0.0d ? -1.0d : 1.0d) * v(((d30 * d32) + (d31 * d33)) / Math.sqrt(d34 * ((d32 * d32) + (d33 * d33))));
        if (!z11 && dV > 0.0d) {
            dV -= 6.283185307179586d;
        } else if (z11 && dV < 0.0d) {
            dV += 6.283185307179586d;
        }
        float[] fArrI = i(dAcos % 6.283185307179586d, dV % 6.283185307179586d);
        Matrix matrix = new Matrix();
        matrix.postScale(fAbs, fAbs2);
        matrix.postRotate(f14);
        matrix.postTranslate((float) d28, (float) d29);
        matrix.mapPoints(fArrI);
        fArrI[fArrI.length - 2] = f15;
        fArrI[fArrI.length - 1] = f16;
        for (int i10 = 0; i10 < fArrI.length; i10 += 6) {
            interfaceC1915x.c(fArrI[i10], fArrI[i10 + 1], fArrI[i10 + 2], fArrI[i10 + 3], fArrI[i10 + 4], fArrI[i10 + 5]);
        }
    }

    private void h0() {
        this.f26853f.pop();
        this.f26854g.pop();
    }

    private static float[] i(double d10, double d11) {
        int iCeil = (int) Math.ceil((Math.abs(d11) * 2.0d) / 3.141592653589793d);
        double d12 = d11 / ((double) iCeil);
        double d13 = d12 / 2.0d;
        double dSin = (Math.sin(d13) * 1.3333333333333333d) / (Math.cos(d13) + 1.0d);
        float[] fArr = new float[iCeil * 6];
        int i10 = 0;
        int i11 = 0;
        while (i10 < iCeil) {
            double d14 = d10 + (((double) i10) * d12);
            double dCos = Math.cos(d14);
            double dSin2 = Math.sin(d14);
            float[] fArr2 = fArr;
            fArr2[i11] = (float) (dCos - (dSin * dSin2));
            fArr2[i11 + 1] = (float) (dSin2 + (dCos * dSin));
            double d15 = d14 + d12;
            double dCos2 = Math.cos(d15);
            double dSin3 = Math.sin(d15);
            fArr2[i11 + 2] = (float) ((dSin * dSin3) + dCos2);
            fArr2[i11 + 3] = (float) (dSin3 - (dSin * dCos2));
            int i12 = i11 + 5;
            fArr2[i11 + 4] = (float) dCos2;
            i11 += 6;
            fArr2[i12] = (float) dSin3;
            i10++;
            fArr = fArr2;
            iCeil = iCeil;
        }
        return fArr;
    }

    private void i0(b4.g.J j10) {
        this.f26853f.push(j10);
        this.f26854g.push(this.f26848a.getMatrix());
    }

    private Path j(b4.g.K k10, p019b4.g.C1894b c1894b) {
        Path pathG0;
        b4.g.N nS = k10.f26737a.s(this.f26851d.f26887a.f26657U);
        if (nS == null) {
            F("ClipPath reference '%s' not found", this.f26851d.f26887a.f26657U);
            return null;
        }
        p019b4.g.C1897e c1897e = (p019b4.g.C1897e) nS;
        this.f26852e.push(this.f26851d);
        this.f26851d = M(c1897e);
        Boolean bool = c1897e.f26781p;
        boolean z10 = bool == null || bool.booleanValue();
        Matrix matrix = new Matrix();
        if (!z10) {
            matrix.preTranslate(c1894b.f26758a, c1894b.f26759b);
            matrix.preScale(c1894b.f26760c, c1894b.f26761d);
        }
        Matrix matrix2 = c1897e.f26805o;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        Path path = new Path();
        for (b4.g.N n10 : c1897e.f26716i) {
            if ((n10 instanceof b4.g.K) && (pathG0 = g0((b4.g.K) n10, true)) != null) {
                path.op(pathG0, Path.Op.UNION);
            }
        }
        if (this.f26851d.f26887a.f26657U != null) {
            if (c1897e.f26727h == null) {
                c1897e.f26727h = m(path);
            }
            Path pathJ = j(c1897e, c1897e.f26727h);
            if (pathJ != null) {
                path.op(pathJ, Path.Op.INTERSECT);
            }
        }
        path.transform(matrix);
        this.f26851d = (C0363h) this.f26852e.pop();
        return path;
    }

    private void j0(b4.g.K k10) {
        k0(k10, k10.f26727h);
    }

    private List k(p019b4.g.C1908q c1908q) {
        p019b4.g.C1907p c1907p = c1908q.f26814o;
        float fG = c1907p != null ? c1907p.g(this) : 0.0f;
        p019b4.g.C1907p c1907p2 = c1908q.f26815p;
        float fH = c1907p2 != null ? c1907p2.h(this) : 0.0f;
        p019b4.g.C1907p c1907p3 = c1908q.f26816q;
        float fG2 = c1907p3 != null ? c1907p3.g(this) : 0.0f;
        p019b4.g.C1907p c1907p4 = c1908q.f26817r;
        float fH2 = c1907p4 != null ? c1907p4.h(this) : 0.0f;
        ArrayList arrayList = new ArrayList(2);
        float f10 = fG2 - fG;
        float f11 = fH2 - fH;
        arrayList.add(new c(fG, fH, f10, f11));
        arrayList.add(new c(fG2, fH2, f10, f11));
        return arrayList;
    }

    private void k0(b4.g.K k10, p019b4.g.C1894b c1894b) {
        if (this.f26851d.f26887a.f26659W != null) {
            Paint paint = new Paint();
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint.setXfermode(new PorterDuffXfermode(mode));
            this.f26848a.saveLayer(null, paint, 31);
            Paint paint2 = new Paint();
            paint2.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.2127f, 0.7151f, 0.0722f, 0.0f, 0.0f})));
            this.f26848a.saveLayer(null, paint2, 31);
            p019b4.g.C1910s c1910s = (p019b4.g.C1910s) this.f26850c.s(this.f26851d.f26887a.f26659W);
            J0(c1910s, k10, c1894b);
            this.f26848a.restore();
            Paint paint3 = new Paint();
            paint3.setXfermode(new PorterDuffXfermode(mode));
            this.f26848a.saveLayer(null, paint3, 31);
            J0(c1910s, k10, c1894b);
            this.f26848a.restore();
            this.f26848a.restore();
        }
        R0();
    }

    private List l(p019b4.g.C1917z c1917z) {
        int length = c1917z.f26846o.length;
        int i10 = 2;
        if (length < 2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        float[] fArr = c1917z.f26846o;
        c cVar = new c(fArr[0], fArr[1], 0.0f, 0.0f);
        float f10 = 0.0f;
        float f11 = 0.0f;
        while (i10 < length) {
            float[] fArr2 = c1917z.f26846o;
            float f12 = fArr2[i10];
            float f13 = fArr2[i10 + 1];
            cVar.a(f12, f13);
            arrayList.add(cVar);
            i10 += 2;
            cVar = new c(f12, f13, f12 - cVar.f26868a, f13 - cVar.f26869b);
            f10 = f12;
            f11 = f13;
        }
        if (!(c1917z instanceof b4.g.A)) {
            arrayList.add(cVar);
            return arrayList;
        }
        float[] fArr3 = c1917z.f26846o;
        float f14 = fArr3[0];
        if (f10 != f14) {
            float f15 = fArr3[1];
            if (f11 != f15) {
                cVar.a(f14, f15);
                arrayList.add(cVar);
                c cVar2 = new c(f14, f15, f14 - cVar.f26868a, f15 - cVar.f26869b);
                cVar2.b((c) arrayList.get(0));
                arrayList.add(cVar2);
                arrayList.set(0, cVar2);
            }
        }
        return arrayList;
    }

    private void l0(b4.g.N n10, j jVar) {
        float f10;
        float fH;
        float fG;
        b4.g.E.f fVarO;
        if (jVar.a((b4.g.Y) n10)) {
            if (n10 instanceof b4.g.Z) {
                S0();
                L0((b4.g.Z) n10);
                R0();
                return;
            }
            if (!(n10 instanceof b4.g.V)) {
                if (n10 instanceof b4.g.U) {
                    S0();
                    b4.g.U u10 = (b4.g.U) n10;
                    W0(this.f26851d, u10);
                    if (A()) {
                        r((b4.g.K) u10.d());
                        b4.g.N nS = n10.f26737a.s(u10.f26746o);
                        if (nS == null || !(nS instanceof b4.g.Y)) {
                            F("Tref reference '%s' not found", u10.f26746o);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            G((b4.g.Y) nS, sb2);
                            if (sb2.length() > 0) {
                                jVar.b(sb2.toString());
                            }
                        }
                    }
                    R0();
                    return;
                }
                return;
            }
            y("TSpan render", new Object[0]);
            S0();
            b4.g.V v10 = (b4.g.V) n10;
            W0(this.f26851d, v10);
            if (A()) {
                List list = v10.f26754o;
                boolean z10 = list != null && list.size() > 0;
                boolean z11 = jVar instanceof f;
                float fH2 = 0.0f;
                if (z11) {
                    float fG2 = !z10 ? ((f) jVar).f26880b : ((p019b4.g.C1907p) v10.f26754o.get(0)).g(this);
                    List list2 = v10.f26755p;
                    fH = (list2 == null || list2.size() == 0) ? ((f) jVar).f26881c : ((p019b4.g.C1907p) v10.f26755p.get(0)).h(this);
                    List list3 = v10.f26756q;
                    fG = (list3 == null || list3.size() == 0) ? 0.0f : ((p019b4.g.C1907p) v10.f26756q.get(0)).g(this);
                    List list4 = v10.f26757r;
                    if (list4 != null && list4.size() != 0) {
                        fH2 = ((p019b4.g.C1907p) v10.f26757r.get(0)).h(this);
                    }
                    f10 = fH2;
                    fH2 = fG2;
                } else {
                    f10 = 0.0f;
                    fH = 0.0f;
                    fG = 0.0f;
                }
                if (z10 && (fVarO = O()) != b4.g.E.f.Start) {
                    float fN = n(v10);
                    if (fVarO == b4.g.E.f.Middle) {
                        fN /= 2.0f;
                    }
                    fH2 -= fN;
                }
                r((b4.g.K) v10.d());
                if (z11) {
                    f fVar = (f) jVar;
                    fVar.f26880b = fH2 + fG;
                    fVar.f26881c = fH + f10;
                }
                boolean zM0 = m0();
                E(v10, jVar);
                if (zM0) {
                    j0(v10);
                }
            }
            R0();
        }
    }

    private p019b4.g.C1894b m(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        return new p019b4.g.C1894b(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    private boolean m0() {
        b4.g.N nS;
        if (!M0()) {
            return false;
        }
        this.f26848a.saveLayerAlpha(null, w(this.f26851d.f26887a.f26639C.floatValue()), 31);
        this.f26852e.push(this.f26851d);
        C0363h c0363h = new C0363h(this.f26851d);
        this.f26851d = c0363h;
        String str = c0363h.f26887a.f26659W;
        if (str != null && ((nS = this.f26850c.s(str)) == null || !(nS instanceof p019b4.g.C1910s))) {
            F("Mask reference '%s' not found", this.f26851d.f26887a.f26659W);
            this.f26851d.f26887a.f26659W = null;
        }
        return true;
    }

    private float n(b4.g.Y y10) {
        k kVar = new k(this, null);
        E(y10, kVar);
        return kVar.f26901b;
    }

    private c n0(c cVar, c cVar2, c cVar3) {
        float fD = D(cVar2.f26870c, cVar2.f26871d, cVar2.f26868a - cVar.f26868a, cVar2.f26869b - cVar.f26869b);
        if (fD == 0.0f) {
            fD = D(cVar2.f26870c, cVar2.f26871d, cVar3.f26868a - cVar2.f26868a, cVar3.f26869b - cVar2.f26869b);
        }
        if (fD > 0.0f || (fD == 0.0f && (cVar2.f26870c > 0.0f || cVar2.f26871d >= 0.0f))) {
            return cVar2;
        }
        cVar2.f26870c = -cVar2.f26870c;
        cVar2.f26871d = -cVar2.f26871d;
        return cVar2;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0075  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0081  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0083, code lost:
    
        if (r12 != 8) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.graphics.Matrix o(p019b4.g.C1894b r10, p019b4.g.C1894b r11, p019b4.e r12) {
        /*
            r9 = this;
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            if (r12 == 0) goto L9d
            b4.e$a r1 = r12.a()
            if (r1 != 0) goto Lf
            goto L9d
        Lf:
            float r1 = r10.f26760c
            float r2 = r11.f26760c
            float r1 = r1 / r2
            float r2 = r10.f26761d
            float r3 = r11.f26761d
            float r2 = r2 / r3
            float r3 = r11.f26758a
            float r3 = -r3
            float r4 = r11.f26759b
            float r4 = -r4
            b4.e r5 = p019b4.e.f26593d
            boolean r5 = r12.equals(r5)
            if (r5 == 0) goto L35
            float r11 = r10.f26758a
            float r10 = r10.f26759b
            r0.preTranslate(r11, r10)
            r0.preScale(r1, r2)
            r0.preTranslate(r3, r4)
            return r0
        L35:
            b4.e$b r5 = r12.b()
            b4.e$b r6 = b4.e.b.slice
            if (r5 != r6) goto L42
            float r1 = java.lang.Math.max(r1, r2)
            goto L46
        L42:
            float r1 = java.lang.Math.min(r1, r2)
        L46:
            float r2 = r10.f26760c
            float r2 = r2 / r1
            float r5 = r10.f26761d
            float r5 = r5 / r1
            int[] r6 = b4.h.a.f26856a
            b4.e$a r7 = r12.a()
            int r7 = r7.ordinal()
            r7 = r6[r7]
            r8 = 1073741824(0x40000000, float:2.0)
            switch(r7) {
                case 1: goto L63;
                case 2: goto L63;
                case 3: goto L63;
                case 4: goto L5e;
                case 5: goto L5e;
                case 6: goto L5e;
                default: goto L5d;
            }
        L5d:
            goto L68
        L5e:
            float r7 = r11.f26760c
            float r7 = r7 - r2
        L61:
            float r3 = r3 - r7
            goto L68
        L63:
            float r7 = r11.f26760c
            float r7 = r7 - r2
            float r7 = r7 / r8
            goto L61
        L68:
            b4.e$a r12 = r12.a()
            int r12 = r12.ordinal()
            r12 = r6[r12]
            r2 = 2
            if (r12 == r2) goto L8b
            r2 = 3
            if (r12 == r2) goto L86
            r2 = 5
            if (r12 == r2) goto L8b
            r2 = 6
            if (r12 == r2) goto L86
            r2 = 7
            if (r12 == r2) goto L8b
            r2 = 8
            if (r12 == r2) goto L86
            goto L90
        L86:
            float r11 = r11.f26761d
            float r11 = r11 - r5
        L89:
            float r4 = r4 - r11
            goto L90
        L8b:
            float r11 = r11.f26761d
            float r11 = r11 - r5
            float r11 = r11 / r8
            goto L89
        L90:
            float r11 = r10.f26758a
            float r10 = r10.f26759b
            r0.preTranslate(r11, r10)
            r0.preScale(r1, r1)
            r0.preTranslate(r3, r4)
        L9d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p019b4.h.o(b4.g$b, b4.g$b, b4.e):android.graphics.Matrix");
    }

    private void o0(p019b4.g.C1896d c1896d) {
        y("Circle render", new Object[0]);
        p019b4.g.C1907p c1907p = c1896d.f26770q;
        if (c1907p == null || c1907p.j()) {
            return;
        }
        W0(this.f26851d, c1896d);
        if (A() && Y0()) {
            Matrix matrix = c1896d.f26804n;
            if (matrix != null) {
                this.f26848a.concat(matrix);
            }
            Path pathY = Y(c1896d);
            U0(c1896d);
            r(c1896d);
            p(c1896d);
            boolean zM0 = m0();
            if (this.f26851d.f26888b) {
                B(c1896d, pathY);
            }
            if (this.f26851d.f26889c) {
                C(pathY);
            }
            if (zM0) {
                j0(c1896d);
            }
        }
    }

    private void p(b4.g.K k10) {
        q(k10, k10.f26727h);
    }

    private void p0(p019b4.g.C1900i c1900i) {
        y("Ellipse render", new Object[0]);
        p019b4.g.C1907p c1907p = c1900i.f26793q;
        if (c1907p == null || c1900i.f26794r == null || c1907p.j() || c1900i.f26794r.j()) {
            return;
        }
        W0(this.f26851d, c1900i);
        if (A() && Y0()) {
            Matrix matrix = c1900i.f26804n;
            if (matrix != null) {
                this.f26848a.concat(matrix);
            }
            Path pathZ = Z(c1900i);
            U0(c1900i);
            r(c1900i);
            p(c1900i);
            boolean zM0 = m0();
            if (this.f26851d.f26888b) {
                B(c1900i, pathZ);
            }
            if (this.f26851d.f26889c) {
                C(pathZ);
            }
            if (zM0) {
                j0(c1900i);
            }
        }
    }

    private void q(b4.g.K k10, p019b4.g.C1894b c1894b) {
        Path pathJ;
        if (this.f26851d.f26887a.f26657U == null || (pathJ = j(k10, c1894b)) == null) {
            return;
        }
        this.f26848a.clipPath(pathJ);
    }

    private void q0(p019b4.g.C1904m c1904m) {
        y("Group render", new Object[0]);
        W0(this.f26851d, c1904m);
        if (A()) {
            Matrix matrix = c1904m.f26805o;
            if (matrix != null) {
                this.f26848a.concat(matrix);
            }
            p(c1904m);
            boolean zM0 = m0();
            F0(c1904m, true);
            if (zM0) {
                j0(c1904m);
            }
            U0(c1904m);
        }
    }

    private void r(b4.g.K k10) {
        b4.g.O o10 = this.f26851d.f26887a.f26667r;
        if (o10 instanceof p019b4.g.C1912u) {
            z(true, k10.f26727h, (p019b4.g.C1912u) o10);
        }
        b4.g.O o11 = this.f26851d.f26887a.f26670u;
        if (o11 instanceof p019b4.g.C1912u) {
            z(false, k10.f26727h, (p019b4.g.C1912u) o11);
        }
    }

    private void r0(p019b4.g.C1906o c1906o) {
        p019b4.g.C1907p c1907p;
        String str;
        y("Image render", new Object[0]);
        p019b4.g.C1907p c1907p2 = c1906o.f26809s;
        if (c1907p2 == null || c1907p2.j() || (c1907p = c1906o.f26810t) == null || c1907p.j() || (str = c1906o.f26806p) == null) {
            return;
        }
        p019b4.e eVar = c1906o.f26739o;
        if (eVar == null) {
            eVar = p019b4.e.f26594e;
        }
        Bitmap bitmapS = s(str);
        if (bitmapS == null) {
            p019b4.g.k();
            return;
        }
        p019b4.g.C1894b c1894b = new p019b4.g.C1894b(0.0f, 0.0f, bitmapS.getWidth(), bitmapS.getHeight());
        W0(this.f26851d, c1906o);
        if (A() && Y0()) {
            Matrix matrix = c1906o.f26811u;
            if (matrix != null) {
                this.f26848a.concat(matrix);
            }
            p019b4.g.C1907p c1907p3 = c1906o.f26807q;
            float fG = c1907p3 != null ? c1907p3.g(this) : 0.0f;
            p019b4.g.C1907p c1907p4 = c1906o.f26808r;
            this.f26851d.f26892f = new p019b4.g.C1894b(fG, c1907p4 != null ? c1907p4.h(this) : 0.0f, c1906o.f26809s.g(this), c1906o.f26810t.g(this));
            if (!this.f26851d.f26887a.f26648L.booleanValue()) {
                p019b4.g.C1894b c1894b2 = this.f26851d.f26892f;
                O0(c1894b2.f26758a, c1894b2.f26759b, c1894b2.f26760c, c1894b2.f26761d);
            }
            c1906o.f26727h = this.f26851d.f26892f;
            U0(c1906o);
            p(c1906o);
            boolean zM0 = m0();
            X0();
            this.f26848a.save();
            this.f26848a.concat(o(this.f26851d.f26892f, c1894b, eVar));
            this.f26848a.drawBitmap(bitmapS, 0.0f, 0.0f, new Paint(this.f26851d.f26887a.f26665c0 != b4.g.E.e.optimizeSpeed ? 2 : 0));
            this.f26848a.restore();
            if (zM0) {
                j0(c1906o);
            }
        }
    }

    private Bitmap s(String str) {
        int iIndexOf;
        if (!str.startsWith("data:") || str.length() < 14 || (iIndexOf = str.indexOf(44)) < 12 || !";base64".equals(str.substring(iIndexOf - 7, iIndexOf))) {
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode(str.substring(iIndexOf + 1), 0);
            return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        } catch (Exception e10) {
            Log.e("SVGAndroidRenderer", "Could not decode bad Data URL", e10);
            return null;
        }
    }

    private void s0(p019b4.g.C1908q c1908q) {
        y("Line render", new Object[0]);
        W0(this.f26851d, c1908q);
        if (A() && Y0() && this.f26851d.f26889c) {
            Matrix matrix = c1908q.f26804n;
            if (matrix != null) {
                this.f26848a.concat(matrix);
            }
            Path pathA0 = a0(c1908q);
            U0(c1908q);
            r(c1908q);
            p(c1908q);
            boolean zM0 = m0();
            C(pathA0);
            I0(c1908q);
            if (zM0) {
                j0(c1908q);
            }
        }
    }

    private Typeface t(String str, Integer num, b4.g.E.b bVar) {
        int i10;
        boolean z10 = bVar == b4.g.E.b.Italic;
        if (num.intValue() > 500) {
            i10 = z10 ? 3 : 1;
        } else {
            i10 = z10 ? 2 : 0;
        }
        str.getClass();
        switch (str) {
            case "sans-serif":
                return Typeface.create(Typeface.SANS_SERIF, i10);
            case "monospace":
                return Typeface.create(Typeface.MONOSPACE, i10);
            case "fantasy":
                return Typeface.create(Typeface.SANS_SERIF, i10);
            case "serif":
                return Typeface.create(Typeface.SERIF, i10);
            case "cursive":
                return Typeface.create(Typeface.SANS_SERIF, i10);
            default:
                return null;
        }
    }

    private void t0(p019b4.g.C1913v c1913v) {
        y("Path render", new Object[0]);
        if (c1913v.f26832o == null) {
            return;
        }
        W0(this.f26851d, c1913v);
        if (A() && Y0()) {
            C0363h c0363h = this.f26851d;
            if (c0363h.f26889c || c0363h.f26888b) {
                Matrix matrix = c1913v.f26804n;
                if (matrix != null) {
                    this.f26848a.concat(matrix);
                }
                Path pathF = new d(c1913v.f26832o).f();
                if (c1913v.f26727h == null) {
                    c1913v.f26727h = m(pathF);
                }
                U0(c1913v);
                r(c1913v);
                p(c1913v);
                boolean zM0 = m0();
                if (this.f26851d.f26888b) {
                    pathF.setFillType(U());
                    B(c1913v, pathF);
                }
                if (this.f26851d.f26889c) {
                    C(pathF);
                }
                I0(c1913v);
                if (zM0) {
                    j0(c1913v);
                }
            }
        }
    }

    private void u(b4.g.N n10) {
        Boolean bool;
        if ((n10 instanceof b4.g.L) && (bool = ((b4.g.L) n10).f26729d) != null) {
            this.f26851d.f26894h = bool.booleanValue();
        }
    }

    private void u0(p019b4.g.C1917z c1917z) {
        y("PolyLine render", new Object[0]);
        W0(this.f26851d, c1917z);
        if (A() && Y0()) {
            C0363h c0363h = this.f26851d;
            if (c0363h.f26889c || c0363h.f26888b) {
                Matrix matrix = c1917z.f26804n;
                if (matrix != null) {
                    this.f26848a.concat(matrix);
                }
                if (c1917z.f26846o.length < 2) {
                    return;
                }
                Path pathB0 = b0(c1917z);
                U0(c1917z);
                pathB0.setFillType(U());
                r(c1917z);
                p(c1917z);
                boolean zM0 = m0();
                if (this.f26851d.f26888b) {
                    B(c1917z, pathB0);
                }
                if (this.f26851d.f26889c) {
                    C(pathB0);
                }
                I0(c1917z);
                if (zM0) {
                    j0(c1917z);
                }
            }
        }
    }

    private static double v(double d10) {
        if (d10 < -1.0d) {
            return 3.141592653589793d;
        }
        if (d10 > 1.0d) {
            return 0.0d;
        }
        return Math.acos(d10);
    }

    private void v0(b4.g.A a10) {
        y("Polygon render", new Object[0]);
        W0(this.f26851d, a10);
        if (A() && Y0()) {
            C0363h c0363h = this.f26851d;
            if (c0363h.f26889c || c0363h.f26888b) {
                Matrix matrix = a10.f26804n;
                if (matrix != null) {
                    this.f26848a.concat(matrix);
                }
                if (a10.f26846o.length < 2) {
                    return;
                }
                Path pathB0 = b0(a10);
                U0(a10);
                r(a10);
                p(a10);
                boolean zM0 = m0();
                if (this.f26851d.f26888b) {
                    B(a10, pathB0);
                }
                if (this.f26851d.f26889c) {
                    C(pathB0);
                }
                I0(a10);
                if (zM0) {
                    j0(a10);
                }
            }
        }
    }

    private static int w(float f10) {
        int i10 = (int) (f10 * 256.0f);
        if (i10 < 0) {
            return 0;
        }
        if (i10 > 255) {
            return 255;
        }
        return i10;
    }

    private void w0(b4.g.B b10) {
        y("Rect render", new Object[0]);
        p019b4.g.C1907p c1907p = b10.f26632q;
        if (c1907p == null || b10.f26633r == null || c1907p.j() || b10.f26633r.j()) {
            return;
        }
        W0(this.f26851d, b10);
        if (A() && Y0()) {
            Matrix matrix = b10.f26804n;
            if (matrix != null) {
                this.f26848a.concat(matrix);
            }
            Path pathC0 = c0(b10);
            U0(b10);
            r(b10);
            p(b10);
            boolean zM0 = m0();
            if (this.f26851d.f26888b) {
                B(b10, pathC0);
            }
            if (this.f26851d.f26889c) {
                C(pathC0);
            }
            if (zM0) {
                j0(b10);
            }
        }
    }

    private static int x(int i10, float f10) {
        int i11 = 255;
        int iRound = Math.round(((i10 >> 24) & 255) * f10);
        if (iRound < 0) {
            i11 = 0;
        } else if (iRound <= 255) {
            i11 = iRound;
        }
        return (i10 & 16777215) | (i11 << 24);
    }

    private void x0(b4.g.F f10) {
        z0(f10, f0(f10.f26711q, f10.f26712r, f10.f26713s, f10.f26714t), f10.f26745p, f10.f26739o);
    }

    private void y0(b4.g.F f10, p019b4.g.C1894b c1894b) {
        z0(f10, c1894b, f10.f26745p, f10.f26739o);
    }

    private void z(boolean z10, p019b4.g.C1894b c1894b, p019b4.g.C1912u c1912u) {
        b4.g.N nS = this.f26850c.s(c1912u.f26830q);
        if (nS == null) {
            F("%s reference '%s' not found", z10 ? "Fill" : "Stroke", c1912u.f26830q);
            b4.g.O o10 = c1912u.f26831r;
            if (o10 != null) {
                P0(this.f26851d, z10, o10);
                return;
            } else if (z10) {
                this.f26851d.f26888b = false;
                return;
            } else {
                this.f26851d.f26889c = false;
                return;
            }
        }
        if (nS instanceof b4.g.M) {
            X(z10, c1894b, (b4.g.M) nS);
        } else if (nS instanceof b4.g.Q) {
            e0(z10, c1894b, (b4.g.Q) nS);
        } else if (nS instanceof b4.g.C) {
            Q0(z10, (b4.g.C) nS);
        }
    }

    private void z0(b4.g.F f10, p019b4.g.C1894b c1894b, p019b4.g.C1894b c1894b2, p019b4.e eVar) {
        y("Svg render", new Object[0]);
        if (c1894b.f26760c == 0.0f || c1894b.f26761d == 0.0f) {
            return;
        }
        if (eVar == null && (eVar = f10.f26739o) == null) {
            eVar = p019b4.e.f26594e;
        }
        W0(this.f26851d, f10);
        if (A()) {
            C0363h c0363h = this.f26851d;
            c0363h.f26892f = c1894b;
            if (!c0363h.f26887a.f26648L.booleanValue()) {
                p019b4.g.C1894b c1894b3 = this.f26851d.f26892f;
                O0(c1894b3.f26758a, c1894b3.f26759b, c1894b3.f26760c, c1894b3.f26761d);
            }
            q(f10, this.f26851d.f26892f);
            if (c1894b2 != null) {
                this.f26848a.concat(o(this.f26851d.f26892f, c1894b2, eVar));
                this.f26851d.f26893g = f10.f26745p;
            } else {
                Canvas canvas = this.f26848a;
                p019b4.g.C1894b c1894b4 = this.f26851d.f26892f;
                canvas.translate(c1894b4.f26758a, c1894b4.f26759b);
            }
            boolean zM0 = m0();
            X0();
            F0(f10, true);
            if (zM0) {
                j0(f10);
            }
            U0(f10);
        }
    }

    void G0(p019b4.g gVar, p019b4.f fVar) {
        p019b4.g.C1894b c1894b;
        p019b4.e eVar;
        if (fVar == null) {
            throw new NullPointerException("renderOptions shouldn't be null");
        }
        this.f26850c = gVar;
        b4.g.F fM = gVar.m();
        if (fM == null) {
            Z0("Nothing to render. Document is empty.", new Object[0]);
            return;
        }
        if (fVar.e()) {
            b4.g.L lJ = this.f26850c.j(fVar.f26621e);
            if (lJ == null || !(lJ instanceof b4.g.f0)) {
                Log.w("SVGAndroidRenderer", String.format("View element with id \"%s\" not found.", fVar.f26621e));
                return;
            }
            b4.g.f0 f0Var = (b4.g.f0) lJ;
            c1894b = f0Var.f26745p;
            if (c1894b == null) {
                Log.w("SVGAndroidRenderer", String.format("View element with id \"%s\" is missing a viewBox attribute.", fVar.f26621e));
                return;
            }
            eVar = f0Var.f26739o;
        } else {
            c1894b = fVar.f() ? fVar.f26620d : fM.f26745p;
            eVar = fVar.c() ? fVar.f26618b : fM.f26739o;
        }
        if (fVar.b()) {
            gVar.a(fVar.f26617a);
        }
        if (fVar.d()) {
            b4.b.q qVar = new b4.b.q();
            this.f26855h = qVar;
            qVar.f26576a = gVar.j(fVar.f26619c);
        }
        N0();
        u(fM);
        S0();
        p019b4.g.C1894b c1894b2 = new p019b4.g.C1894b(fVar.f26622f);
        p019b4.g.C1907p c1907p = fM.f26713s;
        if (c1907p != null) {
            c1894b2.f26760c = c1907p.f(this, c1894b2.f26760c);
        }
        p019b4.g.C1907p c1907p2 = fM.f26714t;
        if (c1907p2 != null) {
            c1894b2.f26761d = c1907p2.f(this, c1894b2.f26761d);
        }
        z0(fM, c1894b2, c1894b, eVar);
        R0();
        if (fVar.b()) {
            gVar.b();
        }
    }

    float Q() {
        return this.f26851d.f26890d.getTextSize();
    }

    float R() {
        return this.f26851d.f26890d.getTextSize() / 2.0f;
    }

    p019b4.g.C1894b S() {
        C0363h c0363h = this.f26851d;
        p019b4.g.C1894b c1894b = c0363h.f26893g;
        return c1894b != null ? c1894b : c0363h.f26892f;
    }

    float T() {
        return this.f26849b;
    }

    private class k extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f26901b;

        private k() {
            super(h.this, null);
            this.f26901b = 0.0f;
        }

        @Override // b4.h.j
        public void b(String str) {
            this.f26901b += h.this.f26851d.f26890d.measureText(str);
        }

        /* synthetic */ k(h hVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: b4.h$h, reason: collision with other inner class name */
    private class C0363h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        b4.g.E f26887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f26888b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f26889c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Paint f26890d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Paint f26891e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        p019b4.g.C1894b f26892f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        p019b4.g.C1894b f26893g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f26894h;

        C0363h() {
            Paint paint = new Paint();
            this.f26890d = paint;
            paint.setFlags(193);
            this.f26890d.setHinting(0);
            this.f26890d.setStyle(Paint.Style.FILL);
            Paint paint2 = this.f26890d;
            Typeface typeface = Typeface.DEFAULT;
            paint2.setTypeface(typeface);
            Paint paint3 = new Paint();
            this.f26891e = paint3;
            paint3.setFlags(193);
            this.f26891e.setHinting(0);
            this.f26891e.setStyle(Paint.Style.STROKE);
            this.f26891e.setTypeface(typeface);
            this.f26887a = b4.g.E.c();
        }

        C0363h(C0363h c0363h) {
            this.f26888b = c0363h.f26888b;
            this.f26889c = c0363h.f26889c;
            this.f26890d = new Paint(c0363h.f26890d);
            this.f26891e = new Paint(c0363h.f26891e);
            p019b4.g.C1894b c1894b = c0363h.f26892f;
            if (c1894b != null) {
                this.f26892f = new p019b4.g.C1894b(c1894b);
            }
            p019b4.g.C1894b c1894b2 = c0363h.f26893g;
            if (c1894b2 != null) {
                this.f26893g = new p019b4.g.C1894b(c1894b2);
            }
            this.f26894h = c0363h.f26894h;
            try {
                this.f26887a = (b4.g.E) c0363h.f26887a.clone();
            } catch (CloneNotSupportedException e10) {
                Log.e("SVGAndroidRenderer", "Unexpected clone error", e10);
                this.f26887a = b4.g.E.c();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void y(String str, Object... objArr) {
    }
}
