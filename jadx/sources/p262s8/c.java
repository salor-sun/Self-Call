package p262s8;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class c implements Closeable, Flushable {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final String[] f43012B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Writer f43014q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int[] f43015r = new int[32];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f43016s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f43017t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f43018u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f43019v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f43020w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f43021x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f43022y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Pattern f43013z = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final String[] f43011A = new String[IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT];

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f43011A[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f43011A;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f43012B = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        U(6);
        this.f43018u = ":";
        this.f43022y = true;
        Objects.requireNonNull(writer, "out == null");
        this.f43014q = writer;
    }

    private static boolean E(Class cls) {
        return cls == Integer.class || cls == Long.class || cls == Double.class || cls == Float.class || cls == Byte.class || cls == Short.class || cls == BigDecimal.class || cls == BigInteger.class || cls == AtomicInteger.class || cls == AtomicLong.class;
    }

    private void M() throws IOException {
        if (this.f43017t == null) {
            return;
        }
        this.f43014q.write(10);
        int i10 = this.f43016s;
        for (int i11 = 1; i11 < i10; i11++) {
            this.f43014q.write(this.f43017t);
        }
    }

    private void N0() throws IOException {
        if (this.f43021x != null) {
            a();
            p0(this.f43021x);
            this.f43021x = null;
        }
    }

    private c S(int i10, char c10) throws IOException {
        b();
        U(i10);
        this.f43014q.write(c10);
        return this;
    }

    private int T() {
        int i10 = this.f43016s;
        if (i10 != 0) {
            return this.f43015r[i10 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private void U(int i10) {
        int i11 = this.f43016s;
        int[] iArr = this.f43015r;
        if (i11 == iArr.length) {
            this.f43015r = Arrays.copyOf(iArr, i11 * 2);
        }
        int[] iArr2 = this.f43015r;
        int i12 = this.f43016s;
        this.f43016s = i12 + 1;
        iArr2[i12] = i10;
    }

    private void W(int i10) {
        this.f43015r[this.f43016s - 1] = i10;
    }

    private void a() throws IOException {
        int iT = T();
        if (iT == 5) {
            this.f43014q.write(44);
        } else if (iT != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        M();
        W(4);
    }

    private void b() throws IOException {
        int iT = T();
        if (iT == 1) {
            W(2);
            M();
            return;
        }
        if (iT == 2) {
            this.f43014q.append(',');
            M();
        } else {
            if (iT == 4) {
                this.f43014q.append((CharSequence) this.f43018u);
                W(5);
                return;
            }
            if (iT != 6) {
                if (iT != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f43019v) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            W(7);
        }
    }

    private c m(int i10, int i11, char c10) throws IOException {
        int iT = T();
        if (iT != i11 && iT != i10) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f43021x != null) {
            throw new IllegalStateException("Dangling name: " + this.f43021x);
        }
        this.f43016s--;
        if (iT == i11) {
            M();
        }
        this.f43014q.write(c10);
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    private void p0(String str) throws IOException {
        String str2;
        String[] strArr = this.f43020w ? f43012B : f43011A;
        this.f43014q.write(34);
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i10 < i11) {
                        this.f43014q.write(str, i10, i11 - i10);
                    }
                    this.f43014q.write(str2);
                    i10 = i11 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i10 < i11) {
                    this.f43014q.write(str, i10, i11 - i10);
                }
                this.f43014q.write(str2);
                i10 = i11 + 1;
            }
        }
        if (i10 < length) {
            this.f43014q.write(str, i10, length - i10);
        }
        this.f43014q.write(34);
    }

    public boolean B() {
        return this.f43019v;
    }

    public c B0(Number number) throws IOException {
        if (number == null) {
            return P();
        }
        N0();
        String string = number.toString();
        if (!string.equals("-Infinity") && !string.equals("Infinity") && !string.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (!E(cls) && !f43013z.matcher(string).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + string);
            }
        } else if (!this.f43019v) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + string);
        }
        b();
        this.f43014q.append((CharSequence) string);
        return this;
    }

    public c G0(String str) throws IOException {
        if (str == null) {
            return P();
        }
        N0();
        b();
        p0(str);
        return this;
    }

    public c J(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f43021x != null) {
            throw new IllegalStateException();
        }
        if (this.f43016s == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f43021x = str;
        return this;
    }

    public c M0(boolean z10) throws IOException {
        N0();
        b();
        this.f43014q.write(z10 ? "true" : "false");
        return this;
    }

    public c P() throws IOException {
        if (this.f43021x != null) {
            if (!this.f43022y) {
                this.f43021x = null;
                return this;
            }
            N0();
        }
        b();
        this.f43014q.write("null");
        return this;
    }

    public final void Y(boolean z10) {
        this.f43020w = z10;
    }

    public final void a0(String str) {
        if (str.length() == 0) {
            this.f43017t = null;
            this.f43018u = ":";
        } else {
            this.f43017t = str;
            this.f43018u = ": ";
        }
    }

    public final void b0(boolean z10) {
        this.f43019v = z10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f43014q.close();
        int i10 = this.f43016s;
        if (i10 > 1 || (i10 == 1 && this.f43015r[i10 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f43016s = 0;
    }

    public c e() throws IOException {
        N0();
        return S(1, '[');
    }

    public void flush() throws IOException {
        if (this.f43016s == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f43014q.flush();
    }

    public c j() throws IOException {
        N0();
        return S(3, '{');
    }

    public c o() {
        return m(1, 2, ']');
    }

    public final void o0(boolean z10) {
        this.f43022y = z10;
    }

    public c r0(double d10) throws IOException {
        N0();
        if (this.f43019v || !(Double.isNaN(d10) || Double.isInfinite(d10))) {
            b();
            this.f43014q.append((CharSequence) Double.toString(d10));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d10);
    }

    public c s() {
        return m(3, 5, '}');
    }

    public final boolean u() {
        return this.f43022y;
    }

    public c v0(long j10) throws IOException {
        N0();
        b();
        this.f43014q.write(Long.toString(j10));
        return this;
    }

    public c x0(Boolean bool) throws IOException {
        if (bool == null) {
            return P();
        }
        N0();
        b();
        this.f43014q.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    public final boolean z() {
        return this.f43020w;
    }
}
