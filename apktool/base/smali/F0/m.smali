.class final LF0/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LF0/p;


# instance fields
.field private a:LG/c2;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Landroidx/emoji2/text/f;->i()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-direct {p0}, LF0/m;->c()LG/c2;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    iput-object v0, p0, LF0/m;->a:LG/c2;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic b(LF0/m;LG/c2;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF0/m;->a:LG/c2;

    .line 2
    .line 3
    return-void
.end method

.method private final c()LG/c2;
    .locals 4

    .line 1
    invoke-static {}, Landroidx/emoji2/text/f;->c()Landroidx/emoji2/text/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/emoji2/text/f;->e()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    new-instance v0, LF0/r;

    .line 13
    .line 14
    invoke-direct {v0, v2}, LF0/r;-><init>(Z)V

    .line 15
    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_0
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 19
    .line 20
    const/4 v2, 0x2

    .line 21
    const/4 v3, 0x0

    .line 22
    invoke-static {v1, v3, v2, v3}, LG/Q1;->f(Ljava/lang/Object;LG/P1;ILjava/lang/Object;)LG/z0;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    new-instance v2, LF0/m$a;

    .line 27
    .line 28
    invoke-direct {v2, v1, p0}, LF0/m$a;-><init>(LG/z0;LF0/m;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v2}, Landroidx/emoji2/text/f;->t(Landroidx/emoji2/text/f$f;)V

    .line 32
    .line 33
    .line 34
    return-object v1
.end method


# virtual methods
.method public a()LG/c2;
    .locals 1

    .line 1
    iget-object v0, p0, LF0/m;->a:LG/c2;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0

    .line 9
    :cond_0
    invoke-static {}, Landroidx/emoji2/text/f;->i()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-direct {p0}, LF0/m;->c()LG/c2;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, LF0/m;->a:LG/c2;

    .line 20
    .line 21
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-object v0

    .line 25
    :cond_1
    invoke-static {}, LF0/q;->a()LF0/r;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method
