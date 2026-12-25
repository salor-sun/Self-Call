package p342y4;

import C4.b;
import V4.g;
import android.content.Context;
import java.util.Set;
import p048d4.d;
import p105h5.k;
import p133j5.C2581t;
import p231q5.e;
import p272t4.c;

/* JADX INFO: loaded from: classes.dex */
public class f extends b {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final C2581t f45710t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final h f45711u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private p132j4.f f45712v;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45713a;

        static {
            int[] iArr = new int[b.c.values().length];
            f45713a = iArr;
            try {
                iArr[b.c.FULL_FETCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45713a[b.c.DISK_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45713a[b.c.BITMAP_MEMORY_CACHE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public f(Context context, h hVar, C2581t c2581t, Set set, Set set2) {
        super(context, set, set2);
        this.f45710t = c2581t;
        this.f45711u = hVar;
    }

    public static u5.b.c F(b.c cVar) {
        int i10 = a.f45713a[cVar.ordinal()];
        if (i10 == 1) {
            return u5.b.c.FULL_FETCH;
        }
        if (i10 == 2) {
            return u5.b.c.DISK_CACHE;
        }
        if (i10 == 3) {
            return u5.b.c.BITMAP_MEMORY_CACHE;
        }
        throw new RuntimeException("Cache level" + cVar + "is not supported. ");
    }

    private d G() {
        p287u5.b bVar = (p287u5.b) l();
        k kVarP = this.f45710t.p();
        if (kVarP == null || bVar == null) {
            return null;
        }
        return bVar.l() != null ? kVarP.c(bVar, d()) : kVarP.b(bVar, d());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // C4.b
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public c g(I4.a aVar, String str, p287u5.b bVar, Object obj, b.c cVar) {
        return this.f45710t.l(bVar, obj, F(cVar), I(aVar), str);
    }

    protected e I(I4.a aVar) {
        if (aVar instanceof e) {
            return ((e) aVar).q0();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // C4.b
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public e v() {
        if (p301v5.b.d()) {
            p301v5.b.a("PipelineDraweeControllerBuilder#obtainController");
        }
        try {
            I4.a aVarN = n();
            String strC = b.c();
            e eVarC = aVarN instanceof e ? (e) aVarN : this.f45711u.c();
            eVarC.s0(w(eVarC, strC), strC, G(), d(), this.f45712v);
            eVarC.t0(null, this);
            return eVarC;
        } finally {
            if (p301v5.b.d()) {
                p301v5.b.b();
            }
        }
    }

    public f K(g gVar) {
        return (f) p();
    }
}
