package N2;

import D1.J;
import E2.r;
import G1.H;
import G1.InterfaceC0891m;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class g implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H f11438a = new H();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f11439b = new b();

    private static int d(H h10) {
        int i10 = -1;
        int iG = 0;
        while (i10 == -1) {
            iG = h10.g();
            String strX = h10.x();
            if (strX == null) {
                i10 = 0;
            } else if ("STYLE".equals(strX)) {
                i10 = 2;
            } else {
                i10 = strX.startsWith("NOTE") ? 1 : 3;
            }
        }
        h10.b0(iG);
        return i10;
    }

    private static void e(H h10) {
        while (!TextUtils.isEmpty(h10.x())) {
        }
    }

    @Override // E2.r
    public int b() {
        return 1;
    }

    @Override // E2.r
    public void c(byte[] bArr, int i10, int i11, r.b bVar, InterfaceC0891m interfaceC0891m) {
        d dVarN;
        this.f11438a.Z(bArr, i11 + i10);
        this.f11438a.b0(i10);
        ArrayList arrayList = new ArrayList();
        try {
            h.e(this.f11438a);
            while (!TextUtils.isEmpty(this.f11438a.x())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int iD = d(this.f11438a);
                if (iD == 0) {
                    E2.h.c(new j(arrayList2), bVar, interfaceC0891m);
                    return;
                }
                if (iD == 1) {
                    e(this.f11438a);
                } else if (iD == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new IllegalArgumentException("A style block was found after the first cue.");
                    }
                    this.f11438a.x();
                    arrayList.addAll(this.f11439b.d(this.f11438a));
                } else if (iD == 3 && (dVarN = e.n(this.f11438a, arrayList)) != null) {
                    arrayList2.add(dVarN);
                }
            }
        } catch (J e10) {
            throw new IllegalArgumentException(e10);
        }
    }
}
