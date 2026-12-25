package p034c5;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.List;
import p020b5.c;
import p091g5.d;
import p174m4.h;
import p203o5.f;
import p203o5.k;
import p203o5.o;

/* JADX INFO: loaded from: classes.dex */
public class e implements d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static c f27819e = g("com.facebook.animated.gif.GifImage");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static c f27820f = g("com.facebook.animated.webp.WebPImage");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p049d5.b f27821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f27822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f27823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f27824d;

    public e(p049d5.b bVar, d dVar, boolean z10) {
        this(bVar, dVar, z10, true);
    }

    private p188n4.a c(int i10, int i11, Bitmap.Config config) {
        p188n4.a aVarD = this.f27822b.d(i10, i11, config);
        ((Bitmap) aVarD.M()).eraseColor(0);
        ((Bitmap) aVarD.M()).setHasAlpha(true);
        return aVarD;
    }

    private p188n4.a d(c cVar, Bitmap.Config config, int i10) {
        p188n4.a aVarC = c(cVar.getWidth(), cVar.getHeight(), config);
        new p049d5.d(this.f27821a.a(p020b5.e.b(cVar), null), this.f27823c, new a()).h(i10, (Bitmap) aVarC.M());
        return aVarC;
    }

    private List e(c cVar, Bitmap.Config config) {
        p020b5.a aVarA = this.f27821a.a(p020b5.e.b(cVar), null);
        ArrayList arrayList = new ArrayList(aVarA.a());
        p049d5.d dVar = new p049d5.d(aVarA, this.f27823c, new b(arrayList));
        for (int i10 = 0; i10 < aVarA.a(); i10++) {
            p188n4.a aVarC = c(aVarA.getWidth(), aVarA.getHeight(), config);
            dVar.h(i10, (Bitmap) aVarC.M());
            arrayList.add(aVarC);
        }
        return arrayList;
    }

    private p203o5.e f(String str, p119i5.d dVar, c cVar, Bitmap.Config config) throws Throwable {
        List listE;
        p188n4.a aVarD;
        p188n4.a aVar = null;
        try {
            int iA = dVar.f37639d ? cVar.a() - 1 : 0;
            if (dVar.f37642g) {
                f fVarR = f.r(d(cVar, config, iA), o.f40417d, 0);
                p188n4.a.E(null);
                p188n4.a.B(null);
                return fVarR;
            }
            if (dVar.f37641f) {
                listE = e(cVar, config);
                try {
                    aVarD = p188n4.a.u((p188n4.a) listE.get(iA));
                } catch (Throwable th) {
                    th = th;
                    p188n4.a.E(aVar);
                    p188n4.a.B(listE);
                    throw th;
                }
            } else {
                listE = null;
                aVarD = null;
            }
            try {
                if (dVar.f37638c && aVarD == null) {
                    aVarD = d(cVar, config, iA);
                }
                p203o5.c cVar2 = new p203o5.c(p020b5.e.f(cVar).k(aVarD).j(iA).i(listE).h(null).l(str).a(), this.f27824d);
                p188n4.a.E(aVarD);
                p188n4.a.B(listE);
                return cVar2;
            } catch (Throwable th2) {
                th = th2;
                aVar = aVarD;
                p188n4.a.E(aVar);
                p188n4.a.B(listE);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            listE = null;
        }
    }

    private static c g(String str) {
        try {
            return (c) Class.forName(str).newInstance();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // p034c5.d
    public p203o5.e a(k kVar, p119i5.d dVar, Bitmap.Config config) {
        if (f27819e == null) {
            throw new UnsupportedOperationException("To encode animated gif please add the dependency to the animated-gif module");
        }
        p188n4.a aVarM = kVar.m();
        p132j4.k.g(aVarM);
        try {
            h hVar = (h) aVarM.M();
            return f(kVar.P(), dVar, hVar.i() != null ? f27819e.d(hVar.i(), dVar) : f27819e.e(hVar.n(), hVar.size(), dVar), config);
        } finally {
            p188n4.a.E(aVarM);
        }
    }

    @Override // p034c5.d
    public p203o5.e b(k kVar, p119i5.d dVar, Bitmap.Config config) {
        if (f27820f == null) {
            throw new UnsupportedOperationException("To encode animated webp please add the dependency to the animated-webp module");
        }
        p188n4.a aVarM = kVar.m();
        p132j4.k.g(aVarM);
        try {
            h hVar = (h) aVarM.M();
            return f(kVar.P(), dVar, hVar.i() != null ? f27820f.d(hVar.i(), dVar) : f27820f.e(hVar.n(), hVar.size(), dVar), config);
        } finally {
            p188n4.a.E(aVarM);
        }
    }

    public e(p049d5.b bVar, d dVar, boolean z10, boolean z11) {
        this.f27821a = bVar;
        this.f27822b = dVar;
        this.f27823c = z10;
        this.f27824d = z11;
    }

    class a implements d5.d.b {
        a() {
        }

        @Override // d5.d.b
        public p188n4.a b(int i10) {
            return null;
        }

        @Override // d5.d.b
        public void a(int i10, Bitmap bitmap) {
        }
    }

    class b implements d5.d.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f27826a;

        b(List list) {
            this.f27826a = list;
        }

        @Override // d5.d.b
        public p188n4.a b(int i10) {
            return p188n4.a.u((p188n4.a) this.f27826a.get(i10));
        }

        @Override // d5.d.b
        public void a(int i10, Bitmap bitmap) {
        }
    }
}
