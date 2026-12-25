.class public abstract Ly0/J0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:J

.field private static final b:J

.field private static final c:J

.field private static final d:J

.field private static final e:LI0/o;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/16 v0, 0xe

    .line 2
    .line 3
    invoke-static {v0}, LK0/w;->d(I)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    sput-wide v0, Ly0/J0;->a:J

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-static {v0}, LK0/w;->d(I)J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    sput-wide v0, Ly0/J0;->b:J

    .line 15
    .line 16
    sget-object v0, La0/Z;->b:La0/Z$a;

    .line 17
    .line 18
    invoke-virtual {v0}, La0/Z$a;->d()J

    .line 19
    .line 20
    .line 21
    move-result-wide v1

    .line 22
    sput-wide v1, Ly0/J0;->c:J

    .line 23
    .line 24
    invoke-virtual {v0}, La0/Z$a;->a()J

    .line 25
    .line 26
    .line 27
    move-result-wide v0

    .line 28
    sput-wide v0, Ly0/J0;->d:J

    .line 29
    .line 30
    sget-object v2, LI0/o;->a:LI0/o$a;

    .line 31
    .line 32
    invoke-virtual {v2, v0, v1}, LI0/o$a;->b(J)LI0/o;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    sput-object v0, Ly0/J0;->e:LI0/o;

    .line 37
    .line 38
    return-void
.end method

.method public static synthetic a()LI0/o;
    .locals 1

    .line 1
    invoke-static {}, Ly0/J0;->e()LI0/o;

    move-result-object v0

    return-object v0
.end method

