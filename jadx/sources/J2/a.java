package J2;

import E2.d;
import E2.r;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.H;
import G1.InterfaceC0891m;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
public final class a implements r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f7779d = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pattern f7780e = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StringBuilder f7781a = new StringBuilder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f7782b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final H f7783c = new H();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x007b  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e6  */
    private F1.a d(Spanned spanned, String str) {
        byte b10;
        byte b11;
        F1.a.b bVarO = new F1.a.b().o(spanned);
        if (str == null) {
            return bVarO.a();
        }
        switch (str) {
            case "{\an1}":
                b10 = 0;
                break;
            case "{\an2}":
                b10 = 6;
                break;
            case "{\an3}":
                b10 = 3;
                break;
            case "{\an4}":
                b10 = 1;
                break;
            case "{\an5}":
                b10 = 7;
                break;
            case "{\an6}":
                b10 = 4;
                break;
            case "{\an7}":
                b10 = 2;
                break;
            case "{\an8}":
                b10 = 8;
                break;
            case "{\an9}":
                b10 = 5;
                break;
            default:
                b10 = -1;
                break;
        }
        if (b10 == 0 || b10 == 1 || b10 == 2) {
            bVarO.l(0);
        } else if (b10 == 3 || b10 == 4 || b10 == 5) {
            bVarO.l(2);
        } else {
            bVarO.l(1);
        }
        switch (str) {
            case "{\an1}":
                b11 = 0;
                break;
            case "{\an2}":
                b11 = 1;
                break;
            case "{\an3}":
                b11 = 2;
                break;
            case "{\an4}":
                b11 = 6;
                break;
            case "{\an5}":
                b11 = 7;
                break;
            case "{\an6}":
                b11 = 8;
                break;
            case "{\an7}":
                b11 = 3;
                break;
            case "{\an8}":
                b11 = 4;
                break;
            case "{\an9}":
                b11 = 5;
                break;
            default:
                b11 = -1;
                break;
        }
        if (b11 == 0 || b11 == 1 || b11 == 2) {
            bVarO.i(2);
        } else if (b11 == 3 || b11 == 4 || b11 == 5) {
            bVarO.i(0);
        } else {
            bVarO.i(1);
        }
        return bVarO.k(f(bVarO.d())).h(f(bVarO.c()), 0).a();
    }

    private Charset e(H h10) {
        Charset charsetW = h10.W();
        return charsetW != null ? charsetW : StandardCharsets.UTF_8;
    }

    public static float f(int i10) {
        if (i10 == 0) {
            return 0.08f;
        }
        if (i10 == 1) {
            return 0.5f;
        }
        if (i10 == 2) {
            return 0.92f;
        }
        throw new IllegalArgumentException();
    }

    private static long g(Matcher matcher, int i10) {
        String strGroup = matcher.group(i10 + 1);
        long j10 = (strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L) + (Long.parseLong((String) AbstractC0879a.e(matcher.group(i10 + 2))) * 60000) + (Long.parseLong((String) AbstractC0879a.e(matcher.group(i10 + 3))) * 1000);
        String strGroup2 = matcher.group(i10 + 4);
        if (strGroup2 != null) {
            j10 += Long.parseLong(strGroup2);
        }
        return j10 * 1000;
    }

    private String h(String str, ArrayList arrayList) {
        String strTrim = str.trim();
        StringBuilder sb2 = new StringBuilder(strTrim);
        Matcher matcher = f7780e.matcher(strTrim);
        int i10 = 0;
        while (matcher.find()) {
            String strGroup = matcher.group();
            arrayList.add(strGroup);
            int iStart = matcher.start() - i10;
            int length = strGroup.length();
            sb2.replace(iStart, iStart + length, "");
            i10 += length;
        }
        return sb2.toString();
    }

    @Override // E2.r
    public int b() {
        return 1;
    }

    @Override // E2.r
    public void c(byte[] bArr, int i10, int i11, r.b bVar, InterfaceC0891m interfaceC0891m) {
        long j10;
        String str;
        this.f7783c.Z(bArr, i10 + i11);
        this.f7783c.b0(i10);
        Charset charsetE = e(this.f7783c);
        long j11 = -9223372036854775807L;
        ArrayList arrayList = (bVar.f4538a == -9223372036854775807L || !bVar.f4539b) ? null : new ArrayList();
        while (true) {
            String strY = this.f7783c.y(charsetE);
            if (strY == null) {
                break;
            }
            if (!strY.isEmpty()) {
                try {
                    Integer.parseInt(strY);
                    String strY2 = this.f7783c.y(charsetE);
                    if (strY2 == null) {
                        AbstractC0899v.i("SubripParser", "Unexpected end");
                        break;
                    }
                    Matcher matcher = f7779d.matcher(strY2);
                    if (matcher.matches()) {
                        long jG = g(matcher, 1);
                        long jG2 = g(matcher, 6);
                        int i12 = 0;
                        this.f7781a.setLength(0);
                        this.f7782b.clear();
                        String strY3 = this.f7783c.y(charsetE);
                        while (!TextUtils.isEmpty(strY3)) {
                            if (this.f7781a.length() > 0) {
                                this.f7781a.append("<br>");
                            }
                            this.f7781a.append(h(strY3, this.f7782b));
                            strY3 = this.f7783c.y(charsetE);
                        }
                        Spanned spannedFromHtml = Html.fromHtml(this.f7781a.toString());
                        while (true) {
                            if (i12 >= this.f7782b.size()) {
                                str = null;
                                break;
                            }
                            str = (String) this.f7782b.get(i12);
                            if (str.matches("\\{\\\\an[1-9]\\}")) {
                                break;
                            } else {
                                i12++;
                            }
                        }
                        j10 = j11;
                        long j12 = bVar.f4538a;
                        if (j12 == j10 || jG2 >= j12) {
                            interfaceC0891m.accept(new d(AbstractC1937u.G(d(spannedFromHtml, str)), jG, jG2 - jG));
                        } else if (arrayList != null) {
                            arrayList.add(new d(AbstractC1937u.G(d(spannedFromHtml, str)), jG, jG2 - jG));
                        }
                    } else {
                        j10 = j11;
                        AbstractC0899v.i("SubripParser", "Skipping invalid timing: " + strY2);
                    }
                    j11 = j10;
                } catch (NumberFormatException unused) {
                    j10 = j11;
                    AbstractC0899v.i("SubripParser", "Skipping invalid index: " + strY);
                }
            }
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                interfaceC0891m.accept((d) it.next());
            }
        }
    }
}
