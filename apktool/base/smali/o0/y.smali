.class public final Lo0/y;
.super Lo0/d0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo0/y$a;,
        Lo0/y$b;
    }
.end annotation


# static fields
.field public static final o0:Lo0/y$a;

.field private static final p0:La0/m0;


# instance fields
.field private final m0:Lo0/B0;

.field private n0:Lo0/T;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lo0/y$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lo0/y$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lo0/y;->o0:Lo0/y$a;

    .line 8
    .line 9
    invoke-static {}, La0/K;->a()La0/m0;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, La0/Z;->b:La0/Z$a;

    .line 14
    .line 15
    invoke-virtual {v1}, La0/Z$a;->c()J

    .line 16
    .line 17
    .line 18
    move-result-wide v1

    .line 19
    invoke-interface {v0, v1, v2}, La0/m0;->t(J)V

    .line 20
    .line 21
    .line 22
    const/high16 v1, 0x3f800000    # 1.0f

    .line 23
    .line 24
    invoke-interface {v0, v1}, La0/m0;->E(F)V

    .line 25
    .line 26
    .line 27
    sget-object v1, La0/n0;->a:La0/n0$a;

    .line 28
    .line 29
    invoke-virtual {v1}, La0/n0$a;->b()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    invoke-interface {v0, v1}, La0/m0;->D(I)V

    .line 34
    .line 35
    .line 36
    sput-object v0, Lo0/y;->p0:La0/m0;

    .line 37
    .line 38
    return-void
.end method

