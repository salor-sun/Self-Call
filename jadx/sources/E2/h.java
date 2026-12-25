package E2;

import G1.InterfaceC0891m;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    private static int a(j jVar, long j10) {
        if (j10 == -9223372036854775807L) {
            return 0;
        }
        int iA = jVar.a(j10);
        if (iA == -1) {
            iA = jVar.h();
        }
        return (iA <= 0 || jVar.g(iA + (-1)) != j10) ? iA : iA - 1;
    }

    private static void b(j jVar, int i10, InterfaceC0891m interfaceC0891m) {
        long jG = jVar.g(i10);
        List listF = jVar.f(jG);
        if (listF.isEmpty()) {
            return;
        }
        if (i10 == jVar.h() - 1) {
            throw new IllegalStateException();
        }
        long jG2 = jVar.g(i10 + 1) - jVar.g(i10);
        if (jG2 > 0) {
            interfaceC0891m.accept(new d(listF, jG, jG2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003a  */
    public static void c(j jVar, r.b bVar, InterfaceC0891m interfaceC0891m) {
        boolean z10;
        int iA = a(jVar, bVar.f4538a);
        if (bVar.f4538a == -9223372036854775807L || iA >= jVar.h()) {
            z10 = false;
        } else {
            List listF = jVar.f(bVar.f4538a);
            long jG = jVar.g(iA);
            if (listF.isEmpty()) {
                z10 = false;
            } else {
                long j10 = bVar.f4538a;
                if (j10 < jG) {
                    interfaceC0891m.accept(new d(listF, j10, jG - j10));
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
        }
        for (int i10 = iA; i10 < jVar.h(); i10++) {
            b(jVar, i10, interfaceC0891m);
        }
        if (bVar.f4539b) {
            if (z10) {
                iA--;
            }
            for (int i11 = 0; i11 < iA; i11++) {
                b(jVar, i11, interfaceC0891m);
            }
            if (z10) {
                interfaceC0891m.accept(new d(jVar.f(bVar.f4538a), jVar.g(iA), bVar.f4538a - jVar.g(iA)));
            }
        }
    }
}
