package S4;

import N4.f;
import P4.k;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import p020b5.e;
import p105h5.n;
import p132j4.o;

/* JADX INFO: loaded from: classes.dex */
public class d implements p189n5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p049d5.b f16178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f16179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ExecutorService f16180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p230q4.b f16181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p091g5.d f16182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final n f16183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p132j4.n f16184g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p132j4.n f16185h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p132j4.n f16186i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p132j4.n f16187j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final p132j4.n f16188k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p132j4.n f16189l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final p132j4.n f16190m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final p132j4.n f16191n = o.f38034b;

    public d(p049d5.b bVar, ScheduledExecutorService scheduledExecutorService, ExecutorService executorService, p230q4.b bVar2, p091g5.d dVar, n nVar, p132j4.n nVar2, p132j4.n nVar3, p132j4.n nVar4, p132j4.n nVar5, p132j4.n nVar6, p132j4.n nVar7, p132j4.n nVar8) {
        this.f16178a = bVar;
        this.f16179b = scheduledExecutorService;
        this.f16180c = executorService;
        this.f16181d = bVar2;
        this.f16182e = dVar;
        this.f16183f = nVar;
        this.f16184g = nVar2;
        this.f16185h = nVar3;
        this.f16186i = nVar4;
        this.f16187j = nVar5;
        this.f16189l = nVar7;
        this.f16188k = nVar6;
        this.f16190m = nVar8;
    }

    private p020b5.a c(e eVar) {
        p020b5.c cVarD = eVar.d();
        return this.f16178a.a(eVar, new Rect(0, 0, cVarD.getWidth(), cVarD.getHeight()));
    }

    private p049d5.c d(e eVar) {
        return new p049d5.c(new M4.a(eVar.hashCode(), ((Boolean) this.f16186i.get()).booleanValue()), this.f16183f);
    }

    private K4.a e(e eVar, Bitmap.Config config, X4.c cVar) {
        N4.a fVar;
        N4.b bVarG;
        p020b5.a aVarC = c(eVar);
        Q4.a aVar = new Q4.a(aVarC);
        L4.b bVarF = f(eVar);
        Q4.b bVar = new Q4.b(bVarF, aVarC, ((Boolean) this.f16187j.get()).booleanValue());
        int iIntValue = ((Integer) this.f16185h.get()).intValue();
        if (iIntValue > 0) {
            fVar = new N4.d(iIntValue);
            bVarG = g(bVar, config);
        } else {
            fVar = null;
            bVarG = null;
        }
        if (((Boolean) this.f16187j.get()).booleanValue()) {
            fVar = new f(eVar.e(), aVar, bVar, new k(this.f16182e, ((Integer) this.f16189l.get()).intValue(), ((Integer) this.f16190m.get()).intValue()), ((Boolean) this.f16188k.get()).booleanValue());
        }
        return K4.c.s(new L4.a(this.f16182e, bVarF, aVar, bVar, ((Boolean) this.f16187j.get()).booleanValue(), fVar, bVarG, null), this.f16181d, this.f16179b);
    }

    private L4.b f(e eVar) {
        int iIntValue = ((Integer) this.f16184g.get()).intValue();
        if (iIntValue == 1) {
            return new M4.b(d(eVar), true);
        }
        if (iIntValue != 2) {
            return iIntValue != 3 ? new M4.d() : new M4.c();
        }
        return new M4.b(d(eVar), false);
    }

    private N4.b g(L4.c cVar, Bitmap.Config config) {
        p091g5.d dVar = this.f16182e;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        return new N4.c(dVar, cVar, config, this.f16180c);
    }

    @Override // p189n5.a
    public Drawable a(p203o5.e eVar) {
        if (!b(eVar)) {
            return null;
        }
        p203o5.c cVar = (p203o5.c) eVar;
        p020b5.c cVarT = cVar.T();
        K4.a aVarE = e((e) p132j4.k.g(cVar.U()), cVarT != null ? cVarT.m() : null, null);
        return ((Boolean) this.f16191n.get()).booleanValue() ? new R4.f(aVarE) : new R4.b(aVarE);
    }

    @Override // p189n5.a
    public boolean b(p203o5.e eVar) {
        return eVar instanceof p203o5.c;
    }
}
