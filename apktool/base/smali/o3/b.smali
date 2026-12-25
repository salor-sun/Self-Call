.class public abstract Lo3/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static synthetic a()Lm3/i;
    .locals 1

    .line 1
    invoke-static {}, Lo3/b;->b()Lm3/i;

    move-result-object v0

    return-object v0
.end method

.method private static final b()Lm3/i;
    .locals 1

    .line 1
    new-instance v0, LHc/z;

    .line 2
    .line 3
    invoke-direct {v0}, LHc/z;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lo3/b;->c(LHc/e$a;)Lm3/i;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public static final c(LHc/e$a;)Lm3/i;
    .locals 0

    .line 1
    invoke-static {p0}, Lp3/a;->c(LHc/e$a;)LHc/e$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lp3/a;->b(LHc/e$a;)Lp3/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static final d()Lm3/m$a;
    .locals 6

    .line 1
    new-instance v0, Lm3/m$a;

    .line 2
    .line 3
    new-instance v1, Lo3/a;

    .line 4
    .line 5
    invoke-direct {v1}, Lo3/a;-><init>()V

    .line 6
    .line 7
    .line 8
    const/4 v4, 0x6

    .line 9
    const/4 v5, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct/range {v0 .. v5}, Lm3/m$a;-><init>(Lab/a;Lab/a;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method