.method public static final b(Ly0/H0;JLa0/P;FJLB0/r;LB0/p;LB0/q;LB0/h;Ljava/lang/String;JLI0/a;LI0/p;LE0/e;JLI0/j;La0/w0;Ly0/E;Lc0/g;)Ly0/H0;
    .locals 23

    move-wide/from16 v1, p1

    move-object/from16 v3, p3

    move-object/from16 v5, p7

    move-object/from16 v6, p8

    move-object/from16 v7, p9

    move-object/from16 v8, p10

    move-object/from16 v9, p11

    move-object/from16 v10, p14

    move-object/from16 v15, p19

    move-object/from16 v0, p20

    move-object/from16 v4, p22

    .line 1
    invoke-static/range {p5 .. p6}, LK0/v;->f(J)J

    move-result-wide v16

    const-wide/16 v18, 0x0

    cmp-long v16, v16, v18

    const/16 v17, 0x0

    const/16 v20, 0x1

    if-nez v16, :cond_0

    move/from16 v16, v20

    goto :goto_0

    :cond_0
    move/from16 v16, v17

    :goto_0
    const-wide/16 v21, 0x10

    if-nez v16, :cond_3

    .line 2
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->k()J

    move-result-wide v13

    move-wide/from16 v11, p5

    invoke-static {v11, v12, v13, v14}, LK0/v;->e(JJ)Z

    move-result v13

    if-eqz v13, :cond_1

    goto :goto_1

    :cond_1
    move-object/from16 v14, p15

    :cond_2
    move-wide/from16 v7, p17

    goto/16 :goto_6

    :cond_3
    move-wide/from16 v11, p5

    :goto_1
    if-nez v3, :cond_4

    cmp-long v13, v1, v21

    if-eqz v13, :cond_4

    .line 3
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->t()LI0/o;

    move-result-object v13

    invoke-interface {v13}, LI0/o;->b()J

    move-result-wide v13

    invoke-static {v1, v2, v13, v14}, La0/Z;->m(JJ)Z

    move-result v13

    if-eqz v13, :cond_1

    :cond_4
    if-eqz v6, :cond_5

    .line 4
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->l()LB0/p;

    move-result-object v13

    invoke-static {v6, v13}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_1

    :cond_5
    if-eqz v5, :cond_6

    .line 5
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->n()LB0/r;

    move-result-object v13

    invoke-static {v5, v13}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_1

    :cond_6
    if-eqz v8, :cond_7

    .line 6
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->i()LB0/h;

    move-result-object v13

    if-ne v8, v13, :cond_1

    .line 7
    :cond_7
    invoke-static/range {p12 .. p13}, LK0/v;->f(J)J

    move-result-wide v13

    cmp-long v13, v13, v18

    if-nez v13, :cond_8

    move/from16 v17, v20

    :cond_8
    if-nez v17, :cond_9

    .line 8
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->o()J

    move-result-wide v13

    move-wide/from16 v5, p12

    invoke-static {v5, v6, v13, v14}, LK0/v;->e(JJ)Z

    move-result v13

    if-eqz v13, :cond_1

    goto :goto_2

    :cond_9
    move-wide/from16 v5, p12

    :goto_2
    if-eqz v15, :cond_a

    .line 9
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->s()LI0/j;

    move-result-object v13

    invoke-static {v15, v13}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_1

    .line 10
    :cond_a
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->t()LI0/o;

    move-result-object v13

    invoke-interface {v13}, LI0/o;->i()La0/P;

    move-result-object v13

    invoke-static {v3, v13}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_1

    if-eqz v3, :cond_b

    .line 11
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->t()LI0/o;

    move-result-object v13

    invoke-interface {v13}, LI0/o;->a()F

    move-result v13

    cmpg-float v13, p4, v13

    if-nez v13, :cond_1

    :cond_b
    if-eqz v7, :cond_c

    .line 12
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->m()LB0/q;

    move-result-object v13

    invoke-static {v7, v13}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_1

    :cond_c
    if-eqz v9, :cond_d

    .line 13
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->j()Ljava/lang/String;

    move-result-object v13

    invoke-static {v9, v13}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_1

    :cond_d
    if-eqz v10, :cond_e

    .line 14
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->e()LI0/a;

    move-result-object v13

    invoke-static {v10, v13}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_1

    :cond_e
    if-eqz p15, :cond_f

    .line 15
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->u()LI0/p;

    move-result-object v13

    move-object/from16 v14, p15

    invoke-static {v14, v13}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_2

    goto :goto_3

    :cond_f
    move-object/from16 v14, p15

    :goto_3
    if-eqz p16, :cond_10

    .line 16
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->p()LE0/e;

    move-result-object v13

    move-object/from16 v5, p16

    invoke-static {v5, v13}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2

    goto :goto_4

    :cond_10
    move-object/from16 v5, p16

    :goto_4
    cmp-long v6, p17, v21

    if-eqz v6, :cond_11

    .line 17
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->d()J

    move-result-wide v5

    move-wide/from16 v7, p17

    invoke-static {v7, v8, v5, v6}, La0/Z;->m(JJ)Z

    move-result v5

    if-eqz v5, :cond_14

    goto :goto_5

    :cond_11
    move-wide/from16 v7, p17

    :goto_5
    if-eqz v0, :cond_12

    .line 18
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->r()La0/w0;

    move-result-object v5

    invoke-static {v0, v5}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_14

    :cond_12
    if-eqz v4, :cond_13

    .line 19
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->h()Lc0/g;

    move-result-object v5

    invoke-static {v4, v5}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_13

    goto :goto_6

    :cond_13
    return-object p0

    :cond_14
    :goto_6
    if-eqz v3, :cond_15

    .line 20
    sget-object v1, LI0/o;->a:LI0/o$a;

    move/from16 v2, p4

    invoke-virtual {v1, v3, v2}, LI0/o$a;->a(La0/P;F)LI0/o;

    move-result-object v1

    goto :goto_7

    .line 21
    :cond_15
    sget-object v3, LI0/o;->a:LI0/o$a;

    invoke-virtual {v3, v1, v2}, LI0/o$a;->b(J)LI0/o;

    move-result-object v1

    .line 22
    :goto_7
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->t()LI0/o;

    move-result-object v2

    invoke-interface {v2, v1}, LI0/o;->f(LI0/o;)LI0/o;

    move-result-object v1

    if-nez p10, :cond_16

    .line 23
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->i()LB0/h;

    move-result-object v2

    goto :goto_8

    :cond_16
    move-object/from16 v2, p10

    .line 24
    :goto_8
    invoke-static {v11, v12}, LK0/v;->f(J)J

    move-result-wide v5

    cmp-long v3, v5, v18

    if-nez v3, :cond_17

    .line 25
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->k()J

    move-result-wide v5

    move-wide v11, v5

    :cond_17
    if-nez p7, :cond_18

    .line 26
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->n()LB0/r;

    move-result-object v3

    goto :goto_9

    :cond_18
    move-object/from16 v3, p7

    :goto_9
    if-nez p8, :cond_19

    .line 27
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->l()LB0/p;

    move-result-object v5

    goto :goto_a

    :cond_19
    move-object/from16 v5, p8

    :goto_a
    if-nez p9, :cond_1a

    .line 28
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->m()LB0/q;

    move-result-object v6

    goto :goto_b

    :cond_1a
    move-object/from16 v6, p9

    :goto_b
    if-nez v9, :cond_1b

    .line 29
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->j()Ljava/lang/String;

    move-result-object v9

    .line 30
    :cond_1b
    invoke-static/range {p12 .. p13}, LK0/v;->f(J)J

    move-result-wide v16

    cmp-long v13, v16, v18

    if-nez v13, :cond_1c

    .line 31
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->o()J

    move-result-wide v16

    goto :goto_c

    :cond_1c
    move-wide/from16 v16, p12

    :goto_c
    if-nez v10, :cond_1d

    .line 32
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->e()LI0/a;

    move-result-object v10

    :cond_1d
    if-nez v14, :cond_1e

    .line 33
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->u()LI0/p;

    move-result-object v13

    goto :goto_d

    :cond_1e
    move-object v13, v14

    :goto_d
    if-nez p16, :cond_1f

    .line 34
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->p()LE0/e;

    move-result-object v14

    goto :goto_e

    :cond_1f
    move-object/from16 v14, p16

    :goto_e
    cmp-long v18, v7, v21

    if-eqz v18, :cond_20

    goto :goto_f

    .line 35
    :cond_20
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->d()J

    move-result-wide v7

    :goto_f
    if-nez v15, :cond_21

    .line 36
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->s()LI0/j;

    move-result-object v15

    :cond_21
    if-nez v0, :cond_22

    .line 37
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->r()La0/w0;

    move-result-object v0

    :cond_22
    move-object/from16 p17, v0

    move-object/from16 p1, v1

    move-object/from16 v0, p0

    move-object/from16 v1, p21

    .line 38
    invoke-static {v0, v1}, Ly0/J0;->c(Ly0/H0;Ly0/E;)Ly0/E;

    if-nez v4, :cond_23

    .line 39
    invoke-virtual {v0}, Ly0/H0;->h()Lc0/g;

    move-result-object v0

    goto :goto_10

    :cond_23
    move-object v0, v4

    .line 40
    :goto_10
    new-instance v1, Ly0/H0;

    const/4 v4, 0x0

    const/16 v18, 0x0

    move-object/from16 p19, v0

    move-object/from16 p0, v1

    move-object/from16 p7, v2

    move-object/from16 p4, v3

    move-object/from16 p20, v4

    move-object/from16 p5, v5

    move-object/from16 p6, v6

    move-wide/from16 p14, v7

    move-object/from16 p8, v9

    move-object/from16 p11, v10

    move-wide/from16 p2, v11

    move-object/from16 p12, v13

    move-object/from16 p13, v14

    move-object/from16 p16, v15

    move-wide/from16 p9, v16

    move-object/from16 p18, v18

    invoke-direct/range {p0 .. p20}, Ly0/H0;-><init>(LI0/o;JLB0/r;LB0/p;LB0/q;LB0/h;Ljava/lang/String;JLI0/a;LI0/p;LE0/e;JLI0/j;La0/w0;Ly0/E;Lc0/g;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object/from16 v0, p0

    return-object v0
.end method

.method private static final c(Ly0/H0;Ly0/E;)Ly0/E;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ly0/H0;->q()Ly0/E;

    .line 2
    .line 3
    .line 4
    return-object p1
.end method

.method public static final d(Ly0/H0;)Ly0/H0;
    .locals 23

    .line 1
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->t()LI0/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ly0/I0;

    .line 6
    .line 7
    invoke-direct {v1}, Ly0/I0;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, LI0/o;->d(Lab/a;)LI0/o;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->k()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    invoke-static {v0, v1}, LK0/v;->f(J)J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    const-wide/16 v4, 0x0

    .line 23
    .line 24
    cmp-long v0, v0, v4

    .line 25
    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    sget-wide v0, Ly0/J0;->a:J

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->k()J

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    :goto_0
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->n()LB0/r;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    if-nez v2, :cond_1

    .line 40
    .line 41
    sget-object v2, LB0/r;->r:LB0/r$a;

    .line 42
    .line 43
    invoke-virtual {v2}, LB0/r$a;->c()LB0/r;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    :cond_1
    move-object v6, v2

    .line 48
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->l()LB0/p;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    if-eqz v2, :cond_2

    .line 53
    .line 54
    invoke-virtual {v2}, LB0/p;->i()I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    sget-object v2, LB0/p;->b:LB0/p$a;

    .line 60
    .line 61
    invoke-virtual {v2}, LB0/p$a;->b()I

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    :goto_1
    invoke-static {v2}, LB0/p;->c(I)LB0/p;

    .line 66
    .line 67
    .line 68
    move-result-object v7

    .line 69
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->m()LB0/q;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    if-eqz v2, :cond_3

    .line 74
    .line 75
    invoke-virtual {v2}, LB0/q;->h()I

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    goto :goto_2

    .line 80
    :cond_3
    sget-object v2, LB0/q;->b:LB0/q$a;

    .line 81
    .line 82
    invoke-virtual {v2}, LB0/q$a;->a()I

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    :goto_2
    invoke-static {v2}, LB0/q;->b(I)LB0/q;

    .line 87
    .line 88
    .line 89
    move-result-object v8

    .line 90
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->i()LB0/h;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    if-nez v2, :cond_4

    .line 95
    .line 96
    sget-object v2, LB0/h;->b:LB0/h$a;

    .line 97
    .line 98
    invoke-virtual {v2}, LB0/h$a;->a()LB0/D;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    :cond_4
    move-object v9, v2

    .line 103
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->j()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    if-nez v2, :cond_5

    .line 108
    .line 109
    const-string v2, ""

    .line 110
    .line 111
    :cond_5
    move-object v10, v2

    .line 112
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->o()J

    .line 113
    .line 114
    .line 115
    move-result-wide v11

    .line 116
    invoke-static {v11, v12}, LK0/v;->f(J)J

    .line 117
    .line 118
    .line 119
    move-result-wide v11

    .line 120
    cmp-long v2, v11, v4

    .line 121
    .line 122
    if-nez v2, :cond_6

    .line 123
    .line 124
    sget-wide v4, Ly0/J0;->b:J

    .line 125
    .line 126
    :goto_3
    move-wide v11, v4

    .line 127
    goto :goto_4

    .line 128
    :cond_6
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->o()J

    .line 129
    .line 130
    .line 131
    move-result-wide v4

    .line 132
    goto :goto_3

    .line 133
    :goto_4
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->e()LI0/a;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    if-eqz v2, :cond_7

    .line 138
    .line 139
    invoke-virtual {v2}, LI0/a;->h()F

    .line 140
    .line 141
    .line 142
    move-result v2

    .line 143
    goto :goto_5

    .line 144
    :cond_7
    sget-object v2, LI0/a;->b:LI0/a$a;

    .line 145
    .line 146
    invoke-virtual {v2}, LI0/a$a;->a()F

    .line 147
    .line 148
    .line 149
    move-result v2

    .line 150
    :goto_5
    invoke-static {v2}, LI0/a;->b(F)LI0/a;

    .line 151
    .line 152
    .line 153
    move-result-object v13

    .line 154
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->u()LI0/p;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    if-nez v2, :cond_8

    .line 159
    .line 160
    sget-object v2, LI0/p;->c:LI0/p$a;

    .line 161
    .line 162
    invoke-virtual {v2}, LI0/p$a;->a()LI0/p;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    :cond_8
    move-object v14, v2

    .line 167
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->p()LE0/e;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    if-nez v2, :cond_9

    .line 172
    .line 173
    sget-object v2, LE0/e;->s:LE0/e$a;

    .line 174
    .line 175
    invoke-virtual {v2}, LE0/e$a;->a()LE0/e;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    :cond_9
    move-object v15, v2

    .line 180
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->d()J

    .line 181
    .line 182
    .line 183
    move-result-wide v4

    .line 184
    const-wide/16 v16, 0x10

    .line 185
    .line 186
    cmp-long v2, v4, v16

    .line 187
    .line 188
    if-eqz v2, :cond_a

    .line 189
    .line 190
    :goto_6
    move-wide/from16 v16, v4

    .line 191
    .line 192
    goto :goto_7

    .line 193
    :cond_a
    sget-wide v4, Ly0/J0;->c:J

    .line 194
    .line 195
    goto :goto_6

    .line 196
    :goto_7
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->s()LI0/j;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    if-nez v2, :cond_b

    .line 201
    .line 202
    sget-object v2, LI0/j;->b:LI0/j$a;

    .line 203
    .line 204
    invoke-virtual {v2}, LI0/j$a;->b()LI0/j;

    .line 205
    .line 206
    .line 207
    move-result-object v2

    .line 208
    :cond_b
    move-object/from16 v18, v2

    .line 209
    .line 210
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->r()La0/w0;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    if-nez v2, :cond_c

    .line 215
    .line 216
    sget-object v2, La0/w0;->d:La0/w0$a;

    .line 217
    .line 218
    invoke-virtual {v2}, La0/w0$a;->a()La0/w0;

    .line 219
    .line 220
    .line 221
    move-result-object v2

    .line 222
    :cond_c
    move-object/from16 v19, v2

    .line 223
    .line 224
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->q()Ly0/E;

    .line 225
    .line 226
    .line 227
    invoke-virtual/range {p0 .. p0}, Ly0/H0;->h()Lc0/g;

    .line 228
    .line 229
    .line 230
    move-result-object v2

    .line 231
    if-nez v2, :cond_d

    .line 232
    .line 233
    sget-object v2, Lc0/j;->a:Lc0/j;

    .line 234
    .line 235
    :cond_d
    move-object/from16 v21, v2

    .line 236
    .line 237
    new-instance v2, Ly0/H0;

    .line 238
    .line 239
    const/16 v20, 0x0

    .line 240
    .line 241
    const/16 v22, 0x0

    .line 242
    .line 243
    move-wide v4, v0

    .line 244
    invoke-direct/range {v2 .. v22}, Ly0/H0;-><init>(LI0/o;JLB0/r;LB0/p;LB0/q;LB0/h;Ljava/lang/String;JLI0/a;LI0/p;LE0/e;JLI0/j;La0/w0;Ly0/E;Lc0/g;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 245
    .line 246
    .line 247
    return-object v2
.end method

.method private static final e()LI0/o;
    .locals 1

    .line 1
    sget-object v0, Ly0/J0;->e:LI0/o;

    .line 2
    .line 3
    return-object v0
.end method
