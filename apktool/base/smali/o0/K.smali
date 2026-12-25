.class public final Lo0/K;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc0/f;
.implements Lc0/c;


# instance fields
.field private final q:Lc0/a;

.field private r:Lo0/t;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Lc0/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo0/K;->q:Lc0/a;

    return-void
.end method

.method public synthetic constructor <init>(Lc0/a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    .line 2
    new-instance p1, Lc0/a;

    invoke-direct {p1}, Lc0/a;-><init>()V

    :cond_0
    invoke-direct {p0, p1}, Lo0/K;-><init>(Lc0/a;)V

    return-void
.end method


# virtual methods
.method public B()J
    .locals 2

    .line 1
    iget-object v0, p0, Lo0/K;->q:Lc0/a;

    .line 2
    .line 3
    invoke-interface {v0}, Lc0/f;->B()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public L0(I)F
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/K;->q:Lc0/a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LK0/d;->L0(I)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public M(F)J
    .locals 2

    .line 1
    iget-object v0, p0, Lo0/K;->q:Lc0/a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LK0/l;->M(F)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public M0(F)F
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/K;->q:Lc0/a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LK0/d;->M0(F)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public O(J)F
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/K;->q:Lc0/a;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LK0/l;->O(J)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public P0()F
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/K;->q:Lc0/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lc0/a;->P0()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public R0(JJJFLc0/g;La0/a0;I)V
    .locals 11

    .line 1
    iget-object v0, p0, Lo0/K;->q:Lc0/a;

    .line 2
    .line 3
    move-wide v1, p1

    .line 4
    move-wide v3, p3

    .line 5
    move-wide/from16 v5, p5

    .line 6
    .line 7
    move/from16 v7, p7

    .line 8
    .line 9
    move-object/from16 v8, p8

    .line 10
    .line 11
    move-object/from16 v9, p9

    .line 12
    .line 13
    move/from16 v10, p10

    .line 14
    .line 15
    invoke-virtual/range {v0 .. v10}, Lc0/a;->R0(JJJFLc0/g;La0/a0;I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public S0(F)F
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/K;->q:Lc0/a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LK0/d;->S0(F)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public T(F)J
    .locals 2

    .line 1
    iget-object v0, p0, Lo0/K;->q:Lc0/a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LK0/d;->T(F)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public T0()Lc0/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/K;->q:Lc0/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lc0/a;->T0()Lc0/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public U0(JJJJLc0/g;FLa0/a0;I)V
    .locals 13

    .line 1
    iget-object v0, p0, Lo0/K;->q:Lc0/a;

    .line 2
    .line 3
    move-wide v1, p1

    .line 4
    move-wide/from16 v3, p3

    .line 5
    .line 6
    move-wide/from16 v5, p5

    .line 7
    .line 8
    move-wide/from16 v7, p7

    .line 9
    .line 10
    move-object/from16 v9, p9

    .line 11
    .line 12
    move/from16 v10, p10

    .line 13
    .line 14
    move-object/from16 v11, p11

    .line 15
    .line 16
    move/from16 v12, p12

    .line 17
    .line 18
    invoke-virtual/range {v0 .. v12}, Lc0/a;->U0(JJJJLc0/g;FLa0/a0;I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public W(La0/P;JJJFLc0/g;La0/a0;I)V
    .locals 12

    .line 1
    iget-object v0, p0, Lo0/K;->q:Lc0/a;

    .line 2
    .line 3
    move-object v1, p1

    .line 4
    move-wide v2, p2

    .line 5
    move-wide/from16 v4, p4

    .line 6
    .line 7
    move-wide/from16 v6, p6

    .line 8
    .line 9
    move/from16 v8, p8

    .line 10
    .line 11
    move-object/from16 v9, p9

    .line 12
    .line 13
    move-object/from16 v10, p10

    .line 14
    .line 15
    move/from16 v11, p11

    .line 16
    .line 17
    invoke-virtual/range {v0 .. v11}, Lc0/a;->W(La0/P;JJJFLc0/g;La0/a0;I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public W0(La0/o0;La0/P;FLc0/g;La0/a0;I)V
    .locals 7

    .line 1
    iget-object v0, p0, Lo0/K;->q:Lc0/a;

    .line 2
    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move v3, p3

    .line 6
    move-object v4, p4

    .line 7
    move-object v5, p5

    .line 8
    move v6, p6

    .line 9
    invoke-virtual/range {v0 .. v6}, Lc0/a;->W0(La0/o0;La0/P;FLc0/g;La0/a0;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public X0()J
    .locals 2

    .line 1
    iget-object v0, p0, Lo0/K;->q:Lc0/a;

    .line 2
    .line 3
    invoke-interface {v0}, Lc0/f;->X0()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public Z0(J)J
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/K;->q:Lc0/a;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LK0/d;->Z0(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method public final a(La0/S;JLo0/d0;Landroidx/compose/ui/e$c;Ld0/c;)V
    .locals 12

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-static {v0}, Lo0/f0;->a(I)I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    const/4 v1, 0x0

    .line 7
    move-object/from16 v2, p5

    .line 8
    .line 9
    move-object v3, v1

    .line 10
    :goto_0
    if-eqz v2, :cond_7

    .line 11
    .line 12
    instance-of v4, v2, Lo0/t;

    .line 13
    .line 14
    if-eqz v4, :cond_0

    .line 15
    .line 16
    move-object v10, v2

    .line 17
    check-cast v10, Lo0/t;

    .line 18
    .line 19
    move-object v5, p0

    .line 20
    move-object v6, p1

    .line 21
    move-wide v7, p2

    .line 22
    move-object/from16 v9, p4

    .line 23
    .line 24
    move-object/from16 v11, p6

    .line 25
    .line 26
    invoke-virtual/range {v5 .. v11}, Lo0/K;->b(La0/S;JLo0/d0;Lo0/t;Ld0/c;)V

    .line 27
    .line 28
    .line 29
    goto :goto_3

    .line 30
    :cond_0
    invoke-virtual {v2}, Landroidx/compose/ui/e$c;->o1()I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    and-int/2addr v4, v0

    .line 35
    if-eqz v4, :cond_6

    .line 36
    .line 37
    instance-of v4, v2, Lo0/m;

    .line 38
    .line 39
    if-eqz v4, :cond_6

    .line 40
    .line 41
    move-object v4, v2

    .line 42
    check-cast v4, Lo0/m;

    .line 43
    .line 44
    invoke-virtual {v4}, Lo0/m;->N1()Landroidx/compose/ui/e$c;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    const/4 v5, 0x0

    .line 49
    move v6, v5

    .line 50
    :goto_1
    const/4 v7, 0x1

    .line 51
    if-eqz v4, :cond_5

    .line 52
    .line 53
    invoke-virtual {v4}, Landroidx/compose/ui/e$c;->o1()I

    .line 54
    .line 55
    .line 56
    move-result v8

    .line 57
    and-int/2addr v8, v0

    .line 58
    if-eqz v8, :cond_4

    .line 59
    .line 60
    add-int/lit8 v6, v6, 0x1

    .line 61
    .line 62
    if-ne v6, v7, :cond_1

    .line 63
    .line 64
    move-object v2, v4

    .line 65
    goto :goto_2

    .line 66
    :cond_1
    if-nez v3, :cond_2

    .line 67
    .line 68
    new-instance v3, LI/c;

    .line 69
    .line 70
    const/16 v7, 0x10

    .line 71
    .line 72
    new-array v7, v7, [Landroidx/compose/ui/e$c;

    .line 73
    .line 74
    invoke-direct {v3, v7, v5}, LI/c;-><init>([Ljava/lang/Object;I)V

    .line 75
    .line 76
    .line 77
    :cond_2
    if-eqz v2, :cond_3

    .line 78
    .line 79
    invoke-virtual {v3, v2}, LI/c;->b(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-object v2, v1

    .line 83
    :cond_3
    invoke-virtual {v3, v4}, LI/c;->b(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    :cond_4
    :goto_2
    invoke-virtual {v4}, Landroidx/compose/ui/e$c;->k1()Landroidx/compose/ui/e$c;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    goto :goto_1

    .line 91
    :cond_5
    if-ne v6, v7, :cond_6

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_6
    :goto_3
    invoke-static {v3}, Lo0/k;->b(LI/c;)Landroidx/compose/ui/e$c;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    goto :goto_0

    .line 99
    :cond_7
    return-void
.end method

.method public final b(La0/S;JLo0/d0;Lo0/t;Ld0/c;)V
    .locals 13

    .line 1
    move-object/from16 v0, p5

    .line 2
    .line 3
    iget-object v1, p0, Lo0/K;->r:Lo0/t;

    .line 4
    .line 5
    iput-object v0, p0, Lo0/K;->r:Lo0/t;

    .line 6
    .line 7
    iget-object v2, p0, Lo0/K;->q:Lc0/a;

    .line 8
    .line 9
    invoke-virtual/range {p4 .. p4}, Lo0/d0;->getLayoutDirection()LK0/t;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-interface {v2}, Lc0/f;->T0()Lc0/d;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    invoke-interface {v4}, Lc0/d;->getDensity()LK0/d;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-interface {v2}, Lc0/f;->T0()Lc0/d;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    invoke-interface {v5}, Lc0/d;->getLayoutDirection()LK0/t;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    invoke-interface {v2}, Lc0/f;->T0()Lc0/d;

    .line 30
    .line 31
    .line 32
    move-result-object v6

    .line 33
    invoke-interface {v6}, Lc0/d;->F()La0/S;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    invoke-interface {v2}, Lc0/f;->T0()Lc0/d;

    .line 38
    .line 39
    .line 40
    move-result-object v7

    .line 41
    invoke-interface {v7}, Lc0/d;->B()J

    .line 42
    .line 43
    .line 44
    move-result-wide v7

    .line 45
    invoke-interface {v2}, Lc0/f;->T0()Lc0/d;

    .line 46
    .line 47
    .line 48
    move-result-object v9

    .line 49
    invoke-interface {v9}, Lc0/d;->H()Ld0/c;

    .line 50
    .line 51
    .line 52
    move-result-object v9

    .line 53
    invoke-interface {v2}, Lc0/f;->T0()Lc0/d;

    .line 54
    .line 55
    .line 56
    move-result-object v10

    .line 57
    move-object/from16 v11, p4

    .line 58
    .line 59
    invoke-interface {v10, v11}, Lc0/d;->b(LK0/d;)V

    .line 60
    .line 61
    .line 62
    invoke-interface {v10, v3}, Lc0/d;->C(LK0/t;)V

    .line 63
    .line 64
    .line 65
    invoke-interface {v10, p1}, Lc0/d;->I(La0/S;)V

    .line 66
    .line 67
    .line 68
    move-wide v11, p2

    .line 69
    invoke-interface {v10, v11, v12}, Lc0/d;->G(J)V

    .line 70
    .line 71
    .line 72
    move-object/from16 v3, p6

    .line 73
    .line 74
    invoke-interface {v10, v3}, Lc0/d;->E(Ld0/c;)V

    .line 75
    .line 76
    .line 77
    invoke-interface {p1}, La0/S;->l()V

    .line 78
    .line 79
    .line 80
    :try_start_0
    invoke-interface {v0, p0}, Lo0/t;->o(Lc0/c;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 81
    .line 82
    .line 83
    invoke-interface {p1}, La0/S;->g()V

    .line 84
    .line 85
    .line 86
    invoke-interface {v2}, Lc0/f;->T0()Lc0/d;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-interface {p1, v4}, Lc0/d;->b(LK0/d;)V

    .line 91
    .line 92
    .line 93
    invoke-interface {p1, v5}, Lc0/d;->C(LK0/t;)V

    .line 94
    .line 95
    .line 96
    invoke-interface {p1, v6}, Lc0/d;->I(La0/S;)V

    .line 97
    .line 98
    .line 99
    invoke-interface {p1, v7, v8}, Lc0/d;->G(J)V

    .line 100
    .line 101
    .line 102
    invoke-interface {p1, v9}, Lc0/d;->E(Ld0/c;)V

    .line 103
    .line 104
    .line 105
    iput-object v1, p0, Lo0/K;->r:Lo0/t;

    .line 106
    .line 107
    return-void

    .line 108
    :catchall_0
    move-exception v0

    .line 109
    invoke-interface {p1}, La0/S;->g()V

    .line 110
    .line 111
    .line 112
    invoke-interface {v2}, Lc0/f;->T0()Lc0/d;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-interface {p1, v4}, Lc0/d;->b(LK0/d;)V

    .line 117
    .line 118
    .line 119
    invoke-interface {p1, v5}, Lc0/d;->C(LK0/t;)V

    .line 120
    .line 121
    .line 122
    invoke-interface {p1, v6}, Lc0/d;->I(La0/S;)V

    .line 123
    .line 124
    .line 125
    invoke-interface {p1, v7, v8}, Lc0/d;->G(J)V

    .line 126
    .line 127
    .line 128
    invoke-interface {p1, v9}, Lc0/d;->E(Ld0/c;)V

    .line 129
    .line 130
    .line 131
    throw v0
.end method

.method public f1(JFJFLc0/g;La0/a0;I)V
    .locals 10

    .line 1
    iget-object v0, p0, Lo0/K;->q:Lc0/a;

    .line 2
    .line 3
    move-wide v1, p1

    .line 4
    move v3, p3

    .line 5
    move-wide v4, p4

    .line 6
    move/from16 v6, p6

    .line 7
    .line 8
    move-object/from16 v7, p7

    .line 9
    .line 10
    move-object/from16 v8, p8

    .line 11
    .line 12
    move/from16 v9, p9

    .line 13
    .line 14
    invoke-virtual/range {v0 .. v9}, Lc0/a;->f1(JFJFLc0/g;La0/a0;I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public g1()V
    .locals 10

    .line 1
    invoke-interface {p0}, Lc0/f;->T0()Lc0/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lc0/d;->F()La0/S;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lo0/K;->r:Lo0/t;

    .line 10
    .line 11
    if-eqz v1, :cond_a

    .line 12
    .line 13
    invoke-static {v1}, Lo0/L;->a(Lo0/j;)Landroidx/compose/ui/e$c;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const/4 v3, 0x4

    .line 18
    if-eqz v2, :cond_8

    .line 19
    .line 20
    invoke-static {v3}, Lo0/f0;->a(I)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    const/4 v3, 0x0

    .line 25
    move-object v4, v3

    .line 26
    :goto_0
    if-eqz v2, :cond_7

    .line 27
    .line 28
    instance-of v5, v2, Lo0/t;

    .line 29
    .line 30
    if-eqz v5, :cond_0

    .line 31
    .line 32
    check-cast v2, Lo0/t;

    .line 33
    .line 34
    invoke-virtual {p0}, Lo0/K;->T0()Lc0/d;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    invoke-interface {v5}, Lc0/d;->H()Ld0/c;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    invoke-virtual {p0, v2, v0, v5}, Lo0/K;->o(Lo0/t;La0/S;Ld0/c;)V

    .line 43
    .line 44
    .line 45
    goto :goto_3

    .line 46
    :cond_0
    invoke-virtual {v2}, Landroidx/compose/ui/e$c;->o1()I

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    and-int/2addr v5, v1

    .line 51
    if-eqz v5, :cond_6

    .line 52
    .line 53
    instance-of v5, v2, Lo0/m;

    .line 54
    .line 55
    if-eqz v5, :cond_6

    .line 56
    .line 57
    move-object v5, v2

    .line 58
    check-cast v5, Lo0/m;

    .line 59
    .line 60
    invoke-virtual {v5}, Lo0/m;->N1()Landroidx/compose/ui/e$c;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    const/4 v6, 0x0

    .line 65
    move v7, v6

    .line 66
    :goto_1
    const/4 v8, 0x1

    .line 67
    if-eqz v5, :cond_5

    .line 68
    .line 69
    invoke-virtual {v5}, Landroidx/compose/ui/e$c;->o1()I

    .line 70
    .line 71
    .line 72
    move-result v9

    .line 73
    and-int/2addr v9, v1

    .line 74
    if-eqz v9, :cond_4

    .line 75
    .line 76
    add-int/lit8 v7, v7, 0x1

    .line 77
    .line 78
    if-ne v7, v8, :cond_1

    .line 79
    .line 80
    move-object v2, v5

    .line 81
    goto :goto_2

    .line 82
    :cond_1
    if-nez v4, :cond_2

    .line 83
    .line 84
    new-instance v4, LI/c;

    .line 85
    .line 86
    const/16 v8, 0x10

    .line 87
    .line 88
    new-array v8, v8, [Landroidx/compose/ui/e$c;

    .line 89
    .line 90
    invoke-direct {v4, v8, v6}, LI/c;-><init>([Ljava/lang/Object;I)V

    .line 91
    .line 92
    .line 93
    :cond_2
    if-eqz v2, :cond_3

    .line 94
    .line 95
    invoke-virtual {v4, v2}, LI/c;->b(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-object v2, v3

    .line 99
    :cond_3
    invoke-virtual {v4, v5}, LI/c;->b(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    :cond_4
    :goto_2
    invoke-virtual {v5}, Landroidx/compose/ui/e$c;->k1()Landroidx/compose/ui/e$c;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    goto :goto_1

    .line 107
    :cond_5
    if-ne v7, v8, :cond_6

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_6
    :goto_3
    invoke-static {v4}, Lo0/k;->b(LI/c;)Landroidx/compose/ui/e$c;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    goto :goto_0

    .line 115
    :cond_7
    return-void

    .line 116
    :cond_8
    invoke-static {v3}, Lo0/f0;->a(I)I

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    invoke-static {v1, v2}, Lo0/k;->i(Lo0/j;I)Lo0/d0;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    invoke-virtual {v2}, Lo0/d0;->r2()Landroidx/compose/ui/e$c;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    invoke-interface {v1}, Lo0/j;->e0()Landroidx/compose/ui/e$c;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    if-ne v3, v1, :cond_9

    .line 133
    .line 134
    invoke-virtual {v2}, Lo0/d0;->s2()Lo0/d0;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    invoke-static {v2}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    :cond_9
    invoke-virtual {p0}, Lo0/K;->T0()Lc0/d;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-interface {v1}, Lc0/d;->H()Ld0/c;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-virtual {v2, v0, v1}, Lo0/d0;->Q2(La0/S;Ld0/c;)V

    .line 150
    .line 151
    .line 152
    return-void

    .line 153
    :cond_a
    const-string v0, "Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer."

    .line 154
    .line 155
    invoke-static {v0}, Ll0/a;->c(Ljava/lang/String;)Ljava/lang/Void;

    .line 156
    .line 157
    .line 158
    new-instance v0, LMa/g;

    .line 159
    .line 160
    invoke-direct {v0}, LMa/g;-><init>()V

    .line 161
    .line 162
    .line 163
    throw v0
.end method

.method public getDensity()F
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/K;->q:Lc0/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lc0/a;->getDensity()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getLayoutDirection()LK0/t;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/K;->q:Lc0/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lc0/a;->getLayoutDirection()LK0/t;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public i0(F)I
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/K;->q:Lc0/a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LK0/d;->i0(F)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public i1(La0/o0;JFLc0/g;La0/a0;I)V
    .locals 8

    .line 1
    iget-object v0, p0, Lo0/K;->q:Lc0/a;

    .line 2
    .line 3
    move-object v1, p1

    .line 4
    move-wide v2, p2

    .line 5
    move v4, p4

    .line 6
    move-object v5, p5

    .line 7
    move-object v6, p6

    .line 8
    move v7, p7

    .line 9
    invoke-virtual/range {v0 .. v7}, Lc0/a;->i1(La0/o0;JFLc0/g;La0/a0;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public m0(J)F
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/K;->q:Lc0/a;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LK0/d;->m0(J)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final o(Lo0/t;La0/S;Ld0/c;)V
    .locals 8

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-static {v0}, Lo0/f0;->a(I)I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    invoke-static {p1, v0}, Lo0/k;->i(Lo0/j;I)Lo0/d0;

    .line 7
    .line 8
    .line 9
    move-result-object v5

    .line 10
    invoke-virtual {v5}, Lo0/d0;->g()J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    invoke-static {v0, v1}, LK0/s;->c(J)J

    .line 15
    .line 16
    .line 17
    move-result-wide v3

    .line 18
    invoke-virtual {v5}, Lo0/d0;->p1()Lo0/I;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lo0/I;->i0()Lo0/K;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    move-object v6, p1

    .line 27
    move-object v2, p2

    .line 28
    move-object v7, p3

    .line 29
    invoke-virtual/range {v1 .. v7}, Lo0/K;->b(La0/S;JLo0/d0;Lo0/t;Ld0/c;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public w0(La0/P;JJFLc0/g;La0/a0;I)V
    .locals 10

    .line 1
    iget-object v0, p0, Lo0/K;->q:Lc0/a;

    .line 2
    .line 3
    move-object v1, p1

    .line 4
    move-wide v2, p2

    .line 5
    move-wide v4, p4

    .line 6
    move/from16 v6, p6

    .line 7
    .line 8
    move-object/from16 v7, p7

    .line 9
    .line 10
    move-object/from16 v8, p8

    .line 11
    .line 12
    move/from16 v9, p9

    .line 13
    .line 14
    invoke-virtual/range {v0 .. v9}, Lc0/a;->w0(La0/P;JJFLc0/g;La0/a0;I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