.method public constructor <init>(Lo0/I;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lo0/d0;-><init>(Lo0/I;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lo0/B0;

    .line 5
    .line 6
    invoke-direct {v0}, Lo0/B0;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lo0/y;->m0:Lo0/B0;

    .line 10
    .line 11
    invoke-virtual {p0}, Lo0/y;->m3()Lo0/B0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Landroidx/compose/ui/e$c;->L1(Lo0/d0;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Lo0/I;->h0()Lo0/I;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    new-instance p1, Lo0/y$b;

    .line 25
    .line 26
    invoke-direct {p1, p0}, Lo0/y$b;-><init>(Lo0/y;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p1, 0x0

    .line 31
    :goto_0
    iput-object p1, p0, Lo0/y;->n0:Lo0/T;

    .line 32
    .line 33
    return-void
.end method

.method private final n3()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/S;->z1()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, Lo0/d0;->p1()Lo0/I;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lo0/I;->j0()Lo0/W;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lo0/W;->K1()V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public B2(Lo0/d0$f;JLo0/w;IZ)V
    .locals 10

    .line 1
    invoke-virtual {p0}, Lo0/d0;->p1()Lo0/I;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1, v0}, Lo0/d0$f;->d(Lo0/I;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v4, 0x1

    .line 10
    const/4 v5, 0x0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, Lo0/d0;->l3(J)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    move v6, p5

    .line 20
    move/from16 v5, p6

    .line 21
    .line 22
    :goto_0
    move v0, v4

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    sget-object v0, Li0/L;->a:Li0/L$a;

    .line 25
    .line 26
    invoke-virtual {v0}, Li0/L$a;->d()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    move v6, p5

    .line 31
    invoke-static {p5, v0}, Li0/L;->g(II)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    invoke-virtual {p0}, Lo0/d0;->n2()J

    .line 38
    .line 39
    .line 40
    move-result-wide v7

    .line 41
    invoke-virtual {p0, p2, p3, v7, v8}, Lo0/d0;->X1(JJ)F

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    const v7, 0x7fffffff

    .line 50
    .line 51
    .line 52
    and-int/2addr v0, v7

    .line 53
    const/high16 v7, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 54
    .line 55
    if-ge v0, v7, :cond_2

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    move v6, p5

    .line 59
    :cond_2
    move v0, v5

    .line 60
    move/from16 v5, p6

    .line 61
    .line 62
    :goto_1
    if-eqz v0, :cond_6

    .line 63
    .line 64
    invoke-static {p4}, Lo0/w;->n(Lo0/w;)I

    .line 65
    .line 66
    .line 67
    move-result v7

    .line 68
    invoke-virtual {p0}, Lo0/d0;->p1()Lo0/I;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {v0}, Lo0/I;->E0()LI/c;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    iget-object v8, v0, LI/c;->q:[Ljava/lang/Object;

    .line 77
    .line 78
    invoke-virtual {v0}, LI/c;->o()I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    sub-int/2addr v0, v4

    .line 83
    move v9, v0

    .line 84
    :goto_2
    if-ltz v9, :cond_5

    .line 85
    .line 86
    aget-object v0, v8, v9

    .line 87
    .line 88
    check-cast v0, Lo0/I;

    .line 89
    .line 90
    invoke-virtual {v0}, Lo0/I;->o()Z

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    if-eqz v4, :cond_4

    .line 95
    .line 96
    move v1, v6

    .line 97
    move v6, v5

    .line 98
    move v5, v1

    .line 99
    move-wide v2, p2

    .line 100
    move-object v4, p4

    .line 101
    move-object v1, v0

    .line 102
    move-object v0, p1

    .line 103
    invoke-interface/range {v0 .. v6}, Lo0/d0$f;->a(Lo0/I;JLo0/w;IZ)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p4}, Lo0/w;->z()Z

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    if-nez v0, :cond_3

    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_3
    invoke-virtual {v1}, Lo0/I;->s0()Lo0/d0;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-virtual {v0}, Lo0/d0;->b3()Z

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    if-eqz v0, :cond_5

    .line 122
    .line 123
    invoke-virtual {p4}, Lo0/w;->a()V

    .line 124
    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_4
    move v6, v5

    .line 128
    :goto_3
    add-int/lit8 v9, v9, -0x1

    .line 129
    .line 130
    move v5, v6

    .line 131
    move v6, p5

    .line 132
    goto :goto_2

    .line 133
    :cond_5
    invoke-static {p4, v7}, Lo0/w;->q(Lo0/w;I)V

    .line 134
    .line 135
    .line 136
    :cond_6
    return-void
.end method

.method protected I0(JFLd0/c;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lo0/d0;->I0(JFLd0/c;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lo0/y;->n3()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method protected J0(JFLkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lo0/d0;->J0(JFLkotlin/jvm/functions/Function1;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lo0/y;->n3()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public Q2(La0/S;Ld0/c;)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lo0/d0;->p1()Lo0/I;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lo0/M;->b(Lo0/I;)Lo0/n0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Lo0/d0;->p1()Lo0/I;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Lo0/I;->E0()LI/c;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-object v2, v1, LI/c;->q:[Ljava/lang/Object;

    .line 18
    .line 19
    invoke-virtual {v1}, LI/c;->o()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const/4 v3, 0x0

    .line 24
    :goto_0
    if-ge v3, v1, :cond_1

    .line 25
    .line 26
    aget-object v4, v2, v3

    .line 27
    .line 28
    check-cast v4, Lo0/I;

    .line 29
    .line 30
    invoke-virtual {v4}, Lo0/I;->o()Z

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    if-eqz v5, :cond_0

    .line 35
    .line 36
    invoke-virtual {v4, p1, p2}, Lo0/I;->H(La0/S;Ld0/c;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-interface {v0}, Lo0/n0;->getShowLayoutBounds()Z

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    if-eqz p2, :cond_2

    .line 47
    .line 48
    sget-object p2, Lo0/y;->p0:La0/m0;

    .line 49
    .line 50
    invoke-virtual {p0, p1, p2}, Lo0/d0;->Z1(La0/S;La0/m0;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    return-void
.end method

.method public U(J)Landroidx/compose/ui/layout/m;
    .locals 5

    .line 1
    invoke-virtual {p0}, Lo0/d0;->i2()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lo0/y;->m2()Lo0/T;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Lo0/T;->L1()J

    .line 15
    .line 16
    .line 17
    move-result-wide p1

    .line 18
    :cond_0
    invoke-static {p0, p1, p2}, Lo0/d0;->T1(Lo0/d0;J)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lo0/d0;->p1()Lo0/I;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lo0/I;->F0()LI/c;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, v0, LI/c;->q:[Ljava/lang/Object;

    .line 30
    .line 31
    invoke-virtual {v0}, LI/c;->o()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    const/4 v2, 0x0

    .line 36
    :goto_0
    if-ge v2, v0, :cond_1

    .line 37
    .line 38
    aget-object v3, v1, v2

    .line 39
    .line 40
    check-cast v3, Lo0/I;

    .line 41
    .line 42
    invoke-virtual {v3}, Lo0/I;->j0()Lo0/W;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    sget-object v4, Lo0/I$g;->s:Lo0/I$g;

    .line 47
    .line 48
    invoke-virtual {v3, v4}, Lo0/W;->S1(Lo0/I$g;)V

    .line 49
    .line 50
    .line 51
    add-int/lit8 v2, v2, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    invoke-virtual {p0}, Lo0/d0;->p1()Lo0/I;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0}, Lo0/I;->l0()Lm0/s;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {p0}, Lo0/d0;->p1()Lo0/I;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v1}, Lo0/I;->N()Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-interface {v0, p0, v1, p1, p2}, Lm0/s;->d(Landroidx/compose/ui/layout/j;Ljava/util/List;J)Lm0/t;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p0, p1}, Lo0/d0;->X2(Lm0/t;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0}, Lo0/d0;->L2()V

    .line 78
    .line 79
    .line 80
    return-object p0
.end method

.method public b2()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/y;->m2()Lo0/T;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lo0/y$b;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lo0/y$b;-><init>(Lo0/y;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lo0/y;->o3(Lo0/T;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public c1(Lm0/a;)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/y;->m2()Lo0/T;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lo0/S;->c1(Lm0/a;)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    invoke-virtual {p0}, Lo0/d0;->g2()Lo0/b;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Lo0/b;->H()Ljava/util/Map;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Ljava/lang/Integer;

    .line 25
    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    return p1

    .line 33
    :cond_1
    const/high16 p1, -0x80000000

    .line 34
    .line 35
    return p1
.end method

.method public m2()Lo0/T;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/y;->n0:Lo0/T;

    .line 2
    .line 3
    return-object v0
.end method

.method public m3()Lo0/B0;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/y;->m0:Lo0/B0;

    .line 2
    .line 3
    return-object v0
.end method

.method protected o3(Lo0/T;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo0/y;->n0:Lo0/T;

    .line 2
    .line 3
    return-void
.end method

.method public bridge synthetic r2()Landroidx/compose/ui/e$c;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/y;->m3()Lo0/B0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
