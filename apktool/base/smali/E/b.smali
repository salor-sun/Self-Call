.class public final LE/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LE/b;

.field private static final b:F

.field private static final c:F

.field private static final d:Ly/D;

.field private static final e:F

.field private static final f:F

.field private static final g:F

.field private static final h:F

.field private static final i:F

.field private static final j:F

.field private static final k:Ly/D;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LE/b;

    .line 2
    .line 3
    invoke-direct {v0}, LE/b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LE/b;->a:LE/b;

    .line 7
    .line 8
    const/16 v0, 0x10

    .line 9
    .line 10
    int-to-float v0, v0

    .line 11
    invoke-static {v0}, LK0/h;->j(F)F

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    sput v0, LE/b;->b:F

    .line 16
    .line 17
    const/16 v1, 0x8

    .line 18
    .line 19
    int-to-float v1, v1

    .line 20
    invoke-static {v1}, LK0/h;->j(F)F

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    sput v2, LE/b;->c:F

    .line 25
    .line 26
    invoke-static {v0, v2, v0, v2}, Landroidx/compose/foundation/layout/h;->d(FFFF)Ly/D;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sput-object v0, LE/b;->d:Ly/D;

    .line 31
    .line 32
    const/16 v2, 0x40

    .line 33
    .line 34
    int-to-float v2, v2

    .line 35
    invoke-static {v2}, LK0/h;->j(F)F

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    sput v2, LE/b;->e:F

    .line 40
    .line 41
    const/16 v2, 0x24

    .line 42
    .line 43
    int-to-float v2, v2

    .line 44
    invoke-static {v2}, LK0/h;->j(F)F

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    sput v2, LE/b;->f:F

    .line 49
    .line 50
    const/16 v2, 0x12

    .line 51
    .line 52
    int-to-float v2, v2

    .line 53
    invoke-static {v2}, LK0/h;->j(F)F

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    sput v2, LE/b;->g:F

    .line 58
    .line 59
    invoke-static {v1}, LK0/h;->j(F)F

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    sput v2, LE/b;->h:F

    .line 64
    .line 65
    const/4 v2, 0x1

    .line 66
    int-to-float v2, v2

    .line 67
    invoke-static {v2}, LK0/h;->j(F)F

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    sput v2, LE/b;->i:F

    .line 72
    .line 73
    invoke-static {v1}, LK0/h;->j(F)F

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    sput v1, LE/b;->j:F

    .line 78
    .line 79
    invoke-interface {v0}, Ly/D;->c()F

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    invoke-interface {v0}, Ly/D;->a()F

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    invoke-static {v1, v2, v1, v0}, Landroidx/compose/foundation/layout/h;->d(FFFF)Ly/D;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    sput-object v0, LE/b;->k:Ly/D;

    .line 92
    .line 93
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(JJJJLG/m;II)LE/a;
    .locals 18

    .line 1
    move-object/from16 v0, p9

    .line 2
    .line 3
    const v1, 0x7aff2ec6

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, v1}, LG/m;->B(I)V

    .line 7
    .line 8
    .line 9
    and-int/lit8 v1, p11, 0x1

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    sget-object v1, LE/G;->a:LE/G;

    .line 15
    .line 16
    invoke-virtual {v1, v0, v2}, LE/G;->a(LG/m;I)LE/e;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, LE/e;->h()J

    .line 21
    .line 22
    .line 23
    move-result-wide v3

    .line 24
    move-wide v6, v3

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move-wide/from16 v6, p1

    .line 27
    .line 28
    :goto_0
    and-int/lit8 v1, p11, 0x2

    .line 29
    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    and-int/lit8 v1, p10, 0xe

    .line 33
    .line 34
    invoke-static {v6, v7, v0, v1}, LE/f;->b(JLG/m;I)J

    .line 35
    .line 36
    .line 37
    move-result-wide v3

    .line 38
    move-wide v8, v3

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move-wide/from16 v8, p3

    .line 41
    .line 42
    :goto_1
    and-int/lit8 v1, p11, 0x4

    .line 43
    .line 44
    if-eqz v1, :cond_2

    .line 45
    .line 46
    sget-object v1, LE/G;->a:LE/G;

    .line 47
    .line 48
    invoke-virtual {v1, v0, v2}, LE/G;->a(LG/m;I)LE/e;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {v3}, LE/e;->g()J

    .line 53
    .line 54
    .line 55
    move-result-wide v10

    .line 56
    const/16 v16, 0xe

    .line 57
    .line 58
    const/16 v17, 0x0

    .line 59
    .line 60
    const v12, 0x3df5c28f    # 0.12f

    .line 61
    .line 62
    .line 63
    const/4 v13, 0x0

    .line 64
    const/4 v14, 0x0

    .line 65
    const/4 v15, 0x0

    .line 66
    invoke-static/range {v10 .. v17}, La0/Z;->k(JFFFFILjava/lang/Object;)J

    .line 67
    .line 68
    .line 69
    move-result-wide v3

    .line 70
    invoke-virtual {v1, v0, v2}, LE/G;->a(LG/m;I)LE/e;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {v1}, LE/e;->l()J

    .line 75
    .line 76
    .line 77
    move-result-wide v10

    .line 78
    invoke-static {v3, v4, v10, v11}, La0/b0;->e(JJ)J

    .line 79
    .line 80
    .line 81
    move-result-wide v3

    .line 82
    move-wide v10, v3

    .line 83
    goto :goto_2

    .line 84
    :cond_2
    move-wide/from16 v10, p5

    .line 85
    .line 86
    :goto_2
    and-int/lit8 v1, p11, 0x8

    .line 87
    .line 88
    if-eqz v1, :cond_3

    .line 89
    .line 90
    sget-object v1, LE/G;->a:LE/G;

    .line 91
    .line 92
    invoke-virtual {v1, v0, v2}, LE/G;->a(LG/m;I)LE/e;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {v1}, LE/e;->g()J

    .line 97
    .line 98
    .line 99
    move-result-wide v3

    .line 100
    sget-object v1, LE/i;->a:LE/i;

    .line 101
    .line 102
    invoke-virtual {v1, v0, v2}, LE/i;->b(LG/m;I)F

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    const/16 v2, 0xe

    .line 107
    .line 108
    const/4 v5, 0x0

    .line 109
    const/4 v12, 0x0

    .line 110
    const/4 v13, 0x0

    .line 111
    const/4 v14, 0x0

    .line 112
    move/from16 p3, v1

    .line 113
    .line 114
    move/from16 p7, v2

    .line 115
    .line 116
    move-wide/from16 p1, v3

    .line 117
    .line 118
    move-object/from16 p8, v5

    .line 119
    .line 120
    move/from16 p4, v12

    .line 121
    .line 122
    move/from16 p5, v13

    .line 123
    .line 124
    move/from16 p6, v14

    .line 125
    .line 126
    invoke-static/range {p1 .. p8}, La0/Z;->k(JFFFFILjava/lang/Object;)J

    .line 127
    .line 128
    .line 129
    move-result-wide v1

    .line 130
    move-wide v12, v1

    .line 131
    goto :goto_3

    .line 132
    :cond_3
    move-wide/from16 v12, p7

    .line 133
    .line 134
    :goto_3
    new-instance v5, LE/l;

    .line 135
    .line 136
    const/4 v14, 0x0

    .line 137
    invoke-direct/range {v5 .. v14}, LE/l;-><init>(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 138
    .line 139
    .line 140
    invoke-interface {v0}, LG/m;->V()V

    .line 141
    .line 142
    .line 143
    return-object v5
.end method

.method public final b(FFFLG/m;II)LE/c;
    .locals 2

    .line 1
    const p5, 0x17ca3c5a

    .line 2
    .line 3
    .line 4
    invoke-interface {p4, p5}, LG/m;->B(I)V

    .line 5
    .line 6
    .line 7
    and-int/lit8 p5, p6, 0x1

    .line 8
    .line 9
    if-eqz p5, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    int-to-float p1, p1

    .line 13
    invoke-static {p1}, LK0/h;->j(F)F

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    :cond_0
    and-int/lit8 p5, p6, 0x2

    .line 18
    .line 19
    if-eqz p5, :cond_1

    .line 20
    .line 21
    const/16 p2, 0x8

    .line 22
    .line 23
    int-to-float p2, p2

    .line 24
    invoke-static {p2}, LK0/h;->j(F)F

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    :cond_1
    and-int/lit8 p5, p6, 0x4

    .line 29
    .line 30
    if-eqz p5, :cond_2

    .line 31
    .line 32
    const/4 p3, 0x0

    .line 33
    int-to-float p3, p3

    .line 34
    invoke-static {p3}, LK0/h;->j(F)F

    .line 35
    .line 36
    .line 37
    move-result p3

    .line 38
    :cond_2
    invoke-static {p1}, LK0/h;->f(F)LK0/h;

    .line 39
    .line 40
    .line 41
    move-result-object p5

    .line 42
    invoke-static {p2}, LK0/h;->f(F)LK0/h;

    .line 43
    .line 44
    .line 45
    move-result-object p6

    .line 46
    invoke-static {p3}, LK0/h;->f(F)LK0/h;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    const v1, -0x383ecf

    .line 51
    .line 52
    .line 53
    invoke-interface {p4, v1}, LG/m;->B(I)V

    .line 54
    .line 55
    .line 56
    invoke-interface {p4, p5}, LG/m;->W(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p5

    .line 60
    invoke-interface {p4, p6}, LG/m;->W(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result p6

    .line 64
    or-int/2addr p5, p6

    .line 65
    invoke-interface {p4, v0}, LG/m;->W(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result p6

    .line 69
    or-int/2addr p5, p6

    .line 70
    invoke-interface {p4}, LG/m;->C()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p6

    .line 74
    if-nez p5, :cond_3

    .line 75
    .line 76
    sget-object p5, LG/m;->a:LG/m$a;

    .line 77
    .line 78
    invoke-virtual {p5}, LG/m$a;->a()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p5

    .line 82
    if-ne p6, p5, :cond_4

    .line 83
    .line 84
    :cond_3
    new-instance p6, LE/m;

    .line 85
    .line 86
    const/4 p5, 0x0

    .line 87
    invoke-direct {p6, p1, p2, p3, p5}, LE/m;-><init>(FFFLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 88
    .line 89
    .line 90
    invoke-interface {p4, p6}, LG/m;->u(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    :cond_4
    invoke-interface {p4}, LG/m;->V()V

    .line 94
    .line 95
    .line 96
    check-cast p6, LE/m;

    .line 97
    .line 98
    invoke-interface {p4}, LG/m;->V()V

    .line 99
    .line 100
    .line 101
    return-object p6
.end method

.method public final c()Ly/D;
    .locals 1

    .line 1
    sget-object v0, LE/b;->d:Ly/D;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()F
    .locals 1

    .line 1
    sget v0, LE/b;->f:F

    .line 2
    .line 3
    return v0
.end method

.method public final e()F
    .locals 1

    .line 1
    sget v0, LE/b;->e:F

    .line 2
    .line 3
    return v0
.end method

.method public final f()Ly/D;
    .locals 1

    .line 1
    sget-object v0, LE/b;->k:Ly/D;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g(JJJLG/m;II)LE/a;
    .locals 16

    .line 1
    move-object/from16 v0, p7

    .line 2
    .line 3
    const v1, 0x54004458

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, v1}, LG/m;->B(I)V

    .line 7
    .line 8
    .line 9
    and-int/lit8 v1, p9, 0x1

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    sget-object v1, La0/Z;->b:La0/Z$a;

    .line 14
    .line 15
    invoke-virtual {v1}, La0/Z$a;->d()J

    .line 16
    .line 17
    .line 18
    move-result-wide v1

    .line 19
    move-wide v4, v1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-wide/from16 v4, p1

    .line 22
    .line 23
    :goto_0
    and-int/lit8 v1, p9, 0x2

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    sget-object v1, LE/G;->a:LE/G;

    .line 29
    .line 30
    invoke-virtual {v1, v0, v2}, LE/G;->a(LG/m;I)LE/e;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1}, LE/e;->h()J

    .line 35
    .line 36
    .line 37
    move-result-wide v6

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move-wide/from16 v6, p3

    .line 40
    .line 41
    :goto_1
    and-int/lit8 v1, p9, 0x4

    .line 42
    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    sget-object v1, LE/G;->a:LE/G;

    .line 46
    .line 47
    invoke-virtual {v1, v0, v2}, LE/G;->a(LG/m;I)LE/e;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v1}, LE/e;->g()J

    .line 52
    .line 53
    .line 54
    move-result-wide v8

    .line 55
    sget-object v1, LE/i;->a:LE/i;

    .line 56
    .line 57
    invoke-virtual {v1, v0, v2}, LE/i;->b(LG/m;I)F

    .line 58
    .line 59
    .line 60
    move-result v10

    .line 61
    const/16 v14, 0xe

    .line 62
    .line 63
    const/4 v15, 0x0

    .line 64
    const/4 v11, 0x0

    .line 65
    const/4 v12, 0x0

    .line 66
    const/4 v13, 0x0

    .line 67
    invoke-static/range {v8 .. v15}, La0/Z;->k(JFFFFILjava/lang/Object;)J

    .line 68
    .line 69
    .line 70
    move-result-wide v1

    .line 71
    move-wide v10, v1

    .line 72
    goto :goto_2

    .line 73
    :cond_2
    move-wide/from16 v10, p5

    .line 74
    .line 75
    :goto_2
    new-instance v3, LE/l;

    .line 76
    .line 77
    const/4 v12, 0x0

    .line 78
    move-wide v8, v4

    .line 79
    invoke-direct/range {v3 .. v12}, LE/l;-><init>(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 80
    .line 81
    .line 82
    invoke-interface {v0}, LG/m;->V()V

    .line 83
    .line 84
    .line 85
    return-object v3
.end method
