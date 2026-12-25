package com.facebook.soloader;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes2.dex */
public class j implements h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private InputStream f31052q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ZipEntry f31053r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final ZipFile f31054s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final long f31055t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f31056u = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f31057v = 0;

    public j(ZipFile zipFile, ZipEntry zipEntry) throws IOException {
        this.f31054s = zipFile;
        this.f31053r = zipEntry;
        this.f31055t = zipEntry.getSize();
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        this.f31052q = inputStream;
        if (inputStream != null) {
            return;
        }
        throw new IOException(zipEntry.getName() + "'s InputStream is null");
    }

    @Override // com.facebook.soloader.h
    public int I(ByteBuffer byteBuffer, long j10) throws IOException {
        if (this.f31052q == null) {
            throw new IOException("InputStream is null");
        }
        int iRemaining = byteBuffer.remaining();
        long j11 = this.f31055t - j10;
        if (j11 <= 0) {
            return -1;
        }
        int i10 = (int) j11;
        if (iRemaining > i10) {
            iRemaining = i10;
        }
        a(j10);
        if (byteBuffer.hasArray()) {
            this.f31052q.read(byteBuffer.array(), 0, iRemaining);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        } else {
            byte[] bArr = new byte[iRemaining];
            this.f31052q.read(bArr, 0, iRemaining);
            byteBuffer.put(bArr, 0, iRemaining);
        }
        this.f31057v += (long) iRemaining;
        return iRemaining;
    }

    public h a(long j10) throws IOException {
        InputStream inputStream = this.f31052q;
        if (inputStream == null) {
            throw new IOException(this.f31053r.getName() + "'s InputStream is null");
        }
        long j11 = this.f31057v;
        if (j10 == j11) {
            return this;
        }
        long j12 = this.f31055t;
        if (j10 > j12) {
            j10 = j12;
        }
        if (j10 >= j11) {
            inputStream.skip(j10 - j11);
        } else {
            inputStream.close();
            InputStream inputStream2 = this.f31054s.getInputStream(this.f31053r);
            this.f31052q = inputStream2;
            if (inputStream2 == null) {
                throw new IOException(this.f31053r.getName() + "'s InputStream is null");
            }
            inputStream2.skip(j10);
        }
        this.f31057v = j10;
        return this;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream inputStream = this.f31052q;
        if (inputStream != null) {
            inputStream.close();
            this.f31056u = false;
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.f31056u;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        return I(byteBuffer, this.f31057v);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException("ElfZipFileChannel doesn't support write");
    }
}
