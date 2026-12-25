.class public final Lb8/r$a;
.super Lb8/v$a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb8/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lb8/v$a;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic a()Lb8/v;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb8/r$a;->j()Lb8/r;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic c()Lb8/v;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb8/r$a;->k()Lb8/r;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic f(Ljava/lang/Object;Ljava/lang/Object;)Lb8/v$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lb8/r$a;->l(Ljava/lang/Object;Ljava/lang/Object;)Lb8/r$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic g(Ljava/util/Map$Entry;)Lb8/v$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lb8/r$a;->m(Ljava/util/Map$Entry;)Lb8/r$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic h(Ljava/lang/Iterable;)Lb8/v$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lb8/r$a;->n(Ljava/lang/Iterable;)Lb8/r$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public j()Lb8/r;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb8/r$a;->k()Lb8/r;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public k()Lb8/r;
    .locals 3

    .line 1
    iget v0, p0, Lb8/v$a;->c:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lb8/r;->q()Lb8/r;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    iget-object v1, p0, Lb8/v$a;->a:Ljava/util/Comparator;

    .line 11
    .line 12
    if-eqz v1, :cond_2

    .line 13
    .line 14
    iget-boolean v1, p0, Lb8/v$a;->d:Z

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    iget-object v1, p0, Lb8/v$a;->b:[Ljava/lang/Object;

    .line 19
    .line 20
    mul-int/lit8 v0, v0, 0x2

    .line 21
    .line 22
    invoke-static {v1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, Lb8/v$a;->b:[Ljava/lang/Object;

    .line 27
    .line 28
    :cond_1
    iget-object v0, p0, Lb8/v$a;->b:[Ljava/lang/Object;

    .line 29
    .line 30
    iget v1, p0, Lb8/v$a;->c:I

    .line 31
    .line 32
    iget-object v2, p0, Lb8/v$a;->a:Ljava/util/Comparator;

    .line 33
    .line 34
    invoke-static {v0, v1, v2}, Lb8/v$a;->i([Ljava/lang/Object;ILjava/util/Comparator;)V

    .line 35
    .line 36
    .line 37
    :cond_2
    const/4 v0, 0x1

    .line 38
    iput-boolean v0, p0, Lb8/v$a;->d:Z

    .line 39
    .line 40
    new-instance v0, Lb8/M;

    .line 41
    .line 42
    iget-object v1, p0, Lb8/v$a;->b:[Ljava/lang/Object;

    .line 43
    .line 44
    iget v2, p0, Lb8/v$a;->c:I

    .line 45
    .line 46
    invoke-direct {v0, v1, v2}, Lb8/M;-><init>([Ljava/lang/Object;I)V

    .line 47
    .line 48
    .line 49
    return-object v0
.end method

.method public l(Ljava/lang/Object;Ljava/lang/Object;)Lb8/r$a;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lb8/v$a;->f(Ljava/lang/Object;Ljava/lang/Object;)Lb8/v$a;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public m(Ljava/util/Map$Entry;)Lb8/r$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lb8/v$a;->g(Ljava/util/Map$Entry;)Lb8/v$a;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public n(Ljava/lang/Iterable;)Lb8/r$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lb8/v$a;->h(Ljava/lang/Iterable;)Lb8/v$a;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method
