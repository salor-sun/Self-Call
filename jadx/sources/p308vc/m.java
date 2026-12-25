package p308vc;

import Na.AbstractC1181b;
import Na.AbstractC1183d;
import Na.AbstractC1199u;
import java.util.Iterator;
import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p111hb.f;
import p294uc.l;

/* JADX INFO: loaded from: classes2.dex */
final class m implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matcher f44840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f44841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f44842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f44843d;

    public static final class a extends AbstractC1183d {
        a() {
        }

        @Override // Na.AbstractC1181b
        public int b() {
            return m.this.d().groupCount() + 1;
        }

        @Override // Na.AbstractC1181b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof String) {
                return o((String) obj);
            }
            return false;
        }

        @Override // Na.AbstractC1183d, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof String) {
                return q((String) obj);
            }
            return -1;
        }

        @Override // Na.AbstractC1183d, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof String) {
                return r((String) obj);
            }
            return -1;
        }

        public /* bridge */ boolean o(String str) {
            return super.contains(str);
        }

        @Override // Na.AbstractC1183d, java.util.List
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public String get(int i10) {
            String strGroup = m.this.d().group(i10);
            return strGroup == null ? "" : strGroup;
        }

        public /* bridge */ int q(String str) {
            return super.indexOf(str);
        }

        public /* bridge */ int r(String str) {
            return super.lastIndexOf(str);
        }
    }

    public static final class b extends AbstractC1181b implements k {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j r(b bVar, int i10) {
            return bVar.q(i10);
        }

        @Override // Na.AbstractC1181b
        public int b() {
            return m.this.d().groupCount() + 1;
        }

        @Override // Na.AbstractC1181b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof j) {
                return p((j) obj);
            }
            return false;
        }

        @Override // Na.AbstractC1181b, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return l.J(AbstractC1199u.Z(AbstractC1199u.m(this)), new Function1() { // from class: vc.n
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj) {
                    return m.b.r(this.f44846q, ((Integer) obj).intValue());
                }
            }).iterator();
        }

        public /* bridge */ boolean p(j jVar) {
            return super.contains(jVar);
        }

        public j q(int i10) {
            f fVarF = p.f(m.this.d(), i10);
            if (fVarF.x().intValue() < 0) {
                return null;
            }
            String strGroup = m.this.d().group(i10);
            n.f(strGroup, "group(...)");
            return new j(strGroup, fVarF);
        }
    }

    public m(Matcher matcher, CharSequence charSequence) {
        n.g(matcher, "matcher");
        n.g(charSequence, "input");
        this.f44840a = matcher;
        this.f44841b = charSequence;
        this.f44842c = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MatchResult d() {
        return this.f44840a;
    }

    @Override // p308vc.l
    public l.b a() {
        return l.a.a(this);
    }

    @Override // p308vc.l
    public List b() {
        if (this.f44843d == null) {
            this.f44843d = new a();
        }
        List list = this.f44843d;
        n.d(list);
        return list;
    }
}
