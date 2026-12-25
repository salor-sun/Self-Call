package N2;

import E2.r;
import G1.AbstractC0879a;
import G1.H;
import G1.InterfaceC0891m;
import G1.Y;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class a implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H f11389a = new H();

    private static F1.a d(H h10, int i10) {
        CharSequence charSequenceR = null;
        F1.a.b bVarP = null;
        while (i10 > 0) {
            AbstractC0879a.b(i10 >= 8, "Incomplete vtt cue box header found.");
            int iV = h10.v();
            int iV2 = h10.v();
            int i11 = iV - 8;
            String strL = Y.L(h10.f(), h10.g(), i11);
            h10.c0(i11);
            i10 = (i10 - 8) - i11;
            if (iV2 == 1937011815) {
                bVarP = e.p(strL);
            } else if (iV2 == 1885436268) {
                charSequenceR = e.r(null, strL.trim(), Collections.EMPTY_LIST);
            }
        }
        if (charSequenceR == null) {
            charSequenceR = "";
        }
        return bVarP != null ? bVarP.o(charSequenceR).a() : e.m(charSequenceR);
    }

    @Override // E2.r
    public int b() {
        return 2;
    }

    @Override // E2.r
    public void c(byte[] bArr, int i10, int i11, r.b bVar, InterfaceC0891m interfaceC0891m) {
        this.f11389a.Z(bArr, i11 + i10);
        this.f11389a.b0(i10);
        ArrayList arrayList = new ArrayList();
        while (this.f11389a.a() > 0) {
            AbstractC0879a.b(this.f11389a.a() >= 8, "Incomplete Mp4Webvtt Top Level box header found.");
            int iV = this.f11389a.v();
            if (this.f11389a.v() == 1987343459) {
                arrayList.add(d(this.f11389a, iV - 8));
            } else {
                this.f11389a.c0(iV - 8);
            }
        }
        interfaceC0891m.accept(new E2.d(arrayList, -9223372036854775807L, -9223372036854775807L));
    }
}
