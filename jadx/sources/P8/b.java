package P8;

import M8.C1050a;
import M8.C1101i1;
import M8.EnumC1113m1;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static final EnumC1113m1 a(EnumC1113m1.a aVar, int i10) {
        n.g(aVar, "<this>");
        if (i10 == 0) {
            return EnumC1113m1.Unknown;
        }
        if (i10 != 1) {
            return i10 != 2 ? EnumC1113m1.Unknown : EnumC1113m1.Pending;
        }
        return EnumC1113m1.Purchased;
    }

    public static final C1050a b(C1101i1 c1101i1) {
        n.g(c1101i1, "<this>");
        return new C1050a(c1101i1.f(), c1101i1.g(), c1101i1.g(), null, null, null, c1101i1.j() == EnumC1113m1.Purchased, c1101i1.b(), c1101i1.c(), c1101i1.c(), null, c1101i1.m(), c1101i1.getId(), null, 9272, null);
    }
}
