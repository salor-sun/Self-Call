package expo.modules.filesystem;

import com.swmansion.reanimated.BuildConfig;
import expo.modules.kotlin.sharedobjects.SharedRef;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import kotlin.Metadata;
import p026bb.n;
import p111hb.g;
import p207o9.v;
import p207o9.w;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R(\u0010\u001f\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00198F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0013\u0010!\u001a\u0004\u0018\u00010\u00198F¢\u0006\u0006\u001a\u0004\b \u0010\u001c¨\u0006\""}, d2 = {"Lexpo/modules/filesystem/FileSystemFileHandle;", "Lexpo/modules/kotlin/sharedobjects/SharedRef;", "Ljava/nio/channels/FileChannel;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lexpo/modules/filesystem/FileSystemFile;", "file", "<init>", "(Lexpo/modules/filesystem/FileSystemFile;)V", "LMa/D;", "W", "()V", "S", "close", "", "length", "", "b0", "(I)[B", "data", "write", "([B)V", "u", "Ljava/nio/channels/FileChannel;", "fileChannel", "", "value", "Y", "()Ljava/lang/Long;", "o0", "(Ljava/lang/Long;)V", "offset", "a0", "size", "expo-file-system_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class FileSystemFileHandle extends SharedRef<FileChannel> implements AutoCloseable {

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final FileChannel fileChannel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystemFileHandle(FileSystemFile fileSystemFile) {
        super(new RandomAccessFile(fileSystemFile.b0(), "rw").getChannel(), null, 2, null);
        n.g(fileSystemFile, "file");
        this.fileChannel = (FileChannel) getRef();
    }

    private final void W() throws v {
        if (!this.fileChannel.isOpen()) {
            throw new v("file handle is closed");
        }
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    public void S() throws IOException {
        close();
    }

    public final Long Y() {
        try {
            return Long.valueOf(this.fileChannel.position());
        } catch (Exception unused) {
            return null;
        }
    }

    public final Long a0() {
        try {
            return Long.valueOf(this.fileChannel.size());
        } catch (Exception unused) {
            return null;
        }
    }

    public final byte[] b0(int length) throws v {
        W();
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(g.i(length, (int) (this.fileChannel.size() - this.fileChannel.position())));
            this.fileChannel.read(byteBufferAllocate);
            byte[] bArrArray = byteBufferAllocate.array();
            n.f(bArrArray, "array(...)");
            return bArrArray;
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = "unknown error";
            }
            throw new v(message);
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() throws IOException {
        this.fileChannel.close();
    }

    public final void o0(Long l10) throws IOException {
        if (l10 == null) {
            return;
        }
        this.fileChannel.position(l10.longValue());
    }

    public final void write(byte[] data) throws w, v {
        n.g(data, "data");
        W();
        try {
            this.fileChannel.write(ByteBuffer.wrap(data));
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = "unknown error";
            }
            throw new w(message);
        }
    }
}
