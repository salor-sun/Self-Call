package B2;

import G1.AbstractC0899v;
import G1.H;
import java.nio.ByteBuffer;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f1186a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1187b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f1188c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final UUID[] f1189d;

        a(UUID uuid, int i10, byte[] bArr, UUID[] uuidArr) {
            this.f1186a = uuid;
            this.f1187b = i10;
            this.f1188c = bArr;
            this.f1189d = uuidArr;
        }
    }

    public static byte[] a(UUID uuid, byte[] bArr) {
        return b(uuid, null, bArr);
    }

    public static byte[] b(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(1886614376);
        byteBufferAllocate.putInt(uuidArr != null ? 16777216 : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr == null || bArr.length == 0) {
            byteBufferAllocate.putInt(0);
        } else {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    public static boolean c(byte[] bArr) {
        return d(bArr) != null;
    }

    public static a d(byte[] bArr) {
        UUID[] uuidArr;
        H h10 = new H(bArr);
        if (h10.j() < 32) {
            return null;
        }
        h10.b0(0);
        int iA = h10.a();
        int iV = h10.v();
        if (iV != iA) {
            AbstractC0899v.i("PsshAtomUtil", "Advertised atom size (" + iV + ") does not match buffer size: " + iA);
            return null;
        }
        int iV2 = h10.v();
        if (iV2 != 1886614376) {
            AbstractC0899v.i("PsshAtomUtil", "Atom type is not pssh: " + iV2);
            return null;
        }
        int iQ = b.q(h10.v());
        if (iQ > 1) {
            AbstractC0899v.i("PsshAtomUtil", "Unsupported pssh version: " + iQ);
            return null;
        }
        UUID uuid = new UUID(h10.F(), h10.F());
        if (iQ == 1) {
            int iQ2 = h10.Q();
            uuidArr = new UUID[iQ2];
            for (int i10 = 0; i10 < iQ2; i10++) {
                uuidArr[i10] = new UUID(h10.F(), h10.F());
            }
        } else {
            uuidArr = null;
        }
        int iQ3 = h10.Q();
        int iA2 = h10.a();
        if (iQ3 == iA2) {
            byte[] bArr2 = new byte[iQ3];
            h10.q(bArr2, 0, iQ3);
            return new a(uuid, iQ, bArr2, uuidArr);
        }
        AbstractC0899v.i("PsshAtomUtil", "Atom data size (" + iQ3 + ") does not match the bytes left: " + iA2);
        return null;
    }

    public static byte[] e(byte[] bArr, UUID uuid) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return null;
        }
        if (uuid.equals(aVarD.f1186a)) {
            return aVarD.f1188c;
        }
        AbstractC0899v.i("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + aVarD.f1186a + ".");
        return null;
    }

    public static UUID f(byte[] bArr) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return null;
        }
        return aVarD.f1186a;
    }

    public static int g(byte[] bArr) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return -1;
        }
        return aVarD.f1187b;
    }
}
