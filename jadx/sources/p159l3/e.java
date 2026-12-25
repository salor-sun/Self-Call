package p159l3;

import Na.O;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p061e3.C2354a;
import p061e3.j;
import p061e3.r;
import p075f3.EnumC2403j;
import p229q3.f;
import p229q3.o;
import p229q3.q;
import p243r3.c;
import p243r3.g;
import p313w3.E;
import p313w3.s;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f38731c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f38732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f38733b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f38734a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f38735b;

        static {
            int[] iArr = new int[p243r3.e.values().length];
            try {
                iArr[p243r3.e.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p243r3.e.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f38734a = iArr;
            int[] iArr2 = new int[c.values().length];
            try {
                iArr2[c.EXACT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[c.INEXACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f38735b = iArr2;
        }
    }

    public e(r rVar, q qVar, s sVar) {
        this.f38732a = rVar;
        this.f38733b = qVar;
    }

    private final String b(d.c cVar) {
        Object obj = cVar.a().get("coil#disk_cache_key");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    private final boolean d(f fVar, d.b bVar, d.c cVar, p243r3.f fVar2, p243r3.e eVar) {
        int iAbs;
        String str = (String) bVar.a().get("coil#size");
        if (str != null) {
            return n.c(str, fVar2.toString());
        }
        if (!e(cVar) && (g.b(fVar2) || fVar.v() == c.INEXACT)) {
            return true;
        }
        int width = cVar.b().getWidth();
        int height = cVar.b().getHeight();
        p243r3.f fVarB = cVar.b() instanceof C2354a ? p229q3.g.b(fVar) : p243r3.f.f42314d;
        p243r3.a aVarB = fVar2.b();
        int iF = aVarB instanceof p243r3.a.C0562a ? ((p243r3.a.C0562a) aVarB).f() : Integer.MAX_VALUE;
        p243r3.a aVarB2 = fVarB.b();
        int iMin = Math.min(iF, aVarB2 instanceof p243r3.a.C0562a ? ((p243r3.a.C0562a) aVarB2).f() : Integer.MAX_VALUE);
        p243r3.a aVarA = fVar2.a();
        int iF2 = aVarA instanceof p243r3.a.C0562a ? ((p243r3.a.C0562a) aVarA).f() : Integer.MAX_VALUE;
        p243r3.a aVarA2 = fVarB.a();
        int iMin2 = Math.min(iF2, aVarA2 instanceof p243r3.a.C0562a ? ((p243r3.a.C0562a) aVarA2).f() : Integer.MAX_VALUE);
        double d10 = ((double) iMin) / ((double) width);
        double d11 = ((double) iMin2) / ((double) height);
        int i10 = b.f38734a[((iMin == Integer.MAX_VALUE || iMin2 == Integer.MAX_VALUE) ? p243r3.e.FIT : eVar).ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                throw new Ma.n();
            }
            if (d10 < d11) {
                iAbs = Math.abs(iMin - width);
            } else {
                iAbs = Math.abs(iMin2 - height);
                d10 = d11;
            }
        } else if (d10 > d11) {
            iAbs = Math.abs(iMin - width);
        } else {
            iAbs = Math.abs(iMin2 - height);
            d10 = d11;
        }
        if (iAbs <= 1) {
            return true;
        }
        int i11 = b.f38735b[fVar.v().ordinal()];
        if (i11 == 1) {
            return d10 == 1.0d;
        }
        if (i11 == 2) {
            return d10 <= 1.0d;
        }
        throw new Ma.n();
    }

    private final boolean e(d.c cVar) {
        Object obj = cVar.a().get("coil#is_sampled");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final d.c a(f fVar, d.b bVar, p243r3.f fVar2, p243r3.e eVar) {
        if (!fVar.s().f()) {
            return null;
        }
        d dVarD = this.f38732a.d();
        d.c cVarB = dVarD != null ? dVarD.b(bVar) : null;
        if (cVarB == null || !c(fVar, bVar, cVarB, fVar2, eVar)) {
            return null;
        }
        return cVarB;
    }

    public final boolean c(f fVar, d.b bVar, d.c cVar, p243r3.f fVar2, p243r3.e eVar) {
        if (this.f38733b.a(fVar, cVar)) {
            return d(fVar, bVar, cVar, fVar2, eVar);
        }
        return false;
    }

    public final d.b f(f fVar, Object obj, o oVar, j jVar) {
        if (fVar.q() != null) {
            return new d.b(fVar.q(), fVar.r());
        }
        jVar.j(fVar, obj);
        String strJ = this.f38732a.c().j(obj, oVar);
        jVar.i(fVar, strJ);
        if (strJ == null) {
            return null;
        }
        Map mapW = O.w(fVar.r());
        if (f.a(fVar)) {
            mapW.put("coil#size", oVar.k().toString());
        }
        return new d.b(strJ, mapW);
    }

    public final p229q3.s g(i3.c.a aVar, f fVar, d.b bVar, d.c cVar) {
        return new p229q3.s(cVar.b(), fVar, EnumC2403j.MEMORY_CACHE, bVar, b(cVar), e(cVar), E.n(aVar));
    }

    public final boolean h(d.b bVar, f fVar, i3.a.b bVar2) {
        d dVarD;
        if (bVar == null || !fVar.s().g() || !bVar2.e().b() || (dVarD = this.f38732a.d()) == null) {
            return false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("coil#is_sampled", Boolean.valueOf(bVar2.f()));
        String strD = bVar2.d();
        if (strD != null) {
            linkedHashMap.put("coil#disk_cache_key", strD);
        }
        dVarD.e(bVar, new d.c(bVar2.e(), linkedHashMap));
        return true;
    }
}
