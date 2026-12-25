.class final Landroidx/compose/foundation/d;
.super Landroidx/compose/ui/e$c;
.source "SourceFile"

# interfaces
.implements Lo0/t;
.implements Lo0/h0;
.implements Lo0/x0;


# instance fields
.field private E:J

.field private F:La0/P;

.field private G:F

.field private H:La0/x0;

.field private final I:Z

.field private final J:Z

.field private K:J

.field private L:LK0/t;

.field private M:La0/k0;

.field private N:La0/x0;

.field private O:La0/k0;


# direct methods
.method private constructor <init>(JLa0/P;FLa0/x0;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Landroidx/compose/ui/e$c;-><init>()V

    .line 3
    iput-wide p1, p0, Landroidx/compose/foundation/d;->E:J

    .line 4
    iput-object p3, p0, Landroidx/compose/foundation/d;->F:La0/P;

    .line 5
    iput p4, p0, Landroidx/compose/foundation/d;->G:F

    .line 6
    iput-object p5, p0, Landroidx/compose/foundation/d;->H:La0/x0;

    .line 7
    sget-object p1, LZ/k;->b:LZ/k$a;

    invoke-virtual {p1}, LZ/k$a;->a()J

    move-result-wide p1

    iput-wide p1, p0, Landroidx/compose/foundation/d;->K:J

    return-void
.end method

.method public synthetic constructor <init>(JLa0/P;FLa0/x0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Landroidx/compose/foundation/d;-><init>(JLa0/P;FLa0/x0;)V

    return-void
.end method

.method public static synthetic M1(Landroidx/compose/foundation/d;Lc0/c;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/d;->Q1(Landroidx/compose/foundation/d;Lc0/c;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method private final N1(Lc0/c;)V
    .locals 10

    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/d;->P1(Lc0/c;)La0/k0;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    iget-wide v2, p0, Landroidx/compose/foundation/d;->E:J

    .line 6
    .line 7
    sget-object v0, La0/Z;->b:La0/Z$a;

    .line 8
    .line 9
    invoke-virtual {v0}, La0/Z$a;->e()J

    .line 10
    .line 11
    .line 12
    move-result-wide v4

    .line 13
    invoke-static {v2, v3, v4, v5}, La0/Z;->m(JJ)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    iget-wide v2, p0, Landroidx/compose/foundation/d;->E:J

    .line 20
    .line 21
    const/16 v8, 0x3c

    .line 22
    .line 23
    const/4 v9, 0x0

    .line 24
    const/4 v4, 0x0

    .line 25
    const/4 v5, 0x0

    .line 26
    const/4 v6, 0x0

    .line 27
    const/4 v7, 0x0

    .line 28
    move-object v0, p1

    .line 29
    invoke-static/range {v0 .. v9}, La0/l0;->d(Lc0/f;La0/k0;JFLc0/g;La0/a0;IILjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move-object v0, p1

    .line 34
    :goto_0
    iget-object v2, p0, Landroidx/compose/foundation/d;->F:La0/P;

    .line 35
    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    iget v3, p0, Landroidx/compose/foundation/d;->G:F

    .line 39
    .line 40
    const/16 v7, 0x38

    .line 41
    .line 42
    const/4 v8, 0x0

    .line 43
    const/4 v4, 0x0

    .line 44
    const/4 v5, 0x0

    .line 45
    const/4 v6, 0x0

    .line 46
    invoke-static/range {v0 .. v8}, La0/l0;->b(Lc0/f;La0/k0;La0/P;FLc0/g;La0/a0;IILjava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    :cond_1
    return-void
.end method

.method private final O1(Lc0/c;)V
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-wide v1, v0, Landroidx/compose/foundation/d;->E:J

    .line 4
    .line 5
    sget-object v3, La0/Z;->b:La0/Z$a;

    .line 6
    .line 7
    invoke-virtual {v3}, La0/Z$a;->e()J

    .line 8
    .line 9
    .line 10
    move-result-wide v3

    .line 11
    invoke-static {v1, v2, v3, v4}, La0/Z;->m(JJ)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    iget-wide v3, v0, Landroidx/compose/foundation/d;->E:J

    .line 18
    .line 19
    const/16 v13, 0x7e

    .line 20
    .line 21
    const/4 v14, 0x0

    .line 22
    const-wide/16 v5, 0x0

    .line 23
    .line 24
    const-wide/16 v7, 0x0

    .line 25
    .line 26
    const/4 v9, 0x0

    .line 27
    const/4 v10, 0x0

    .line 28
    const/4 v11, 0x0

    .line 29
    const/4 v12, 0x0

    .line 30
    move-object/from16 v2, p1

    .line 31
    .line 32
    invoke-static/range {v2 .. v14}, Lc0/f;->h1(Lc0/f;JJJFLc0/g;La0/a0;IILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    iget-object v1, v0, Landroidx/compose/foundation/d;->F:La0/P;

    .line 36
    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    iget v2, v0, Landroidx/compose/foundation/d;->G:F

    .line 40
    .line 41
    const/16 v25, 0x76

    .line 42
    .line 43
    const/16 v26, 0x0

    .line 44
    .line 45
    const-wide/16 v17, 0x0

    .line 46
    .line 47
    const-wide/16 v19, 0x0

    .line 48
    .line 49
    const/16 v22, 0x0

    .line 50
    .line 51
    const/16 v23, 0x0

    .line 52
    .line 53
    const/16 v24, 0x0

    .line 54
    .line 55
    move-object/from16 v15, p1

    .line 56
    .line 57
    move-object/from16 v16, v1

    .line 58
    .line 59
    move/from16 v21, v2

    .line 60
    .line 61
    invoke-static/range {v15 .. v26}, Lc0/f;->G0(Lc0/f;La0/P;JJFLc0/g;La0/a0;IILjava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    :cond_1
    return-void
.end method

.method private final P1(Lc0/c;)La0/k0;
    .locals 4

    .line 1
    invoke-interface {p1}, Lc0/f;->B()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Landroidx/compose/foundation/d;->K:J

    .line 6
    .line 7
    invoke-static {v0, v1, v2, v3}, LZ/k;->f(JJ)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {p1}, Lc0/f;->getLayoutDirection()LK0/t;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Landroidx/compose/foundation/d;->L:LK0/t;

    .line 18
    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Landroidx/compose/foundation/d;->N:La0/x0;

    .line 22
    .line 23
    iget-object v1, p0, Landroidx/compose/foundation/d;->H:La0/x0;

    .line 24
    .line 25
    invoke-static {v0, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    iget-object v0, p0, Landroidx/compose/foundation/d;->M:La0/k0;

    .line 32
    .line 33
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    new-instance v0, Landroidx/compose/foundation/c;

    .line 38
    .line 39
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/c;-><init>(Landroidx/compose/foundation/d;Lc0/c;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p0, v0}, Lo0/i0;->a(Landroidx/compose/ui/e$c;Lab/a;)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, Landroidx/compose/foundation/d;->O:La0/k0;

    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    iput-object v1, p0, Landroidx/compose/foundation/d;->O:La0/k0;

    .line 49
    .line 50
    :goto_0
    iput-object v0, p0, Landroidx/compose/foundation/d;->M:La0/k0;

    .line 51
    .line 52
    invoke-interface {p1}, Lc0/f;->B()J

    .line 53
    .line 54
    .line 55
    move-result-wide v1

    .line 56
    iput-wide v1, p0, Landroidx/compose/foundation/d;->K:J

    .line 57
    .line 58
    invoke-interface {p1}, Lc0/f;->getLayoutDirection()LK0/t;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    iput-object p1, p0, Landroidx/compose/foundation/d;->L:LK0/t;

    .line 63
    .line 64
    iget-object p1, p0, Landroidx/compose/foundation/d;->H:La0/x0;

    .line 65
    .line 66
    iput-object p1, p0, Landroidx/compose/foundation/d;->N:La0/x0;

    .line 67
    .line 68
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    return-object v0
.end method

.method private static final Q1(Landroidx/compose/foundation/d;Lc0/c;)LMa/D;
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/d;->H:La0/x0;

    .line 2
    .line 3
    invoke-interface {p1}, Lc0/f;->B()J

    .line 4
    .line 5
    .line 6
    move-result-wide v1

    .line 7
    invoke-interface {p1}, Lc0/f;->getLayoutDirection()LK0/t;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    invoke-interface {v0, v1, v2, v3, p1}, La0/x0;->a(JLK0/t;LK0/d;)La0/k0;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Landroidx/compose/foundation/d;->O:La0/k0;

    .line 16
    .line 17
    sget-object p0, LMa/D;->a:LMa/D;

    .line 18
    .line 19
    return-object p0
.end method


# virtual methods
.method public P(Lv0/C;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final R1(La0/P;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/d;->F:La0/P;

    .line 2
    .line 3
    return-void
.end method

.method public final S1(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/d;->E:J

    .line 2
    .line 3
    return-void
.end method

.method public final Z(La0/x0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/d;->H:La0/x0;

    .line 2
    .line 3
    return-void
.end method

.method public final e(F)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/compose/foundation/d;->G:F

    .line 2
    .line 3
    return-void
.end method

.method public g0()V
    .locals 2

    .line 1
    sget-object v0, LZ/k;->b:LZ/k$a;

    .line 2
    .line 3
    invoke-virtual {v0}, LZ/k$a;->a()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iput-wide v0, p0, Landroidx/compose/foundation/d;->K:J

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Landroidx/compose/foundation/d;->L:LK0/t;

    .line 11
    .line 12
    iput-object v0, p0, Landroidx/compose/foundation/d;->M:La0/k0;

    .line 13
    .line 14
    iput-object v0, p0, Landroidx/compose/foundation/d;->N:La0/x0;

    .line 15
    .line 16
    invoke-static {p0}, Lo0/u;->a(Lo0/t;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public o(Lc0/c;)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/d;->H:La0/x0;

    .line 2
    .line 3
    invoke-static {}, La0/t0;->a()La0/x0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-direct {p0, p1}, Landroidx/compose/foundation/d;->O1(Lc0/c;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/foundation/d;->N1(Lc0/c;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    invoke-interface {p1}, Lc0/c;->g1()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public r1()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/d;->I:Z

    .line 2
    .line 3
    return v0
.end method

.method public z()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/d;->J:Z

    .line 2
    .line 3
    return v0
.end method
