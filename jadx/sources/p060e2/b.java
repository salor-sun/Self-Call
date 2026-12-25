package p060e2;

import G1.AbstractC0879a;
import android.os.SystemClock;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import p046d2.m;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f34399a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f34400b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f34401c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static long f34402d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f34403e = "time.android.com";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f34404f = 1000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static long f34405g = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static long f34406h = -9223372036854775807L;

    /* JADX INFO: renamed from: e2.b$b, reason: collision with other inner class name */
    public interface InterfaceC0453b {
        void a(IOException iOException);

        void b();
    }

    private static void h(byte b10, byte b11, int i10, long j10) throws IOException {
        if (b10 == 3) {
            throw new IOException("SNTP: Unsynchronized server");
        }
        if (b11 != 4 && b11 != 5) {
            throw new IOException("SNTP: Untrusted mode: " + ((int) b11));
        }
        if (i10 != 0 && i10 <= 15) {
            if (j10 == 0) {
                throw new IOException("SNTP: Zero transmitTime");
            }
        } else {
            throw new IOException("SNTP: Untrusted stratum: " + i10);
        }
    }

    public static long i() {
        long j10;
        synchronized (f34400b) {
            try {
                j10 = f34401c ? f34402d : -9223372036854775807L;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j10;
    }

    public static String j() {
        String str;
        synchronized (f34400b) {
            str = f34403e;
        }
        return str;
    }

    public static int k() {
        int i10;
        synchronized (f34400b) {
            i10 = f34404f;
        }
        return i10;
    }

    public static void l(m mVar, InterfaceC0453b interfaceC0453b) {
        if (m()) {
            if (interfaceC0453b != null) {
                interfaceC0453b.b();
            }
        } else {
            if (mVar == null) {
                mVar = new m("SntpClient");
            }
            mVar.n(new d(), new c(interfaceC0453b), 1);
        }
    }

    public static boolean m() {
        boolean z10;
        synchronized (f34400b) {
            try {
                if (f34406h != -9223372036854775807L && f34405g != -9223372036854775807L) {
                    f34401c = f34401c && SystemClock.elapsedRealtime() - f34406h < f34405g;
                }
                z10 = f34401c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long n() {
        DatagramSocket datagramSocket = new DatagramSocket();
        try {
            datagramSocket.setSoTimeout(k());
            InetAddress[] allByName = InetAddress.getAllByName(j());
            int length = allByName.length;
            SocketTimeoutException socketTimeoutException = null;
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                byte[] bArr = new byte[48];
                DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, allByName[i10], 123);
                bArr[0] = 27;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                q(bArr, 40, jCurrentTimeMillis);
                datagramSocket.send(datagramPacket);
                try {
                    datagramSocket.receive(new DatagramPacket(bArr, 48));
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j10 = jCurrentTimeMillis + (jElapsedRealtime2 - jElapsedRealtime);
                    byte b10 = bArr[0];
                    int i12 = bArr[1] & 255;
                    long jP = p(bArr, 24);
                    long jP2 = p(bArr, 32);
                    long jP3 = p(bArr, 40);
                    h((byte) ((b10 >> 6) & 3), (byte) (b10 & 7), i12, jP3);
                    long j11 = (j10 + (((jP2 - jP) + (jP3 - j10)) / 2)) - jElapsedRealtime2;
                    datagramSocket.close();
                    return j11;
                } catch (SocketTimeoutException e10) {
                    if (socketTimeoutException == null) {
                        socketTimeoutException = e10;
                    } else {
                        socketTimeoutException.addSuppressed(e10);
                    }
                    int i13 = i11 + 1;
                    if (i11 >= 10) {
                        throw ((SocketTimeoutException) AbstractC0879a.e(socketTimeoutException));
                    }
                    i10++;
                    i11 = i13;
                }
            }
            throw ((SocketTimeoutException) AbstractC0879a.e(socketTimeoutException));
        } catch (Throwable th) {
            try {
                datagramSocket.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    private static long o(byte[] bArr, int i10) {
        int i11 = bArr[i10];
        int i12 = bArr[i10 + 1];
        int i13 = bArr[i10 + 2];
        int i14 = bArr[i10 + 3];
        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128) {
            i11 = (i11 & 127) + IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
        }
        if ((i12 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128) {
            i12 = (i12 & 127) + IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
        }
        if ((i13 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128) {
            i13 = (i13 & 127) + IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
        }
        if ((i14 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128) {
            i14 = (i14 & 127) + IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
        }
        return (((long) i11) << 24) + (((long) i12) << 16) + (((long) i13) << 8) + ((long) i14);
    }

    private static long p(byte[] bArr, int i10) {
        long jO = o(bArr, i10);
        long jO2 = o(bArr, i10 + 4);
        if (jO == 0 && jO2 == 0) {
            return 0L;
        }
        return ((jO - 2208988800L) * 1000) + ((jO2 * 1000) / 4294967296L);
    }

    private static void q(byte[] bArr, int i10, long j10) {
        if (j10 == 0) {
            Arrays.fill(bArr, i10, i10 + 8, (byte) 0);
            return;
        }
        long j11 = j10 / 1000;
        long j12 = j10 - (j11 * 1000);
        long j13 = j11 + 2208988800L;
        bArr[i10] = (byte) (j13 >> 24);
        bArr[i10 + 1] = (byte) (j13 >> 16);
        bArr[i10 + 2] = (byte) (j13 >> 8);
        bArr[i10 + 3] = (byte) j13;
        long j14 = (j12 * 4294967296L) / 1000;
        bArr[i10 + 4] = (byte) (j14 >> 24);
        bArr[i10 + 5] = (byte) (j14 >> 16);
        bArr[i10 + 6] = (byte) (j14 >> 8);
        bArr[i10 + 7] = (byte) (Math.random() * 255.0d);
    }

    private static final class d implements m.e {
        private d() {
        }

        @Override // d2.m.e
        public void b() {
            synchronized (b.f34399a) {
                synchronized (b.f34400b) {
                    if (b.f34401c) {
                        return;
                    }
                    long jN = b.n();
                    synchronized (b.f34400b) {
                        long unused = b.f34406h = SystemClock.elapsedRealtime();
                        long unused2 = b.f34402d = jN;
                        boolean unused3 = b.f34401c = true;
                    }
                }
            }
        }

        @Override // d2.m.e
        public void c() {
        }
    }

    private static final class c implements m.b {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final InterfaceC0453b f34407q;

        public c(InterfaceC0453b interfaceC0453b) {
            this.f34407q = interfaceC0453b;
        }

        @Override // d2.m.b
        public m.c t(m.e eVar, long j10, long j11, IOException iOException, int i10) {
            InterfaceC0453b interfaceC0453b = this.f34407q;
            if (interfaceC0453b != null) {
                interfaceC0453b.a(iOException);
            }
            return m.f34160f;
        }

        @Override // d2.m.b
        public void w(m.e eVar, long j10, long j11) {
            if (this.f34407q != null) {
                if (b.m()) {
                    this.f34407q.b();
                } else {
                    this.f34407q.a(new IOException(new ConcurrentModificationException()));
                }
            }
        }

        @Override // d2.m.b
        public void p(m.e eVar, long j10, long j11, boolean z10) {
        }
    }
}
