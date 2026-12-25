package p133j5;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import com.facebook.imagepipeline.producers.A;
import com.facebook.imagepipeline.producers.C2016a;
import com.facebook.imagepipeline.producers.C2022g;
import com.facebook.imagepipeline.producers.C2023h;
import com.facebook.imagepipeline.producers.C2024i;
import com.facebook.imagepipeline.producers.C2025j;
import com.facebook.imagepipeline.producers.C2026k;
import com.facebook.imagepipeline.producers.C2027l;
import com.facebook.imagepipeline.producers.C2030o;
import com.facebook.imagepipeline.producers.C2031p;
import com.facebook.imagepipeline.producers.C2033s;
import com.facebook.imagepipeline.producers.C2036v;
import com.facebook.imagepipeline.producers.C2037w;
import com.facebook.imagepipeline.producers.C2039y;
import com.facebook.imagepipeline.producers.C2040z;
import com.facebook.imagepipeline.producers.H;
import com.facebook.imagepipeline.producers.I;
import com.facebook.imagepipeline.producers.J;
import com.facebook.imagepipeline.producers.LocalExifThumbnailProducer;
import com.facebook.imagepipeline.producers.M;
import com.facebook.imagepipeline.producers.N;
import com.facebook.imagepipeline.producers.S;
import com.facebook.imagepipeline.producers.T;
import com.facebook.imagepipeline.producers.W;
import com.facebook.imagepipeline.producers.X;
import com.facebook.imagepipeline.producers.Y;
import com.facebook.imagepipeline.producers.a0;
import com.facebook.imagepipeline.producers.b0;
import com.facebook.imagepipeline.producers.d0;
import com.facebook.imagepipeline.producers.i0;
import com.facebook.imagepipeline.producers.k0;
import com.facebook.imagepipeline.producers.n0;
import com.facebook.imagepipeline.producers.o0;
import com.facebook.imagepipeline.producers.p0;
import com.facebook.imagepipeline.producers.r0;
import com.facebook.imagepipeline.producers.t0;
import com.facebook.imagepipeline.producers.u0;
import p091g5.d;
import p105h5.C2479d;
import p105h5.k;
import p105h5.x;
import p132j4.n;
import p132j4.o;
import p174m4.a;
import p174m4.i;
import p175m5.c;
import p175m5.e;

