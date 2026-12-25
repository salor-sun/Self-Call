package Ub;

import java.util.Comparator;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2938l;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2951z;
import p251rb.Z;
import p251rb.l0;

/* JADX INFO: loaded from: classes2.dex */
public class l implements Comparator {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final l f17501q = new l();

    private l() {
    }

    private static Integer b(InterfaceC2939m interfaceC2939m, InterfaceC2939m interfaceC2939m2) {
        int iC = c(interfaceC2939m2) - c(interfaceC2939m);
        if (iC != 0) {
            return Integer.valueOf(iC);
        }
        if (i.B(interfaceC2939m) && i.B(interfaceC2939m2)) {
            return 0;
        }
        int iCompareTo = interfaceC2939m.getName().compareTo(interfaceC2939m2.getName());
        if (iCompareTo != 0) {
            return Integer.valueOf(iCompareTo);
        }
        return null;
    }

    private static int c(InterfaceC2939m interfaceC2939m) {
        if (i.B(interfaceC2939m)) {
            return 8;
        }
        if (interfaceC2939m instanceof InterfaceC2938l) {
            return 7;
        }
        if (interfaceC2939m instanceof Z) {
            return ((Z) interfaceC2939m).T() == null ? 6 : 5;
        }
        if (interfaceC2939m instanceof InterfaceC2951z) {
            return ((InterfaceC2951z) interfaceC2939m).T() == null ? 4 : 3;
        }
        if (interfaceC2939m instanceof InterfaceC2931e) {
            return 2;
        }
        return interfaceC2939m instanceof l0 ? 1 : 0;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(InterfaceC2939m interfaceC2939m, InterfaceC2939m interfaceC2939m2) {
        Integer numB = b(interfaceC2939m, interfaceC2939m2);
        if (numB != null) {
            return numB.intValue();
        }
        return 0;
    }
}
