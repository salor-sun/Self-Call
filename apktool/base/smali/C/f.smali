.class public final LC/f;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LC/f$a;
    }
.end annotation


# instance fields
.field private a:Ly0/d;

.field private b:LB0/h$b;

.field private c:I

.field private d:Z

.field private e:I

.field private f:I

.field private g:Ljava/util/List;

.field private h:LC/d;

.field private i:J

.field private j:LK0/d;

.field private k:Ly0/R0;

.field private l:Ly0/p;

.field private m:LK0/t;

.field private n:Ly0/N0;

.field private o:I

.field private p:I

.field private q:LC/f$a;

.field private r:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method private constructor <init>(Ly0/d;Ly0/R0;LB0/h$b;IZIILjava/util/List;LB/A;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LC/f;->a:Ly0/d;

    .line 4
    iput-object p3, p0, LC/f;->b:LB0/h$b;

    .line 5
    iput p4, p0, LC/f;->c:I

    .line 6
    iput-boolean p5, p0, LC/f;->d:Z

    .line 7
    iput p6, p0, LC/f;->e:I

    .line 8
    iput p7, p0, LC/f;->f:I

    .line 9
    iput-object p8, p0, LC/f;->g:Ljava/util/List;

    .line 10
    sget-object p1, LC/a;->a:LC/a$a;

    invoke-virtual {p1}, LC/a$a;->a()J

    move-result-wide p3

    iput-wide p3, p0, LC/f;->i:J

    .line 11
    iput-object p2, p0, LC/f;->k:Ly0/R0;

    const/4 p1, -0x1

    .line 12
    iput p1, p0, LC/f;->o:I

    .line 13
    iput p1, p0, LC/f;->p:I

    return-void
.end method

.method public synthetic constructor <init>(Ly0/d;Ly0/R0;LB0/h$b;IZIILjava/util/List;LB/A;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p9}, LC/f;-><init>(Ly0/d;Ly0/R0;LB0/h$b;IZIILjava/util/List;LB/A;)V

    return-void
.end method

.method private final d(JLK0/t;)Ly0/m;
    .locals 7

    .line 1
    invoke-direct {p0, p3}, LC/f;->k(LK0/t;)Ly0/p;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    new-instance v0, Ly0/m;

    .line 6
    .line 7
    iget-boolean p3, p0, LC/f;->d:Z

    .line 8
    .line 9
    iget v2, p0, LC/f;->c:I

    .line 10
    .line 11
    invoke-virtual {v1}, Ly0/p;->b()F

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    invoke-static {p1, p2, p3, v2, v3}, LC/c;->a(JZIF)J

    .line 16
    .line 17
    .line 18
    move-result-wide v2

    .line 19
    iget-boolean p1, p0, LC/f;->d:Z

    .line 20
    .line 21
    iget p2, p0, LC/f;->c:I

    .line 22
    .line 23
    iget p3, p0, LC/f;->e:I

    .line 24
    .line 25
    invoke-static {p1, p2, p3}, LC/c;->b(ZII)I

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    iget v5, p0, LC/f;->c:I

    .line 30
    .line 31
    const/4 v6, 0x0

    .line 32
    invoke-direct/range {v0 .. v6}, Ly0/m;-><init>(Ly0/p;JIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 33
    .line 34
    .line 35
    return-object v0
.end method

.method private final f()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LC/f;->l:Ly0/p;

    .line 3
    .line 4
    iput-object v0, p0, LC/f;->n:Ly0/N0;

    .line 5
    .line 6
    const/4 v1, -0x1

    .line 7
    iput v1, p0, LC/f;->p:I

    .line 8
    .line 9
    iput v1, p0, LC/f;->o:I

    .line 10
    .line 11
    iput-object v0, p0, LC/f;->q:LC/f$a;

    .line 12
    .line 13
    return-void
.end method

.method private final g()V
    .locals 2

    .line 1
    sget-object v0, LC/b;->a:LC/b$a;

    .line 2
    .line 3
    invoke-virtual {v0}, LC/b$a;->d()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    invoke-direct {p0, v0, v1}, LC/f;->i(J)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, LC/f;->l:Ly0/p;

    .line 12
    .line 13
    iput-object v0, p0, LC/f;->n:Ly0/N0;

    .line 14
    .line 15
    const/4 v0, -0x1

    .line 16
    iput v0, p0, LC/f;->p:I

    .line 17
    .line 18
    iput v0, p0, LC/f;->o:I

    .line 19
    .line 20
    return-void
.end method

.method private final h(Ly0/N0;JLK0/t;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p1}, Ly0/N0;->v()Ly0/m;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Ly0/m;->l()Ly0/p;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ly0/p;->a()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    return v0

    .line 20
    :cond_1
    invoke-virtual {p1}, Ly0/N0;->k()Ly0/M0;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Ly0/M0;->d()LK0/t;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-eq p4, v1, :cond_2

    .line 29
    .line 30
    return v0

    .line 31
    :cond_2
    invoke-virtual {p1}, Ly0/N0;->k()Ly0/M0;

    .line 32
    .line 33
    .line 34
    move-result-object p4

    .line 35
    invoke-virtual {p4}, Ly0/M0;->a()J

    .line 36
    .line 37
    .line 38
    move-result-wide v1

    .line 39
    invoke-static {p2, p3, v1, v2}, LK0/b;->f(JJ)Z

    .line 40
    .line 41
    .line 42
    move-result p4

    .line 43
    const/4 v1, 0x0

    .line 44
    if-eqz p4, :cond_3

    .line 45
    .line 46
    return v1

    .line 47
    :cond_3
    invoke-static {p2, p3}, LK0/b;->l(J)I

    .line 48
    .line 49
    .line 50
    move-result p4

    .line 51
    invoke-virtual {p1}, Ly0/N0;->k()Ly0/M0;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {v2}, Ly0/M0;->a()J

    .line 56
    .line 57
    .line 58
    move-result-wide v2

    .line 59
    invoke-static {v2, v3}, LK0/b;->l(J)I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-eq p4, v2, :cond_4

    .line 64
    .line 65
    return v0

    .line 66
    :cond_4
    invoke-static {p2, p3}, LK0/b;->n(J)I

    .line 67
    .line 68
    .line 69
    move-result p4

    .line 70
    invoke-virtual {p1}, Ly0/N0;->k()Ly0/M0;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {v2}, Ly0/M0;->a()J

    .line 75
    .line 76
    .line 77
    move-result-wide v2

    .line 78
    invoke-static {v2, v3}, LK0/b;->n(J)I

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    if-eq p4, v2, :cond_5

    .line 83
    .line 84
    return v0

    .line 85
    :cond_5
    invoke-static {p2, p3}, LK0/b;->k(J)I

    .line 86
    .line 87
    .line 88
    move-result p2

    .line 89
    int-to-float p2, p2

    .line 90
    invoke-virtual {p1}, Ly0/N0;->v()Ly0/m;

    .line 91
    .line 92
    .line 93
    move-result-object p3

    .line 94
    invoke-virtual {p3}, Ly0/m;->k()F

    .line 95
    .line 96
    .line 97
    move-result p3

    .line 98
    cmpg-float p2, p2, p3

    .line 99
    .line 100
    if-ltz p2, :cond_7

    .line 101
    .line 102
    invoke-virtual {p1}, Ly0/N0;->v()Ly0/m;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-virtual {p1}, Ly0/m;->i()Z

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    if-eqz p1, :cond_6

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_6
    return v1

    .line 114
    :cond_7
    :goto_0
    return v0
.end method

.method private final i(J)V
    .locals 3

    .line 1
    iget-wide v0, p0, LC/f;->r:J

    .line 2
    .line 3
    const/4 v2, 0x2

    .line 4
    shl-long/2addr v0, v2

    .line 5
    or-long/2addr p1, v0

    .line 6
    iput-wide p1, p0, LC/f;->r:J

    .line 7
    .line 8
    return-void
.end method

.method private final k(LK0/t;)Ly0/p;
    .locals 8

    .line 1
    iget-object v0, p0, LC/f;->l:Ly0/p;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, LC/f;->m:LK0/t;

    .line 6
    .line 7
    if-ne p1, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ly0/p;->a()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    :cond_0
    iput-object p1, p0, LC/f;->m:LK0/t;

    .line 16
    .line 17
    iget-object v3, p0, LC/f;->a:Ly0/d;

    .line 18
    .line 19
    iget-object v0, p0, LC/f;->k:Ly0/R0;

    .line 20
    .line 21
    invoke-static {v0, p1}, Ly0/S0;->c(Ly0/R0;LK0/t;)Ly0/R0;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    iget-object v6, p0, LC/f;->j:LK0/d;

    .line 26
    .line 27
    invoke-static {v6}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object v7, p0, LC/f;->b:LB0/h$b;

    .line 31
    .line 32
    iget-object p1, p0, LC/f;->g:Ljava/util/List;

    .line 33
    .line 34
    if-nez p1, :cond_1

    .line 35
    .line 36
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    :cond_1
    move-object v5, p1

    .line 41
    new-instance v2, Ly0/p;

    .line 42
    .line 43
    invoke-direct/range {v2 .. v7}, Ly0/p;-><init>(Ly0/d;Ly0/R0;Ljava/util/List;LK0/d;LB0/h$b;)V

    .line 44
    .line 45
    .line 46
    move-object v0, v2

    .line 47
    :cond_2
    iput-object v0, p0, LC/f;->l:Ly0/p;

    .line 48
    .line 49
    return-object v0
.end method

.method private final l(Ly0/R0;)V
    .locals 1

    .line 1
    iget-object v0, p0, LC/f;->k:Ly0/R0;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ly0/R0;->G(Ly0/R0;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iput-object p1, p0, LC/f;->k:Ly0/R0;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-direct {p0}, LC/f;->g()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method private final m(LK0/t;JLy0/m;)Ly0/N0;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual/range {p4 .. p4}, Ly0/m;->l()Ly0/p;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Ly0/p;->b()F

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-virtual/range {p4 .. p4}, Ly0/m;->B()F

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    invoke-static {v1, v2}, Ljava/lang/Math;->min(FF)F

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    new-instance v2, Ly0/N0;

    .line 20
    .line 21
    new-instance v3, Ly0/M0;

    .line 22
    .line 23
    iget-object v4, v0, LC/f;->a:Ly0/d;

    .line 24
    .line 25
    iget-object v5, v0, LC/f;->k:Ly0/R0;

    .line 26
    .line 27
    iget-object v6, v0, LC/f;->g:Ljava/util/List;

    .line 28
    .line 29
    if-nez v6, :cond_0

    .line 30
    .line 31
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    :cond_0
    iget v7, v0, LC/f;->e:I

    .line 36
    .line 37
    iget-boolean v8, v0, LC/f;->d:Z

    .line 38
    .line 39
    iget v9, v0, LC/f;->c:I

    .line 40
    .line 41
    iget-object v10, v0, LC/f;->j:LK0/d;

    .line 42
    .line 43
    invoke-static {v10}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-object v12, v0, LC/f;->b:LB0/h$b;

    .line 47
    .line 48
    const/4 v15, 0x0

    .line 49
    move-object/from16 v11, p1

    .line 50
    .line 51
    move-wide/from16 v13, p2

    .line 52
    .line 53
    invoke-direct/range {v3 .. v15}, Ly0/M0;-><init>(Ly0/d;Ly0/R0;Ljava/util/List;IZILK0/d;LK0/t;LB0/h$b;JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 54
    .line 55
    .line 56
    invoke-static {v1}, LB/B;->a(F)I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    invoke-virtual/range {p4 .. p4}, Ly0/m;->k()F

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    invoke-static {v4}, LB/B;->a(F)I

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    int-to-long v5, v1

    .line 69
    const/16 v1, 0x20

    .line 70
    .line 71
    shl-long/2addr v5, v1

    .line 72
    int-to-long v7, v4

    .line 73
    const-wide v9, 0xffffffffL

    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    and-long/2addr v7, v9

    .line 79
    or-long v4, v5, v7

    .line 80
    .line 81
    invoke-static {v4, v5}, LK0/r;->c(J)J

    .line 82
    .line 83
    .line 84
    move-result-wide v4

    .line 85
    invoke-static {v13, v14, v4, v5}, LK0/c;->d(JJ)J

    .line 86
    .line 87
    .line 88
    move-result-wide v5

    .line 89
    const/4 v7, 0x0

    .line 90
    move-object/from16 v4, p4

    .line 91
    .line 92
    invoke-direct/range {v2 .. v7}, Ly0/N0;-><init>(Ly0/M0;Ly0/m;JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 93
    .line 94
    .line 95
    return-object v2
.end method

.method private final o(JLK0/t;)J
    .locals 6

    .line 1
    sget-object v0, LC/d;->h:LC/d$a;

    .line 2
    .line 3
    iget-object v1, p0, LC/f;->h:LC/d;

    .line 4
    .line 5
    iget-object v3, p0, LC/f;->k:Ly0/R0;

    .line 6
    .line 7
    iget-object v4, p0, LC/f;->j:LK0/d;

    .line 8
    .line 9
    invoke-static {v4}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object v5, p0, LC/f;->b:LB0/h$b;

    .line 13
    .line 14
    move-object v2, p3

    .line 15
    invoke-virtual/range {v0 .. v5}, LC/d$a;->a(LC/d;LK0/t;Ly0/R0;LK0/d;LB0/h$b;)LC/d;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    iput-object p3, p0, LC/f;->h:LC/d;

    .line 20
    .line 21
    iget v0, p0, LC/f;->f:I

    .line 22
    .line 23
    invoke-virtual {p3, p1, p2, v0}, LC/d;->c(JI)J

    .line 24
    .line 25
    .line 26
    move-result-wide p1

    .line 27
    return-wide p1
.end method


# virtual methods
.method public final a()LK0/d;
    .locals 1

    .line 1
    iget-object v0, p0, LC/f;->j:LK0/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Ly0/N0;
    .locals 1

    .line 1
    iget-object v0, p0, LC/f;->n:Ly0/N0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()Ly0/N0;
    .locals 3

    .line 1
    iget-object v0, p0, LC/f;->n:Ly0/N0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v2, "Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: "

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw v0
.end method

.method public final e(JLK0/t;)Z
    .locals 4

    .line 1
    sget-object v0, LC/b;->a:LC/b$a;

    .line 2
    .line 3
    invoke-virtual {v0}, LC/b$a;->a()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    invoke-direct {p0, v0, v1}, LC/f;->i(J)V

    .line 8
    .line 9
    .line 10
    iget v0, p0, LC/f;->f:I

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    if-le v0, v1, :cond_0

    .line 14
    .line 15
    invoke-direct {p0, p1, p2, p3}, LC/f;->o(JLK0/t;)J

    .line 16
    .line 17
    .line 18
    move-result-wide p1

    .line 19
    :cond_0
    iget-object v0, p0, LC/f;->n:Ly0/N0;

    .line 20
    .line 21
    invoke-direct {p0, v0, p1, p2, p3}, LC/f;->h(Ly0/N0;JLK0/t;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    iget-object v0, p0, LC/f;->n:Ly0/N0;

    .line 28
    .line 29
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ly0/N0;->k()Ly0/M0;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Ly0/M0;->a()J

    .line 37
    .line 38
    .line 39
    move-result-wide v2

    .line 40
    invoke-static {p1, p2, v2, v3}, LK0/b;->f(JJ)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    const/4 p1, 0x0

    .line 47
    return p1

    .line 48
    :cond_1
    iget-object v0, p0, LC/f;->n:Ly0/N0;

    .line 49
    .line 50
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Ly0/N0;->v()Ly0/m;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-direct {p0, p3, p1, p2, v0}, LC/f;->m(LK0/t;JLy0/m;)Ly0/N0;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iput-object p1, p0, LC/f;->n:Ly0/N0;

    .line 62
    .line 63
    return v1

    .line 64
    :cond_2
    invoke-direct {p0, p1, p2, p3}, LC/f;->d(JLK0/t;)Ly0/m;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-direct {p0, p3, p1, p2, v0}, LC/f;->m(LK0/t;JLy0/m;)Ly0/N0;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    iput-object p1, p0, LC/f;->n:Ly0/N0;

    .line 73
    .line 74
    return v1
.end method

.method public final j(LK0/d;)V
    .locals 5

    .line 1
    iget-object v0, p0, LC/f;->j:LK0/d;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, LC/a;->d(LK0/d;)J

    .line 6
    .line 7
    .line 8
    move-result-wide v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    sget-object v1, LC/a;->a:LC/a$a;

    .line 11
    .line 12
    invoke-virtual {v1}, LC/a$a;->a()J

    .line 13
    .line 14
    .line 15
    move-result-wide v1

    .line 16
    :goto_0
    if-nez v0, :cond_1

    .line 17
    .line 18
    iput-object p1, p0, LC/f;->j:LK0/d;

    .line 19
    .line 20
    iput-wide v1, p0, LC/f;->i:J

    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    if-eqz p1, :cond_3

    .line 24
    .line 25
    iget-wide v3, p0, LC/f;->i:J

    .line 26
    .line 27
    invoke-static {v3, v4, v1, v2}, LC/a;->e(JJ)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_2

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_2
    return-void

    .line 35
    :cond_3
    :goto_1
    iput-object p1, p0, LC/f;->j:LK0/d;

    .line 36
    .line 37
    iput-wide v1, p0, LC/f;->i:J

    .line 38
    .line 39
    sget-object p1, LC/b;->a:LC/b$a;

    .line 40
    .line 41
    invoke-virtual {p1}, LC/b$a;->b()J

    .line 42
    .line 43
    .line 44
    move-result-wide v0

    .line 45
    invoke-direct {p0, v0, v1}, LC/f;->i(J)V

    .line 46
    .line 47
    .line 48
    invoke-direct {p0}, LC/f;->f()V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final n(Ly0/d;Ly0/R0;LB0/h$b;IZIILjava/util/List;LB/A;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC/f;->a:Ly0/d;

    .line 2
    .line 3
    invoke-direct {p0, p2}, LC/f;->l(Ly0/R0;)V

    .line 4
    .line 5
    .line 6
    iput-object p3, p0, LC/f;->b:LB0/h$b;

    .line 7
    .line 8
    iput p4, p0, LC/f;->c:I

    .line 9
    .line 10
    iput-boolean p5, p0, LC/f;->d:Z

    .line 11
    .line 12
    iput p6, p0, LC/f;->e:I

    .line 13
    .line 14
    iput p7, p0, LC/f;->f:I

    .line 15
    .line 16
    iput-object p8, p0, LC/f;->g:Ljava/util/List;

    .line 17
    .line 18
    sget-object p1, LC/b;->a:LC/b$a;

    .line 19
    .line 20
    invoke-virtual {p1}, LC/b$a;->c()J

    .line 21
    .line 22
    .line 23
    move-result-wide p1

    .line 24
    invoke-direct {p0, p1, p2}, LC/f;->i(J)V

    .line 25
    .line 26
    .line 27
    invoke-direct {p0}, LC/f;->f()V

    .line 28
    .line 29
    .line 30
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
    const-string v1, "MultiParagraphLayoutCache(textLayoutResult="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, LC/f;->n:Ly0/N0;

    .line 12
    .line 13
    const-string v2, "null"

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    const-string v1, "<TextLayoutResult>"

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v1, v2

    .line 21
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v1, ", lastDensity="

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    iget-wide v3, p0, LC/f;->i:J

    .line 30
    .line 31
    invoke-static {v3, v4}, LC/a;->h(J)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v1, ", history="

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    iget-wide v3, p0, LC/f;->r:J

    .line 44
    .line 45
    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v1, ", constraints="

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    iget-object v1, p0, LC/f;->n:Ly0/N0;

    .line 54
    .line 55
    if-eqz v1, :cond_1

    .line 56
    .line 57
    invoke-virtual {v1}, Ly0/N0;->k()Ly0/M0;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    if-eqz v1, :cond_1

    .line 62
    .line 63
    invoke-virtual {v1}, Ly0/M0;->a()J

    .line 64
    .line 65
    .line 66
    move-result-wide v1

    .line 67
    invoke-static {v1, v2}, LK0/b;->a(J)LK0/b;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    :cond_1
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const/16 v1, 0x29

    .line 75
    .line 76
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    return-object v0
.end method
