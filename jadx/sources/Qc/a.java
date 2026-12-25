package Qc;

import Wc.K;
import Wc.L;
import Wc.Y;
import Wc.a0;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public interface a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0202a f13962a = C0202a.f13964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f13963b = new C0202a.C0203a();

    /* JADX INFO: renamed from: Qc.a$a, reason: collision with other inner class name */
    public static final class C0202a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ C0202a f13964a = new C0202a();

        /* JADX INFO: renamed from: Qc.a$a$a, reason: collision with other inner class name */
        private static final class C0203a implements a {
            @Override // Qc.a
            public void a(File file) throws IOException {
                n.g(file, "directory");
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles == null) {
                    throw new IOException("not a readable directory: " + file);
                }
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        n.f(file2, "file");
                        a(file2);
                    }
                    if (!file2.delete()) {
                        throw new IOException("failed to delete " + file2);
                    }
                }
            }

            @Override // Qc.a
            public boolean b(File file) {
                n.g(file, "file");
                return file.exists();
            }

            @Override // Qc.a
            public Y c(File file) {
                n.g(file, "file");
                try {
                    return K.a(file);
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    return K.a(file);
                }
            }

            @Override // Qc.a
            public long d(File file) {
                n.g(file, "file");
                return file.length();
            }

            @Override // Qc.a
            public a0 e(File file) {
                n.g(file, "file");
                return K.k(file);
            }

            @Override // Qc.a
            public Y f(File file) {
                n.g(file, "file");
                try {
                    return L.g(file, false, 1, null);
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    return L.g(file, false, 1, null);
                }
            }

            @Override // Qc.a
            public void g(File file, File file2) throws IOException {
                n.g(file, "from");
                n.g(file2, "to");
                h(file2);
                if (file.renameTo(file2)) {
                    return;
                }
                throw new IOException("failed to rename " + file + " to " + file2);
            }

            @Override // Qc.a
            public void h(File file) throws IOException {
                n.g(file, "file");
                if (file.delete() || !file.exists()) {
                    return;
                }
                throw new IOException("failed to delete " + file);
            }

            public String toString() {
                return "FileSystem.SYSTEM";
            }
        }

        private C0202a() {
        }
    }

    void a(File file);

    boolean b(File file);

    Y c(File file);

    long d(File file);

    a0 e(File file);

    Y f(File file);

    void g(File file, File file2);

    void h(File file);
}
