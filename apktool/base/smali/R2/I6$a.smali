.class final LR2/I6$a;
.super LD1/V;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR2/I6;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# static fields
.field private static final k:Ljava/lang/Object;


# instance fields
.field private final e:LD1/A;

.field private final f:Z

.field private final g:Z

.field private final h:Z

.field private final i:LD1/A$g;

.field private final j:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LR2/I6$a;->k:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(LR2/I6;)V
    .locals 3

    .line 1
    invoke-direct {p0}, LD1/V;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, LR2/I6;->K0()LD1/A;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, LR2/I6$a;->e:LD1/A;

    .line 9
    .line 10
    invoke-virtual {p1}, LR2/I6;->P0()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput-boolean v0, p0, LR2/I6$a;->f:Z

    .line 15
    .line 16
    invoke-virtual {p1}, LR2/I6;->N0()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iput-boolean v0, p0, LR2/I6$a;->g:Z

    .line 21
    .line 22
    invoke-virtual {p1}, LR2/I6;->S()LD1/V;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, LD1/V;->u()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_0

    .line 31
    .line 32
    invoke-virtual {p1}, LR2/I6;->S()LD1/V;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {p1}, LR2/I6;->w0()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    new-instance v2, LD1/V$d;

    .line 41
    .line 42
    invoke-direct {v2}, LD1/V$d;-><init>()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1, v2}, LD1/V;->r(ILD1/V$d;)LD1/V$d;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iget-boolean v0, v0, LD1/V$d;->k:Z

    .line 50
    .line 51
    if-eqz v0, :cond_0

    .line 52
    .line 53
    const/4 v0, 0x1

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    const/4 v0, 0x0

    .line 56
    :goto_0
    iput-boolean v0, p0, LR2/I6$a;->h:Z

    .line 57
    .line 58
    invoke-virtual {p1}, LR2/I6;->Q0()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_1

    .line 63
    .line 64
    sget-object v0, LD1/A$g;->f:LD1/A$g;

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_1
    const/4 v0, 0x0

    .line 68
    :goto_1
    iput-object v0, p0, LR2/I6$a;->i:LD1/A$g;

    .line 69
    .line 70
    invoke-virtual {p1}, LR2/I6;->d0()J

    .line 71
    .line 72
    .line 73
    move-result-wide v0

    .line 74
    invoke-static {v0, v1}, LG1/Y;->U0(J)J

    .line 75
    .line 76
    .line 77
    move-result-wide v0

    .line 78
    iput-wide v0, p0, LR2/I6$a;->j:J

    .line 79
    .line 80
    return-void
.end method


# virtual methods
.method public f(Ljava/lang/Object;)I
    .locals 1

    .line 1
    sget-object v0, LR2/I6$a;->k:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_0
    const/4 p1, -0x1

    .line 12
    return p1
.end method

.method public k(ILD1/V$b;Z)LD1/V$b;
    .locals 8

    .line 1
    sget-object v1, LR2/I6$a;->k:Ljava/lang/Object;

    .line 2
    .line 3
    iget-wide v4, p0, LR2/I6$a;->j:J

    .line 4
    .line 5
    const-wide/16 v6, 0x0

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    move-object v2, v1

    .line 9
    move-object v0, p2

    .line 10
    invoke-virtual/range {v0 .. v7}, LD1/V$b;->t(Ljava/lang/Object;Ljava/lang/Object;IJJ)LD1/V$b;

    .line 11
    .line 12
    .line 13
    iget-boolean p1, p0, LR2/I6$a;->h:Z

    .line 14
    .line 15
    iput-boolean p1, v0, LD1/V$b;->f:Z

    .line 16
    .line 17
    return-object v0
.end method

.method public m()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public q(I)Ljava/lang/Object;
    .locals 0

    .line 1
    sget-object p1, LR2/I6$a;->k:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p1
.end method

.method public s(ILD1/V$d;J)LD1/V$d;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v2, LR2/I6$a;->k:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v3, v0, LR2/I6$a;->e:LD1/A;

    .line 6
    .line 7
    iget-boolean v11, v0, LR2/I6$a;->f:Z

    .line 8
    .line 9
    iget-boolean v12, v0, LR2/I6$a;->g:Z

    .line 10
    .line 11
    iget-object v13, v0, LR2/I6$a;->i:LD1/A$g;

    .line 12
    .line 13
    iget-wide v4, v0, LR2/I6$a;->j:J

    .line 14
    .line 15
    const/16 v19, 0x0

    .line 16
    .line 17
    const-wide/16 v20, 0x0

    .line 18
    .line 19
    move-wide/from16 v16, v4

    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    const-wide/16 v14, 0x0

    .line 38
    .line 39
    const/16 v18, 0x0

    .line 40
    .line 41
    move-object/from16 v1, p2

    .line 42
    .line 43
    invoke-virtual/range {v1 .. v21}, LD1/V$d;->h(Ljava/lang/Object;LD1/A;Ljava/lang/Object;JJJZZLD1/A$g;JJIIJ)LD1/V$d;

    .line 44
    .line 45
    .line 46
    iget-boolean v2, v0, LR2/I6$a;->h:Z

    .line 47
    .line 48
    iput-boolean v2, v1, LD1/V$d;->k:Z

    .line 49
    .line 50
    return-object v1
.end method

.method public t()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method
