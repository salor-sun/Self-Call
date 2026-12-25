.class public final LF0/i;
.super Landroid/text/TextPaint;
.source "SourceFile"


# instance fields
.field private a:La0/m0;

.field private b:LI0/j;

.field private c:I

.field private d:La0/w0;

.field private e:La0/Z;

.field private f:La0/P;

.field private g:LG/c2;

.field private h:LZ/k;

.field private i:Lc0/g;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(IF)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroid/text/TextPaint;-><init>(I)V

    .line 2
    .line 3
    .line 4
    iput p2, p0, Landroid/text/TextPaint;->density:F

    .line 5
    .line 6
    sget-object p1, LI0/j;->b:LI0/j$a;

    .line 7
    .line 8
    invoke-virtual {p1}, LI0/j$a;->b()LI0/j;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, LF0/i;->b:LI0/j;

    .line 13
    .line 14
    sget-object p1, Lc0/f;->h:Lc0/f$a;

    .line 15
    .line 16
    invoke-virtual {p1}, Lc0/f$a;->a()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    iput p1, p0, LF0/i;->c:I

    .line 21
    .line 22
    sget-object p1, La0/w0;->d:La0/w0$a;

    .line 23
    .line 24
    invoke-virtual {p1}, La0/w0$a;->a()La0/w0;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, LF0/i;->d:La0/w0;

    .line 29
    .line 30
    return-void
.end method

.method public static synthetic a(La0/P;J)Landroid/graphics/Shader;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LF0/i;->g(La0/P;J)Landroid/graphics/Shader;

    move-result-object p0

    return-object p0
.end method

.method private final b()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LF0/i;->g:LG/c2;

    .line 3
    .line 4
    iput-object v0, p0, LF0/i;->f:La0/P;

    .line 5
    .line 6
    iput-object v0, p0, LF0/i;->h:LZ/k;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private final d()La0/m0;
    .locals 1

    .line 1
    iget-object v0, p0, LF0/i;->a:La0/m0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-static {p0}, La0/K;->b(Landroid/graphics/Paint;)La0/m0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, LF0/i;->a:La0/m0;

    .line 11
    .line 12
    return-object v0
.end method

.method private static final g(La0/P;J)Landroid/graphics/Shader;
    .locals 0

    .line 1
    check-cast p0, La0/v0;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, La0/v0;->b(J)Landroid/graphics/Shader;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public final c()I
    .locals 1

    .line 1
    iget v0, p0, LF0/i;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public final e(I)V
    .locals 1

    .line 1
    iget v0, p0, LF0/i;->c:I

    .line 2
    .line 3
    invoke-static {p1, v0}, Landroidx/compose/ui/graphics/c;->E(II)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-direct {p0}, LF0/i;->d()La0/m0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0, p1}, La0/m0;->d(I)V

    .line 15
    .line 16
    .line 17
    iput p1, p0, LF0/i;->c:I

    .line 18
    .line 19
    return-void
.end method

