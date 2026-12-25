package p006a5;

import Ma.j;
import Ma.m;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p132j4.p;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f19942e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Lazy f19943f = j.a(m.SYNCHRONIZED, new p012ab.a() { // from class: a5.d
        @Override // p012ab.a
        public final Object invoke() {
            return e.f();
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f19945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p006a5.a f19946c = new p006a5.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f19947d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int e(int i10, InputStream inputStream, byte[] bArr) throws IOException {
            if (bArr.length < i10) {
                throw new IllegalStateException("Check failed.");
            }
            if (!inputStream.markSupported()) {
                return p132j4.a.b(inputStream, bArr, 0, i10);
            }
            try {
                inputStream.mark(i10);
                return p132j4.a.b(inputStream, bArr, 0, i10);
            } finally {
                inputStream.reset();
            }
        }

        public final c b(InputStream inputStream) {
            n.g(inputStream, "is");
            return d().c(inputStream);
        }

        public final c c(InputStream inputStream) {
            n.g(inputStream, "is");
            try {
                return b(inputStream);
            } catch (IOException e10) {
                throw p.a(e10);
            }
        }

        public final e d() {
            return (e) e.f19943f.getValue();
        }

        private a() {
        }
    }

    private e() {
        h();
    }

    public static final c d(InputStream inputStream) {
        return f19942e.c(inputStream);
    }

    public static final e e() {
        return f19942e.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e f() {
        return new e();
    }

    private final void h() {
        this.f19944a = this.f19946c.b();
        List list = this.f19945b;
        if (list != null) {
            n.d(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f19944a = Math.max(this.f19944a, ((c.b) it.next()).b());
            }
        }
    }

    public final c c(InputStream inputStream) throws IOException {
        n.g(inputStream, "is");
        int i10 = this.f19944a;
        byte[] bArr = new byte[i10];
        int iE = f19942e.e(i10, inputStream, bArr);
        c cVarA = this.f19946c.a(bArr, iE);
        if (n.c(cVarA, b.f19935n) && !this.f19947d) {
            cVarA = c.f19939d;
        }
        if (cVarA != c.f19939d) {
            return cVarA;
        }
        List list = this.f19945b;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c cVarA2 = ((c.b) it.next()).a(bArr, iE);
                if (cVarA2 != c.f19939d) {
                    return cVarA2;
                }
            }
        }
        return c.f19939d;
    }

    public final e g(boolean z10) {
        this.f19947d = z10;
        return this;
    }
}
