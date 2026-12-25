package Nb;

import Na.AbstractC1193n;
import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0169a f11684f = new C0169a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f11685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f11688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f11689e;

    /* JADX INFO: renamed from: Nb.a$a, reason: collision with other inner class name */
    public static final class C0169a {
        public /* synthetic */ C0169a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0169a() {
        }
    }

    public a(int... iArr) {
        List listL;
        n.g(iArr, "numbers");
        this.f11685a = iArr;
        Integer numZ = AbstractC1193n.Z(iArr, 0);
        this.f11686b = numZ != null ? numZ.intValue() : -1;
        Integer numZ2 = AbstractC1193n.Z(iArr, 1);
        this.f11687c = numZ2 != null ? numZ2.intValue() : -1;
        Integer numZ3 = AbstractC1193n.Z(iArr, 2);
        this.f11688d = numZ3 != null ? numZ3.intValue() : -1;
        if (iArr.length <= 3) {
            listL = AbstractC1199u.l();
        } else {
            if (iArr.length > 1024) {
                throw new IllegalArgumentException("BinaryVersion with length more than 1024 are not supported. Provided length " + iArr.length + '.');
            }
            listL = AbstractC1199u.U0(AbstractC1193n.d(iArr).subList(3, iArr.length));
        }
        this.f11689e = listL;
    }

    public final int a() {
        return this.f11686b;
    }

    public final int b() {
        return this.f11687c;
    }

    public final boolean c(int i10, int i11, int i12) {
        int i13 = this.f11686b;
        if (i13 > i10) {
            return true;
        }
        if (i13 < i10) {
            return false;
        }
        int i14 = this.f11687c;
        if (i14 > i11) {
            return true;
        }
        return i14 >= i11 && this.f11688d >= i12;
    }

    public final boolean d(a aVar) {
        n.g(aVar, "version");
        return c(aVar.f11686b, aVar.f11687c, aVar.f11688d);
    }

    public final boolean e(int i10, int i11, int i12) {
        int i13 = this.f11686b;
        if (i13 < i10) {
            return true;
        }
        if (i13 > i10) {
            return false;
        }
        int i14 = this.f11687c;
        if (i14 < i11) {
            return true;
        }
        return i14 <= i11 && this.f11688d <= i12;
    }

    public boolean equals(Object obj) {
        if (obj == null || !n.c(getClass(), obj.getClass())) {
            return false;
        }
        a aVar = (a) obj;
        return this.f11686b == aVar.f11686b && this.f11687c == aVar.f11687c && this.f11688d == aVar.f11688d && n.c(this.f11689e, aVar.f11689e);
    }

    protected final boolean f(a aVar) {
        n.g(aVar, "ourVersion");
        int i10 = this.f11686b;
        if (i10 == 0) {
            return aVar.f11686b == 0 && this.f11687c == aVar.f11687c;
        }
        return i10 == aVar.f11686b && this.f11687c <= aVar.f11687c;
    }

    public final int[] g() {
        return this.f11685a;
    }

    public int hashCode() {
        int i10 = this.f11686b;
        int i11 = i10 + (i10 * 31) + this.f11687c;
        int i12 = i11 + (i11 * 31) + this.f11688d;
        return i12 + (i12 * 31) + this.f11689e.hashCode();
    }

    public String toString() {
        int[] iArrG = g();
        ArrayList arrayList = new ArrayList();
        for (int i10 : iArrG) {
            if (i10 == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i10));
        }
        return arrayList.isEmpty() ? "unknown" : AbstractC1199u.t0(arrayList, ".", null, null, 0, null, null, 62, null);
    }
}
