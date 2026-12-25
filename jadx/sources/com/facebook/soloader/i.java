package com.facebook.soloader;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes2.dex */
public class i implements h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private File f31049q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private FileInputStream f31050r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private FileChannel f31051s;

    public i(File file) {
        this.f31049q = file;
        a();
    }

    @Override // com.facebook.soloader.h
    public int I(ByteBuffer byteBuffer, long j10) {
        return this.f31051s.read(byteBuffer, j10);
    }

    public void a() {
        FileInputStream fileInputStream = new FileInputStream(this.f31049q);
        this.f31050r = fileInputStream;
        this.f31051s = fileInputStream.getChannel();
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f31050r.close();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.f31051s.isOpen();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        return this.f31051s.read(byteBuffer);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        return this.f31051s.write(byteBuffer);
    }
}
