package S;

/* JADX INFO: loaded from: classes.dex */
final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f15639b;

    public v(String str) {
        this.f15638a = str;
    }

    public static /* synthetic */ void b(v vVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 1;
        }
        vVar.a(i10);
    }

    public final void a(int i10) {
        this.f15639b += i10;
    }

    public final boolean c() {
        return this.f15639b >= this.f15638a.length();
    }

    public final char d() {
        return this.f15638a.charAt(this.f15639b);
    }

    public final void e(char c10) throws t {
        if (h(c10)) {
            return;
        }
        m("expected " + c10);
        throw new Ma.g();
    }

    public final String f() {
        return this.f15638a;
    }

    public final int g() {
        return this.f15639b;
    }

    public final boolean h(char c10) {
        return this.f15639b < this.f15638a.length() && this.f15638a.charAt(this.f15639b) == c10;
    }

    public final void i(String str) {
        while (this.f15639b < this.f15638a.length() && !p308vc.q.S(str, this.f15638a.charAt(this.f15639b), false, 2, null)) {
            this.f15639b++;
        }
    }

    public final int j(String str) throws t {
        Integer numN = p308vc.q.n(k(str));
        if (numN != null) {
            return numN.intValue();
        }
        m("expected int");
        throw new Ma.g();
    }

    public final String k(String str) {
        int i10 = this.f15639b;
        i(str);
        int i11 = this.f15639b;
        if (i11 <= i10) {
            return "";
        }
        String strSubstring = this.f15638a.substring(i10, i11);
        p026bb.n.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final String l() {
        String str = this.f15638a;
        String strSubstring = str.substring(this.f15639b, str.length());
        p026bb.n.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final Void m(String str) throws t {
        int iMin = Math.min(this.f15639b, this.f15638a.length());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Error while parsing source information: ");
        sb2.append(str);
        sb2.append(" at ");
        String strSubstring = this.f15638a.substring(0, iMin);
        p026bb.n.f(strSubstring, "substring(...)");
        sb2.append(strSubstring);
        sb2.append('|');
        String strSubstring2 = this.f15638a.substring(iMin);
        p026bb.n.f(strSubstring2, "substring(...)");
        sb2.append(strSubstring2);
        throw new t(sb2.toString());
    }
}
