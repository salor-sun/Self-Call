package p203o5;

import U4.a;
import java.io.Closeable;
import p188n4.d;

/* JADX INFO: loaded from: classes.dex */
public interface e extends Closeable, m, d, a {
    p D0();

    m F0();

    boolean T0();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    int getHeight();

    int getWidth();

    boolean isClosed();

    int k();
}
