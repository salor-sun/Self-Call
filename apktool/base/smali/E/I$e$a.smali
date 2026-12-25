.class final LE/I$e$a;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/I$e;->a(Lm0/z;J)Lm0/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic A:Lkotlin/jvm/functions/Function2;

.field final synthetic B:I

.field final synthetic C:Lab/o;

.field final synthetic r:Lm0/z;

.field final synthetic s:Lkotlin/jvm/functions/Function2;

.field final synthetic t:Lkotlin/jvm/functions/Function2;

.field final synthetic u:Lkotlin/jvm/functions/Function2;

.field final synthetic v:I

.field final synthetic w:I

.field final synthetic x:Z

.field final synthetic y:I

.field final synthetic z:J


# direct methods
.method constructor <init>(Lm0/z;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IIZIJLkotlin/jvm/functions/Function2;ILab/o;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/I$e$a;->r:Lm0/z;

    .line 2
    .line 3
    iput-object p2, p0, LE/I$e$a;->s:Lkotlin/jvm/functions/Function2;

    .line 4
    .line 5
    iput-object p3, p0, LE/I$e$a;->t:Lkotlin/jvm/functions/Function2;

    .line 6
    .line 7
    iput-object p4, p0, LE/I$e$a;->u:Lkotlin/jvm/functions/Function2;

    .line 8
    .line 9
    iput p5, p0, LE/I$e$a;->v:I

    .line 10
    .line 11
    iput p6, p0, LE/I$e$a;->w:I

    .line 12
    .line 13
    iput-boolean p7, p0, LE/I$e$a;->x:Z

    .line 14
    .line 15
    iput p8, p0, LE/I$e$a;->y:I

    .line 16
    .line 17
    iput-wide p9, p0, LE/I$e$a;->z:J

    .line 18
    .line 19
    iput-object p11, p0, LE/I$e$a;->A:Lkotlin/jvm/functions/Function2;

    .line 20
    .line 21
    iput p12, p0, LE/I$e$a;->B:I

    .line 22
    .line 23
    iput-object p13, p0, LE/I$e$a;->C:Lab/o;

    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 27
    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/layout/m$a;)V
    .locals 27

    move-object/from16 v0, p0

    const-string v1, "$this$layout"

    move-object/from16 v2, p1

    invoke-static {v2, v1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v1, v0, LE/I$e$a;->r:Lm0/z;

    sget-object v3, LE/J;->q:LE/J;

    iget-object v4, v0, LE/I$e$a;->s:Lkotlin/jvm/functions/Function2;

    invoke-interface {v1, v3, v4}, Lm0/z;->J(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;

    move-result-object v1

    iget-wide v3, v0, LE/I$e$a;->z:J

    .line 2
    new-instance v9, Ljava/util/ArrayList;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v5

    invoke-direct {v9, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 3
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v5

    add-int/lit8 v5, v5, -0x1

    const/4 v10, 0x0

    if-ltz v5, :cond_1

    move v6, v10

    :goto_0
    add-int/lit8 v7, v6, 0x1

    .line 4
    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    .line 5
    check-cast v6, Lm0/r;

    .line 6
    invoke-interface {v6, v3, v4}, Lm0/r;->U(J)Landroidx/compose/ui/layout/m;

    move-result-object v6

    invoke-interface {v9, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    if-le v7, v5, :cond_0

    goto :goto_1

    :cond_0
    move v6, v7

    goto :goto_0

    .line 7
    :cond_1
    :goto_1
    invoke-interface {v9}, Ljava/util/List;->isEmpty()Z

    move-result v1

    const/4 v4, 0x1

    if-eqz v1, :cond_2

    const/4 v1, 0x0

    goto :goto_3

    .line 8
    :cond_2
    invoke-interface {v9, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    .line 9
    move-object v5, v1

    check-cast v5, Landroidx/compose/ui/layout/m;

    .line 10
    invoke-virtual {v5}, Landroidx/compose/ui/layout/m;->t0()I

    move-result v5

    .line 11
    invoke-static {v9}, LNa/u;->n(Ljava/util/List;)I

    move-result v6

    if-gt v4, v6, :cond_5

    move v7, v4

    :goto_2
    add-int/lit8 v8, v7, 0x1

    .line 12
    invoke-interface {v9, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    .line 13
    move-object v12, v11

    check-cast v12, Landroidx/compose/ui/layout/m;

    .line 14
    invoke-virtual {v12}, Landroidx/compose/ui/layout/m;->t0()I

    move-result v12

    if-ge v5, v12, :cond_3

    move-object v1, v11

    move v5, v12

    :cond_3
    if-ne v7, v6, :cond_4

    goto :goto_3

    :cond_4
    move v7, v8

    goto :goto_2

    :cond_5
    :goto_3
    check-cast v1, Landroidx/compose/ui/layout/m;

    if-nez v1, :cond_6

    move v5, v10

    goto :goto_4

    :cond_6
    invoke-virtual {v1}, Landroidx/compose/ui/layout/m;->t0()I

    move-result v1

    move v5, v1

    .line 15
    :goto_4
    iget-object v1, v0, LE/I$e$a;->r:Lm0/z;

    sget-object v6, LE/J;->s:LE/J;

    iget-object v7, v0, LE/I$e$a;->t:Lkotlin/jvm/functions/Function2;

    invoke-interface {v1, v6, v7}, Lm0/z;->J(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;

    move-result-object v1

    iget-wide v6, v0, LE/I$e$a;->z:J

    .line 16
    new-instance v11, Ljava/util/ArrayList;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v8

    invoke-direct {v11, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 17
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v8

    add-int/lit8 v8, v8, -0x1

    if-ltz v8, :cond_8

    move v12, v10

    :goto_5
    add-int/lit8 v13, v12, 0x1

    .line 18
    invoke-interface {v1, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    .line 19
    check-cast v12, Lm0/r;

    .line 20
    invoke-interface {v12, v6, v7}, Lm0/r;->U(J)Landroidx/compose/ui/layout/m;

    move-result-object v12

    invoke-interface {v11, v12}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    if-le v13, v8, :cond_7

    goto :goto_6

    :cond_7
    move v12, v13

    goto :goto_5

    .line 21
    :cond_8
    :goto_6
    invoke-interface {v11}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_9

    const/4 v1, 0x0

    goto :goto_8

    .line 22
    :cond_9
    invoke-interface {v11, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    .line 23
    move-object v6, v1

    check-cast v6, Landroidx/compose/ui/layout/m;

    .line 24
    invoke-virtual {v6}, Landroidx/compose/ui/layout/m;->t0()I

    move-result v6

    .line 25
    invoke-static {v11}, LNa/u;->n(Ljava/util/List;)I

    move-result v7

    if-gt v4, v7, :cond_c

    move v8, v4

    :goto_7
    add-int/lit8 v12, v8, 0x1

    .line 26
    invoke-interface {v11, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    .line 27
    move-object v14, v13

    check-cast v14, Landroidx/compose/ui/layout/m;

    .line 28
    invoke-virtual {v14}, Landroidx/compose/ui/layout/m;->t0()I

    move-result v14

    if-ge v6, v14, :cond_a

    move-object v1, v13

    move v6, v14

    :cond_a
    if-ne v8, v7, :cond_b

    goto :goto_8

    :cond_b
    move v8, v12

    goto :goto_7

    :cond_c
    :goto_8
    check-cast v1, Landroidx/compose/ui/layout/m;

    if-nez v1, :cond_d

    move v1, v10

    goto :goto_9

    :cond_d
    invoke-virtual {v1}, Landroidx/compose/ui/layout/m;->t0()I

    move-result v1

    .line 29
    :goto_9
    iget-object v6, v0, LE/I$e$a;->r:Lm0/z;

    sget-object v7, LE/J;->t:LE/J;

    iget-object v8, v0, LE/I$e$a;->u:Lkotlin/jvm/functions/Function2;

    invoke-interface {v6, v7, v8}, Lm0/z;->J(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;

    move-result-object v6

    iget-wide v7, v0, LE/I$e$a;->z:J

    .line 30
    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 31
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_e
    :goto_a
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_10

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    .line 32
    check-cast v13, Lm0/r;

    .line 33
    invoke-interface {v13, v7, v8}, Lm0/r;->U(J)Landroidx/compose/ui/layout/m;

    move-result-object v13

    invoke-virtual {v13}, Landroidx/compose/ui/layout/m;->t0()I

    move-result v14

    if-eqz v14, :cond_f

    invoke-virtual {v13}, Landroidx/compose/ui/layout/m;->C0()I

    move-result v14

    if-eqz v14, :cond_f

    goto :goto_b

    :cond_f
    const/4 v13, 0x0

    :goto_b
    if-eqz v13, :cond_e

    .line 34
    invoke-interface {v12, v13}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_a

    .line 35
    :cond_10
    invoke-interface {v12}, Ljava/util/Collection;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_1b

    .line 36
    invoke-interface {v12}, Ljava/util/List;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_11

    const/4 v6, 0x0

    goto :goto_d

    .line 37
    :cond_11
    invoke-interface {v12, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    .line 38
    move-object v7, v6

    check-cast v7, Landroidx/compose/ui/layout/m;

    .line 39
    invoke-virtual {v7}, Landroidx/compose/ui/layout/m;->C0()I

    move-result v7

    .line 40
    invoke-static {v12}, LNa/u;->n(Ljava/util/List;)I

    move-result v8

    if-gt v4, v8, :cond_14

    move v13, v4

    :goto_c
    add-int/lit8 v14, v13, 0x1

    .line 41
    invoke-interface {v12, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v15

    .line 42
    move-object/from16 v16, v15

    check-cast v16, Landroidx/compose/ui/layout/m;

    .line 43
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/ui/layout/m;->C0()I

    move-result v3

    if-ge v7, v3, :cond_12

    move v7, v3

    move-object v6, v15

    :cond_12
    if-ne v13, v8, :cond_13

    goto :goto_d

    :cond_13
    move v13, v14

    goto :goto_c

    :cond_14
    :goto_d
    check-cast v6, Landroidx/compose/ui/layout/m;

    invoke-static {v6}, Lbb/n;->d(Ljava/lang/Object;)V

    invoke-virtual {v6}, Landroidx/compose/ui/layout/m;->C0()I

    move-result v3

    .line 44
    invoke-interface {v12}, Ljava/util/List;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_15

    const/4 v6, 0x0

    goto :goto_f

    .line 45
    :cond_15
    invoke-interface {v12, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    .line 46
    move-object v7, v6

    check-cast v7, Landroidx/compose/ui/layout/m;

    .line 47
    invoke-virtual {v7}, Landroidx/compose/ui/layout/m;->t0()I

    move-result v7

    .line 48
    invoke-static {v12}, LNa/u;->n(Ljava/util/List;)I

    move-result v8

    if-gt v4, v8, :cond_18

    move v13, v4

    :goto_e
    add-int/lit8 v14, v13, 0x1

    .line 49
    invoke-interface {v12, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v15

    .line 50
    move-object/from16 v16, v15

    check-cast v16, Landroidx/compose/ui/layout/m;

    .line 51
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/ui/layout/m;->t0()I

    move-result v10

    if-ge v7, v10, :cond_16

    move v7, v10

    move-object v6, v15

    :cond_16
    if-ne v13, v8, :cond_17

    goto :goto_f

    :cond_17
    move v13, v14

    const/4 v10, 0x0

    goto :goto_e

    :cond_18
    :goto_f
    check-cast v6, Landroidx/compose/ui/layout/m;

    invoke-static {v6}, Lbb/n;->d(Ljava/lang/Object;)V

    invoke-virtual {v6}, Landroidx/compose/ui/layout/m;->t0()I

    move-result v6

    .line 52
    iget v7, v0, LE/I$e$a;->v:I

    sget-object v8, LE/y;->b:LE/y$a;

    invoke-virtual {v8}, LE/y$a;->a()I

    move-result v8

    invoke-static {v7, v8}, LE/y;->e(II)Z

    move-result v7

    if-eqz v7, :cond_1a

    .line 53
    iget-object v7, v0, LE/I$e$a;->r:Lm0/z;

    invoke-interface {v7}, Lm0/h;->getLayoutDirection()LK0/t;

    move-result-object v7

    sget-object v8, LK0/t;->q:LK0/t;

    if-ne v7, v8, :cond_19

    .line 54
    iget v7, v0, LE/I$e$a;->w:I

    iget-object v8, v0, LE/I$e$a;->r:Lm0/z;

    invoke-static {}, LE/I;->d()F

    move-result v10

    invoke-interface {v8, v10}, LK0/d;->i0(F)I

    move-result v8

    sub-int/2addr v7, v8

    sub-int/2addr v7, v3

    goto :goto_10

    .line 55
    :cond_19
    iget-object v7, v0, LE/I$e$a;->r:Lm0/z;

    invoke-static {}, LE/I;->d()F

    move-result v8

    invoke-interface {v7, v8}, LK0/d;->i0(F)I

    move-result v7

    goto :goto_10

    .line 56
    :cond_1a
    iget v7, v0, LE/I$e$a;->w:I

    sub-int/2addr v7, v3

    div-int/lit8 v7, v7, 0x2

    .line 57
    :goto_10
    new-instance v8, LE/x;

    .line 58
    iget-boolean v10, v0, LE/I$e$a;->x:Z

    .line 59
    invoke-direct {v8, v10, v7, v3, v6}, LE/x;-><init>(ZIII)V

    move-object v10, v8

    goto :goto_11

    :cond_1b
    const/4 v10, 0x0

    .line 60
    :goto_11
    iget-object v3, v0, LE/I$e$a;->r:Lm0/z;

    sget-object v6, LE/J;->u:LE/J;

    new-instance v7, LE/I$e$a$b;

    iget-object v8, v0, LE/I$e$a;->A:Lkotlin/jvm/functions/Function2;

    iget v13, v0, LE/I$e$a;->B:I

    invoke-direct {v7, v10, v8, v13}, LE/I$e$a$b;-><init>(LE/x;Lkotlin/jvm/functions/Function2;I)V

    const v8, -0x3abe2126

    invoke-static {v8, v4, v7}, LO/g;->c(IZLjava/lang/Object;)LO/b;

    move-result-object v7

    invoke-interface {v3, v6, v7}, Lm0/z;->J(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;

    move-result-object v3

    .line 61
    iget-wide v6, v0, LE/I$e$a;->z:J

    .line 62
    new-instance v13, Ljava/util/ArrayList;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v8

    invoke-direct {v13, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 63
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v8

    add-int/lit8 v8, v8, -0x1

    if-ltz v8, :cond_1d

    const/4 v14, 0x0

    :goto_12
    add-int/lit8 v15, v14, 0x1

    .line 64
    invoke-interface {v3, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    .line 65
    check-cast v14, Lm0/r;

    .line 66
    invoke-interface {v14, v6, v7}, Lm0/r;->U(J)Landroidx/compose/ui/layout/m;

    move-result-object v14

    invoke-interface {v13, v14}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    if-le v15, v8, :cond_1c

    goto :goto_13

    :cond_1c
    move v14, v15

    goto :goto_12

    .line 67
    :cond_1d
    :goto_13
    invoke-interface {v13}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_1e

    const/4 v3, 0x0

    goto :goto_15

    :cond_1e
    const/4 v14, 0x0

    .line 68
    invoke-interface {v13, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    .line 69
    move-object v6, v3

    check-cast v6, Landroidx/compose/ui/layout/m;

    .line 70
    invoke-virtual {v6}, Landroidx/compose/ui/layout/m;->t0()I

    move-result v6

    .line 71
    invoke-static {v13}, LNa/u;->n(Ljava/util/List;)I

    move-result v7

    if-gt v4, v7, :cond_21

    move v8, v4

    :goto_14
    add-int/lit8 v15, v8, 0x1

    .line 72
    invoke-interface {v13, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v16

    .line 73
    move-object/from16 v18, v16

    check-cast v18, Landroidx/compose/ui/layout/m;

    .line 74
    invoke-virtual/range {v18 .. v18}, Landroidx/compose/ui/layout/m;->t0()I

    move-result v14

    if-ge v6, v14, :cond_1f

    move v6, v14

    move-object/from16 v3, v16

    :cond_1f
    if-ne v8, v7, :cond_20

    goto :goto_15

    :cond_20
    move v8, v15

    const/4 v14, 0x0

    goto :goto_14

    :cond_21
    :goto_15
    check-cast v3, Landroidx/compose/ui/layout/m;

    if-nez v3, :cond_22

    const/4 v14, 0x0

    goto :goto_16

    :cond_22
    invoke-virtual {v3}, Landroidx/compose/ui/layout/m;->t0()I

    move-result v3

    move v14, v3

    :goto_16
    if-nez v10, :cond_23

    const/16 v17, 0x0

    goto :goto_19

    .line 75
    :cond_23
    iget-object v3, v0, LE/I$e$a;->r:Lm0/z;

    iget-boolean v6, v0, LE/I$e$a;->x:Z

    if-nez v14, :cond_24

    .line 76
    invoke-virtual {v10}, LE/x;->a()I

    move-result v6

    invoke-static {}, LE/I;->d()F

    move-result v7

    invoke-interface {v3, v7}, LK0/d;->i0(F)I

    move-result v3

    :goto_17
    add-int/2addr v6, v3

    goto :goto_18

    :cond_24
    if-eqz v6, :cond_25

    .line 77
    invoke-virtual {v10}, LE/x;->a()I

    move-result v3

    div-int/lit8 v3, v3, 0x2

    add-int v6, v14, v3

    goto :goto_18

    .line 78
    :cond_25
    invoke-virtual {v10}, LE/x;->a()I

    move-result v6

    add-int/2addr v6, v14

    invoke-static {}, LE/I;->d()F

    move-result v7

    invoke-interface {v3, v7}, LK0/d;->i0(F)I

    move-result v3

    goto :goto_17

    .line 79
    :goto_18
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    move-object/from16 v17, v3

    :goto_19
    if-eqz v1, :cond_27

    if-nez v17, :cond_26

    move v3, v14

    goto :goto_1a

    .line 80
    :cond_26
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Integer;->intValue()I

    move-result v3

    :goto_1a
    add-int/2addr v1, v3

    goto :goto_1b

    :cond_27
    const/4 v1, 0x0

    .line 81
    :goto_1b
    iget v3, v0, LE/I$e$a;->y:I

    sub-int v24, v3, v5

    .line 82
    iget-object v3, v0, LE/I$e$a;->r:Lm0/z;

    sget-object v6, LE/J;->r:LE/J;

    new-instance v7, LE/I$e$a$a;

    iget-object v8, v0, LE/I$e$a;->C:Lab/o;

    iget v15, v0, LE/I$e$a;->B:I

    invoke-direct {v7, v3, v14, v8, v15}, LE/I$e$a$a;-><init>(Lm0/z;ILab/o;I)V

    const v8, -0x3abe3a6a

    invoke-static {v8, v4, v7}, LO/g;->c(IZLjava/lang/Object;)LO/b;

    move-result-object v4

    invoke-interface {v3, v6, v4}, Lm0/z;->J(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;

    move-result-object v3

    .line 83
    iget-wide v6, v0, LE/I$e$a;->z:J

    .line 84
    new-instance v15, Ljava/util/ArrayList;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v4

    invoke-direct {v15, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 85
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v4

    add-int/lit8 v4, v4, -0x1

    if-ltz v4, :cond_29

    const/4 v8, 0x0

    :goto_1c
    move/from16 v16, v1

    add-int/lit8 v1, v8, 0x1

    .line 86
    invoke-interface {v3, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    .line 87
    check-cast v8, Lm0/r;

    const/16 v25, 0x7

    const/16 v26, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    move-wide/from16 v19, v6

    .line 88
    invoke-static/range {v19 .. v26}, LK0/b;->d(JIIIIILjava/lang/Object;)J

    move-result-wide v6

    invoke-interface {v8, v6, v7}, Lm0/r;->U(J)Landroidx/compose/ui/layout/m;

    move-result-object v6

    invoke-interface {v15, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    if-le v1, v4, :cond_28

    goto :goto_1d

    :cond_28
    move v8, v1

    move/from16 v1, v16

    move-wide/from16 v6, v19

    goto :goto_1c

    :cond_29
    move/from16 v16, v1

    .line 89
    :goto_1d
    invoke-interface {v15}, Ljava/util/List;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    if-ltz v1, :cond_2b

    const/4 v3, 0x0

    :goto_1e
    add-int/lit8 v4, v3, 0x1

    .line 90
    invoke-interface {v15, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    .line 91
    check-cast v3, Landroidx/compose/ui/layout/m;

    const/4 v7, 0x4

    const/4 v8, 0x0

    move v6, v4

    const/4 v4, 0x0

    move/from16 v18, v6

    const/4 v6, 0x0

    move-object/from16 v19, v10

    move/from16 v10, v18

    .line 92
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/m$a;->L(Landroidx/compose/ui/layout/m$a;Landroidx/compose/ui/layout/m;IIFILjava/lang/Object;)V

    if-le v10, v1, :cond_2a

    goto :goto_1f

    :cond_2a
    move-object/from16 v2, p1

    move v3, v10

    move-object/from16 v10, v19

    goto :goto_1e

    :cond_2b
    move-object/from16 v19, v10

    .line 93
    :goto_1f
    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    if-ltz v1, :cond_2d

    const/4 v2, 0x0

    :goto_20
    add-int/lit8 v10, v2, 0x1

    .line 94
    invoke-interface {v9, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    .line 95
    move-object v3, v2

    check-cast v3, Landroidx/compose/ui/layout/m;

    const/4 v7, 0x4

    const/4 v8, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object/from16 v2, p1

    .line 96
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/m$a;->L(Landroidx/compose/ui/layout/m$a;Landroidx/compose/ui/layout/m;IIFILjava/lang/Object;)V

    if-le v10, v1, :cond_2c

    goto :goto_21

    :cond_2c
    move v2, v10

    goto :goto_20

    .line 97
    :cond_2d
    :goto_21
    iget v1, v0, LE/I$e$a;->y:I

    .line 98
    invoke-interface {v11}, Ljava/util/List;->size()I

    move-result v2

    add-int/lit8 v9, v2, -0x1

    if-ltz v9, :cond_2f

    const/4 v2, 0x0

    :goto_22
    add-int/lit8 v10, v2, 0x1

    .line 99
    invoke-interface {v11, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    .line 100
    move-object v3, v2

    check-cast v3, Landroidx/compose/ui/layout/m;

    sub-int v5, v1, v16

    const/4 v7, 0x4

    const/4 v8, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    move-object/from16 v2, p1

    .line 101
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/m$a;->L(Landroidx/compose/ui/layout/m$a;Landroidx/compose/ui/layout/m;IIFILjava/lang/Object;)V

    if-le v10, v9, :cond_2e

    goto :goto_23

    :cond_2e
    move v2, v10

    goto :goto_22

    .line 102
    :cond_2f
    :goto_23
    iget v1, v0, LE/I$e$a;->y:I

    .line 103
    invoke-interface {v13}, Ljava/util/List;->size()I

    move-result v2

    add-int/lit8 v9, v2, -0x1

    if-ltz v9, :cond_31

    const/4 v2, 0x0

    :goto_24
    add-int/lit8 v10, v2, 0x1

    .line 104
    invoke-interface {v13, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    .line 105
    move-object v3, v2

    check-cast v3, Landroidx/compose/ui/layout/m;

    sub-int v5, v1, v14

    const/4 v7, 0x4

    const/4 v8, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    move-object/from16 v2, p1

    .line 106
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/m$a;->L(Landroidx/compose/ui/layout/m$a;Landroidx/compose/ui/layout/m;IIFILjava/lang/Object;)V

    if-le v10, v9, :cond_30

    goto :goto_25

    :cond_30
    move v2, v10

    goto :goto_24

    :cond_31
    :goto_25
    if-nez v19, :cond_32

    return-void

    .line 107
    :cond_32
    iget v1, v0, LE/I$e$a;->y:I

    .line 108
    invoke-interface {v12}, Ljava/util/List;->size()I

    move-result v2

    add-int/lit8 v9, v2, -0x1

    if-ltz v9, :cond_34

    const/4 v10, 0x0

    :goto_26
    add-int/lit8 v11, v10, 0x1

    .line 109
    invoke-interface {v12, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    .line 110
    move-object v3, v2

    check-cast v3, Landroidx/compose/ui/layout/m;

    .line 111
    invoke-virtual/range {v19 .. v19}, LE/x;->b()I

    move-result v4

    invoke-static/range {v17 .. v17}, Lbb/n;->d(Ljava/lang/Object;)V

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Integer;->intValue()I

    move-result v2

    sub-int v5, v1, v2

    const/4 v7, 0x4

    const/4 v8, 0x0

    const/4 v6, 0x0

    move-object/from16 v2, p1

    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/m$a;->L(Landroidx/compose/ui/layout/m$a;Landroidx/compose/ui/layout/m;IIFILjava/lang/Object;)V

    if-le v11, v9, :cond_33

    goto :goto_27

    :cond_33
    move v10, v11

    goto :goto_26

    .line 112
    :cond_34
    :goto_27
    sget-object v1, LMa/D;->a:LMa/D;

    return-void
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroidx/compose/ui/layout/m$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE/I$e$a;->a(Landroidx/compose/ui/layout/m$a;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, LMa/D;->a:LMa/D;

    .line 7
    .line 8
    return-object p1
.end method
