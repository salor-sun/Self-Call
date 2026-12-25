package p059e1;

import android.text.SpannableStringBuilder;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final m f34359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f34360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f34361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final a f34362g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final a f34363h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f34364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f34365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f34366c;

    /* JADX INFO: renamed from: e1.a$a, reason: collision with other inner class name */
    public static final class C0450a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f34367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f34368b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private m f34369c;

        public C0450a() {
            c(a.e(Locale.getDefault()));
        }

        private static a b(boolean z10) {
            return z10 ? a.f34363h : a.f34362g;
        }

        private void c(boolean z10) {
            this.f34367a = z10;
            this.f34369c = a.f34359d;
            this.f34368b = 2;
        }

        public a a() {
            return (this.f34368b == 2 && this.f34369c == a.f34359d) ? b(this.f34367a) : new a(this.f34367a, this.f34368b, this.f34369c);
        }
    }

    private static class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f34370f = new byte[1792];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CharSequence f34371a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f34372b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f34373c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f34374d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private char f34375e;

        static {
            for (int i10 = 0; i10 < 1792; i10++) {
                f34370f[i10] = Character.getDirectionality(i10);
            }
        }

        b(CharSequence charSequence, boolean z10) {
            this.f34371a = charSequence;
            this.f34372b = z10;
            this.f34373c = charSequence.length();
        }

        private static byte c(char c10) {
            return c10 < 1792 ? f34370f[c10] : Character.getDirectionality(c10);
        }

        private byte f() {
            char cCharAt;
            int i10 = this.f34374d;
            do {
                int i11 = this.f34374d;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f34371a;
                int i12 = i11 - 1;
                this.f34374d = i12;
                cCharAt = charSequence.charAt(i12);
                this.f34375e = cCharAt;
                if (cCharAt == '&') {
                    return (byte) 12;
                }
            } while (cCharAt != ';');
            this.f34374d = i10;
            this.f34375e = ';';
            return (byte) 13;
        }

        private byte g() {
            char cCharAt;
            do {
                int i10 = this.f34374d;
                if (i10 >= this.f34373c) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f34371a;
                this.f34374d = i10 + 1;
                cCharAt = charSequence.charAt(i10);
                this.f34375e = cCharAt;
            } while (cCharAt != ';');
            return (byte) 12;
        }

        private byte h() {
            char cCharAt;
            int i10 = this.f34374d;
            while (true) {
                int i11 = this.f34374d;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f34371a;
                int i12 = i11 - 1;
                this.f34374d = i12;
                char cCharAt2 = charSequence.charAt(i12);
                this.f34375e = cCharAt2;
                if (cCharAt2 == '<') {
                    return (byte) 12;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i13 = this.f34374d;
                        if (i13 <= 0) {
                            break;
                        }
                        CharSequence charSequence2 = this.f34371a;
                        int i14 = i13 - 1;
                        this.f34374d = i14;
                        cCharAt = charSequence2.charAt(i14);
                        this.f34375e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
            this.f34374d = i10;
            this.f34375e = '>';
            return (byte) 13;
        }

        private byte i() {
            char cCharAt;
            int i10 = this.f34374d;
            while (true) {
                int i11 = this.f34374d;
                if (i11 >= this.f34373c) {
                    this.f34374d = i10;
                    this.f34375e = '<';
                    return (byte) 13;
                }
                CharSequence charSequence = this.f34371a;
                this.f34374d = i11 + 1;
                char cCharAt2 = charSequence.charAt(i11);
                this.f34375e = cCharAt2;
                if (cCharAt2 == '>') {
                    return (byte) 12;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i12 = this.f34374d;
                        if (i12 >= this.f34373c) {
                            break;
                        }
                        CharSequence charSequence2 = this.f34371a;
                        this.f34374d = i12 + 1;
                        cCharAt = charSequence2.charAt(i12);
                        this.f34375e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
        }

        byte a() {
            char cCharAt = this.f34371a.charAt(this.f34374d - 1);
            this.f34375e = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f34371a, this.f34374d);
                this.f34374d -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f34374d--;
            byte bC = c(this.f34375e);
            if (!this.f34372b) {
                return bC;
            }
            char c10 = this.f34375e;
            if (c10 == '>') {
                return h();
            }
            return c10 == ';' ? f() : bC;
        }

        byte b() {
            char cCharAt = this.f34371a.charAt(this.f34374d);
            this.f34375e = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.f34371a, this.f34374d);
                this.f34374d += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.f34374d++;
            byte bC = c(this.f34375e);
            if (!this.f34372b) {
                return bC;
            }
            char c10 = this.f34375e;
            if (c10 == '<') {
                return i();
            }
            return c10 == '&' ? g() : bC;
        }

        int d() {
            this.f34374d = 0;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            while (this.f34374d < this.f34373c && i10 == 0) {
                byte b10 = b();
                if (b10 != 0) {
                    if (b10 == 1 || b10 == 2) {
                        if (i12 == 0) {
                            return 1;
                        }
                    } else if (b10 != 9) {
                        switch (b10) {
                            case 14:
                            case 15:
                                i12++;
                                i11 = -1;
                                continue;
                            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                            case 17:
                                i12++;
                                i11 = 1;
                                continue;
                            case 18:
                                i12--;
                                i11 = 0;
                                continue;
                        }
                    }
                } else if (i12 == 0) {
                    return -1;
                }
                i10 = i12;
            }
            if (i10 == 0) {
                return 0;
            }
            if (i11 != 0) {
                return i11;
            }
            while (this.f34374d > 0) {
                switch (a()) {
                    case 14:
                    case 15:
                        if (i10 == i12) {
                            return -1;
                        }
                        break;
                    case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                    case 17:
                        if (i10 == i12) {
                            return 1;
                        }
                        break;
                    case 18:
                        i12++;
                        continue;
                    default:
                        continue;
                }
                i12--;
            }
            return 0;
        }

        int e() {
            this.f34374d = this.f34373c;
            int i10 = 0;
            while (true) {
                int i11 = i10;
                while (this.f34374d > 0) {
                    byte bA = a();
                    if (bA == 0) {
                        if (i10 == 0) {
                            return -1;
                        }
                        if (i11 == 0) {
                        }
                    } else if (bA == 1 || bA == 2) {
                        if (i10 == 0) {
                            return 1;
                        }
                        if (i11 == 0) {
                        }
                    } else if (bA != 9) {
                        switch (bA) {
                            case 14:
                            case 15:
                                if (i11 == i10) {
                                    return -1;
                                }
                                i10--;
                                break;
                            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                            case 17:
                                if (i11 == i10) {
                                    return 1;
                                }
                                i10--;
                                break;
                            case 18:
                                i10++;
                                break;
                            default:
                                if (i11 != 0) {
                                }
                                break;
                        }
                    } else {
                        continue;
                    }
                }
                return 0;
            }
        }
    }

    static {
        m mVar = n.f34387c;
        f34359d = mVar;
        f34360e = Character.toString((char) 8206);
        f34361f = Character.toString((char) 8207);
        f34362g = new a(false, 2, mVar);
        f34363h = new a(true, 2, mVar);
    }

    a(boolean z10, int i10, m mVar) {
        this.f34364a = z10;
        this.f34365b = i10;
        this.f34366c = mVar;
    }

    private static int a(CharSequence charSequence) {
        return new b(charSequence, false).d();
    }

    private static int b(CharSequence charSequence) {
        return new b(charSequence, false).e();
    }

    public static a c() {
        return new C0450a().a();
    }

    static boolean e(Locale locale) {
        return o.a(locale) == 1;
    }

    private String f(CharSequence charSequence, m mVar) {
        boolean zIsRtl = mVar.isRtl(charSequence, 0, charSequence.length());
        if (!this.f34364a && (zIsRtl || b(charSequence) == 1)) {
            return f34360e;
        }
        if (this.f34364a) {
            return (!zIsRtl || b(charSequence) == -1) ? f34361f : "";
        }
        return "";
    }

    private String g(CharSequence charSequence, m mVar) {
        boolean zIsRtl = mVar.isRtl(charSequence, 0, charSequence.length());
        if (!this.f34364a && (zIsRtl || a(charSequence) == 1)) {
            return f34360e;
        }
        if (this.f34364a) {
            return (!zIsRtl || a(charSequence) == -1) ? f34361f : "";
        }
        return "";
    }

    public boolean d() {
        return (this.f34365b & 2) != 0;
    }

    public CharSequence h(CharSequence charSequence) {
        return i(charSequence, this.f34366c, true);
    }

    public CharSequence i(CharSequence charSequence, m mVar, boolean z10) {
        if (charSequence == null) {
            return null;
        }
        boolean zIsRtl = mVar.isRtl(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (d() && z10) {
            spannableStringBuilder.append((CharSequence) g(charSequence, zIsRtl ? n.f34386b : n.f34385a));
        }
        if (zIsRtl != this.f34364a) {
            spannableStringBuilder.append(zIsRtl ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z10) {
            spannableStringBuilder.append((CharSequence) f(charSequence, zIsRtl ? n.f34386b : n.f34385a));
        }
        return spannableStringBuilder;
    }

    public String j(String str) {
        return k(str, this.f34366c, true);
    }

    public String k(String str, m mVar, boolean z10) {
        if (str == null) {
            return null;
        }
        return i(str, mVar, z10).toString();
    }
}
