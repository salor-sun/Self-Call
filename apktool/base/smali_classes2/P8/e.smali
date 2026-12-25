.class public abstract LP8/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Lk8/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lk8/d;

    .line 2
    .line 3
    invoke-direct {v0}, Lk8/d;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LP8/e;->a:Lk8/d;

    .line 7
    .line 8
    return-void
.end method

.method public static final synthetic a(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, LP8/e;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b()Lk8/d;
    .locals 1

    .line 1
    sget-object v0, LP8/e;->a:Lk8/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic c(Ljava/lang/String;)Ljava/net/HttpURLConnection;
    .locals 0

    .line 1
    invoke-static {p0}, LP8/e;->f(Ljava/lang/String;)Ljava/net/HttpURLConnection;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LP8/e;->g(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final e(Ljava/lang/String;)Ljava/lang/String;
    .locals 7

    .line 1
    sget-object v0, Lvc/d;->b:Ljava/nio/charset/Charset;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/nio/charset/Charset;->name()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p0, v0}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string p0, "encode(...)"

    .line 12
    .line 13
    invoke-static {v1, p0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/4 v5, 0x4

    .line 17
    const/4 v6, 0x0

    .line 18
    const-string v2, "+"

    .line 19
    .line 20
    const-string v3, "%20"

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    invoke-static/range {v1 .. v6}, Lvc/q;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method private static final f(Ljava/lang/String;)Ljava/net/HttpURLConnection;
    .locals 1

    .line 1
    new-instance v0, Ljava/net/URL;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const-string v0, "null cannot be cast to non-null type java.net.HttpURLConnection"

    .line 11
    .line 12
    invoke-static {p0, v0}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    check-cast p0, Ljava/net/HttpURLConnection;

    .line 16
    .line 17
    return-object p0
.end method

.method private static final g(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    return-object p1

    .line 4
    :cond_0
    return-object p0
.end method

.method public static final h(LM8/T1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-static {}, Lxc/c0;->b()Lxc/J;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LP8/e$b;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, p2, p1, v2}, LP8/e$b;-><init>(LM8/T1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;LQa/e;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1, p3}, Lxc/i;->f(LQa/i;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static synthetic i(LM8/T1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;LQa/e;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    sget-object p2, LP8/e$a;->z:LP8/e$a;

    .line 6
    .line 7
    :cond_0
    invoke-static {p0, p1, p2, p3}, LP8/e;->h(LM8/T1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static final j(LM8/E1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-static {}, Lxc/c0;->b()Lxc/J;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LP8/e$d;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, p2, p1, v2}, LP8/e$d;-><init>(LM8/E1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;LQa/e;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1, p3}, Lxc/i;->f(LQa/i;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static synthetic k(LM8/E1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;LQa/e;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    sget-object p2, LP8/e$c;->z:LP8/e$c;

    .line 6
    .line 7
    :cond_0
    invoke-static {p0, p1, p2, p3}, LP8/e;->j(LM8/E1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
