package p096ga;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;
import p026bb.n;
import p308vc.C3086d;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static final byte[] a(UUID uuid) {
        n.g(uuid, "uuid");
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[16]);
        byteBufferWrap.putLong(uuid.getMostSignificantBits());
        byteBufferWrap.putLong(uuid.getLeastSignificantBits());
        byte[] bArrArray = byteBufferWrap.array();
        n.f(bArrArray, "array(...)");
        return bArrArray;
    }

    public static final UUID b(UUID uuid, String str) throws NoSuchAlgorithmException {
        n.g(uuid, "namespace");
        n.g(str, "name");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        messageDigest.update(a(uuid));
        byte[] bytes = str.getBytes(C3086d.f44783b);
        n.f(bytes, "getBytes(...)");
        messageDigest.update(bytes);
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest[6] = (byte) ((bArrDigest[6] & 15) | 80);
        bArrDigest[8] = (byte) ((bArrDigest[8] & 63) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrDigest);
        return new UUID(byteBufferWrap.getLong(), byteBufferWrap.getLong());
    }
}
