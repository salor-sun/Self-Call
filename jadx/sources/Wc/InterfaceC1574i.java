package Wc;

import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: renamed from: Wc.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1574i extends Y, WritableByteChannel {
    InterfaceC1574i E0(long j10);

    InterfaceC1574i G();

    long K(a0 a0Var);

    InterfaceC1574i O(String str);

    InterfaceC1574i S0(C1576k c1576k);

    C1573h f();

    @Override // Wc.Y, java.io.Flushable
    void flush();

    InterfaceC1574i h0(long j10);

    OutputStream p();

    InterfaceC1574i write(byte[] bArr);

    InterfaceC1574i write(byte[] bArr, int i10, int i11);

    InterfaceC1574i writeByte(int i10);

    InterfaceC1574i writeInt(int i10);

    InterfaceC1574i writeShort(int i10);

    InterfaceC1574i y();
}
