package p019b4;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f26623g = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private F f26624a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f26625b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f26626c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f26627d = 96.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b.r f26628e = new b.r();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map f26629f = new HashMap();

    static class A extends C1917z {
        A() {
        }

        @Override // p019b4.g.C1917z, b4.g.N
        String o() {
            return "polygon";
        }
    }

    static class B extends AbstractC1903l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        C1907p f26630o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        C1907p f26631p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        C1907p f26632q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        C1907p f26633r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        C1907p f26634s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        C1907p f26635t;

        B() {
        }

        @Override // b4.g.N
        String o() {
            return "rect";
        }
    }

    static class E implements Cloneable {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        C1907p[] f26637A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        C1907p f26638B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        Float f26639C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        C1898f f26640D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        List f26641E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        C1907p f26642F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        Integer f26643G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        b f26644H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        EnumC0361g f26645I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        h f26646J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        f f26647K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        Boolean f26648L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        C1895c f26649M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        String f26650N;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        String f26651O;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        String f26652P;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        Boolean f26653Q;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        Boolean f26654R;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        O f26655S;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        Float f26656T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        String f26657U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        a f26658V;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        String f26659W;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        O f26660X;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        Float f26661Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        O f26662Z;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        Float f26663a0;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        i f26664b0;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        e f26665c0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        long f26666q = 0;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        O f26667r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        a f26668s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Float f26669t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        O f26670u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Float f26671v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        C1907p f26672w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        c f26673x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        d f26674y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        Float f26675z;

        public enum a {
            NonZero,
            EvenOdd
        }

        public enum b {
            Normal,
            Italic,
            Oblique
        }

        public enum c {
            Butt,
            Round,
            Square
        }

        public enum d {
            Miter,
            Round,
            Bevel
        }

        public enum e {
            auto,
            optimizeQuality,
            optimizeSpeed
        }

        public enum f {
            Start,
            Middle,
            End
        }

        /* JADX INFO: renamed from: b4.g$E$g, reason: collision with other inner class name */
        public enum EnumC0361g {
            None,
            Underline,
            Overline,
            LineThrough,
            Blink
        }

        public enum h {
            LTR,
            RTL
        }

        public enum i {
            None,
            NonScalingStroke
        }

        E() {
        }

        static E c() {
            E e10 = new E();
            e10.f26666q = -1L;
            C1898f c1898f = C1898f.f26787r;
            e10.f26667r = c1898f;
            a aVar = a.NonZero;
            e10.f26668s = aVar;
            Float fValueOf = Float.valueOf(1.0f);
            e10.f26669t = fValueOf;
            e10.f26670u = null;
            e10.f26671v = fValueOf;
            e10.f26672w = new C1907p(1.0f);
            e10.f26673x = c.Butt;
            e10.f26674y = d.Miter;
            e10.f26675z = Float.valueOf(4.0f);
            e10.f26637A = null;
            e10.f26638B = new C1907p(0.0f);
            e10.f26639C = fValueOf;
            e10.f26640D = c1898f;
            e10.f26641E = null;
            e10.f26642F = new C1907p(12.0f, d0.pt);
            e10.f26643G = 400;
            e10.f26644H = b.Normal;
            e10.f26645I = EnumC0361g.None;
            e10.f26646J = h.LTR;
            e10.f26647K = f.Start;
            Boolean bool = Boolean.TRUE;
            e10.f26648L = bool;
            e10.f26649M = null;
            e10.f26650N = null;
            e10.f26651O = null;
            e10.f26652P = null;
            e10.f26653Q = bool;
            e10.f26654R = bool;
            e10.f26655S = c1898f;
            e10.f26656T = fValueOf;
            e10.f26657U = null;
            e10.f26658V = aVar;
            e10.f26659W = null;
            e10.f26660X = null;
            e10.f26661Y = fValueOf;
            e10.f26662Z = null;
            e10.f26663a0 = fValueOf;
            e10.f26664b0 = i.None;
            e10.f26665c0 = e.auto;
            return e10;
        }

        protected Object clone() {
            E e10 = (E) super.clone();
            C1907p[] c1907pArr = this.f26637A;
            if (c1907pArr != null) {
                e10.f26637A = (C1907p[]) c1907pArr.clone();
            }
            return e10;
        }

        void d(boolean z10) {
            Float fValueOf = Float.valueOf(1.0f);
            Boolean bool = Boolean.TRUE;
            this.f26653Q = bool;
            if (!z10) {
                bool = Boolean.FALSE;
            }
            this.f26648L = bool;
            this.f26649M = null;
            this.f26657U = null;
            this.f26639C = fValueOf;
            this.f26655S = C1898f.f26787r;
            this.f26656T = fValueOf;
            this.f26659W = null;
            this.f26660X = null;
            this.f26661Y = fValueOf;
            this.f26662Z = null;
            this.f26663a0 = fValueOf;
            this.f26664b0 = i.None;
        }
    }

    static class F extends R {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        C1907p f26711q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        C1907p f26712r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        C1907p f26713s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        C1907p f26714t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public String f26715u;

        F() {
        }

        @Override // b4.g.N
        String o() {
            return "svg";
        }
    }

    interface G {
        Set a();

        String b();

        void c(Set set);

        void f(Set set);

        Set g();

        void h(Set set);

        void i(Set set);

        void k(String str);

        Set m();

        Set n();
    }

    static abstract class H extends K implements J, G {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        List f26716i = new ArrayList();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Set f26717j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        String f26718k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Set f26719l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Set f26720m = null;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Set f26721n = null;

        H() {
        }

        @Override // b4.g.G
        public Set a() {
            return null;
        }

        @Override // b4.g.G
        public String b() {
            return this.f26718k;
        }

        @Override // b4.g.G
        public void c(Set set) {
            this.f26721n = set;
        }

        @Override // b4.g.J
        public List e() {
            return this.f26716i;
        }

        @Override // b4.g.G
        public void f(Set set) {
            this.f26717j = set;
        }

        @Override // b4.g.G
        public Set g() {
            return this.f26717j;
        }

        @Override // b4.g.G
        public void h(Set set) {
            this.f26719l = set;
        }

        @Override // b4.g.G
        public void i(Set set) {
            this.f26720m = set;
        }

        @Override // b4.g.J
        public void j(N n10) {
            this.f26716i.add(n10);
        }

        @Override // b4.g.G
        public void k(String str) {
            this.f26718k = str;
        }

        @Override // b4.g.G
        public Set m() {
            return this.f26720m;
        }

        @Override // b4.g.G
        public Set n() {
            return this.f26721n;
        }
    }

    static abstract class I extends K implements G {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Set f26722i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        String f26723j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Set f26724k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Set f26725l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Set f26726m = null;

        I() {
        }

        @Override // b4.g.G
        public Set a() {
            return this.f26724k;
        }

        @Override // b4.g.G
        public String b() {
            return this.f26723j;
        }

        @Override // b4.g.G
        public void c(Set set) {
            this.f26726m = set;
        }

        @Override // b4.g.G
        public void f(Set set) {
            this.f26722i = set;
        }

        @Override // b4.g.G
        public Set g() {
            return this.f26722i;
        }

        @Override // b4.g.G
        public void h(Set set) {
            this.f26724k = set;
        }

        @Override // b4.g.G
        public void i(Set set) {
            this.f26725l = set;
        }

        @Override // b4.g.G
        public void k(String str) {
            this.f26723j = str;
        }

        @Override // b4.g.G
        public Set m() {
            return this.f26725l;
        }

        @Override // b4.g.G
        public Set n() {
            return this.f26726m;
        }
    }

    interface J {
        List e();

        void j(N n10);
    }

    static abstract class K extends L {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        C1894b f26727h = null;

        K() {
        }
    }

    static abstract class L extends N {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f26728c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Boolean f26729d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        E f26730e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        E f26731f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        List f26732g = null;

        L() {
        }

        public String toString() {
            return o();
        }
    }

    static class M extends AbstractC1901j {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        C1907p f26733m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        C1907p f26734n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        C1907p f26735o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        C1907p f26736p;

        M() {
        }

        @Override // b4.g.N
        String o() {
            return "linearGradient";
        }
    }

    static class N {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g f26737a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        J f26738b;

        N() {
        }

        abstract String o();
    }

    static abstract class O implements Cloneable {
        O() {
        }
    }

    static abstract class P extends H {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        e f26739o = null;

        P() {
        }
    }

    static class Q extends AbstractC1901j {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        C1907p f26740m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        C1907p f26741n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        C1907p f26742o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        C1907p f26743p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        C1907p f26744q;

        Q() {
        }

        @Override // b4.g.N
        String o() {
            return "radialGradient";
        }
    }

    static abstract class R extends P {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        C1894b f26745p;

        R() {
        }
    }

    static class S extends C1904m {
        S() {
        }

        @Override // p019b4.g.C1904m, b4.g.N
        String o() {
            return "switch";
        }
    }

    static class T extends R implements InterfaceC1911t {
        T() {
        }

        @Override // b4.g.N
        String o() {
            return "symbol";
        }
    }

    static class U extends Y implements X {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        String f26746o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private b0 f26747p;

        U() {
        }

        @Override // b4.g.X
        public b0 d() {
            return this.f26747p;
        }

        @Override // b4.g.N
        String o() {
            return "tref";
        }

        public void p(b0 b0Var) {
            this.f26747p = b0Var;
        }
    }

    static class V extends a0 implements X {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private b0 f26748s;

        V() {
        }

        @Override // b4.g.X
        public b0 d() {
            return this.f26748s;
        }

        @Override // b4.g.N
        String o() {
            return "tspan";
        }

        public void p(b0 b0Var) {
            this.f26748s = b0Var;
        }
    }

    static class W extends a0 implements b0, InterfaceC1905n {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Matrix f26749s;

        W() {
        }

        @Override // p019b4.g.InterfaceC1905n
        public void l(Matrix matrix) {
            this.f26749s = matrix;
        }

        @Override // b4.g.N
        String o() {
            return "text";
        }
    }

    interface X {
        b0 d();
    }

    static abstract class Y extends H {
        Y() {
        }

        @Override // b4.g.H, b4.g.J
        public void j(N n10) throws j {
            if (n10 instanceof X) {
                this.f26716i.add(n10);
                return;
            }
            throw new j("Text content elements cannot contain " + n10 + " elements.");
        }
    }

    static class Z extends Y implements X {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        String f26750o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        C1907p f26751p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private b0 f26752q;

        Z() {
        }

        @Override // b4.g.X
        public b0 d() {
            return this.f26752q;
        }

        @Override // b4.g.N
        String o() {
            return "textPath";
        }

        public void p(b0 b0Var) {
            this.f26752q = b0Var;
        }
    }

    /* JADX INFO: renamed from: b4.g$a, reason: case insensitive filesystem */
    static /* synthetic */ class C1893a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f26753a;

        static {
            int[] iArr = new int[d0.values().length];
            f26753a = iArr;
            try {
                iArr[d0.px.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26753a[d0.em.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26753a[d0.ex.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26753a[d0.in.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26753a[d0.cm.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26753a[d0.mm.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f26753a[d0.pt.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f26753a[d0.pc.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f26753a[d0.percent.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    static abstract class a0 extends Y {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        List f26754o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        List f26755p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        List f26756q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        List f26757r;

        a0() {
        }
    }

    interface b0 {
    }

    /* JADX INFO: renamed from: b4.g$c, reason: case insensitive filesystem */
    static class C1895c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        C1907p f26762a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        C1907p f26763b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        C1907p f26764c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        C1907p f26765d;

        C1895c(C1907p c1907p, C1907p c1907p2, C1907p c1907p3, C1907p c1907p4) {
            this.f26762a = c1907p;
            this.f26763b = c1907p2;
            this.f26764c = c1907p3;
            this.f26765d = c1907p4;
        }
    }

    static class c0 extends N implements X {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f26766c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private b0 f26767d;

        c0(String str) {
            this.f26766c = str;
        }

        @Override // b4.g.X
        public b0 d() {
            return this.f26767d;
        }

        public String toString() {
            return "TextChild: '" + this.f26766c + "'";
        }
    }

    /* JADX INFO: renamed from: b4.g$d, reason: case insensitive filesystem */
    static class C1896d extends AbstractC1903l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        C1907p f26768o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        C1907p f26769p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        C1907p f26770q;

        C1896d() {
        }

        @Override // b4.g.N
        String o() {
            return "circle";
        }
    }

    enum d0 {
        px,
        em,
        ex,
        in,
        cm,
        mm,
        pt,
        pc,
        percent
    }

    /* JADX INFO: renamed from: b4.g$e, reason: case insensitive filesystem */
    static class C1897e extends C1904m implements InterfaceC1911t {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Boolean f26781p;

        C1897e() {
        }

        @Override // p019b4.g.C1904m, b4.g.N
        String o() {
            return "clipPath";
        }
    }

    static class e0 extends C1904m {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        String f26782p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        C1907p f26783q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        C1907p f26784r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        C1907p f26785s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        C1907p f26786t;

        e0() {
        }

        @Override // p019b4.g.C1904m, b4.g.N
        String o() {
            return "use";
        }
    }

    /* JADX INFO: renamed from: b4.g$f, reason: case insensitive filesystem */
    static class C1898f extends O {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        static final C1898f f26787r = new C1898f(-16777216);

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        static final C1898f f26788s = new C1898f(0);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f26789q;

        C1898f(int i10) {
            this.f26789q = i10;
        }

        public String toString() {
            return String.format("#%08x", Integer.valueOf(this.f26789q));
        }
    }

    static class f0 extends R implements InterfaceC1911t {
        f0() {
        }

        @Override // b4.g.N
        String o() {
            return "view";
        }
    }

    /* JADX INFO: renamed from: b4.g$g, reason: collision with other inner class name */
    static class C0362g extends O {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static C0362g f26790q = new C0362g();

        private C0362g() {
        }

        static C0362g c() {
            return f26790q;
        }
    }

    /* JADX INFO: renamed from: b4.g$h, reason: case insensitive filesystem */
    static class C1899h extends C1904m implements InterfaceC1911t {
        C1899h() {
        }

        @Override // p019b4.g.C1904m, b4.g.N
        String o() {
            return "defs";
        }
    }

    /* JADX INFO: renamed from: b4.g$i, reason: case insensitive filesystem */
    static class C1900i extends AbstractC1903l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        C1907p f26791o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        C1907p f26792p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        C1907p f26793q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        C1907p f26794r;

        C1900i() {
        }

        @Override // b4.g.N
        String o() {
            return "ellipse";
        }
    }

    /* JADX INFO: renamed from: b4.g$j, reason: case insensitive filesystem */
    static abstract class AbstractC1901j extends L implements J {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        List f26795h = new ArrayList();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Boolean f26796i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Matrix f26797j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        EnumC1902k f26798k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        String f26799l;

        AbstractC1901j() {
        }

        @Override // b4.g.J
        public List e() {
            return this.f26795h;
        }

        @Override // b4.g.J
        public void j(N n10) throws j {
            if (n10 instanceof D) {
                this.f26795h.add(n10);
                return;
            }
            throw new j("Gradient elements cannot contain " + n10 + " elements.");
        }
    }

    /* JADX INFO: renamed from: b4.g$k, reason: case insensitive filesystem */
    enum EnumC1902k {
        pad,
        reflect,
        repeat
    }

    /* JADX INFO: renamed from: b4.g$l, reason: case insensitive filesystem */
    static abstract class AbstractC1903l extends I implements InterfaceC1905n {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Matrix f26804n;

        AbstractC1903l() {
        }

        @Override // p019b4.g.InterfaceC1905n
        public void l(Matrix matrix) {
            this.f26804n = matrix;
        }
    }

    /* JADX INFO: renamed from: b4.g$m, reason: case insensitive filesystem */
    static class C1904m extends H implements InterfaceC1905n {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Matrix f26805o;

        C1904m() {
        }

        @Override // p019b4.g.InterfaceC1905n
        public void l(Matrix matrix) {
            this.f26805o = matrix;
        }

        @Override // b4.g.N
        String o() {
            return "group";
        }
    }

    /* JADX INFO: renamed from: b4.g$n, reason: case insensitive filesystem */
    interface InterfaceC1905n {
        void l(Matrix matrix);
    }

    /* JADX INFO: renamed from: b4.g$o, reason: case insensitive filesystem */
    static class C1906o extends P implements InterfaceC1905n {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        String f26806p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        C1907p f26807q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        C1907p f26808r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        C1907p f26809s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        C1907p f26810t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Matrix f26811u;

        C1906o() {
        }

        @Override // p019b4.g.InterfaceC1905n
        public void l(Matrix matrix) {
            this.f26811u = matrix;
        }

        @Override // b4.g.N
        String o() {
            return "image";
        }
    }

    /* JADX INFO: renamed from: b4.g$q, reason: case insensitive filesystem */
    static class C1908q extends AbstractC1903l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        C1907p f26814o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        C1907p f26815p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        C1907p f26816q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        C1907p f26817r;

        C1908q() {
        }

        @Override // b4.g.N
        String o() {
            return "line";
        }
    }

    /* JADX INFO: renamed from: b4.g$r, reason: case insensitive filesystem */
    static class C1909r extends R implements InterfaceC1911t {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f26818q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        C1907p f26819r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        C1907p f26820s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        C1907p f26821t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        C1907p f26822u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Float f26823v;

        C1909r() {
        }

        @Override // b4.g.N
        String o() {
            return "marker";
        }
    }

    /* JADX INFO: renamed from: b4.g$s, reason: case insensitive filesystem */
    static class C1910s extends H implements InterfaceC1911t {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Boolean f26824o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Boolean f26825p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        C1907p f26826q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        C1907p f26827r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        C1907p f26828s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        C1907p f26829t;

        C1910s() {
        }

        @Override // b4.g.N
        String o() {
            return "mask";
        }
    }

    /* JADX INFO: renamed from: b4.g$t, reason: case insensitive filesystem */
    interface InterfaceC1911t {
    }

    /* JADX INFO: renamed from: b4.g$u, reason: case insensitive filesystem */
    static class C1912u extends O {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        String f26830q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        O f26831r;

        C1912u(String str, O o10) {
            this.f26830q = str;
            this.f26831r = o10;
        }

        public String toString() {
            return this.f26830q + " " + this.f26831r;
        }
    }

    /* JADX INFO: renamed from: b4.g$v, reason: case insensitive filesystem */
    static class C1913v extends AbstractC1903l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        C1914w f26832o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Float f26833p;

        C1913v() {
        }

        @Override // b4.g.N
        String o() {
            return "path";
        }
    }

    /* JADX INFO: renamed from: b4.g$w, reason: case insensitive filesystem */
    static class C1914w implements InterfaceC1915x {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f26835b = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f26837d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private byte[] f26834a = new byte[8];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float[] f26836c = new float[16];

        C1914w() {
        }

        private void f(byte b10) {
            int i10 = this.f26835b;
            byte[] bArr = this.f26834a;
            if (i10 == bArr.length) {
                byte[] bArr2 = new byte[bArr.length * 2];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                this.f26834a = bArr2;
            }
            byte[] bArr3 = this.f26834a;
            int i11 = this.f26835b;
            this.f26835b = i11 + 1;
            bArr3[i11] = b10;
        }

        private void g(int i10) {
            float[] fArr = this.f26836c;
            if (fArr.length < this.f26837d + i10) {
                float[] fArr2 = new float[fArr.length * 2];
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                this.f26836c = fArr2;
            }
        }

        @Override // p019b4.g.InterfaceC1915x
        public void a(float f10, float f11, float f12, float f13) {
            f((byte) 3);
            g(4);
            float[] fArr = this.f26836c;
            int i10 = this.f26837d;
            int i11 = i10 + 1;
            this.f26837d = i11;
            fArr[i10] = f10;
            int i12 = i10 + 2;
            this.f26837d = i12;
            fArr[i11] = f11;
            int i13 = i10 + 3;
            this.f26837d = i13;
            fArr[i12] = f12;
            this.f26837d = i10 + 4;
            fArr[i13] = f13;
        }

        @Override // p019b4.g.InterfaceC1915x
        public void b(float f10, float f11) {
            f((byte) 0);
            g(2);
            float[] fArr = this.f26836c;
            int i10 = this.f26837d;
            int i11 = i10 + 1;
            this.f26837d = i11;
            fArr[i10] = f10;
            this.f26837d = i10 + 2;
            fArr[i11] = f11;
        }

        @Override // p019b4.g.InterfaceC1915x
        public void c(float f10, float f11, float f12, float f13, float f14, float f15) {
            f((byte) 2);
            g(6);
            float[] fArr = this.f26836c;
            int i10 = this.f26837d;
            int i11 = i10 + 1;
            this.f26837d = i11;
            fArr[i10] = f10;
            int i12 = i10 + 2;
            this.f26837d = i12;
            fArr[i11] = f11;
            int i13 = i10 + 3;
            this.f26837d = i13;
            fArr[i12] = f12;
            int i14 = i10 + 4;
            this.f26837d = i14;
            fArr[i13] = f13;
            int i15 = i10 + 5;
            this.f26837d = i15;
            fArr[i14] = f14;
            this.f26837d = i10 + 6;
            fArr[i15] = f15;
        }

        @Override // p019b4.g.InterfaceC1915x
        public void close() {
            f((byte) 8);
        }

        @Override // p019b4.g.InterfaceC1915x
        public void d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            f((byte) ((z10 ? 2 : 0) | 4 | (z11 ? 1 : 0)));
            g(5);
            float[] fArr = this.f26836c;
            int i10 = this.f26837d;
            int i11 = i10 + 1;
            this.f26837d = i11;
            fArr[i10] = f10;
            int i12 = i10 + 2;
            this.f26837d = i12;
            fArr[i11] = f11;
            int i13 = i10 + 3;
            this.f26837d = i13;
            fArr[i12] = f12;
            int i14 = i10 + 4;
            this.f26837d = i14;
            fArr[i13] = f13;
            this.f26837d = i10 + 5;
            fArr[i14] = f14;
        }

        @Override // p019b4.g.InterfaceC1915x
        public void e(float f10, float f11) {
            f((byte) 1);
            g(2);
            float[] fArr = this.f26836c;
            int i10 = this.f26837d;
            int i11 = i10 + 1;
            this.f26837d = i11;
            fArr[i10] = f10;
            this.f26837d = i10 + 2;
            fArr[i11] = f11;
        }

        void h(InterfaceC1915x interfaceC1915x) {
            int i10 = 0;
            for (int i11 = 0; i11 < this.f26835b; i11++) {
                byte b10 = this.f26834a[i11];
                if (b10 == 0) {
                    float[] fArr = this.f26836c;
                    int i12 = i10 + 1;
                    float f10 = fArr[i10];
                    i10 += 2;
                    interfaceC1915x.b(f10, fArr[i12]);
                } else if (b10 == 1) {
                    float[] fArr2 = this.f26836c;
                    int i13 = i10 + 1;
                    float f11 = fArr2[i10];
                    i10 += 2;
                    interfaceC1915x.e(f11, fArr2[i13]);
                } else if (b10 == 2) {
                    float[] fArr3 = this.f26836c;
                    interfaceC1915x.c(fArr3[i10], fArr3[i10 + 1], fArr3[i10 + 2], fArr3[i10 + 3], fArr3[i10 + 4], fArr3[i10 + 5]);
                    i10 += 6;
                } else if (b10 == 3) {
                    float[] fArr4 = this.f26836c;
                    float f12 = fArr4[i10];
                    float f13 = fArr4[i10 + 1];
                    int i14 = i10 + 3;
                    float f14 = fArr4[i10 + 2];
                    i10 += 4;
                    interfaceC1915x.a(f12, f13, f14, fArr4[i14]);
                } else if (b10 != 8) {
                    boolean z10 = (b10 & 2) != 0;
                    boolean z11 = (b10 & 1) != 0;
                    float[] fArr5 = this.f26836c;
                    interfaceC1915x.d(fArr5[i10], fArr5[i10 + 1], fArr5[i10 + 2], z10, z11, fArr5[i10 + 3], fArr5[i10 + 4]);
                    i10 += 5;
                } else {
                    interfaceC1915x.close();
                }
            }
        }

        boolean i() {
            return this.f26835b == 0;
        }
    }

    /* JADX INFO: renamed from: b4.g$x, reason: case insensitive filesystem */
    interface InterfaceC1915x {
        void a(float f10, float f11, float f12, float f13);

        void b(float f10, float f11);

        void c(float f10, float f11, float f12, float f13, float f14, float f15);

        void close();

        void d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14);

        void e(float f10, float f11);
    }

    /* JADX INFO: renamed from: b4.g$y, reason: case insensitive filesystem */
    static class C1916y extends R implements InterfaceC1911t {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Boolean f26838q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Boolean f26839r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Matrix f26840s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        C1907p f26841t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        C1907p f26842u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        C1907p f26843v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        C1907p f26844w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        String f26845x;

        C1916y() {
        }

        @Override // b4.g.N
        String o() {
            return "pattern";
        }
    }

    /* JADX INFO: renamed from: b4.g$z, reason: case insensitive filesystem */
    static class C1917z extends AbstractC1903l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        float[] f26846o;

        C1917z() {
        }

        @Override // b4.g.N
        String o() {
            return "polyline";
        }
    }

    g() {
    }

    private String c(String str) {
        if (str.startsWith("\"") && str.endsWith("\"")) {
            str = str.substring(1, str.length() - 1).replace("\\\"", "\"");
        } else if (str.startsWith("'") && str.endsWith("'")) {
            str = str.substring(1, str.length() - 1).replace("\\'", "'");
        }
        return str.replace("\\\n", "").replace("\\A", "\n");
    }

    private C1894b e(float f10) {
        d0 d0Var;
        d0 d0Var2;
        d0 d0Var3;
        d0 d0Var4;
        float fD;
        d0 d0Var5;
        F f11 = this.f26624a;
        C1907p c1907p = f11.f26713s;
        C1907p c1907p2 = f11.f26714t;
        if (c1907p == null || c1907p.j() || (d0Var = c1907p.f26813r) == (d0Var2 = d0.percent) || d0Var == (d0Var3 = d0.em) || d0Var == (d0Var4 = d0.ex)) {
            return new C1894b(-1.0f, -1.0f, -1.0f, -1.0f);
        }
        float fD2 = c1907p.d(f10);
        if (c1907p2 == null) {
            C1894b c1894b = this.f26624a.f26745p;
            fD = c1894b != null ? (c1894b.f26761d * fD2) / c1894b.f26760c : fD2;
        } else {
            if (c1907p2.j() || (d0Var5 = c1907p2.f26813r) == d0Var2 || d0Var5 == d0Var3 || d0Var5 == d0Var4) {
                return new C1894b(-1.0f, -1.0f, -1.0f, -1.0f);
            }
            fD = c1907p2.d(f10);
        }
        return new C1894b(0.0f, 0.0f, fD2, fD);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private L i(J j10, String str) {
        L lI;
        L l10 = (L) j10;
        if (str.equals(l10.f26728c)) {
            return l10;
        }
        for (Object obj : j10.e()) {
            if (obj instanceof L) {
                L l11 = (L) obj;
                if (str.equals(l11.f26728c)) {
                    return l11;
                }
                if ((obj instanceof J) && (lI = i((J) obj, str)) != null) {
                    return lI;
                }
            }
        }
        return null;
    }

    static i k() {
        return null;
    }

    public static g l(InputStream inputStream) {
        return new k().z(inputStream, f26623g);
    }

    void A(String str) {
        this.f26625b = str;
    }

    void a(b.r rVar) {
        this.f26628e.b(rVar);
    }

    void b() {
        this.f26628e.e(b.u.RenderOptions);
    }

    List d() {
        return this.f26628e.c();
    }

    public float f() {
        if (this.f26624a != null) {
            return e(this.f26627d).f26761d;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    public RectF g() {
        F f10 = this.f26624a;
        if (f10 == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        C1894b c1894b = f10.f26745p;
        if (c1894b == null) {
            return null;
        }
        return c1894b.d();
    }

    public float h() {
        if (this.f26624a != null) {
            return e(this.f26627d).f26760c;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    L j(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.equals(this.f26624a.f26728c)) {
            return this.f26624a;
        }
        if (this.f26629f.containsKey(str)) {
            return (L) this.f26629f.get(str);
        }
        L lI = i(this.f26624a, str);
        this.f26629f.put(str, lI);
        return lI;
    }

    F m() {
        return this.f26624a;
    }

    boolean n() {
        return !this.f26628e.d();
    }

    public void o(Canvas canvas, f fVar) {
        if (fVar == null) {
            fVar = new f();
        }
        if (!fVar.g()) {
            fVar.h(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        }
        new h(canvas, this.f26627d).G0(this, fVar);
    }

    public Picture p() {
        return r(null);
    }

    public Picture q(int i10, int i11, f fVar) {
        Picture picture = new Picture();
        Canvas canvasBeginRecording = picture.beginRecording(i10, i11);
        if (fVar == null || fVar.f26622f == null) {
            fVar = fVar == null ? new f() : new f(fVar);
            fVar.h(0.0f, 0.0f, i10, i11);
        }
        new h(canvasBeginRecording, this.f26627d).G0(this, fVar);
        picture.endRecording();
        return picture;
    }

    public Picture r(f fVar) {
        C1907p c1907p;
        C1894b c1894b = (fVar == null || !fVar.f()) ? this.f26624a.f26745p : fVar.f26620d;
        if (fVar != null && fVar.g()) {
            return q((int) Math.ceil(fVar.f26622f.b()), (int) Math.ceil(fVar.f26622f.c()), fVar);
        }
        F f10 = this.f26624a;
        C1907p c1907p2 = f10.f26713s;
        if (c1907p2 != null) {
            d0 d0Var = c1907p2.f26813r;
            d0 d0Var2 = d0.percent;
            if (d0Var != d0Var2 && (c1907p = f10.f26714t) != null && c1907p.f26813r != d0Var2) {
                return q((int) Math.ceil(c1907p2.d(this.f26627d)), (int) Math.ceil(this.f26624a.f26714t.d(this.f26627d)), fVar);
            }
        }
        if (c1907p2 != null && c1894b != null) {
            float fD = c1907p2.d(this.f26627d);
            return q((int) Math.ceil(fD), (int) Math.ceil((c1894b.f26761d * fD) / c1894b.f26760c), fVar);
        }
        C1907p c1907p3 = f10.f26714t;
        if (c1907p3 == null || c1894b == null) {
            return q(IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING, IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING, fVar);
        }
        float fD2 = c1907p3.d(this.f26627d);
        return q((int) Math.ceil((c1894b.f26760c * fD2) / c1894b.f26761d), (int) Math.ceil(fD2), fVar);
    }

    N s(String str) {
        if (str == null) {
            return null;
        }
        String strC = c(str);
        if (strC.length() <= 1 || !strC.startsWith("#")) {
            return null;
        }
        return j(strC.substring(1));
    }

    void t(String str) {
        this.f26626c = str;
    }

    public void u(float f10) {
        F f11 = this.f26624a;
        if (f11 == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        f11.f26714t = new C1907p(f10);
    }

    public void v(String str) {
        F f10 = this.f26624a;
        if (f10 == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        f10.f26714t = k.o0(str);
    }

    public void w(float f10, float f11, float f12, float f13) {
        F f14 = this.f26624a;
        if (f14 == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        f14.f26745p = new C1894b(f10, f11, f12, f13);
    }

    public void x(float f10) {
        F f11 = this.f26624a;
        if (f11 == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        f11.f26713s = new C1907p(f10);
    }

    public void y(String str) {
        F f10 = this.f26624a;
        if (f10 == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        f10.f26713s = k.o0(str);
    }

    void z(F f10) {
        this.f26624a = f10;
    }

    /* JADX INFO: renamed from: b4.g$p, reason: case insensitive filesystem */
    static class C1907p implements Cloneable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        float f26812q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        d0 f26813r;

        C1907p(float f10, d0 d0Var) {
            this.f26812q = f10;
            this.f26813r = d0Var;
        }

        float c() {
            return this.f26812q;
        }

        float d(float f10) {
            int i10 = C1893a.f26753a[this.f26813r.ordinal()];
            if (i10 == 1) {
                return this.f26812q;
            }
            switch (i10) {
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    return this.f26812q * f10;
                case 5:
                    return (this.f26812q * f10) / 2.54f;
                case 6:
                    return (this.f26812q * f10) / 25.4f;
                case 7:
                    return (this.f26812q * f10) / 72.0f;
                case 8:
                    return (this.f26812q * f10) / 6.0f;
                default:
                    return this.f26812q;
            }
        }

        float e(h hVar) {
            if (this.f26813r != d0.percent) {
                return g(hVar);
            }
            C1894b c1894bS = hVar.S();
            if (c1894bS == null) {
                return this.f26812q;
            }
            float f10 = c1894bS.f26760c;
            float f11 = c1894bS.f26761d;
            if (f10 == f11) {
                return (this.f26812q * f10) / 100.0f;
            }
            return (this.f26812q * ((float) (Math.sqrt((f10 * f10) + (f11 * f11)) / 1.414213562373095d))) / 100.0f;
        }

        float f(h hVar, float f10) {
            return this.f26813r == d0.percent ? (this.f26812q * f10) / 100.0f : g(hVar);
        }

        float g(h hVar) {
            switch (C1893a.f26753a[this.f26813r.ordinal()]) {
                case 1:
                    return this.f26812q;
                case 2:
                    return this.f26812q * hVar.Q();
                case 3:
                    return this.f26812q * hVar.R();
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    return this.f26812q * hVar.T();
                case 5:
                    return (this.f26812q * hVar.T()) / 2.54f;
                case 6:
                    return (this.f26812q * hVar.T()) / 25.4f;
                case 7:
                    return (this.f26812q * hVar.T()) / 72.0f;
                case 8:
                    return (this.f26812q * hVar.T()) / 6.0f;
                case 9:
                    C1894b c1894bS = hVar.S();
                    return c1894bS == null ? this.f26812q : (this.f26812q * c1894bS.f26760c) / 100.0f;
                default:
                    return this.f26812q;
            }
        }

        float h(h hVar) {
            if (this.f26813r != d0.percent) {
                return g(hVar);
            }
            C1894b c1894bS = hVar.S();
            return c1894bS == null ? this.f26812q : (this.f26812q * c1894bS.f26761d) / 100.0f;
        }

        boolean i() {
            return this.f26812q < 0.0f;
        }

        boolean j() {
            return this.f26812q == 0.0f;
        }

        public String toString() {
            return String.valueOf(this.f26812q) + this.f26813r;
        }

        C1907p(float f10) {
            this.f26812q = f10;
            this.f26813r = d0.px;
        }
    }

    /* JADX INFO: renamed from: b4.g$b, reason: case insensitive filesystem */
    static class C1894b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f26758a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f26759b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f26760c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f26761d;

        C1894b(float f10, float f11, float f12, float f13) {
            this.f26758a = f10;
            this.f26759b = f11;
            this.f26760c = f12;
            this.f26761d = f13;
        }

        static C1894b a(float f10, float f11, float f12, float f13) {
            return new C1894b(f10, f11, f12 - f10, f13 - f11);
        }

        float b() {
            return this.f26758a + this.f26760c;
        }

        float c() {
            return this.f26759b + this.f26761d;
        }

        RectF d() {
            return new RectF(this.f26758a, this.f26759b, b(), c());
        }

        void e(C1894b c1894b) {
            float f10 = c1894b.f26758a;
            if (f10 < this.f26758a) {
                this.f26758a = f10;
            }
            float f11 = c1894b.f26759b;
            if (f11 < this.f26759b) {
                this.f26759b = f11;
            }
            if (c1894b.b() > b()) {
                this.f26760c = c1894b.b() - this.f26758a;
            }
            if (c1894b.c() > c()) {
                this.f26761d = c1894b.c() - this.f26759b;
            }
        }

        public String toString() {
            return "[" + this.f26758a + " " + this.f26759b + " " + this.f26760c + " " + this.f26761d + "]";
        }

        C1894b(C1894b c1894b) {
            this.f26758a = c1894b.f26758a;
            this.f26759b = c1894b.f26759b;
            this.f26760c = c1894b.f26760c;
            this.f26761d = c1894b.f26761d;
        }
    }

    static class C extends L implements J {
        C() {
        }

        @Override // b4.g.J
        public List e() {
            return Collections.EMPTY_LIST;
        }

        @Override // b4.g.N
        String o() {
            return "solidColor";
        }

        @Override // b4.g.J
        public void j(N n10) {
        }
    }

    static class D extends L implements J {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Float f26636h;

        D() {
        }

        @Override // b4.g.J
        public List e() {
            return Collections.EMPTY_LIST;
        }

        @Override // b4.g.N
        String o() {
            return "stop";
        }

        @Override // b4.g.J
        public void j(N n10) {
        }
    }
}
