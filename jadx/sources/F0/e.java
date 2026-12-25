package F0;

import B0.AbstractC0689h;
import B0.H;
import G.c2;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.List;
import p338y0.C3206d;
import p338y0.H0;
import p338y0.InterfaceC3244x;
import p338y0.R0;
import p352z0.I;

/* JADX INFO: loaded from: classes.dex */
public final class e implements InterfaceC3244x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final R0 f4951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f4952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f4953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AbstractC0689h.b f4954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final K0.d f4955f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i f4956g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final CharSequence f4957h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final I f4958i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private t f4959j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f4960k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f4961l;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    public e(String str, R0 r10, List list, List list2, AbstractC0689h.b bVar, K0.d dVar) {
        Object obj;
        ?? arrayList;
        this.f4950a = str;
        this.f4951b = r10;
        this.f4952c = list;
        this.f4953d = list2;
        this.f4954e = bVar;
        this.f4955f = dVar;
        i iVar = new i(1, dVar.getDensity());
        this.f4956g = iVar;
        this.f4960k = !f.c(r10) ? false : ((Boolean) o.f4979a.a().getValue()).booleanValue();
        this.f4961l = f.d(r10.B(), r10.u());
        p012ab.p pVar = new p012ab.p() { // from class: F0.d
            @Override // p012ab.p
            public final Object g(Object obj2, Object obj3, Object obj4, Object obj5) {
                return e.e(this.f4949q, (AbstractC0689h) obj2, (B0.r) obj3, (B0.p) obj4, (B0.q) obj5);
            }
        };
        G0.e.e(iVar, r10.E());
        H0 h0M = r10.M();
        int size = list.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i10);
            if (((C3206d.C0618d) obj).g() instanceof H0) {
                break;
            } else {
                i10++;
            }
        }
        H0 h0A = G0.e.a(iVar, h0M, pVar, dVar, obj != null);
        if (h0A != null) {
            int size2 = this.f4952c.size() + 1;
            arrayList = new ArrayList(size2);
            int i11 = 0;
            while (i11 < size2) {
                arrayList.add(i11 == 0 ? new C3206d.C0618d(h0A, 0, this.f4950a.length()) : (C3206d.C0618d) this.f4952c.get(i11 - 1));
                i11++;
            }
        } else {
            arrayList = this.f4952c;
        }
        CharSequence charSequenceA = c.a(this.f4950a, this.f4956g.getTextSize(), this.f4951b, arrayList, this.f4953d, this.f4955f, pVar, this.f4960k);
        this.f4957h = charSequenceA;
        this.f4958i = new I(charSequenceA, this.f4956g, this.f4961l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Typeface e(e eVar, AbstractC0689h abstractC0689h, B0.r rVar, B0.p pVar, B0.q qVar) {
        c2 c2VarB = eVar.f4954e.b(abstractC0689h, rVar, pVar.i(), qVar.h());
        if (c2VarB instanceof H.a) {
            Object value = ((H.a) c2VarB).getValue();
            p026bb.n.e(value, "null cannot be cast to non-null type android.graphics.Typeface");
            return (Typeface) value;
        }
        t tVar = new t(c2VarB, eVar.f4959j);
        eVar.f4959j = tVar;
        return tVar.a();
    }

    @Override // p338y0.InterfaceC3244x
    public boolean a() {
        t tVar = this.f4959j;
        if (tVar != null ? tVar.b() : false) {
            return true;
        }
        return !this.f4960k && f.c(this.f4951b) && ((Boolean) o.f4979a.a().getValue()).booleanValue();
    }

    @Override // p338y0.InterfaceC3244x
    public float b() {
        return this.f4958i.i();
    }

    @Override // p338y0.InterfaceC3244x
    public float c() {
        return this.f4958i.j();
    }

    public final CharSequence f() {
        return this.f4957h;
    }

    public final I g() {
        return this.f4958i;
    }

    public final R0 h() {
        return this.f4951b;
    }

    public final int i() {
        return this.f4961l;
    }

    public final i j() {
        return this.f4956g;
    }
}
