package p264sa;

import Xa.c;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import kotlin.Pair;
import p026bb.n;
import p166la.p;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    private static final File a(File file, String str) throws IOException {
        File file2 = new File(file, str);
        Pair pairE = p.f38880a.e(str);
        String str2 = (String) pairE.getFirst();
        String str3 = (String) pairE.getSecond();
        int i10 = 2;
        while (file2.exists()) {
            file2 = new File(file, str2 + "_" + i10 + str3);
            i10++;
            if (i10 > 32767) {
                throw new IOException("File name suffix limit reached (32767)");
            }
        }
        return file2;
    }

    public static final File b(File file, File file2) throws IOException {
        n.g(file, "<this>");
        n.g(file2, "destinationDirectory");
        String name = file.getName();
        n.f(name, "getName(...)");
        File fileA = a(file2, name);
        FileChannel channel = new FileInputStream(file).getChannel();
        try {
            FileChannel channel2 = new FileOutputStream(fileA).getChannel();
            try {
                if (channel.transferTo(0L, channel.size(), channel2) == channel.size()) {
                    c.a(channel2, null);
                    c.a(channel, null);
                    return fileA;
                }
                fileA.delete();
                throw new IOException("Could not save file to " + file2 + " Not enough space.");
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    c.a(channel2, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
        try {
            throw th3;
        } catch (Throwable th4) {
            c.a(channel, th3);
            throw th4;
        }
    }

    public static final File c(File file, File file2) throws IOException {
        n.g(file, "<this>");
        n.g(file2, "destinationDirectory");
        File fileB = b(file, file2);
        file.delete();
        return fileB;
    }
}
