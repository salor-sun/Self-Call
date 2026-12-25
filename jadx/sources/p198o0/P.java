package p198o0;

import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I f40051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2708p f40052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f40053c;

    public P(I i10, C2708p c2708p, List list) {
        this.f40051a = i10;
        this.f40052b = c2708p;
        this.f40053c = list;
    }

    private final boolean b(I i10) {
        Object obj;
        I iW0 = i10.w0();
        Object obj2 = null;
        I.e eVarD0 = iW0 != null ? iW0.d0() : null;
        if (i10.o() || (i10.x0() != Integer.MAX_VALUE && iW0 != null && iW0.o())) {
            if (i10.k0()) {
                List list = this.f40053c;
                int size = list.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        obj = null;
                        break;
                    }
                    obj = list.get(i11);
                    V.a aVar = (V.a) obj;
                    if (n.c(aVar.a(), i10) && !aVar.c()) {
                        break;
                    }
                    i11++;
                }
                if (obj != null) {
                    return true;
                }
            }
            if (i10.x()) {
                return true;
            }
            if (i10.k0()) {
                return this.f40052b.e(i10) || i10.d0() == I.e.LookaheadMeasuring || (iW0 != null && iW0.k0()) || ((iW0 != null && iW0.f0()) || eVarD0 == I.e.Measuring);
            }
            if (i10.c0()) {
                if (!this.f40052b.e(i10) && iW0 != null && !iW0.k0() && !iW0.c0() && eVarD0 != I.e.Measuring && eVarD0 != I.e.LayingOut) {
                    List list2 = this.f40053c;
                    int size2 = list2.size();
                    for (int i12 = 0; i12 < size2; i12++) {
                        if (!n.c(((V.a) list2.get(i12)).a(), i10)) {
                        }
                    }
                    if (i10.d0() != I.e.Measuring) {
                        return false;
                    }
                }
                return true;
            }
        }
        if (n.c(i10.U0(), Boolean.TRUE)) {
            if (i10.f0()) {
                List list3 = this.f40053c;
                int size3 = list3.size();
                for (int i13 = 0; i13 < size3; i13++) {
                    Object obj3 = list3.get(i13);
                    V.a aVar2 = (V.a) obj3;
                    if (n.c(aVar2.a(), i10) && aVar2.c()) {
                        obj2 = obj3;
                        break;
                    }
                }
                if (obj2 != null) {
                    return true;
                }
            }
            if (i10.f0()) {
                return this.f40052b.f(i10, true) || (iW0 != null && iW0.f0()) || eVarD0 == I.e.LookaheadMeasuring || (iW0 != null && iW0.k0() && n.c(i10.h0(), i10));
            }
            if (i10.e0() && !this.f40052b.f(i10, true) && iW0 != null && !iW0.f0() && !iW0.e0() && eVarD0 != I.e.LookaheadMeasuring && eVarD0 != I.e.LookaheadLayingOut && (!iW0.c0() || !n.c(i10.h0(), i10))) {
                return false;
            }
        }
        return true;
    }

    private final boolean c(I i10) {
        if (!b(i10)) {
            return false;
        }
        List listO = i10.O();
        int size = listO.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (!c((I) listO.get(i11))) {
                return false;
            }
        }
        return true;
    }

    private final String d() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Tree state:");
        n.f(sb2, "append(...)");
        sb2.append('\n');
        n.f(sb2, "append(...)");
        e(this, sb2, this.f40051a, 0);
        return sb2.toString();
    }

    private static final void e(P p10, StringBuilder sb2, I i10, int i11) {
        String strF = p10.f(i10);
        if (strF.length() > 0) {
            for (int i12 = 0; i12 < i11; i12++) {
                sb2.append("..");
            }
            sb2.append(strF);
            n.f(sb2, "append(...)");
            sb2.append('\n');
            n.f(sb2, "append(...)");
            i11++;
        }
        List listO = i10.O();
        int size = listO.size();
        for (int i13 = 0; i13 < size; i13++) {
            e(p10, sb2, (I) listO.get(i13), i11);
        }
    }

    private final String f(I i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        StringBuilder sb3 = new StringBuilder();
        sb3.append('[');
        sb3.append(i10.d0());
        sb3.append(']');
        sb2.append(sb3.toString());
        if (!i10.o()) {
            sb2.append("[!isPlaced]");
        }
        sb2.append("[measuredByParent=" + i10.m0() + ']');
        if (!b(i10)) {
            sb2.append("[INCONSISTENT]");
        }
        return sb2.toString();
    }

    public final void a() {
        if (c(this.f40051a)) {
            return;
        }
        System.out.println((Object) d());
        throw new IllegalStateException("Inconsistency found!");
    }
}
