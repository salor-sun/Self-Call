.class public final LB0/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LB0/h$b;


# instance fields
.field private final a:LB0/w;

.field private final b:LB0/x;

.field private final c:LB0/G;

.field private final d:LB0/n;

.field private final e:LB0/v;

.field private final f:Lkotlin/jvm/functions/Function1;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(LB0/w;LB0/x;LB0/G;LB0/n;LB0/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LB0/k;->a:LB0/w;

    .line 3
    iput-object p2, p0, LB0/k;->b:LB0/x;

    .line 4
    iput-object p3, p0, LB0/k;->c:LB0/G;

    .line 5
    iput-object p4, p0, LB0/k;->d:LB0/n;

    .line 6
    iput-object p5, p0, LB0/k;->e:LB0/v;

    .line 7
    new-instance p1, LB0/i;

    invoke-direct {p1, p0}, LB0/i;-><init>(LB0/k;)V

    iput-object p1, p0, LB0/k;->f:Lkotlin/jvm/functions/Function1;

    return-void
.end method

.method public synthetic constructor <init>(LB0/w;LB0/x;LB0/G;LB0/n;LB0/v;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 6

    and-int/lit8 p7, p6, 0x2

    if-eqz p7, :cond_0

    .line 8
    sget-object p2, LB0/x;->a:LB0/x$a;

    invoke-virtual {p2}, LB0/x$a;->a()LB0/x;

    move-result-object p2

    :cond_0
    move-object v2, p2

    and-int/lit8 p2, p6, 0x4

    if-eqz p2, :cond_1

    .line 9
    invoke-static {}, LB0/l;->b()LB0/G;

    move-result-object p3

    :cond_1
    move-object v3, p3

    and-int/lit8 p2, p6, 0x8

    if-eqz p2, :cond_2

    .line 10
    new-instance p4, LB0/n;

    invoke-static {}, LB0/l;->a()LB0/e;

    move-result-object p2

    const/4 p3, 0x0

    const/4 p7, 0x2

    invoke-direct {p4, p2, p3, p7, p3}, LB0/n;-><init>(LB0/e;LQa/i;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    :cond_2
    move-object v4, p4

    and-int/lit8 p2, p6, 0x10

    if-eqz p2, :cond_3

    .line 11
    new-instance p5, LB0/v;

    invoke-direct {p5}, LB0/v;-><init>()V

    :cond_3
    move-object v0, p0

    move-object v1, p1

    move-object v5, p5

    .line 12
    invoke-direct/range {v0 .. v5}, LB0/k;-><init>(LB0/w;LB0/x;LB0/G;LB0/n;LB0/v;)V

    return-void
.end method

.method public static synthetic c(LB0/k;LB0/E;Lkotlin/jvm/functions/Function1;)LB0/H;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LB0/k;->g(LB0/k;LB0/E;Lkotlin/jvm/functions/Function1;)LB0/H;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic d(LB0/k;LB0/E;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LB0/k;->e(LB0/k;LB0/E;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private static final e(LB0/k;LB0/E;)Ljava/lang/Object;
    .locals 8

    .line 1
    const/16 v6, 0x1e

    .line 2
    .line 3
    const/4 v7, 0x0

    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    move-object v0, p1

    .line 10
    invoke-static/range {v0 .. v7}, LB0/E;->b(LB0/E;LB0/h;LB0/r;IILjava/lang/Object;ILjava/lang/Object;)LB0/E;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-direct {p0, p1}, LB0/k;->f(LB0/E;)LG/c2;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-interface {p0}, LG/c2;->getValue()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method private final f(LB0/E;)LG/c2;
    .locals 2

    .line 1
    iget-object v0, p0, LB0/k;->c:LB0/G;

    .line 2
    .line 3
    new-instance v1, LB0/j;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, LB0/j;-><init>(LB0/k;LB0/E;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1, v1}, LB0/G;->b(LB0/E;Lkotlin/jvm/functions/Function1;)LG/c2;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method private static final g(LB0/k;LB0/E;Lkotlin/jvm/functions/Function1;)LB0/H;
    .locals 3

    .line 1
    iget-object v0, p0, LB0/k;->d:LB0/n;

    .line 2
    .line 3
    iget-object v1, p0, LB0/k;->a:LB0/w;

    .line 4
    .line 5
    iget-object v2, p0, LB0/k;->f:Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    invoke-virtual {v0, p1, v1, p2, v2}, LB0/n;->a(LB0/E;LB0/w;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LB0/H;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, LB0/k;->e:LB0/v;

    .line 14
    .line 15
    iget-object v1, p0, LB0/k;->a:LB0/w;

    .line 16
    .line 17
    iget-object p0, p0, LB0/k;->f:Lkotlin/jvm/functions/Function1;

    .line 18
    .line 19
    invoke-virtual {v0, p1, v1, p2, p0}, LB0/v;->a(LB0/E;LB0/w;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LB0/H;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string p1, "Could not load font"

    .line 29
    .line 30
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0

    .line 34
    :cond_1
    return-object v0
.end method


# virtual methods
.method public b(LB0/h;LB0/r;II)LG/c2;
    .locals 7

    .line 1
    new-instance v0, LB0/E;

    .line 2
    .line 3
    iget-object v1, p0, LB0/k;->b:LB0/x;

    .line 4
    .line 5
    invoke-interface {v1, p1}, LB0/x;->b(LB0/h;)LB0/h;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object p1, p0, LB0/k;->b:LB0/x;

    .line 10
    .line 11
    invoke-interface {p1, p2}, LB0/x;->c(LB0/r;)LB0/r;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget-object p1, p0, LB0/k;->b:LB0/x;

    .line 16
    .line 17
    invoke-interface {p1, p3}, LB0/x;->a(I)I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    iget-object p1, p0, LB0/k;->b:LB0/x;

    .line 22
    .line 23
    invoke-interface {p1, p4}, LB0/x;->d(I)I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    iget-object p1, p0, LB0/k;->a:LB0/w;

    .line 28
    .line 29
    invoke-interface {p1}, LB0/w;->a()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    const/4 v6, 0x0

    .line 34
    invoke-direct/range {v0 .. v6}, LB0/E;-><init>(LB0/h;LB0/r;IILjava/lang/Object;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 35
    .line 36
    .line 37
    invoke-direct {p0, v0}, LB0/k;->f(LB0/E;)LG/c2;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    return-object p1
.end method
