package Xc;

import Ma.v;
import Na.AbstractC1199u;
import Wc.AbstractC1578m;
import Wc.AbstractC1580o;
import Wc.C1579n;
import Wc.K;
import Wc.Q;
import Wc.Y;
import Wc.a0;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p026bb.p;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends AbstractC1580o {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final a f18730h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Q f18731i = Q.a.e(Q.f18287r, "/", false, 1, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ClassLoader f18732e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AbstractC1580o f18733f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Lazy f18734g;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean c(Q q10) {
            return !q.w(q10.j(), ".class", true);
        }

        public final Q b() {
            return h.f18731i;
        }

        public final Q d(Q q10, Q q11) {
            n.g(q10, "<this>");
            n.g(q11, "base");
            return b().p(q.G(q.z0(q10.toString(), q11.toString()), '\\', '/', false, 4, null));
        }

        private a() {
        }
    }

    static final class b extends p implements p012ab.a {
        b() {
            super(0);
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List invoke() {
            h hVar = h.this;
            return hVar.x(hVar.f18732e);
        }
    }

    static final class c extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final c f18736r = new c();

        c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean c(i iVar) {
            n.g(iVar, "entry");
            return Boolean.valueOf(h.f18730h.c(iVar.b()));
        }
    }

    public /* synthetic */ h(ClassLoader classLoader, boolean z10, AbstractC1580o abstractC1580o, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(classLoader, z10, (i10 & 4) != 0 ? AbstractC1580o.f18387b : abstractC1580o);
    }

    private final String A(Q q10) {
        return v(q10).n(f18731i).toString();
    }

    private final Q v(Q q10) {
        return f18731i.o(q10, true);
    }

    private final List w() {
        return (List) this.f18734g.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List x(ClassLoader classLoader) throws IOException {
        Enumeration<URL> resources = classLoader.getResources("");
        n.f(resources, "getResources(...)");
        ArrayList<URL> list = Collections.list(resources);
        n.f(list, "list(...)");
        ArrayList arrayList = new ArrayList();
        for (URL url : list) {
            n.d(url);
            Pair pairY = y(url);
            if (pairY != null) {
                arrayList.add(pairY);
            }
        }
        Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
        n.f(resources2, "getResources(...)");
        ArrayList<URL> list2 = Collections.list(resources2);
        n.f(list2, "list(...)");
        ArrayList arrayList2 = new ArrayList();
        for (URL url2 : list2) {
            n.d(url2);
            Pair pairZ = z(url2);
            if (pairZ != null) {
                arrayList2.add(pairZ);
            }
        }
        return AbstractC1199u.F0(arrayList, arrayList2);
    }

    private final Pair y(URL url) {
        if (n.c(url.getProtocol(), "file")) {
            return v.a(this.f18733f, Q.a.d(Q.f18287r, new File(url.toURI()), false, 1, null));
        }
        return null;
    }

    private final Pair z(URL url) {
        int iM0;
        String string = url.toString();
        n.f(string, "toString(...)");
        if (!q.N(string, "jar:file:", false, 2, null) || (iM0 = q.m0(string, "!", 0, false, 6, null)) == -1) {
            return null;
        }
        Q.a aVar = Q.f18287r;
        String strSubstring = string.substring(4, iM0);
        n.f(strSubstring, "substring(...)");
        return v.a(j.f(Q.a.d(aVar, new File(URI.create(strSubstring)), false, 1, null), this.f18733f, c.f18736r), f18731i);
    }

    @Override // Wc.AbstractC1580o
    public Y b(Q q10, boolean z10) throws IOException {
        n.g(q10, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // Wc.AbstractC1580o
    public void c(Q q10, Q q11) throws IOException {
        n.g(q10, "source");
        n.g(q11, "target");
        throw new IOException(this + " is read-only");
    }

    @Override // Wc.AbstractC1580o
    public void g(Q q10, boolean z10) throws IOException {
        n.g(q10, "dir");
        throw new IOException(this + " is read-only");
    }

    @Override // Wc.AbstractC1580o
    public void i(Q q10, boolean z10) throws IOException {
        n.g(q10, "path");
        throw new IOException(this + " is read-only");
    }

    @Override // Wc.AbstractC1580o
    public List k(Q q10) throws FileNotFoundException {
        n.g(q10, "dir");
        String strA = A(q10);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z10 = false;
        for (Pair pair : w()) {
            AbstractC1580o abstractC1580o = (AbstractC1580o) pair.getFirst();
            Q q11 = (Q) pair.getSecond();
            try {
                List listK = abstractC1580o.k(q11.p(strA));
                ArrayList arrayList = new ArrayList();
                for (Object obj : listK) {
                    if (f18730h.c((Q) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(f18730h.d((Q) it.next(), q11));
                }
                AbstractC1199u.B(linkedHashSet, arrayList2);
                z10 = true;
            } catch (IOException unused) {
            }
        }
        if (z10) {
            return AbstractC1199u.U0(linkedHashSet);
        }
        throw new FileNotFoundException("file not found: " + q10);
    }

    @Override // Wc.AbstractC1580o
    public C1579n m(Q q10) {
        n.g(q10, "path");
        if (!f18730h.c(q10)) {
            return null;
        }
        String strA = A(q10);
        for (Pair pair : w()) {
            C1579n c1579nM = ((AbstractC1580o) pair.getFirst()).m(((Q) pair.getSecond()).p(strA));
            if (c1579nM != null) {
                return c1579nM;
            }
        }
        return null;
    }

    @Override // Wc.AbstractC1580o
    public AbstractC1578m n(Q q10) throws FileNotFoundException {
        n.g(q10, "file");
        if (!f18730h.c(q10)) {
            throw new FileNotFoundException("file not found: " + q10);
        }
        String strA = A(q10);
        for (Pair pair : w()) {
            try {
                return ((AbstractC1580o) pair.getFirst()).n(((Q) pair.getSecond()).p(strA));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException("file not found: " + q10);
    }

    @Override // Wc.AbstractC1580o
    public Y p(Q q10, boolean z10) throws IOException {
        n.g(q10, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // Wc.AbstractC1580o
    public a0 q(Q q10) throws IOException {
        n.g(q10, "file");
        if (!f18730h.c(q10)) {
            throw new FileNotFoundException("file not found: " + q10);
        }
        Q q11 = f18731i;
        URL resource = this.f18732e.getResource(Q.q(q11, q10, false, 2, null).n(q11).toString());
        if (resource == null) {
            throw new FileNotFoundException("file not found: " + q10);
        }
        URLConnection uRLConnectionOpenConnection = resource.openConnection();
        if (uRLConnectionOpenConnection instanceof JarURLConnection) {
            ((JarURLConnection) uRLConnectionOpenConnection).setUseCaches(false);
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        n.f(inputStream, "getInputStream(...)");
        return K.l(inputStream);
    }

    public h(ClassLoader classLoader, boolean z10, AbstractC1580o abstractC1580o) {
        n.g(classLoader, "classLoader");
        n.g(abstractC1580o, "systemFileSystem");
        this.f18732e = classLoader;
        this.f18733f = abstractC1580o;
        this.f18734g = Ma.j.b(new b());
        if (z10) {
            w().size();
        }
    }
}