.method public final f(La0/P;JF)V
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-direct {p0}, LF0/i;->b()V

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    instance-of v0, p1, La0/v0;

    .line 8
    .line 9
    if-eqz v0, :cond_6

    .line 10
    .line 11
    iget-object v0, p0, LF0/i;->f:La0/P;

    .line 12
    .line 13
    invoke-static {v0, p1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x0

    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    iget-object v0, p0, LF0/i;->h:LZ/k;

    .line 21
    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    move v0, v1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-virtual {v0}, LZ/k;->m()J

    .line 27
    .line 28
    .line 29
    move-result-wide v2

    .line 30
    invoke-static {v2, v3, p2, p3}, LZ/k;->f(JJ)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    :goto_0
    if-nez v0, :cond_4

    .line 35
    .line 36
    :cond_2
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    cmp-long v0, p2, v2

    .line 42
    .line 43
    if-eqz v0, :cond_3

    .line 44
    .line 45
    const/4 v1, 0x1

    .line 46
    :cond_3
    if-eqz v1, :cond_4

    .line 47
    .line 48
    iput-object p1, p0, LF0/i;->f:La0/P;

    .line 49
    .line 50
    invoke-static {p2, p3}, LZ/k;->c(J)LZ/k;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iput-object v0, p0, LF0/i;->h:LZ/k;

    .line 55
    .line 56
    new-instance v0, LF0/h;

    .line 57
    .line 58
    invoke-direct {v0, p1, p2, p3}, LF0/h;-><init>(La0/P;J)V

    .line 59
    .line 60
    .line 61
    invoke-static {v0}, LG/Q1;->b(Lab/a;)LG/c2;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    iput-object p1, p0, LF0/i;->g:LG/c2;

    .line 66
    .line 67
    :cond_4
    invoke-direct {p0}, LF0/i;->d()La0/m0;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    iget-object p2, p0, LF0/i;->g:LG/c2;

    .line 72
    .line 73
    const/4 p3, 0x0

    .line 74
    if-eqz p2, :cond_5

    .line 75
    .line 76
    invoke-interface {p2}, LG/c2;->getValue()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    check-cast p2, Landroid/graphics/Shader;

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_5
    move-object p2, p3

    .line 84
    :goto_1
    invoke-interface {p1, p2}, La0/m0;->z(Landroid/graphics/Shader;)V

    .line 85
    .line 86
    .line 87
    iput-object p3, p0, LF0/i;->e:La0/Z;

    .line 88
    .line 89
    invoke-static {p0, p4}, LF0/j;->a(Landroid/text/TextPaint;F)V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_6
    new-instance p1, LMa/n;

    .line 94
    .line 95
    invoke-direct {p1}, LMa/n;-><init>()V

    .line 96
    .line 97
    .line 98
    throw p1
.end method

.method public final h(J)V
    .locals 4

    .line 1
    iget-object v0, p0, LF0/i;->e:La0/Z;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    move v0, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, La0/Z;->u()J

    .line 9
    .line 10
    .line 11
    move-result-wide v2

    .line 12
    invoke-static {v2, v3, p1, p2}, La0/Z;->m(JJ)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    :goto_0
    if-nez v0, :cond_2

    .line 17
    .line 18
    const-wide/16 v2, 0x10

    .line 19
    .line 20
    cmp-long v0, p1, v2

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    :cond_1
    if-eqz v1, :cond_2

    .line 26
    .line 27
    invoke-static {p1, p2}, La0/Z;->g(J)La0/Z;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, LF0/i;->e:La0/Z;

    .line 32
    .line 33
    invoke-static {p1, p2}, La0/b0;->g(J)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    invoke-virtual {p0, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 38
    .line 39
    .line 40
    invoke-direct {p0}, LF0/i;->b()V

    .line 41
    .line 42
    .line 43
    :cond_2
    return-void
.end method

.method public final i(Lc0/g;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, LF0/i;->i:Lc0/g;

    .line 5
    .line 6
    invoke-static {v0, p1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_3

    .line 11
    .line 12
    iput-object p1, p0, LF0/i;->i:Lc0/g;

    .line 13
    .line 14
    sget-object v0, Lc0/j;->a:Lc0/j;

    .line 15
    .line 16
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    sget-object p1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    instance-of v0, p1, Lc0/k;

    .line 29
    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    invoke-direct {p0}, LF0/i;->d()La0/m0;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    sget-object v1, La0/n0;->a:La0/n0$a;

    .line 37
    .line 38
    invoke-virtual {v1}, La0/n0$a;->b()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    invoke-interface {v0, v1}, La0/m0;->D(I)V

    .line 43
    .line 44
    .line 45
    invoke-direct {p0}, LF0/i;->d()La0/m0;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast p1, Lc0/k;

    .line 50
    .line 51
    invoke-virtual {p1}, Lc0/k;->e()F

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    invoke-interface {v0, v1}, La0/m0;->E(F)V

    .line 56
    .line 57
    .line 58
    invoke-direct {p0}, LF0/i;->d()La0/m0;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {p1}, Lc0/k;->c()F

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    invoke-interface {v0, v1}, La0/m0;->B(F)V

    .line 67
    .line 68
    .line 69
    invoke-direct {p0}, LF0/i;->d()La0/m0;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {p1}, Lc0/k;->b()I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    invoke-interface {v0, v1}, La0/m0;->s(I)V

    .line 78
    .line 79
    .line 80
    invoke-direct {p0}, LF0/i;->d()La0/m0;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {p1}, Lc0/k;->a()I

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    invoke-interface {v0, v1}, La0/m0;->p(I)V

    .line 89
    .line 90
    .line 91
    invoke-direct {p0}, LF0/i;->d()La0/m0;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {p1}, Lc0/k;->d()La0/p0;

    .line 96
    .line 97
    .line 98
    const/4 p1, 0x0

    .line 99
    invoke-interface {v0, p1}, La0/m0;->v(La0/p0;)V

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :cond_2
    new-instance p1, LMa/n;

    .line 104
    .line 105
    invoke-direct {p1}, LMa/n;-><init>()V

    .line 106
    .line 107
    .line 108
    throw p1

    .line 109
    :cond_3
    :goto_0
    return-void
.end method

.method public final j(La0/w0;)V
    .locals 5

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, LF0/i;->d:La0/w0;

    .line 5
    .line 6
    invoke-static {v0, p1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_2

    .line 11
    .line 12
    iput-object p1, p0, LF0/i;->d:La0/w0;

    .line 13
    .line 14
    sget-object v0, La0/w0;->d:La0/w0$a;

    .line 15
    .line 16
    invoke-virtual {v0}, La0/w0$a;->a()La0/w0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/graphics/Paint;->clearShadowLayer()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    iget-object p1, p0, LF0/i;->d:La0/w0;

    .line 31
    .line 32
    invoke-virtual {p1}, La0/w0;->b()F

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    invoke-static {p1}, LG0/e;->b(F)F

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    iget-object v0, p0, LF0/i;->d:La0/w0;

    .line 41
    .line 42
    invoke-virtual {v0}, La0/w0;->d()J

    .line 43
    .line 44
    .line 45
    move-result-wide v0

    .line 46
    const/16 v2, 0x20

    .line 47
    .line 48
    shr-long/2addr v0, v2

    .line 49
    long-to-int v0, v0

    .line 50
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    iget-object v1, p0, LF0/i;->d:La0/w0;

    .line 55
    .line 56
    invoke-virtual {v1}, La0/w0;->d()J

    .line 57
    .line 58
    .line 59
    move-result-wide v1

    .line 60
    const-wide v3, 0xffffffffL

    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    and-long/2addr v1, v3

    .line 66
    long-to-int v1, v1

    .line 67
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    iget-object v2, p0, LF0/i;->d:La0/w0;

    .line 72
    .line 73
    invoke-virtual {v2}, La0/w0;->c()J

    .line 74
    .line 75
    .line 76
    move-result-wide v2

    .line 77
    invoke-static {v2, v3}, La0/b0;->g(J)I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    invoke-virtual {p0, p1, v0, v1, v2}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 82
    .line 83
    .line 84
    :cond_2
    :goto_0
    return-void
.end method

.method public final k(LI0/j;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, LF0/i;->b:LI0/j;

    .line 5
    .line 6
    invoke-static {v0, p1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    iput-object p1, p0, LF0/i;->b:LI0/j;

    .line 13
    .line 14
    sget-object v0, LI0/j;->b:LI0/j$a;

    .line 15
    .line 16
    invoke-virtual {v0}, LI0/j$a;->c()LI0/j;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {p1, v1}, LI0/j;->d(LI0/j;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    invoke-virtual {p0, p1}, Landroid/graphics/Paint;->setUnderlineText(Z)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, LF0/i;->b:LI0/j;

    .line 28
    .line 29
    invoke-virtual {v0}, LI0/j$a;->a()LI0/j;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p1, v0}, LI0/j;->d(LI0/j;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    invoke-virtual {p0, p1}, Landroid/graphics/Paint;->setStrikeThruText(Z)V

    .line 38
    .line 39
    .line 40
    :cond_1
    :goto_0
    return-void
.end method
