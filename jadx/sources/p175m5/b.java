package p175m5;

import android.graphics.ColorSpace;
import java.io.InputStream;
import java.util.Map;
import p006a5.c;
import p132j4.n;
import p203o5.e;
import p203o5.f;
import p203o5.k;
import p203o5.o;
import p203o5.p;
import p259s5.d;

/* JADX INFO: loaded from: classes.dex */
public class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f39324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f39325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f39326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f39327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n f39328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f39329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f39330g;

    class a implements c {
        a() {
        }

        @Override // p175m5.c
        public e a(k kVar, int i10, p pVar, p119i5.d dVar) {
            ColorSpace colorSpaceS;
            c cVarZ = kVar.z();
            if (((Boolean) b.this.f39328e.get()).booleanValue()) {
                colorSpaceS = dVar.f37646k;
                if (colorSpaceS == null) {
                    colorSpaceS = kVar.s();
                }
            } else {
                colorSpaceS = dVar.f37646k;
            }
            ColorSpace colorSpace = colorSpaceS;
            if (cVarZ == p006a5.b.f19923b) {
                return b.this.f(kVar, i10, pVar, dVar, colorSpace);
            }
            if (cVarZ == p006a5.b.f19925d) {
                return b.this.e(kVar, i10, pVar, dVar);
            }
            if (cVarZ == p006a5.b.f19932k) {
                return b.this.d(kVar, i10, pVar, dVar);
            }
            if (cVarZ == p006a5.b.f19935n) {
                return b.this.h(kVar, i10, pVar, dVar);
            }
            if (cVarZ != c.f19939d) {
                return b.this.g(kVar, dVar);
            }
            throw new p175m5.a("unknown image format", kVar);
        }
    }

    public b(c cVar, c cVar2, c cVar3, d dVar) {
        this(cVar, cVar2, cVar3, dVar, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e h(k kVar, int i10, p pVar, p119i5.d dVar) {
        c cVar = this.f39326c;
        if (cVar != null) {
            return cVar.a(kVar, i10, pVar, dVar);
        }
        return null;
    }

    @Override // p175m5.c
    public e a(k kVar, int i10, p pVar, p119i5.d dVar) {
        InputStream inputStreamB;
        c cVar;
        c cVar2 = dVar.f37645j;
        if (cVar2 != null) {
            return cVar2.a(kVar, i10, pVar, dVar);
        }
        c cVarZ = kVar.z();
        if ((cVarZ == null || cVarZ == c.f19939d) && (inputStreamB = kVar.B()) != null) {
            cVarZ = p006a5.e.d(inputStreamB);
            kVar.G0(cVarZ);
        }
        Map map = this.f39330g;
        return (map == null || (cVar = (c) map.get(cVarZ)) == null) ? this.f39329f.a(kVar, i10, pVar, dVar) : cVar.a(kVar, i10, pVar, dVar);
    }

    public e d(k kVar, int i10, p pVar, p119i5.d dVar) {
        c cVar;
        return (dVar.f37642g || (cVar = this.f39325b) == null) ? g(kVar, dVar) : cVar.a(kVar, i10, pVar, dVar);
    }

    public e e(k kVar, int i10, p pVar, p119i5.d dVar) {
        c cVar;
        if (kVar.getWidth() == -1 || kVar.getHeight() == -1) {
            throw new p175m5.a("image width or height is incorrect", kVar);
        }
        return (dVar.f37642g || (cVar = this.f39324a) == null) ? g(kVar, dVar) : cVar.a(kVar, i10, pVar, dVar);
    }

    public f f(k kVar, int i10, p pVar, p119i5.d dVar, ColorSpace colorSpace) {
        p188n4.a aVarA = this.f39327d.a(kVar, dVar.f37643h, null, i10, colorSpace);
        try {
            p329x5.b.a(null, aVarA);
            p132j4.k.g(aVarA);
            f fVarL0 = f.L0(aVarA, pVar, kVar.u0(), kVar.i0());
            fVarL0.o("is_rounded", false);
            return fVarL0;
        } finally {
            p188n4.a.E(aVarA);
        }
    }

    public f g(k kVar, p119i5.d dVar) {
        p188n4.a aVarB = this.f39327d.b(kVar, dVar.f37643h, null, dVar.f37646k);
        try {
            p329x5.b.a(null, aVarB);
            p132j4.k.g(aVarB);
            f fVarL0 = f.L0(aVarB, o.f40417d, kVar.u0(), kVar.i0());
            fVarL0.o("is_rounded", false);
            return fVarL0;
        } finally {
            p188n4.a.E(aVarB);
        }
    }

    public b(c cVar, c cVar2, c cVar3, d dVar, Map map) {
        this(cVar, cVar2, cVar3, dVar, map, p132j4.o.f38034b);
    }

    public b(c cVar, c cVar2, c cVar3, d dVar, Map map, n nVar) {
        this.f39329f = new a();
        this.f39324a = cVar;
        this.f39325b = cVar2;
        this.f39326c = cVar3;
        this.f39327d = dVar;
        this.f39330g = map;
        this.f39328e = nVar;
    }
}
