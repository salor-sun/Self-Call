.class public abstract Ls/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Ls/m;

.field private static final b:Ls/n;

.field private static final c:Ls/o;

.field private static final d:Ls/p;

.field private static final e:Ls/m;

.field private static final f:Ls/n;

.field private static final g:Ls/o;

.field private static final h:Ls/p;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/high16 v0, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 2
    .line 3
    invoke-static {v0}, Ls/r;->a(F)Ls/m;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    sput-object v1, Ls/c;->a:Ls/m;

    .line 8
    .line 9
    invoke-static {v0, v0}, Ls/r;->b(FF)Ls/n;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    sput-object v1, Ls/c;->b:Ls/n;

    .line 14
    .line 15
    invoke-static {v0, v0, v0}, Ls/r;->c(FFF)Ls/o;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    sput-object v1, Ls/c;->c:Ls/o;

    .line 20
    .line 21
    invoke-static {v0, v0, v0, v0}, Ls/r;->d(FFFF)Ls/p;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Ls/c;->d:Ls/p;

    .line 26
    .line 27
    const/high16 v0, -0x800000    # Float.NEGATIVE_INFINITY

    .line 28
    .line 29
    invoke-static {v0}, Ls/r;->a(F)Ls/m;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    sput-object v1, Ls/c;->e:Ls/m;

    .line 34
    .line 35
    invoke-static {v0, v0}, Ls/r;->b(FF)Ls/n;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    sput-object v1, Ls/c;->f:Ls/n;

    .line 40
    .line 41
    invoke-static {v0, v0, v0}, Ls/r;->c(FFF)Ls/o;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    sput-object v1, Ls/c;->g:Ls/o;

    .line 46
    .line 47
    invoke-static {v0, v0, v0, v0}, Ls/r;->d(FFFF)Ls/p;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sput-object v0, Ls/c;->h:Ls/p;

    .line 52
    .line 53
    return-void
.end method

.method public static final a(FF)Ls/b;
    .locals 7

    .line 1
    new-instance v0, Ls/b;

    .line 2
    .line 3
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    sget-object p0, Lbb/h;->a:Lbb/h;

    .line 8
    .line 9
    invoke-static {p0}, Ls/p0;->M(Lbb/h;)Ls/V;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    const/16 v5, 0x8

    .line 18
    .line 19
    const/4 v6, 0x0

    .line 20
    const/4 v4, 0x0

    .line 21
    invoke-direct/range {v0 .. v6}, Ls/b;-><init>(Ljava/lang/Object;Ls/V;Ljava/lang/Object;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method public static synthetic b(FFILjava/lang/Object;)Ls/b;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x2

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const p1, 0x3c23d70a    # 0.01f

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-static {p0, p1}, Ls/c;->a(FF)Ls/b;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static final synthetic c()Ls/m;
    .locals 1

    .line 1
    sget-object v0, Ls/c;->e:Ls/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic d()Ls/n;
    .locals 1

    .line 1
    sget-object v0, Ls/c;->f:Ls/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic e()Ls/o;
    .locals 1

    .line 1
    sget-object v0, Ls/c;->g:Ls/o;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic f()Ls/p;
    .locals 1

    .line 1
    sget-object v0, Ls/c;->h:Ls/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic g()Ls/m;
    .locals 1

    .line 1
    sget-object v0, Ls/c;->a:Ls/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic h()Ls/n;
    .locals 1

    .line 1
    sget-object v0, Ls/c;->b:Ls/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic i()Ls/o;
    .locals 1

    .line 1
    sget-object v0, Ls/c;->c:Ls/o;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic j()Ls/p;
    .locals 1

    .line 1
    sget-object v0, Ls/c;->d:Ls/p;

    .line 2
    .line 3
    return-object v0
.end method
