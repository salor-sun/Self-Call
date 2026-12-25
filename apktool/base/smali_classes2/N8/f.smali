.class public final LN8/f;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lab/a;

.field private final b:Lkotlin/jvm/functions/Function2;

.field private final c:Lkotlin/jvm/functions/Function2;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Lab/a;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V
    .locals 1

    .line 1
    const-string v0, "onIsActive"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onSuccess"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "onFailure"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LN8/f;->a:Lab/a;

    .line 20
    .line 21
    iput-object p2, p0, LN8/f;->b:Lkotlin/jvm/functions/Function2;

    .line 22
    .line 23
    iput-object p3, p0, LN8/f;->c:Lkotlin/jvm/functions/Function2;

    .line 24
    .line 25
    return-void
.end method

.method public static synthetic a()LMa/D;
    .locals 1

    .line 1
    invoke-static {}, LN8/f;->e()LMa/D;

    move-result-object v0

    return-object v0
.end method

.method public static synthetic b()LMa/D;
    .locals 1

    .line 1
    invoke-static {}, LN8/f;->h()LMa/D;

    move-result-object v0

    return-object v0
.end method

.method public static synthetic d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    new-instance p2, LN8/d;

    .line 6
    .line 7
    invoke-direct {p2}, LN8/d;-><init>()V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0, p1, p2}, LN8/f;->c(Ljava/lang/Throwable;Lab/a;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private static final e()LMa/D;
    .locals 1

    .line 1
    sget-object v0, LMa/D;->a:LMa/D;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic g(LN8/f;Ljava/lang/Object;Lab/a;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    new-instance p2, LN8/e;

    .line 6
    .line 7
    invoke-direct {p2}, LN8/e;-><init>()V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0, p1, p2}, LN8/f;->f(Ljava/lang/Object;Lab/a;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private static final h()LMa/D;
    .locals 1

    .line 1
    sget-object v0, LMa/D;->a:LMa/D;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public final c(Ljava/lang/Throwable;Lab/a;)V
    .locals 1

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "beforeResume"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LN8/f;->c:Lkotlin/jvm/functions/Function2;

    .line 12
    .line 13
    invoke-interface {v0, p1, p2}, Lkotlin/jvm/functions/Function2;->w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final f(Ljava/lang/Object;Lab/a;)V
    .locals 1

    .line 1
    const-string v0, "beforeResume"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN8/f;->b:Lkotlin/jvm/functions/Function2;

    .line 7
    .line 8
    invoke-interface {v0, p1, p2}, Lkotlin/jvm/functions/Function2;->w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    return-void
.end method
