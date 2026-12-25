package Fb;

import Na.X;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p126ic.AbstractC2530d0;
import p126ic.G;
import p126ic.I0;
import p251rb.m0;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends G {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final I0 f5554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f5555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f5556f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f5557g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Set f5558h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AbstractC2530d0 f5559i;

    public /* synthetic */ a(I0 i10, c cVar, boolean z10, boolean z11, Set set, AbstractC2530d0 abstractC2530d0, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? c.INFLEXIBLE : cVar, (i11 & 4) != 0 ? false : z10, (i11 & 8) != 0 ? false : z11, (i11 & 16) != 0 ? null : set, (i11 & 32) != 0 ? null : abstractC2530d0);
    }

    public static /* synthetic */ a f(a aVar, I0 i10, c cVar, boolean z10, boolean z11, Set set, AbstractC2530d0 abstractC2530d0, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = aVar.f5554d;
        }
        if ((i11 & 2) != 0) {
            cVar = aVar.f5555e;
        }
        if ((i11 & 4) != 0) {
            z10 = aVar.f5556f;
        }
        if ((i11 & 8) != 0) {
            z11 = aVar.f5557g;
        }
        if ((i11 & 16) != 0) {
            set = aVar.f5558h;
        }
        if ((i11 & 32) != 0) {
            abstractC2530d0 = aVar.f5559i;
        }
        Set set2 = set;
        AbstractC2530d0 abstractC2530d1 = abstractC2530d0;
        return aVar.e(i10, cVar, z10, z11, set2, abstractC2530d1);
    }

    @Override // p126ic.G
    public AbstractC2530d0 a() {
        return this.f5559i;
    }

    @Override // p126ic.G
    public I0 b() {
        return this.f5554d;
    }

    @Override // p126ic.G
    public Set c() {
        return this.f5558h;
    }

    public final a e(I0 i10, c cVar, boolean z10, boolean z11, Set set, AbstractC2530d0 abstractC2530d0) {
        n.g(i10, "howThisTypeIsUsed");
        n.g(cVar, "flexibility");
        return new a(i10, cVar, z10, z11, set, abstractC2530d0);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return n.c(aVar.a(), a()) && aVar.b() == b() && aVar.f5555e == this.f5555e && aVar.f5556f == this.f5556f && aVar.f5557g == this.f5557g;
    }

    public final c g() {
        return this.f5555e;
    }

    public final boolean h() {
        return this.f5557g;
    }

    @Override // p126ic.G
    public int hashCode() {
        AbstractC2530d0 abstractC2530d0A = a();
        int iHashCode = abstractC2530d0A != null ? abstractC2530d0A.hashCode() : 0;
        int iHashCode2 = iHashCode + (iHashCode * 31) + b().hashCode();
        int iHashCode3 = iHashCode2 + (iHashCode2 * 31) + this.f5555e.hashCode();
        int i10 = iHashCode3 + (iHashCode3 * 31) + (this.f5556f ? 1 : 0);
        return i10 + (i10 * 31) + (this.f5557g ? 1 : 0);
    }

    public final boolean i() {
        return this.f5556f;
    }

    public final a j(boolean z10) {
        return f(this, null, null, z10, false, null, null, 59, null);
    }

    public a k(AbstractC2530d0 abstractC2530d0) {
        return f(this, null, null, false, false, null, abstractC2530d0, 31, null);
    }

    public final a l(c cVar) {
        n.g(cVar, "flexibility");
        return f(this, null, cVar, false, false, null, null, 61, null);
    }

    @Override // p126ic.G
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public a d(m0 m0Var) {
        n.g(m0Var, "typeParameter");
        return f(this, null, null, false, false, c() != null ? X.k(c(), m0Var) : X.c(m0Var), null, 47, null);
    }

    public String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.f5554d + ", flexibility=" + this.f5555e + ", isRaw=" + this.f5556f + ", isForAnnotationParameter=" + this.f5557g + ", visitedTypeParameters=" + this.f5558h + ", defaultType=" + this.f5559i + ')';
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(I0 i10, c cVar, boolean z10, boolean z11, Set set, AbstractC2530d0 abstractC2530d0) {
        super(i10, set, abstractC2530d0);
        n.g(i10, "howThisTypeIsUsed");
        n.g(cVar, "flexibility");
        this.f5554d = i10;
        this.f5555e = cVar;
        this.f5556f = z10;
        this.f5557g = z11;
        this.f5558h = set;
        this.f5559i = abstractC2530d0;
    }
}
