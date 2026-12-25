package Db;

import Ab.A;
import Ab.C0631d;
import Ab.InterfaceC0647u;
import Ab.InterfaceC0648v;
import Ib.m0;
import Jb.D;
import Jb.v;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p070ec.InterfaceC2380w;
import p251rb.H;
import p251rb.k0;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p112hc.n f3748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0647u f3749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f3750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Jb.n f3751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Bb.o f3752e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InterfaceC2380w f3753f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Bb.j f3754g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Bb.i f3755h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p013ac.a f3756i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Gb.b f3757j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final n f3758k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final D f3759l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final k0 f3760m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final p363zb.c f3761n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final H f3762o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final p209ob.n f3763p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C0631d f3764q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final m0 f3765r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final InterfaceC0648v f3766s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final e f3767t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p140jc.p f3768u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Ab.D f3769v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final A f3770w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Zb.f f3771x;

    public d(p112hc.n nVar, InterfaceC0647u interfaceC0647u, v vVar, Jb.n nVar2, Bb.o oVar, InterfaceC2380w interfaceC2380w, Bb.j jVar, Bb.i iVar, p013ac.a aVar, Gb.b bVar, n nVar3, D d10, k0 k0Var, p363zb.c cVar, H h10, p209ob.n nVar4, C0631d c0631d, m0 m0Var, InterfaceC0648v interfaceC0648v, e eVar, p140jc.p pVar, Ab.D d11, A a10, Zb.f fVar) {
        p026bb.n.g(nVar, "storageManager");
        p026bb.n.g(interfaceC0647u, "finder");
        p026bb.n.g(vVar, "kotlinClassFinder");
        p026bb.n.g(nVar2, "deserializedDescriptorResolver");
        p026bb.n.g(oVar, "signaturePropagator");
        p026bb.n.g(interfaceC2380w, "errorReporter");
        p026bb.n.g(jVar, "javaResolverCache");
        p026bb.n.g(iVar, "javaPropertyInitializerEvaluator");
        p026bb.n.g(aVar, "samConversionResolver");
        p026bb.n.g(bVar, "sourceElementFactory");
        p026bb.n.g(nVar3, "moduleClassResolver");
        p026bb.n.g(d10, "packagePartProvider");
        p026bb.n.g(k0Var, "supertypeLoopChecker");
        p026bb.n.g(cVar, "lookupTracker");
        p026bb.n.g(h10, "module");
        p026bb.n.g(nVar4, "reflectionTypes");
        p026bb.n.g(c0631d, "annotationTypeQualifierResolver");
        p026bb.n.g(m0Var, "signatureEnhancement");
        p026bb.n.g(interfaceC0648v, "javaClassesTracker");
        p026bb.n.g(eVar, "settings");
        p026bb.n.g(pVar, "kotlinTypeChecker");
        p026bb.n.g(d11, "javaTypeEnhancementState");
        p026bb.n.g(a10, "javaModuleResolver");
        p026bb.n.g(fVar, "syntheticPartsProvider");
        this.f3748a = nVar;
        this.f3749b = interfaceC0647u;
        this.f3750c = vVar;
        this.f3751d = nVar2;
        this.f3752e = oVar;
        this.f3753f = interfaceC2380w;
        this.f3754g = jVar;
        this.f3755h = iVar;
        this.f3756i = aVar;
        this.f3757j = bVar;
        this.f3758k = nVar3;
        this.f3759l = d10;
        this.f3760m = k0Var;
        this.f3761n = cVar;
        this.f3762o = h10;
        this.f3763p = nVar4;
        this.f3764q = c0631d;
        this.f3765r = m0Var;
        this.f3766s = interfaceC0648v;
        this.f3767t = eVar;
        this.f3768u = pVar;
        this.f3769v = d11;
        this.f3770w = a10;
        this.f3771x = fVar;
    }

    public final C0631d a() {
        return this.f3764q;
    }

    public final Jb.n b() {
        return this.f3751d;
    }

    public final InterfaceC2380w c() {
        return this.f3753f;
    }

    public final InterfaceC0647u d() {
        return this.f3749b;
    }

    public final InterfaceC0648v e() {
        return this.f3766s;
    }

    public final A f() {
        return this.f3770w;
    }

    public final Bb.i g() {
        return this.f3755h;
    }

    public final Bb.j h() {
        return this.f3754g;
    }

    public final Ab.D i() {
        return this.f3769v;
    }

    public final v j() {
        return this.f3750c;
    }

    public final p140jc.p k() {
        return this.f3768u;
    }

    public final p363zb.c l() {
        return this.f3761n;
    }

    public final H m() {
        return this.f3762o;
    }

    public final n n() {
        return this.f3758k;
    }

    public final D o() {
        return this.f3759l;
    }

    public final p209ob.n p() {
        return this.f3763p;
    }

    public final e q() {
        return this.f3767t;
    }

    public final m0 r() {
        return this.f3765r;
    }

    public final Bb.o s() {
        return this.f3752e;
    }

    public final Gb.b t() {
        return this.f3757j;
    }

    public final p112hc.n u() {
        return this.f3748a;
    }

    public final k0 v() {
        return this.f3760m;
    }

    public final Zb.f w() {
        return this.f3771x;
    }

    public final d x(Bb.j jVar) {
        p026bb.n.g(jVar, "javaResolverCache");
        return new d(this.f3748a, this.f3749b, this.f3750c, this.f3751d, this.f3752e, this.f3753f, jVar, this.f3755h, this.f3756i, this.f3757j, this.f3758k, this.f3759l, this.f3760m, this.f3761n, this.f3762o, this.f3763p, this.f3764q, this.f3765r, this.f3766s, this.f3767t, this.f3768u, this.f3769v, this.f3770w, null, 8388608, null);
    }

    public /* synthetic */ d(p112hc.n nVar, InterfaceC0647u interfaceC0647u, v vVar, Jb.n nVar2, Bb.o oVar, InterfaceC2380w interfaceC2380w, Bb.j jVar, Bb.i iVar, p013ac.a aVar, Gb.b bVar, n nVar3, D d10, k0 k0Var, p363zb.c cVar, H h10, p209ob.n nVar4, C0631d c0631d, m0 m0Var, InterfaceC0648v interfaceC0648v, e eVar, p140jc.p pVar, Ab.D d11, A a10, Zb.f fVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(nVar, interfaceC0647u, vVar, nVar2, oVar, interfaceC2380w, jVar, iVar, aVar, bVar, nVar3, d10, k0Var, cVar, h10, nVar4, c0631d, m0Var, interfaceC0648v, eVar, pVar, d11, a10, (i10 & 8388608) != 0 ? Zb.f.f19693a.a() : fVar);
    }
}
