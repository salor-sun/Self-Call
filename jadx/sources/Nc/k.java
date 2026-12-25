package Nc;

import Hc.A;
import java.net.ProtocolException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f11770d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f11771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f11773c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final k a(String str) throws ProtocolException {
            A a10;
            int i10;
            String strSubstring;
            n.g(str, "statusLine");
            if (q.N(str, "HTTP/1.", false, 2, null)) {
                i10 = 9;
                if (str.length() < 9 || str.charAt(8) != ' ') {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
                int iCharAt = str.charAt(7) - '0';
                if (iCharAt == 0) {
                    a10 = A.HTTP_1_0;
                } else {
                    if (iCharAt != 1) {
                        throw new ProtocolException("Unexpected status line: " + str);
                    }
                    a10 = A.HTTP_1_1;
                }
            } else {
                if (!q.N(str, "ICY ", false, 2, null)) {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
                a10 = A.HTTP_1_0;
                i10 = 4;
            }
            int i11 = i10 + 3;
            if (str.length() < i11) {
                throw new ProtocolException("Unexpected status line: " + str);
            }
            try {
                String strSubstring2 = str.substring(i10, i11);
                n.f(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                int i12 = Integer.parseInt(strSubstring2);
                if (str.length() <= i11) {
                    strSubstring = "";
                } else {
                    if (str.charAt(i11) != ' ') {
                        throw new ProtocolException("Unexpected status line: " + str);
                    }
                    strSubstring = str.substring(i10 + 4);
                    n.f(strSubstring, "this as java.lang.String).substring(startIndex)");
                }
                return new k(a10, i12, strSubstring);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: " + str);
            }
        }

        private a() {
        }
    }

    public k(A a10, int i10, String str) {
        n.g(a10, "protocol");
        n.g(str, "message");
        this.f11771a = a10;
        this.f11772b = i10;
        this.f11773c = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.f11771a == A.HTTP_1_0) {
            sb2.append("HTTP/1.0");
        } else {
            sb2.append("HTTP/1.1");
        }
        sb2.append(' ');
        sb2.append(this.f11772b);
        sb2.append(' ');
        sb2.append(this.f11773c);
        String string = sb2.toString();
        n.f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
