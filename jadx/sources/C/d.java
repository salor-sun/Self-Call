package C;

import B0.AbstractC0689h;
import I0.s;
import K0.t;
import Na.AbstractC1199u;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p338y0.AbstractC3246z;
import p338y0.R0;
import p338y0.S0;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f2247h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f2248i = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static d f2249j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f2250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final R0 f2251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final K0.d f2252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AbstractC0689h.b f2253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final R0 f2254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f2255f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f2256g = Float.NaN;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final d a(d dVar, t tVar, R0 r10, K0.d dVar2, AbstractC0689h.b bVar) {
            if (dVar != null && tVar == dVar.g() && n.c(S0.c(r10, tVar), dVar.f()) && dVar2.getDensity() == dVar.d().getDensity() && bVar == dVar.e()) {
                return dVar;
            }
            d dVar3 = d.f2249j;
            if (dVar3 != null && tVar == dVar3.g() && n.c(S0.c(r10, tVar), dVar3.f()) && dVar2.getDensity() == dVar3.d().getDensity() && bVar == dVar3.e()) {
                return dVar3;
            }
            d dVar4 = new d(tVar, S0.c(r10, tVar), K0.f.a(dVar2.getDensity(), dVar2.P0()), bVar);
            d.f2249j = dVar4;
            return dVar4;
        }

        private a() {
        }
    }

    public d(t tVar, R0 r10, K0.d dVar, AbstractC0689h.b bVar) {
        this.f2250a = tVar;
        this.f2251b = r10;
        this.f2252c = dVar;
        this.f2253d = bVar;
        this.f2254e = S0.c(r10, tVar);
    }

    public final long c(long j10, int i10) {
        float f10 = this.f2256g;
        float f11 = this.f2255f;
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            String str = e.f2257a;
            R0 r10 = this.f2254e;
            long jB = K0.c.b(0, 0, 0, 0, 15, null);
            K0.d dVar = this.f2252c;
            AbstractC0689h.b bVar = this.f2253d;
            s.a aVar = s.f7354a;
            float height = AbstractC3246z.a(str, r10, jB, dVar, bVar, (96 & 32) != 0 ? AbstractC1199u.l() : null, (96 & 64) != 0 ? AbstractC1199u.l() : null, (96 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? Integer.MAX_VALUE : 1, (96 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? s.f7354a.a() : aVar.a()).getHeight();
            float height2 = AbstractC3246z.a(e.f2258b, this.f2254e, K0.c.b(0, 0, 0, 0, 15, null), this.f2252c, this.f2253d, (96 & 32) != 0 ? AbstractC1199u.l() : null, (96 & 64) != 0 ? AbstractC1199u.l() : null, (96 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? Integer.MAX_VALUE : 2, (96 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? s.f7354a.a() : aVar.a()).getHeight() - height;
            this.f2256g = height;
            this.f2255f = height2;
            f11 = height2;
            f10 = height;
        }
        return K0.c.a(K0.b.n(j10), K0.b.l(j10), i10 != 1 ? p111hb.g.i(p111hb.g.e(Math.round(f10 + (f11 * (i10 - 1))), 0), K0.b.k(j10)) : K0.b.m(j10), K0.b.k(j10));
    }

    public final K0.d d() {
        return this.f2252c;
    }

    public final AbstractC0689h.b e() {
        return this.f2253d;
    }

    public final R0 f() {
        return this.f2251b;
    }

    public final t g() {
        return this.f2250a;
    }
}
