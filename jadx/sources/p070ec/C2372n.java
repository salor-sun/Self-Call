package p070ec;

import Na.AbstractC1199u;
import Nb.d;
import Nb.h;
import Nb.i;
import Qb.b;
import Sb.g;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p098gc.InterfaceC2455s;
import p112hc.n;
import p126ic.C2560x;
import p140jc.p;
import p251rb.H;
import p251rb.InterfaceC2931e;
import p251rb.M;
import p251rb.N;
import p251rb.O;
import p279tb.a;
import p363zb.c;

/* JADX INFO: renamed from: ec.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2372n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f34743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final H f34744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC2373o f34745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC2368j f34746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InterfaceC2363e f34747e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final O f34748f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final B f34749g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final InterfaceC2380w f34750h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c f34751i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final InterfaceC2381x f34752j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Iterable f34753k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final M f34754l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final InterfaceC2371m f34755m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final a f34756n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final p279tb.c f34757o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final g f34758p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p f34759q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p013ac.a f34760r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List f34761s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final InterfaceC2379v f34762t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final C2370l f34763u;

    public C2372n(n nVar, H h10, InterfaceC2373o interfaceC2373o, InterfaceC2368j interfaceC2368j, InterfaceC2363e interfaceC2363e, O o10, B b10, InterfaceC2380w interfaceC2380w, c cVar, InterfaceC2381x interfaceC2381x, Iterable iterable, M m10, InterfaceC2371m interfaceC2371m, a aVar, p279tb.c cVar2, g gVar, p pVar, p013ac.a aVar2, List list, InterfaceC2379v interfaceC2379v) {
        p026bb.n.g(nVar, "storageManager");
        p026bb.n.g(h10, "moduleDescriptor");
        p026bb.n.g(interfaceC2373o, "configuration");
        p026bb.n.g(interfaceC2368j, "classDataFinder");
        p026bb.n.g(interfaceC2363e, "annotationAndConstantLoader");
        p026bb.n.g(o10, "packageFragmentProvider");
        p026bb.n.g(b10, "localClassifierTypeSettings");
        p026bb.n.g(interfaceC2380w, "errorReporter");
        p026bb.n.g(cVar, "lookupTracker");
        p026bb.n.g(interfaceC2381x, "flexibleTypeDeserializer");
        p026bb.n.g(iterable, "fictitiousClassDescriptorFactories");
        p026bb.n.g(m10, "notFoundClasses");
        p026bb.n.g(interfaceC2371m, "contractDeserializer");
        p026bb.n.g(aVar, "additionalClassPartsProvider");
        p026bb.n.g(cVar2, "platformDependentDeclarationFilter");
        p026bb.n.g(gVar, "extensionRegistryLite");
        p026bb.n.g(pVar, "kotlinTypeChecker");
        p026bb.n.g(aVar2, "samConversionResolver");
        p026bb.n.g(list, "typeAttributeTranslators");
        p026bb.n.g(interfaceC2379v, "enumEntriesDeserializationSupport");
        this.f34743a = nVar;
        this.f34744b = h10;
        this.f34745c = interfaceC2373o;
        this.f34746d = interfaceC2368j;
        this.f34747e = interfaceC2363e;
        this.f34748f = o10;
        this.f34749g = b10;
        this.f34750h = interfaceC2380w;
        this.f34751i = cVar;
        this.f34752j = interfaceC2381x;
        this.f34753k = iterable;
        this.f34754l = m10;
        this.f34755m = interfaceC2371m;
        this.f34756n = aVar;
        this.f34757o = cVar2;
        this.f34758p = gVar;
        this.f34759q = pVar;
        this.f34760r = aVar2;
        this.f34761s = list;
        this.f34762t = interfaceC2379v;
        this.f34763u = new C2370l(this);
    }

    public final C2374p a(N n10, d dVar, h hVar, i iVar, Nb.a aVar, InterfaceC2455s interfaceC2455s) {
        p026bb.n.g(n10, "descriptor");
        p026bb.n.g(dVar, "nameResolver");
        p026bb.n.g(hVar, "typeTable");
        p026bb.n.g(iVar, "versionRequirementTable");
        p026bb.n.g(aVar, "metadataVersion");
        return new C2374p(this, dVar, n10, hVar, iVar, aVar, interfaceC2455s, null, AbstractC1199u.l());
    }

    public final InterfaceC2931e b(b bVar) {
        p026bb.n.g(bVar, "classId");
        return C2370l.f(this.f34763u, bVar, null, 2, null);
    }

    public final a c() {
        return this.f34756n;
    }

    public final InterfaceC2363e d() {
        return this.f34747e;
    }

    public final InterfaceC2368j e() {
        return this.f34746d;
    }

    public final C2370l f() {
        return this.f34763u;
    }

    public final InterfaceC2373o g() {
        return this.f34745c;
    }

    public final InterfaceC2371m h() {
        return this.f34755m;
    }

    public final InterfaceC2379v i() {
        return this.f34762t;
    }

    public final InterfaceC2380w j() {
        return this.f34750h;
    }

    public final g k() {
        return this.f34758p;
    }

    public final Iterable l() {
        return this.f34753k;
    }

    public final InterfaceC2381x m() {
        return this.f34752j;
    }

    public final p n() {
        return this.f34759q;
    }

    public final B o() {
        return this.f34749g;
    }

    public final c p() {
        return this.f34751i;
    }

    public final H q() {
        return this.f34744b;
    }

    public final M r() {
        return this.f34754l;
    }

    public final O s() {
        return this.f34748f;
    }

    public final p279tb.c t() {
        return this.f34757o;
    }

    public final n u() {
        return this.f34743a;
    }

    public final List v() {
        return this.f34761s;
    }

    public /* synthetic */ C2372n(n nVar, H h10, InterfaceC2373o interfaceC2373o, InterfaceC2368j interfaceC2368j, InterfaceC2363e interfaceC2363e, O o10, B b10, InterfaceC2380w interfaceC2380w, c cVar, InterfaceC2381x interfaceC2381x, Iterable iterable, M m10, InterfaceC2371m interfaceC2371m, a aVar, p279tb.c cVar2, g gVar, p pVar, p013ac.a aVar2, List list, InterfaceC2379v interfaceC2379v, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(nVar, h10, interfaceC2373o, interfaceC2368j, interfaceC2363e, o10, b10, interfaceC2380w, cVar, interfaceC2381x, iterable, m10, interfaceC2371m, (i10 & 8192) != 0 ? a.C0586a.f43293a : aVar, (i10 & 16384) != 0 ? tb.c.a.f43294a : cVar2, gVar, (65536 & i10) != 0 ? p.f38427b.a() : pVar, aVar2, (262144 & i10) != 0 ? AbstractC1199u.e(C2560x.f37939a) : list, (i10 & 524288) != 0 ? InterfaceC2379v.a.f34784a : interfaceC2379v);
    }
}
