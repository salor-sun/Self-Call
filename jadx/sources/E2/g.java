package E2;

import D1.C0739v;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class g implements r.a {
    @Override // E2.r.a
    public boolean b(C0739v c0739v) {
        String str = c0739v.f3357o;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // E2.r.a
    public r c(C0739v c0739v) {
        String str = c0739v.f3357o;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                    return new G2.a(c0739v.f3360r);
                case "application/pgs":
                    return new H2.a();
                case "application/x-mp4-vtt":
                    return new N2.a();
                case "text/vtt":
                    return new N2.g();
                case "application/x-quicktime-tx3g":
                    return new L2.a(c0739v.f3360r);
                case "text/x-ssa":
                    return new I2.b(c0739v.f3360r);
                case "application/vobsub":
                    return new M2.a(c0739v.f3360r);
                case "application/x-subrip":
                    return new J2.a();
                case "application/ttml+xml":
                    return new K2.d();
            }
        }
        throw new IllegalArgumentException("Unsupported MIME type: " + str);
    }

    @Override // E2.r.a
    public int d(C0739v c0739v) {
        String str = c0739v.f3357o;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                case "application/pgs":
                case "application/x-mp4-vtt":
                    return 2;
                case "text/vtt":
                    return 1;
                case "application/x-quicktime-tx3g":
                    return 2;
                case "text/x-ssa":
                    return 1;
                case "application/vobsub":
                    return 2;
                case "application/x-subrip":
                case "application/ttml+xml":
                    return 1;
            }
        }
        throw new IllegalArgumentException("Unsupported MIME type: " + str);
    }
}
