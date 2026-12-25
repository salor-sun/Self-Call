package Wc;

import Na.AbstractC1199u;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Wc.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1588x extends AbstractC1580o {
    private final List r(Q q10, boolean z10) throws IOException {
        File file = q10.toFile();
        String[] list = file.list();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                p026bb.n.d(str);
                arrayList.add(q10.p(str));
            }
            AbstractC1199u.z(arrayList);
            return arrayList;
        }
        if (!z10) {
            return null;
        }
        if (file.exists()) {
            throw new IOException("failed to list " + q10);
        }
        throw new FileNotFoundException("no such file: " + q10);
    }

    private final void s(Q q10) throws IOException {
        if (j(q10)) {
            throw new IOException(q10 + " already exists.");
        }
    }

    private final void t(Q q10) throws IOException {
        if (j(q10)) {
            return;
        }
        throw new IOException(q10 + " doesn't exist.");
    }

    @Override // Wc.AbstractC1580o
    public Y b(Q q10, boolean z10) throws IOException {
        p026bb.n.g(q10, "file");
        if (z10) {
            t(q10);
        }
        return K.g(q10.toFile(), true);
    }

    @Override // Wc.AbstractC1580o
    public void c(Q q10, Q q11) throws IOException {
        p026bb.n.g(q10, "source");
        p026bb.n.g(q11, "target");
        if (q10.toFile().renameTo(q11.toFile())) {
            return;
        }
        throw new IOException("failed to move " + q10 + " to " + q11);
    }

    @Override // Wc.AbstractC1580o
    public void g(Q q10, boolean z10) throws IOException {
        p026bb.n.g(q10, "dir");
        if (q10.toFile().mkdir()) {
            return;
        }
        C1579n c1579nM = m(q10);
        if (c1579nM == null || !c1579nM.f()) {
            throw new IOException("failed to create directory: " + q10);
        }
        if (z10) {
            throw new IOException(q10 + " already exists.");
        }
    }

    @Override // Wc.AbstractC1580o
    public void i(Q q10, boolean z10) throws IOException {
        p026bb.n.g(q10, "path");
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File file = q10.toFile();
        if (file.delete()) {
            return;
        }
        if (file.exists()) {
            throw new IOException("failed to delete " + q10);
        }
        if (z10) {
            throw new FileNotFoundException("no such file: " + q10);
        }
    }

    @Override // Wc.AbstractC1580o
    public List k(Q q10) throws IOException {
        p026bb.n.g(q10, "dir");
        List listR = r(q10, true);
        p026bb.n.d(listR);
        return listR;
    }

    @Override // Wc.AbstractC1580o
    public C1579n m(Q q10) {
        p026bb.n.g(q10, "path");
        File file = q10.toFile();
        boolean zIsFile = file.isFile();
        boolean zIsDirectory = file.isDirectory();
        long jLastModified = file.lastModified();
        long length = file.length();
        if (!zIsFile && !zIsDirectory && jLastModified == 0 && length == 0 && !file.exists()) {
            return null;
        }
        return new C1579n(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null, null, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT, null);
    }

    @Override // Wc.AbstractC1580o
    public AbstractC1578m n(Q q10) {
        p026bb.n.g(q10, "file");
        return new C1587w(false, new RandomAccessFile(q10.toFile(), "r"));
    }

    @Override // Wc.AbstractC1580o
    public Y p(Q q10, boolean z10) throws IOException {
        p026bb.n.g(q10, "file");
        if (z10) {
            s(q10);
        }
        return L.g(q10.toFile(), false, 1, null);
    }

    @Override // Wc.AbstractC1580o
    public a0 q(Q q10) {
        p026bb.n.g(q10, "file");
        return K.k(q10.toFile());
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
