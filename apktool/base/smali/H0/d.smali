.class public final LH0/d;
.super Landroid/text/style/CharacterStyle;
.source "SourceFile"

# interfaces
.implements Landroid/text/style/UpdateAppearance;


# instance fields
.field private final q:La0/v0;

.field private final r:F

.field private final s:LG/z0;

.field private final t:LG/c2;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(La0/v0;F)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/text/style/CharacterStyle;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH0/d;->q:La0/v0;

    .line 5
    .line 6
    iput p2, p0, LH0/d;->r:F

    .line 7
    .line 8
    sget-object p1, LZ/k;->b:LZ/k$a;

    .line 9
    .line 10
    invoke-virtual {p1}, LZ/k$a;->a()J

    .line 11
    .line 12
    .line 13
    move-result-wide p1

    .line 14
    invoke-static {p1, p2}, LZ/k;->c(J)LZ/k;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const/4 p2, 0x0

    .line 19
    const/4 v0, 0x2

    .line 20
    invoke-static {p1, p2, v0, p2}, LG/Q1;->f(Ljava/lang/Object;LG/P1;ILjava/lang/Object;)LG/z0;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, LH0/d;->s:LG/z0;

    .line 25
    .line 26
    new-instance p1, LH0/c;

    .line 27
    .line 28
    invoke-direct {p1, p0}, LH0/c;-><init>(LH0/d;)V

    .line 29
    .line 30
    .line 31
    invoke-static {p1}, LG/Q1;->b(Lab/a;)LG/c2;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, LH0/d;->t:LG/c2;

    .line 36
    .line 37
    return-void
.end method

.method public static synthetic a(LH0/d;)Landroid/graphics/Shader;
    .locals 0

    .line 1
    invoke-static {p0}, LH0/d;->d(LH0/d;)Landroid/graphics/Shader;

    move-result-object p0

    return-object p0
.end method

.method private static final d(LH0/d;)Landroid/graphics/Shader;
    .locals 4

    .line 1
    invoke-virtual {p0}, LH0/d;->b()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    cmp-long v0, v0, v2

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p0}, LH0/d;->b()J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    invoke-static {v0, v1}, LZ/k;->k(J)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    :goto_0
    const/4 p0, 0x0

    .line 26
    return-object p0

    .line 27
    :cond_1
    iget-object v0, p0, LH0/d;->q:La0/v0;

    .line 28
    .line 29
    invoke-virtual {p0}, LH0/d;->b()J

    .line 30
    .line 31
    .line 32
    move-result-wide v1

    .line 33
    invoke-virtual {v0, v1, v2}, La0/v0;->b(J)Landroid/graphics/Shader;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method


# virtual methods
.method public final b()J
    .locals 2

    .line 1
    iget-object v0, p0, LH0/d;->s:LG/z0;

    .line 2
    .line 3
    invoke-interface {v0}, LG/c2;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LZ/k;

    .line 8
    .line 9
    invoke-virtual {v0}, LZ/k;->m()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method public final c(J)V
    .locals 1

    .line 1
    iget-object v0, p0, LH0/d;->s:LG/z0;

    .line 2
    .line 3
    invoke-static {p1, p2}, LZ/k;->c(J)LZ/k;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LG/z0;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public updateDrawState(Landroid/text/TextPaint;)V
    .locals 1

    .line 1
    iget v0, p0, LH0/d;->r:F

    .line 2
    .line 3
    invoke-static {p1, v0}, LF0/j;->a(Landroid/text/TextPaint;F)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LH0/d;->t:LG/c2;

    .line 7
    .line 8
    invoke-interface {v0}, LG/c2;->getValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/graphics/Shader;

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 15
    .line 16
    .line 17
    return-void
.end method
