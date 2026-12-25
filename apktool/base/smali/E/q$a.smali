.class final LE/q$a;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lab/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/q;->a(Lab/o;Landroidx/compose/ui/e;LE/r;ZLa0/x0;FJJJLkotlin/jvm/functions/Function2;LG/m;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic A:Lxc/N;

.field final synthetic B:Lab/o;

.field final synthetic r:LE/r;

.field final synthetic s:Z

.field final synthetic t:I

.field final synthetic u:J

.field final synthetic v:La0/x0;

.field final synthetic w:J

.field final synthetic x:J

.field final synthetic y:F

.field final synthetic z:Lkotlin/jvm/functions/Function2;


# direct methods
.method constructor <init>(LE/r;ZIJLa0/x0;JJFLkotlin/jvm/functions/Function2;Lxc/N;Lab/o;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/q$a;->r:LE/r;

    .line 2
    .line 3
    iput-boolean p2, p0, LE/q$a;->s:Z

    .line 4
    .line 5
    iput p3, p0, LE/q$a;->t:I

    .line 6
    .line 7
    iput-wide p4, p0, LE/q$a;->u:J

    .line 8
    .line 9
    iput-object p6, p0, LE/q$a;->v:La0/x0;

    .line 10
    .line 11
    iput-wide p7, p0, LE/q$a;->w:J

    .line 12
    .line 13
    iput-wide p9, p0, LE/q$a;->x:J

    .line 14
    .line 15
    iput p11, p0, LE/q$a;->y:F

    .line 16
    .line 17
    iput-object p12, p0, LE/q$a;->z:Lkotlin/jvm/functions/Function2;

    .line 18
    .line 19
    iput-object p13, p0, LE/q$a;->A:Lxc/N;

    .line 20
    .line 21
    iput-object p14, p0, LE/q$a;->B:Lab/o;

    .line 22
    .line 23
    const/4 p1, 0x3

    .line 24
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 25
    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final a(Ly/o;LG/m;I)V
    .locals 34

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v6, p2

    const/4 v8, 0x0

    .line 1
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    .line 2
    const-string v3, "$this$BoxWithConstraints"

    invoke-static {v1, v3}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v3, p3, 0xe

    if-nez v3, :cond_1

    invoke-interface {v6, v1}, LG/m;->W(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    const/4 v3, 0x2

    :goto_0
    or-int v3, p3, v3

    goto :goto_1

    :cond_1
    move/from16 v3, p3

    :goto_1
    and-int/lit8 v3, v3, 0x5b

    xor-int/lit8 v3, v3, 0x12

    if-nez v3, :cond_3

    .line 3
    invoke-interface {v6}, LG/m;->k()Z

    move-result v3

    if-nez v3, :cond_2

    goto :goto_2

    .line 4
    :cond_2
    invoke-interface {v6}, LG/m;->M()V

    return-void

    .line 5
    :cond_3
    :goto_2
    invoke-interface {v1}, Ly/o;->a()J

    move-result-wide v9

    .line 6
    invoke-static {v9, v10}, LK0/b;->h(J)Z

    move-result v1

    if-eqz v1, :cond_d

    .line 7
    invoke-static {v9, v10}, LK0/b;->l(J)I

    move-result v1

    int-to-float v1, v1

    neg-float v1, v1

    .line 8
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    sget-object v4, LE/s;->q:LE/s;

    invoke-static {v3, v4}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v3

    const/4 v4, 0x0

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    sget-object v7, LE/s;->r:LE/s;

    invoke-static {v5, v7}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v5

    filled-new-array {v3, v5}, [Lkotlin/Pair;

    move-result-object v3

    invoke-static {v3}, LNa/O;->l([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v13

    .line 9
    invoke-static {}, Landroidx/compose/ui/platform/q0;->h()LG/W0;

    move-result-object v3

    .line 10
    invoke-interface {v6, v3}, LG/m;->R(LG/D;)Ljava/lang/Object;

    move-result-object v3

    .line 11
    sget-object v5, LK0/t;->r:LK0/t;

    if-ne v3, v5, :cond_4

    const/16 v16, 0x1

    goto :goto_3

    :cond_4
    move/from16 v16, v8

    .line 12
    :goto_3
    iget-object v3, v0, LE/q$a;->r:LE/r;

    invoke-virtual {v3}, LE/r;->e()LE/Y;

    move-result-object v12

    .line 13
    sget-object v14, Lv/s;->r:Lv/s;

    .line 14
    invoke-static {}, LE/q;->f()F

    move-result v20

    .line 15
    sget-object v11, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 16
    iget-boolean v15, v0, LE/q$a;->s:Z

    .line 17
    sget-object v18, LE/q$a$a;->r:LE/q$a$a;

    const/16 v21, 0x20

    const/16 v22, 0x0

    const/16 v17, 0x0

    const/16 v19, 0x0

    .line 18
    invoke-static/range {v11 .. v22}, LE/X;->g(Landroidx/compose/ui/e;LE/Y;Ljava/util/Map;Lv/s;ZZLw/k;Lkotlin/jvm/functions/Function2;LE/H;FILjava/lang/Object;)Landroidx/compose/ui/e;

    move-result-object v3

    .line 19
    iget-object v12, v0, LE/q$a;->r:LE/r;

    iget v13, v0, LE/q$a;->t:I

    iget-wide v14, v0, LE/q$a;->u:J

    iget-object v5, v0, LE/q$a;->v:La0/x0;

    move/from16 p1, v4

    move-object/from16 v16, v5

    iget-wide v4, v0, LE/q$a;->w:J

    move-wide/from16 v18, v9

    iget-wide v8, v0, LE/q$a;->x:J

    move-wide v9, v8

    iget v8, v0, LE/q$a;->y:F

    iget-object v7, v0, LE/q$a;->z:Lkotlin/jvm/functions/Function2;

    move-object/from16 v20, v3

    iget-boolean v3, v0, LE/q$a;->s:Z

    move/from16 v21, v8

    iget-object v8, v0, LE/q$a;->A:Lxc/N;

    move-wide/from16 v22, v9

    iget-object v9, v0, LE/q$a;->B:Lab/o;

    const v10, -0x76a43a57

    invoke-interface {v6, v10}, LG/m;->B(I)V

    .line 20
    sget-object v24, LT/d;->a:LT/d$a;

    invoke-virtual/range {v24 .. v24}, LT/d$a;->n()LT/d;

    move-result-object v10

    const/4 v0, 0x0

    .line 21
    invoke-static {v10, v0, v6, v0}, Ly/f;->k(LT/d;ZLG/m;I)Lm0/s;

    move-result-object v10

    const v0, 0x520574f7

    .line 22
    invoke-interface {v6, v0}, LG/m;->B(I)V

    .line 23
    invoke-static {}, Landroidx/compose/ui/platform/q0;->d()LG/W0;

    move-result-object v0

    .line 24
    invoke-interface {v6, v0}, LG/m;->R(LG/D;)Ljava/lang/Object;

    move-result-object v0

    .line 25
    check-cast v0, LK0/d;

    move-wide/from16 v25, v4

    .line 26
    invoke-static {}, Landroidx/compose/ui/platform/q0;->h()LG/W0;

    move-result-object v4

    .line 27
    invoke-interface {v6, v4}, LG/m;->R(LG/D;)Ljava/lang/Object;

    move-result-object v4

    .line 28
    check-cast v4, LK0/t;

    .line 29
    sget-object v5, Lo0/g;->k:Lo0/g$a;

    move-object/from16 v27, v5

    invoke-virtual/range {v27 .. v27}, Lo0/g$a;->a()Lab/a;

    move-result-object v5

    move-wide/from16 v28, v14

    .line 30
    invoke-static/range {v20 .. v20}, Lm0/n;->a(Landroidx/compose/ui/e;)Lab/o;

    move-result-object v14

    .line 31
    invoke-interface {v6}, LG/m;->l()LG/d;

    move-result-object v15

    if-nez v15, :cond_5

    invoke-static {}, LG/h;->d()V

    .line 32
    :cond_5
    invoke-interface {v6}, LG/m;->J()V

    .line 33
    invoke-interface {v6}, LG/m;->g()Z

    move-result v15

    if-eqz v15, :cond_6

    .line 34
    invoke-interface {v6, v5}, LG/m;->b(Lab/a;)V

    goto :goto_4

    .line 35
    :cond_6
    invoke-interface {v6}, LG/m;->t()V

    .line 36
    :goto_4
    invoke-interface {v6}, LG/m;->K()V

    .line 37
    invoke-static {v6}, LG/g2;->a(LG/m;)LG/m;

    move-result-object v5

    .line 38
    invoke-virtual/range {v27 .. v27}, Lo0/g$a;->e()Lkotlin/jvm/functions/Function2;

    move-result-object v15

    invoke-static {v5, v10, v15}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 39
    invoke-virtual/range {v27 .. v27}, Lo0/g$a;->c()Lkotlin/jvm/functions/Function2;

    move-result-object v10

    invoke-static {v5, v0, v10}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 40
    invoke-virtual/range {v27 .. v27}, Lo0/g$a;->d()Lkotlin/jvm/functions/Function2;

    move-result-object v0

    invoke-static {v5, v4, v0}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 41
    invoke-interface {v6}, LG/m;->d()V

    .line 42
    invoke-static {v6}, LG/y1;->b(LG/m;)LG/m;

    move-result-object v0

    invoke-static {v0}, LG/y1;->a(LG/m;)LG/y1;

    move-result-object v0

    invoke-interface {v14, v0, v6, v2}, Lab/o;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const v0, 0x7ab4aae9

    .line 43
    invoke-interface {v6, v0}, LG/m;->B(I)V

    const v4, -0x4ab8dd79

    .line 44
    invoke-interface {v6, v4}, LG/m;->B(I)V

    .line 45
    sget-object v5, Ly/k;->a:Ly/k;

    const v5, 0x18aa7322

    invoke-interface {v6, v5}, LG/m;->B(I)V

    const v5, -0x76a43a57

    .line 46
    invoke-interface {v6, v5}, LG/m;->B(I)V

    .line 47
    invoke-virtual/range {v24 .. v24}, LT/d$a;->n()LT/d;

    move-result-object v5

    const/4 v10, 0x0

    .line 48
    invoke-static {v5, v10, v6, v10}, Ly/f;->k(LT/d;ZLG/m;I)Lm0/s;

    move-result-object v5

    const v10, 0x520574f7

    .line 49
    invoke-interface {v6, v10}, LG/m;->B(I)V

    .line 50
    invoke-static {}, Landroidx/compose/ui/platform/q0;->d()LG/W0;

    move-result-object v10

    .line 51
    invoke-interface {v6, v10}, LG/m;->R(LG/D;)Ljava/lang/Object;

    move-result-object v10

    .line 52
    check-cast v10, LK0/d;

    .line 53
    invoke-static {}, Landroidx/compose/ui/platform/q0;->h()LG/W0;

    move-result-object v14

    .line 54
    invoke-interface {v6, v14}, LG/m;->R(LG/D;)Ljava/lang/Object;

    move-result-object v14

    .line 55
    check-cast v14, LK0/t;

    .line 56
    invoke-virtual/range {v27 .. v27}, Lo0/g$a;->a()Lab/a;

    move-result-object v15

    .line 57
    invoke-static {v11}, Lm0/n;->a(Landroidx/compose/ui/e;)Lab/o;

    move-result-object v4

    .line 58
    invoke-interface {v6}, LG/m;->l()LG/d;

    move-result-object v24

    if-nez v24, :cond_7

    invoke-static {}, LG/h;->d()V

    .line 59
    :cond_7
    invoke-interface {v6}, LG/m;->J()V

    .line 60
    invoke-interface {v6}, LG/m;->g()Z

    move-result v24

    if-eqz v24, :cond_8

    .line 61
    invoke-interface {v6, v15}, LG/m;->b(Lab/a;)V

    goto :goto_5

    .line 62
    :cond_8
    invoke-interface {v6}, LG/m;->t()V

    .line 63
    :goto_5
    invoke-interface {v6}, LG/m;->K()V

    .line 64
    invoke-static {v6}, LG/g2;->a(LG/m;)LG/m;

    move-result-object v15

    .line 65
    invoke-virtual/range {v27 .. v27}, Lo0/g$a;->e()Lkotlin/jvm/functions/Function2;

    move-result-object v0

    invoke-static {v15, v5, v0}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 66
    invoke-virtual/range {v27 .. v27}, Lo0/g$a;->c()Lkotlin/jvm/functions/Function2;

    move-result-object v0

    invoke-static {v15, v10, v0}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 67
    invoke-virtual/range {v27 .. v27}, Lo0/g$a;->d()Lkotlin/jvm/functions/Function2;

    move-result-object v0

    invoke-static {v15, v14, v0}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 68
    invoke-interface {v6}, LG/m;->d()V

    .line 69
    invoke-static {v6}, LG/y1;->b(LG/m;)LG/m;

    move-result-object v0

    invoke-static {v0}, LG/y1;->a(LG/m;)LG/y1;

    move-result-object v0

    invoke-interface {v4, v0, v6, v2}, Lab/o;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const v0, 0x7ab4aae9

    .line 70
    invoke-interface {v6, v0}, LG/m;->B(I)V

    const v0, -0x4ab8dd79

    .line 71
    invoke-interface {v6, v0}, LG/m;->B(I)V

    const v0, 0x1761a659

    .line 72
    invoke-interface {v6, v0}, LG/m;->B(I)V

    shr-int/lit8 v0, v13, 0x1b

    and-int/lit8 v0, v0, 0xe

    .line 73
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {v7, v6, v0}, Lkotlin/jvm/functions/Function2;->w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v6}, LG/m;->V()V

    .line 74
    invoke-interface {v6}, LG/m;->V()V

    .line 75
    invoke-interface {v6}, LG/m;->V()V

    .line 76
    invoke-interface {v6}, LG/m;->w()V

    .line 77
    invoke-interface {v6}, LG/m;->V()V

    .line 78
    invoke-interface {v6}, LG/m;->V()V

    .line 79
    invoke-virtual {v12}, LE/r;->f()Z

    move-result v0

    .line 80
    new-instance v2, LE/q$a$b;

    invoke-direct {v2, v3, v12, v8}, LE/q$a$b;-><init>(ZLE/r;Lxc/N;)V

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-static/range {p1 .. p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    const v5, -0x383ecf

    .line 81
    invoke-interface {v6, v5}, LG/m;->B(I)V

    .line 82
    invoke-interface {v6, v3}, LG/m;->W(Ljava/lang/Object;)Z

    move-result v3

    .line 83
    invoke-interface {v6, v4}, LG/m;->W(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    .line 84
    invoke-interface {v6, v12}, LG/m;->W(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    .line 85
    invoke-interface {v6}, LG/m;->C()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_9

    .line 86
    sget-object v3, LG/m;->a:LG/m$a;

    invoke-virtual {v3}, LG/m$a;->a()Ljava/lang/Object;

    move-result-object v3

    if-ne v4, v3, :cond_a

    .line 87
    :cond_9
    new-instance v4, LE/q$a$c;

    move/from16 v3, p1

    invoke-direct {v4, v1, v3, v12}, LE/q$a$c;-><init>(FFLE/r;)V

    .line 88
    invoke-interface {v6, v4}, LG/m;->u(Ljava/lang/Object;)V

    .line 89
    :cond_a
    invoke-interface {v6}, LG/m;->V()V

    move-object v3, v4

    check-cast v3, Lab/a;

    shr-int/lit8 v1, v13, 0xf

    and-int/lit16 v7, v1, 0x1c00

    move v1, v0

    move-wide/from16 v4, v28

    const/4 v0, 0x1

    .line 90
    invoke-static/range {v1 .. v7}, LE/q;->c(ZLab/a;Lab/a;JLG/m;I)V

    .line 91
    sget-object v1, LE/T;->a:LE/T$a;

    invoke-virtual {v1}, LE/T$a;->d()I

    move-result v1

    const/4 v10, 0x0

    invoke-static {v1, v6, v10}, LE/U;->a(ILG/m;I)Ljava/lang/String;

    move-result-object v1

    .line 92
    invoke-static {}, Landroidx/compose/ui/platform/q0;->d()LG/W0;

    move-result-object v2

    .line 93
    invoke-interface {v6, v2}, LG/m;->R(LG/D;)Ljava/lang/Object;

    move-result-object v2

    .line 94
    check-cast v2, LK0/d;

    .line 95
    invoke-static/range {v18 .. v19}, LK0/b;->n(J)I

    move-result v3

    invoke-interface {v2, v3}, LK0/d;->L0(I)F

    move-result v3

    .line 96
    invoke-static/range {v18 .. v19}, LK0/b;->m(J)I

    move-result v4

    invoke-interface {v2, v4}, LK0/d;->L0(I)F

    move-result v4

    .line 97
    invoke-static/range {v18 .. v19}, LK0/b;->l(J)I

    move-result v5

    invoke-interface {v2, v5}, LK0/d;->L0(I)F

    move-result v5

    .line 98
    invoke-static/range {v18 .. v19}, LK0/b;->k(J)I

    move-result v7

    invoke-interface {v2, v7}, LK0/d;->L0(I)F

    move-result v2

    .line 99
    invoke-static {v11, v3, v4, v5, v2}, Landroidx/compose/foundation/layout/m;->f(Landroidx/compose/ui/e;FFFF)Landroidx/compose/ui/e;

    move-result-object v2

    const v3, -0x384212

    .line 100
    invoke-interface {v6, v3}, LG/m;->B(I)V

    .line 101
    invoke-interface {v6, v12}, LG/m;->W(Ljava/lang/Object;)Z

    move-result v3

    .line 102
    invoke-interface {v6}, LG/m;->C()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_b

    .line 103
    sget-object v3, LG/m;->a:LG/m$a;

    invoke-virtual {v3}, LG/m$a;->a()Ljava/lang/Object;

    move-result-object v3

    if-ne v4, v3, :cond_c

    .line 104
    :cond_b
    new-instance v4, LE/q$a$d;

    invoke-direct {v4, v12}, LE/q$a$d;-><init>(LE/r;)V

    .line 105
    invoke-interface {v6, v4}, LG/m;->u(Ljava/lang/Object;)V

    .line 106
    :cond_c
    invoke-interface {v6}, LG/m;->V()V

    check-cast v4, Lkotlin/jvm/functions/Function1;

    .line 107
    invoke-static {v2, v4}, Landroidx/compose/foundation/layout/e;->b(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/e;

    move-result-object v27

    .line 108
    invoke-static {}, LE/q;->g()F

    move-result v30

    const/16 v32, 0xb

    const/16 v33, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v31, 0x0

    invoke-static/range {v27 .. v33}, Landroidx/compose/foundation/layout/h;->j(Landroidx/compose/ui/e;FFFFILjava/lang/Object;)Landroidx/compose/ui/e;

    move-result-object v2

    .line 109
    new-instance v3, LE/q$a$e;

    invoke-direct {v3, v1, v12, v8}, LE/q$a$e;-><init>(Ljava/lang/String;LE/r;Lxc/N;)V

    const/4 v1, 0x0

    const/4 v10, 0x0

    invoke-static {v2, v10, v3, v0, v1}, Lv0/r;->c(Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/e;

    move-result-object v1

    .line 110
    new-instance v2, LE/q$a$f;

    invoke-direct {v2, v9, v13}, LE/q$a$f;-><init>(Lab/o;I)V

    const v3, -0x30dea6aa

    invoke-static {v6, v3, v0, v2}, LO/g;->b(LG/m;IZLjava/lang/Object;)LO/b;

    move-result-object v9

    shr-int/lit8 v0, v13, 0x9

    and-int/lit8 v0, v0, 0x70

    const/high16 v2, 0x180000

    or-int/2addr v0, v2

    shr-int/lit8 v2, v13, 0xc

    and-int/lit16 v3, v2, 0x380

    or-int/2addr v0, v3

    and-int/lit16 v2, v2, 0x1c00

    or-int/2addr v0, v2

    const/high16 v2, 0x70000

    and-int/2addr v2, v13

    or-int v11, v0, v2

    const/16 v12, 0x10

    const/4 v7, 0x0

    move-object v10, v6

    move-object/from16 v2, v16

    move/from16 v8, v21

    move-wide/from16 v5, v22

    move-wide/from16 v3, v25

    .line 111
    invoke-static/range {v1 .. v12}, LE/V;->c(Landroidx/compose/ui/e;La0/x0;JJLu/c;FLkotlin/jvm/functions/Function2;LG/m;II)V

    .line 112
    invoke-interface/range {p2 .. p2}, LG/m;->V()V

    .line 113
    invoke-interface/range {p2 .. p2}, LG/m;->V()V

    .line 114
    invoke-interface/range {p2 .. p2}, LG/m;->V()V

    .line 115
    invoke-interface/range {p2 .. p2}, LG/m;->w()V

    .line 116
    invoke-interface/range {p2 .. p2}, LG/m;->V()V

    .line 117
    invoke-interface/range {p2 .. p2}, LG/m;->V()V

    return-void

    .line 118
    :cond_d
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Drawer shouldn\'t have infinite width"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ly/o;

    .line 2
    .line 3
    check-cast p2, LG/m;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, LE/q$a;->a(Ly/o;LG/m;I)V

    .line 12
    .line 13
    .line 14
    sget-object p1, LMa/D;->a:LMa/D;

    .line 15
    .line 16
    return-object p1
.end method
