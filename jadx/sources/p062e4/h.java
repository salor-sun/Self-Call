package p062e4;

import java.io.File;
import java.io.IOException;
import java.util.Collection;
import p118i4.c;
import p132j4.k;
import p132j4.n;

/* JADX INFO: loaded from: classes.dex */
public class h implements f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Class f34564f = h.class;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f34565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f34566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f34567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p048d4.a f34568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    volatile a f34569e = new a(null, null);

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f f34570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final File f34571b;

        a(File file, f fVar) {
            this.f34570a = fVar;
            this.f34571b = file;
        }
    }

    public h(int i10, n nVar, String str, p048d4.a aVar) {
        this.f34565a = i10;
        this.f34568d = aVar;
        this.f34566b = nVar;
        this.f34567c = str;
    }

    private void b() throws c.a {
        File file = new File((File) this.f34566b.get(), this.f34567c);
        a(file);
        this.f34569e = new a(file, new p062e4.a(file, this.f34565a, this.f34568d));
    }

    private boolean e() {
        File file;
        a aVar = this.f34569e;
        return aVar.f34570a == null || (file = aVar.f34571b) == null || !file.exists();
    }

    @Override // p062e4.f
    public boolean A(String str, Object obj) {
        return d().A(str, obj);
    }

    @Override // p062e4.f
    public long B(f.a aVar) {
        return d().B(aVar);
    }

    @Override // p062e4.f
    public p033c4.a C(String str, Object obj) {
        return d().C(str, obj);
    }

    @Override // p062e4.f
    public Collection D() {
        return d().D();
    }

    void a(File file) throws c.a {
        try {
            c.a(file);
            p146k4.a.a(f34564f, "Created cache directory %s", file.getAbsolutePath());
        } catch (c.a e10) {
            this.f34568d.a(p048d4.a.EnumC0449a.WRITE_CREATE_DIR, f34564f, "createRootDirectoryIfNecessary", e10);
            throw e10;
        }
    }

    void c() {
        if (this.f34569e.f34570a == null || this.f34569e.f34571b == null) {
            return;
        }
        p118i4.a.b(this.f34569e.f34571b);
    }

    synchronized f d() {
        try {
            if (e()) {
                c();
                b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return (f) k.g(this.f34569e.f34570a);
    }

    @Override // p062e4.f
    public long remove(String str) {
        return d().remove(str);
    }

    @Override // p062e4.f
    public boolean v() {
        try {
            return d().v();
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // p062e4.f
    public void w() {
        d().w();
    }

    @Override // p062e4.f
    public void x() {
        try {
            d().x();
        } catch (IOException e10) {
            p146k4.a.j(f34564f, "purgeUnexpectedResources", e10);
        }
    }

    @Override // p062e4.f
    public boolean y(String str, Object obj) {
        return d().y(str, obj);
    }

    @Override // p062e4.f
    public f.b z(String str, Object obj) {
        return d().z(str, obj);
    }
}
