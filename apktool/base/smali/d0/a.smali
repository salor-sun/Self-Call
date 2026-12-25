.class public final Ld0/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:Ld0/c;

.field private b:Ld0/c;

.field private c:Lq/P;

.field private d:Lq/P;

.field private e:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic a(Ld0/a;)Lq/P;
    .locals 0

    .line 1
    iget-object p0, p0, Ld0/a;->c:Lq/P;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic b(Ld0/a;)Ld0/c;
    .locals 0

    .line 1
    iget-object p0, p0, Ld0/a;->a:Ld0/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c(Ld0/a;)Lq/P;
    .locals 0

    .line 1
    iget-object p0, p0, Ld0/a;->d:Lq/P;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(Ld0/a;)Ld0/c;
    .locals 0

    .line 1
    iget-object p0, p0, Ld0/a;->b:Ld0/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(Ld0/a;Ld0/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ld0/a;->a:Ld0/c;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic f(Ld0/a;Lq/P;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ld0/a;->d:Lq/P;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic g(Ld0/a;Ld0/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ld0/a;->b:Ld0/c;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic h(Ld0/a;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Ld0/a;->e:Z

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final i(Ld0/c;)Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Ld0/a;->e:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "Only add dependencies during a tracking"

    .line 6
    .line 7
    invoke-static {v0}, La0/h0;->a(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Ld0/a;->c:Lq/P;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p1}, Lq/P;->h(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    iget-object v0, p0, Ld0/a;->a:Ld0/c;

    .line 23
    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    invoke-static {}, Lq/c0;->b()Lq/P;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object v2, p0, Ld0/a;->a:Ld0/c;

    .line 31
    .line 32
    invoke-static {v2}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v2}, Lq/P;->h(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, p1}, Lq/P;->h(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    iput-object v0, p0, Ld0/a;->c:Lq/P;

    .line 42
    .line 43
    iput-object v1, p0, Ld0/a;->a:Ld0/c;

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    iput-object p1, p0, Ld0/a;->a:Ld0/c;

    .line 47
    .line 48
    :goto_0
    iget-object v0, p0, Ld0/a;->d:Lq/P;

    .line 49
    .line 50
    const/4 v2, 0x1

    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, p1}, Lq/P;->y(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    xor-int/2addr p1, v2

    .line 61
    return p1

    .line 62
    :cond_3
    iget-object v0, p0, Ld0/a;->b:Ld0/c;

    .line 63
    .line 64
    if-eq v0, p1, :cond_4

    .line 65
    .line 66
    return v2

    .line 67
    :cond_4
    iput-object v1, p0, Ld0/a;->b:Ld0/c;

    .line 68
    .line 69
    const/4 p1, 0x0

    .line 70
    return p1
.end method
