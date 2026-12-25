package Wc;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class Q implements Comparable {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f18287r = new a(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f18288s;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C1576k f18289q;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Q d(a aVar, File file, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return aVar.a(file, z10);
        }

        public static /* synthetic */ Q e(a aVar, String str, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return aVar.b(str, z10);
        }

        public static /* synthetic */ Q f(a aVar, Path path, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return aVar.c(path, z10);
        }

        public final Q a(File file, boolean z10) {
            p026bb.n.g(file, "<this>");
            String string = file.toString();
            p026bb.n.f(string, "toString(...)");
            return b(string, z10);
        }

        public final Q b(String str, boolean z10) {
            p026bb.n.g(str, "<this>");
            return Xc.d.k(str, z10);
        }

        public final Q c(Path path, boolean z10) {
            p026bb.n.g(path, "<this>");
            return b(path.toString(), z10);
        }

        private a() {
        }
    }

    static {
        String str = File.separator;
        p026bb.n.f(str, "separator");
        f18288s = str;
    }

    public Q(C1576k c1576k) {
        p026bb.n.g(c1576k, "bytes");
        this.f18289q = c1576k;
    }

    public static /* synthetic */ Q q(Q q10, Q q11, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return q10.o(q11, z10);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(Q q10) {
        p026bb.n.g(q10, "other");
        return f().compareTo(q10.f());
    }

    public boolean equals(Object obj) {
        return (obj instanceof Q) && p026bb.n.c(((Q) obj).f(), f());
    }

    public final C1576k f() {
        return this.f18289q;
    }

    public final Q g() {
        int iO = Xc.d.o(this);
        if (iO == -1) {
            return null;
        }
        return new Q(f().L(0, iO));
    }

    public final List h() {
        ArrayList arrayList = new ArrayList();
        int iO = Xc.d.o(this);
        if (iO == -1) {
            iO = 0;
        } else if (iO < f().J() && f().l(iO) == 92) {
            iO++;
        }
        int iJ = f().J();
        int i10 = iO;
        while (iO < iJ) {
            if (f().l(iO) == 47 || f().l(iO) == 92) {
                arrayList.add(f().L(i10, iO));
                i10 = iO + 1;
            }
            iO++;
        }
        if (i10 < f().J()) {
            arrayList.add(f().L(i10, f().J()));
        }
        return arrayList;
    }

    public int hashCode() {
        return f().hashCode();
    }

    public final boolean isAbsolute() {
        return Xc.d.o(this) != -1;
    }

    public final String j() {
        return l().P();
    }

    public final C1576k l() {
        int iL = Xc.d.l(this);
        if (iL != -1) {
            return C1576k.M(f(), iL + 1, 0, 2, null);
        }
        return (s() == null || f().J() != 2) ? f() : C1576k.f18364u;
    }

    public final Q m() {
        if (p026bb.n.c(f(), Xc.d.f18722d) || p026bb.n.c(f(), Xc.d.f18719a) || p026bb.n.c(f(), Xc.d.f18720b) || Xc.d.n(this)) {
            return null;
        }
        int iL = Xc.d.l(this);
        if (iL == 2 && s() != null) {
            if (f().J() == 3) {
                return null;
            }
            return new Q(C1576k.M(f(), 0, 3, 1, null));
        }
        if (iL == 1 && f().K(Xc.d.f18720b)) {
            return null;
        }
        if (iL != -1 || s() == null) {
            if (iL == -1) {
                return new Q(Xc.d.f18722d);
            }
            return iL == 0 ? new Q(C1576k.M(f(), 0, 1, 1, null)) : new Q(C1576k.M(f(), 0, iL, 1, null));
        }
        if (f().J() == 2) {
            return null;
        }
        return new Q(C1576k.M(f(), 0, 2, 1, null));
    }

    public final Q n(Q q10) {
        p026bb.n.g(q10, "other");
        if (!p026bb.n.c(g(), q10.g())) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + q10).toString());
        }
        List listH = h();
        List listH2 = q10.h();
        int iMin = Math.min(listH.size(), listH2.size());
        int i10 = 0;
        while (i10 < iMin && p026bb.n.c(listH.get(i10), listH2.get(i10))) {
            i10++;
        }
        if (i10 == iMin && f().J() == q10.f().J()) {
            return a.e(f18287r, ".", false, 1, null);
        }
        if (listH2.subList(i10, listH2.size()).indexOf(Xc.d.f18723e) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + q10).toString());
        }
        if (p026bb.n.c(q10.f(), Xc.d.f18722d)) {
            return this;
        }
        C1573h c1573h = new C1573h();
        C1576k c1576kM = Xc.d.m(q10);
        if (c1576kM == null && (c1576kM = Xc.d.m(this)) == null) {
            c1576kM = Xc.d.s(f18288s);
        }
        int size = listH2.size();
        for (int i11 = i10; i11 < size; i11++) {
            c1573h.S0(Xc.d.f18723e);
            c1573h.S0(c1576kM);
        }
        int size2 = listH.size();
        while (i10 < size2) {
            c1573h.S0((C1576k) listH.get(i10));
            c1573h.S0(c1576kM);
            i10++;
        }
        return Xc.d.q(c1573h, false);
    }

    public final Q o(Q q10, boolean z10) {
        p026bb.n.g(q10, "child");
        return Xc.d.j(this, q10, z10);
    }

    public final Q p(String str) {
        p026bb.n.g(str, "child");
        return Xc.d.j(this, Xc.d.q(new C1573h().O(str), false), false);
    }

    public final Path r() {
        Path path = Paths.get(toString(), new String[0]);
        p026bb.n.f(path, "get(...)");
        return path;
    }

    public final Character s() {
        if (C1576k.w(f(), Xc.d.f18719a, 0, 2, null) != -1 || f().J() < 2 || f().l(1) != 58) {
            return null;
        }
        char cL = (char) f().l(0);
        if (('a' > cL || cL >= '{') && ('A' > cL || cL >= '[')) {
            return null;
        }
        return Character.valueOf(cL);
    }

    public final File toFile() {
        return new File(toString());
    }

    public String toString() {
        return f().P();
    }
}
