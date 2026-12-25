package p256s2;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteArrayOutputStream f42813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DataOutputStream f42814b;

    public c() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING);
        this.f42813a = byteArrayOutputStream;
        this.f42814b = new DataOutputStream(byteArrayOutputStream);
    }

    private static void b(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    public byte[] a(a aVar) {
        this.f42813a.reset();
        try {
            b(this.f42814b, aVar.f42807a);
            String str = aVar.f42808b;
            if (str == null) {
                str = "";
            }
            b(this.f42814b, str);
            this.f42814b.writeLong(aVar.f42809c);
            this.f42814b.writeLong(aVar.f42810d);
            this.f42814b.write(aVar.f42811e);
            this.f42814b.flush();
            return this.f42813a.toByteArray();
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }
}
