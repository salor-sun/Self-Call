.class public abstract LE/q;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:F

.field private static final b:F

.field private static final c:Ls/U;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    const/16 v0, 0x38

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    invoke-static {v0}, LK0/h;->j(F)F

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    sput v0, LE/q;->a:F

    .line 9
    .line 10
    const/16 v0, 0x190

    .line 11
    .line 12
    int-to-float v0, v0

    .line 13
    invoke-static {v0}, LK0/h;->j(F)F

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    sput v0, LE/q;->b:F

    .line 18
    .line 19
    new-instance v1, Ls/U;

    .line 20
    .line 21
    const/4 v5, 0x6

    .line 22
    const/4 v6, 0x0

    .line 23
    const/16 v2, 0x100

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    const/4 v4, 0x0

    .line 27
    invoke-direct/range {v1 .. v6}, Ls/U;-><init>(IILs/w;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 28
    .line 29
    .line 30
    sput-object v1, LE/q;->c:Ls/U;

    .line 31
    .line 32
    return-void
.end method

.method public static final a(Lab/o;Landroidx/compose/ui/e;LE/r;ZLa0/x0;FJJJLkotlin/jvm/functions/Function2;LG/m;II)V
    .locals 24

    move-object/from16 v1, p0

    move-object/from16 v12, p12

    move/from16 v15, p14

    move/from16 v0, p15

    const-string v2, "drawerContent"

    invoke-static {v1, v2}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "content"

    invoke-static {v12, v2}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v2, -0x45ef5f0

    move-object/from16 v3, p13

    .line 1
    invoke-interface {v3, v2}, LG/m;->j(I)LG/m;

    move-result-object v2

    and-int/lit8 v3, v0, 0x1

    if-eqz v3, :cond_0

    or-int/lit8 v3, v15, 0x6

    goto :goto_1

    :cond_0
    and-int/lit8 v3, v15, 0xe

    if-nez v3, :cond_2

    invoke-interface {v2, v1}, LG/m;->W(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    const/4 v3, 0x4

    goto :goto_0

    :cond_1
    const/4 v3, 0x2

    :goto_0
    or-int/2addr v3, v15

    goto :goto_1

    :cond_2
    move v3, v15

    :goto_1
    and-int/lit8 v5, v0, 0x2

    if-eqz v5, :cond_4

    or-int/lit8 v3, v3, 0x30

    :cond_3
    move-object/from16 v6, p1

    goto :goto_3

    :cond_4
    and-int/lit8 v6, v15, 0x70

    if-nez v6, :cond_3

    move-object/from16 v6, p1

    invoke-interface {v2, v6}, LG/m;->W(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_5

    const/16 v7, 0x20

    goto :goto_2

    :cond_5
    const/16 v7, 0x10

    :goto_2
    or-int/2addr v3, v7

    :goto_3
    and-int/lit16 v7, v15, 0x380

    if-nez v7, :cond_8

    and-int/lit8 v7, v0, 0x4

    if-nez v7, :cond_6

    move-object/from16 v7, p2

    invoke-interface {v2, v7}, LG/m;->W(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_7

    const/16 v8, 0x100

    goto :goto_4

    :cond_6
    move-object/from16 v7, p2

    :cond_7
    const/16 v8, 0x80

    :goto_4
    or-int/2addr v3, v8

    goto :goto_5

    :cond_8
    move-object/from16 v7, p2

    :goto_5
    and-int/lit8 v8, v0, 0x8

    if-eqz v8, :cond_a

    or-int/lit16 v3, v3, 0xc00

    :cond_9
    move/from16 v9, p3

    goto :goto_7

    :cond_a
    and-int/lit16 v9, v15, 0x1c00

    if-nez v9, :cond_9

    move/from16 v9, p3

    invoke-interface {v2, v9}, LG/m;->a(Z)Z

    move-result v10

    if-eqz v10, :cond_b

    const/16 v10, 0x800

    goto :goto_6

    :cond_b
    const/16 v10, 0x400

    :goto_6
    or-int/2addr v3, v10

    :goto_7
    const v10, 0xe000

    and-int/2addr v10, v15

    if-nez v10, :cond_e

    and-int/lit8 v10, v0, 0x10

    if-nez v10, :cond_c

    move-object/from16 v10, p4

    invoke-interface {v2, v10}, LG/m;->W(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_d

    const/16 v11, 0x4000

    goto :goto_8

    :cond_c
    move-object/from16 v10, p4

    :cond_d
    const/16 v11, 0x2000

    :goto_8
    or-int/2addr v3, v11

    goto :goto_9

    :cond_e
    move-object/from16 v10, p4

    :goto_9
    const/high16 v11, 0x70000

    and-int/2addr v11, v15

    if-nez v11, :cond_11

    and-int/lit8 v11, v0, 0x20

    if-nez v11, :cond_f

    move/from16 v11, p5

    invoke-interface {v2, v11}, LG/m;->c(F)Z

    move-result v13

    if-eqz v13, :cond_10

    const/high16 v13, 0x20000

    goto :goto_a

    :cond_f
    move/from16 v11, p5

    :cond_10
    const/high16 v13, 0x10000

    :goto_a
    or-int/2addr v3, v13

    goto :goto_b

    :cond_11
    move/from16 v11, p5

    :goto_b
    const/high16 v13, 0x380000

    and-int/2addr v13, v15

    if-nez v13, :cond_14

    and-int/lit8 v13, v0, 0x40

    if-nez v13, :cond_12

    move-wide/from16 v13, p6

    invoke-interface {v2, v13, v14}, LG/m;->f(J)Z

    move-result v16

    if-eqz v16, :cond_13

    const/high16 v16, 0x100000

    goto :goto_c

    :cond_12
    move-wide/from16 v13, p6

    :cond_13
    const/high16 v16, 0x80000

    :goto_c
    or-int v3, v3, v16

    goto :goto_d

    :cond_14
    move-wide/from16 v13, p6

    :goto_d
    const/high16 v16, 0x1c00000

    and-int v16, v15, v16

    if-nez v16, :cond_17

    and-int/lit16 v4, v0, 0x80

    move/from16 v16, v3

    if-nez v4, :cond_15

    move-wide/from16 v3, p8

    invoke-interface {v2, v3, v4}, LG/m;->f(J)Z

    move-result v17

    if-eqz v17, :cond_16

    const/high16 v17, 0x800000

    goto :goto_e

    :cond_15
    move-wide/from16 v3, p8

    :cond_16
    const/high16 v17, 0x400000

    :goto_e
    or-int v16, v16, v17

    goto :goto_f

    :cond_17
    move/from16 v16, v3

    move-wide/from16 v3, p8

    :goto_f
    const/high16 v17, 0xe000000

    and-int v17, v15, v17

    if-nez v17, :cond_19

    and-int/lit16 v1, v0, 0x100

    move-wide/from16 v3, p10

    if-nez v1, :cond_18

    invoke-interface {v2, v3, v4}, LG/m;->f(J)Z

    move-result v1

    if-eqz v1, :cond_18

    const/high16 v1, 0x4000000

    goto :goto_10

    :cond_18
    const/high16 v1, 0x2000000

    :goto_10
    or-int v16, v16, v1

    goto :goto_11

    :cond_19
    move-wide/from16 v3, p10

    :goto_11
    and-int/lit16 v1, v0, 0x200

    if-eqz v1, :cond_1b

    const/high16 v1, 0x30000000

    :goto_12
    or-int v16, v16, v1

    :cond_1a
    move/from16 v1, v16

    goto :goto_13

    :cond_1b
    const/high16 v1, 0x70000000

    and-int/2addr v1, v15

    if-nez v1, :cond_1a

    invoke-interface {v2, v12}, LG/m;->W(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1c

    const/high16 v1, 0x20000000

    goto :goto_12

    :cond_1c
    const/high16 v1, 0x10000000

    goto :goto_12

    :goto_13
    const v16, 0x5b6db6db

    and-int v16, v1, v16

    const v17, 0x12492492

    xor-int v16, v16, v17

    if-nez v16, :cond_1e

    invoke-interface {v2}, LG/m;->k()Z

    move-result v16

    if-nez v16, :cond_1d

    goto :goto_14

    .line 2
    :cond_1d
    invoke-interface {v2}, LG/m;->M()V

    move-object v15, v2

    move-object v2, v6

    move-object v5, v10

    move v6, v11

    move-wide v11, v3

    move-object v3, v7

    move v4, v9

    move-wide v7, v13

    move-wide/from16 v9, p8

    goto/16 :goto_1e

    :cond_1e
    :goto_14
    and-int/lit8 v16, v15, 0x1

    const v4, -0xe000001

    const v17, -0x1c00001

    const v18, -0x380001

    const v19, -0x70001

    const v20, -0xe001

    if-eqz v16, :cond_26

    .line 3
    invoke-interface {v2}, LG/m;->O()Z

    move-result v16

    if-eqz v16, :cond_1f

    goto :goto_15

    .line 4
    :cond_1f
    invoke-interface {v2}, LG/m;->i()V

    and-int/lit8 v5, v0, 0x4

    if-eqz v5, :cond_20

    and-int/lit16 v1, v1, -0x381

    :cond_20
    and-int/lit8 v5, v0, 0x10

    if-eqz v5, :cond_21

    and-int v1, v1, v20

    :cond_21
    and-int/lit8 v5, v0, 0x20

    if-eqz v5, :cond_22

    and-int v1, v1, v19

    :cond_22
    and-int/lit8 v5, v0, 0x40

    if-eqz v5, :cond_23

    and-int v1, v1, v18

    :cond_23
    and-int/lit16 v5, v0, 0x80

    if-eqz v5, :cond_24

    and-int v1, v1, v17

    :cond_24
    and-int/lit16 v5, v0, 0x100

    if-eqz v5, :cond_25

    and-int/2addr v1, v4

    :cond_25
    move-wide/from16 v3, p8

    move-wide/from16 v17, p10

    move v5, v1

    move-object v1, v6

    move-object v6, v10

    goto/16 :goto_1d

    .line 5
    :cond_26
    :goto_15
    invoke-interface {v2}, LG/m;->H()V

    if-eqz v5, :cond_27

    .line 6
    sget-object v5, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    goto :goto_16

    :cond_27
    move-object v5, v6

    :goto_16
    and-int/lit8 v6, v0, 0x4

    if-eqz v6, :cond_28

    .line 7
    sget-object v6, LE/s;->q:LE/s;

    const/4 v7, 0x6

    move/from16 v16, v4

    const/4 v3, 0x2

    const/4 v4, 0x0

    invoke-static {v6, v4, v2, v7, v3}, LE/q;->i(LE/s;Lkotlin/jvm/functions/Function1;LG/m;II)LE/r;

    move-result-object v3

    and-int/lit16 v1, v1, -0x381

    goto :goto_17

    :cond_28
    move/from16 v16, v4

    move-object v3, v7

    :goto_17
    if-eqz v8, :cond_29

    const/4 v9, 0x1

    :cond_29
    and-int/lit8 v4, v0, 0x10

    const/4 v6, 0x0

    if-eqz v4, :cond_2a

    .line 8
    sget-object v4, LE/G;->a:LE/G;

    invoke-virtual {v4, v2, v6}, LE/G;->b(LG/m;I)LE/L;

    move-result-object v4

    invoke-virtual {v4}, LE/L;->a()LA/a;

    move-result-object v4

    and-int v1, v1, v20

    goto :goto_18

    :cond_2a
    move-object v4, v10

    :goto_18
    and-int/lit8 v7, v0, 0x20

    if-eqz v7, :cond_2b

    .line 9
    sget-object v7, LE/p;->a:LE/p;

    invoke-virtual {v7}, LE/p;->a()F

    move-result v7

    and-int v1, v1, v19

    goto :goto_19

    :cond_2b
    move v7, v11

    :goto_19
    and-int/lit8 v8, v0, 0x40

    if-eqz v8, :cond_2c

    .line 10
    sget-object v8, LE/G;->a:LE/G;

    invoke-virtual {v8, v2, v6}, LE/G;->a(LG/m;I)LE/e;

    move-result-object v8

    invoke-virtual {v8}, LE/e;->l()J

    move-result-wide v10

    and-int v1, v1, v18

    goto :goto_1a

    :cond_2c
    move-wide v10, v13

    :goto_1a
    and-int/lit16 v8, v0, 0x80

    if-eqz v8, :cond_2d

    shr-int/lit8 v8, v1, 0x12

    and-int/lit8 v8, v8, 0xe

    .line 11
    invoke-static {v10, v11, v2, v8}, LE/f;->b(JLG/m;I)J

    move-result-wide v13

    and-int v1, v1, v17

    goto :goto_1b

    :cond_2d
    move-wide/from16 v13, p8

    :goto_1b
    and-int/lit16 v8, v0, 0x100

    if-eqz v8, :cond_2e

    .line 12
    sget-object v8, LE/p;->a:LE/p;

    invoke-virtual {v8, v2, v6}, LE/p;->b(LG/m;I)J

    move-result-wide v17

    and-int v1, v1, v16

    goto :goto_1c

    :cond_2e
    move-wide/from16 v17, p10

    :goto_1c
    invoke-interface {v2}, LG/m;->x()V

    move-object v6, v5

    move v5, v1

    move-object v1, v6

    move-object v6, v4

    move/from16 v22, v7

    move-object v7, v3

    move-wide v3, v13

    move-wide v13, v10

    move/from16 v11, v22

    :goto_1d
    const v8, -0x2b2019d8

    .line 13
    invoke-interface {v2, v8}, LG/m;->B(I)V

    const v8, -0x384349

    .line 14
    invoke-interface {v2, v8}, LG/m;->B(I)V

    .line 15
    invoke-interface {v2}, LG/m;->C()Ljava/lang/Object;

    move-result-object v8

    .line 16
    sget-object v10, LG/m;->a:LG/m$a;

    invoke-virtual {v10}, LG/m$a;->a()Ljava/lang/Object;

    move-result-object v10

    if-ne v8, v10, :cond_2f

    .line 17
    sget-object v8, LQa/j;->q:LQa/j;

    invoke-static {v8, v2}, LG/b0;->g(LQa/i;LG/m;)Lxc/N;

    move-result-object v8

    .line 18
    new-instance v10, LG/L;

    invoke-direct {v10, v8}, LG/L;-><init>(Lxc/N;)V

    .line 19
    invoke-interface {v2, v10}, LG/m;->u(Ljava/lang/Object;)V

    move-object v8, v10

    .line 20
    :cond_2f
    invoke-interface {v2}, LG/m;->V()V

    .line 21
    check-cast v8, LG/L;

    .line 22
    invoke-virtual {v8}, LG/L;->b()Lxc/N;

    move-result-object v8

    invoke-interface {v2}, LG/m;->V()V

    const/4 v10, 0x0

    move-object/from16 p13, v2

    const/4 v0, 0x0

    const/4 v2, 0x1

    .line 23
    invoke-static {v1, v10, v2, v0}, Landroidx/compose/foundation/layout/m;->c(Landroidx/compose/ui/e;FILjava/lang/Object;)Landroidx/compose/ui/e;

    move-result-object v16

    new-instance v0, LE/q$a;

    move-object/from16 v15, p13

    move v2, v9

    move-wide v9, v3

    move v3, v5

    move-wide/from16 v4, v17

    move-object/from16 v17, v1

    move-object v1, v7

    move-wide/from16 v22, v13

    move-object/from16 v14, p0

    move-object v13, v8

    move-wide/from16 v7, v22

    invoke-direct/range {v0 .. v14}, LE/q$a;-><init>(LE/r;ZIJLa0/x0;JJFLkotlin/jvm/functions/Function2;Lxc/N;Lab/o;)V

    const v3, -0x30deaa95

    const/4 v12, 0x1

    invoke-static {v15, v3, v12, v0}, LO/g;->b(LG/m;IZLjava/lang/Object;)LO/b;

    move-result-object v0

    const/16 v3, 0xc00

    const/4 v12, 0x6

    const/4 v13, 0x0

    const/4 v14, 0x0

    move-object/from16 p4, v0

    move/from16 p6, v3

    move/from16 p7, v12

    move-object/from16 p2, v13

    move/from16 p3, v14

    move-object/from16 p5, v15

    move-object/from16 p1, v16

    invoke-static/range {p1 .. p7}, Ly/n;->c(Landroidx/compose/ui/e;LT/d;ZLab/o;LG/m;II)V

    move-wide/from16 v22, v4

    move-object v5, v6

    move v6, v11

    move-wide/from16 v11, v22

    move-object v3, v1

    move v4, v2

    move-object/from16 v2, v17

    .line 24
    :goto_1e
    invoke-interface {v15}, LG/m;->m()LG/w1;

    move-result-object v0

    if-nez v0, :cond_30

    return-void

    :cond_30
    move-object v1, v0

    new-instance v0, LE/q$b;

    move-object/from16 v13, p12

    move/from16 v14, p14

    move/from16 v15, p15

    move-object/from16 v21, v1

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v15}, LE/q$b;-><init>(Lab/o;Landroidx/compose/ui/e;LE/r;ZLa0/x0;FJJJLkotlin/jvm/functions/Function2;II)V

    move-object/from16 v1, v21

    invoke-interface {v1, v0}, LG/w1;->a(Lkotlin/jvm/functions/Function2;)V

    return-void
.end method

.method private static final b(ZLab/a;Lab/a;JLG/m;I)V
    .locals 8

    .line 1
    const v0, 0x3c3bd3ad

    .line 2
    .line 3
    .line 4
    invoke-interface {p5, v0}, LG/m;->j(I)LG/m;

    .line 5
    .line 6
    .line 7
    move-result-object p5

    .line 8
    and-int/lit8 v0, p6, 0xe

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-interface {p5, p0}, LG/m;->a(Z)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x2

    .line 21
    :goto_0
    or-int/2addr v0, p6

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v0, p6

    .line 24
    :goto_1
    and-int/lit8 v1, p6, 0x70

    .line 25
    .line 26
    if-nez v1, :cond_3

    .line 27
    .line 28
    invoke-interface {p5, p1}, LG/m;->W(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    const/16 v1, 0x20

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v1, 0x10

    .line 38
    .line 39
    :goto_2
    or-int/2addr v0, v1

    .line 40
    :cond_3
    and-int/lit16 v1, p6, 0x380

    .line 41
    .line 42
    if-nez v1, :cond_5

    .line 43
    .line 44
    invoke-interface {p5, p2}, LG/m;->W(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_4

    .line 49
    .line 50
    const/16 v1, 0x100

    .line 51
    .line 52
    goto :goto_3

    .line 53
    :cond_4
    const/16 v1, 0x80

    .line 54
    .line 55
    :goto_3
    or-int/2addr v0, v1

    .line 56
    :cond_5
    and-int/lit16 v1, p6, 0x1c00

    .line 57
    .line 58
    if-nez v1, :cond_7

    .line 59
    .line 60
    invoke-interface {p5, p3, p4}, LG/m;->f(J)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_6

    .line 65
    .line 66
    const/16 v1, 0x800

    .line 67
    .line 68
    goto :goto_4

    .line 69
    :cond_6
    const/16 v1, 0x400

    .line 70
    .line 71
    :goto_4
    or-int/2addr v0, v1

    .line 72
    :cond_7
    and-int/lit16 v0, v0, 0x16db

    .line 73
    .line 74
    xor-int/lit16 v0, v0, 0x492

    .line 75
    .line 76
    if-nez v0, :cond_9

    .line 77
    .line 78
    invoke-interface {p5}, LG/m;->k()Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-nez v0, :cond_8

    .line 83
    .line 84
    goto :goto_5

    .line 85
    :cond_8
    invoke-interface {p5}, LG/m;->M()V

    .line 86
    .line 87
    .line 88
    goto/16 :goto_7

    .line 89
    .line 90
    :cond_9
    :goto_5
    sget-object v0, LE/T;->a:LE/T$a;

    .line 91
    .line 92
    invoke-virtual {v0}, LE/T$a;->a()I

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    const/4 v1, 0x0

    .line 97
    invoke-static {v0, p5, v1}, LE/U;->a(ILG/m;I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    const v2, -0x384098

    .line 102
    .line 103
    .line 104
    const/4 v3, 0x1

    .line 105
    const/4 v4, 0x0

    .line 106
    if-eqz p0, :cond_e

    .line 107
    .line 108
    const v5, 0x3c3bd46b

    .line 109
    .line 110
    .line 111
    invoke-interface {p5, v5}, LG/m;->B(I)V

    .line 112
    .line 113
    .line 114
    sget-object v5, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 115
    .line 116
    const v6, -0x384212

    .line 117
    .line 118
    .line 119
    invoke-interface {p5, v6}, LG/m;->B(I)V

    .line 120
    .line 121
    .line 122
    invoke-interface {p5, p1}, LG/m;->W(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v6

    .line 126
    invoke-interface {p5}, LG/m;->C()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v7

    .line 130
    if-nez v6, :cond_a

    .line 131
    .line 132
    sget-object v6, LG/m;->a:LG/m$a;

    .line 133
    .line 134
    invoke-virtual {v6}, LG/m$a;->a()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v6

    .line 138
    if-ne v7, v6, :cond_b

    .line 139
    .line 140
    :cond_a
    new-instance v7, LE/q$e;

    .line 141
    .line 142
    invoke-direct {v7, p1, v4}, LE/q$e;-><init>(Lab/a;LQa/e;)V

    .line 143
    .line 144
    .line 145
    invoke-interface {p5, v7}, LG/m;->u(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    :cond_b
    invoke-interface {p5}, LG/m;->V()V

    .line 149
    .line 150
    .line 151
    check-cast v7, Lkotlin/jvm/functions/Function2;

    .line 152
    .line 153
    invoke-static {v5, p1, v7}, Li0/O;->c(Landroidx/compose/ui/e;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/e;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    invoke-interface {p5, v2}, LG/m;->B(I)V

    .line 158
    .line 159
    .line 160
    invoke-interface {p5, v0}, LG/m;->W(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v6

    .line 164
    invoke-interface {p5, p1}, LG/m;->W(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v7

    .line 168
    or-int/2addr v6, v7

    .line 169
    invoke-interface {p5}, LG/m;->C()Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v7

    .line 173
    if-nez v6, :cond_c

    .line 174
    .line 175
    sget-object v6, LG/m;->a:LG/m$a;

    .line 176
    .line 177
    invoke-virtual {v6}, LG/m$a;->a()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v6

    .line 181
    if-ne v7, v6, :cond_d

    .line 182
    .line 183
    :cond_c
    new-instance v7, LE/q$f;

    .line 184
    .line 185
    invoke-direct {v7, v0, p1}, LE/q$f;-><init>(Ljava/lang/String;Lab/a;)V

    .line 186
    .line 187
    .line 188
    invoke-interface {p5, v7}, LG/m;->u(Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    :cond_d
    invoke-interface {p5}, LG/m;->V()V

    .line 192
    .line 193
    .line 194
    check-cast v7, Lkotlin/jvm/functions/Function1;

    .line 195
    .line 196
    invoke-static {v5, v3, v7}, Lv0/r;->b(Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/e;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    invoke-interface {p5}, LG/m;->V()V

    .line 201
    .line 202
    .line 203
    goto :goto_6

    .line 204
    :cond_e
    const v0, 0x3c3bd56d

    .line 205
    .line 206
    .line 207
    invoke-interface {p5, v0}, LG/m;->B(I)V

    .line 208
    .line 209
    .line 210
    invoke-interface {p5}, LG/m;->V()V

    .line 211
    .line 212
    .line 213
    sget-object v0, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 214
    .line 215
    :goto_6
    sget-object v5, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 216
    .line 217
    const/4 v6, 0x0

    .line 218
    invoke-static {v5, v6, v3, v4}, Landroidx/compose/foundation/layout/m;->c(Landroidx/compose/ui/e;FILjava/lang/Object;)Landroidx/compose/ui/e;

    .line 219
    .line 220
    .line 221
    move-result-object v3

    .line 222
    invoke-interface {v3, v0}, Landroidx/compose/ui/e;->c(Landroidx/compose/ui/e;)Landroidx/compose/ui/e;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    invoke-static {p3, p4}, La0/Z;->g(J)La0/Z;

    .line 227
    .line 228
    .line 229
    move-result-object v3

    .line 230
    invoke-interface {p5, v2}, LG/m;->B(I)V

    .line 231
    .line 232
    .line 233
    invoke-interface {p5, v3}, LG/m;->W(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    move-result v2

    .line 237
    invoke-interface {p5, p2}, LG/m;->W(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result v3

    .line 241
    or-int/2addr v2, v3

    .line 242
    invoke-interface {p5}, LG/m;->C()Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v3

    .line 246
    if-nez v2, :cond_f

    .line 247
    .line 248
    sget-object v2, LG/m;->a:LG/m$a;

    .line 249
    .line 250
    invoke-virtual {v2}, LG/m$a;->a()Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v2

    .line 254
    if-ne v3, v2, :cond_10

    .line 255
    .line 256
    :cond_f
    new-instance v3, LE/q$c;

    .line 257
    .line 258
    invoke-direct {v3, p3, p4, p2}, LE/q$c;-><init>(JLab/a;)V

    .line 259
    .line 260
    .line 261
    invoke-interface {p5, v3}, LG/m;->u(Ljava/lang/Object;)V

    .line 262
    .line 263
    .line 264
    :cond_10
    invoke-interface {p5}, LG/m;->V()V

    .line 265
    .line 266
    .line 267
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 268
    .line 269
    invoke-static {v0, v3, p5, v1}, Lu/e;->b(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;LG/m;I)V

    .line 270
    .line 271
    .line 272
    :goto_7
    invoke-interface {p5}, LG/m;->m()LG/w1;

    .line 273
    .line 274
    .line 275
    move-result-object p5

    .line 276
    if-nez p5, :cond_11

    .line 277
    .line 278
    return-void

    .line 279
    :cond_11
    new-instance v0, LE/q$d;

    .line 280
    .line 281
    move v1, p0

    .line 282
    move-object v2, p1

    .line 283
    move-object v3, p2

    .line 284
    move-wide v4, p3

    .line 285
    move v6, p6

    .line 286
    invoke-direct/range {v0 .. v6}, LE/q$d;-><init>(ZLab/a;Lab/a;JI)V

    .line 287
    .line 288
    .line 289
    invoke-interface {p5, v0}, LG/w1;->a(Lkotlin/jvm/functions/Function2;)V

    .line 290
    .line 291
    .line 292
    return-void
.end method

.method public static final synthetic c(ZLab/a;Lab/a;JLG/m;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, LE/q;->b(ZLab/a;Lab/a;JLG/m;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic d(FFF)F
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LE/q;->h(FFF)F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic e()Ls/U;
    .locals 1

    .line 1
    sget-object v0, LE/q;->c:Ls/U;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic f()F
    .locals 1

    .line 1
    sget v0, LE/q;->b:F

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic g()F
    .locals 1

    .line 1
    sget v0, LE/q;->a:F

    .line 2
    .line 3
    return v0
.end method

.method private static final h(FFF)F
    .locals 0

    .line 1
    sub-float/2addr p2, p0

    .line 2
    sub-float/2addr p1, p0

    .line 3
    div-float/2addr p2, p1

    .line 4
    const/4 p0, 0x0

    .line 5
    const/high16 p1, 0x3f800000    # 1.0f

    .line 6
    .line 7
    invoke-static {p2, p0, p1}, Lhb/g;->l(FFF)F

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static final i(LE/s;Lkotlin/jvm/functions/Function1;LG/m;II)LE/r;
    .locals 7

    .line 1
    const-string p3, "initialValue"

    .line 2
    .line 3
    invoke-static {p0, p3}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const p3, -0x5bd90688

    .line 7
    .line 8
    .line 9
    invoke-interface {p2, p3}, LG/m;->B(I)V

    .line 10
    .line 11
    .line 12
    and-int/lit8 p3, p4, 0x2

    .line 13
    .line 14
    if-eqz p3, :cond_0

    .line 15
    .line 16
    sget-object p1, LE/q$g;->r:LE/q$g;

    .line 17
    .line 18
    :cond_0
    const/4 p3, 0x0

    .line 19
    new-array v0, p3, [Ljava/lang/Object;

    .line 20
    .line 21
    sget-object p3, LE/r;->b:LE/r$a;

    .line 22
    .line 23
    invoke-virtual {p3, p1}, LE/r$a;->a(Lkotlin/jvm/functions/Function1;)LP/i;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    new-instance v3, LE/q$h;

    .line 28
    .line 29
    invoke-direct {v3, p0, p1}, LE/q$h;-><init>(LE/s;Lkotlin/jvm/functions/Function1;)V

    .line 30
    .line 31
    .line 32
    const/16 v5, 0x48

    .line 33
    .line 34
    const/4 v6, 0x4

    .line 35
    const/4 v2, 0x0

    .line 36
    move-object v4, p2

    .line 37
    invoke-static/range {v0 .. v6}, LP/b;->d([Ljava/lang/Object;LP/i;Ljava/lang/String;Lab/a;LG/m;II)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    check-cast p0, LE/r;

    .line 42
    .line 43
    invoke-interface {v4}, LG/m;->V()V

    .line 44
    .line 45
    .line 46
    return-object p0
.end method
