package V3;

import F3.j;
import M3.C1042c;
import M3.l;
import M3.p;
import M3.r;
import Q3.i;
import Z3.k;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Cloneable {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f17622C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private Drawable f17624E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f17625F;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f17629J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private Resources.Theme f17630K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f17631L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f17632M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f17633N;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f17635P;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f17636q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Drawable f17640u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f17641v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Drawable f17642w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f17643x;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f17637r = 1.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private j f17638s = j.f5275e;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private com.bumptech.glide.h f17639t = com.bumptech.glide.h.NORMAL;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f17644y = true;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f17645z = -1;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f17620A = -1;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private D3.f f17621B = Y3.b.c();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f17623D = true;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private D3.h f17626G = new D3.h();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private Map f17627H = new Z3.b();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private Class f17628I = Object.class;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f17634O = true;

    private boolean M(int i10) {
        return N(this.f17636q, i10);
    }

    private static boolean N(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    private a W(l lVar, D3.l lVar2) {
        return X(lVar, lVar2, true);
    }

    private a X(l lVar, D3.l lVar2, boolean z10) {
        a aVarG0 = z10 ? g0(lVar, lVar2) : T(lVar, lVar2);
        aVarG0.f17634O = true;
        return aVarG0;
    }

    public final D3.f A() {
        return this.f17621B;
    }

    public final float B() {
        return this.f17637r;
    }

    public final Resources.Theme C() {
        return this.f17630K;
    }

    public final Map D() {
        return this.f17627H;
    }

    public final boolean E() {
        return this.f17635P;
    }

    public final boolean F() {
        return this.f17632M;
    }

    protected final boolean G() {
        return this.f17631L;
    }

    public final boolean H(a aVar) {
        return Float.compare(aVar.f17637r, this.f17637r) == 0 && this.f17641v == aVar.f17641v && Z3.l.e(this.f17640u, aVar.f17640u) && this.f17643x == aVar.f17643x && Z3.l.e(this.f17642w, aVar.f17642w) && this.f17625F == aVar.f17625F && Z3.l.e(this.f17624E, aVar.f17624E) && this.f17644y == aVar.f17644y && this.f17645z == aVar.f17645z && this.f17620A == aVar.f17620A && this.f17622C == aVar.f17622C && this.f17623D == aVar.f17623D && this.f17632M == aVar.f17632M && this.f17633N == aVar.f17633N && this.f17638s.equals(aVar.f17638s) && this.f17639t == aVar.f17639t && this.f17626G.equals(aVar.f17626G) && this.f17627H.equals(aVar.f17627H) && this.f17628I.equals(aVar.f17628I) && Z3.l.e(this.f17621B, aVar.f17621B) && Z3.l.e(this.f17630K, aVar.f17630K);
    }

    public final boolean I() {
        return this.f17644y;
    }

    public final boolean K() {
        return M(8);
    }

    boolean L() {
        return this.f17634O;
    }

    public final boolean O() {
        return this.f17622C;
    }

    public final boolean Q() {
        return Z3.l.u(this.f17620A, this.f17645z);
    }

    public a R() {
        this.f17629J = true;
        return Y();
    }

    public a S(boolean z10) {
        if (this.f17631L) {
            return clone().S(z10);
        }
        this.f17633N = z10;
        this.f17636q |= 524288;
        return Z();
    }

    final a T(l lVar, D3.l lVar2) {
        if (this.f17631L) {
            return clone().T(lVar, lVar2);
        }
        i(lVar);
        return f0(lVar2, false);
    }

    public a U(int i10, int i11) {
        if (this.f17631L) {
            return clone().U(i10, i11);
        }
        this.f17620A = i10;
        this.f17645z = i11;
        this.f17636q |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
        return Z();
    }

    public a V(com.bumptech.glide.h hVar) {
        if (this.f17631L) {
            return clone().V(hVar);
        }
        this.f17639t = (com.bumptech.glide.h) k.d(hVar);
        this.f17636q |= 8;
        return Z();
    }

    protected final a Z() {
        if (this.f17629J) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return Y();
    }

    public a a0(D3.g gVar, Object obj) {
        if (this.f17631L) {
            return clone().a0(gVar, obj);
        }
        k.d(gVar);
        k.d(obj);
        this.f17626G.e(gVar, obj);
        return Z();
    }

    public a b0(D3.f fVar) {
        if (this.f17631L) {
            return clone().b0(fVar);
        }
        this.f17621B = (D3.f) k.d(fVar);
        this.f17636q |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
        return Z();
    }

    public a c(a aVar) {
        if (this.f17631L) {
            return clone().c(aVar);
        }
        if (N(aVar.f17636q, 2)) {
            this.f17637r = aVar.f17637r;
        }
        if (N(aVar.f17636q, 262144)) {
            this.f17632M = aVar.f17632M;
        }
        if (N(aVar.f17636q, 1048576)) {
            this.f17635P = aVar.f17635P;
        }
        if (N(aVar.f17636q, 4)) {
            this.f17638s = aVar.f17638s;
        }
        if (N(aVar.f17636q, 8)) {
            this.f17639t = aVar.f17639t;
        }
        if (N(aVar.f17636q, 16)) {
            this.f17640u = aVar.f17640u;
            this.f17641v = 0;
            this.f17636q &= -33;
        }
        if (N(aVar.f17636q, 32)) {
            this.f17641v = aVar.f17641v;
            this.f17640u = null;
            this.f17636q &= -17;
        }
        if (N(aVar.f17636q, 64)) {
            this.f17642w = aVar.f17642w;
            this.f17643x = 0;
            this.f17636q &= -129;
        }
        if (N(aVar.f17636q, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT)) {
            this.f17643x = aVar.f17643x;
            this.f17642w = null;
            this.f17636q &= -65;
        }
        if (N(aVar.f17636q, IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER)) {
            this.f17644y = aVar.f17644y;
        }
        if (N(aVar.f17636q, IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING)) {
            this.f17620A = aVar.f17620A;
            this.f17645z = aVar.f17645z;
        }
        if (N(aVar.f17636q, IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET)) {
            this.f17621B = aVar.f17621B;
        }
        if (N(aVar.f17636q, 4096)) {
            this.f17628I = aVar.f17628I;
        }
        if (N(aVar.f17636q, 8192)) {
            this.f17624E = aVar.f17624E;
            this.f17625F = 0;
            this.f17636q &= -16385;
        }
        if (N(aVar.f17636q, 16384)) {
            this.f17625F = aVar.f17625F;
            this.f17624E = null;
            this.f17636q &= -8193;
        }
        if (N(aVar.f17636q, 32768)) {
            this.f17630K = aVar.f17630K;
        }
        if (N(aVar.f17636q, 65536)) {
            this.f17623D = aVar.f17623D;
        }
        if (N(aVar.f17636q, 131072)) {
            this.f17622C = aVar.f17622C;
        }
        if (N(aVar.f17636q, 2048)) {
            this.f17627H.putAll(aVar.f17627H);
            this.f17634O = aVar.f17634O;
        }
        if (N(aVar.f17636q, 524288)) {
            this.f17633N = aVar.f17633N;
        }
        if (!this.f17623D) {
            this.f17627H.clear();
            int i10 = this.f17636q;
            this.f17622C = false;
            this.f17636q = i10 & (-133121);
            this.f17634O = true;
        }
        this.f17636q |= aVar.f17636q;
        this.f17626G.d(aVar.f17626G);
        return Z();
    }

    public a c0(float f10) {
        if (this.f17631L) {
            return clone().c0(f10);
        }
        if (f10 < 0.0f || f10 > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f17637r = f10;
        this.f17636q |= 2;
        return Z();
    }

    public a d() {
        if (this.f17629J && !this.f17631L) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.f17631L = true;
        return R();
    }

    public a d0(boolean z10) {
        if (this.f17631L) {
            return clone().d0(true);
        }
        this.f17644y = !z10;
        this.f17636q |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
        return Z();
    }

    public a e() {
        return W(l.f9580d, new M3.j());
    }

    public a e0(D3.l lVar) {
        return f0(lVar, true);
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return H((a) obj);
        }
        return false;
    }

    @Override // 
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a clone() {
        try {
            a aVar = (a) super.clone();
            D3.h hVar = new D3.h();
            aVar.f17626G = hVar;
            hVar.d(this.f17626G);
            Z3.b bVar = new Z3.b();
            aVar.f17627H = bVar;
            bVar.putAll(this.f17627H);
            aVar.f17629J = false;
            aVar.f17631L = false;
            return aVar;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    a f0(D3.l lVar, boolean z10) {
        if (this.f17631L) {
            return clone().f0(lVar, z10);
        }
        r rVar = new r(lVar, z10);
        h0(Bitmap.class, lVar, z10);
        h0(Drawable.class, rVar, z10);
        h0(BitmapDrawable.class, rVar.c(), z10);
        h0(Q3.c.class, new Q3.f(lVar), z10);
        return Z();
    }

    public a g(Class cls) {
        if (this.f17631L) {
            return clone().g(cls);
        }
        this.f17628I = (Class) k.d(cls);
        this.f17636q |= 4096;
        return Z();
    }

    final a g0(l lVar, D3.l lVar2) {
        if (this.f17631L) {
            return clone().g0(lVar, lVar2);
        }
        i(lVar);
        return e0(lVar2);
    }

    public a h(j jVar) {
        if (this.f17631L) {
            return clone().h(jVar);
        }
        this.f17638s = (j) k.d(jVar);
        this.f17636q |= 4;
        return Z();
    }

    a h0(Class cls, D3.l lVar, boolean z10) {
        if (this.f17631L) {
            return clone().h0(cls, lVar, z10);
        }
        k.d(cls);
        k.d(lVar);
        this.f17627H.put(cls, lVar);
        int i10 = this.f17636q;
        this.f17623D = true;
        this.f17636q = 67584 | i10;
        this.f17634O = false;
        if (z10) {
            this.f17636q = i10 | 198656;
            this.f17622C = true;
        }
        return Z();
    }

    public int hashCode() {
        return Z3.l.p(this.f17630K, Z3.l.p(this.f17621B, Z3.l.p(this.f17628I, Z3.l.p(this.f17627H, Z3.l.p(this.f17626G, Z3.l.p(this.f17639t, Z3.l.p(this.f17638s, Z3.l.q(this.f17633N, Z3.l.q(this.f17632M, Z3.l.q(this.f17623D, Z3.l.q(this.f17622C, Z3.l.o(this.f17620A, Z3.l.o(this.f17645z, Z3.l.q(this.f17644y, Z3.l.p(this.f17624E, Z3.l.o(this.f17625F, Z3.l.p(this.f17642w, Z3.l.o(this.f17643x, Z3.l.p(this.f17640u, Z3.l.o(this.f17641v, Z3.l.m(this.f17637r)))))))))))))))))))));
    }

    public a i(l lVar) {
        return a0(l.f9584h, k.d(lVar));
    }

    public a i0(boolean z10) {
        if (this.f17631L) {
            return clone().i0(z10);
        }
        this.f17635P = z10;
        this.f17636q |= 1048576;
        return Z();
    }

    public a j(int i10) {
        return a0(C1042c.f9563b, Integer.valueOf(i10));
    }

    public a k(D3.b bVar) {
        k.d(bVar);
        return a0(p.f9589f, bVar).a0(i.f13672a, bVar);
    }

    public final j l() {
        return this.f17638s;
    }

    public final int m() {
        return this.f17641v;
    }

    public final Drawable n() {
        return this.f17640u;
    }

    public final Drawable o() {
        return this.f17624E;
    }

    public final int p() {
        return this.f17625F;
    }

    public final boolean q() {
        return this.f17633N;
    }

    public final D3.h r() {
        return this.f17626G;
    }

    public final int t() {
        return this.f17645z;
    }

    public final int u() {
        return this.f17620A;
    }

    public final Drawable v() {
        return this.f17642w;
    }

    public final int w() {
        return this.f17643x;
    }

    public final com.bumptech.glide.h x() {
        return this.f17639t;
    }

    public final Class y() {
        return this.f17628I;
    }

    private a Y() {
        return this;
    }
}
