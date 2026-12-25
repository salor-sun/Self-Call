package p338y0;

import B0.AbstractC0689h;
import I0.k;
import K0.d;
import Ma.j;
import Ma.m;
import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import p012ab.a;

/* JADX INFO: renamed from: y0.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3230p implements InterfaceC3244x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3206d f45640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f45641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f45642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f45643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f45644e;

    public C3230p(C3206d c3206d, R0 r10, List list, d dVar, AbstractC0689h.b bVar) {
        this.f45640a = c3206d;
        this.f45641b = list;
        m mVar = m.NONE;
        this.f45642c = j.a(mVar, new a() { // from class: y0.n
            @Override // p012ab.a
            public final Object invoke() {
                return Float.valueOf(C3230p.k(this.f45638q));
            }
        });
        this.f45643d = j.a(mVar, new a() { // from class: y0.o
            @Override // p012ab.a
            public final Object invoke() {
                return Float.valueOf(C3230p.j(this.f45639q));
            }
        });
        A aL = r10.L();
        List listJ = AbstractC3210f.j(c3206d, aL);
        ArrayList arrayList = new ArrayList(listJ.size());
        int size = listJ.size();
        for (int i10 = 0; i10 < size; i10++) {
            C3206d.C0618d c0618d = (C3206d.C0618d) listJ.get(i10);
            C3206d c3206dK = AbstractC3210f.k(c3206d, c0618d.h(), c0618d.f());
            A aL2 = l((A) c0618d.g(), aL);
            String strI = c3206dK.i();
            R0 r0H = r10.H(aL2);
            List listC = c3206dK.c();
            if (listC == null) {
                listC = AbstractC1199u.l();
            }
            arrayList.add(new C3243w(AbstractC3245y.a(strI, r0H, listC, dVar, bVar, AbstractC3232q.b(i(), c0618d.h(), c0618d.f())), c0618d.h(), c0618d.f()));
        }
        this.f45644e = arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float j(C3230p c3230p) {
        Object obj;
        InterfaceC3244x interfaceC3244xB;
        List list = c3230p.f45644e;
        if (list.isEmpty()) {
            obj = null;
        } else {
            Object obj2 = list.get(0);
            float fB = ((C3243w) obj2).b().b();
            int iN = AbstractC1199u.n(list);
            int i10 = 1;
            if (1 <= iN) {
                while (true) {
                    Object obj3 = list.get(i10);
                    float fB2 = ((C3243w) obj3).b().b();
                    if (Float.compare(fB, fB2) < 0) {
                        obj2 = obj3;
                        fB = fB2;
                    }
                    if (i10 == iN) {
                        break;
                    }
                    i10++;
                }
            }
            obj = obj2;
        }
        C3243w c3243w = (C3243w) obj;
        if (c3243w == null || (interfaceC3244xB = c3243w.b()) == null) {
            return 0.0f;
        }
        return interfaceC3244xB.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float k(C3230p c3230p) {
        Object obj;
        InterfaceC3244x interfaceC3244xB;
        List list = c3230p.f45644e;
        if (list.isEmpty()) {
            obj = null;
        } else {
            Object obj2 = list.get(0);
            float fC = ((C3243w) obj2).b().c();
            int iN = AbstractC1199u.n(list);
            int i10 = 1;
            if (1 <= iN) {
                while (true) {
                    Object obj3 = list.get(i10);
                    float fC2 = ((C3243w) obj3).b().c();
                    if (Float.compare(fC, fC2) < 0) {
                        obj2 = obj3;
                        fC = fC2;
                    }
                    if (i10 == iN) {
                        break;
                    }
                    i10++;
                }
            }
            obj = obj2;
        }
        C3243w c3243w = (C3243w) obj;
        if (c3243w == null || (interfaceC3244xB = c3243w.b()) == null) {
            return 0.0f;
        }
        return interfaceC3244xB.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final A l(A a10, A a11) {
        return !k.j(a10.i(), k.f7323b.f()) ? a10 : A.b(a10, 0, a11.i(), 0L, null, null, null, 0, 0, null, 509, null);
    }

    @Override // p338y0.InterfaceC3244x
    public boolean a() {
        List list = this.f45644e;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((C3243w) list.get(i10)).b().a()) {
                return true;
            }
        }
        return false;
    }

    @Override // p338y0.InterfaceC3244x
    public float b() {
        return ((Number) this.f45643d.getValue()).floatValue();
    }

    @Override // p338y0.InterfaceC3244x
    public float c() {
        return ((Number) this.f45642c.getValue()).floatValue();
    }

    public final C3206d g() {
        return this.f45640a;
    }

    public final List h() {
        return this.f45644e;
    }

    public final List i() {
        return this.f45641b;
    }
}
