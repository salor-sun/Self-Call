package p062e4;

import android.os.Environment;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p048d4.j;
import p132j4.k;

/* JADX INFO: loaded from: classes.dex */
public class a implements p062e4.f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Class f34491f = a.class;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final long f34492g = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f34493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f34494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f34495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p048d4.a f34496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p230q4.a f34497e;

    /* JADX INFO: renamed from: e4.a$a, reason: collision with other inner class name */
    private class C0454a implements p118i4.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f34498a;

        @Override // p118i4.b
        public void b(File file) {
            c cVarM = a.this.m(file);
            if (cVarM == null || cVarM.f34504a != ".cnt") {
                return;
            }
            this.f34498a.add(new b(cVarM.f34505b, file));
        }

        public List d() {
            return Collections.unmodifiableList(this.f34498a);
        }

        private C0454a() {
            this.f34498a = new ArrayList();
        }

        @Override // p118i4.b
        public void a(File file) {
        }

        @Override // p118i4.b
        public void c(File file) {
        }
    }

    static class b implements e4.f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f34500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p033c4.b f34501b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f34502c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f34503d;

        @Override // e4.f.a
        public long a() {
            if (this.f34502c < 0) {
                this.f34502c = this.f34501b.size();
            }
            return this.f34502c;
        }

        @Override // e4.f.a
        public long b() {
            if (this.f34503d < 0) {
                this.f34503d = this.f34501b.d().lastModified();
            }
            return this.f34503d;
        }

        public p033c4.b c() {
            return this.f34501b;
        }

        @Override // e4.f.a
        public String getId() {
            return this.f34500a;
        }

        private b(String str, File file) {
            k.g(file);
            this.f34500a = (String) k.g(str);
            this.f34501b = p033c4.b.b(file);
            this.f34502c = -1L;
            this.f34503d = -1L;
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f34504a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f34505b;

        public static c b(File file) {
            String strK;
            String name = file.getName();
            int iLastIndexOf = name.lastIndexOf(46);
            if (iLastIndexOf <= 0 || (strK = a.k(name.substring(iLastIndexOf))) == null) {
                return null;
            }
            String strSubstring = name.substring(0, iLastIndexOf);
            if (strK.equals(".tmp")) {
                int iLastIndexOf2 = strSubstring.lastIndexOf(46);
                if (iLastIndexOf2 <= 0) {
                    return null;
                }
                strSubstring = strSubstring.substring(0, iLastIndexOf2);
            }
            return new c(strK, strSubstring);
        }

        public File a(File file) {
            return File.createTempFile(this.f34505b + ".", ".tmp", file);
        }

        public String c(String str) {
            return str + File.separator + this.f34505b + this.f34504a;
        }

        public String toString() {
            return this.f34504a + "(" + this.f34505b + ")";
        }

        private c(String str, String str2) {
            this.f34504a = str;
            this.f34505b = str2;
        }
    }

    private static class d extends IOException {
        public d(long j10, long j11) {
            super("File was not written completely. Expected: " + j10 + ", found: " + j11);
        }
    }

    class e implements e4.f.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f34506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final File f34507b;

        public e(String str, File file) {
            this.f34506a = str;
            this.f34507b = file;
        }

        public p033c4.a a(Object obj, long j10) throws i4.c.d {
            p048d4.a.EnumC0449a enumC0449a;
            File fileI = a.this.i(this.f34506a);
            try {
                p118i4.c.b(this.f34507b, fileI);
                if (fileI.exists()) {
                    fileI.setLastModified(j10);
                }
                return p033c4.b.b(fileI);
            } catch (i4.c.d e10) {
                Throwable cause = e10.getCause();
                if (cause == null) {
                    enumC0449a = p048d4.a.EnumC0449a.WRITE_RENAME_FILE_OTHER;
                } else if (cause instanceof p118i4.c.C0488c) {
                    enumC0449a = p048d4.a.EnumC0449a.WRITE_RENAME_FILE_TEMPFILE_PARENT_NOT_FOUND;
                } else {
                    enumC0449a = cause instanceof FileNotFoundException ? p048d4.a.EnumC0449a.WRITE_RENAME_FILE_TEMPFILE_NOT_FOUND : p048d4.a.EnumC0449a.WRITE_RENAME_FILE_OTHER;
                }
                a.this.f34496d.a(enumC0449a, a.f34491f, "commit", e10);
                throw e10;
            }
        }

        @Override // e4.f.b
        public boolean d() {
            return !this.f34507b.exists() || this.f34507b.delete();
        }

        @Override // e4.f.b
        public p033c4.a e(Object obj) {
            return a(obj, a.this.f34497e.now());
        }

        @Override // e4.f.b
        public void f(j jVar, Object obj) throws IOException {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(this.f34507b);
                try {
                    p132j4.c cVar = new p132j4.c(fileOutputStream);
                    jVar.a(cVar);
                    cVar.flush();
                    long jA = cVar.a();
                    fileOutputStream.close();
                    if (this.f34507b.length() != jA) {
                        throw new d(jA, this.f34507b.length());
                    }
                } catch (Throwable th) {
                    fileOutputStream.close();
                    throw th;
                }
            } catch (FileNotFoundException e10) {
                a.this.f34496d.a(p048d4.a.EnumC0449a.WRITE_UPDATE_FILE_NOT_FOUND, a.f34491f, "updateResource", e10);
                throw e10;
            }
        }
    }

    private class f implements p118i4.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f34509a;

        private boolean d(File file) {
            c cVarM = a.this.m(file);
            if (cVarM == null) {
                return false;
            }
            String str = cVarM.f34504a;
            if (str == ".tmp") {
                return e(file);
            }
            k.i(str == ".cnt");
            return true;
        }

        private boolean e(File file) {
            return file.lastModified() > a.this.f34497e.now() - a.f34492g;
        }

        @Override // p118i4.b
        public void a(File file) {
            if (!a.this.f34493a.equals(file) && !this.f34509a) {
                file.delete();
            }
            if (this.f34509a && file.equals(a.this.f34495c)) {
                this.f34509a = false;
            }
        }

        @Override // p118i4.b
        public void b(File file) {
            if (this.f34509a && d(file)) {
                return;
            }
            file.delete();
        }

        @Override // p118i4.b
        public void c(File file) {
            if (this.f34509a || !file.equals(a.this.f34495c)) {
                return;
            }
            this.f34509a = true;
        }

        private f() {
        }
    }

    public a(File file, int i10, p048d4.a aVar) {
        k.g(file);
        this.f34493a = file;
        this.f34494b = q(file, aVar);
        this.f34495c = new File(file, p(i10));
        this.f34496d = aVar;
        t();
        this.f34497e = p230q4.d.a();
    }

    private long h(File file) {
        if (!file.exists()) {
            return 0L;
        }
        long length = file.length();
        if (file.delete()) {
            return length;
        }
        return -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String k(String str) {
        if (".cnt".equals(str)) {
            return ".cnt";
        }
        if (".tmp".equals(str)) {
            return ".tmp";
        }
        return null;
    }

    private String l(String str) {
        c cVar = new c(".cnt", str);
        return cVar.c(o(cVar.f34505b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c m(File file) {
        c cVarB = c.b(file);
        if (cVarB != null && n(cVarB.f34505b).equals(file.getParentFile())) {
            return cVarB;
        }
        return null;
    }

    private File n(String str) {
        return new File(o(str));
    }

    private String o(String str) {
        return this.f34495c + File.separator + String.valueOf(Math.abs(str.hashCode() % 100));
    }

    static String p(int i10) {
        return String.format(null, "%s.ols%d.%d", "v2", 100, Integer.valueOf(i10));
    }

    private static boolean q(File file, p048d4.a aVar) {
        String canonicalPath;
        try {
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            if (externalStorageDirectory == null) {
                return false;
            }
            String string = externalStorageDirectory.toString();
            try {
                canonicalPath = file.getCanonicalPath();
                try {
                    return canonicalPath.contains(string);
                } catch (IOException e10) {
                    e = e10;
                    aVar.a(p048d4.a.EnumC0449a.OTHER, f34491f, "failed to read folder to check if external: " + canonicalPath, e);
                    return false;
                }
            } catch (IOException e11) {
                e = e11;
                canonicalPath = null;
            }
        } catch (Exception e12) {
            aVar.a(p048d4.a.EnumC0449a.OTHER, f34491f, "failed to get the external storage directory!", e12);
            return false;
        }
    }

    private void r(File file, String str) throws i4.c.a {
        try {
            p118i4.c.a(file);
        } catch (i4.c.a e10) {
            this.f34496d.a(p048d4.a.EnumC0449a.WRITE_CREATE_DIR, f34491f, str, e10);
            throw e10;
        }
    }

    private boolean s(String str, boolean z10) {
        File fileI = i(str);
        boolean zExists = fileI.exists();
        if (z10 && zExists) {
            fileI.setLastModified(this.f34497e.now());
        }
        return zExists;
    }

    private void t() {
        if (this.f34493a.exists()) {
            if (this.f34495c.exists()) {
                return;
            } else {
                p118i4.a.b(this.f34493a);
            }
        }
        try {
            p118i4.c.a(this.f34495c);
        } catch (i4.c.a unused) {
            this.f34496d.a(p048d4.a.EnumC0449a.WRITE_CREATE_DIR, f34491f, "version directory could not be created: " + this.f34495c, null);
        }
    }

    @Override // p062e4.f
    public boolean A(String str, Object obj) {
        return s(str, false);
    }

    @Override // p062e4.f
    public long B(e4.f.a aVar) {
        return h(((b) aVar).c().d());
    }

    @Override // p062e4.f
    public p033c4.a C(String str, Object obj) {
        File fileI = i(str);
        if (!fileI.exists()) {
            return null;
        }
        fileI.setLastModified(this.f34497e.now());
        return p033c4.b.c(fileI);
    }

    File i(String str) {
        return new File(l(str));
    }

    @Override // p062e4.f
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public List D() {
        C0454a c0454a = new C0454a();
        p118i4.a.c(this.f34495c, c0454a);
        return c0454a.d();
    }

    @Override // p062e4.f
    public long remove(String str) {
        return h(i(str));
    }

    @Override // p062e4.f
    public boolean v() {
        return this.f34494b;
    }

    @Override // p062e4.f
    public void w() {
        p118i4.a.a(this.f34493a);
    }

    @Override // p062e4.f
    public void x() {
        p118i4.a.c(this.f34493a, new f());
    }

    @Override // p062e4.f
    public boolean y(String str, Object obj) {
        return s(str, true);
    }

    @Override // p062e4.f
    public e4.f.b z(String str, Object obj) throws IOException {
        c cVar = new c(".tmp", str);
        File fileN = n(cVar.f34505b);
        if (!fileN.exists()) {
            r(fileN, "insert");
        }
        try {
            return new e(str, cVar.a(fileN));
        } catch (IOException e10) {
            this.f34496d.a(p048d4.a.EnumC0449a.WRITE_CREATE_TEMPFILE, f34491f, "insert", e10);
            throw e10;
        }
    }
}
