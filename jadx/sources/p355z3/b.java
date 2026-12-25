package p355z3;

import android.os.Build;
import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Closeable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f46002A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final File f46006q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final File f46007r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final File f46008s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final File f46009t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f46010u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f46011v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f46012w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Writer f46014y;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f46013x = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final LinkedHashMap f46015z = new LinkedHashMap(0, 0.75f, true);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f46003B = 0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    final ThreadPoolExecutor f46004C = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC0622b(null));

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final Callable f46005D = new a();

    class a implements Callable {
        a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (b.this) {
                try {
                    if (b.this.f46014y == null) {
                        return null;
                    }
                    b.this.x0();
                    if (b.this.W()) {
                        b.this.p0();
                        b.this.f46002A = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: z3.b$b, reason: collision with other inner class name */
    private static final class ThreadFactoryC0622b implements ThreadFactory {
        private ThreadFactoryC0622b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }

        /* synthetic */ ThreadFactoryC0622b(a aVar) {
            this();
        }
    }

    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f46017a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean[] f46018b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f46019c;

        /* synthetic */ c(b bVar, d dVar, a aVar) {
            this(dVar);
        }

        public void a() {
            b.this.E(this, false);
        }

        public void b() {
            if (this.f46019c) {
                return;
            }
            try {
                a();
            } catch (IOException unused) {
            }
        }

        public void e() {
            b.this.E(this, true);
            this.f46019c = true;
        }

        public File f(int i10) {
            File fileK;
            synchronized (b.this) {
                try {
                    if (this.f46017a.f46026f != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f46017a.f46025e) {
                        this.f46018b[i10] = true;
                    }
                    fileK = this.f46017a.k(i10);
                    b.this.f46006q.mkdirs();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return fileK;
        }

        private c(d dVar) {
            this.f46017a = dVar;
            this.f46018b = dVar.f46025e ? null : new boolean[b.this.f46012w];
        }
    }

    private final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f46021a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f46022b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        File[] f46023c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        File[] f46024d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f46025e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private c f46026f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f46027g;

        /* synthetic */ d(b bVar, String str, a aVar) {
            this(str);
        }

        private IOException m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(String[] strArr) throws IOException {
            if (strArr.length != b.this.f46012w) {
                throw m(strArr);
            }
            for (int i10 = 0; i10 < strArr.length; i10++) {
                try {
                    this.f46022b[i10] = Long.parseLong(strArr[i10]);
                } catch (NumberFormatException unused) {
                    throw m(strArr);
                }
            }
        }

        public File j(int i10) {
            return this.f46023c[i10];
        }

        public File k(int i10) {
            return this.f46024d[i10];
        }

        public String l() {
            StringBuilder sb2 = new StringBuilder();
            for (long j10 : this.f46022b) {
                sb2.append(' ');
                sb2.append(j10);
            }
            return sb2.toString();
        }

        private d(String str) {
            this.f46021a = str;
            this.f46022b = new long[b.this.f46012w];
            this.f46023c = new File[b.this.f46012w];
            this.f46024d = new File[b.this.f46012w];
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            for (int i10 = 0; i10 < b.this.f46012w; i10++) {
                sb2.append(i10);
                this.f46023c[i10] = new File(b.this.f46006q, sb2.toString());
                sb2.append(".tmp");
                this.f46024d[i10] = new File(b.this.f46006q, sb2.toString());
                sb2.setLength(length);
            }
        }
    }

    public final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f46029a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f46030b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long[] f46031c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final File[] f46032d;

        /* synthetic */ e(b bVar, String str, long j10, File[] fileArr, long[] jArr, a aVar) {
            this(str, j10, fileArr, jArr);
        }

        public File a(int i10) {
            return this.f46032d[i10];
        }

        private e(String str, long j10, File[] fileArr, long[] jArr) {
            this.f46029a = str;
            this.f46030b = j10;
            this.f46032d = fileArr;
            this.f46031c = jArr;
        }
    }

    private b(File file, int i10, int i11, long j10) {
        this.f46006q = file;
        this.f46010u = i10;
        this.f46007r = new File(file, "journal");
        this.f46008s = new File(file, "journal.tmp");
        this.f46009t = new File(file, "journal.bkp");
        this.f46012w = i11;
        this.f46011v = j10;
    }

    private static void B(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void E(c cVar, boolean z10) {
        d dVar = cVar.f46017a;
        if (dVar.f46026f != cVar) {
            throw new IllegalStateException();
        }
        if (z10 && !dVar.f46025e) {
            for (int i10 = 0; i10 < this.f46012w; i10++) {
                if (!cVar.f46018b[i10]) {
                    cVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i10);
                }
                if (!dVar.k(i10).exists()) {
                    cVar.a();
                    return;
                }
            }
        }
        for (int i11 = 0; i11 < this.f46012w; i11++) {
            File fileK = dVar.k(i11);
            if (!z10) {
                M(fileK);
            } else if (fileK.exists()) {
                File fileJ = dVar.j(i11);
                fileK.renameTo(fileJ);
                long j10 = dVar.f46022b[i11];
                long length = fileJ.length();
                dVar.f46022b[i11] = length;
                this.f46013x = (this.f46013x - j10) + length;
            }
        }
        this.f46002A++;
        dVar.f46026f = null;
        if (dVar.f46025e || z10) {
            dVar.f46025e = true;
            this.f46014y.append((CharSequence) "CLEAN");
            this.f46014y.append(' ');
            this.f46014y.append((CharSequence) dVar.f46021a);
            this.f46014y.append((CharSequence) dVar.l());
            this.f46014y.append('\n');
            if (z10) {
                long j11 = this.f46003B;
                this.f46003B = 1 + j11;
                dVar.f46027g = j11;
            }
        } else {
            this.f46015z.remove(dVar.f46021a);
            this.f46014y.append((CharSequence) "REMOVE");
            this.f46014y.append(' ');
            this.f46014y.append((CharSequence) dVar.f46021a);
            this.f46014y.append('\n');
        }
        T(this.f46014y);
        if (this.f46013x > this.f46011v || W()) {
            this.f46004C.submit(this.f46005D);
        }
    }

    private static void M(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private synchronized c S(String str, long j10) {
        z();
        d dVar = (d) this.f46015z.get(str);
        a aVar = null;
        if (j10 != -1 && (dVar == null || dVar.f46027g != j10)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, aVar);
            this.f46015z.put(str, dVar);
        } else if (dVar.f46026f != null) {
            return null;
        }
        c cVar = new c(this, dVar, aVar);
        dVar.f46026f = cVar;
        this.f46014y.append((CharSequence) "DIRTY");
        this.f46014y.append(' ');
        this.f46014y.append((CharSequence) str);
        this.f46014y.append('\n');
        T(this.f46014y);
        return cVar;
    }

    private static void T(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean W() {
        int i10 = this.f46002A;
        return i10 >= 2000 && i10 >= this.f46015z.size();
    }

    public static b Y(File file, int i10, int i11, long j10) throws IOException {
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                v0(file2, file3, false);
            }
        }
        b bVar = new b(file, i10, i11, j10);
        if (bVar.f46007r.exists()) {
            try {
                bVar.b0();
                bVar.a0();
                return bVar;
            } catch (IOException e10) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e10.getMessage() + ", removing");
                bVar.J();
            }
        }
        file.mkdirs();
        b bVar2 = new b(file, i10, i11, j10);
        bVar2.p0();
        return bVar2;
    }

    private void a0() throws IOException {
        M(this.f46008s);
        Iterator it = this.f46015z.values().iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            int i10 = 0;
            if (dVar.f46026f == null) {
                while (i10 < this.f46012w) {
                    this.f46013x += dVar.f46022b[i10];
                    i10++;
                }
            } else {
                dVar.f46026f = null;
                while (i10 < this.f46012w) {
                    M(dVar.j(i10));
                    M(dVar.k(i10));
                    i10++;
                }
                it.remove();
            }
        }
    }

    private void b0() {
        p355z3.c cVar = new p355z3.c(new FileInputStream(this.f46007r), p355z3.d.f46040a);
        try {
            String strJ = cVar.j();
            String strJ2 = cVar.j();
            String strJ3 = cVar.j();
            String strJ4 = cVar.j();
            String strJ5 = cVar.j();
            if (!"libcore.io.DiskLruCache".equals(strJ) || !"1".equals(strJ2) || !Integer.toString(this.f46010u).equals(strJ3) || !Integer.toString(this.f46012w).equals(strJ4) || !"".equals(strJ5)) {
                throw new IOException("unexpected journal header: [" + strJ + ", " + strJ2 + ", " + strJ4 + ", " + strJ5 + "]");
            }
            int i10 = 0;
            while (true) {
                try {
                    o0(cVar.j());
                    i10++;
                } catch (EOFException unused) {
                    this.f46002A = i10 - this.f46015z.size();
                    if (cVar.e()) {
                        p0();
                    } else {
                        this.f46014y = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f46007r, true), p355z3.d.f46040a));
                    }
                    p355z3.d.a(cVar);
                    return;
                }
            }
        } catch (Throwable th) {
            p355z3.d.a(cVar);
            throw th;
        }
    }

    private void o0(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i10 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i10);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i10);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.f46015z.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iIndexOf2);
        }
        d dVar = (d) this.f46015z.get(strSubstring);
        a aVar = null;
        if (dVar == null) {
            dVar = new d(this, strSubstring, aVar);
            this.f46015z.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            dVar.f46025e = true;
            dVar.f46026f = null;
            dVar.n(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            dVar.f46026f = new c(this, dVar, aVar);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void p0() {
        try {
            Writer writer = this.f46014y;
            if (writer != null) {
                B(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f46008s), p355z3.d.f46040a));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f46010u));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f46012w));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (d dVar : this.f46015z.values()) {
                    if (dVar.f46026f != null) {
                        bufferedWriter.write("DIRTY " + dVar.f46021a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + dVar.f46021a + dVar.l() + '\n');
                    }
                }
                B(bufferedWriter);
                if (this.f46007r.exists()) {
                    v0(this.f46007r, this.f46009t, true);
                }
                v0(this.f46008s, this.f46007r, false);
                this.f46009t.delete();
                this.f46014y = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f46007r, true), p355z3.d.f46040a));
            } catch (Throwable th) {
                B(bufferedWriter);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static void v0(File file, File file2, boolean z10) throws IOException {
        if (z10) {
            M(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x0() {
        while (this.f46013x > this.f46011v) {
            r0((String) ((Map.Entry) this.f46015z.entrySet().iterator().next()).getKey());
        }
    }

    private void z() {
        if (this.f46014y == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public void J() throws IOException {
        close();
        p355z3.d.b(this.f46006q);
    }

    public c P(String str) {
        return S(str, -1L);
    }

    public synchronized e U(String str) {
        Throwable th;
        try {
            try {
                z();
                d dVar = (d) this.f46015z.get(str);
                if (dVar == null) {
                    return null;
                }
                if (!dVar.f46025e) {
                    return null;
                }
                for (File file : dVar.f46023c) {
                    try {
                        if (!file.exists()) {
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                this.f46002A++;
                this.f46014y.append((CharSequence) "READ");
                this.f46014y.append(' ');
                this.f46014y.append((CharSequence) str);
                this.f46014y.append('\n');
                if (W()) {
                    this.f46004C.submit(this.f46005D);
                }
                return new e(this, str, dVar.f46027g, dVar.f46023c, dVar.f46022b, null);
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
        }
        throw th;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.f46014y == null) {
                return;
            }
            for (d dVar : new ArrayList(this.f46015z.values())) {
                if (dVar.f46026f != null) {
                    dVar.f46026f.a();
                }
            }
            x0();
            B(this.f46014y);
            this.f46014y = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean r0(String str) {
        try {
            z();
            d dVar = (d) this.f46015z.get(str);
            if (dVar != null && dVar.f46026f == null) {
                for (int i10 = 0; i10 < this.f46012w; i10++) {
                    File fileJ = dVar.j(i10);
                    if (fileJ.exists() && !fileJ.delete()) {
                        throw new IOException("failed to delete " + fileJ);
                    }
                    this.f46013x -= dVar.f46022b[i10];
                    dVar.f46022b[i10] = 0;
                }
                this.f46002A++;
                this.f46014y.append((CharSequence) "REMOVE");
                this.f46014y.append(' ');
                this.f46014y.append((CharSequence) str);
                this.f46014y.append('\n');
                this.f46015z.remove(str);
                if (W()) {
                    this.f46004C.submit(this.f46005D);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }
}