/* JADX INFO: loaded from: classes.dex */
public class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ContentResolver f38043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Resources f38044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected AssetManager f38045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final a f38046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final c f38047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final e f38048f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final EnumC2576n f38049g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final boolean f38050h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final boolean f38051i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final InterfaceC2578p f38052j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final i f38053k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final n f38054l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final x f38055m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected final x f38056n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected final k f38057o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final C2479d f38058p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final C2479d f38059q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected final d f38060r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected final int f38061s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected final int f38062t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected boolean f38063u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected final C2563a f38064v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected final int f38065w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected final boolean f38066x;

    public C(Context context, a aVar, c cVar, e eVar, EnumC2576n enumC2576n, boolean z10, boolean z11, InterfaceC2578p interfaceC2578p, i iVar, x xVar, x xVar2, n nVar, k kVar, d dVar, int i10, int i11, boolean z12, int i12, C2563a c2563a, boolean z13, int i13) {
        this.f38043a = context.getApplicationContext().getContentResolver();
        this.f38044b = context.getApplicationContext().getResources();
        this.f38045c = context.getApplicationContext().getAssets();
        this.f38046d = aVar;
        this.f38047e = cVar;
        this.f38048f = eVar;
        this.f38049g = enumC2576n;
        this.f38050h = z10;
        this.f38051i = z11;
        this.f38052j = interfaceC2578p;
        this.f38053k = iVar;
        this.f38056n = xVar;
        this.f38055m = xVar2;
        this.f38054l = nVar;
        this.f38057o = kVar;
        this.f38060r = dVar;
        this.f38058p = new C2479d(i13);
        this.f38059q = new C2479d(i13);
        this.f38061s = i10;
        this.f38062t = i11;
        this.f38063u = z12;
        this.f38065w = i12;
        this.f38064v = c2563a;
        this.f38066x = z13;
    }

    public static C2016a a(d0 d0Var) {
        return new C2016a(d0Var);
    }

    public static C2027l h(d0 d0Var, d0 d0Var2) {
        return new C2027l(d0Var, d0Var2);
    }

    public a0 A(d0 d0Var) {
        return new a0(this.f38056n, this.f38057o, d0Var);
    }

    public b0 B(d0 d0Var) {
        return new b0(d0Var, this.f38060r, this.f38052j.e());
    }

    public i0 C() {
        return new i0(this.f38052j.f(), this.f38053k, this.f38043a);
    }

    public k0 D(d0 d0Var, boolean z10, p315w5.d dVar) {
        return new k0(this.f38052j.e(), this.f38053k, d0Var, z10, dVar);
    }

    public n0 E(d0 d0Var) {
        return new n0(d0Var);
    }

    public r0 F(d0 d0Var) {
        return new r0(5, this.f38052j.a(), d0Var);
    }

    public t0 G(u0[] u0VarArr) {
        return new t0(u0VarArr);
    }

    public d0 b(d0 d0Var, p0 p0Var) {
        return new o0(d0Var, p0Var);
    }

    public C2022g c(d0 d0Var) {
        return new C2022g(this.f38056n, this.f38057o, d0Var);
    }

    public C2023h d(d0 d0Var) {
        return new C2023h(this.f38057o, d0Var);
    }

    public C2024i e(d0 d0Var) {
        return new C2024i(this.f38056n, this.f38057o, d0Var);
    }

    public C2025j f(d0 d0Var) {
        return new C2025j(d0Var, this.f38061s, this.f38062t, this.f38063u);
    }

    public C2026k g(d0 d0Var) {
        return new C2026k(this.f38055m, this.f38054l, this.f38057o, this.f38058p, this.f38059q, d0Var);
    }

    public C2030o i() {
        return new C2030o(this.f38053k);
    }

    public C2031p j(d0 d0Var) {
        return new C2031p(this.f38046d, this.f38052j.d(), this.f38047e, this.f38048f, this.f38049g, this.f38050h, this.f38051i, d0Var, this.f38065w, this.f38064v, null, o.f38034b);
    }

    public C2033s k(d0 d0Var) {
        return new C2033s(d0Var, this.f38052j.c());
    }

    public C2036v l(d0 d0Var) {
        return new C2036v(this.f38054l, this.f38057o, d0Var);
    }

    public C2037w m(d0 d0Var) {
        return new C2037w(this.f38054l, this.f38057o, d0Var);
    }

    public C2039y n(d0 d0Var) {
        return new C2039y(this.f38057o, this.f38066x, d0Var);
    }

    public d0 o(d0 d0Var) {
        return new C2040z(this.f38055m, this.f38057o, d0Var);
    }

    public A p(d0 d0Var) {
        return new A(this.f38054l, this.f38057o, this.f38058p, this.f38059q, d0Var);
    }

    public H q() {
        return new H(this.f38052j.f(), this.f38053k, this.f38045c);
    }

    public I r() {
        return new I(this.f38052j.f(), this.f38053k, this.f38043a);
    }

    public J s() {
        return new J(this.f38052j.f(), this.f38053k, this.f38043a);
    }

    public LocalExifThumbnailProducer t() {
        return new LocalExifThumbnailProducer(this.f38052j.g(), this.f38053k, this.f38043a);
    }

    public M u() {
        return new M(this.f38052j.f(), this.f38053k);
    }

    public N v() {
        return new N(this.f38052j.f(), this.f38053k, this.f38044b);
    }

    public S w() {
        return new S(this.f38052j.e(), this.f38043a);
    }

    public T x() {
        return new T(this.f38052j.f(), this.f38043a);
    }

    public d0 y(X x10) {
        return new W(this.f38053k, this.f38046d, x10);
    }

    public Y z(d0 d0Var) {
        return new Y(this.f38054l, this.f38057o, this.f38053k, this.f38046d, d0Var);
    }
}
