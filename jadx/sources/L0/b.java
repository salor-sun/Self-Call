package L0;

import K0.m;
import Ma.D;
import p225q.g0;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f8453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float[] f8454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile g0 f8455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object[] f8456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f8457e;

    static {
        b bVar = new b();
        f8453a = bVar;
        f8454b = new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};
        f8455c = new g0(0, 1, null);
        Object[] objArr = new Object[0];
        f8456d = objArr;
        synchronized (objArr) {
            bVar.h(f8455c, 1.15f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            bVar.h(f8455c, 1.3f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            bVar.h(f8455c, 1.5f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            bVar.h(f8455c, 1.8f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            bVar.h(f8455c, 2.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
            D d10 = D.f10906a;
        }
        if (!(bVar.e(f8455c.j(0)) - 0.01f > 1.03f)) {
            m.b("You should only apply non-linear scaling to font scales > 1");
        }
        f8457e = 8;
    }

    private b() {
    }

    private final a a(a aVar, a aVar2, float f10) {
        float[] fArr = f8454b;
        float[] fArr2 = new float[fArr.length];
        int length = fArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            float f11 = f8454b[i10];
            fArr2[i10] = d.f8462a.b(aVar.b(f11), aVar2.b(f11), f10);
        }
        return new c(f8454b, fArr2);
    }

    private final a c(float f10) {
        return (a) f8455c.g(d(f10));
    }

    private final int d(float f10) {
        return (int) (f10 * 100.0f);
    }

    private final float e(int i10) {
        return i10 / 100.0f;
    }

    private final void g(float f10, a aVar) {
        synchronized (f8456d) {
            g0 g0VarClone = f8455c.clone();
            f8453a.h(g0VarClone, f10, aVar);
            f8455c = g0VarClone;
            D d10 = D.f10906a;
        }
    }

    private final void h(g0 g0Var, float f10, a aVar) {
        g0Var.k(d(f10), aVar);
    }

    public final a b(float f10) {
        a cVar;
        if (!f(f10)) {
            return null;
        }
        a aVarC = f8453a.c(f10);
        if (aVarC != null) {
            return aVarC;
        }
        int iH = f8455c.h(d(f10));
        if (iH >= 0) {
            return (a) f8455c.m(iH);
        }
        int i10 = -(iH + 1);
        int i11 = i10 - 1;
        float fE = 1.0f;
        if (i10 >= f8455c.l()) {
            c cVar2 = new c(new float[]{1.0f}, new float[]{f10});
            g(f10, cVar2);
            return cVar2;
        }
        if (i11 < 0) {
            float[] fArr = f8454b;
            cVar = new c(fArr, fArr);
        } else {
            fE = e(f8455c.j(i11));
            cVar = (a) f8455c.m(i11);
        }
        a aVarA = a(cVar, (a) f8455c.m(i10), d.f8462a.a(0.0f, 1.0f, fE, e(f8455c.j(i10)), f10));
        g(f10, aVarA);
        return aVarA;
    }

    public final boolean f(float f10) {
        return f10 >= 1.03f;
    }
}
