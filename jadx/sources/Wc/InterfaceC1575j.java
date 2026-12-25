package Wc;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: Wc.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1575j extends a0, ReadableByteChannel {
    String C0(Charset charset);

    long F(byte b10, long j10, long j11);

    String H(long j10);

    int I0();

    String J0();

    void Q(C1573h c1573h, long j10);

    boolean R(long j10);

    long U0();

    String V();

    int X(O o10);

    byte[] Z(long j10);

    short c0();

    long d0();

    C1573h f();

    void g0(long j10);

    String j0(long j10);

    C1576k k0(long j10);

    boolean l0(long j10, C1576k c1576k);

    long m0(Y y10);

    InterfaceC1575j peek();

    InputStream q();

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    long readLong();

    short readShort();

    byte[] s0();

    void skip(long j10);

    boolean t0();

    long w0();
}
