package Q1;

import D1.AbstractC0728j;
import D1.C0734p;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import M1.K1;
import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.text.TextUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class J implements A {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final A.c f13500d = new A.c() { // from class: Q1.D
        @Override // Q1.A.c
        public final A a(UUID uuid) {
            return J.o(uuid);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UUID f13501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MediaDrm f13502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13503c;

    private static class a {
        public static boolean a(MediaDrm mediaDrm, String str, int i10) {
            return mediaDrm.requiresSecureDecoder(str, i10);
        }

        public static void b(MediaDrm mediaDrm, byte[] bArr, K1 k10) {
            LogSessionId logSessionIdA = k10.a();
            if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            G.a(AbstractC0879a.e(mediaDrm.getPlaybackComponent(bArr))).setLogSessionId(logSessionIdA);
        }
    }

    private J(UUID uuid) {
        AbstractC0879a.e(uuid);
        AbstractC0879a.b(!AbstractC0728j.f3237b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f13501a = uuid;
        MediaDrm mediaDrm = new MediaDrm(v(uuid));
        this.f13502b = mediaDrm;
        this.f13503c = 1;
        if (AbstractC0728j.f3239d.equals(uuid) && C()) {
            y(mediaDrm);
        }
    }

    private static C0734p.b A(UUID uuid, List list) {
        if (!AbstractC0728j.f3239d.equals(uuid)) {
            return (C0734p.b) list.get(0);
        }
        if (Build.VERSION.SDK_INT >= 28 && list.size() > 1) {
            C0734p.b bVar = (C0734p.b) list.get(0);
            int i10 = 0;
            int length = 0;
            while (true) {
                if (i10 >= list.size()) {
                    byte[] bArr = new byte[length];
                    int i11 = 0;
                    for (int i12 = 0; i12 < list.size(); i12++) {
                        byte[] bArr2 = (byte[]) AbstractC0879a.e(((C0734p.b) list.get(i12)).f3284u);
                        int length2 = bArr2.length;
                        System.arraycopy(bArr2, 0, bArr, i11, length2);
                        i11 += length2;
                    }
                    return bVar.b(bArr);
                }
                C0734p.b bVar2 = (C0734p.b) list.get(i10);
                byte[] bArr3 = (byte[]) AbstractC0879a.e(bVar2.f3284u);
                if (!Objects.equals(bVar2.f3283t, bVar.f3283t) || !Objects.equals(bVar2.f3282s, bVar.f3282s) || !B2.p.c(bArr3)) {
                    break;
                }
                length += bArr3.length;
                i10++;
            }
        }
        for (int i13 = 0; i13 < list.size(); i13++) {
            C0734p.b bVar3 = (C0734p.b) list.get(i13);
            if (B2.p.g((byte[]) AbstractC0879a.e(bVar3.f3284u)) == 1) {
                return bVar3;
            }
        }
        return (C0734p.b) list.get(0);
    }

    private boolean B() {
        if (!this.f13501a.equals(AbstractC0728j.f3239d)) {
            return this.f13501a.equals(AbstractC0728j.f3238c);
        }
        String strZ = z("version");
        return (strZ.startsWith("v5.") || strZ.startsWith("14.") || strZ.startsWith("15.") || strZ.startsWith("16.0")) ? false : true;
    }

    private static boolean C() {
        return "ASUS_Z00AD".equals(Build.MODEL);
    }

    public static J D(UUID uuid) throws O {
        try {
            return new J(uuid);
        } catch (UnsupportedSchemeException e10) {
            throw new O(1, e10);
        } catch (Exception e11) {
            throw new O(2, e11);
        }
    }

    public static /* synthetic */ A o(UUID uuid) {
        try {
            return D(uuid);
        } catch (O unused) {
            AbstractC0899v.d("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
            return new y();
        }
    }

    public static /* synthetic */ void p(J j10, A.b bVar, MediaDrm mediaDrm, byte[] bArr, int i10, int i11, byte[] bArr2) {
        j10.getClass();
        bVar.a(j10, bArr, i10, i11, bArr2);
    }

    private static byte[] q(byte[] bArr) {
        G1.H h10 = new G1.H(bArr);
        int iZ = h10.z();
        short sB = h10.B();
        short sB2 = h10.B();
        if (sB != 1 || sB2 != 1) {
            AbstractC0899v.g("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short sB3 = h10.B();
        Charset charset = StandardCharsets.UTF_16LE;
        String strK = h10.K(sB3, charset);
        if (strK.contains("<LA_URL>")) {
            return bArr;
        }
        int iIndexOf = strK.indexOf("</DATA>");
        if (iIndexOf == -1) {
            AbstractC0899v.i("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String str = strK.substring(0, iIndexOf) + "<LA_URL>https://x</LA_URL>" + strK.substring(iIndexOf);
        int i10 = iZ + 52;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i10);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i10);
        byteBufferAllocate.putShort(sB);
        byteBufferAllocate.putShort(sB2);
        byteBufferAllocate.putShort((short) (str.length() * 2));
        byteBufferAllocate.put(str.getBytes(charset));
        return byteBufferAllocate.array();
    }

    private String r(String str) {
        if ("<LA_URL>https://x</LA_URL>".equals(str)) {
            return "";
        }
        if (Build.VERSION.SDK_INT >= 33 && "https://default.url".equals(str)) {
            String strZ = z("version");
            if (Objects.equals(strZ, "1.2") || Objects.equals(strZ, "aidl-1")) {
                return "";
            }
        }
        return str;
    }

    private static byte[] s(UUID uuid, byte[] bArr) {
        return AbstractC0728j.f3238c.equals(uuid) ? AbstractC1245a.a(bArr) : bArr;
    }

    private static byte[] t(UUID uuid, byte[] bArr) {
        byte[] bArrE;
        B2.p.a aVarD;
        UUID uuid2 = AbstractC0728j.f3240e;
        if (uuid2.equals(uuid)) {
            byte[] bArrE2 = B2.p.e(bArr, uuid);
            if (bArrE2 != null) {
                bArr = bArrE2;
            }
            bArr = B2.p.a(uuid2, q(bArr));
        }
        if (w(uuid) && (aVarD = B2.p.d(bArr)) != null) {
            bArr = B2.p.b(AbstractC0728j.f3237b, aVarD.f1189d, aVarD.f1188c);
        }
        if (uuid2.equals(uuid) && "Amazon".equals(Build.MANUFACTURER)) {
            String str = Build.MODEL;
            if (("AFTB".equals(str) || "AFTS".equals(str) || "AFTM".equals(str) || "AFTT".equals(str)) && (bArrE = B2.p.e(bArr, uuid)) != null) {
                return bArrE;
            }
        }
        return bArr;
    }

    private static String u(UUID uuid, String str) {
        return (Build.VERSION.SDK_INT < 26 && AbstractC0728j.f3238c.equals(uuid) && ("video/mp4".equals(str) || "audio/mp4".equals(str))) ? "cenc" : str;
    }

    private static UUID v(UUID uuid) {
        return w(uuid) ? AbstractC0728j.f3237b : uuid;
    }

    private static boolean w(UUID uuid) {
        return Build.VERSION.SDK_INT < 27 && Objects.equals(uuid, AbstractC0728j.f3238c);
    }

    private static void y(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    @Override // Q1.A
    public synchronized void a() {
        int i10 = this.f13503c - 1;
        this.f13503c = i10;
        if (i10 == 0) {
            this.f13502b.release();
        }
    }

    @Override // Q1.A
    public Map b(byte[] bArr) {
        return this.f13502b.queryKeyStatus(bArr);
    }

    @Override // Q1.A
    public A.d c() {
        MediaDrm.ProvisionRequest provisionRequest = this.f13502b.getProvisionRequest();
        return new A.d(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // Q1.A
    public byte[] d() {
        return this.f13502b.openSession();
    }

    @Override // Q1.A
    public void e(byte[] bArr, byte[] bArr2) {
        this.f13502b.restoreKeys(bArr, bArr2);
    }

    @Override // Q1.A
    public void f(byte[] bArr, K1 k10) {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                a.b(this.f13502b, bArr, k10);
            } catch (UnsupportedOperationException unused) {
                AbstractC0899v.i("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // Q1.A
    public void g(byte[] bArr) throws DeniedByServerException {
        this.f13502b.provideProvisionResponse(bArr);
    }

    @Override // Q1.A
    public int h() {
        return 2;
    }

    @Override // Q1.A
    public void i(final A.b bVar) {
        this.f13502b.setOnEventListener(bVar == null ? null : new MediaDrm.OnEventListener() { // from class: Q1.E
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i10, int i11, byte[] bArr2) {
                J.p(this.f13498a, bVar, mediaDrm, bArr, i10, i11, bArr2);
            }
        });
    }

    @Override // Q1.A
    public boolean k(byte[] bArr, String str) throws Throwable {
        if (Build.VERSION.SDK_INT >= 31 && B()) {
            MediaDrm mediaDrm = this.f13502b;
            return a.a(mediaDrm, str, mediaDrm.getSecurityLevel(bArr));
        }
        MediaCrypto mediaCrypto = null;
        try {
            try {
                MediaCrypto mediaCrypto2 = new MediaCrypto(v(this.f13501a), bArr);
                try {
                    boolean zRequiresSecureDecoderComponent = mediaCrypto2.requiresSecureDecoderComponent(str);
                    mediaCrypto2.release();
                    return zRequiresSecureDecoderComponent;
                } catch (MediaCryptoException unused) {
                    mediaCrypto = mediaCrypto2;
                    boolean z10 = !this.f13501a.equals(AbstractC0728j.f3238c);
                    if (mediaCrypto != null) {
                        mediaCrypto.release();
                    }
                    return z10;
                } catch (Throwable th) {
                    th = th;
                    mediaCrypto = mediaCrypto2;
                    if (mediaCrypto != null) {
                        mediaCrypto.release();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (MediaCryptoException unused2) {
        }
    }

    @Override // Q1.A
    public void l(byte[] bArr) {
        this.f13502b.closeSession(bArr);
    }

    @Override // Q1.A
    public byte[] m(byte[] bArr, byte[] bArr2) {
        if (AbstractC0728j.f3238c.equals(this.f13501a)) {
            bArr2 = AbstractC1245a.b(bArr2);
        }
        return this.f13502b.provideKeyResponse(bArr, bArr2);
    }

    @Override // Q1.A
    public A.a n(byte[] bArr, List list, int i10, HashMap map) throws NotProvisionedException {
        C0734p.b bVarA;
        byte[] bArrT;
        String strU;
        if (list != null) {
            bVarA = A(this.f13501a, list);
            bArrT = t(this.f13501a, (byte[]) AbstractC0879a.e(bVarA.f3284u));
            strU = u(this.f13501a, bVarA.f3283t);
        } else {
            bVarA = null;
            bArrT = null;
            strU = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f13502b.getKeyRequest(bArr, bArrT, strU, i10, map);
        byte[] bArrS = s(this.f13501a, keyRequest.getData());
        String strR = r(keyRequest.getDefaultUrl());
        if (TextUtils.isEmpty(strR) && bVarA != null && !TextUtils.isEmpty(bVarA.f3282s)) {
            strR = bVarA.f3282s;
        }
        return new A.a(bArrS, strR, keyRequest.getRequestType());
    }

    @Override // Q1.A
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public B j(byte[] bArr) {
        return new B(v(this.f13501a), bArr);
    }

    public String z(String str) {
        return this.f13502b.getPropertyString(str);
    }
}
