.class public final Lo0/b0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo0/b0$a;,
        Lo0/b0$b;
    }
.end annotation


# instance fields
.field private final a:Lo0/I;

.field private final b:Lo0/b0$c;

.field private final c:Lo0/y;

.field private d:Lo0/d0;

.field private final e:Landroidx/compose/ui/e$c;

.field private f:Landroidx/compose/ui/e$c;

.field private g:LI/c;

.field private h:LI/c;

.field private final i:LI/c;

.field private j:Lo0/b0$a;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Lo0/I;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo0/b0;->a:Lo0/I;

    .line 5
    .line 6
    new-instance v0, Lo0/b0$c;

    .line 7
    .line 8
    invoke-direct {v0}, Lo0/b0$c;-><init>()V

    .line 9
    .line 10
    .line 11
    const/4 v1, -0x1

    .line 12
    invoke-virtual {v0, v1}, Landroidx/compose/ui/e$c;->C1(I)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lo0/b0;->b:Lo0/b0$c;

    .line 16
    .line 17
    new-instance v0, Lo0/y;

    .line 18
    .line 19
    invoke-direct {v0, p1}, Lo0/y;-><init>(Lo0/I;)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lo0/b0;->c:Lo0/y;

    .line 23
    .line 24
    iput-object v0, p0, Lo0/b0;->d:Lo0/d0;

    .line 25
    .line 26
    invoke-virtual {v0}, Lo0/y;->m3()Lo0/B0;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, Lo0/b0;->e:Landroidx/compose/ui/e$c;

    .line 31
    .line 32
    iput-object p1, p0, Lo0/b0;->f:Landroidx/compose/ui/e$c;

    .line 33
    .line 34
    new-instance p1, LI/c;

    .line 35
    .line 36
    const/16 v0, 0x10

    .line 37
    .line 38
    new-array v0, v0, [Landroidx/compose/ui/e;

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-direct {p1, v0, v1}, LI/c;-><init>([Ljava/lang/Object;I)V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, Lo0/b0;->i:LI/c;

    .line 45
    .line 46
    return-void
.end method

.method private final A(ILI/c;LI/c;Landroidx/compose/ui/e$c;Z)V
    .locals 6

    .line 1
    move-object v0, p0

    .line 2
    move v2, p1

    .line 3
    move-object v3, p2

    .line 4
    move-object v4, p3

    .line 5
    move-object v1, p4

    .line 6
    move v5, p5

    .line 7
    invoke-direct/range {v0 .. v5}, Lo0/b0;->j(Landroidx/compose/ui/e$c;ILI/c;LI/c;Z)Lo0/b0$a;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {v3}, LI/c;->o()I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    sub-int/2addr p2, v2

    .line 16
    invoke-virtual {v4}, LI/c;->o()I

    .line 17
    .line 18
    .line 19
    move-result p3

    .line 20
    sub-int/2addr p3, v2

    .line 21
    invoke-static {p2, p3, p1}, Lo0/a0;->e(IILo0/q;)V

    .line 22
    .line 23
    .line 24
    invoke-direct {p0}, Lo0/b0;->B()V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method private final B()V
    .locals 3

    .line 1
    iget-object v0, p0, Lo0/b0;->e:Landroidx/compose/ui/e$c;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->q1()Landroidx/compose/ui/e$c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v2, p0, Lo0/b0;->b:Lo0/b0$c;

    .line 11
    .line 12
    if-eq v0, v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->o1()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    or-int/2addr v1, v2

    .line 19
    invoke-virtual {v0, v1}, Landroidx/compose/ui/e$c;->C1(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->q1()Landroidx/compose/ui/e$c;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method private final D(Landroidx/compose/ui/e$c;)Landroidx/compose/ui/e$c;
    .locals 5

    .line 1
    iget-object v0, p0, Lo0/b0;->b:Lo0/b0$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    move p1, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move p1, v1

    .line 10
    :goto_0
    if-nez p1, :cond_1

    .line 11
    .line 12
    const-string p1, "trimChain called on already trimmed chain"

    .line 13
    .line 14
    invoke-static {p1}, Ll0/a;->b(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :cond_1
    iget-object p1, p0, Lo0/b0;->b:Lo0/b0$c;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroidx/compose/ui/e$c;->k1()Landroidx/compose/ui/e$c;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    if-nez p1, :cond_2

    .line 24
    .line 25
    iget-object p1, p0, Lo0/b0;->e:Landroidx/compose/ui/e$c;

    .line 26
    .line 27
    :cond_2
    const/4 v0, 0x0

    .line 28
    invoke-virtual {p1, v0}, Landroidx/compose/ui/e$c;->J1(Landroidx/compose/ui/e$c;)V

    .line 29
    .line 30
    .line 31
    iget-object v3, p0, Lo0/b0;->b:Lo0/b0$c;

    .line 32
    .line 33
    invoke-virtual {v3, v0}, Landroidx/compose/ui/e$c;->E1(Landroidx/compose/ui/e$c;)V

    .line 34
    .line 35
    .line 36
    iget-object v3, p0, Lo0/b0;->b:Lo0/b0$c;

    .line 37
    .line 38
    const/4 v4, -0x1

    .line 39
    invoke-virtual {v3, v4}, Landroidx/compose/ui/e$c;->C1(I)V

    .line 40
    .line 41
    .line 42
    iget-object v3, p0, Lo0/b0;->b:Lo0/b0$c;

    .line 43
    .line 44
    invoke-virtual {v3, v0}, Landroidx/compose/ui/e$c;->L1(Lo0/d0;)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lo0/b0;->b:Lo0/b0$c;

    .line 48
    .line 49
    if-eq p1, v0, :cond_3

    .line 50
    .line 51
    move v1, v2

    .line 52
    :cond_3
    if-nez v1, :cond_4

    .line 53
    .line 54
    const-string v0, "trimChain did not update the head"

    .line 55
    .line 56
    invoke-static {v0}, Ll0/a;->b(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    :cond_4
    return-object p1
.end method

.method private final F(Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;)V
    .locals 1

    .line 1
    instance-of p1, p1, Lo0/X;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eqz p1, :cond_1

    .line 5
    .line 6
    instance-of p1, p2, Lo0/X;

    .line 7
    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    check-cast p2, Lo0/X;

    .line 11
    .line 12
    invoke-static {p2, p3}, Lo0/c0;->b(Lo0/X;Landroidx/compose/ui/e$c;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p3}, Landroidx/compose/ui/e$c;->t1()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-static {p3}, Lo0/g0;->e(Landroidx/compose/ui/e$c;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    invoke-virtual {p3, v0}, Landroidx/compose/ui/e$c;->K1(Z)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    instance-of p1, p3, Lo0/c;

    .line 30
    .line 31
    if-eqz p1, :cond_3

    .line 32
    .line 33
    move-object p1, p3

    .line 34
    check-cast p1, Lo0/c;

    .line 35
    .line 36
    invoke-virtual {p1, p2}, Lo0/c;->P1(Landroidx/compose/ui/e$b;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p3}, Landroidx/compose/ui/e$c;->t1()Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_2

    .line 44
    .line 45
    invoke-static {p3}, Lo0/g0;->e(Landroidx/compose/ui/e$c;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_2
    invoke-virtual {p3, v0}, Landroidx/compose/ui/e$c;->K1(Z)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_3
    const-string p1, "Unknown Modifier.Node type"

    .line 54
    .line 55
    invoke-static {p1}, Ll0/a;->b(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public static final synthetic a(Lo0/b0;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;)Landroidx/compose/ui/e$c;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lo0/b0;->g(Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;)Landroidx/compose/ui/e$c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(Lo0/b0;Landroidx/compose/ui/e$c;)Landroidx/compose/ui/e$c;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lo0/b0;->h(Landroidx/compose/ui/e$c;)Landroidx/compose/ui/e$c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic c(Lo0/b0;)I
    .locals 0

    .line 1
    invoke-direct {p0}, Lo0/b0;->i()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic d(Lo0/b0;)Lo0/b0$b;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    return-object p0
.end method

.method public static final synthetic e(Lo0/b0;Landroidx/compose/ui/e$c;Lo0/d0;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lo0/b0;->v(Landroidx/compose/ui/e$c;Lo0/d0;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic f(Lo0/b0;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lo0/b0;->F(Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final g(Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;)Landroidx/compose/ui/e$c;
    .locals 1

    .line 1
    instance-of v0, p1, Lo0/X;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lo0/X;

    .line 6
    .line 7
    invoke-virtual {p1}, Lo0/X;->e()Landroidx/compose/ui/e$c;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Lo0/g0;->h(Landroidx/compose/ui/e$c;)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-virtual {p1, v0}, Landroidx/compose/ui/e$c;->H1(I)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance v0, Lo0/c;

    .line 20
    .line 21
    invoke-direct {v0, p1}, Lo0/c;-><init>(Landroidx/compose/ui/e$b;)V

    .line 22
    .line 23
    .line 24
    move-object p1, v0

    .line 25
    :goto_0
    invoke-virtual {p1}, Landroidx/compose/ui/e$c;->t1()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    const-string v0, "A ModifierNodeElement cannot return an already attached node from create() "

    .line 32
    .line 33
    invoke-static {v0}, Ll0/a;->b(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    const/4 v0, 0x1

    .line 37
    invoke-virtual {p1, v0}, Landroidx/compose/ui/e$c;->G1(Z)V

    .line 38
    .line 39
    .line 40
    invoke-direct {p0, p1, p2}, Lo0/b0;->q(Landroidx/compose/ui/e$c;Landroidx/compose/ui/e$c;)Landroidx/compose/ui/e$c;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    return-object p1
.end method

.method private final h(Landroidx/compose/ui/e$c;)Landroidx/compose/ui/e$c;
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/e$c;->t1()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p1}, Lo0/g0;->d(Landroidx/compose/ui/e$c;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Landroidx/compose/ui/e$c;->B1()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Landroidx/compose/ui/e$c;->v1()V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-direct {p0, p1}, Lo0/b0;->w(Landroidx/compose/ui/e$c;)Landroidx/compose/ui/e$c;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method private final i()I
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/b0;->f:Landroidx/compose/ui/e$c;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->j1()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method private final j(Landroidx/compose/ui/e$c;ILI/c;LI/c;Z)Lo0/b0$a;
    .locals 8

    .line 1
    iget-object v0, p0, Lo0/b0;->j:Lo0/b0$a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Lo0/b0$a;

    .line 6
    .line 7
    move-object v2, p0

    .line 8
    move-object v3, p1

    .line 9
    move v4, p2

    .line 10
    move-object v5, p3

    .line 11
    move-object v6, p4

    .line 12
    move v7, p5

    .line 13
    invoke-direct/range {v1 .. v7}, Lo0/b0$a;-><init>(Lo0/b0;Landroidx/compose/ui/e$c;ILI/c;LI/c;Z)V

    .line 14
    .line 15
    .line 16
    iput-object v1, v2, Lo0/b0;->j:Lo0/b0$a;

    .line 17
    .line 18
    return-object v1

    .line 19
    :cond_0
    move-object v2, p0

    .line 20
    move-object v3, p1

    .line 21
    move v4, p2

    .line 22
    move-object v5, p3

    .line 23
    move-object v6, p4

    .line 24
    move v7, p5

    .line 25
    invoke-virtual {v0, v3}, Lo0/b0$a;->g(Landroidx/compose/ui/e$c;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v4}, Lo0/b0$a;->h(I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v5}, Lo0/b0$a;->f(LI/c;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v6}, Lo0/b0$a;->e(LI/c;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v7}, Lo0/b0$a;->i(Z)V

    .line 38
    .line 39
    .line 40
    return-object v0
.end method

.method private final q(Landroidx/compose/ui/e$c;Landroidx/compose/ui/e$c;)Landroidx/compose/ui/e$c;
    .locals 1

    .line 1
    invoke-virtual {p2}, Landroidx/compose/ui/e$c;->k1()Landroidx/compose/ui/e$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroidx/compose/ui/e$c;->J1(Landroidx/compose/ui/e$c;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroidx/compose/ui/e$c;->E1(Landroidx/compose/ui/e$c;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-virtual {p2, p1}, Landroidx/compose/ui/e$c;->E1(Landroidx/compose/ui/e$c;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p2}, Landroidx/compose/ui/e$c;->J1(Landroidx/compose/ui/e$c;)V

    .line 17
    .line 18
    .line 19
    return-object p1
.end method

.method private final u()Landroidx/compose/ui/e$c;
    .locals 2

    .line 1
    iget-object v0, p0, Lo0/b0;->f:Landroidx/compose/ui/e$c;

    .line 2
    .line 3
    iget-object v1, p0, Lo0/b0;->b:Lo0/b0$c;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    if-nez v0, :cond_1

    .line 11
    .line 12
    const-string v0, "padChain called on already padded chain"

    .line 13
    .line 14
    invoke-static {v0}, Ll0/a;->b(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :cond_1
    iget-object v0, p0, Lo0/b0;->f:Landroidx/compose/ui/e$c;

    .line 18
    .line 19
    iget-object v1, p0, Lo0/b0;->b:Lo0/b0$c;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroidx/compose/ui/e$c;->J1(Landroidx/compose/ui/e$c;)V

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Lo0/b0;->b:Lo0/b0$c;

    .line 25
    .line 26
    invoke-virtual {v1, v0}, Landroidx/compose/ui/e$c;->E1(Landroidx/compose/ui/e$c;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lo0/b0;->b:Lo0/b0$c;

    .line 30
    .line 31
    return-object v0
.end method

.method private final v(Landroidx/compose/ui/e$c;Lo0/d0;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/e$c;->q1()Landroidx/compose/ui/e$c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :goto_0
    if-eqz p1, :cond_3

    .line 6
    .line 7
    iget-object v0, p0, Lo0/b0;->b:Lo0/b0$c;

    .line 8
    .line 9
    if-ne p1, v0, :cond_1

    .line 10
    .line 11
    iget-object p1, p0, Lo0/b0;->a:Lo0/I;

    .line 12
    .line 13
    invoke-virtual {p1}, Lo0/I;->w0()Lo0/I;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1}, Lo0/I;->W()Lo0/d0;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    const/4 p1, 0x0

    .line 25
    :goto_1
    invoke-virtual {p2, p1}, Lo0/d0;->a3(Lo0/d0;)V

    .line 26
    .line 27
    .line 28
    iput-object p2, p0, Lo0/b0;->d:Lo0/d0;

    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    const/4 v0, 0x2

    .line 32
    invoke-static {v0}, Lo0/f0;->a(I)I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-virtual {p1}, Landroidx/compose/ui/e$c;->o1()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    and-int/2addr v0, v1

    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    return-void

    .line 44
    :cond_2
    invoke-virtual {p1, p2}, Landroidx/compose/ui/e$c;->L1(Lo0/d0;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1}, Landroidx/compose/ui/e$c;->q1()Landroidx/compose/ui/e$c;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    goto :goto_0

    .line 52
    :cond_3
    return-void
.end method

.method private final w(Landroidx/compose/ui/e$c;)Landroidx/compose/ui/e$c;
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/e$c;->k1()Landroidx/compose/ui/e$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Landroidx/compose/ui/e$c;->q1()Landroidx/compose/ui/e$c;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroidx/compose/ui/e$c;->J1(Landroidx/compose/ui/e$c;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v2}, Landroidx/compose/ui/e$c;->E1(Landroidx/compose/ui/e$c;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-virtual {v1, v0}, Landroidx/compose/ui/e$c;->E1(Landroidx/compose/ui/e$c;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v2}, Landroidx/compose/ui/e$c;->J1(Landroidx/compose/ui/e$c;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    invoke-static {v1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return-object v1
.end method


# virtual methods
.method public final C()V
    .locals 5

    .line 1
    iget-object v0, p0, Lo0/b0;->c:Lo0/y;

    .line 2
    .line 3
    iget-object v1, p0, Lo0/b0;->e:Landroidx/compose/ui/e$c;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroidx/compose/ui/e$c;->q1()Landroidx/compose/ui/e$c;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    :goto_0
    if-eqz v1, :cond_3

    .line 10
    .line 11
    invoke-static {v1}, Lo0/k;->d(Landroidx/compose/ui/e$c;)Lo0/D;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    if-eqz v2, :cond_2

    .line 16
    .line 17
    invoke-virtual {v1}, Landroidx/compose/ui/e$c;->l1()Lo0/d0;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    if-eqz v3, :cond_0

    .line 22
    .line 23
    invoke-virtual {v1}, Landroidx/compose/ui/e$c;->l1()Lo0/d0;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const-string v4, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator"

    .line 28
    .line 29
    invoke-static {v3, v4}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    check-cast v3, Lo0/E;

    .line 33
    .line 34
    invoke-virtual {v3}, Lo0/E;->n3()Lo0/D;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-virtual {v3, v2}, Lo0/E;->q3(Lo0/D;)V

    .line 39
    .line 40
    .line 41
    if-eq v4, v1, :cond_1

    .line 42
    .line 43
    invoke-virtual {v3}, Lo0/d0;->I2()V

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_0
    new-instance v3, Lo0/E;

    .line 48
    .line 49
    iget-object v4, p0, Lo0/b0;->a:Lo0/I;

    .line 50
    .line 51
    invoke-direct {v3, v4, v2}, Lo0/E;-><init>(Lo0/I;Lo0/D;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1, v3}, Landroidx/compose/ui/e$c;->L1(Lo0/d0;)V

    .line 55
    .line 56
    .line 57
    :cond_1
    :goto_1
    invoke-virtual {v0, v3}, Lo0/d0;->a3(Lo0/d0;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v3, v0}, Lo0/d0;->Z2(Lo0/d0;)V

    .line 61
    .line 62
    .line 63
    move-object v0, v3

    .line 64
    goto :goto_2

    .line 65
    :cond_2
    invoke-virtual {v1, v0}, Landroidx/compose/ui/e$c;->L1(Lo0/d0;)V

    .line 66
    .line 67
    .line 68
    :goto_2
    invoke-virtual {v1}, Landroidx/compose/ui/e$c;->q1()Landroidx/compose/ui/e$c;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    goto :goto_0

    .line 73
    :cond_3
    iget-object v1, p0, Lo0/b0;->a:Lo0/I;

    .line 74
    .line 75
    invoke-virtual {v1}, Lo0/I;->w0()Lo0/I;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    if-eqz v1, :cond_4

    .line 80
    .line 81
    invoke-virtual {v1}, Lo0/I;->W()Lo0/d0;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    goto :goto_3

    .line 86
    :cond_4
    const/4 v1, 0x0

    .line 87
    :goto_3
    invoke-virtual {v0, v1}, Lo0/d0;->a3(Lo0/d0;)V

    .line 88
    .line 89
    .line 90
    iput-object v0, p0, Lo0/b0;->d:Lo0/d0;

    .line 91
    .line 92
    return-void
.end method

.method public final E(Landroidx/compose/ui/e;)V
    .locals 13

    .line 1
    invoke-direct {p0}, Lo0/b0;->u()Landroidx/compose/ui/e$c;

    .line 2
    .line 3
    .line 4
    move-result-object v4

    .line 5
    iget-object v7, p0, Lo0/b0;->g:LI/c;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz v7, :cond_0

    .line 9
    .line 10
    invoke-virtual {v7}, LI/c;->o()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v1, v0

    .line 16
    :goto_0
    iget-object v2, p0, Lo0/b0;->h:LI/c;

    .line 17
    .line 18
    const/16 v3, 0x10

    .line 19
    .line 20
    if-nez v2, :cond_1

    .line 21
    .line 22
    new-instance v2, LI/c;

    .line 23
    .line 24
    new-array v5, v3, [Landroidx/compose/ui/e$b;

    .line 25
    .line 26
    invoke-direct {v2, v5, v0}, LI/c;-><init>([Ljava/lang/Object;I)V

    .line 27
    .line 28
    .line 29
    :cond_1
    iget-object v5, p0, Lo0/b0;->i:LI/c;

    .line 30
    .line 31
    invoke-static {p1, v2, v5}, Lo0/c0;->a(Landroidx/compose/ui/e;LI/c;LI/c;)LI/c;

    .line 32
    .line 33
    .line 34
    move-result-object v8

    .line 35
    invoke-virtual {v8}, LI/c;->o()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    const/4 v11, 0x0

    .line 40
    const-string v2, "expected prior modifier list to be non-empty"

    .line 41
    .line 42
    const/4 v12, 0x1

    .line 43
    if-ne p1, v1, :cond_9

    .line 44
    .line 45
    invoke-virtual {v4}, Landroidx/compose/ui/e$c;->k1()Landroidx/compose/ui/e$c;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    move v6, v0

    .line 50
    :goto_1
    if-eqz p1, :cond_4

    .line 51
    .line 52
    if-ge v6, v1, :cond_4

    .line 53
    .line 54
    if-eqz v7, :cond_5

    .line 55
    .line 56
    iget-object v3, v7, LI/c;->q:[Ljava/lang/Object;

    .line 57
    .line 58
    aget-object v3, v3, v6

    .line 59
    .line 60
    check-cast v3, Landroidx/compose/ui/e$b;

    .line 61
    .line 62
    iget-object v5, v8, LI/c;->q:[Ljava/lang/Object;

    .line 63
    .line 64
    aget-object v5, v5, v6

    .line 65
    .line 66
    check-cast v5, Landroidx/compose/ui/e$b;

    .line 67
    .line 68
    invoke-static {v3, v5}, Lo0/c0;->c(Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$b;)I

    .line 69
    .line 70
    .line 71
    move-result v9

    .line 72
    if-eqz v9, :cond_3

    .line 73
    .line 74
    if-eq v9, v12, :cond_2

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_2
    invoke-direct {p0, v3, v5, p1}, Lo0/b0;->F(Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;)V

    .line 78
    .line 79
    .line 80
    :goto_2
    invoke-virtual {p1}, Landroidx/compose/ui/e$c;->k1()Landroidx/compose/ui/e$c;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    add-int/lit8 v6, v6, 0x1

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_3
    invoke-virtual {p1}, Landroidx/compose/ui/e$c;->q1()Landroidx/compose/ui/e$c;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    :cond_4
    move-object v9, p1

    .line 92
    goto :goto_3

    .line 93
    :cond_5
    invoke-static {v2}, Ll0/a;->c(Ljava/lang/String;)Ljava/lang/Void;

    .line 94
    .line 95
    .line 96
    new-instance p1, LMa/g;

    .line 97
    .line 98
    invoke-direct {p1}, LMa/g;-><init>()V

    .line 99
    .line 100
    .line 101
    throw p1

    .line 102
    :goto_3
    if-ge v6, v1, :cond_8

    .line 103
    .line 104
    if-eqz v7, :cond_7

    .line 105
    .line 106
    if-eqz v9, :cond_6

    .line 107
    .line 108
    iget-object p1, p0, Lo0/b0;->a:Lo0/I;

    .line 109
    .line 110
    invoke-virtual {p1}, Lo0/I;->K()Z

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    xor-int/lit8 v10, p1, 0x1

    .line 115
    .line 116
    move-object v5, p0

    .line 117
    invoke-direct/range {v5 .. v10}, Lo0/b0;->A(ILI/c;LI/c;Landroidx/compose/ui/e$c;Z)V

    .line 118
    .line 119
    .line 120
    :goto_4
    move v0, v12

    .line 121
    goto/16 :goto_8

    .line 122
    .line 123
    :cond_6
    move-object v5, p0

    .line 124
    const-string p1, "structuralUpdate requires a non-null tail"

    .line 125
    .line 126
    invoke-static {p1}, Ll0/a;->c(Ljava/lang/String;)Ljava/lang/Void;

    .line 127
    .line 128
    .line 129
    new-instance p1, LMa/g;

    .line 130
    .line 131
    invoke-direct {p1}, LMa/g;-><init>()V

    .line 132
    .line 133
    .line 134
    throw p1

    .line 135
    :cond_7
    move-object v5, p0

    .line 136
    invoke-static {v2}, Ll0/a;->c(Ljava/lang/String;)Ljava/lang/Void;

    .line 137
    .line 138
    .line 139
    new-instance p1, LMa/g;

    .line 140
    .line 141
    invoke-direct {p1}, LMa/g;-><init>()V

    .line 142
    .line 143
    .line 144
    throw p1

    .line 145
    :cond_8
    move-object v5, p0

    .line 146
    goto/16 :goto_8

    .line 147
    .line 148
    :cond_9
    move-object v5, p0

    .line 149
    iget-object p1, v5, Lo0/b0;->a:Lo0/I;

    .line 150
    .line 151
    invoke-virtual {p1}, Lo0/I;->K()Z

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    if-eqz p1, :cond_b

    .line 156
    .line 157
    if-nez v1, :cond_b

    .line 158
    .line 159
    move-object p1, v4

    .line 160
    :goto_5
    invoke-virtual {v8}, LI/c;->o()I

    .line 161
    .line 162
    .line 163
    move-result v1

    .line 164
    if-ge v0, v1, :cond_a

    .line 165
    .line 166
    iget-object v1, v8, LI/c;->q:[Ljava/lang/Object;

    .line 167
    .line 168
    aget-object v1, v1, v0

    .line 169
    .line 170
    check-cast v1, Landroidx/compose/ui/e$b;

    .line 171
    .line 172
    invoke-direct {p0, v1, p1}, Lo0/b0;->g(Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;)Landroidx/compose/ui/e$c;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    add-int/lit8 v0, v0, 0x1

    .line 177
    .line 178
    goto :goto_5

    .line 179
    :cond_a
    invoke-direct {p0}, Lo0/b0;->B()V

    .line 180
    .line 181
    .line 182
    goto :goto_4

    .line 183
    :cond_b
    invoke-virtual {v8}, LI/c;->o()I

    .line 184
    .line 185
    .line 186
    move-result p1

    .line 187
    if-nez p1, :cond_f

    .line 188
    .line 189
    if-eqz v7, :cond_e

    .line 190
    .line 191
    invoke-virtual {v4}, Landroidx/compose/ui/e$c;->k1()Landroidx/compose/ui/e$c;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    move v1, v0

    .line 196
    :goto_6
    if-eqz p1, :cond_c

    .line 197
    .line 198
    invoke-virtual {v7}, LI/c;->o()I

    .line 199
    .line 200
    .line 201
    move-result v2

    .line 202
    if-ge v1, v2, :cond_c

    .line 203
    .line 204
    invoke-direct {p0, p1}, Lo0/b0;->h(Landroidx/compose/ui/e$c;)Landroidx/compose/ui/e$c;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    invoke-virtual {p1}, Landroidx/compose/ui/e$c;->k1()Landroidx/compose/ui/e$c;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    add-int/lit8 v1, v1, 0x1

    .line 213
    .line 214
    goto :goto_6

    .line 215
    :cond_c
    iget-object p1, v5, Lo0/b0;->c:Lo0/y;

    .line 216
    .line 217
    iget-object v1, v5, Lo0/b0;->a:Lo0/I;

    .line 218
    .line 219
    invoke-virtual {v1}, Lo0/I;->w0()Lo0/I;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    if-eqz v1, :cond_d

    .line 224
    .line 225
    invoke-virtual {v1}, Lo0/I;->W()Lo0/d0;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    goto :goto_7

    .line 230
    :cond_d
    move-object v1, v11

    .line 231
    :goto_7
    invoke-virtual {p1, v1}, Lo0/d0;->a3(Lo0/d0;)V

    .line 232
    .line 233
    .line 234
    iget-object p1, v5, Lo0/b0;->c:Lo0/y;

    .line 235
    .line 236
    iput-object p1, v5, Lo0/b0;->d:Lo0/d0;

    .line 237
    .line 238
    goto :goto_8

    .line 239
    :cond_e
    invoke-static {v2}, Ll0/a;->c(Ljava/lang/String;)Ljava/lang/Void;

    .line 240
    .line 241
    .line 242
    new-instance p1, LMa/g;

    .line 243
    .line 244
    invoke-direct {p1}, LMa/g;-><init>()V

    .line 245
    .line 246
    .line 247
    throw p1

    .line 248
    :cond_f
    if-nez v7, :cond_10

    .line 249
    .line 250
    new-instance v7, LI/c;

    .line 251
    .line 252
    new-array p1, v3, [Landroidx/compose/ui/e$b;

    .line 253
    .line 254
    invoke-direct {v7, p1, v0}, LI/c;-><init>([Ljava/lang/Object;I)V

    .line 255
    .line 256
    .line 257
    :cond_10
    move-object v2, v7

    .line 258
    iget-object p1, v5, Lo0/b0;->a:Lo0/I;

    .line 259
    .line 260
    invoke-virtual {p1}, Lo0/I;->K()Z

    .line 261
    .line 262
    .line 263
    move-result p1

    .line 264
    xor-int/2addr p1, v12

    .line 265
    const/4 v1, 0x0

    .line 266
    move-object v0, v5

    .line 267
    move-object v3, v8

    .line 268
    move v5, p1

    .line 269
    invoke-direct/range {v0 .. v5}, Lo0/b0;->A(ILI/c;LI/c;Landroidx/compose/ui/e$c;Z)V

    .line 270
    .line 271
    .line 272
    move-object v5, v0

    .line 273
    move-object v7, v2

    .line 274
    goto/16 :goto_4

    .line 275
    .line 276
    :goto_8
    iput-object v8, v5, Lo0/b0;->g:LI/c;

    .line 277
    .line 278
    if-eqz v7, :cond_11

    .line 279
    .line 280
    invoke-virtual {v7}, LI/c;->l()V

    .line 281
    .line 282
    .line 283
    move-object v11, v7

    .line 284
    :cond_11
    iput-object v11, v5, Lo0/b0;->h:LI/c;

    .line 285
    .line 286
    invoke-direct {p0, v4}, Lo0/b0;->D(Landroidx/compose/ui/e$c;)Landroidx/compose/ui/e$c;

    .line 287
    .line 288
    .line 289
    move-result-object p1

    .line 290
    iput-object p1, v5, Lo0/b0;->f:Landroidx/compose/ui/e$c;

    .line 291
    .line 292
    if-eqz v0, :cond_12

    .line 293
    .line 294
    invoke-virtual {p0}, Lo0/b0;->C()V

    .line 295
    .line 296
    .line 297
    :cond_12
    return-void
.end method

.method public final k()Landroidx/compose/ui/e$c;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/b0;->f:Landroidx/compose/ui/e$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final l()Lo0/y;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/b0;->c:Lo0/y;

    .line 2
    .line 3
    return-object v0
.end method

.method public final m()Lo0/I;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/b0;->a:Lo0/I;

    .line 2
    .line 3
    return-object v0
.end method

.method public final n()Lo0/d0;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/b0;->d:Lo0/d0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final o()Landroidx/compose/ui/e$c;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/b0;->e:Landroidx/compose/ui/e$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final p(I)Z
    .locals 1

    .line 1
    invoke-direct {p0}, Lo0/b0;->i()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    and-int/2addr p1, v0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    return p1

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return p1
.end method

.method public final r()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/b0;->b:Lo0/b0$c;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->k1()Landroidx/compose/ui/e$c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public final s()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/b0;->k()Landroidx/compose/ui/e$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :goto_0
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->u1()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->k1()Landroidx/compose/ui/e$c;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-void
.end method

.method public final t()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lo0/b0;->o()Landroidx/compose/ui/e$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :goto_0
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->t1()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->v1()V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->q1()Landroidx/compose/ui/e$c;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "["

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lo0/b0;->f:Landroidx/compose/ui/e$c;

    .line 12
    .line 13
    iget-object v2, p0, Lo0/b0;->e:Landroidx/compose/ui/e$c;

    .line 14
    .line 15
    const-string v3, "]"

    .line 16
    .line 17
    if-ne v1, v2, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    invoke-virtual {p0}, Lo0/b0;->k()Landroidx/compose/ui/e$c;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    :goto_0
    if-eqz v1, :cond_2

    .line 28
    .line 29
    invoke-virtual {p0}, Lo0/b0;->o()Landroidx/compose/ui/e$c;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    if-eq v1, v2, :cond_2

    .line 34
    .line 35
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, Landroidx/compose/ui/e$c;->k1()Landroidx/compose/ui/e$c;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    iget-object v4, p0, Lo0/b0;->e:Landroidx/compose/ui/e$c;

    .line 47
    .line 48
    if-ne v2, v4, :cond_1

    .line 49
    .line 50
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_1
    const-string v2, ","

    .line 55
    .line 56
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1}, Landroidx/compose/ui/e$c;->k1()Landroidx/compose/ui/e$c;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    goto :goto_0

    .line 64
    :cond_2
    :goto_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    const-string v1, "toString(...)"

    .line 69
    .line 70
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    return-object v0
.end method

.method public final x()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lo0/b0;->o()Landroidx/compose/ui/e$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :goto_0
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->t1()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->z1()V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->q1()Landroidx/compose/ui/e$c;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    invoke-virtual {p0}, Lo0/b0;->z()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lo0/b0;->t()V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final y()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lo0/b0;->k()Landroidx/compose/ui/e$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :goto_0
    if-eqz v0, :cond_2

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->A1()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->n1()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-static {v0}, Lo0/g0;->a(Landroidx/compose/ui/e$c;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->s1()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-static {v0}, Lo0/g0;->e(Landroidx/compose/ui/e$c;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    const/4 v1, 0x0

    .line 29
    invoke-virtual {v0, v1}, Landroidx/compose/ui/e$c;->G1(Z)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroidx/compose/ui/e$c;->K1(Z)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->k1()Landroidx/compose/ui/e$c;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    return-void
.end method

.method public final z()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lo0/b0;->o()Landroidx/compose/ui/e$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :goto_0
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->t1()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->B1()V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->q1()Landroidx/compose/ui/e$c;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    return-void
.end method
