.class public final LB2/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh2/p;
.implements Lh2/J;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LB2/n$a;
    }
.end annotation


# static fields
.field public static final G:Lh2/u;


# instance fields
.field private A:[LB2/n$a;

.field private B:[[J

.field private C:I

.field private D:J

.field private E:I

.field private F:Lw2/a;

.field private final a:LE2/r$a;

.field private final b:I

.field private final c:LG1/H;

.field private final d:LG1/H;

.field private final e:LG1/H;

.field private final f:LG1/H;

.field private final g:Ljava/util/ArrayDeque;

.field private final h:LB2/q;

.field private final i:Ljava/util/List;

.field private j:Lb8/u;

.field private k:I

.field private l:I

.field private m:J

.field private n:I

.field private o:LG1/H;

.field private p:I

.field private q:I

.field private r:I

.field private s:I

.field private t:Z

.field private u:Z

.field private v:Z

.field private w:J

.field private x:Z

.field private y:J

.field private z:Lh2/r;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LB2/m;

    .line 2
    .line 3
    invoke-direct {v0}, LB2/m;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LB2/n;->G:Lh2/u;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(LE2/r$a;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LB2/n;->a:LE2/r$a;

    .line 5
    .line 6
    iput p2, p0, LB2/n;->b:I

    .line 7
    .line 8
    invoke-static {}, Lb8/u;->F()Lb8/u;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, LB2/n;->j:Lb8/u;

    .line 13
    .line 14
    and-int/lit8 p1, p2, 0x4

    .line 15
    .line 16
    const/4 p2, 0x0

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x3

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move p1, p2

    .line 22
    :goto_0
    iput p1, p0, LB2/n;->k:I

    .line 23
    .line 24
    new-instance p1, LB2/q;

    .line 25
    .line 26
    invoke-direct {p1}, LB2/q;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, LB2/n;->h:LB2/q;

    .line 30
    .line 31
    new-instance p1, Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, LB2/n;->i:Ljava/util/List;

    .line 37
    .line 38
    new-instance p1, LG1/H;

    .line 39
    .line 40
    const/16 v0, 0x10

    .line 41
    .line 42
    invoke-direct {p1, v0}, LG1/H;-><init>(I)V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, LB2/n;->f:LG1/H;

    .line 46
    .line 47
    new-instance p1, Ljava/util/ArrayDeque;

    .line 48
    .line 49
    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object p1, p0, LB2/n;->g:Ljava/util/ArrayDeque;

    .line 53
    .line 54
    new-instance p1, LG1/H;

    .line 55
    .line 56
    sget-object v0, LH1/h;->a:[B

    .line 57
    .line 58
    invoke-direct {p1, v0}, LG1/H;-><init>([B)V

    .line 59
    .line 60
    .line 61
    iput-object p1, p0, LB2/n;->c:LG1/H;

    .line 62
    .line 63
    new-instance p1, LG1/H;

    .line 64
    .line 65
    const/4 v0, 0x6

    .line 66
    invoke-direct {p1, v0}, LG1/H;-><init>(I)V

    .line 67
    .line 68
    .line 69
    iput-object p1, p0, LB2/n;->d:LG1/H;

    .line 70
    .line 71
    new-instance p1, LG1/H;

    .line 72
    .line 73
    invoke-direct {p1}, LG1/H;-><init>()V

    .line 74
    .line 75
    .line 76
    iput-object p1, p0, LB2/n;->e:LG1/H;

    .line 77
    .line 78
    const/4 p1, -0x1

    .line 79
    iput p1, p0, LB2/n;->p:I

    .line 80
    .line 81
    sget-object p1, Lh2/r;->j:Lh2/r;

    .line 82
    .line 83
    iput-object p1, p0, LB2/n;->z:Lh2/r;

    .line 84
    .line 85
    new-array p1, p2, [LB2/n$a;

    .line 86
    .line 87
    iput-object p1, p0, LB2/n;->A:[LB2/n$a;

    .line 88
    .line 89
    return-void
.end method

.method private static A(LB2/w;JJ)J
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LB2/n;->y(LB2/w;J)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 p2, -0x1

    .line 6
    if-ne p1, p2, :cond_0

    .line 7
    .line 8
    return-wide p3

    .line 9
    :cond_0
    iget-object p0, p0, LB2/w;->c:[J

    .line 10
    .line 11
    aget-wide p1, p0, p1

    .line 12
    .line 13
    invoke-static {p1, p2, p3, p4}, Ljava/lang/Math;->min(JJ)J

    .line 14
    .line 15
    .line 16
    move-result-wide p0

    .line 17
    return-wide p0
.end method

.method private B(LD1/H;)V
    .locals 4

    .line 1
    const-string v0, "auxiliary.tracks.interleaved"

    .line 2
    .line 3
    invoke-static {p1, v0}, LB2/j;->a(LD1/H;Ljava/lang/String;)LH1/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p1, LH1/c;->b:[B

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    aget-byte p1, p1, v0

    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    iget-wide v0, p0, LB2/n;->w:J

    .line 17
    .line 18
    const-wide/16 v2, 0x10

    .line 19
    .line 20
    add-long/2addr v0, v2

    .line 21
    iput-wide v0, p0, LB2/n;->y:J

    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method private C(Lh2/q;)V
    .locals 3

    .line 1
    iget-object v0, p0, LB2/n;->e:LG1/H;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LG1/H;->X(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LB2/n;->e:LG1/H;

    .line 9
    .line 10
    invoke-virtual {v0}, LG1/H;->f()[B

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-interface {p1, v0, v2, v1}, Lh2/q;->o([BII)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, LB2/n;->e:LG1/H;

    .line 19
    .line 20
    invoke-static {v0}, LB2/b;->g(LG1/H;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, LB2/n;->e:LG1/H;

    .line 24
    .line 25
    invoke-virtual {v0}, LG1/H;->g()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    invoke-interface {p1, v0}, Lh2/q;->m(I)V

    .line 30
    .line 31
    .line 32
    invoke-interface {p1}, Lh2/q;->d()V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method private D(J)V
    .locals 4

    .line 1
    :cond_0
    :goto_0
    iget-object v0, p0, LB2/n;->g:Ljava/util/ArrayDeque;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x2

    .line 8
    if-nez v0, :cond_2

    .line 9
    .line 10
    iget-object v0, p0, LB2/n;->g:Ljava/util/ArrayDeque;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, LH1/e$b;

    .line 17
    .line 18
    iget-wide v2, v0, LH1/e$b;->b:J

    .line 19
    .line 20
    cmp-long v0, v2, p1

    .line 21
    .line 22
    if-nez v0, :cond_2

    .line 23
    .line 24
    iget-object v0, p0, LB2/n;->g:Ljava/util/ArrayDeque;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, LH1/e$b;

    .line 31
    .line 32
    iget v2, v0, LH1/e;->a:I

    .line 33
    .line 34
    const v3, 0x6d6f6f76

    .line 35
    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    invoke-direct {p0, v0}, LB2/n;->G(LH1/e$b;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, LB2/n;->g:Ljava/util/ArrayDeque;

    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->clear()V

    .line 45
    .line 46
    .line 47
    iget-boolean v0, p0, LB2/n;->v:Z

    .line 48
    .line 49
    if-nez v0, :cond_0

    .line 50
    .line 51
    iput v1, p0, LB2/n;->k:I

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    iget-object v1, p0, LB2/n;->g:Ljava/util/ArrayDeque;

    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-nez v1, :cond_0

    .line 61
    .line 62
    iget-object v1, p0, LB2/n;->g:Ljava/util/ArrayDeque;

    .line 63
    .line 64
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    check-cast v1, LH1/e$b;

    .line 69
    .line 70
    invoke-virtual {v1, v0}, LH1/e$b;->b(LH1/e$b;)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_2
    iget p1, p0, LB2/n;->k:I

    .line 75
    .line 76
    if-eq p1, v1, :cond_3

    .line 77
    .line 78
    invoke-direct {p0}, LB2/n;->u()V

    .line 79
    .line 80
    .line 81
    :cond_3
    return-void
.end method

.method private E()V
    .locals 5

    .line 1
    iget v0, p0, LB2/n;->E:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_1

    .line 5
    .line 6
    iget v0, p0, LB2/n;->b:I

    .line 7
    .line 8
    and-int/2addr v0, v1

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, LB2/n;->z:Lh2/r;

    .line 12
    .line 13
    const/4 v1, 0x4

    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-interface {v0, v2, v1}, Lh2/r;->f(II)Lh2/O;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, LB2/n;->F:Lw2/a;

    .line 20
    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v3, LD1/H;

    .line 26
    .line 27
    const/4 v4, 0x1

    .line 28
    new-array v4, v4, [LD1/H$a;

    .line 29
    .line 30
    aput-object v1, v4, v2

    .line 31
    .line 32
    invoke-direct {v3, v4}, LD1/H;-><init>([LD1/H$a;)V

    .line 33
    .line 34
    .line 35
    move-object v1, v3

    .line 36
    :goto_0
    new-instance v2, LD1/v$b;

    .line 37
    .line 38
    invoke-direct {v2}, LD1/v$b;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, v1}, LD1/v$b;->r0(LD1/H;)LD1/v$b;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v1}, LD1/v$b;->P()LD1/v;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-interface {v0, v1}, Lh2/O;->e(LD1/v;)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, LB2/n;->z:Lh2/r;

    .line 53
    .line 54
    invoke-interface {v0}, Lh2/r;->r()V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, LB2/n;->z:Lh2/r;

    .line 58
    .line 59
    new-instance v1, Lh2/J$b;

    .line 60
    .line 61
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    invoke-direct {v1, v2, v3}, Lh2/J$b;-><init>(J)V

    .line 67
    .line 68
    .line 69
    invoke-interface {v0, v1}, Lh2/r;->g(Lh2/J;)V

    .line 70
    .line 71
    .line 72
    :cond_1
    return-void
.end method

.method private static F(LG1/H;)I
    .locals 1

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LG1/H;->b0(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LG1/H;->v()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-static {v0}, LB2/n;->q(I)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x4

    .line 18
    invoke-virtual {p0, v0}, LG1/H;->c0(I)V

    .line 19
    .line 20
    .line 21
    :cond_1
    invoke-virtual {p0}, LG1/H;->a()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-lez v0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0}, LG1/H;->v()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-static {v0}, LB2/n;->q(I)I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    return v0

    .line 38
    :cond_2
    const/4 p0, 0x0

    .line 39
    return p0
.end method

.method private G(LH1/e$b;)V
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const v2, 0x6d657461

    .line 6
    .line 7
    .line 8
    invoke-virtual {v1, v2}, LH1/e$b;->d(I)LH1/e$b;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    new-instance v3, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    const/4 v9, 0x1

    .line 18
    if-eqz v2, :cond_2

    .line 19
    .line 20
    invoke-static {v2}, LB2/b;->u(LH1/e$b;)LD1/H;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    iget-boolean v4, v0, LB2/n;->x:Z

    .line 25
    .line 26
    if-eqz v4, :cond_1

    .line 27
    .line 28
    invoke-static {v2}, LG1/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    invoke-direct {v0, v2}, LB2/n;->B(LD1/H;)V

    .line 32
    .line 33
    .line 34
    invoke-direct {v0, v2}, LB2/n;->v(LD1/H;)Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    :cond_0
    move-object v11, v2

    .line 39
    move-object v12, v3

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-direct {v0, v2}, LB2/n;->O(LD1/H;)Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-eqz v4, :cond_0

    .line 46
    .line 47
    iput-boolean v9, v0, LB2/n;->v:Z

    .line 48
    .line 49
    return-void

    .line 50
    :cond_2
    move-object v12, v3

    .line 51
    const/4 v11, 0x0

    .line 52
    :goto_0
    new-instance v13, Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 55
    .line 56
    .line 57
    iget v2, v0, LB2/n;->E:I

    .line 58
    .line 59
    const/4 v14, 0x0

    .line 60
    if-ne v2, v9, :cond_3

    .line 61
    .line 62
    move v7, v9

    .line 63
    goto :goto_1

    .line 64
    :cond_3
    move v7, v14

    .line 65
    :goto_1
    new-instance v2, Lh2/B;

    .line 66
    .line 67
    invoke-direct {v2}, Lh2/B;-><init>()V

    .line 68
    .line 69
    .line 70
    const v3, 0x75647461

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1, v3}, LH1/e$b;->e(I)LH1/e$c;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    if-eqz v3, :cond_4

    .line 78
    .line 79
    invoke-static {v3}, LB2/b;->I(LH1/e$c;)LD1/H;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    invoke-virtual {v2, v3}, Lh2/B;->c(LD1/H;)Z

    .line 84
    .line 85
    .line 86
    move-object v15, v3

    .line 87
    goto :goto_2

    .line 88
    :cond_4
    const/4 v15, 0x0

    .line 89
    :goto_2
    new-instance v3, LD1/H;

    .line 90
    .line 91
    const v4, 0x6d766864

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1, v4}, LH1/e$b;->e(I)LH1/e$c;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    invoke-static {v4}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    check-cast v4, LH1/e$c;

    .line 103
    .line 104
    iget-object v4, v4, LH1/e$c;->b:LG1/H;

    .line 105
    .line 106
    invoke-static {v4}, LB2/b;->w(LG1/H;)LH1/g;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    new-array v5, v9, [LD1/H$a;

    .line 111
    .line 112
    aput-object v4, v5, v14

    .line 113
    .line 114
    invoke-direct {v3, v5}, LD1/H;-><init>([LD1/H$a;)V

    .line 115
    .line 116
    .line 117
    iget v4, v0, LB2/n;->b:I

    .line 118
    .line 119
    and-int/2addr v4, v9

    .line 120
    if-eqz v4, :cond_5

    .line 121
    .line 122
    move v6, v9

    .line 123
    goto :goto_3

    .line 124
    :cond_5
    move v6, v14

    .line 125
    :goto_3
    new-instance v8, LB2/l;

    .line 126
    .line 127
    invoke-direct {v8}, LB2/l;-><init>()V

    .line 128
    .line 129
    .line 130
    move-object v5, v3

    .line 131
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    move-object/from16 v16, v5

    .line 137
    .line 138
    const/4 v5, 0x0

    .line 139
    move-object/from16 v9, v16

    .line 140
    .line 141
    invoke-static/range {v1 .. v8}, LB2/b;->H(LH1/e$b;Lh2/B;JLD1/p;ZZLa8/e;)Ljava/util/List;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    iget-boolean v3, v0, LB2/n;->x:Z

    .line 146
    .line 147
    if-eqz v3, :cond_7

    .line 148
    .line 149
    invoke-interface {v12}, Ljava/util/List;->size()I

    .line 150
    .line 151
    .line 152
    move-result v3

    .line 153
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 154
    .line 155
    .line 156
    move-result v4

    .line 157
    if-ne v3, v4, :cond_6

    .line 158
    .line 159
    const/4 v3, 0x1

    .line 160
    goto :goto_4

    .line 161
    :cond_6
    move v3, v14

    .line 162
    :goto_4
    sget-object v4, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 163
    .line 164
    invoke-interface {v12}, Ljava/util/List;->size()I

    .line 165
    .line 166
    .line 167
    move-result v5

    .line 168
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 169
    .line 170
    .line 171
    move-result-object v5

    .line 172
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 173
    .line 174
    .line 175
    move-result v6

    .line 176
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 177
    .line 178
    .line 179
    move-result-object v6

    .line 180
    filled-new-array {v5, v6}, [Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v5

    .line 184
    const-string v6, "The number of auxiliary track types from metadata (%d) is not same as the number of auxiliary tracks (%d)"

    .line 185
    .line 186
    invoke-static {v4, v6, v5}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    invoke-static {v3, v4}, LG1/a;->h(ZLjava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    :cond_7
    invoke-static {v1}, LB2/k;->b(Ljava/util/List;)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v3

    .line 197
    move v7, v14

    .line 198
    move v10, v7

    .line 199
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    const/4 v8, -0x1

    .line 205
    const-wide v17, -0x7fffffffffffffffL    # -4.9E-324

    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    :goto_5
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 211
    .line 212
    .line 213
    move-result v14

    .line 214
    if-ge v7, v14, :cond_11

    .line 215
    .line 216
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v14

    .line 220
    check-cast v14, LB2/w;

    .line 221
    .line 222
    iget v6, v14, LB2/w;->b:I

    .line 223
    .line 224
    if-nez v6, :cond_8

    .line 225
    .line 226
    move-object/from16 v19, v1

    .line 227
    .line 228
    move-object/from16 v23, v2

    .line 229
    .line 230
    move-object v2, v3

    .line 231
    move-object v3, v11

    .line 232
    move-object v6, v13

    .line 233
    const/4 v14, -0x1

    .line 234
    goto/16 :goto_a

    .line 235
    .line 236
    :cond_8
    iget-object v6, v14, LB2/w;->a:LB2/t;

    .line 237
    .line 238
    move-object/from16 v19, v1

    .line 239
    .line 240
    new-instance v1, LB2/n$a;

    .line 241
    .line 242
    move-object/from16 v20, v13

    .line 243
    .line 244
    iget-object v13, v0, LB2/n;->z:Lh2/r;

    .line 245
    .line 246
    add-int/lit8 v21, v10, 0x1

    .line 247
    .line 248
    move-object/from16 v22, v3

    .line 249
    .line 250
    iget v3, v6, LB2/t;->b:I

    .line 251
    .line 252
    invoke-interface {v13, v10, v3}, Lh2/r;->f(II)Lh2/O;

    .line 253
    .line 254
    .line 255
    move-result-object v3

    .line 256
    invoke-direct {v1, v6, v14, v3}, LB2/n$a;-><init>(LB2/t;LB2/w;Lh2/O;)V

    .line 257
    .line 258
    .line 259
    move-object v3, v11

    .line 260
    iget-wide v10, v6, LB2/t;->e:J

    .line 261
    .line 262
    cmp-long v13, v10, v17

    .line 263
    .line 264
    if-eqz v13, :cond_9

    .line 265
    .line 266
    goto :goto_6

    .line 267
    :cond_9
    iget-wide v10, v14, LB2/w;->h:J

    .line 268
    .line 269
    :goto_6
    iget-object v13, v1, LB2/n$a;->c:Lh2/O;

    .line 270
    .line 271
    invoke-interface {v13, v10, v11}, Lh2/O;->f(J)V

    .line 272
    .line 273
    .line 274
    invoke-static {v4, v5, v10, v11}, Ljava/lang/Math;->max(JJ)J

    .line 275
    .line 276
    .line 277
    move-result-wide v4

    .line 278
    iget-object v10, v6, LB2/t;->g:LD1/v;

    .line 279
    .line 280
    iget-object v10, v10, LD1/v;->o:Ljava/lang/String;

    .line 281
    .line 282
    const-string v11, "audio/true-hd"

    .line 283
    .line 284
    invoke-virtual {v11, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 285
    .line 286
    .line 287
    move-result v10

    .line 288
    if-eqz v10, :cond_a

    .line 289
    .line 290
    iget v10, v14, LB2/w;->e:I

    .line 291
    .line 292
    mul-int/lit8 v10, v10, 0x10

    .line 293
    .line 294
    goto :goto_7

    .line 295
    :cond_a
    iget v10, v14, LB2/w;->e:I

    .line 296
    .line 297
    add-int/lit8 v10, v10, 0x1e

    .line 298
    .line 299
    :goto_7
    iget-object v11, v6, LB2/t;->g:LD1/v;

    .line 300
    .line 301
    invoke-virtual {v11}, LD1/v;->b()LD1/v$b;

    .line 302
    .line 303
    .line 304
    move-result-object v11

    .line 305
    invoke-virtual {v11, v10}, LD1/v$b;->o0(I)LD1/v$b;

    .line 306
    .line 307
    .line 308
    iget v10, v6, LB2/t;->b:I

    .line 309
    .line 310
    const/4 v13, 0x2

    .line 311
    if-ne v10, v13, :cond_e

    .line 312
    .line 313
    iget-object v10, v6, LB2/t;->g:LD1/v;

    .line 314
    .line 315
    iget v10, v10, LD1/v;->f:I

    .line 316
    .line 317
    iget v14, v0, LB2/n;->b:I

    .line 318
    .line 319
    and-int/lit8 v14, v14, 0x8

    .line 320
    .line 321
    if-eqz v14, :cond_c

    .line 322
    .line 323
    const/4 v14, -0x1

    .line 324
    if-ne v8, v14, :cond_b

    .line 325
    .line 326
    const/4 v14, 0x1

    .line 327
    goto :goto_8

    .line 328
    :cond_b
    move v14, v13

    .line 329
    :goto_8
    or-int/2addr v10, v14

    .line 330
    :cond_c
    iget-boolean v14, v0, LB2/n;->x:Z

    .line 331
    .line 332
    if-eqz v14, :cond_d

    .line 333
    .line 334
    const v14, 0x8000

    .line 335
    .line 336
    .line 337
    or-int/2addr v10, v14

    .line 338
    invoke-interface {v12, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object v14

    .line 342
    check-cast v14, Ljava/lang/Integer;

    .line 343
    .line 344
    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    .line 345
    .line 346
    .line 347
    move-result v14

    .line 348
    invoke-virtual {v11, v14}, LD1/v$b;->R(I)LD1/v$b;

    .line 349
    .line 350
    .line 351
    :cond_d
    invoke-virtual {v11, v10}, LD1/v$b;->w0(I)LD1/v$b;

    .line 352
    .line 353
    .line 354
    :cond_e
    iget v10, v6, LB2/t;->b:I

    .line 355
    .line 356
    invoke-static {v10, v2, v11}, LB2/j;->l(ILh2/B;LD1/v$b;)V

    .line 357
    .line 358
    .line 359
    iget v10, v6, LB2/t;->b:I

    .line 360
    .line 361
    iget-object v14, v6, LB2/t;->g:LD1/v;

    .line 362
    .line 363
    iget-object v14, v14, LD1/v;->l:LD1/H;

    .line 364
    .line 365
    iget-object v13, v0, LB2/n;->i:Ljava/util/List;

    .line 366
    .line 367
    invoke-interface {v13}, Ljava/util/List;->isEmpty()Z

    .line 368
    .line 369
    .line 370
    move-result v13

    .line 371
    if-eqz v13, :cond_f

    .line 372
    .line 373
    move-object/from16 v23, v2

    .line 374
    .line 375
    const/4 v13, 0x0

    .line 376
    goto :goto_9

    .line 377
    :cond_f
    new-instance v13, LD1/H;

    .line 378
    .line 379
    move-object/from16 v23, v2

    .line 380
    .line 381
    iget-object v2, v0, LB2/n;->i:Ljava/util/List;

    .line 382
    .line 383
    invoke-direct {v13, v2}, LD1/H;-><init>(Ljava/util/List;)V

    .line 384
    .line 385
    .line 386
    :goto_9
    filled-new-array {v13, v15, v9}, [LD1/H;

    .line 387
    .line 388
    .line 389
    move-result-object v2

    .line 390
    invoke-static {v10, v3, v11, v14, v2}, LB2/j;->m(ILD1/H;LD1/v$b;LD1/H;[LD1/H;)V

    .line 391
    .line 392
    .line 393
    move-object/from16 v2, v22

    .line 394
    .line 395
    invoke-virtual {v11, v2}, LD1/v$b;->W(Ljava/lang/String;)LD1/v$b;

    .line 396
    .line 397
    .line 398
    iget-object v10, v1, LB2/n$a;->c:Lh2/O;

    .line 399
    .line 400
    invoke-virtual {v11}, LD1/v$b;->P()LD1/v;

    .line 401
    .line 402
    .line 403
    move-result-object v11

    .line 404
    invoke-interface {v10, v11}, Lh2/O;->e(LD1/v;)V

    .line 405
    .line 406
    .line 407
    iget v6, v6, LB2/t;->b:I

    .line 408
    .line 409
    const/4 v10, 0x2

    .line 410
    const/4 v14, -0x1

    .line 411
    if-ne v6, v10, :cond_10

    .line 412
    .line 413
    if-ne v8, v14, :cond_10

    .line 414
    .line 415
    invoke-interface/range {v20 .. v20}, Ljava/util/List;->size()I

    .line 416
    .line 417
    .line 418
    move-result v8

    .line 419
    :cond_10
    move-object/from16 v6, v20

    .line 420
    .line 421
    invoke-interface {v6, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 422
    .line 423
    .line 424
    move/from16 v10, v21

    .line 425
    .line 426
    :goto_a
    add-int/lit8 v7, v7, 0x1

    .line 427
    .line 428
    move-object v11, v3

    .line 429
    move-object v13, v6

    .line 430
    move-object/from16 v1, v19

    .line 431
    .line 432
    move-object v3, v2

    .line 433
    move-object/from16 v2, v23

    .line 434
    .line 435
    goto/16 :goto_5

    .line 436
    .line 437
    :cond_11
    move-object v6, v13

    .line 438
    iput v8, v0, LB2/n;->C:I

    .line 439
    .line 440
    iput-wide v4, v0, LB2/n;->D:J

    .line 441
    .line 442
    const/4 v1, 0x0

    .line 443
    new-array v1, v1, [LB2/n$a;

    .line 444
    .line 445
    invoke-interface {v6, v1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 446
    .line 447
    .line 448
    move-result-object v1

    .line 449
    check-cast v1, [LB2/n$a;

    .line 450
    .line 451
    iput-object v1, v0, LB2/n;->A:[LB2/n$a;

    .line 452
    .line 453
    invoke-static {v1}, LB2/n;->r([LB2/n$a;)[[J

    .line 454
    .line 455
    .line 456
    move-result-object v1

    .line 457
    iput-object v1, v0, LB2/n;->B:[[J

    .line 458
    .line 459
    iget-object v1, v0, LB2/n;->z:Lh2/r;

    .line 460
    .line 461
    invoke-interface {v1}, Lh2/r;->r()V

    .line 462
    .line 463
    .line 464
    iget-object v1, v0, LB2/n;->z:Lh2/r;

    .line 465
    .line 466
    invoke-interface {v1, v0}, Lh2/r;->g(Lh2/J;)V

    .line 467
    .line 468
    .line 469
    return-void
.end method

.method private H(J)V
    .locals 13

    .line 1
    iget v0, p0, LB2/n;->l:I

    .line 2
    .line 3
    const v1, 0x6d707664

    .line 4
    .line 5
    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    new-instance v2, Lw2/a;

    .line 9
    .line 10
    iget v0, p0, LB2/n;->n:I

    .line 11
    .line 12
    int-to-long v3, v0

    .line 13
    add-long v9, p1, v3

    .line 14
    .line 15
    iget-wide v3, p0, LB2/n;->m:J

    .line 16
    .line 17
    int-to-long v0, v0

    .line 18
    sub-long v11, v3, v0

    .line 19
    .line 20
    const-wide/16 v3, 0x0

    .line 21
    .line 22
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    move-wide v5, p1

    .line 28
    invoke-direct/range {v2 .. v12}, Lw2/a;-><init>(JJJJJ)V

    .line 29
    .line 30
    .line 31
    iput-object v2, p0, LB2/n;->F:Lw2/a;

    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method private I(Lh2/q;)Z
    .locals 8

    .line 1
    iget v0, p0, LB2/n;->n:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/16 v2, 0x8

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, LB2/n;->f:LG1/H;

    .line 10
    .line 11
    invoke-virtual {v0}, LG1/H;->f()[B

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {p1, v0, v3, v2, v1}, Lh2/q;->e([BIIZ)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    invoke-direct {p0}, LB2/n;->E()V

    .line 22
    .line 23
    .line 24
    return v3

    .line 25
    :cond_0
    iput v2, p0, LB2/n;->n:I

    .line 26
    .line 27
    iget-object v0, p0, LB2/n;->f:LG1/H;

    .line 28
    .line 29
    invoke-virtual {v0, v3}, LG1/H;->b0(I)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, LB2/n;->f:LG1/H;

    .line 33
    .line 34
    invoke-virtual {v0}, LG1/H;->O()J

    .line 35
    .line 36
    .line 37
    move-result-wide v4

    .line 38
    iput-wide v4, p0, LB2/n;->m:J

    .line 39
    .line 40
    iget-object v0, p0, LB2/n;->f:LG1/H;

    .line 41
    .line 42
    invoke-virtual {v0}, LG1/H;->v()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    iput v0, p0, LB2/n;->l:I

    .line 47
    .line 48
    :cond_1
    iget-wide v4, p0, LB2/n;->m:J

    .line 49
    .line 50
    const-wide/16 v6, 0x1

    .line 51
    .line 52
    cmp-long v0, v4, v6

    .line 53
    .line 54
    if-nez v0, :cond_2

    .line 55
    .line 56
    iget-object v0, p0, LB2/n;->f:LG1/H;

    .line 57
    .line 58
    invoke-virtual {v0}, LG1/H;->f()[B

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-interface {p1, v0, v2, v2}, Lh2/q;->readFully([BII)V

    .line 63
    .line 64
    .line 65
    iget v0, p0, LB2/n;->n:I

    .line 66
    .line 67
    add-int/2addr v0, v2

    .line 68
    iput v0, p0, LB2/n;->n:I

    .line 69
    .line 70
    iget-object v0, p0, LB2/n;->f:LG1/H;

    .line 71
    .line 72
    invoke-virtual {v0}, LG1/H;->T()J

    .line 73
    .line 74
    .line 75
    move-result-wide v4

    .line 76
    iput-wide v4, p0, LB2/n;->m:J

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_2
    const-wide/16 v6, 0x0

    .line 80
    .line 81
    cmp-long v0, v4, v6

    .line 82
    .line 83
    if-nez v0, :cond_4

    .line 84
    .line 85
    invoke-interface {p1}, Lh2/q;->getLength()J

    .line 86
    .line 87
    .line 88
    move-result-wide v4

    .line 89
    const-wide/16 v6, -0x1

    .line 90
    .line 91
    cmp-long v0, v4, v6

    .line 92
    .line 93
    if-nez v0, :cond_3

    .line 94
    .line 95
    iget-object v0, p0, LB2/n;->g:Ljava/util/ArrayDeque;

    .line 96
    .line 97
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    check-cast v0, LH1/e$b;

    .line 102
    .line 103
    if-eqz v0, :cond_3

    .line 104
    .line 105
    iget-wide v4, v0, LH1/e$b;->b:J

    .line 106
    .line 107
    :cond_3
    cmp-long v0, v4, v6

    .line 108
    .line 109
    if-eqz v0, :cond_4

    .line 110
    .line 111
    invoke-interface {p1}, Lh2/q;->getPosition()J

    .line 112
    .line 113
    .line 114
    move-result-wide v6

    .line 115
    sub-long/2addr v4, v6

    .line 116
    iget v0, p0, LB2/n;->n:I

    .line 117
    .line 118
    int-to-long v6, v0

    .line 119
    add-long/2addr v4, v6

    .line 120
    iput-wide v4, p0, LB2/n;->m:J

    .line 121
    .line 122
    :cond_4
    :goto_0
    iget-wide v4, p0, LB2/n;->m:J

    .line 123
    .line 124
    iget v0, p0, LB2/n;->n:I

    .line 125
    .line 126
    int-to-long v6, v0

    .line 127
    cmp-long v0, v4, v6

    .line 128
    .line 129
    if-ltz v0, :cond_b

    .line 130
    .line 131
    iget v0, p0, LB2/n;->l:I

    .line 132
    .line 133
    invoke-static {v0}, LB2/n;->M(I)Z

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-eqz v0, :cond_7

    .line 138
    .line 139
    invoke-interface {p1}, Lh2/q;->getPosition()J

    .line 140
    .line 141
    .line 142
    move-result-wide v2

    .line 143
    iget-wide v4, p0, LB2/n;->m:J

    .line 144
    .line 145
    add-long/2addr v2, v4

    .line 146
    iget v0, p0, LB2/n;->n:I

    .line 147
    .line 148
    int-to-long v6, v0

    .line 149
    sub-long/2addr v2, v6

    .line 150
    int-to-long v6, v0

    .line 151
    cmp-long v0, v4, v6

    .line 152
    .line 153
    if-eqz v0, :cond_5

    .line 154
    .line 155
    iget v0, p0, LB2/n;->l:I

    .line 156
    .line 157
    const v4, 0x6d657461

    .line 158
    .line 159
    .line 160
    if-ne v0, v4, :cond_5

    .line 161
    .line 162
    invoke-direct {p0, p1}, LB2/n;->C(Lh2/q;)V

    .line 163
    .line 164
    .line 165
    :cond_5
    iget-object p1, p0, LB2/n;->g:Ljava/util/ArrayDeque;

    .line 166
    .line 167
    new-instance v0, LH1/e$b;

    .line 168
    .line 169
    iget v4, p0, LB2/n;->l:I

    .line 170
    .line 171
    invoke-direct {v0, v4, v2, v3}, LH1/e$b;-><init>(IJ)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {p1, v0}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    iget-wide v4, p0, LB2/n;->m:J

    .line 178
    .line 179
    iget p1, p0, LB2/n;->n:I

    .line 180
    .line 181
    int-to-long v6, p1

    .line 182
    cmp-long p1, v4, v6

    .line 183
    .line 184
    if-nez p1, :cond_6

    .line 185
    .line 186
    invoke-direct {p0, v2, v3}, LB2/n;->D(J)V

    .line 187
    .line 188
    .line 189
    goto :goto_3

    .line 190
    :cond_6
    invoke-direct {p0}, LB2/n;->u()V

    .line 191
    .line 192
    .line 193
    goto :goto_3

    .line 194
    :cond_7
    iget v0, p0, LB2/n;->l:I

    .line 195
    .line 196
    invoke-static {v0}, LB2/n;->N(I)Z

    .line 197
    .line 198
    .line 199
    move-result v0

    .line 200
    if-eqz v0, :cond_a

    .line 201
    .line 202
    iget p1, p0, LB2/n;->n:I

    .line 203
    .line 204
    if-ne p1, v2, :cond_8

    .line 205
    .line 206
    move p1, v1

    .line 207
    goto :goto_1

    .line 208
    :cond_8
    move p1, v3

    .line 209
    :goto_1
    invoke-static {p1}, LG1/a;->g(Z)V

    .line 210
    .line 211
    .line 212
    iget-wide v4, p0, LB2/n;->m:J

    .line 213
    .line 214
    const-wide/32 v6, 0x7fffffff

    .line 215
    .line 216
    .line 217
    cmp-long p1, v4, v6

    .line 218
    .line 219
    if-gtz p1, :cond_9

    .line 220
    .line 221
    move p1, v1

    .line 222
    goto :goto_2

    .line 223
    :cond_9
    move p1, v3

    .line 224
    :goto_2
    invoke-static {p1}, LG1/a;->g(Z)V

    .line 225
    .line 226
    .line 227
    new-instance p1, LG1/H;

    .line 228
    .line 229
    iget-wide v4, p0, LB2/n;->m:J

    .line 230
    .line 231
    long-to-int v0, v4

    .line 232
    invoke-direct {p1, v0}, LG1/H;-><init>(I)V

    .line 233
    .line 234
    .line 235
    iget-object v0, p0, LB2/n;->f:LG1/H;

    .line 236
    .line 237
    invoke-virtual {v0}, LG1/H;->f()[B

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    invoke-virtual {p1}, LG1/H;->f()[B

    .line 242
    .line 243
    .line 244
    move-result-object v4

    .line 245
    invoke-static {v0, v3, v4, v3, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 246
    .line 247
    .line 248
    iput-object p1, p0, LB2/n;->o:LG1/H;

    .line 249
    .line 250
    iput v1, p0, LB2/n;->k:I

    .line 251
    .line 252
    goto :goto_3

    .line 253
    :cond_a
    invoke-interface {p1}, Lh2/q;->getPosition()J

    .line 254
    .line 255
    .line 256
    move-result-wide v2

    .line 257
    iget p1, p0, LB2/n;->n:I

    .line 258
    .line 259
    int-to-long v4, p1

    .line 260
    sub-long/2addr v2, v4

    .line 261
    invoke-direct {p0, v2, v3}, LB2/n;->H(J)V

    .line 262
    .line 263
    .line 264
    const/4 p1, 0x0

    .line 265
    iput-object p1, p0, LB2/n;->o:LG1/H;

    .line 266
    .line 267
    iput v1, p0, LB2/n;->k:I

    .line 268
    .line 269
    :goto_3
    return v1

    .line 270
    :cond_b
    const-string p1, "Atom size less than header length (unsupported)."

    .line 271
    .line 272
    invoke-static {p1}, LD1/J;->d(Ljava/lang/String;)LD1/J;

    .line 273
    .line 274
    .line 275
    move-result-object p1

    .line 276
    throw p1
.end method

.method private J(Lh2/q;Lh2/I;)Z
    .locals 9

    .line 1
    iget-wide v0, p0, LB2/n;->m:J

    .line 2
    .line 3
    iget v2, p0, LB2/n;->n:I

    .line 4
    .line 5
    int-to-long v2, v2

    .line 6
    sub-long/2addr v0, v2

    .line 7
    invoke-interface {p1}, Lh2/q;->getPosition()J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    add-long/2addr v2, v0

    .line 12
    iget-object v4, p0, LB2/n;->o:LG1/H;

    .line 13
    .line 14
    const/4 v5, 0x1

    .line 15
    const/4 v6, 0x0

    .line 16
    if-eqz v4, :cond_1

    .line 17
    .line 18
    invoke-virtual {v4}, LG1/H;->f()[B

    .line 19
    .line 20
    .line 21
    move-result-object v7

    .line 22
    iget v8, p0, LB2/n;->n:I

    .line 23
    .line 24
    long-to-int v0, v0

    .line 25
    invoke-interface {p1, v7, v8, v0}, Lh2/q;->readFully([BII)V

    .line 26
    .line 27
    .line 28
    iget p1, p0, LB2/n;->l:I

    .line 29
    .line 30
    const v0, 0x66747970

    .line 31
    .line 32
    .line 33
    if-ne p1, v0, :cond_0

    .line 34
    .line 35
    iput-boolean v5, p0, LB2/n;->u:Z

    .line 36
    .line 37
    invoke-static {v4}, LB2/n;->F(LG1/H;)I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    iput p1, p0, LB2/n;->E:I

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    iget-object p1, p0, LB2/n;->g:Ljava/util/ArrayDeque;

    .line 45
    .line 46
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-nez p1, :cond_3

    .line 51
    .line 52
    iget-object p1, p0, LB2/n;->g:Ljava/util/ArrayDeque;

    .line 53
    .line 54
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    check-cast p1, LH1/e$b;

    .line 59
    .line 60
    new-instance v0, LH1/e$c;

    .line 61
    .line 62
    iget v1, p0, LB2/n;->l:I

    .line 63
    .line 64
    invoke-direct {v0, v1, v4}, LH1/e$c;-><init>(ILG1/H;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, v0}, LH1/e$b;->c(LH1/e$c;)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    iget-boolean v4, p0, LB2/n;->u:Z

    .line 72
    .line 73
    if-nez v4, :cond_2

    .line 74
    .line 75
    iget v4, p0, LB2/n;->l:I

    .line 76
    .line 77
    const v7, 0x6d646174

    .line 78
    .line 79
    .line 80
    if-ne v4, v7, :cond_2

    .line 81
    .line 82
    iput v5, p0, LB2/n;->E:I

    .line 83
    .line 84
    :cond_2
    const-wide/32 v7, 0x40000

    .line 85
    .line 86
    .line 87
    cmp-long v4, v0, v7

    .line 88
    .line 89
    if-gez v4, :cond_4

    .line 90
    .line 91
    long-to-int v0, v0

    .line 92
    invoke-interface {p1, v0}, Lh2/q;->m(I)V

    .line 93
    .line 94
    .line 95
    :cond_3
    :goto_0
    move p1, v6

    .line 96
    goto :goto_1

    .line 97
    :cond_4
    invoke-interface {p1}, Lh2/q;->getPosition()J

    .line 98
    .line 99
    .line 100
    move-result-wide v7

    .line 101
    add-long/2addr v7, v0

    .line 102
    iput-wide v7, p2, Lh2/I;->a:J

    .line 103
    .line 104
    move p1, v5

    .line 105
    :goto_1
    invoke-direct {p0, v2, v3}, LB2/n;->D(J)V

    .line 106
    .line 107
    .line 108
    iget-boolean v0, p0, LB2/n;->v:Z

    .line 109
    .line 110
    if-eqz v0, :cond_5

    .line 111
    .line 112
    iput-boolean v5, p0, LB2/n;->x:Z

    .line 113
    .line 114
    iget-wide v0, p0, LB2/n;->w:J

    .line 115
    .line 116
    iput-wide v0, p2, Lh2/I;->a:J

    .line 117
    .line 118
    iput-boolean v6, p0, LB2/n;->v:Z

    .line 119
    .line 120
    move p1, v5

    .line 121
    :cond_5
    if-eqz p1, :cond_6

    .line 122
    .line 123
    iget p1, p0, LB2/n;->k:I

    .line 124
    .line 125
    const/4 p2, 0x2

    .line 126
    if-eq p1, p2, :cond_6

    .line 127
    .line 128
    return v5

    .line 129
    :cond_6
    return v6
.end method

.method private K(Lh2/q;Lh2/I;)I
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-interface {v1}, Lh2/q;->getPosition()J

    .line 6
    .line 7
    .line 8
    move-result-wide v2

    .line 9
    iget v4, v0, LB2/n;->p:I

    .line 10
    .line 11
    const/4 v5, -0x1

    .line 12
    if-ne v4, v5, :cond_0

    .line 13
    .line 14
    invoke-direct {v0, v2, v3}, LB2/n;->z(J)I

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    iput v4, v0, LB2/n;->p:I

    .line 19
    .line 20
    if-ne v4, v5, :cond_0

    .line 21
    .line 22
    return v5

    .line 23
    :cond_0
    iget-object v4, v0, LB2/n;->A:[LB2/n$a;

    .line 24
    .line 25
    iget v6, v0, LB2/n;->p:I

    .line 26
    .line 27
    aget-object v4, v4, v6

    .line 28
    .line 29
    iget-object v6, v4, LB2/n$a;->c:Lh2/O;

    .line 30
    .line 31
    iget v14, v4, LB2/n$a;->e:I

    .line 32
    .line 33
    iget-object v7, v4, LB2/n$a;->b:LB2/w;

    .line 34
    .line 35
    iget-object v8, v7, LB2/w;->c:[J

    .line 36
    .line 37
    aget-wide v9, v8, v14

    .line 38
    .line 39
    iget-wide v11, v0, LB2/n;->y:J

    .line 40
    .line 41
    add-long/2addr v9, v11

    .line 42
    iget-object v7, v7, LB2/w;->d:[I

    .line 43
    .line 44
    aget v7, v7, v14

    .line 45
    .line 46
    iget-object v8, v4, LB2/n$a;->d:Lh2/P;

    .line 47
    .line 48
    sub-long v2, v9, v2

    .line 49
    .line 50
    iget v11, v0, LB2/n;->q:I

    .line 51
    .line 52
    int-to-long v11, v11

    .line 53
    add-long/2addr v2, v11

    .line 54
    const-wide/16 v11, 0x0

    .line 55
    .line 56
    cmp-long v11, v2, v11

    .line 57
    .line 58
    const/4 v15, 0x1

    .line 59
    if-ltz v11, :cond_1

    .line 60
    .line 61
    const-wide/32 v11, 0x40000

    .line 62
    .line 63
    .line 64
    cmp-long v11, v2, v11

    .line 65
    .line 66
    if-ltz v11, :cond_2

    .line 67
    .line 68
    :cond_1
    move-object/from16 v1, p2

    .line 69
    .line 70
    goto/16 :goto_6

    .line 71
    .line 72
    :cond_2
    iget-object v9, v4, LB2/n$a;->a:LB2/t;

    .line 73
    .line 74
    iget v9, v9, LB2/t;->h:I

    .line 75
    .line 76
    if-ne v9, v15, :cond_3

    .line 77
    .line 78
    const-wide/16 v9, 0x8

    .line 79
    .line 80
    add-long/2addr v2, v9

    .line 81
    add-int/lit8 v7, v7, -0x8

    .line 82
    .line 83
    :cond_3
    long-to-int v2, v2

    .line 84
    invoke-interface {v1, v2}, Lh2/q;->m(I)V

    .line 85
    .line 86
    .line 87
    iget-object v2, v4, LB2/n$a;->a:LB2/t;

    .line 88
    .line 89
    iget-object v2, v2, LB2/t;->g:LD1/v;

    .line 90
    .line 91
    invoke-direct {v0, v2}, LB2/n;->s(LD1/v;)Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    if-nez v2, :cond_4

    .line 96
    .line 97
    iput-boolean v15, v0, LB2/n;->t:Z

    .line 98
    .line 99
    :cond_4
    iget-object v2, v4, LB2/n$a;->a:LB2/t;

    .line 100
    .line 101
    iget v3, v2, LB2/t;->k:I

    .line 102
    .line 103
    const/4 v10, 0x0

    .line 104
    if-eqz v3, :cond_b

    .line 105
    .line 106
    iget-object v2, v0, LB2/n;->d:LG1/H;

    .line 107
    .line 108
    invoke-virtual {v2}, LG1/H;->f()[B

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    aput-byte v10, v2, v10

    .line 113
    .line 114
    aput-byte v10, v2, v15

    .line 115
    .line 116
    const/4 v3, 0x2

    .line 117
    aput-byte v10, v2, v3

    .line 118
    .line 119
    iget-object v3, v4, LB2/n$a;->a:LB2/t;

    .line 120
    .line 121
    iget v3, v3, LB2/t;->k:I

    .line 122
    .line 123
    const/4 v11, 0x4

    .line 124
    rsub-int/lit8 v3, v3, 0x4

    .line 125
    .line 126
    add-int/2addr v7, v3

    .line 127
    :goto_0
    iget v12, v0, LB2/n;->r:I

    .line 128
    .line 129
    if-ge v12, v7, :cond_9

    .line 130
    .line 131
    iget v12, v0, LB2/n;->s:I

    .line 132
    .line 133
    if-nez v12, :cond_8

    .line 134
    .line 135
    iget-object v12, v4, LB2/n$a;->a:LB2/t;

    .line 136
    .line 137
    iget v13, v12, LB2/t;->k:I

    .line 138
    .line 139
    iget-boolean v5, v0, LB2/n;->t:Z

    .line 140
    .line 141
    if-nez v5, :cond_5

    .line 142
    .line 143
    iget-object v5, v12, LB2/t;->g:LD1/v;

    .line 144
    .line 145
    invoke-static {v5}, LH1/h;->o(LD1/v;)I

    .line 146
    .line 147
    .line 148
    move-result v5

    .line 149
    add-int/2addr v5, v13

    .line 150
    iget-object v12, v4, LB2/n$a;->b:LB2/w;

    .line 151
    .line 152
    iget-object v12, v12, LB2/w;->d:[I

    .line 153
    .line 154
    aget v12, v12, v14

    .line 155
    .line 156
    iget v9, v0, LB2/n;->q:I

    .line 157
    .line 158
    sub-int/2addr v12, v9

    .line 159
    if-gt v5, v12, :cond_5

    .line 160
    .line 161
    iget-object v5, v4, LB2/n$a;->a:LB2/t;

    .line 162
    .line 163
    iget-object v5, v5, LB2/t;->g:LD1/v;

    .line 164
    .line 165
    invoke-static {v5}, LH1/h;->o(LD1/v;)I

    .line 166
    .line 167
    .line 168
    move-result v5

    .line 169
    iget-object v9, v4, LB2/n$a;->a:LB2/t;

    .line 170
    .line 171
    iget v9, v9, LB2/t;->k:I

    .line 172
    .line 173
    add-int v13, v9, v5

    .line 174
    .line 175
    goto :goto_1

    .line 176
    :cond_5
    move v5, v10

    .line 177
    :goto_1
    invoke-interface {v1, v2, v3, v13}, Lh2/q;->readFully([BII)V

    .line 178
    .line 179
    .line 180
    iget v9, v0, LB2/n;->q:I

    .line 181
    .line 182
    add-int/2addr v9, v13

    .line 183
    iput v9, v0, LB2/n;->q:I

    .line 184
    .line 185
    iget-object v9, v0, LB2/n;->d:LG1/H;

    .line 186
    .line 187
    invoke-virtual {v9, v10}, LG1/H;->b0(I)V

    .line 188
    .line 189
    .line 190
    iget-object v9, v0, LB2/n;->d:LG1/H;

    .line 191
    .line 192
    invoke-virtual {v9}, LG1/H;->v()I

    .line 193
    .line 194
    .line 195
    move-result v9

    .line 196
    if-ltz v9, :cond_7

    .line 197
    .line 198
    sub-int/2addr v9, v5

    .line 199
    iput v9, v0, LB2/n;->s:I

    .line 200
    .line 201
    iget-object v9, v0, LB2/n;->c:LG1/H;

    .line 202
    .line 203
    invoke-virtual {v9, v10}, LG1/H;->b0(I)V

    .line 204
    .line 205
    .line 206
    iget-object v9, v0, LB2/n;->c:LG1/H;

    .line 207
    .line 208
    invoke-interface {v6, v9, v11}, Lh2/O;->c(LG1/H;I)V

    .line 209
    .line 210
    .line 211
    iget v9, v0, LB2/n;->r:I

    .line 212
    .line 213
    add-int/2addr v9, v11

    .line 214
    iput v9, v0, LB2/n;->r:I

    .line 215
    .line 216
    if-lez v5, :cond_6

    .line 217
    .line 218
    iget-object v9, v0, LB2/n;->d:LG1/H;

    .line 219
    .line 220
    invoke-interface {v6, v9, v5}, Lh2/O;->c(LG1/H;I)V

    .line 221
    .line 222
    .line 223
    iget v9, v0, LB2/n;->r:I

    .line 224
    .line 225
    add-int/2addr v9, v5

    .line 226
    iput v9, v0, LB2/n;->r:I

    .line 227
    .line 228
    iget-object v9, v4, LB2/n$a;->a:LB2/t;

    .line 229
    .line 230
    iget-object v9, v9, LB2/t;->g:LD1/v;

    .line 231
    .line 232
    invoke-static {v2, v11, v5, v9}, LH1/h;->k([BIILD1/v;)Z

    .line 233
    .line 234
    .line 235
    move-result v5

    .line 236
    if-eqz v5, :cond_6

    .line 237
    .line 238
    iput-boolean v15, v0, LB2/n;->t:Z

    .line 239
    .line 240
    :cond_6
    :goto_2
    const/4 v5, -0x1

    .line 241
    goto :goto_0

    .line 242
    :cond_7
    const-string v1, "Invalid NAL length"

    .line 243
    .line 244
    const/4 v5, 0x0

    .line 245
    invoke-static {v1, v5}, LD1/J;->a(Ljava/lang/String;Ljava/lang/Throwable;)LD1/J;

    .line 246
    .line 247
    .line 248
    move-result-object v1

    .line 249
    throw v1

    .line 250
    :cond_8
    const/4 v5, 0x0

    .line 251
    invoke-interface {v6, v1, v12, v10}, Lh2/O;->b(LD1/l;IZ)I

    .line 252
    .line 253
    .line 254
    move-result v9

    .line 255
    iget v12, v0, LB2/n;->q:I

    .line 256
    .line 257
    add-int/2addr v12, v9

    .line 258
    iput v12, v0, LB2/n;->q:I

    .line 259
    .line 260
    iget v12, v0, LB2/n;->r:I

    .line 261
    .line 262
    add-int/2addr v12, v9

    .line 263
    iput v12, v0, LB2/n;->r:I

    .line 264
    .line 265
    iget v12, v0, LB2/n;->s:I

    .line 266
    .line 267
    sub-int/2addr v12, v9

    .line 268
    iput v12, v0, LB2/n;->s:I

    .line 269
    .line 270
    goto :goto_2

    .line 271
    :cond_9
    const/4 v5, 0x0

    .line 272
    :cond_a
    move v11, v7

    .line 273
    goto :goto_4

    .line 274
    :cond_b
    const/4 v5, 0x0

    .line 275
    iget-object v2, v2, LB2/t;->g:LD1/v;

    .line 276
    .line 277
    iget-object v2, v2, LD1/v;->o:Ljava/lang/String;

    .line 278
    .line 279
    const-string v3, "audio/ac4"

    .line 280
    .line 281
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    move-result v2

    .line 285
    if-eqz v2, :cond_d

    .line 286
    .line 287
    iget v2, v0, LB2/n;->r:I

    .line 288
    .line 289
    if-nez v2, :cond_c

    .line 290
    .line 291
    iget-object v2, v0, LB2/n;->e:LG1/H;

    .line 292
    .line 293
    invoke-static {v7, v2}, Lh2/c;->b(ILG1/H;)V

    .line 294
    .line 295
    .line 296
    iget-object v2, v0, LB2/n;->e:LG1/H;

    .line 297
    .line 298
    const/4 v3, 0x7

    .line 299
    invoke-interface {v6, v2, v3}, Lh2/O;->c(LG1/H;I)V

    .line 300
    .line 301
    .line 302
    iget v2, v0, LB2/n;->r:I

    .line 303
    .line 304
    add-int/2addr v2, v3

    .line 305
    iput v2, v0, LB2/n;->r:I

    .line 306
    .line 307
    :cond_c
    add-int/lit8 v7, v7, 0x7

    .line 308
    .line 309
    goto :goto_3

    .line 310
    :cond_d
    if-eqz v8, :cond_e

    .line 311
    .line 312
    invoke-virtual {v8, v1}, Lh2/P;->d(Lh2/q;)V

    .line 313
    .line 314
    .line 315
    :cond_e
    :goto_3
    iget v2, v0, LB2/n;->r:I

    .line 316
    .line 317
    if-ge v2, v7, :cond_a

    .line 318
    .line 319
    sub-int v2, v7, v2

    .line 320
    .line 321
    invoke-interface {v6, v1, v2, v10}, Lh2/O;->b(LD1/l;IZ)I

    .line 322
    .line 323
    .line 324
    move-result v2

    .line 325
    iget v3, v0, LB2/n;->q:I

    .line 326
    .line 327
    add-int/2addr v3, v2

    .line 328
    iput v3, v0, LB2/n;->q:I

    .line 329
    .line 330
    iget v3, v0, LB2/n;->r:I

    .line 331
    .line 332
    add-int/2addr v3, v2

    .line 333
    iput v3, v0, LB2/n;->r:I

    .line 334
    .line 335
    iget v3, v0, LB2/n;->s:I

    .line 336
    .line 337
    sub-int/2addr v3, v2

    .line 338
    iput v3, v0, LB2/n;->s:I

    .line 339
    .line 340
    goto :goto_3

    .line 341
    :goto_4
    iget-object v1, v4, LB2/n$a;->b:LB2/w;

    .line 342
    .line 343
    iget-object v2, v1, LB2/w;->f:[J

    .line 344
    .line 345
    aget-wide v12, v2, v14

    .line 346
    .line 347
    iget-object v1, v1, LB2/w;->g:[I

    .line 348
    .line 349
    aget v1, v1, v14

    .line 350
    .line 351
    iget-boolean v2, v0, LB2/n;->t:Z

    .line 352
    .line 353
    if-nez v2, :cond_f

    .line 354
    .line 355
    const/high16 v2, 0x4000000

    .line 356
    .line 357
    or-int/2addr v1, v2

    .line 358
    :cond_f
    move v9, v1

    .line 359
    if-eqz v8, :cond_10

    .line 360
    .line 361
    move-object v7, v6

    .line 362
    move-object v6, v8

    .line 363
    move v1, v10

    .line 364
    move v10, v9

    .line 365
    move-wide v8, v12

    .line 366
    const/4 v12, 0x0

    .line 367
    const/4 v13, 0x0

    .line 368
    invoke-virtual/range {v6 .. v13}, Lh2/P;->c(Lh2/O;JIIILh2/O$a;)V

    .line 369
    .line 370
    .line 371
    add-int/2addr v14, v15

    .line 372
    iget-object v2, v4, LB2/n$a;->b:LB2/w;

    .line 373
    .line 374
    iget v2, v2, LB2/w;->b:I

    .line 375
    .line 376
    if-ne v14, v2, :cond_11

    .line 377
    .line 378
    invoke-virtual {v6, v7, v5}, Lh2/P;->a(Lh2/O;Lh2/O$a;)V

    .line 379
    .line 380
    .line 381
    goto :goto_5

    .line 382
    :cond_10
    move-object v7, v6

    .line 383
    move v2, v9

    .line 384
    move v1, v10

    .line 385
    move v10, v11

    .line 386
    move-wide v8, v12

    .line 387
    const/4 v11, 0x0

    .line 388
    const/4 v12, 0x0

    .line 389
    move-wide v7, v8

    .line 390
    move v9, v2

    .line 391
    invoke-interface/range {v6 .. v12}, Lh2/O;->a(JIIILh2/O$a;)V

    .line 392
    .line 393
    .line 394
    :cond_11
    :goto_5
    iget v2, v4, LB2/n$a;->e:I

    .line 395
    .line 396
    add-int/2addr v2, v15

    .line 397
    iput v2, v4, LB2/n$a;->e:I

    .line 398
    .line 399
    const/4 v2, -0x1

    .line 400
    iput v2, v0, LB2/n;->p:I

    .line 401
    .line 402
    iput v1, v0, LB2/n;->q:I

    .line 403
    .line 404
    iput v1, v0, LB2/n;->r:I

    .line 405
    .line 406
    iput v1, v0, LB2/n;->s:I

    .line 407
    .line 408
    iput-boolean v1, v0, LB2/n;->t:Z

    .line 409
    .line 410
    return v1

    .line 411
    :goto_6
    iput-wide v9, v1, Lh2/I;->a:J

    .line 412
    .line 413
    return v15
.end method

.method private L(Lh2/q;Lh2/I;)I
    .locals 4

    .line 1
    iget-object v0, p0, LB2/n;->h:LB2/q;

    .line 2
    .line 3
    iget-object v1, p0, LB2/n;->i:Ljava/util/List;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2, v1}, LB2/q;->c(Lh2/q;Lh2/I;Ljava/util/List;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/4 v0, 0x1

    .line 10
    if-ne p1, v0, :cond_0

    .line 11
    .line 12
    iget-wide v0, p2, Lh2/I;->a:J

    .line 13
    .line 14
    const-wide/16 v2, 0x0

    .line 15
    .line 16
    cmp-long p2, v0, v2

    .line 17
    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    invoke-direct {p0}, LB2/n;->u()V

    .line 21
    .line 22
    .line 23
    :cond_0
    return p1
.end method

.method private static M(I)Z
    .locals 1

    .line 1
    const v0, 0x6d6f6f76

    .line 2
    .line 3
    .line 4
    if-eq p0, v0, :cond_1

    .line 5
    .line 6
    const v0, 0x7472616b

    .line 7
    .line 8
    .line 9
    if-eq p0, v0, :cond_1

    .line 10
    .line 11
    const v0, 0x6d646961

    .line 12
    .line 13
    .line 14
    if-eq p0, v0, :cond_1

    .line 15
    .line 16
    const v0, 0x6d696e66

    .line 17
    .line 18
    .line 19
    if-eq p0, v0, :cond_1

    .line 20
    .line 21
    const v0, 0x7374626c

    .line 22
    .line 23
    .line 24
    if-eq p0, v0, :cond_1

    .line 25
    .line 26
    const v0, 0x65647473

    .line 27
    .line 28
    .line 29
    if-eq p0, v0, :cond_1

    .line 30
    .line 31
    const v0, 0x6d657461

    .line 32
    .line 33
    .line 34
    if-eq p0, v0, :cond_1

    .line 35
    .line 36
    const v0, 0x61787465

    .line 37
    .line 38
    .line 39
    if-ne p0, v0, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 p0, 0x0

    .line 43
    return p0

    .line 44
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 45
    return p0
.end method

.method private static N(I)Z
    .locals 1

    .line 1
    const v0, 0x6d646864

    .line 2
    .line 3
    .line 4
    if-eq p0, v0, :cond_1

    .line 5
    .line 6
    const v0, 0x6d766864

    .line 7
    .line 8
    .line 9
    if-eq p0, v0, :cond_1

    .line 10
    .line 11
    const v0, 0x68646c72    # 4.3148E24f

    .line 12
    .line 13
    .line 14
    if-eq p0, v0, :cond_1

    .line 15
    .line 16
    const v0, 0x73747364

    .line 17
    .line 18
    .line 19
    if-eq p0, v0, :cond_1

    .line 20
    .line 21
    const v0, 0x73747473

    .line 22
    .line 23
    .line 24
    if-eq p0, v0, :cond_1

    .line 25
    .line 26
    const v0, 0x73747373

    .line 27
    .line 28
    .line 29
    if-eq p0, v0, :cond_1

    .line 30
    .line 31
    const v0, 0x63747473

    .line 32
    .line 33
    .line 34
    if-eq p0, v0, :cond_1

    .line 35
    .line 36
    const v0, 0x656c7374

    .line 37
    .line 38
    .line 39
    if-eq p0, v0, :cond_1

    .line 40
    .line 41
    const v0, 0x73747363

    .line 42
    .line 43
    .line 44
    if-eq p0, v0, :cond_1

    .line 45
    .line 46
    const v0, 0x7374737a

    .line 47
    .line 48
    .line 49
    if-eq p0, v0, :cond_1

    .line 50
    .line 51
    const v0, 0x73747a32

    .line 52
    .line 53
    .line 54
    if-eq p0, v0, :cond_1

    .line 55
    .line 56
    const v0, 0x7374636f

    .line 57
    .line 58
    .line 59
    if-eq p0, v0, :cond_1

    .line 60
    .line 61
    const v0, 0x636f3634

    .line 62
    .line 63
    .line 64
    if-eq p0, v0, :cond_1

    .line 65
    .line 66
    const v0, 0x746b6864

    .line 67
    .line 68
    .line 69
    if-eq p0, v0, :cond_1

    .line 70
    .line 71
    const v0, 0x66747970

    .line 72
    .line 73
    .line 74
    if-eq p0, v0, :cond_1

    .line 75
    .line 76
    const v0, 0x75647461

    .line 77
    .line 78
    .line 79
    if-eq p0, v0, :cond_1

    .line 80
    .line 81
    const v0, 0x6b657973

    .line 82
    .line 83
    .line 84
    if-eq p0, v0, :cond_1

    .line 85
    .line 86
    const v0, 0x696c7374

    .line 87
    .line 88
    .line 89
    if-ne p0, v0, :cond_0

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_0
    const/4 p0, 0x0

    .line 93
    return p0

    .line 94
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 95
    return p0
.end method

.method private O(LD1/H;)Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    iget v1, p0, LB2/n;->b:I

    .line 6
    .line 7
    and-int/lit8 v1, v1, 0x40

    .line 8
    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    const-string v1, "auxiliary.tracks.offset"

    .line 12
    .line 13
    invoke-static {p1, v1}, LB2/j;->a(LD1/H;Ljava/lang/String;)LH1/c;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    new-instance v1, LG1/H;

    .line 20
    .line 21
    iget-object p1, p1, LH1/c;->b:[B

    .line 22
    .line 23
    invoke-direct {v1, p1}, LG1/H;-><init>([B)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, LG1/H;->T()J

    .line 27
    .line 28
    .line 29
    move-result-wide v1

    .line 30
    const-wide/16 v3, 0x0

    .line 31
    .line 32
    cmp-long p1, v1, v3

    .line 33
    .line 34
    if-lez p1, :cond_1

    .line 35
    .line 36
    iput-wide v1, p0, LB2/n;->w:J

    .line 37
    .line 38
    const/4 p1, 0x1

    .line 39
    return p1

    .line 40
    :cond_1
    return v0
.end method

.method private P(LB2/n$a;J)V
    .locals 3

    .line 1
    iget-object v0, p1, LB2/n$a;->b:LB2/w;

    .line 2
    .line 3
    invoke-virtual {v0, p2, p3}, LB2/w;->a(J)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, -0x1

    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p2, p3}, LB2/w;->b(J)I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    :cond_0
    iput v1, p1, LB2/n$a;->e:I

    .line 15
    .line 16
    return-void
.end method

.method public static synthetic o(LB2/t;)LB2/t;
    .locals 0

    .line 1
    return-object p0
.end method

.method public static synthetic p()[Lh2/p;
    .locals 3

    .line 1
    new-instance v0, LB2/n;

    .line 2
    .line 3
    sget-object v1, LE2/r$a;->a:LE2/r$a;

    .line 4
    .line 5
    const/16 v2, 0x10

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, LB2/n;-><init>(LE2/r$a;I)V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    new-array v1, v1, [Lh2/p;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    aput-object v0, v1, v2

    .line 15
    .line 16
    return-object v1
.end method

.method private static q(I)I
    .locals 1

    .line 1
    const v0, 0x68656963

    .line 2
    .line 3
    .line 4
    if-eq p0, v0, :cond_1

    .line 5
    .line 6
    const v0, 0x71742020

    .line 7
    .line 8
    .line 9
    if-eq p0, v0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_1
    const/4 p0, 0x2

    .line 16
    return p0
.end method

.method private static r([LB2/n$a;)[[J
    .locals 15

    .line 1
    array-length v0, p0

    .line 2
    new-array v0, v0, [[J

    .line 3
    .line 4
    array-length v1, p0

    .line 5
    new-array v1, v1, [I

    .line 6
    .line 7
    array-length v2, p0

    .line 8
    new-array v2, v2, [J

    .line 9
    .line 10
    array-length v3, p0

    .line 11
    new-array v3, v3, [Z

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    move v5, v4

    .line 15
    :goto_0
    array-length v6, p0

    .line 16
    if-ge v5, v6, :cond_0

    .line 17
    .line 18
    aget-object v6, p0, v5

    .line 19
    .line 20
    iget-object v6, v6, LB2/n$a;->b:LB2/w;

    .line 21
    .line 22
    iget v6, v6, LB2/w;->b:I

    .line 23
    .line 24
    new-array v6, v6, [J

    .line 25
    .line 26
    aput-object v6, v0, v5

    .line 27
    .line 28
    aget-object v6, p0, v5

    .line 29
    .line 30
    iget-object v6, v6, LB2/n$a;->b:LB2/w;

    .line 31
    .line 32
    iget-object v6, v6, LB2/w;->f:[J

    .line 33
    .line 34
    aget-wide v7, v6, v4

    .line 35
    .line 36
    aput-wide v7, v2, v5

    .line 37
    .line 38
    add-int/lit8 v5, v5, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const-wide/16 v5, 0x0

    .line 42
    .line 43
    move v7, v4

    .line 44
    :goto_1
    array-length v8, p0

    .line 45
    if-ge v7, v8, :cond_4

    .line 46
    .line 47
    const-wide v8, 0x7fffffffffffffffL

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    const/4 v10, -0x1

    .line 53
    move v11, v4

    .line 54
    :goto_2
    array-length v12, p0

    .line 55
    if-ge v11, v12, :cond_2

    .line 56
    .line 57
    aget-boolean v12, v3, v11

    .line 58
    .line 59
    if-nez v12, :cond_1

    .line 60
    .line 61
    aget-wide v12, v2, v11

    .line 62
    .line 63
    cmp-long v14, v12, v8

    .line 64
    .line 65
    if-gtz v14, :cond_1

    .line 66
    .line 67
    move v10, v11

    .line 68
    move-wide v8, v12

    .line 69
    :cond_1
    add-int/lit8 v11, v11, 0x1

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_2
    aget v8, v1, v10

    .line 73
    .line 74
    aget-object v9, v0, v10

    .line 75
    .line 76
    aput-wide v5, v9, v8

    .line 77
    .line 78
    aget-object v11, p0, v10

    .line 79
    .line 80
    iget-object v11, v11, LB2/n$a;->b:LB2/w;

    .line 81
    .line 82
    iget-object v12, v11, LB2/w;->d:[I

    .line 83
    .line 84
    aget v12, v12, v8

    .line 85
    .line 86
    int-to-long v12, v12

    .line 87
    add-long/2addr v5, v12

    .line 88
    const/4 v12, 0x1

    .line 89
    add-int/2addr v8, v12

    .line 90
    aput v8, v1, v10

    .line 91
    .line 92
    array-length v9, v9

    .line 93
    if-ge v8, v9, :cond_3

    .line 94
    .line 95
    iget-object v9, v11, LB2/w;->f:[J

    .line 96
    .line 97
    aget-wide v8, v9, v8

    .line 98
    .line 99
    aput-wide v8, v2, v10

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_3
    aput-boolean v12, v3, v10

    .line 103
    .line 104
    add-int/lit8 v7, v7, 0x1

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_4
    return-object v0
.end method

.method private s(LD1/v;)Z
    .locals 3

    .line 1
    iget-object v0, p1, LD1/v;->o:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "video/avc"

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget p1, p0, LB2/n;->b:I

    .line 14
    .line 15
    and-int/lit8 p1, p1, 0x20

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    return v1

    .line 20
    :cond_0
    return v2

    .line 21
    :cond_1
    iget-object p1, p1, LD1/v;->o:Ljava/lang/String;

    .line 22
    .line 23
    const-string v0, "video/hevc"

    .line 24
    .line 25
    invoke-static {p1, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    iget p1, p0, LB2/n;->b:I

    .line 32
    .line 33
    and-int/lit16 p1, p1, 0x80

    .line 34
    .line 35
    if-eqz p1, :cond_2

    .line 36
    .line 37
    return v1

    .line 38
    :cond_2
    return v2
.end method

.method public static t(I)I
    .locals 1

    .line 1
    and-int/lit8 v0, p0, 0x1

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x20

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    and-int/lit8 p0, p0, 0x2

    .line 10
    .line 11
    if-eqz p0, :cond_1

    .line 12
    .line 13
    or-int/lit16 p0, v0, 0x80

    .line 14
    .line 15
    return p0

    .line 16
    :cond_1
    return v0
.end method

.method private u()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, LB2/n;->k:I

    .line 3
    .line 4
    iput v0, p0, LB2/n;->n:I

    .line 5
    .line 6
    return-void
.end method

.method private v(LD1/H;)Ljava/util/List;
    .locals 6

    .line 1
    const-string v0, "auxiliary.tracks.map"

    .line 2
    .line 3
    invoke-static {p1, v0}, LB2/j;->a(LD1/H;Ljava/lang/String;)LH1/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, LG1/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, LH1/c;

    .line 12
    .line 13
    invoke-virtual {p1}, LH1/c;->d()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance v0, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    move v2, v1

    .line 28
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-ge v2, v3, :cond_3

    .line 33
    .line 34
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    check-cast v3, Ljava/lang/Integer;

    .line 39
    .line 40
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    const/4 v4, 0x1

    .line 45
    if-eqz v3, :cond_2

    .line 46
    .line 47
    const/4 v5, 0x2

    .line 48
    if-eq v3, v4, :cond_1

    .line 49
    .line 50
    const/4 v4, 0x3

    .line 51
    if-eq v3, v5, :cond_2

    .line 52
    .line 53
    if-eq v3, v4, :cond_0

    .line 54
    .line 55
    move v4, v1

    .line 56
    goto :goto_1

    .line 57
    :cond_0
    const/4 v4, 0x4

    .line 58
    goto :goto_1

    .line 59
    :cond_1
    move v4, v5

    .line 60
    :cond_2
    :goto_1
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    add-int/lit8 v2, v2, 0x1

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_3
    return-object v0
.end method

.method private static y(LB2/w;J)I
    .locals 2

    .line 1
    invoke-virtual {p0, p1, p2}, LB2/w;->a(J)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2}, LB2/w;->b(J)I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0

    .line 13
    :cond_0
    return v0
.end method

.method private z(J)I
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v4, -0x1

    .line 4
    const/4 v5, 0x0

    .line 5
    move v6, v4

    .line 6
    move v7, v5

    .line 7
    const-wide v8, 0x7fffffffffffffffL

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    const/4 v10, 0x1

    .line 13
    const-wide v11, 0x7fffffffffffffffL

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    const/4 v13, 0x1

    .line 19
    const-wide v14, 0x7fffffffffffffffL

    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    const-wide v16, 0x7fffffffffffffffL

    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v1, v0, LB2/n;->A:[LB2/n$a;

    .line 30
    .line 31
    array-length v2, v1

    .line 32
    if-ge v7, v2, :cond_7

    .line 33
    .line 34
    aget-object v1, v1, v7

    .line 35
    .line 36
    iget v2, v1, LB2/n$a;->e:I

    .line 37
    .line 38
    iget-object v1, v1, LB2/n$a;->b:LB2/w;

    .line 39
    .line 40
    iget v3, v1, LB2/w;->b:I

    .line 41
    .line 42
    if-ne v2, v3, :cond_0

    .line 43
    .line 44
    goto :goto_3

    .line 45
    :cond_0
    iget-object v1, v1, LB2/w;->c:[J

    .line 46
    .line 47
    aget-wide v18, v1, v2

    .line 48
    .line 49
    iget-object v1, v0, LB2/n;->B:[[J

    .line 50
    .line 51
    invoke-static {v1}, LG1/Y;->l(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v1, [[J

    .line 56
    .line 57
    aget-object v1, v1, v7

    .line 58
    .line 59
    aget-wide v2, v1, v2

    .line 60
    .line 61
    sub-long v18, v18, p1

    .line 62
    .line 63
    const-wide/16 v20, 0x0

    .line 64
    .line 65
    cmp-long v1, v18, v20

    .line 66
    .line 67
    if-ltz v1, :cond_2

    .line 68
    .line 69
    const-wide/32 v20, 0x40000

    .line 70
    .line 71
    .line 72
    cmp-long v1, v18, v20

    .line 73
    .line 74
    if-ltz v1, :cond_1

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_1
    move v1, v5

    .line 78
    goto :goto_2

    .line 79
    :cond_2
    :goto_1
    const/4 v1, 0x1

    .line 80
    :goto_2
    if-nez v1, :cond_3

    .line 81
    .line 82
    if-nez v13, :cond_4

    .line 83
    .line 84
    :cond_3
    if-ne v1, v13, :cond_5

    .line 85
    .line 86
    cmp-long v20, v18, v14

    .line 87
    .line 88
    if-gez v20, :cond_5

    .line 89
    .line 90
    :cond_4
    move v13, v1

    .line 91
    move-wide v11, v2

    .line 92
    move v6, v7

    .line 93
    move-wide/from16 v14, v18

    .line 94
    .line 95
    :cond_5
    cmp-long v18, v2, v8

    .line 96
    .line 97
    if-gez v18, :cond_6

    .line 98
    .line 99
    move v10, v1

    .line 100
    move-wide v8, v2

    .line 101
    move v4, v7

    .line 102
    :cond_6
    :goto_3
    add-int/lit8 v7, v7, 0x1

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_7
    cmp-long v1, v8, v16

    .line 106
    .line 107
    if-eqz v1, :cond_9

    .line 108
    .line 109
    if-eqz v10, :cond_9

    .line 110
    .line 111
    const-wide/32 v1, 0xa00000

    .line 112
    .line 113
    .line 114
    add-long/2addr v8, v1

    .line 115
    cmp-long v1, v11, v8

    .line 116
    .line 117
    if-gez v1, :cond_8

    .line 118
    .line 119
    goto :goto_4

    .line 120
    :cond_8
    return v4

    .line 121
    :cond_9
    :goto_4
    return v6
.end method


# virtual methods
.method public a()V
    .locals 0

    .line 1
    return-void
.end method

.method public b(JJ)V
    .locals 3

    .line 1
    iget-object v0, p0, LB2/n;->g:Ljava/util/ArrayDeque;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->clear()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput v0, p0, LB2/n;->n:I

    .line 8
    .line 9
    const/4 v1, -0x1

    .line 10
    iput v1, p0, LB2/n;->p:I

    .line 11
    .line 12
    iput v0, p0, LB2/n;->q:I

    .line 13
    .line 14
    iput v0, p0, LB2/n;->r:I

    .line 15
    .line 16
    iput v0, p0, LB2/n;->s:I

    .line 17
    .line 18
    iput-boolean v0, p0, LB2/n;->t:Z

    .line 19
    .line 20
    const-wide/16 v1, 0x0

    .line 21
    .line 22
    cmp-long p1, p1, v1

    .line 23
    .line 24
    if-nez p1, :cond_1

    .line 25
    .line 26
    iget p1, p0, LB2/n;->k:I

    .line 27
    .line 28
    const/4 p2, 0x3

    .line 29
    if-eq p1, p2, :cond_0

    .line 30
    .line 31
    invoke-direct {p0}, LB2/n;->u()V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    iget-object p1, p0, LB2/n;->h:LB2/q;

    .line 36
    .line 37
    invoke-virtual {p1}, LB2/q;->g()V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, LB2/n;->i:Ljava/util/List;

    .line 41
    .line 42
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    iget-object p1, p0, LB2/n;->A:[LB2/n$a;

    .line 47
    .line 48
    array-length p2, p1

    .line 49
    :goto_0
    if-ge v0, p2, :cond_3

    .line 50
    .line 51
    aget-object v1, p1, v0

    .line 52
    .line 53
    invoke-direct {p0, v1, p3, p4}, LB2/n;->P(LB2/n$a;J)V

    .line 54
    .line 55
    .line 56
    iget-object v1, v1, LB2/n$a;->d:Lh2/P;

    .line 57
    .line 58
    if-eqz v1, :cond_2

    .line 59
    .line 60
    invoke-virtual {v1}, Lh2/P;->b()V

    .line 61
    .line 62
    .line 63
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_3
    return-void
.end method

.method public d(Lh2/r;)V
    .locals 2

    .line 1
    iget v0, p0, LB2/n;->b:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x10

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, LE2/s;

    .line 8
    .line 9
    iget-object v1, p0, LB2/n;->a:LE2/r$a;

    .line 10
    .line 11
    invoke-direct {v0, p1, v1}, LE2/s;-><init>(Lh2/r;LE2/r$a;)V

    .line 12
    .line 13
    .line 14
    move-object p1, v0

    .line 15
    :cond_0
    iput-object p1, p0, LB2/n;->z:Lh2/r;

    .line 16
    .line 17
    return-void
.end method

.method public f(J)Lh2/J$a;
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-virtual {p0, p1, p2, v0}, LB2/n;->w(JI)Lh2/J$a;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public g(Lh2/q;)Z
    .locals 3

    .line 1
    iget v0, p0, LB2/n;->b:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    move v0, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v1

    .line 12
    :goto_0
    invoke-static {p1, v0}, LB2/s;->d(Lh2/q;Z)Lh2/N;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-static {p1}, Lb8/u;->G(Ljava/lang/Object;)Lb8/u;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    invoke-static {}, Lb8/u;->F()Lb8/u;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :goto_1
    iput-object v0, p0, LB2/n;->j:Lb8/u;

    .line 28
    .line 29
    if-nez p1, :cond_2

    .line 30
    .line 31
    return v2

    .line 32
    :cond_2
    return v1
.end method

.method public j()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public bridge synthetic k()Ljava/util/List;
    .locals 1

    .line 1
    invoke-virtual {p0}, LB2/n;->x()Lb8/u;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public m()J
    .locals 2

    .line 1
    iget-wide v0, p0, LB2/n;->D:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public n(Lh2/q;Lh2/I;)I
    .locals 2

    .line 1
    :cond_0
    iget v0, p0, LB2/n;->k:I

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_3

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_2

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    if-ne v0, v1, :cond_1

    .line 13
    .line 14
    invoke-direct {p0, p1, p2}, LB2/n;->L(Lh2/q;Lh2/I;)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1

    .line 19
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 22
    .line 23
    .line 24
    throw p1

    .line 25
    :cond_2
    invoke-direct {p0, p1, p2}, LB2/n;->K(Lh2/q;Lh2/I;)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    return p1

    .line 30
    :cond_3
    invoke-direct {p0, p1, p2}, LB2/n;->J(Lh2/q;Lh2/I;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    return v1

    .line 37
    :cond_4
    invoke-direct {p0, p1}, LB2/n;->I(Lh2/q;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_0

    .line 42
    .line 43
    const/4 p1, -0x1

    .line 44
    return p1
.end method

.method public w(JI)Lh2/J$a;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p1

    .line 4
    .line 5
    move/from16 v3, p3

    .line 6
    .line 7
    iget-object v4, v0, LB2/n;->A:[LB2/n$a;

    .line 8
    .line 9
    array-length v5, v4

    .line 10
    if-nez v5, :cond_0

    .line 11
    .line 12
    new-instance v1, Lh2/J$a;

    .line 13
    .line 14
    sget-object v2, Lh2/K;->c:Lh2/K;

    .line 15
    .line 16
    invoke-direct {v1, v2}, Lh2/J$a;-><init>(Lh2/K;)V

    .line 17
    .line 18
    .line 19
    return-object v1

    .line 20
    :cond_0
    const/4 v5, -0x1

    .line 21
    if-eq v3, v5, :cond_1

    .line 22
    .line 23
    move v6, v3

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget v6, v0, LB2/n;->C:I

    .line 26
    .line 27
    :goto_0
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    const-wide/16 v9, -0x1

    .line 33
    .line 34
    if-eq v6, v5, :cond_3

    .line 35
    .line 36
    aget-object v4, v4, v6

    .line 37
    .line 38
    iget-object v4, v4, LB2/n$a;->b:LB2/w;

    .line 39
    .line 40
    invoke-static {v4, v1, v2}, LB2/n;->y(LB2/w;J)I

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    if-ne v6, v5, :cond_2

    .line 45
    .line 46
    new-instance v1, Lh2/J$a;

    .line 47
    .line 48
    sget-object v2, Lh2/K;->c:Lh2/K;

    .line 49
    .line 50
    invoke-direct {v1, v2}, Lh2/J$a;-><init>(Lh2/K;)V

    .line 51
    .line 52
    .line 53
    return-object v1

    .line 54
    :cond_2
    iget-object v11, v4, LB2/w;->f:[J

    .line 55
    .line 56
    aget-wide v12, v11, v6

    .line 57
    .line 58
    iget-object v11, v4, LB2/w;->c:[J

    .line 59
    .line 60
    aget-wide v14, v11, v6

    .line 61
    .line 62
    cmp-long v11, v12, v1

    .line 63
    .line 64
    if-gez v11, :cond_4

    .line 65
    .line 66
    iget v11, v4, LB2/w;->b:I

    .line 67
    .line 68
    add-int/lit8 v11, v11, -0x1

    .line 69
    .line 70
    if-ge v6, v11, :cond_4

    .line 71
    .line 72
    invoke-virtual {v4, v1, v2}, LB2/w;->b(J)I

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-eq v1, v5, :cond_4

    .line 77
    .line 78
    if-eq v1, v6, :cond_4

    .line 79
    .line 80
    iget-object v2, v4, LB2/w;->f:[J

    .line 81
    .line 82
    aget-wide v9, v2, v1

    .line 83
    .line 84
    iget-object v2, v4, LB2/w;->c:[J

    .line 85
    .line 86
    aget-wide v1, v2, v1

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_3
    const-wide v14, 0x7fffffffffffffffL

    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    move-wide v12, v1

    .line 95
    :cond_4
    move-wide v1, v9

    .line 96
    move-wide v9, v7

    .line 97
    :goto_1
    if-ne v3, v5, :cond_7

    .line 98
    .line 99
    const/4 v3, 0x0

    .line 100
    :goto_2
    iget-object v4, v0, LB2/n;->A:[LB2/n$a;

    .line 101
    .line 102
    array-length v5, v4

    .line 103
    if-ge v3, v5, :cond_7

    .line 104
    .line 105
    iget v5, v0, LB2/n;->C:I

    .line 106
    .line 107
    if-eq v3, v5, :cond_6

    .line 108
    .line 109
    aget-object v4, v4, v3

    .line 110
    .line 111
    iget-object v4, v4, LB2/n$a;->b:LB2/w;

    .line 112
    .line 113
    invoke-static {v4, v12, v13, v14, v15}, LB2/n;->A(LB2/w;JJ)J

    .line 114
    .line 115
    .line 116
    move-result-wide v5

    .line 117
    cmp-long v11, v9, v7

    .line 118
    .line 119
    if-eqz v11, :cond_5

    .line 120
    .line 121
    invoke-static {v4, v9, v10, v1, v2}, LB2/n;->A(LB2/w;JJ)J

    .line 122
    .line 123
    .line 124
    move-result-wide v1

    .line 125
    :cond_5
    move-wide v14, v5

    .line 126
    :cond_6
    add-int/lit8 v3, v3, 0x1

    .line 127
    .line 128
    goto :goto_2

    .line 129
    :cond_7
    new-instance v3, Lh2/K;

    .line 130
    .line 131
    invoke-direct {v3, v12, v13, v14, v15}, Lh2/K;-><init>(JJ)V

    .line 132
    .line 133
    .line 134
    cmp-long v4, v9, v7

    .line 135
    .line 136
    if-nez v4, :cond_8

    .line 137
    .line 138
    new-instance v1, Lh2/J$a;

    .line 139
    .line 140
    invoke-direct {v1, v3}, Lh2/J$a;-><init>(Lh2/K;)V

    .line 141
    .line 142
    .line 143
    return-object v1

    .line 144
    :cond_8
    new-instance v4, Lh2/K;

    .line 145
    .line 146
    invoke-direct {v4, v9, v10, v1, v2}, Lh2/K;-><init>(JJ)V

    .line 147
    .line 148
    .line 149
    new-instance v1, Lh2/J$a;

    .line 150
    .line 151
    invoke-direct {v1, v3, v4}, Lh2/J$a;-><init>(Lh2/K;Lh2/K;)V

    .line 152
    .line 153
    .line 154
    return-object v1
.end method

.method public x()Lb8/u;
    .locals 1

    .line 1
    iget-object v0, p0, LB2/n;->j:Lb8/u;

    .line 2
    .line 3
    return-object v0
.end method
