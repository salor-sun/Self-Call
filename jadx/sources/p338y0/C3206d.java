package p338y0;

import Na.AbstractC1199u;
import P.i;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p225q.AbstractC2868m;
import p225q.E;

/* JADX INFO: renamed from: y0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3206d implements CharSequence {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final c f45583u = new c(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final i f45584v = z0.L0();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f45585q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f45586r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List f45587s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final List f45588t;

    /* JADX INFO: renamed from: y0.d$a */
    public interface a {
    }

    /* JADX INFO: renamed from: y0.d$c */
    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    /* JADX INFO: renamed from: y0.d$e */
    public static final class e implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Pa.a.d(Integer.valueOf(((C0618d) obj).h()), Integer.valueOf(((C0618d) obj2).h()));
        }
    }

    public C3206d(List list, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.f45585q = list;
        this.f45586r = str;
        if (list != null) {
            int size = list.size();
            arrayList = null;
            arrayList2 = null;
            for (int i10 = 0; i10 < size; i10++) {
                C0618d c0618d = (C0618d) list.get(i10);
                if (c0618d.g() instanceof H0) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    n.e(c0618d, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle>");
                    arrayList.add(c0618d);
                } else if (c0618d.g() instanceof A) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    n.e(c0618d, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.ParagraphStyle>");
                    arrayList2.add(c0618d);
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        this.f45587s = arrayList;
        this.f45588t = arrayList2;
        List listN0 = arrayList2 != null ? AbstractC1199u.N0(arrayList2, new e()) : null;
        if (listN0 == null || listN0.isEmpty()) {
            return;
        }
        E eB = AbstractC2868m.b(((C0618d) AbstractC1199u.j0(listN0)).f());
        int size2 = listN0.size();
        for (int i11 = 1; i11 < size2; i11++) {
            C0618d c0618d2 = (C0618d) listN0.get(i11);
            while (eB.f41776b != 0) {
                int iE = eB.e();
                if (c0618d2.h() < iE) {
                    if (!(c0618d2.f() <= iE)) {
                        D0.a.a("Paragraph overlap not allowed, end " + c0618d2.f() + " should be less than or equal to " + iE);
                        break;
                    }
                    break;
                }
                eB.j(eB.f41776b - 1);
            }
            eB.f(c0618d2.f());
        }
    }

    public final C3206d a(Function1 function1) {
        b bVar = new b(this);
        bVar.f(function1);
        return bVar.h();
    }

    public char b(int i10) {
        return this.f45586r.charAt(i10);
    }

    public final List c() {
        return this.f45585q;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i10) {
        return b(i10);
    }

    public int d() {
        return this.f45586r.length();
    }

    public final List e(int i10, int i11) {
        List listL;
        List list = this.f45585q;
        if (list != null) {
            listL = new ArrayList(list.size());
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                Object obj = list.get(i12);
                C0618d c0618d = (C0618d) obj;
                if ((c0618d.g() instanceof AbstractC3216i) && AbstractC3210f.i(i10, i11, c0618d.h(), c0618d.f())) {
                    listL.add(obj);
                }
            }
        } else {
            listL = AbstractC1199u.l();
        }
        n.e(listL, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.LinkAnnotation>>");
        return listL;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3206d)) {
            return false;
        }
        C3206d c3206d = (C3206d) obj;
        return n.c(this.f45586r, c3206d.f45586r) && n.c(this.f45585q, c3206d.f45585q);
    }

    public final List f() {
        return this.f45588t;
    }

    public final List g() {
        return this.f45587s;
    }

    public final List h(String str, int i10, int i11) {
        List list = this.f45585q;
        if (list == null) {
            return AbstractC1199u.l();
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            C0618d c0618d = (C0618d) list.get(i12);
            if ((c0618d.g() instanceof K0) && n.c(str, c0618d.i()) && AbstractC3210f.i(i10, i11, c0618d.h(), c0618d.f())) {
                arrayList.add(L0.a(c0618d));
            }
        }
        return arrayList;
    }

    public int hashCode() {
        int iHashCode = this.f45586r.hashCode() * 31;
        List list = this.f45585q;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String i() {
        return this.f45586r;
    }

    public final List j(int i10, int i11) {
        List listL;
        List list = this.f45585q;
        if (list != null) {
            listL = new ArrayList(list.size());
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                Object obj = list.get(i12);
                C0618d c0618d = (C0618d) obj;
                if ((c0618d.g() instanceof T0) && AbstractC3210f.i(i10, i11, c0618d.h(), c0618d.f())) {
                    listL.add(obj);
                }
            }
        } else {
            listL = AbstractC1199u.l();
        }
        n.e(listL, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.TtsAnnotation>>");
        return listL;
    }

    public final List k(int i10, int i11) {
        List listL;
        List list = this.f45585q;
        if (list != null) {
            listL = new ArrayList(list.size());
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                Object obj = list.get(i12);
                C0618d c0618d = (C0618d) obj;
                if ((c0618d.g() instanceof U0) && AbstractC3210f.i(i10, i11, c0618d.h(), c0618d.f())) {
                    listL.add(obj);
                }
            }
        } else {
            listL = AbstractC1199u.l();
        }
        n.e(listL, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.UrlAnnotation>>");
        return listL;
    }

    public final boolean l(C3206d c3206d) {
        return n.c(this.f45585q, c3206d.f45585q);
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return d();
    }

    public final boolean m(int i10, int i11) {
        List list = this.f45585q;
        if (list != null) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                C0618d c0618d = (C0618d) list.get(i12);
                if ((c0618d.g() instanceof AbstractC3216i) && AbstractC3210f.i(i10, i11, c0618d.h(), c0618d.f())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean n(String str, int i10, int i11) {
        List list = this.f45585q;
        if (list != null) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                C0618d c0618d = (C0618d) list.get(i12);
                if ((c0618d.g() instanceof K0) && n.c(str, c0618d.i()) && AbstractC3210f.i(i10, i11, c0618d.h(), c0618d.f())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final C3206d o(Function1 function1) {
        b bVar = new b(this);
        bVar.g(function1);
        return bVar.h();
    }

    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public C3206d subSequence(int i10, int i11) {
        if (!(i10 <= i11)) {
            D0.a.a("start (" + i10 + ") should be less or equal to end (" + i11 + ')');
        }
        if (i10 == 0 && i11 == this.f45586r.length()) {
            return this;
        }
        String strSubstring = this.f45586r.substring(i10, i11);
        n.f(strSubstring, "substring(...)");
        return new C3206d(AbstractC3210f.f(this.f45585q, i10, i11), strSubstring);
    }

    public final C3206d q(long j10) {
        return subSequence(P0.j(j10), P0.i(j10));
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f45586r;
    }

    /* JADX INFO: renamed from: y0.d$d, reason: collision with other inner class name */
    public static final class C0618d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f45600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f45601b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f45602c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f45603d;

        public C0618d(Object obj, int i10, int i11, String str) {
            this.f45600a = obj;
            this.f45601b = i10;
            this.f45602c = i11;
            this.f45603d = str;
            if (i10 <= i11) {
                return;
            }
            D0.a.a("Reversed range is not supported");
        }

        public static /* synthetic */ C0618d e(C0618d c0618d, Object obj, int i10, int i11, String str, int i12, Object obj2) {
            if ((i12 & 1) != 0) {
                obj = c0618d.f45600a;
            }
            if ((i12 & 2) != 0) {
                i10 = c0618d.f45601b;
            }
            if ((i12 & 4) != 0) {
                i11 = c0618d.f45602c;
            }
            if ((i12 & 8) != 0) {
                str = c0618d.f45603d;
            }
            return c0618d.d(obj, i10, i11, str);
        }

        public final Object a() {
            return this.f45600a;
        }

        public final int b() {
            return this.f45601b;
        }

        public final int c() {
            return this.f45602c;
        }

        public final C0618d d(Object obj, int i10, int i11, String str) {
            return new C0618d(obj, i10, i11, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0618d)) {
                return false;
            }
            C0618d c0618d = (C0618d) obj;
            return n.c(this.f45600a, c0618d.f45600a) && this.f45601b == c0618d.f45601b && this.f45602c == c0618d.f45602c && n.c(this.f45603d, c0618d.f45603d);
        }

        public final int f() {
            return this.f45602c;
        }

        public final Object g() {
            return this.f45600a;
        }

        public final int h() {
            return this.f45601b;
        }

        public int hashCode() {
            Object obj = this.f45600a;
            return ((((((obj == null ? 0 : obj.hashCode()) * 31) + Integer.hashCode(this.f45601b)) * 31) + Integer.hashCode(this.f45602c)) * 31) + this.f45603d.hashCode();
        }

        public final String i() {
            return this.f45603d;
        }

        public String toString() {
            return "Range(item=" + this.f45600a + ", start=" + this.f45601b + ", end=" + this.f45602c + ", tag=" + this.f45603d + ')';
        }

        public C0618d(Object obj, int i10, int i11) {
            this(obj, i10, i11, "");
        }
    }

    /* JADX INFO: renamed from: y0.d$b */
    public static final class b implements Appendable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final StringBuilder f45589q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final List f45590r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final List f45591s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final a f45592t;

        /* JADX INFO: renamed from: y0.d$b$a */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final b f45593a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final List f45594b = new ArrayList();

            public a(b bVar) {
                this.f45593a = bVar;
            }
        }

        /* JADX INFO: renamed from: y0.d$b$b, reason: collision with other inner class name */
        private static final class C0617b {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public static final a f45595e = new a(null);

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Object f45596a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final int f45597b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f45598c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final String f45599d;

            /* JADX INFO: renamed from: y0.d$b$b$a */
            public static final class a {
                public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final C0617b a(C0618d c0618d) {
                    return new C0617b(c0618d.g(), c0618d.h(), c0618d.f(), c0618d.i());
                }

                private a() {
                }
            }

            public C0617b(Object obj, int i10, int i11, String str) {
                this.f45596a = obj;
                this.f45597b = i10;
                this.f45598c = i11;
                this.f45599d = str;
            }

            public static /* synthetic */ C0618d b(C0617b c0617b, int i10, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    i10 = Integer.MIN_VALUE;
                }
                return c0617b.a(i10);
            }

            public final C0618d a(int i10) {
                int i11 = this.f45598c;
                if (i11 != Integer.MIN_VALUE) {
                    i10 = i11;
                }
                if (!(i10 != Integer.MIN_VALUE)) {
                    D0.a.c("Item.end should be set first");
                }
                return new C0618d(this.f45596a, this.f45597b, i10, this.f45599d);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0617b)) {
                    return false;
                }
                C0617b c0617b = (C0617b) obj;
                return n.c(this.f45596a, c0617b.f45596a) && this.f45597b == c0617b.f45597b && this.f45598c == c0617b.f45598c && n.c(this.f45599d, c0617b.f45599d);
            }

            public int hashCode() {
                Object obj = this.f45596a;
                return ((((((obj == null ? 0 : obj.hashCode()) * 31) + Integer.hashCode(this.f45597b)) * 31) + Integer.hashCode(this.f45598c)) * 31) + this.f45599d.hashCode();
            }

            public String toString() {
                return "MutableRange(item=" + this.f45596a + ", start=" + this.f45597b + ", end=" + this.f45598c + ", tag=" + this.f45599d + ')';
            }
        }

        public b(int i10) {
            this.f45589q = new StringBuilder(i10);
            this.f45590r = new ArrayList();
            this.f45591s = new ArrayList();
            this.f45592t = new a(this);
        }

        @Override // java.lang.Appendable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b append(char c10) {
            this.f45589q.append(c10);
            return this;
        }

        @Override // java.lang.Appendable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b append(CharSequence charSequence) {
            if (charSequence instanceof C3206d) {
                d((C3206d) charSequence);
                return this;
            }
            this.f45589q.append(charSequence);
            return this;
        }

        @Override // java.lang.Appendable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public b append(CharSequence charSequence, int i10, int i11) {
            if (charSequence instanceof C3206d) {
                e((C3206d) charSequence, i10, i11);
                return this;
            }
            this.f45589q.append(charSequence, i10, i11);
            return this;
        }

        public final void d(C3206d c3206d) {
            int length = this.f45589q.length();
            this.f45589q.append(c3206d.i());
            List listC = c3206d.c();
            if (listC != null) {
                int size = listC.size();
                for (int i10 = 0; i10 < size; i10++) {
                    C0618d c0618d = (C0618d) listC.get(i10);
                    this.f45591s.add(new C0617b(c0618d.g(), c0618d.h() + length, c0618d.f() + length, c0618d.i()));
                }
            }
        }

        public final void e(C3206d c3206d, int i10, int i11) {
            int length = this.f45589q.length();
            this.f45589q.append((CharSequence) c3206d.i(), i10, i11);
            List listH = AbstractC3210f.h(c3206d, i10, i11, null, 4, null);
            if (listH != null) {
                int size = listH.size();
                for (int i12 = 0; i12 < size; i12++) {
                    C0618d c0618d = (C0618d) listH.get(i12);
                    this.f45591s.add(new C0617b(c0618d.g(), c0618d.h() + length, c0618d.f() + length, c0618d.i()));
                }
            }
        }

        public final void f(Function1 function1) {
            List list = this.f45591s;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                List list2 = (List) function1.c(C0617b.b((C0617b) list.get(i10), 0, 1, null));
                ArrayList arrayList2 = new ArrayList(list2.size());
                int size2 = list2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    arrayList2.add(C0617b.f45595e.a((C0618d) list2.get(i11)));
                }
                AbstractC1199u.B(arrayList, arrayList2);
            }
            this.f45591s.clear();
            this.f45591s.addAll(arrayList);
        }

        public final void g(Function1 function1) {
            int size = this.f45591s.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f45591s.set(i10, C0617b.f45595e.a((C0618d) function1.c(C0617b.b((C0617b) this.f45591s.get(i10), 0, 1, null))));
            }
        }

        public final C3206d h() {
            String string = this.f45589q.toString();
            List list = this.f45591s;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(((C0617b) list.get(i10)).a(this.f45589q.length()));
            }
            return new C3206d(string, arrayList);
        }

        public /* synthetic */ b(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 16 : i10);
        }

        public b(C3206d c3206d) {
            this(0, 1, null);
            d(c3206d);
        }
    }

    public /* synthetic */ C3206d(String str, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? AbstractC1199u.l() : list, (i10 & 4) != 0 ? AbstractC1199u.l() : list2);
    }

    public C3206d(String str, List list, List list2) {
        this(AbstractC3210f.e(list, list2), str);
    }

    public /* synthetic */ C3206d(String str, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? AbstractC1199u.l() : list);
    }

    public C3206d(String str, List list) {
        this(list.isEmpty() ? null : list, str);
    }
}
