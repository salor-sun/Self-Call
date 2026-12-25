package p296v0;

import Z.g;
import java.util.Comparator;

/* JADX INFO: renamed from: v0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C3038e implements Comparator {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final C3038e f44394q = new C3038e();

    private C3038e() {
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(s sVar, s sVar2) {
        g gVarL = sVar.l();
        g gVarL2 = sVar2.l();
        int iCompare = Float.compare(gVarL.e(), gVarL2.e());
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompare2 = Float.compare(gVarL.h(), gVarL2.h());
        if (iCompare2 != 0) {
            return iCompare2;
        }
        int iCompare3 = Float.compare(gVarL.c(), gVarL2.c());
        return iCompare3 != 0 ? iCompare3 : Float.compare(gVarL.f(), gVarL2.f());
    }
}
