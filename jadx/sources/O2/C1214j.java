package O2;

import D1.C0739v;
import G1.AbstractC0888j;
import android.util.SparseArray;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.List;
import p023b8.AbstractC1937u;

/* JADX INFO: renamed from: O2.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1214j implements L.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f12001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f12002b;

    public C1214j(int i10) {
        this(i10, AbstractC1937u.F());
    }

    private G c(L.b bVar) {
        return new G(e(bVar), "video/mp2t");
    }

    private O d(L.b bVar) {
        return new O(e(bVar), "video/mp2t");
    }

    private List e(L.b bVar) {
        String str;
        int i10;
        if (f(32)) {
            return this.f12002b;
        }
        G1.H h10 = new G1.H(bVar.f11916e);
        List arrayList = this.f12002b;
        while (h10.a() > 0) {
            int iM = h10.M();
            int iG = h10.g() + h10.M();
            if (iM == 134) {
                arrayList = new ArrayList();
                int iM2 = h10.M() & 31;
                for (int i11 = 0; i11 < iM2; i11++) {
                    String strJ = h10.J(3);
                    int iM3 = h10.M();
                    boolean z10 = (iM3 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0;
                    if (z10) {
                        i10 = iM3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i10 = 1;
                    }
                    byte bM = (byte) h10.M();
                    h10.c0(1);
                    arrayList.add(new C0739v.b().y0(str).n0(strJ).Q(i10).k0(z10 ? AbstractC0888j.g((bM & 64) != 0) : null).P());
                }
            }
            h10.b0(iG);
        }
        return arrayList;
    }

    private boolean f(int i10) {
        return (i10 & this.f12001a) != 0;
    }

    @Override // O2.L.c
    public SparseArray a() {
        return new SparseArray();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x0059  */
    @Override // O2.L.c
    public L b(int i10, L.b bVar) {
        if (i10 != 2) {
            if (i10 == 3 || i10 == 4) {
                return new y(new t(bVar.f11913b, bVar.a(), "video/mp2t"));
            }
            if (i10 == 21) {
                return new y(new r("video/mp2t"));
            }
            if (i10 == 27) {
                if (f(4)) {
                    return null;
                }
                return new y(new p(c(bVar), f(1), f(8), "video/mp2t"));
            }
            if (i10 == 36) {
                return new y(new q(c(bVar), "video/mp2t"));
            }
            if (i10 == 45) {
                return new y(new u("video/mp2t"));
            }
            if (i10 == 89) {
                return new y(new C1216l(bVar.f11915d, "video/mp2t"));
            }
            if (i10 == 172) {
                return new y(new C1210f(bVar.f11913b, bVar.a(), "video/mp2t"));
            }
            if (i10 == 257) {
                return new E(new x("application/vnd.dvb.ait", "video/mp2t"));
            }
            if (i10 != 138) {
                if (i10 == 139) {
                    return new y(new C1215k(bVar.f11913b, bVar.a(), 5408, "video/mp2t"));
                }
                switch (i10) {
                    case 15:
                        if (f(2)) {
                            return null;
                        }
                        return new y(new C1213i(false, bVar.f11913b, bVar.a(), "video/mp2t"));
                    case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                        return new y(new C1219o(d(bVar), "video/mp2t"));
                    case 17:
                        if (f(2)) {
                            return null;
                        }
                        return new y(new s(bVar.f11913b, bVar.a(), "video/mp2t"));
                    default:
                        switch (i10) {
                            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT /* 128 */:
                                break;
                            case 129:
                                return new y(new C1207c(bVar.f11913b, bVar.a(), "video/mp2t"));
                            case 130:
                                if (!f(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i10) {
                                    case 134:
                                        if (f(16)) {
                                            return null;
                                        }
                                        return new E(new x("application/x-scte35", "video/mp2t"));
                                    case 135:
                                        return new y(new C1207c(bVar.f11913b, bVar.a(), "video/mp2t"));
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                                break;
                        }
                        break;
                }
            }
            return new y(new C1215k(bVar.f11913b, bVar.a(), 4096, "video/mp2t"));
        }
        return new y(new C1218n(d(bVar), "video/mp2t"));
    }

    public C1214j(int i10, List list) {
        this.f12001a = i10;
        this.f12002b = list;
    }
}
