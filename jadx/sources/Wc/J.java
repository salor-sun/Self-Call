package Wc;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;

/* JADX INFO: loaded from: classes2.dex */
public class J extends C1588x {
    private final Long v(FileTime fileTime) {
        Long lValueOf = Long.valueOf(fileTime.toMillis());
        if (lValueOf.longValue() != 0) {
            return lValueOf;
        }
        return null;
    }

    @Override // Wc.C1588x, Wc.AbstractC1580o
    public void c(Q q10, Q q11) throws IOException {
        p026bb.n.g(q10, "source");
        p026bb.n.g(q11, "target");
        try {
            Files.move(q10.r(), q11.r(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (UnsupportedOperationException unused) {
            throw new IOException("atomic move not supported");
        } catch (NoSuchFileException e10) {
            throw new FileNotFoundException(e10.getMessage());
        }
    }

    @Override // Wc.C1588x, Wc.AbstractC1580o
    public C1579n m(Q q10) {
        p026bb.n.g(q10, "path");
        return u(q10.r());
    }

    @Override // Wc.C1588x
    public String toString() {
        return "NioSystemFileSystem";
    }

    protected final C1579n u(Path path) {
        p026bb.n.g(path, "nioPath");
        try {
            BasicFileAttributes attributes = Files.readAttributes(path, (Class<BasicFileAttributes>) p235q9.c.a(), LinkOption.NOFOLLOW_LINKS);
            Path symbolicLink = attributes.isSymbolicLink() ? Files.readSymbolicLink(path) : null;
            boolean zIsRegularFile = attributes.isRegularFile();
            boolean zIsDirectory = attributes.isDirectory();
            Q qF = symbolicLink != null ? Q.a.f(Q.f18287r, symbolicLink, false, 1, null) : null;
            Long lValueOf = Long.valueOf(attributes.size());
            FileTime fileTimeCreationTime = attributes.creationTime();
            Long lV = fileTimeCreationTime != null ? v(fileTimeCreationTime) : null;
            FileTime fileTimeLastModifiedTime = attributes.lastModifiedTime();
            Long lV2 = fileTimeLastModifiedTime != null ? v(fileTimeLastModifiedTime) : null;
            FileTime fileTimeLastAccessTime = attributes.lastAccessTime();
            return new C1579n(zIsRegularFile, zIsDirectory, qF, lValueOf, lV, lV2, fileTimeLastAccessTime != null ? v(fileTimeLastAccessTime) : null, null, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT, null);
        } catch (NoSuchFileException | FileSystemException unused) {
            return null;
        }
    }
}
