package Sb;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final h f16302d = new h(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f16304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f16305c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f16303a = u.p(16);

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f16307b;

        static {
            int[] iArr = new int[y.b.values().length];
            f16307b = iArr;
            try {
                iArr[y.b.f16390s.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16307b[y.b.f16391t.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16307b[y.b.f16392u.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16307b[y.b.f16393v.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f16307b[y.b.f16394w.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f16307b[y.b.f16395x.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f16307b[y.b.f16396y.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f16307b[y.b.f16397z.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f16307b[y.b.f16379A.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f16307b[y.b.f16382D.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f16307b[y.b.f16383E.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f16307b[y.b.f16385G.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f16307b[y.b.f16386H.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f16307b[y.b.f16387I.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f16307b[y.b.f16388J.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f16307b[y.b.f16380B.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f16307b[y.b.f16381C.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f16307b[y.b.f16384F.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[y.c.values().length];
            f16306a = iArr2;
            try {
                iArr2[y.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f16306a[y.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f16306a[y.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f16306a[y.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f16306a[y.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f16306a[y.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f16306a[y.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f16306a[y.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f16306a[y.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    public interface b extends Comparable {
        int b();

        boolean i();

        y.b k();

        y.c t();

        boolean u();

        p.a v(p.a aVar, p pVar);
    }

    private h() {
    }

    private Object c(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    private static int d(y.b bVar, int i10, Object obj) {
        int iC = f.C(i10);
        if (bVar == y.b.f16380B) {
            iC *= 2;
        }
        return iC + e(bVar, obj);
    }

    private static int e(y.b bVar, Object obj) {
        switch (a.f16307b[bVar.ordinal()]) {
            case 1:
                return f.g(((Double) obj).doubleValue());
            case 2:
                return f.m(((Float) obj).floatValue());
            case 3:
                return f.q(((Long) obj).longValue());
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return f.E(((Long) obj).longValue());
            case 5:
                return f.p(((Integer) obj).intValue());
            case 6:
                return f.k(((Long) obj).longValue());
            case 7:
                return f.j(((Integer) obj).intValue());
            case 8:
                return f.b(((Boolean) obj).booleanValue());
            case 9:
                return f.B((String) obj);
            case 10:
                return obj instanceof d ? f.e((d) obj) : f.c((byte[]) obj);
            case 11:
                return f.D(((Integer) obj).intValue());
            case 12:
                return f.w(((Integer) obj).intValue());
            case 13:
                return f.x(((Long) obj).longValue());
            case 14:
                return f.y(((Integer) obj).intValue());
            case 15:
                return f.A(((Long) obj).longValue());
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                return f.n((p) obj);
            case 17:
                return f.s((p) obj);
            case 18:
                return obj instanceof j.a ? f.i(((j.a) obj).b()) : f.i(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int f(b bVar, Object obj) {
        y.b bVarK = bVar.k();
        int iB = bVar.b();
        if (!bVar.i()) {
            return d(bVarK, iB, obj);
        }
        int iD = 0;
        if (bVar.u()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iD += e(bVarK, it.next());
            }
            return f.C(iB) + iD + f.u(iD);
        }
        Iterator it2 = ((List) obj).iterator();
        while (it2.hasNext()) {
            iD += d(bVarK, iB, it2.next());
        }
        return iD;
    }

    public static h g() {
        return f16302d;
    }

    static int l(y.b bVar, boolean z10) {
        if (z10) {
            return 2;
        }
        return bVar.f();
    }

    private boolean o(Map.Entry entry) {
        b bVar = (b) entry.getKey();
        if (bVar.t() != y.c.MESSAGE) {
            return true;
        }
        if (!bVar.i()) {
            Object value = entry.getValue();
            if (value instanceof p) {
                return ((p) value).d();
            }
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        Iterator it = ((List) entry.getValue()).iterator();
        while (it.hasNext()) {
            if (!((p) it.next()).d()) {
                return false;
            }
        }
        return true;
    }

    private void s(Map.Entry entry) {
        b bVar = (b) entry.getKey();
        Object value = entry.getValue();
        if (bVar.i()) {
            Object objH = h(bVar);
            if (objH == null) {
                objH = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objH).add(c(it.next()));
            }
            this.f16303a.q(bVar, objH);
            return;
        }
        if (bVar.t() != y.c.MESSAGE) {
            this.f16303a.q(bVar, c(value));
            return;
        }
        Object objH2 = h(bVar);
        if (objH2 == null) {
            this.f16303a.q(bVar, c(value));
        } else {
            this.f16303a.q(bVar, bVar.v(((p) objH2).c(), (p) value).build());
        }
    }

    public static h t() {
        return new h();
    }

    public static Object u(e eVar, y.b bVar, boolean z10) {
        switch (a.f16307b[bVar.ordinal()]) {
            case 1:
                return Double.valueOf(eVar.l());
            case 2:
                return Float.valueOf(eVar.p());
            case 3:
                return Long.valueOf(eVar.s());
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return Long.valueOf(eVar.L());
            case 5:
                return Integer.valueOf(eVar.r());
            case 6:
                return Long.valueOf(eVar.o());
            case 7:
                return Integer.valueOf(eVar.n());
            case 8:
                return Boolean.valueOf(eVar.j());
            case 9:
                return z10 ? eVar.I() : eVar.H();
            case 10:
                return eVar.k();
            case 11:
                return Integer.valueOf(eVar.K());
            case 12:
                return Integer.valueOf(eVar.D());
            case 13:
                return Long.valueOf(eVar.E());
            case 14:
                return Integer.valueOf(eVar.F());
            case 15:
                return Long.valueOf(eVar.G());
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 17:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case 18:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    private static void w(y.b bVar, Object obj) {
        obj.getClass();
        boolean z10 = true;
        boolean z11 = false;
        switch (a.f16306a[bVar.a().ordinal()]) {
            case 1:
                z11 = obj instanceof Integer;
                break;
            case 2:
                z11 = obj instanceof Long;
                break;
            case 3:
                z11 = obj instanceof Float;
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                z11 = obj instanceof Double;
                break;
            case 5:
                z11 = obj instanceof Boolean;
                break;
            case 6:
                z11 = obj instanceof String;
                break;
            case 7:
                if (!(obj instanceof d) && !(obj instanceof byte[])) {
                    z10 = false;
                }
                z11 = z10;
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof j.a)) {
                    z10 = false;
                }
                z11 = z10;
                break;
            case 9:
                z11 = obj instanceof p;
                break;
        }
        if (!z11) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    private static void x(f fVar, y.b bVar, int i10, Object obj) throws IOException {
        if (bVar == y.b.f16380B) {
            fVar.X(i10, (p) obj);
        } else {
            fVar.v0(i10, l(bVar, false));
            y(fVar, bVar, obj);
        }
    }

    private static void y(f fVar, y.b bVar, Object obj) throws IOException {
        switch (a.f16307b[bVar.ordinal()]) {
            case 1:
                fVar.Q(((Double) obj).doubleValue());
                break;
            case 2:
                fVar.W(((Float) obj).floatValue());
                break;
            case 3:
                fVar.b0(((Long) obj).longValue());
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                fVar.y0(((Long) obj).longValue());
                break;
            case 5:
                fVar.a0(((Integer) obj).intValue());
                break;
            case 6:
                fVar.U(((Long) obj).longValue());
                break;
            case 7:
                fVar.T(((Integer) obj).intValue());
                break;
            case 8:
                fVar.L(((Boolean) obj).booleanValue());
                break;
            case 9:
                fVar.u0((String) obj);
                break;
            case 10:
                if (!(obj instanceof d)) {
                    fVar.M((byte[]) obj);
                } else {
                    fVar.O((d) obj);
                }
                break;
            case 11:
                fVar.x0(((Integer) obj).intValue());
                break;
            case 12:
                fVar.p0(((Integer) obj).intValue());
                break;
            case 13:
                fVar.q0(((Long) obj).longValue());
                break;
            case 14:
                fVar.r0(((Integer) obj).intValue());
                break;
            case 15:
                fVar.t0(((Long) obj).longValue());
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                fVar.Y((p) obj);
                break;
            case 17:
                fVar.d0((p) obj);
                break;
            case 18:
                if (!(obj instanceof j.a)) {
                    fVar.S(((Integer) obj).intValue());
                } else {
                    fVar.S(((j.a) obj).b());
                }
                break;
        }
    }

    public static void z(b bVar, Object obj, f fVar) throws IOException {
        y.b bVarK = bVar.k();
        int iB = bVar.b();
        if (!bVar.i()) {
            x(fVar, bVarK, iB, obj);
            return;
        }
        List list = (List) obj;
        if (!bVar.u()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                x(fVar, bVarK, iB, it.next());
            }
            return;
        }
        fVar.v0(iB, 2);
        Iterator it2 = list.iterator();
        int iE = 0;
        while (it2.hasNext()) {
            iE += e(bVarK, it2.next());
        }
        fVar.n0(iE);
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            y(fVar, bVarK, it3.next());
        }
    }

    public void a(b bVar, Object obj) {
        List arrayList;
        if (!bVar.i()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        w(bVar.k(), obj);
        Object objH = h(bVar);
        if (objH == null) {
            arrayList = new ArrayList();
            this.f16303a.q(bVar, arrayList);
        } else {
            arrayList = (List) objH;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h clone() {
        h hVarT = t();
        for (int i10 = 0; i10 < this.f16303a.k(); i10++) {
            Map.Entry entryI = this.f16303a.i(i10);
            hVarT.v((b) entryI.getKey(), entryI.getValue());
        }
        for (Map.Entry entry : this.f16303a.l()) {
            hVarT.v((b) entry.getKey(), entry.getValue());
        }
        hVarT.f16305c = this.f16305c;
        return hVarT;
    }

    public Object h(b bVar) {
        return this.f16303a.get(bVar);
    }

    public Object i(b bVar, int i10) {
        if (!bVar.i()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objH = h(bVar);
        if (objH != null) {
            return ((List) objH).get(i10);
        }
        throw new IndexOutOfBoundsException();
    }

    public int j(b bVar) {
        if (!bVar.i()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objH = h(bVar);
        if (objH == null) {
            return 0;
        }
        return ((List) objH).size();
    }

    public int k() {
        int iF = 0;
        for (int i10 = 0; i10 < this.f16303a.k(); i10++) {
            Map.Entry entryI = this.f16303a.i(i10);
            iF += f((b) entryI.getKey(), entryI.getValue());
        }
        for (Map.Entry entry : this.f16303a.l()) {
            iF += f((b) entry.getKey(), entry.getValue());
        }
        return iF;
    }

    public boolean m(b bVar) {
        if (bVar.i()) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.f16303a.get(bVar) != null;
    }

    public boolean n() {
        for (int i10 = 0; i10 < this.f16303a.k(); i10++) {
            if (!o(this.f16303a.i(i10))) {
                return false;
            }
        }
        Iterator it = this.f16303a.l().iterator();
        while (it.hasNext()) {
            if (!o((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public Iterator p() {
        return this.f16305c ? new l(this.f16303a.entrySet().iterator()) : this.f16303a.entrySet().iterator();
    }

    public void q() {
        if (this.f16304b) {
            return;
        }
        this.f16303a.o();
        this.f16304b = true;
    }

    public void r(h hVar) {
        for (int i10 = 0; i10 < hVar.f16303a.k(); i10++) {
            s(hVar.f16303a.i(i10));
        }
        Iterator it = hVar.f16303a.l().iterator();
        while (it.hasNext()) {
            s((Map.Entry) it.next());
        }
    }

    public void v(b bVar, Object obj) {
        if (!bVar.i()) {
            w(bVar.k(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                w(bVar.k(), it.next());
            }
            obj = arrayList;
        }
        this.f16303a.q(bVar, obj);
    }

    private h(boolean z10) {
        q();
    }
}
