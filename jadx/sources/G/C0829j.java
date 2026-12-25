package G;

import Na.AbstractC1199u;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import kotlin.jvm.functions.Function2;
import p225q.AbstractC2867l;

/* JADX INFO: renamed from: G.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0829j extends Exception {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p225q.U f5841q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p225q.U f5842r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final AbstractC2867l f5843s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f5844t;

    /* JADX INFO: renamed from: G.j$a */
    static final class a extends Sa.k implements Function2 {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f5845s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f5846t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f5847u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f5848v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private /* synthetic */ Object f5849w;

        a(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            a aVar = C0829j.this.new a(eVar);
            aVar.f5849w = obj;
            return aVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            int i10;
            p294uc.k kVar;
            int i11;
            int i12;
            String str;
            int i13;
            int i14;
            Object objE = Ra.b.e();
            int i15 = this.f5848v;
            if (i15 == 0) {
                Ma.r.b(obj);
                i10 = 0;
                kVar = (p294uc.k) this.f5849w;
                i11 = 0;
                i12 = 0;
            } else {
                if (i15 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i16 = this.f5847u;
                int i17 = this.f5846t;
                int i18 = this.f5845s;
                kVar = (p294uc.k) this.f5849w;
                Ma.r.b(obj);
                i11 = i17;
                i12 = i16;
                i10 = i18;
            }
            while (i10 < Math.min(C0829j.this.f5844t, C0829j.this.f5843s.f41776b)) {
                int i19 = i10 + 1;
                int iB = C0829j.this.f5843s.b(i10);
                switch (iB) {
                    case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                        str = "up";
                        break;
                    case 1:
                        int i20 = i11 + 1;
                        str = "down " + C0829j.this.f5841q.c(i11);
                        i11 = i20;
                        break;
                    case 2:
                        str = "remove " + C0829j.this.f5843s.b(i19) + ' ' + C0829j.this.f5843s.b(i10 + 2);
                        i19 = i10 + 3;
                        break;
                    case 3:
                        str = "move " + C0829j.this.f5843s.b(i19) + ' ' + C0829j.this.f5843s.b(i10 + 2) + ' ' + C0829j.this.f5843s.b(i10 + 3);
                        i19 = i10 + 4;
                        break;
                    case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                        str = "clear";
                        break;
                    case 5:
                        i13 = i10 + 2;
                        i14 = i11 + 1;
                        str = "insertBottomUp " + C0829j.this.f5843s.b(i19) + ' ' + C0829j.this.f5841q.c(i11);
                        i19 = i13;
                        i11 = i14;
                        break;
                    case 6:
                        i13 = i10 + 2;
                        i14 = i11 + 1;
                        str = "insertTopDown " + C0829j.this.f5843s.b(i19) + ' ' + C0829j.this.f5841q.c(i11);
                        i19 = i13;
                        i11 = i14;
                        break;
                    case 7:
                        int i21 = i11 + 1;
                        Object objC = C0829j.this.f5841q.c(i11);
                        p026bb.n.e(objC, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
                        i11 += 2;
                        str = "apply " + ((Function2) p026bb.J.e(objC, 2)) + ' ' + C0829j.this.f5841q.c(i21);
                        break;
                    case 8:
                        str = "reuse " + C0829j.this.f5842r.c(i12);
                        i12++;
                        break;
                    default:
                        str = "unknown op: " + iB;
                        break;
                }
                String str2 = i10 + ": " + str;
                this.f5849w = kVar;
                this.f5845s = i19;
                this.f5846t = i11;
                this.f5847u = i12;
                this.f5848v = 1;
                if (kVar.d(str2, this) == objE) {
                    return objE;
                }
                i10 = i19;
            }
            return Ma.D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public final Object w(p294uc.k kVar, Qa.e eVar) {
            return ((a) m(kVar, eVar)).t(Ma.D.f10906a);
        }
    }

    public C0829j(p225q.U u10, p225q.U u11, AbstractC2867l abstractC2867l, int i10, Throwable th) {
        super(th);
        this.f5841q = u10;
        this.f5842r = u11;
        this.f5843s = abstractC2867l;
        this.f5844t = i10;
    }

    private final p294uc.i e() {
        return p294uc.l.b(new a(null));
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return p308vc.q.l("\n            |Exception while applying pausable composition. Last 10 operations:\n            |" + AbstractC1199u.t0(AbstractC1199u.P0(p294uc.l.R(e()), 10), "\n", null, null, 0, null, null, 62, null) + "\n            ", null, 1, null);
    }
}
