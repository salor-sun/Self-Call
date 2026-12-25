package p102h2;

import D1.H;
import G1.Y;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p298v2.e;
import p298v2.k;

/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f36826c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36827a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36828b = -1;

    private boolean b(String str) {
        Matcher matcher = f36826c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i10 = Integer.parseInt((String) Y.l(matcher.group(1)), 16);
            int i11 = Integer.parseInt((String) Y.l(matcher.group(2)), 16);
            if (i10 <= 0 && i11 <= 0) {
                return false;
            }
            this.f36827a = i10;
            this.f36828b = i11;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public boolean a() {
        return (this.f36827a == -1 || this.f36828b == -1) ? false : true;
    }

    public boolean c(H h10) {
        for (int i10 = 0; i10 < h10.e(); i10++) {
            H.a aVarD = h10.d(i10);
            if (aVarD instanceof e) {
                e eVar = (e) aVarD;
                if ("iTunSMPB".equals(eVar.f44573c) && b(eVar.f44574d)) {
                    return true;
                }
            } else if (aVarD instanceof k) {
                k kVar = (k) aVarD;
                if ("com.apple.iTunes".equals(kVar.f44586b) && "iTunSMPB".equals(kVar.f44587c) && b(kVar.f44588d)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }
}
