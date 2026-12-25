.class final Lb8/j$g;
.super Lb8/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb8/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x10
    name = "g"
.end annotation


# instance fields
.field private final q:Ljava/lang/Object;

.field private r:I

.field final synthetic s:Lb8/j;


# direct methods
.method constructor <init>(Lb8/j;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb8/j$g;->s:Lb8/j;

    .line 2
    .line 3
    invoke-direct {p0}, Lb8/e;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p1, p2}, Lb8/j;->b(Lb8/j;I)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lb8/j$g;->q:Ljava/lang/Object;

    .line 11
    .line 12
    iput p2, p0, Lb8/j$g;->r:I

    .line 13
    .line 14
    return-void
.end method

.method private a()V
    .locals 3

    .line 1
    iget v0, p0, Lb8/j$g;->r:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_1

    .line 5
    .line 6
    iget-object v1, p0, Lb8/j$g;->s:Lb8/j;

    .line 7
    .line 8
    invoke-virtual {v1}, Lb8/j;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-ge v0, v1, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, Lb8/j$g;->q:Ljava/lang/Object;

    .line 15
    .line 16
    iget-object v1, p0, Lb8/j$g;->s:Lb8/j;

    .line 17
    .line 18
    iget v2, p0, Lb8/j$g;->r:I

    .line 19
    .line 20
    invoke-static {v1, v2}, Lb8/j;->b(Lb8/j;I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v0, v1}, La8/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-void

    .line 32
    :cond_1
    :goto_0
    iget-object v0, p0, Lb8/j$g;->s:Lb8/j;

    .line 33
    .line 34
    iget-object v1, p0, Lb8/j$g;->q:Ljava/lang/Object;

    .line 35
    .line 36
    invoke-static {v0, v1}, Lb8/j;->k(Lb8/j;Ljava/lang/Object;)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    iput v0, p0, Lb8/j$g;->r:I

    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public getKey()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lb8/j$g;->q:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getValue()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lb8/j$g;->s:Lb8/j;

    .line 2
    .line 3
    invoke-virtual {v0}, Lb8/j;->y()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lb8/j$g;->q:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lb8/I;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0

    .line 20
    :cond_0
    invoke-direct {p0}, Lb8/j$g;->a()V

    .line 21
    .line 22
    .line 23
    iget v0, p0, Lb8/j$g;->r:I

    .line 24
    .line 25
    const/4 v1, -0x1

    .line 26
    if-ne v0, v1, :cond_1

    .line 27
    .line 28
    invoke-static {}, Lb8/I;->b()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    return-object v0

    .line 33
    :cond_1
    iget-object v1, p0, Lb8/j$g;->s:Lb8/j;

    .line 34
    .line 35
    invoke-static {v1, v0}, Lb8/j;->l(Lb8/j;I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    return-object v0
.end method

.method public setValue(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lb8/j$g;->s:Lb8/j;

    .line 2
    .line 3
    invoke-virtual {v0}, Lb8/j;->y()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lb8/j$g;->q:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {p1}, Lb8/I;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_0
    invoke-direct {p0}, Lb8/j$g;->a()V

    .line 21
    .line 22
    .line 23
    iget v0, p0, Lb8/j$g;->r:I

    .line 24
    .line 25
    const/4 v1, -0x1

    .line 26
    if-ne v0, v1, :cond_1

    .line 27
    .line 28
    iget-object v0, p0, Lb8/j$g;->s:Lb8/j;

    .line 29
    .line 30
    iget-object v1, p0, Lb8/j$g;->q:Ljava/lang/Object;

    .line 31
    .line 32
    invoke-virtual {v0, v1, p1}, Lb8/j;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    invoke-static {}, Lb8/I;->b()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    return-object p1

    .line 40
    :cond_1
    iget-object v1, p0, Lb8/j$g;->s:Lb8/j;

    .line 41
    .line 42
    invoke-static {v1, v0}, Lb8/j;->l(Lb8/j;I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iget-object v1, p0, Lb8/j$g;->s:Lb8/j;

    .line 47
    .line 48
    iget v2, p0, Lb8/j$g;->r:I

    .line 49
    .line 50
    invoke-static {v1, v2, p1}, Lb8/j;->g(Lb8/j;ILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    return-object v0
.end method
