package p262s8;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;
import p178m8.f;

/* JADX INFO: loaded from: classes2.dex */
public class a implements Closeable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private String f42985A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int[] f42986B;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private String[] f42988D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int[] f42989E;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Reader f42990q;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f42998y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f42999z;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f42991r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final char[] f42992s = new char[IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f42993t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f42994u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f42995v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f42996w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f42997x = 0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f42987C = 1;

    /* JADX INFO: renamed from: s8.a$a, reason: collision with other inner class name */
    class C0575a extends f {
        C0575a() {
        }

        @Override // p178m8.f
        public void a(a aVar) throws IOException {
            int iM = aVar.f42997x;
            if (iM == 0) {
                iM = aVar.m();
            }
            if (iM == 13) {
                aVar.f42997x = 9;
                return;
            }
            if (iM == 12) {
                aVar.f42997x = 8;
                return;
            }
            if (iM == 14) {
                aVar.f42997x = 10;
                return;
            }
            throw new IllegalStateException("Expected a name but was " + aVar.x0() + aVar.S());
        }
    }

    static {
        f.f39425a = new C0575a();
    }

    public a(Reader reader) {
        int[] iArr = new int[32];
        this.f42986B = iArr;
        iArr[0] = 6;
        this.f42988D = new String[32];
        this.f42989E = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.f42990q = reader;
    }

    private String B(boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('$');
        int i10 = 0;
        while (true) {
            int i11 = this.f42987C;
            if (i10 >= i11) {
                return sb2.toString();
            }
            int i12 = this.f42986B[i10];
            if (i12 == 1 || i12 == 2) {
                int i13 = this.f42989E[i10];
                if (z10 && i13 > 0 && i10 == i11 - 1) {
                    i13--;
                }
                sb2.append('[');
                sb2.append(i13);
                sb2.append(']');
            } else if (i12 == 3 || i12 == 4 || i12 == 5) {
                sb2.append('.');
                String str = this.f42988D[i10];
                if (str != null) {
                    sb2.append(str);
                }
            }
            i10++;
        }
    }

    private int B0() {
        String str;
        String str2;
        int i10;
        char c10 = this.f42992s[this.f42993t];
        if (c10 == 't' || c10 == 'T') {
            str = "true";
            str2 = "TRUE";
            i10 = 5;
        } else if (c10 == 'f' || c10 == 'F') {
            str = "false";
            str2 = "FALSE";
            i10 = 6;
        } else {
            if (c10 != 'n' && c10 != 'N') {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i10 = 7;
        }
        int length = str.length();
        for (int i11 = 1; i11 < length; i11++) {
            if (this.f42993t + i11 >= this.f42994u && !u(i11 + 1)) {
                return 0;
            }
            char c11 = this.f42992s[this.f42993t + i11];
            if (c11 != str.charAt(i11) && c11 != str2.charAt(i11)) {
                return 0;
            }
        }
        if ((this.f42993t + length < this.f42994u || u(length + 1)) && P(this.f42992s[this.f42993t + length])) {
            return 0;
        }
        this.f42993t += length;
        this.f42997x = i10;
        return i10;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:85:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x00da  */
    /* JADX WARN: Code duplicated, block: B:91:0x00e1  */
    private int G0() {
        char c10;
        int i10;
        char[] cArr = this.f42992s;
        int i11 = this.f42993t;
        int i12 = this.f42994u;
        int i13 = 0;
        int i14 = 0;
        char c11 = 0;
        boolean z10 = false;
        int i15 = 1;
        long j10 = 0;
        while (true) {
            char c12 = 2;
            if (i11 + i14 != i12) {
                c10 = cArr[i11 + i14];
                i10 = i13;
                if (c10 != '+') {
                    if (c10 != 'E' || c10 == 'e') {
                        if (c11 == 2 && c11 != 4) {
                            return i10;
                        }
                        c11 = 5;
                    } else if (c10 == '-') {
                        c12 = 6;
                        if (c11 == 0) {
                            c11 = 1;
                            z10 = true;
                        } else if (c11 != 5) {
                            return i10;
                        }
                    } else if (c10 != '.') {
                        if (c10 < '0' || c10 > '9') {
                            if (!P(c10)) {
                                break;
                            }
                            return i10;
                        }
                        if (c11 == 1 || c11 == 0) {
                            j10 = -(c10 - '0');
                        } else if (c11 == 2) {
                            if (j10 == 0) {
                                return i10;
                            }
                            long j11 = (10 * j10) - ((long) (c10 - '0'));
                            i15 &= (j10 > -922337203685477580L || (j10 == -922337203685477580L && j11 < j10)) ? 1 : i10;
                            j10 = j11;
                        } else if (c11 == 3) {
                            c11 = 4;
                        } else if (c11 == 5 || c11 == 6) {
                            c11 = 7;
                        }
                    } else {
                        if (c11 != 2) {
                            return i10;
                        }
                        c11 = 3;
                    }
                    i14++;
                    i13 = i10;
                } else {
                    c12 = 6;
                    if (c11 != 5) {
                        return i10;
                    }
                }
                c11 = c12;
                i14++;
                i13 = i10;
            } else {
                if (i14 == cArr.length) {
                    return i13;
                }
                if (!u(i14 + 1)) {
                    i10 = i13;
                    break;
                }
                i11 = this.f42993t;
                i12 = this.f42994u;
                c10 = cArr[i11 + i14];
                i10 = i13;
                if (c10 != '+') {
                    if (c10 != 'E') {
                        if (c11 == 2) {
                        }
                        c11 = 5;
                    } else {
                        if (c11 == 2) {
                        }
                        c11 = 5;
                    }
                    i14++;
                    i13 = i10;
                } else {
                    c12 = 6;
                    if (c11 != 5) {
                        return i10;
                    }
                }
                c11 = c12;
                i14++;
                i13 = i10;
            }
        }
        if (c11 == 2 && i15 != 0 && ((j10 != Long.MIN_VALUE || z10) && (j10 != 0 || !z10))) {
            if (!z10) {
                j10 = -j10;
            }
            this.f42998y = j10;
            this.f42993t += i14;
            this.f42997x = 15;
            return 15;
        }
        if (c11 != 2 && c11 != 4 && c11 != 7) {
            return i10;
        }
        this.f42999z = i14;
        this.f42997x = 16;
        return 16;
    }

    private void M0(int i10) {
        int i11 = this.f42987C;
        int[] iArr = this.f42986B;
        if (i11 == iArr.length) {
            int i12 = i11 * 2;
            this.f42986B = Arrays.copyOf(iArr, i12);
            this.f42989E = Arrays.copyOf(this.f42989E, i12);
            this.f42988D = (String[]) Arrays.copyOf(this.f42988D, i12);
        }
        int[] iArr2 = this.f42986B;
        int i13 = this.f42987C;
        this.f42987C = i13 + 1;
        iArr2[i13] = i10;
    }

    private char N0() throws IOException {
        int i10;
        if (this.f42993t == this.f42994u && !u(1)) {
            throw Z0("Unterminated escape sequence");
        }
        char[] cArr = this.f42992s;
        int i11 = this.f42993t;
        int i12 = i11 + 1;
        this.f42993t = i12;
        char c10 = cArr[i11];
        if (c10 == '\n') {
            this.f42995v++;
            this.f42996w = i12;
            return c10;
        }
        if (c10 == '\"' || c10 == '\'' || c10 == '/' || c10 == '\\') {
            return c10;
        }
        if (c10 == 'b') {
            return '\b';
        }
        if (c10 == 'f') {
            return '\f';
        }
        if (c10 == 'n') {
            return '\n';
        }
        if (c10 == 'r') {
            return '\r';
        }
        if (c10 == 't') {
            return '\t';
        }
        if (c10 != 'u') {
            throw Z0("Invalid escape sequence");
        }
        if (i11 + 5 > this.f42994u && !u(4)) {
            throw Z0("Unterminated escape sequence");
        }
        int i13 = this.f42993t;
        int i14 = i13 + 4;
        char c11 = 0;
        while (i13 < i14) {
            char c12 = this.f42992s[i13];
            char c13 = (char) (c11 << 4);
            if (c12 >= '0' && c12 <= '9') {
                i10 = c12 - '0';
            } else if (c12 >= 'a' && c12 <= 'f') {
                i10 = c12 - 'W';
            } else {
                if (c12 < 'A' || c12 > 'F') {
                    throw new NumberFormatException("\\u" + new String(this.f42992s, this.f42993t, 4));
                }
                i10 = c12 - '7';
            }
            c11 = (char) (c13 + i10);
            i13++;
        }
        this.f42993t += 4;
        return c11;
    }

    private boolean P(char c10) throws IOException {
        if (c10 == '\t' || c10 == '\n' || c10 == '\f' || c10 == '\r' || c10 == ' ') {
            return false;
        }
        if (c10 != '#') {
            if (c10 == ',') {
                return false;
            }
            if (c10 != '/' && c10 != '=') {
                if (c10 == '{' || c10 == '}' || c10 == ':') {
                    return false;
                }
                if (c10 != ';') {
                    switch (c10) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        e();
        return false;
    }

    private void R0(char c10) throws IOException {
        char[] cArr = this.f42992s;
        do {
            int i10 = this.f42993t;
            int i11 = this.f42994u;
            while (i10 < i11) {
                int i12 = i10 + 1;
                char c11 = cArr[i10];
                if (c11 == c10) {
                    this.f42993t = i12;
                    return;
                }
                if (c11 == '\\') {
                    this.f42993t = i12;
                    N0();
                    i10 = this.f42993t;
                    i11 = this.f42994u;
                } else {
                    if (c11 == '\n') {
                        this.f42995v++;
                        this.f42996w = i12;
                    }
                    i10 = i12;
                }
            }
            this.f42993t = i10;
        } while (u(1));
        throw Z0("Unterminated string");
    }

    private boolean V0(String str) {
        int length = str.length();
        while (true) {
            if (this.f42993t + length > this.f42994u && !u(length)) {
                return false;
            }
            char[] cArr = this.f42992s;
            int i10 = this.f42993t;
            if (cArr[i10] != '\n') {
                for (int i11 = 0; i11 < length; i11++) {
                    if (this.f42992s[this.f42993t + i11] == str.charAt(i11)) {
                    }
                }
                return true;
            }
            this.f42995v++;
            this.f42996w = i10 + 1;
            this.f42993t++;
        }
    }

    private void W0() {
        char c10;
        do {
            if (this.f42993t >= this.f42994u && !u(1)) {
                return;
            }
            char[] cArr = this.f42992s;
            int i10 = this.f42993t;
            int i11 = i10 + 1;
            this.f42993t = i11;
            c10 = cArr[i10];
            if (c10 == '\n') {
                this.f42995v++;
                this.f42996w = i11;
                return;
            }
        } while (c10 != '\r');
    }

    private void X0() throws IOException {
        do {
            int i10 = 0;
            while (true) {
                int i11 = this.f42993t;
                if (i11 + i10 < this.f42994u) {
                    char c10 = this.f42992s[i11 + i10];
                    if (c10 != '\t' && c10 != '\n' && c10 != '\f' && c10 != '\r' && c10 != ' ') {
                        if (c10 != '#') {
                            if (c10 != ',') {
                                if (c10 != '/' && c10 != '=') {
                                    if (c10 != '{' && c10 != '}' && c10 != ':') {
                                        if (c10 != ';') {
                                            switch (c10) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i10++;
                                                    break;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        e();
                    }
                    this.f42993t += i10;
                    return;
                }
                this.f42993t = i11 + i10;
            }
        } while (u(1));
    }

    private IOException Z0(String str) throws d {
        throw new d(str + S());
    }

    private int b0(boolean z10) throws IOException {
        char[] cArr = this.f42992s;
        int i10 = this.f42993t;
        int i11 = this.f42994u;
        while (true) {
            if (i10 == i11) {
                this.f42993t = i10;
                if (!u(1)) {
                    if (!z10) {
                        return -1;
                    }
                    throw new EOFException("End of input" + S());
                }
                i10 = this.f42993t;
                i11 = this.f42994u;
            }
            int i12 = i10 + 1;
            char c10 = cArr[i10];
            if (c10 == '\n') {
                this.f42995v++;
                this.f42996w = i12;
            } else if (c10 != ' ' && c10 != '\r' && c10 != '\t') {
                if (c10 == '/') {
                    this.f42993t = i12;
                    if (i12 == i11) {
                        this.f42993t = i10;
                        boolean zU = u(2);
                        this.f42993t++;
                        if (!zU) {
                        }
                        return c10;
                    }
                    e();
                    int i13 = this.f42993t;
                    char c11 = cArr[i13];
                    if (c11 == '*') {
                        this.f42993t = i13 + 1;
                        if (!V0("*/")) {
                            throw Z0("Unterminated comment");
                        }
                        i10 = this.f42993t + 2;
                        i11 = this.f42994u;
                    } else {
                        if (c11 != '/') {
                            return c10;
                        }
                        this.f42993t = i13 + 1;
                        W0();
                        i10 = this.f42993t;
                        i11 = this.f42994u;
                    }
                } else {
                    if (c10 != '#') {
                        this.f42993t = i12;
                        return c10;
                    }
                    this.f42993t = i12;
                    e();
                    W0();
                    i10 = this.f42993t;
                    i11 = this.f42994u;
                }
            }
            i10 = i12;
        }
    }

    private void e() throws IOException {
        if (!this.f42991r) {
            throw Z0("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private void j() throws IOException {
        b0(true);
        int i10 = this.f42993t;
        this.f42993t = i10 - 1;
        if (i10 + 4 <= this.f42994u || u(5)) {
            int i11 = this.f42993t;
            char[] cArr = this.f42992s;
            if (cArr[i11] == ')' && cArr[i11 + 1] == ']' && cArr[i11 + 2] == '}' && cArr[i11 + 3] == '\'' && cArr[i11 + 4] == '\n') {
                this.f42993t = i11 + 5;
            }
        }
    }

    private String p0(char c10) throws IOException {
        int i10;
        char[] cArr = this.f42992s;
        StringBuilder sb2 = null;
        do {
            int i11 = this.f42993t;
            int i12 = this.f42994u;
            while (true) {
                int i13 = i12;
                i10 = i11;
                while (true) {
                    if (i11 < i13) {
                        int i14 = i11 + 1;
                        char c11 = cArr[i11];
                        if (c11 == c10) {
                            this.f42993t = i14;
                            int i15 = (i14 - i10) - 1;
                            if (sb2 == null) {
                                return new String(cArr, i10, i15);
                            }
                            sb2.append(cArr, i10, i15);
                            return sb2.toString();
                        }
                        if (c11 == '\\') {
                            this.f42993t = i14;
                            int i16 = i14 - i10;
                            int i17 = i16 - 1;
                            if (sb2 == null) {
                                sb2 = new StringBuilder(Math.max(i16 * 2, 16));
                            }
                            sb2.append(cArr, i10, i17);
                            sb2.append(N0());
                            i11 = this.f42993t;
                            i12 = this.f42994u;
                        } else {
                            if (c11 == '\n') {
                                this.f42995v++;
                                this.f42996w = i14;
                            }
                            i11 = i14;
                        }
                    }
                }
            }
            if (sb2 == null) {
                sb2 = new StringBuilder(Math.max((i11 - i10) * 2, 16));
            }
            sb2.append(cArr, i10, i11 - i10);
            this.f42993t = i11;
        } while (u(1));
        throw Z0("Unterminated string");
    }

    private boolean u(int i10) throws IOException {
        int i11;
        int i12;
        char[] cArr = this.f42992s;
        int i13 = this.f42996w;
        int i14 = this.f42993t;
        this.f42996w = i13 - i14;
        int i15 = this.f42994u;
        if (i15 != i14) {
            int i16 = i15 - i14;
            this.f42994u = i16;
            System.arraycopy(cArr, i14, cArr, 0, i16);
        } else {
            this.f42994u = 0;
        }
        this.f42993t = 0;
        do {
            Reader reader = this.f42990q;
            int i17 = this.f42994u;
            int i18 = reader.read(cArr, i17, cArr.length - i17);
            if (i18 == -1) {
                return false;
            }
            i11 = this.f42994u + i18;
            this.f42994u = i11;
            if (this.f42995v == 0 && (i12 = this.f42996w) == 0 && i11 > 0 && cArr[0] == 65279) {
                this.f42993t++;
                this.f42996w = i12 + 1;
                i10++;
            }
        } while (i11 < i10);
        return true;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    private String v0() throws IOException {
        String string;
        StringBuilder sb2 = null;
        int i10 = 0;
        while (true) {
            int i11 = 0;
            while (true) {
                int i12 = this.f42993t;
                if (i12 + i11 < this.f42994u) {
                    char c10 = this.f42992s[i12 + i11];
                    if (c10 != '\t' && c10 != '\n' && c10 != '\f' && c10 != '\r' && c10 != ' ') {
                        if (c10 != '#') {
                            if (c10 != ',') {
                                if (c10 != '/' && c10 != '=') {
                                    if (c10 != '{' && c10 != '}' && c10 != ':') {
                                        if (c10 != ';') {
                                            switch (c10) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i11++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        e();
                    }
                    i10 = i11;
                } else if (i11 >= this.f42992s.length) {
                    if (sb2 == null) {
                        sb2 = new StringBuilder(Math.max(i11, 16));
                    }
                    sb2.append(this.f42992s, this.f42993t, i11);
                    this.f42993t += i11;
                    if (!u(1)) {
                    }
                } else if (!u(i11 + 1)) {
                    i10 = i11;
                }
                if (sb2 == null) {
                    string = new String(this.f42992s, this.f42993t, i10);
                } else {
                    sb2.append(this.f42992s, this.f42993t, i10);
                    string = sb2.toString();
                }
                this.f42993t += i10;
                return string;
            }
        }
    }

    public String E() {
        return B(true);
    }

    public boolean J() throws IOException {
        int iM = this.f42997x;
        if (iM == 0) {
            iM = m();
        }
        return (iM == 2 || iM == 4 || iM == 17) ? false : true;
    }

    public final boolean M() {
        return this.f42991r;
    }

    public final void Q0(boolean z10) {
        this.f42991r = z10;
    }

    String S() {
        return " at line " + (this.f42995v + 1) + " column " + ((this.f42993t - this.f42996w) + 1) + " path " + z();
    }

    public boolean T() throws IOException {
        int iM = this.f42997x;
        if (iM == 0) {
            iM = m();
        }
        if (iM == 5) {
            this.f42997x = 0;
            int[] iArr = this.f42989E;
            int i10 = this.f42987C - 1;
            iArr[i10] = iArr[i10] + 1;
            return true;
        }
        if (iM == 6) {
            this.f42997x = 0;
            int[] iArr2 = this.f42989E;
            int i11 = this.f42987C - 1;
            iArr2[i11] = iArr2[i11] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + x0() + S());
    }

    public double U() throws IOException {
        int iM = this.f42997x;
        if (iM == 0) {
            iM = m();
        }
        if (iM == 15) {
            this.f42997x = 0;
            int[] iArr = this.f42989E;
            int i10 = this.f42987C - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f42998y;
        }
        if (iM == 16) {
            this.f42985A = new String(this.f42992s, this.f42993t, this.f42999z);
            this.f42993t += this.f42999z;
        } else if (iM == 8 || iM == 9) {
            this.f42985A = p0(iM == 8 ? '\'' : '\"');
        } else if (iM == 10) {
            this.f42985A = v0();
        } else if (iM != 11) {
            throw new IllegalStateException("Expected a double but was " + x0() + S());
        }
        this.f42997x = 11;
        double d10 = Double.parseDouble(this.f42985A);
        if (!this.f42991r && (Double.isNaN(d10) || Double.isInfinite(d10))) {
            throw new d("JSON forbids NaN and infinities: " + d10 + S());
        }
        this.f42985A = null;
        this.f42997x = 0;
        int[] iArr2 = this.f42989E;
        int i11 = this.f42987C - 1;
        iArr2[i11] = iArr2[i11] + 1;
        return d10;
    }

    public int W() throws IOException {
        int iM = this.f42997x;
        if (iM == 0) {
            iM = m();
        }
        if (iM == 15) {
            long j10 = this.f42998y;
            int i10 = (int) j10;
            if (j10 == i10) {
                this.f42997x = 0;
                int[] iArr = this.f42989E;
                int i11 = this.f42987C - 1;
                iArr[i11] = iArr[i11] + 1;
                return i10;
            }
            throw new NumberFormatException("Expected an int but was " + this.f42998y + S());
        }
        if (iM == 16) {
            this.f42985A = new String(this.f42992s, this.f42993t, this.f42999z);
            this.f42993t += this.f42999z;
        } else {
            if (iM != 8 && iM != 9 && iM != 10) {
                throw new IllegalStateException("Expected an int but was " + x0() + S());
            }
            if (iM == 10) {
                this.f42985A = v0();
            } else {
                this.f42985A = p0(iM == 8 ? '\'' : '\"');
            }
            try {
                int i12 = Integer.parseInt(this.f42985A);
                this.f42997x = 0;
                int[] iArr2 = this.f42989E;
                int i13 = this.f42987C - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return i12;
            } catch (NumberFormatException unused) {
            }
        }
        this.f42997x = 11;
        double d10 = Double.parseDouble(this.f42985A);
        int i14 = (int) d10;
        if (i14 != d10) {
            throw new NumberFormatException("Expected an int but was " + this.f42985A + S());
        }
        this.f42985A = null;
        this.f42997x = 0;
        int[] iArr3 = this.f42989E;
        int i15 = this.f42987C - 1;
        iArr3[i15] = iArr3[i15] + 1;
        return i14;
    }

    public long Y() throws IOException {
        int iM = this.f42997x;
        if (iM == 0) {
            iM = m();
        }
        if (iM == 15) {
            this.f42997x = 0;
            int[] iArr = this.f42989E;
            int i10 = this.f42987C - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f42998y;
        }
        if (iM == 16) {
            this.f42985A = new String(this.f42992s, this.f42993t, this.f42999z);
            this.f42993t += this.f42999z;
        } else {
            if (iM != 8 && iM != 9 && iM != 10) {
                throw new IllegalStateException("Expected a long but was " + x0() + S());
            }
            if (iM == 10) {
                this.f42985A = v0();
            } else {
                this.f42985A = p0(iM == 8 ? '\'' : '\"');
            }
            try {
                long j10 = Long.parseLong(this.f42985A);
                this.f42997x = 0;
                int[] iArr2 = this.f42989E;
                int i11 = this.f42987C - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return j10;
            } catch (NumberFormatException unused) {
            }
        }
        this.f42997x = 11;
        double d10 = Double.parseDouble(this.f42985A);
        long j11 = (long) d10;
        if (j11 != d10) {
            throw new NumberFormatException("Expected a long but was " + this.f42985A + S());
        }
        this.f42985A = null;
        this.f42997x = 0;
        int[] iArr3 = this.f42989E;
        int i12 = this.f42987C - 1;
        iArr3[i12] = iArr3[i12] + 1;
        return j11;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void Y0() throws IOException {
        int i10 = 0;
        do {
            int iM = this.f42997x;
            if (iM == 0) {
                iM = m();
            }
            switch (iM) {
                case 1:
                    M0(3);
                    i10++;
                    this.f42997x = 0;
                    break;
                case 2:
                    if (i10 == 0) {
                        this.f42988D[this.f42987C - 1] = null;
                    }
                    this.f42987C--;
                    i10--;
                    this.f42997x = 0;
                    break;
                case 3:
                    M0(1);
                    i10++;
                    this.f42997x = 0;
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    this.f42987C--;
                    i10--;
                    this.f42997x = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case 15:
                default:
                    this.f42997x = 0;
                    break;
                case 8:
                    R0('\'');
                    this.f42997x = 0;
                    break;
                case 9:
                    R0('\"');
                    this.f42997x = 0;
                    break;
                case 10:
                    X0();
                    this.f42997x = 0;
                    break;
                case 12:
                    R0('\'');
                    if (i10 == 0) {
                        this.f42988D[this.f42987C - 1] = "<skipped>";
                    }
                    this.f42997x = 0;
                    break;
                case 13:
                    R0('\"');
                    if (i10 == 0) {
                        this.f42988D[this.f42987C - 1] = "<skipped>";
                    }
                    this.f42997x = 0;
                    break;
                case 14:
                    X0();
                    if (i10 == 0) {
                        this.f42988D[this.f42987C - 1] = "<skipped>";
                    }
                    this.f42997x = 0;
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                    this.f42993t += this.f42999z;
                    this.f42997x = 0;
                    break;
                case 17:
                    break;
            }
            return;
        } while (i10 > 0);
        int[] iArr = this.f42989E;
        int i11 = this.f42987C - 1;
        iArr[i11] = iArr[i11] + 1;
    }

    public void a() throws IOException {
        int iM = this.f42997x;
        if (iM == 0) {
            iM = m();
        }
        if (iM == 3) {
            M0(1);
            this.f42989E[this.f42987C - 1] = 0;
            this.f42997x = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + x0() + S());
        }
    }

    public String a0() throws IOException {
        String strP0;
        int iM = this.f42997x;
        if (iM == 0) {
            iM = m();
        }
        if (iM == 14) {
            strP0 = v0();
        } else if (iM == 12) {
            strP0 = p0('\'');
        } else {
            if (iM != 13) {
                throw new IllegalStateException("Expected a name but was " + x0() + S());
            }
            strP0 = p0('\"');
        }
        this.f42997x = 0;
        this.f42988D[this.f42987C - 1] = strP0;
        return strP0;
    }

    public void b() throws IOException {
        int iM = this.f42997x;
        if (iM == 0) {
            iM = m();
        }
        if (iM == 1) {
            M0(3);
            this.f42997x = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + x0() + S());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f42997x = 0;
        this.f42986B[0] = 8;
        this.f42987C = 1;
        this.f42990q.close();
    }

    int m() throws IOException {
        int iB0;
        int[] iArr = this.f42986B;
        int i10 = this.f42987C;
        int i11 = iArr[i10 - 1];
        if (i11 == 1) {
            iArr[i10 - 1] = 2;
        } else if (i11 == 2) {
            int iB1 = b0(true);
            if (iB1 != 44) {
                if (iB1 != 59) {
                    if (iB1 != 93) {
                        throw Z0("Unterminated array");
                    }
                    this.f42997x = 4;
                    return 4;
                }
                e();
            }
        } else {
            if (i11 == 3 || i11 == 5) {
                iArr[i10 - 1] = 4;
                if (i11 == 5 && (iB0 = b0(true)) != 44) {
                    if (iB0 != 59) {
                        if (iB0 != 125) {
                            throw Z0("Unterminated object");
                        }
                        this.f42997x = 2;
                        return 2;
                    }
                    e();
                }
                int iB2 = b0(true);
                if (iB2 == 34) {
                    this.f42997x = 13;
                    return 13;
                }
                if (iB2 == 39) {
                    e();
                    this.f42997x = 12;
                    return 12;
                }
                if (iB2 == 125) {
                    if (i11 == 5) {
                        throw Z0("Expected name");
                    }
                    this.f42997x = 2;
                    return 2;
                }
                e();
                this.f42993t--;
                if (!P((char) iB2)) {
                    throw Z0("Expected name");
                }
                this.f42997x = 14;
                return 14;
            }
            if (i11 == 4) {
                iArr[i10 - 1] = 5;
                int iB3 = b0(true);
                if (iB3 != 58) {
                    if (iB3 != 61) {
                        throw Z0("Expected ':'");
                    }
                    e();
                    if (this.f42993t < this.f42994u || u(1)) {
                        char[] cArr = this.f42992s;
                        int i12 = this.f42993t;
                        if (cArr[i12] == '>') {
                            this.f42993t = i12 + 1;
                        }
                    }
                }
            } else if (i11 == 6) {
                if (this.f42991r) {
                    j();
                }
                this.f42986B[this.f42987C - 1] = 7;
            } else if (i11 == 7) {
                if (b0(false) == -1) {
                    this.f42997x = 17;
                    return 17;
                }
                e();
                this.f42993t--;
            } else if (i11 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iB4 = b0(true);
        if (iB4 == 34) {
            this.f42997x = 9;
            return 9;
        }
        if (iB4 == 39) {
            e();
            this.f42997x = 8;
            return 8;
        }
        if (iB4 != 44 && iB4 != 59) {
            if (iB4 == 91) {
                this.f42997x = 3;
                return 3;
            }
            if (iB4 != 93) {
                if (iB4 == 123) {
                    this.f42997x = 1;
                    return 1;
                }
                this.f42993t--;
                int iB5 = B0();
                if (iB5 != 0) {
                    return iB5;
                }
                int iG0 = G0();
                if (iG0 != 0) {
                    return iG0;
                }
                if (!P(this.f42992s[this.f42993t])) {
                    throw Z0("Expected value");
                }
                e();
                this.f42997x = 10;
                return 10;
            }
            if (i11 == 1) {
                this.f42997x = 4;
                return 4;
            }
        }
        if (i11 != 1 && i11 != 2) {
            throw Z0("Unexpected value");
        }
        e();
        this.f42993t--;
        this.f42997x = 7;
        return 7;
    }

    public void o() throws IOException {
        int iM = this.f42997x;
        if (iM == 0) {
            iM = m();
        }
        if (iM != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + x0() + S());
        }
        int i10 = this.f42987C;
        this.f42987C = i10 - 1;
        int[] iArr = this.f42989E;
        int i11 = i10 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f42997x = 0;
    }

    public void o0() throws IOException {
        int iM = this.f42997x;
        if (iM == 0) {
            iM = m();
        }
        if (iM == 7) {
            this.f42997x = 0;
            int[] iArr = this.f42989E;
            int i10 = this.f42987C - 1;
            iArr[i10] = iArr[i10] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + x0() + S());
    }

    public String r0() throws IOException {
        String str;
        int iM = this.f42997x;
        if (iM == 0) {
            iM = m();
        }
        if (iM == 10) {
            str = v0();
        } else if (iM == 8) {
            str = p0('\'');
        } else if (iM == 9) {
            str = p0('\"');
        } else if (iM == 11) {
            str = this.f42985A;
            this.f42985A = null;
        } else if (iM == 15) {
            str = Long.toString(this.f42998y);
        } else {
            if (iM != 16) {
                throw new IllegalStateException("Expected a string but was " + x0() + S());
            }
            str = new String(this.f42992s, this.f42993t, this.f42999z);
            this.f42993t += this.f42999z;
        }
        this.f42997x = 0;
        int[] iArr = this.f42989E;
        int i10 = this.f42987C - 1;
        iArr[i10] = iArr[i10] + 1;
        return str;
    }

    public void s() throws IOException {
        int iM = this.f42997x;
        if (iM == 0) {
            iM = m();
        }
        if (iM != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + x0() + S());
        }
        int i10 = this.f42987C;
        int i11 = i10 - 1;
        this.f42987C = i11;
        this.f42988D[i11] = null;
        int[] iArr = this.f42989E;
        int i12 = i10 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f42997x = 0;
    }

    public String toString() {
        return getClass().getSimpleName() + S();
    }

    public b x0() throws IOException {
        int iM = this.f42997x;
        if (iM == 0) {
            iM = m();
        }
        switch (iM) {
            case 1:
                return b.BEGIN_OBJECT;
            case 2:
                return b.END_OBJECT;
            case 3:
                return b.BEGIN_ARRAY;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return b.END_ARRAY;
            case 5:
            case 6:
                return b.BOOLEAN;
            case 7:
                return b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return b.STRING;
            case 12:
            case 13:
            case 14:
                return b.NAME;
            case 15:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                return b.NUMBER;
            case 17:
                return b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public String z() {
        return B(false);
    }
}
