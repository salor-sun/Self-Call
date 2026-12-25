package Qb;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f13830e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final f f13831f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f13832g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f13833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient c f13834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient d f13835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient f f13836d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final d a(f fVar) {
            n.g(fVar, "shortName");
            String strF = fVar.f();
            n.f(strF, "asString(...)");
            return new d(strF, c.f13827d.i(), fVar, null);
        }

        private a() {
        }
    }

    static {
        f fVarO = f.o("<root>");
        n.f(fVarO, "special(...)");
        f13831f = fVarO;
        Pattern patternCompile = Pattern.compile("\\.");
        n.f(patternCompile, "compile(...)");
        f13832g = patternCompile;
    }

    public /* synthetic */ d(String str, d dVar, f fVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, dVar, fVar);
    }

    private final void c() {
        int iD = d(this.f13833a);
        if (iD < 0) {
            this.f13836d = f.j(this.f13833a);
            this.f13835c = c.f13827d.i();
            return;
        }
        String strSubstring = this.f13833a.substring(iD + 1);
        n.f(strSubstring, "substring(...)");
        this.f13836d = f.j(strSubstring);
        String strSubstring2 = this.f13833a.substring(0, iD);
        n.f(strSubstring2, "substring(...)");
        this.f13835c = new d(strSubstring2);
    }

    private final int d(String str) {
        int length = str.length() - 1;
        boolean z10 = false;
        while (length >= 0) {
            char cCharAt = str.charAt(length);
            if (cCharAt == '.' && !z10) {
                return length;
            }
            if (cCharAt == '`') {
                z10 = !z10;
            } else if (cCharAt == '\\') {
                length--;
            }
            length--;
        }
        return -1;
    }

    private static final List i(d dVar) {
        if (dVar.e()) {
            return new ArrayList();
        }
        List listI = i(dVar.g());
        listI.add(dVar.j());
        return listI;
    }

    public final String a() {
        return this.f13833a;
    }

    public final d b(f fVar) {
        String strF;
        n.g(fVar, "name");
        if (e()) {
            strF = fVar.f();
        } else {
            strF = this.f13833a + '.' + fVar.f();
        }
        n.d(strF);
        return new d(strF, this, fVar);
    }

    public final boolean e() {
        return this.f13833a.length() == 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && n.c(this.f13833a, ((d) obj).f13833a);
    }

    public final boolean f() {
        return this.f13834b != null || q.f0(a(), '<', 0, false, 6, null) < 0;
    }

    public final d g() {
        d dVar = this.f13835c;
        if (dVar != null) {
            return dVar;
        }
        if (e()) {
            throw new IllegalStateException("root");
        }
        c();
        d dVar2 = this.f13835c;
        n.d(dVar2);
        return dVar2;
    }

    public final List h() {
        return i(this);
    }

    public int hashCode() {
        return this.f13833a.hashCode();
    }

    public final f j() {
        f fVar = this.f13836d;
        if (fVar != null) {
            return fVar;
        }
        if (e()) {
            throw new IllegalStateException("root");
        }
        c();
        f fVar2 = this.f13836d;
        n.d(fVar2);
        return fVar2;
    }

    public final f k() {
        return e() ? f13831f : j();
    }

    public final boolean l(f fVar) {
        n.g(fVar, "segment");
        if (e()) {
            return false;
        }
        int iF0 = q.f0(this.f13833a, '.', 0, false, 6, null);
        if (iF0 == -1) {
            iF0 = this.f13833a.length();
        }
        int i10 = iF0;
        String strF = fVar.f();
        n.f(strF, "asString(...)");
        return i10 == strF.length() && q.C(this.f13833a, 0, strF, 0, i10, false, 16, null);
    }

    public final c m() {
        c cVar = this.f13834b;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c(this);
        this.f13834b = cVar2;
        return cVar2;
    }

    public String toString() {
        if (!e()) {
            return this.f13833a;
        }
        String strF = f13831f.f();
        n.f(strF, "asString(...)");
        return strF;
    }

    public d(String str, c cVar) {
        n.g(str, "fqName");
        n.g(cVar, "safe");
        this.f13833a = str;
        this.f13834b = cVar;
    }

    public d(String str) {
        n.g(str, "fqName");
        this.f13833a = str;
    }

    private d(String str, d dVar, f fVar) {
        this.f13833a = str;
        this.f13835c = dVar;
        this.f13836d = fVar;
    }
}
