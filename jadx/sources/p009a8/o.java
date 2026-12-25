package p009a8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p009a8.c f19975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f19976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f19977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f19978d;

    class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p009a8.c f19979a;

        /* JADX INFO: renamed from: a8.o$a$a, reason: collision with other inner class name */
        class C0289a extends b {
            C0289a(o oVar, CharSequence charSequence) {
                super(oVar, charSequence);
            }

            @Override // a8.o.b
            int f(int i10) {
                return i10 + 1;
            }

            @Override // a8.o.b
            int h(int i10) {
                return a.this.f19979a.c(this.f19981s, i10);
            }
        }

        a(p009a8.c cVar) {
            this.f19979a = cVar;
        }

        @Override // a8.o.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a(o oVar, CharSequence charSequence) {
            return new C0289a(oVar, charSequence);
        }
    }

    private static abstract class b extends p009a8.a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final CharSequence f19981s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final p009a8.c f19982t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final boolean f19983u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f19984v = 0;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f19985w;

        protected b(o oVar, CharSequence charSequence) {
            this.f19982t = oVar.f19975a;
            this.f19983u = oVar.f19976b;
            this.f19985w = oVar.f19978d;
            this.f19981s = charSequence;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p009a8.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public String a() {
            int i10 = this.f19984v;
            while (true) {
                int i11 = this.f19984v;
                if (i11 == -1) {
                    return (String) b();
                }
                int iH = h(i11);
                if (iH == -1) {
                    iH = this.f19981s.length();
                    this.f19984v = -1;
                } else {
                    this.f19984v = f(iH);
                }
                int i12 = this.f19984v;
                if (i12 == i10) {
                    int i13 = i12 + 1;
                    this.f19984v = i13;
                    if (i13 > this.f19981s.length()) {
                        this.f19984v = -1;
                    }
                } else {
                    while (i10 < iH && this.f19982t.e(this.f19981s.charAt(i10))) {
                        i10++;
                    }
                    while (iH > i10 && this.f19982t.e(this.f19981s.charAt(iH - 1))) {
                        iH--;
                    }
                    if (!this.f19983u || i10 != iH) {
                        int i14 = this.f19985w;
                        if (i14 == 1) {
                            iH = this.f19981s.length();
                            this.f19984v = -1;
                            while (iH > i10 && this.f19982t.e(this.f19981s.charAt(iH - 1))) {
                                iH--;
                            }
                        } else {
                            this.f19985w = i14 - 1;
                        }
                        return this.f19981s.subSequence(i10, iH).toString();
                    }
                    i10 = this.f19984v;
                }
            }
        }

        abstract int f(int i10);

        abstract int h(int i10);
    }

    private interface c {
        Iterator a(o oVar, CharSequence charSequence);
    }

    private o(c cVar) {
        this(cVar, false, p009a8.c.f(), Integer.MAX_VALUE);
    }

    public static o d(char c10) {
        return e(p009a8.c.d(c10));
    }

    public static o e(p009a8.c cVar) {
        l.j(cVar);
        return new o(new a(cVar));
    }

    private Iterator g(CharSequence charSequence) {
        return this.f19977c.a(this, charSequence);
    }

    public List f(CharSequence charSequence) {
        l.j(charSequence);
        Iterator itG = g(charSequence);
        ArrayList arrayList = new ArrayList();
        while (itG.hasNext()) {
            arrayList.add((String) itG.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    private o(c cVar, boolean z10, p009a8.c cVar2, int i10) {
        this.f19977c = cVar;
        this.f19976b = z10;
        this.f19975a = cVar2;
        this.f19978d = i10;
    }
}
