.class final Lv/c$a;
.super LSa/k;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv/c;->b(Li0/J;Lv/s;Lab/o;Lkotlin/jvm/functions/Function1;Lab/a;Lab/a;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field A:I

.field private synthetic B:Ljava/lang/Object;

.field final synthetic C:Lab/a;

.field final synthetic D:Lbb/C;

.field final synthetic E:Lv/s;

.field final synthetic F:Lab/o;

.field final synthetic G:Lkotlin/jvm/functions/Function2;

.field final synthetic H:Lab/a;

.field final synthetic I:Lkotlin/jvm/functions/Function1;

.field s:Ljava/lang/Object;

.field t:Ljava/lang/Object;

.field u:Ljava/lang/Object;

.field v:Ljava/lang/Object;

.field w:Ljava/lang/Object;

.field x:Ljava/lang/Object;

.field y:Z

.field z:F


# direct methods
.method constructor <init>(Lab/a;Lbb/C;Lv/s;Lab/o;Lkotlin/jvm/functions/Function2;Lab/a;Lkotlin/jvm/functions/Function1;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv/c$a;->C:Lab/a;

    .line 2
    .line 3
    iput-object p2, p0, Lv/c$a;->D:Lbb/C;

    .line 4
    .line 5
    iput-object p3, p0, Lv/c$a;->E:Lv/s;

    .line 6
    .line 7
    iput-object p4, p0, Lv/c$a;->F:Lab/o;

    .line 8
    .line 9
    iput-object p5, p0, Lv/c$a;->G:Lkotlin/jvm/functions/Function2;

    .line 10
    .line 11
    iput-object p6, p0, Lv/c$a;->H:Lab/a;

    .line 12
    .line 13
    iput-object p7, p0, Lv/c$a;->I:Lkotlin/jvm/functions/Function1;

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-direct {p0, p1, p8}, LSa/k;-><init>(ILQa/e;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 9

    .line 1
    new-instance v0, Lv/c$a;

    .line 2
    .line 3
    iget-object v1, p0, Lv/c$a;->C:Lab/a;

    .line 4
    .line 5
    iget-object v2, p0, Lv/c$a;->D:Lbb/C;

    .line 6
    .line 7
    iget-object v3, p0, Lv/c$a;->E:Lv/s;

    .line 8
    .line 9
    iget-object v4, p0, Lv/c$a;->F:Lab/o;

    .line 10
    .line 11
    iget-object v5, p0, Lv/c$a;->G:Lkotlin/jvm/functions/Function2;

    .line 12
    .line 13
    iget-object v6, p0, Lv/c$a;->H:Lab/a;

    .line 14
    .line 15
    iget-object v7, p0, Lv/c$a;->I:Lkotlin/jvm/functions/Function1;

    .line 16
    .line 17
    move-object v8, p2

    .line 18
    invoke-direct/range {v0 .. v8}, Lv/c$a;-><init>(Lab/a;Lbb/C;Lv/s;Lab/o;Lkotlin/jvm/functions/Function2;Lab/a;Lkotlin/jvm/functions/Function1;LQa/e;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, v0, Lv/c$a;->B:Ljava/lang/Object;

    .line 22
    .line 23
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

    move-object/from16 v3, p0

    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    move-result-object v6

    .line 1
    iget v0, v3, Lv/c$a;->A:I

    const/4 v11, 0x0

    const/4 v12, 0x1

    const/4 v13, 0x0

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    iget-object v0, v3, Lv/c$a;->v:Ljava/lang/Object;

    check-cast v0, Lbb/C;

    iget-object v1, v3, Lv/c$a;->u:Ljava/lang/Object;

    check-cast v1, Li0/b;

    iget-object v2, v3, Lv/c$a;->t:Ljava/lang/Object;

    check-cast v2, Lv/s;

    iget-object v4, v3, Lv/c$a;->s:Ljava/lang/Object;

    check-cast v4, Lkotlin/jvm/functions/Function2;

    iget-object v5, v3, Lv/c$a;->B:Ljava/lang/Object;

    check-cast v5, Li0/b;

    invoke-static/range {p1 .. p1}, LMa/r;->b(Ljava/lang/Object;)V

    move-object/from16 v9, p1

    move v7, v12

    move-object v8, v13

    goto/16 :goto_25

    :pswitch_1
    iget v0, v3, Lv/c$a;->z:F

    iget-object v1, v3, Lv/c$a;->x:Ljava/lang/Object;

    check-cast v1, Li0/C;

    iget-object v2, v3, Lv/c$a;->w:Ljava/lang/Object;

    check-cast v2, Lv/y;

    iget-object v4, v3, Lv/c$a;->v:Ljava/lang/Object;

    check-cast v4, Lbb/C;

    iget-object v5, v3, Lv/c$a;->u:Ljava/lang/Object;

    check-cast v5, Lbb/C;

    iget-object v14, v3, Lv/c$a;->t:Ljava/lang/Object;

    check-cast v14, Li0/b;

    iget-object v15, v3, Lv/c$a;->s:Ljava/lang/Object;

    check-cast v15, Li0/C;

    const-wide v16, 0x7fc000007fc00000L    # 2.247117487993712E307

    iget-object v7, v3, Lv/c$a;->B:Ljava/lang/Object;

    check-cast v7, Li0/b;

    invoke-static/range {p1 .. p1}, LMa/r;->b(Ljava/lang/Object;)V

    move-object v11, v4

    move-object v10, v5

    move-object v4, v7

    const-wide v18, 0x7fffffff7fffffffL

    move-object v7, v2

    move-object v2, v14

    goto/16 :goto_1f

    :pswitch_2
    const-wide v16, 0x7fc000007fc00000L    # 2.247117487993712E307

    iget v0, v3, Lv/c$a;->z:F

    iget-object v1, v3, Lv/c$a;->w:Ljava/lang/Object;

    check-cast v1, Lv/y;

    iget-object v2, v3, Lv/c$a;->v:Ljava/lang/Object;

    check-cast v2, Lbb/C;

    iget-object v4, v3, Lv/c$a;->u:Ljava/lang/Object;

    check-cast v4, Lbb/C;

    iget-object v5, v3, Lv/c$a;->t:Ljava/lang/Object;

    check-cast v5, Li0/b;

    iget-object v7, v3, Lv/c$a;->s:Ljava/lang/Object;

    check-cast v7, Li0/C;

    iget-object v8, v3, Lv/c$a;->B:Ljava/lang/Object;

    check-cast v8, Li0/b;

    invoke-static/range {p1 .. p1}, LMa/r;->b(Ljava/lang/Object;)V

    move-object v9, v7

    move-object v7, v1

    move-object v1, v9

    move-object/from16 v9, p1

    move-object v11, v2

    move-object v10, v4

    move-object v2, v5

    move-object v4, v8

    const-wide v18, 0x7fffffff7fffffffL

    goto/16 :goto_18

    :pswitch_3
    const-wide v16, 0x7fc000007fc00000L    # 2.247117487993712E307

    iget-object v0, v3, Lv/c$a;->t:Ljava/lang/Object;

    check-cast v0, Li0/C;

    iget-object v1, v3, Lv/c$a;->s:Ljava/lang/Object;

    check-cast v1, Li0/C;

    iget-object v2, v3, Lv/c$a;->B:Ljava/lang/Object;

    check-cast v2, Li0/b;

    invoke-static/range {p1 .. p1}, LMa/r;->b(Ljava/lang/Object;)V

    move-object/from16 v4, p1

    const-wide v18, 0x7fffffff7fffffffL

    goto/16 :goto_11

    :pswitch_4
    const-wide v16, 0x7fc000007fc00000L    # 2.247117487993712E307

    iget v0, v3, Lv/c$a;->z:F

    iget-object v1, v3, Lv/c$a;->x:Ljava/lang/Object;

    check-cast v1, Li0/C;

    iget-object v2, v3, Lv/c$a;->w:Ljava/lang/Object;

    check-cast v2, Lv/y;

    iget-object v4, v3, Lv/c$a;->v:Ljava/lang/Object;

    check-cast v4, Lbb/C;

    iget-object v5, v3, Lv/c$a;->u:Ljava/lang/Object;

    check-cast v5, Lbb/C;

    iget-object v7, v3, Lv/c$a;->t:Ljava/lang/Object;

    check-cast v7, Li0/b;

    iget-object v8, v3, Lv/c$a;->s:Ljava/lang/Object;

    check-cast v8, Li0/C;

    iget-object v14, v3, Lv/c$a;->B:Ljava/lang/Object;

    check-cast v14, Li0/b;

    invoke-static/range {p1 .. p1}, LMa/r;->b(Ljava/lang/Object;)V

    move-object v9, v5

    move-object v5, v2

    move-object v2, v7

    move-object v7, v9

    move-object v9, v4

    move-object v4, v14

    const-wide v18, 0x7fffffff7fffffffL

    goto/16 :goto_c

    :pswitch_5
    const-wide v16, 0x7fc000007fc00000L    # 2.247117487993712E307

    iget v0, v3, Lv/c$a;->z:F

    iget-object v1, v3, Lv/c$a;->w:Ljava/lang/Object;

    check-cast v1, Lv/y;

    iget-object v2, v3, Lv/c$a;->v:Ljava/lang/Object;

    check-cast v2, Lbb/C;

    iget-object v4, v3, Lv/c$a;->u:Ljava/lang/Object;

    check-cast v4, Lbb/C;

    iget-object v5, v3, Lv/c$a;->t:Ljava/lang/Object;

    check-cast v5, Li0/b;

    iget-object v7, v3, Lv/c$a;->s:Ljava/lang/Object;

    check-cast v7, Li0/C;

    iget-object v8, v3, Lv/c$a;->B:Ljava/lang/Object;

    check-cast v8, Li0/b;

    invoke-static/range {p1 .. p1}, LMa/r;->b(Ljava/lang/Object;)V

    move-object v9, v8

    move-object v8, v4

    move-object v4, v9

    move-object v9, v2

    move-object v2, v5

    const-wide v18, 0x7fffffff7fffffffL

    move-object v5, v1

    move-object v1, v7

    move-object/from16 v7, p1

    goto/16 :goto_4

    :pswitch_6
    const-wide v16, 0x7fc000007fc00000L    # 2.247117487993712E307

    iget-boolean v0, v3, Lv/c$a;->y:Z

    iget-object v1, v3, Lv/c$a;->s:Ljava/lang/Object;

    check-cast v1, Li0/C;

    iget-object v2, v3, Lv/c$a;->B:Ljava/lang/Object;

    check-cast v2, Li0/b;

    invoke-static/range {p1 .. p1}, LMa/r;->b(Ljava/lang/Object;)V

    move-object v7, v1

    move-object/from16 v1, p1

    goto :goto_1

    :pswitch_7
    const-wide v16, 0x7fc000007fc00000L    # 2.247117487993712E307

    iget-object v0, v3, Lv/c$a;->B:Ljava/lang/Object;

    check-cast v0, Li0/b;

    invoke-static/range {p1 .. p1}, LMa/r;->b(Ljava/lang/Object;)V

    move-object/from16 v1, p1

    goto :goto_0

    :pswitch_8
    const-wide v16, 0x7fc000007fc00000L    # 2.247117487993712E307

    invoke-static/range {p1 .. p1}, LMa/r;->b(Ljava/lang/Object;)V

    iget-object v0, v3, Lv/c$a;->B:Ljava/lang/Object;

    check-cast v0, Li0/b;

    .line 2
    sget-object v1, Li0/s;->q:Li0/s;

    iput-object v0, v3, Lv/c$a;->B:Ljava/lang/Object;

    iput v12, v3, Lv/c$a;->A:I

    invoke-static {v0, v11, v1, v3}, Lv/w;->e(Li0/b;ZLi0/s;LQa/e;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v6, :cond_0

    goto/16 :goto_24

    .line 3
    :cond_0
    :goto_0
    move-object v7, v1

    check-cast v7, Li0/C;

    .line 4
    iget-object v1, v3, Lv/c$a;->C:Lab/a;

    invoke-interface {v1}, Lab/a;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    if-nez v8, :cond_1

    .line 5
    invoke-virtual {v7}, Li0/C;->a()V

    .line 6
    :cond_1
    iput-object v0, v3, Lv/c$a;->B:Ljava/lang/Object;

    iput-object v7, v3, Lv/c$a;->s:Ljava/lang/Object;

    iput-boolean v8, v3, Lv/c$a;->y:Z

    const/4 v1, 0x2

    iput v1, v3, Lv/c$a;->A:I

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v4, 0x2

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Lv/w;->f(Li0/b;ZLi0/s;LQa/e;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v6, :cond_2

    goto/16 :goto_24

    :cond_2
    move-object v2, v0

    move v0, v8

    .line 7
    :goto_1
    check-cast v1, Li0/C;

    .line 8
    iget-object v4, v3, Lv/c$a;->D:Lbb/C;

    sget-object v5, LZ/e;->b:LZ/e$a;

    invoke-virtual {v5}, LZ/e$a;->c()J

    move-result-wide v14

    iput-wide v14, v4, Lbb/C;->q:J

    if-eqz v0, :cond_12

    .line 9
    :goto_2
    invoke-virtual {v1}, Li0/C;->f()J

    move-result-wide v4

    .line 10
    invoke-virtual {v1}, Li0/C;->m()I

    move-result v0

    .line 11
    iget-object v7, v3, Lv/c$a;->E:Lv/s;

    .line 12
    iget-object v8, v3, Lv/c$a;->D:Lbb/C;

    .line 13
    sget-object v14, LZ/e;->b:LZ/e$a;

    invoke-virtual {v14}, LZ/e$a;->c()J

    move-result-wide v14

    const-wide v18, 0x7fffffff7fffffffL

    .line 14
    invoke-interface {v2}, Li0/b;->u0()Li0/q;

    move-result-object v9

    invoke-static {v9, v4, v5}, Lv/c;->a(Li0/q;J)Z

    move-result v9

    if-eqz v9, :cond_3

    move-object v7, v13

    goto/16 :goto_d

    .line 15
    :cond_3
    invoke-interface {v2}, Li0/b;->getViewConfiguration()Landroidx/compose/ui/platform/d1;

    move-result-object v9

    invoke-static {v9, v0}, Lv/c;->d(Landroidx/compose/ui/platform/d1;I)F

    move-result v0

    .line 16
    new-instance v9, Lbb/C;

    invoke-direct {v9}, Lbb/C;-><init>()V

    iput-wide v4, v9, Lbb/C;->q:J

    .line 17
    new-instance v4, Lv/y;

    invoke-direct {v4, v7, v14, v15, v13}, Lv/y;-><init>(Lv/s;JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v5, v4

    move-object v4, v2

    .line 18
    :goto_3
    iput-object v4, v3, Lv/c$a;->B:Ljava/lang/Object;

    iput-object v1, v3, Lv/c$a;->s:Ljava/lang/Object;

    iput-object v2, v3, Lv/c$a;->t:Ljava/lang/Object;

    iput-object v8, v3, Lv/c$a;->u:Ljava/lang/Object;

    iput-object v9, v3, Lv/c$a;->v:Ljava/lang/Object;

    iput-object v5, v3, Lv/c$a;->w:Ljava/lang/Object;

    iput-object v13, v3, Lv/c$a;->x:Ljava/lang/Object;

    iput v0, v3, Lv/c$a;->z:F

    const/4 v7, 0x3

    iput v7, v3, Lv/c$a;->A:I

    invoke-static {v2, v13, v3, v12, v13}, Li0/b;->b1(Li0/b;Li0/s;LQa/e;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v6, :cond_4

    goto/16 :goto_24

    .line 19
    :cond_4
    :goto_4
    check-cast v7, Li0/q;

    .line 20
    invoke-virtual {v7}, Li0/q;->c()Ljava/util/List;

    move-result-object v10

    .line 21
    invoke-interface {v10}, Ljava/util/Collection;->size()I

    move-result v14

    move v15, v11

    :goto_5
    if-ge v15, v14, :cond_6

    .line 22
    invoke-interface {v10, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v20

    .line 23
    move-object/from16 v21, v20

    check-cast v21, Li0/C;

    .line 24
    invoke-virtual/range {v21 .. v21}, Li0/C;->f()J

    move-result-wide v11

    move/from16 p1, v14

    iget-wide v13, v9, Lbb/C;->q:J

    invoke-static {v11, v12, v13, v14}, Li0/B;->b(JJ)Z

    move-result v11

    if-eqz v11, :cond_5

    goto :goto_6

    :cond_5
    add-int/lit8 v15, v15, 0x1

    move/from16 v14, p1

    const/4 v11, 0x0

    const/4 v12, 0x1

    const/4 v13, 0x0

    goto :goto_5

    :cond_6
    const/16 v20, 0x0

    :goto_6
    move-object/from16 v10, v20

    check-cast v10, Li0/C;

    if-nez v10, :cond_7

    :goto_7
    move-object v2, v4

    :goto_8
    const/4 v7, 0x0

    goto/16 :goto_d

    .line 25
    :cond_7
    invoke-virtual {v10}, Li0/C;->o()Z

    move-result v11

    if-eqz v11, :cond_8

    goto :goto_7

    .line 26
    :cond_8
    invoke-static {v10}, Li0/r;->d(Li0/C;)Z

    move-result v11

    if-eqz v11, :cond_c

    .line 27
    invoke-virtual {v7}, Li0/q;->c()Ljava/util/List;

    move-result-object v7

    .line 28
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    move-result v10

    const/4 v11, 0x0

    :goto_9
    if-ge v11, v10, :cond_a

    .line 29
    invoke-interface {v7, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    .line 30
    move-object v13, v12

    check-cast v13, Li0/C;

    .line 31
    invoke-virtual {v13}, Li0/C;->i()Z

    move-result v13

    if-eqz v13, :cond_9

    goto :goto_a

    :cond_9
    add-int/lit8 v11, v11, 0x1

    goto :goto_9

    :cond_a
    const/4 v12, 0x0

    :goto_a
    check-cast v12, Li0/C;

    if-nez v12, :cond_b

    goto :goto_7

    .line 32
    :cond_b
    invoke-virtual {v12}, Li0/C;->f()J

    move-result-wide v10

    iput-wide v10, v9, Lbb/C;->q:J

    goto :goto_b

    .line 33
    :cond_c
    invoke-virtual {v5, v10, v0}, Lv/y;->a(Li0/C;F)J

    move-result-wide v11

    and-long v13, v11, v18

    cmp-long v7, v13, v16

    if-eqz v7, :cond_e

    .line 34
    invoke-virtual {v10}, Li0/C;->a()V

    .line 35
    iput-wide v11, v8, Lbb/C;->q:J

    .line 36
    invoke-virtual {v10}, Li0/C;->o()Z

    move-result v7

    if-eqz v7, :cond_d

    move-object v2, v4

    move-object v7, v10

    goto :goto_d

    .line 37
    :cond_d
    invoke-virtual {v5}, Lv/y;->e()V

    :goto_b
    const/4 v11, 0x0

    const/4 v12, 0x1

    const/4 v13, 0x0

    goto/16 :goto_3

    .line 38
    :cond_e
    sget-object v7, Li0/s;->s:Li0/s;

    iput-object v4, v3, Lv/c$a;->B:Ljava/lang/Object;

    iput-object v1, v3, Lv/c$a;->s:Ljava/lang/Object;

    iput-object v2, v3, Lv/c$a;->t:Ljava/lang/Object;

    iput-object v8, v3, Lv/c$a;->u:Ljava/lang/Object;

    iput-object v9, v3, Lv/c$a;->v:Ljava/lang/Object;

    iput-object v5, v3, Lv/c$a;->w:Ljava/lang/Object;

    iput-object v10, v3, Lv/c$a;->x:Ljava/lang/Object;

    iput v0, v3, Lv/c$a;->z:F

    const/4 v11, 0x4

    iput v11, v3, Lv/c$a;->A:I

    invoke-interface {v2, v7, v3}, Li0/b;->q0(Li0/s;LQa/e;)Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v6, :cond_f

    goto/16 :goto_24

    :cond_f
    move-object v7, v8

    move-object v8, v1

    move-object v1, v10

    .line 39
    :goto_c
    invoke-virtual {v1}, Li0/C;->o()Z

    move-result v1

    if-eqz v1, :cond_11

    move-object v2, v4

    move-object v1, v8

    goto/16 :goto_8

    :goto_d
    if-eqz v7, :cond_13

    .line 40
    invoke-virtual {v7}, Li0/C;->o()Z

    move-result v0

    if-eqz v0, :cond_10

    goto :goto_e

    :cond_10
    const/4 v11, 0x0

    const/4 v12, 0x1

    const/4 v13, 0x0

    goto/16 :goto_2

    :cond_11
    move-object v1, v8

    const/4 v11, 0x0

    const/4 v12, 0x1

    const/4 v13, 0x0

    move-object v8, v7

    goto/16 :goto_3

    :cond_12
    const-wide v18, 0x7fffffff7fffffffL

    .line 41
    :cond_13
    :goto_e
    sget-boolean v0, Lu/h;->b:Z

    if-eqz v0, :cond_2a

    if-nez v7, :cond_2a

    invoke-interface {v2}, Li0/b;->u0()Li0/q;

    move-result-object v0

    invoke-virtual {v0}, Li0/q;->c()Ljava/util/List;

    move-result-object v0

    .line 42
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v4

    const/4 v5, 0x0

    :goto_f
    if-ge v5, v4, :cond_2a

    .line 43
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    .line 44
    check-cast v8, Li0/C;

    .line 45
    invoke-virtual {v8}, Li0/C;->i()Z

    move-result v8

    if-eqz v8, :cond_29

    move-object v0, v7

    .line 46
    :goto_10
    sget-object v4, Li0/s;->s:Li0/s;

    iput-object v2, v3, Lv/c$a;->B:Ljava/lang/Object;

    iput-object v1, v3, Lv/c$a;->s:Ljava/lang/Object;

    iput-object v0, v3, Lv/c$a;->t:Ljava/lang/Object;

    const/4 v5, 0x0

    iput-object v5, v3, Lv/c$a;->u:Ljava/lang/Object;

    iput-object v5, v3, Lv/c$a;->v:Ljava/lang/Object;

    iput-object v5, v3, Lv/c$a;->w:Ljava/lang/Object;

    iput-object v5, v3, Lv/c$a;->x:Ljava/lang/Object;

    const/4 v5, 0x5

    iput v5, v3, Lv/c$a;->A:I

    invoke-interface {v2, v4, v3}, Li0/b;->q0(Li0/s;LQa/e;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v6, :cond_14

    goto/16 :goto_24

    .line 47
    :cond_14
    :goto_11
    check-cast v4, Li0/q;

    .line 48
    invoke-virtual {v4}, Li0/q;->c()Ljava/util/List;

    move-result-object v5

    .line 49
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v7

    const/4 v8, 0x0

    :goto_12
    if-ge v8, v7, :cond_17

    .line 50
    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    .line 51
    check-cast v9, Li0/C;

    .line 52
    invoke-virtual {v9}, Li0/C;->o()Z

    move-result v9

    if-eqz v9, :cond_16

    invoke-virtual {v4}, Li0/q;->c()Ljava/util/List;

    move-result-object v5

    .line 53
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v7

    const/4 v8, 0x0

    :goto_13
    if-ge v8, v7, :cond_17

    .line 54
    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    .line 55
    check-cast v9, Li0/C;

    .line 56
    invoke-virtual {v9}, Li0/C;->i()Z

    move-result v9

    if-eqz v9, :cond_15

    goto :goto_10

    :cond_15
    add-int/lit8 v8, v8, 0x1

    goto :goto_13

    :cond_16
    add-int/lit8 v8, v8, 0x1

    goto :goto_12

    .line 57
    :cond_17
    invoke-virtual {v4}, Li0/q;->c()Ljava/util/List;

    move-result-object v5

    .line 58
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v7

    const/4 v8, 0x0

    :goto_14
    if-ge v8, v7, :cond_28

    .line 59
    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    .line 60
    check-cast v9, Li0/C;

    .line 61
    invoke-virtual {v9}, Li0/C;->i()Z

    move-result v9

    if-eqz v9, :cond_27

    .line 62
    invoke-virtual {v4}, Li0/q;->c()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, LNa/u;->l0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li0/C;

    if-eqz v0, :cond_18

    invoke-virtual {v0}, Li0/C;->h()J

    move-result-wide v4

    goto :goto_15

    :cond_18
    sget-object v0, LZ/e;->b:LZ/e$a;

    invoke-virtual {v0}, LZ/e$a;->c()J

    move-result-wide v4

    :goto_15
    invoke-virtual {v1}, Li0/C;->h()J

    move-result-wide v7

    invoke-static {v4, v5, v7, v8}, LZ/e;->p(JJ)J

    move-result-wide v4

    .line 63
    invoke-virtual {v1}, Li0/C;->f()J

    move-result-wide v7

    .line 64
    invoke-virtual {v1}, Li0/C;->m()I

    move-result v0

    .line 65
    iget-object v9, v3, Lv/c$a;->E:Lv/s;

    .line 66
    iget-object v10, v3, Lv/c$a;->D:Lbb/C;

    .line 67
    invoke-interface {v2}, Li0/b;->u0()Li0/q;

    move-result-object v11

    invoke-static {v11, v7, v8}, Lv/c;->a(Li0/q;J)Z

    move-result v11

    if-eqz v11, :cond_19

    :goto_16
    const/4 v7, 0x0

    goto/16 :goto_e

    .line 68
    :cond_19
    invoke-interface {v2}, Li0/b;->getViewConfiguration()Landroidx/compose/ui/platform/d1;

    move-result-object v11

    invoke-static {v11, v0}, Lv/c;->d(Landroidx/compose/ui/platform/d1;I)F

    move-result v0

    .line 69
    new-instance v11, Lbb/C;

    invoke-direct {v11}, Lbb/C;-><init>()V

    iput-wide v7, v11, Lbb/C;->q:J

    .line 70
    new-instance v7, Lv/y;

    const/4 v8, 0x0

    invoke-direct {v7, v9, v4, v5, v8}, Lv/y;-><init>(Lv/s;JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v4, v2

    .line 71
    :goto_17
    iput-object v4, v3, Lv/c$a;->B:Ljava/lang/Object;

    iput-object v1, v3, Lv/c$a;->s:Ljava/lang/Object;

    iput-object v2, v3, Lv/c$a;->t:Ljava/lang/Object;

    iput-object v10, v3, Lv/c$a;->u:Ljava/lang/Object;

    iput-object v11, v3, Lv/c$a;->v:Ljava/lang/Object;

    iput-object v7, v3, Lv/c$a;->w:Ljava/lang/Object;

    iput-object v8, v3, Lv/c$a;->x:Ljava/lang/Object;

    iput v0, v3, Lv/c$a;->z:F

    const/4 v5, 0x6

    iput v5, v3, Lv/c$a;->A:I

    const/4 v5, 0x1

    invoke-static {v2, v8, v3, v5, v8}, Li0/b;->b1(Li0/b;Li0/s;LQa/e;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    if-ne v9, v6, :cond_1a

    goto/16 :goto_24

    .line 72
    :cond_1a
    :goto_18
    check-cast v9, Li0/q;

    .line 73
    invoke-virtual {v9}, Li0/q;->c()Ljava/util/List;

    move-result-object v5

    .line 74
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v8

    const/4 v12, 0x0

    :goto_19
    if-ge v12, v8, :cond_1c

    .line 75
    invoke-interface {v5, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    .line 76
    move-object v14, v13

    check-cast v14, Li0/C;

    .line 77
    invoke-virtual {v14}, Li0/C;->f()J

    move-result-wide v14

    move/from16 v20, v8

    move-object/from16 p1, v9

    iget-wide v8, v11, Lbb/C;->q:J

    invoke-static {v14, v15, v8, v9}, Li0/B;->b(JJ)Z

    move-result v8

    if-eqz v8, :cond_1b

    move-object v5, v13

    goto :goto_1a

    :cond_1b
    add-int/lit8 v12, v12, 0x1

    move-object/from16 v9, p1

    move/from16 v8, v20

    goto :goto_19

    :cond_1c
    move-object/from16 p1, v9

    const/4 v5, 0x0

    :goto_1a
    check-cast v5, Li0/C;

    if-nez v5, :cond_1d

    :goto_1b
    move-object v2, v4

    goto :goto_16

    .line 78
    :cond_1d
    invoke-virtual {v5}, Li0/C;->o()Z

    move-result v8

    if-eqz v8, :cond_1e

    goto :goto_1b

    .line 79
    :cond_1e
    invoke-static {v5}, Li0/r;->d(Li0/C;)Z

    move-result v8

    if-eqz v8, :cond_22

    .line 80
    invoke-virtual/range {p1 .. p1}, Li0/q;->c()Ljava/util/List;

    move-result-object v5

    .line 81
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v8

    const/4 v9, 0x0

    :goto_1c
    if-ge v9, v8, :cond_20

    .line 82
    invoke-interface {v5, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    .line 83
    move-object v13, v12

    check-cast v13, Li0/C;

    .line 84
    invoke-virtual {v13}, Li0/C;->i()Z

    move-result v13

    if-eqz v13, :cond_1f

    move-object v5, v12

    goto :goto_1d

    :cond_1f
    add-int/lit8 v9, v9, 0x1

    goto :goto_1c

    :cond_20
    const/4 v5, 0x0

    :goto_1d
    check-cast v5, Li0/C;

    if-nez v5, :cond_21

    goto :goto_1b

    .line 85
    :cond_21
    invoke-virtual {v5}, Li0/C;->f()J

    move-result-wide v8

    iput-wide v8, v11, Lbb/C;->q:J

    goto :goto_1e

    .line 86
    :cond_22
    invoke-virtual {v7, v5, v0}, Lv/y;->a(Li0/C;F)J

    move-result-wide v8

    and-long v8, v8, v18

    cmp-long v8, v8, v16

    if-eqz v8, :cond_24

    .line 87
    invoke-virtual {v5}, Li0/C;->a()V

    .line 88
    invoke-static {v5}, Li0/r;->g(Li0/C;)J

    move-result-wide v8

    iput-wide v8, v10, Lbb/C;->q:J

    .line 89
    invoke-virtual {v5}, Li0/C;->o()Z

    move-result v8

    if-eqz v8, :cond_23

    move-object v2, v4

    move-object v7, v5

    goto/16 :goto_e

    .line 90
    :cond_23
    invoke-virtual {v7}, Lv/y;->e()V

    :goto_1e
    const/4 v8, 0x0

    goto/16 :goto_17

    .line 91
    :cond_24
    sget-object v8, Li0/s;->s:Li0/s;

    iput-object v4, v3, Lv/c$a;->B:Ljava/lang/Object;

    iput-object v1, v3, Lv/c$a;->s:Ljava/lang/Object;

    iput-object v2, v3, Lv/c$a;->t:Ljava/lang/Object;

    iput-object v10, v3, Lv/c$a;->u:Ljava/lang/Object;

    iput-object v11, v3, Lv/c$a;->v:Ljava/lang/Object;

    iput-object v7, v3, Lv/c$a;->w:Ljava/lang/Object;

    iput-object v5, v3, Lv/c$a;->x:Ljava/lang/Object;

    iput v0, v3, Lv/c$a;->z:F

    const/4 v9, 0x7

    iput v9, v3, Lv/c$a;->A:I

    invoke-interface {v2, v8, v3}, Li0/b;->q0(Li0/s;LQa/e;)Ljava/lang/Object;

    move-result-object v8

    if-ne v8, v6, :cond_25

    goto/16 :goto_24

    :cond_25
    move-object v15, v1

    move-object v1, v5

    .line 92
    :goto_1f
    invoke-virtual {v1}, Li0/C;->o()Z

    move-result v1

    if-eqz v1, :cond_26

    move-object v2, v4

    move-object v1, v15

    goto/16 :goto_16

    :cond_26
    move-object v1, v15

    goto :goto_1e

    :cond_27
    add-int/lit8 v8, v8, 0x1

    goto/16 :goto_14

    :cond_28
    move-object v7, v0

    goto/16 :goto_e

    :cond_29
    add-int/lit8 v5, v5, 0x1

    goto/16 :goto_f

    :cond_2a
    if-eqz v7, :cond_3d

    .line 93
    iget-object v0, v3, Lv/c$a;->F:Lab/o;

    iget-object v4, v3, Lv/c$a;->D:Lbb/C;

    iget-wide v4, v4, Lbb/C;->q:J

    invoke-static {v4, v5}, LZ/e;->d(J)LZ/e;

    move-result-object v4

    invoke-interface {v0, v1, v7, v4}, Lab/o;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    iget-object v0, v3, Lv/c$a;->G:Lkotlin/jvm/functions/Function2;

    iget-object v1, v3, Lv/c$a;->D:Lbb/C;

    iget-wide v4, v1, Lbb/C;->q:J

    invoke-static {v4, v5}, LZ/e;->d(J)LZ/e;

    move-result-object v1

    invoke-interface {v0, v7, v1}, Lkotlin/jvm/functions/Function2;->w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    invoke-virtual {v7}, Li0/C;->f()J

    move-result-wide v0

    .line 96
    iget-object v4, v3, Lv/c$a;->G:Lkotlin/jvm/functions/Function2;

    .line 97
    sget-boolean v5, Lu/h;->b:Z

    if-eqz v5, :cond_2b

    const/4 v5, 0x0

    goto :goto_20

    :cond_2b
    iget-object v5, v3, Lv/c$a;->E:Lv/s;

    .line 98
    :goto_20
    invoke-interface {v2}, Li0/b;->u0()Li0/q;

    move-result-object v7

    invoke-static {v7, v0, v1}, Lv/c;->a(Li0/q;J)Z

    move-result v7

    if-eqz v7, :cond_2c

    :goto_21
    const/4 v13, 0x0

    goto/16 :goto_2e

    .line 99
    :cond_2c
    :goto_22
    new-instance v7, Lbb/C;

    invoke-direct {v7}, Lbb/C;-><init>()V

    iput-wide v0, v7, Lbb/C;->q:J

    move-object v1, v2

    move-object v0, v7

    move-object v2, v5

    move-object v5, v1

    .line 100
    :cond_2d
    :goto_23
    iput-object v5, v3, Lv/c$a;->B:Ljava/lang/Object;

    iput-object v4, v3, Lv/c$a;->s:Ljava/lang/Object;

    iput-object v2, v3, Lv/c$a;->t:Ljava/lang/Object;

    iput-object v1, v3, Lv/c$a;->u:Ljava/lang/Object;

    iput-object v0, v3, Lv/c$a;->v:Ljava/lang/Object;

    const/4 v8, 0x0

    iput-object v8, v3, Lv/c$a;->w:Ljava/lang/Object;

    iput-object v8, v3, Lv/c$a;->x:Ljava/lang/Object;

    const/16 v7, 0x8

    iput v7, v3, Lv/c$a;->A:I

    const/4 v7, 0x1

    invoke-static {v1, v8, v3, v7, v8}, Li0/b;->b1(Li0/b;Li0/s;LQa/e;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    if-ne v9, v6, :cond_2e

    :goto_24
    return-object v6

    .line 101
    :cond_2e
    :goto_25
    check-cast v9, Li0/q;

    .line 102
    invoke-virtual {v9}, Li0/q;->c()Ljava/util/List;

    move-result-object v10

    .line 103
    invoke-interface {v10}, Ljava/util/Collection;->size()I

    move-result v11

    const/4 v12, 0x0

    :goto_26
    if-ge v12, v11, :cond_30

    .line 104
    invoke-interface {v10, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    .line 105
    move-object v14, v13

    check-cast v14, Li0/C;

    .line 106
    invoke-virtual {v14}, Li0/C;->f()J

    move-result-wide v14

    iget-wide v7, v0, Lbb/C;->q:J

    invoke-static {v14, v15, v7, v8}, Li0/B;->b(JJ)Z

    move-result v7

    if-eqz v7, :cond_2f

    goto :goto_27

    :cond_2f
    add-int/lit8 v12, v12, 0x1

    const/4 v7, 0x1

    const/4 v8, 0x0

    goto :goto_26

    :cond_30
    const/4 v13, 0x0

    :goto_27
    move-object v7, v13

    check-cast v7, Li0/C;

    if-nez v7, :cond_31

    const/4 v7, 0x0

    goto :goto_2d

    .line 107
    :cond_31
    invoke-static {v7}, Li0/r;->d(Li0/C;)Z

    move-result v8

    if-eqz v8, :cond_35

    .line 108
    invoke-virtual {v9}, Li0/q;->c()Ljava/util/List;

    move-result-object v8

    .line 109
    invoke-interface {v8}, Ljava/util/Collection;->size()I

    move-result v9

    const/4 v10, 0x0

    :goto_28
    if-ge v10, v9, :cond_33

    .line 110
    invoke-interface {v8, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    .line 111
    move-object v12, v11

    check-cast v12, Li0/C;

    .line 112
    invoke-virtual {v12}, Li0/C;->i()Z

    move-result v12

    if-eqz v12, :cond_32

    goto :goto_29

    :cond_32
    add-int/lit8 v10, v10, 0x1

    goto :goto_28

    :cond_33
    const/4 v11, 0x0

    :goto_29
    check-cast v11, Li0/C;

    if-nez v11, :cond_34

    goto :goto_2d

    .line 113
    :cond_34
    invoke-virtual {v11}, Li0/C;->f()J

    move-result-wide v7

    iput-wide v7, v0, Lbb/C;->q:J

    goto :goto_23

    .line 114
    :cond_35
    invoke-static {v7}, Li0/r;->h(Li0/C;)J

    move-result-wide v8

    if-nez v2, :cond_36

    .line 115
    invoke-static {v8, v9}, LZ/e;->k(J)F

    move-result v8

    goto :goto_2b

    .line 116
    :cond_36
    sget-object v10, Lv/s;->q:Lv/s;

    if-ne v2, v10, :cond_37

    const-wide v10, 0xffffffffL

    and-long/2addr v8, v10

    :goto_2a
    long-to-int v8, v8

    .line 117
    invoke-static {v8}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v8

    goto :goto_2b

    :cond_37
    const/16 v10, 0x20

    shr-long/2addr v8, v10

    goto :goto_2a

    :goto_2b
    const/4 v9, 0x0

    cmpg-float v8, v8, v9

    if-nez v8, :cond_38

    const/4 v8, 0x1

    goto :goto_2c

    :cond_38
    const/4 v8, 0x0

    :goto_2c
    if-nez v8, :cond_2d

    :goto_2d
    if-nez v7, :cond_39

    goto/16 :goto_21

    .line 118
    :cond_39
    invoke-virtual {v7}, Li0/C;->o()Z

    move-result v0

    if-eqz v0, :cond_3a

    goto/16 :goto_21

    .line 119
    :cond_3a
    invoke-static {v7}, Li0/r;->d(Li0/C;)Z

    move-result v0

    if-eqz v0, :cond_3c

    move-object v13, v7

    :goto_2e
    if-nez v13, :cond_3b

    .line 120
    iget-object v0, v3, Lv/c$a;->H:Lab/a;

    invoke-interface {v0}, Lab/a;->invoke()Ljava/lang/Object;

    goto :goto_2f

    .line 121
    :cond_3b
    iget-object v0, v3, Lv/c$a;->I:Lkotlin/jvm/functions/Function1;

    invoke-interface {v0, v13}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2f

    .line 122
    :cond_3c
    invoke-static {v7}, Li0/r;->g(Li0/C;)J

    move-result-wide v0

    invoke-static {v0, v1}, LZ/e;->d(J)LZ/e;

    move-result-object v0

    invoke-interface {v4, v7, v0}, Lkotlin/jvm/functions/Function2;->w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    invoke-virtual {v7}, Li0/C;->a()V

    .line 124
    invoke-virtual {v7}, Li0/C;->f()J

    move-result-wide v0

    move-object/from16 v22, v5

    move-object v5, v2

    move-object/from16 v2, v22

    goto/16 :goto_22

    .line 125
    :cond_3d
    :goto_2f
    sget-object v0, LMa/D;->a:LMa/D;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Li0/b;

    .line 2
    .line 3
    check-cast p2, LQa/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lv/c$a;->x(Li0/b;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final x(Li0/b;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lv/c$a;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lv/c$a;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lv/c$a;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
