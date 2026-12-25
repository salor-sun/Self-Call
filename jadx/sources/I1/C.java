package I1;

import G1.AbstractC0879a;
import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class C extends AbstractC0927b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f7364e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f7365f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final DatagramPacket f7366g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Uri f7367h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DatagramSocket f7368i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MulticastSocket f7369j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private InetAddress f7370k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f7371l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f7372m;

    public static final class a extends k {
        public a(Throwable th, int i10) {
            super(th, i10);
        }
    }

    public C() {
        this(2000);
    }

    @Override // I1.f
    public void close() {
        this.f7367h = null;
        MulticastSocket multicastSocket = this.f7369j;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup((InetAddress) AbstractC0879a.e(this.f7370k));
            } catch (IOException unused) {
            }
            this.f7369j = null;
        }
        DatagramSocket datagramSocket = this.f7368i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f7368i = null;
        }
        this.f7370k = null;
        this.f7372m = 0;
        if (this.f7371l) {
            this.f7371l = false;
            q();
        }
    }

    @Override // I1.f
    public Uri f() {
        return this.f7367h;
    }

    @Override // I1.f
    public long g(n nVar) throws a {
        Uri uri = nVar.f7408a;
        this.f7367h = uri;
        String str = (String) AbstractC0879a.e(uri.getHost());
        int port = this.f7367h.getPort();
        r(nVar);
        try {
            this.f7370k = InetAddress.getByName(str);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f7370k, port);
            if (this.f7370k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f7369j = multicastSocket;
                multicastSocket.joinGroup(this.f7370k);
                this.f7368i = this.f7369j;
            } else {
                this.f7368i = new DatagramSocket(inetSocketAddress);
            }
            this.f7368i.setSoTimeout(this.f7364e);
            this.f7371l = true;
            s(nVar);
            return -1L;
        } catch (IOException e10) {
            throw new a(e10, 2001);
        } catch (SecurityException e11) {
            throw new a(e11, 2006);
        }
    }

    @Override // D1.InterfaceC0730l
    public int read(byte[] bArr, int i10, int i11) throws a {
        if (i11 == 0) {
            return 0;
        }
        if (this.f7372m == 0) {
            try {
                ((DatagramSocket) AbstractC0879a.e(this.f7368i)).receive(this.f7366g);
                int length = this.f7366g.getLength();
                this.f7372m = length;
                p(length);
            } catch (SocketTimeoutException e10) {
                throw new a(e10, 2002);
            } catch (IOException e11) {
                throw new a(e11, 2001);
            }
        }
        int length2 = this.f7366g.getLength();
        int i12 = this.f7372m;
        int iMin = Math.min(i12, i11);
        System.arraycopy(this.f7365f, length2 - i12, bArr, i10, iMin);
        this.f7372m -= iMin;
        return iMin;
    }

    public C(int i10) {
        this(i10, 8000);
    }

    public C(int i10, int i11) {
        super(true);
        this.f7364e = i11;
        byte[] bArr = new byte[i10];
        this.f7365f = bArr;
        this.f7366g = new DatagramPacket(bArr, 0, i10);
    }
}
