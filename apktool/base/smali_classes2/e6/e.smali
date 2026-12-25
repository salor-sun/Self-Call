.class public final Le6/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Le6/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Le6/e;

    .line 2
    .line 3
    invoke-direct {v0}, Le6/e;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Le6/e;->a:Le6/e;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final a()LHc/z;
    .locals 1

    .line 1
    invoke-static {}, Le6/e;->c()LHc/z$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LHc/z$a;->c()LHc/z;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public static final b(Landroid/content/Context;)LHc/z;
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Le6/e;->d(Landroid/content/Context;)LHc/z$a;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, LHc/z$a;->c()LHc/z;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static final c()LHc/z$a;
    .locals 4

    .line 1
    new-instance v0, LHc/z$a;

    .line 2
    .line 3
    invoke-direct {v0}, LHc/z$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 7
    .line 8
    const-wide/16 v2, 0x0

    .line 9
    .line 10
    invoke-virtual {v0, v2, v3, v1}, LHc/z$a;->f(JLjava/util/concurrent/TimeUnit;)LHc/z$a;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, v2, v3, v1}, LHc/z$a;->P(JLjava/util/concurrent/TimeUnit;)LHc/z$a;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0, v2, v3, v1}, LHc/z$a;->Q(JLjava/util/concurrent/TimeUnit;)LHc/z$a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    new-instance v1, Le6/j;

    .line 23
    .line 24
    invoke-direct {v1}, Le6/j;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, LHc/z$a;->g(LHc/n;)LHc/z$a;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0
.end method

.method public static final d(Landroid/content/Context;)LHc/z$a;
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/high16 v0, 0xa00000

    .line 7
    .line 8
    invoke-static {p0, v0}, Le6/e;->e(Landroid/content/Context;I)LHc/z$a;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static final e(Landroid/content/Context;I)LHc/z$a;
    .locals 4

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Le6/e;->c()LHc/z$a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    new-instance v1, Ljava/io/File;

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    const-string v2, "http-cache"

    .line 20
    .line 21
    invoke-direct {v1, p0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    new-instance p0, LHc/c;

    .line 25
    .line 26
    int-to-long v2, p1

    .line 27
    invoke-direct {p0, v1, v2, v3}, LHc/c;-><init>(Ljava/io/File;J)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p0}, LHc/z$a;->d(LHc/c;)LHc/z$a;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method
