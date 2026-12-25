package Xa;

import Ma.D;
import Na.AbstractC1199u;
import Na.F;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o extends m {

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final class a implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f18706q = new a();

        a() {
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void w(File file, IOException iOException) throws IOException {
            p026bb.n.g(file, "<unused var>");
            p026bb.n.g(iOException, "exception");
            throw iOException;
        }
    }

    public static final boolean g(File file, File file2, boolean z10, final Function2 function2) {
        p026bb.n.g(file, "<this>");
        p026bb.n.g(file2, "target");
        p026bb.n.g(function2, "onError");
        if (!file.exists()) {
            return function2.w(file, new p(file, null, "The source file doesn't exist.", 2, null)) != q.TERMINATE;
        }
        try {
            for (File file3 : m.e(file).h(new Function2() { // from class: Xa.n
                @Override // kotlin.jvm.functions.Function2
                public final Object w(Object obj, Object obj2) {
                    return o.i(function2, (File) obj, (IOException) obj2);
                }
            })) {
                if (file3.exists()) {
                    File file4 = new File(file2, p(file3, file));
                    if (file4.exists() && (!file3.isDirectory() || !file4.isDirectory())) {
                        if (z10) {
                            if (file4.isDirectory()) {
                                if (!l(file4)) {
                                }
                            } else if (!file4.delete()) {
                            }
                        }
                        if (function2.w(file4, new e(file3, file4, "The destination file already exists.")) == q.TERMINATE) {
                            return false;
                        }
                    }
                    if (file3.isDirectory()) {
                        file4.mkdirs();
                    } else {
                        boolean z11 = z10;
                        if (k(file3, file4, z11, 0, 4, null).length() != file3.length() && function2.w(file3, new IOException("Source file wasn't copied completely, length of destination file differs.")) == q.TERMINATE) {
                            return false;
                        }
                        z10 = z11;
                    }
                } else if (function2.w(file3, new p(file3, null, "The source file doesn't exist.", 2, null)) == q.TERMINATE) {
                    return false;
                }
            }
            return true;
        } catch (r unused) {
            return false;
        }
    }

    public static /* synthetic */ boolean h(File file, File file2, boolean z10, Function2 function2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            function2 = a.f18706q;
        }
        return g(file, file2, z10, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D i(Function2 function2, File file, IOException iOException) throws r {
        p026bb.n.g(file, "f");
        p026bb.n.g(iOException, "e");
        if (function2.w(file, iOException) != q.TERMINATE) {
            return D.f10906a;
        }
        throw new r(file);
    }

    public static final File j(File file, File file2, boolean z10, int i10) throws IOException {
        p026bb.n.g(file, "<this>");
        p026bb.n.g(file2, "target");
        if (!file.exists()) {
            throw new p(file, null, "The source file doesn't exist.", 2, null);
        }
        if (file2.exists()) {
            if (!z10) {
                throw new e(file, file2, "The destination file already exists.");
            }
            if (!file2.delete()) {
                throw new e(file, file2, "Tried to overwrite the destination, but failed to delete it.");
            }
        }
        if (file.isDirectory()) {
            if (file2.mkdirs()) {
                return file2;
            }
            throw new g(file, file2, "Failed to create target directory.");
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                b.a(fileInputStream, fileOutputStream, i10);
                c.a(fileOutputStream, null);
                c.a(fileInputStream, null);
                return file2;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    c.a(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                c.a(fileInputStream, th3);
                throw th4;
            }
        }
    }

    public static /* synthetic */ File k(File file, File file2, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 8192;
        }
        return j(file, file2, z10, i10);
    }

    public static boolean l(File file) {
        p026bb.n.g(file, "<this>");
        while (true) {
            boolean z10 = true;
            for (File file2 : m.d(file)) {
                if (file2.delete() || !file2.exists()) {
                    if (z10) {
                    }
                }
                z10 = false;
            }
            return z10;
        }
    }

    private static final f m(f fVar) {
        return new f(fVar.a(), n(fVar.b()));
    }

    private static final List n(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            String name = file.getName();
            if (p026bb.n.c(name, ".")) {
                D d10 = D.f10906a;
            } else if (!p026bb.n.c(name, "..")) {
                arrayList.add(file);
            } else if (arrayList.isEmpty() || p026bb.n.c(((File) AbstractC1199u.v0(arrayList)).getName(), "..")) {
                arrayList.add(file);
            }
        }
        return arrayList;
    }

    public static File o(File file, File file2) {
        p026bb.n.g(file, "<this>");
        p026bb.n.g(file2, "base");
        return new File(p(file, file2));
    }

    public static final String p(File file, File file2) throws IOException {
        p026bb.n.g(file, "<this>");
        p026bb.n.g(file2, "base");
        String strQ = q(file, file2);
        if (strQ != null) {
            return strQ;
        }
        throw new IllegalArgumentException("this and base files have different roots: " + file + " and " + file2 + '.');
    }

    private static final String q(File file, File file2) throws IOException {
        f fVarM = m(k.b(file));
        f fVarM2 = m(k.b(file2));
        if (!p026bb.n.c(fVarM.a(), fVarM2.a())) {
            return null;
        }
        int iC = fVarM2.c();
        int iC2 = fVarM.c();
        int iMin = Math.min(iC2, iC);
        int i10 = 0;
        while (i10 < iMin && p026bb.n.c(fVarM.b().get(i10), fVarM2.b().get(i10))) {
            i10++;
        }
        StringBuilder sb2 = new StringBuilder();
        int i11 = iC - 1;
        if (i10 <= i11) {
            while (!p026bb.n.c(((File) fVarM2.b().get(i11)).getName(), "..")) {
                sb2.append("..");
                if (i11 != i10) {
                    sb2.append(File.separatorChar);
                }
                if (i11 != i10) {
                    i11--;
                }
            }
            return null;
        }
        if (i10 < iC2) {
            if (i10 < iC) {
                sb2.append(File.separatorChar);
            }
            List listD0 = AbstractC1199u.d0(fVarM.b(), i10);
            String str = File.separator;
            p026bb.n.f(str, "separator");
            F.q0(listD0, sb2, (124 & 2) != 0 ? ", " : str, (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
        }
        return sb2.toString();
    }
}
