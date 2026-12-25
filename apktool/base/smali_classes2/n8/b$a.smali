.class final Ln8/b$a;
.super Lk8/q;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ln8/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# instance fields
.field private final a:Lk8/q;

.field private final b:Lm8/i;


# direct methods
.method public constructor <init>(Lk8/d;Ljava/lang/reflect/Type;Lk8/q;Lm8/i;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lk8/q;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ln8/l;

    .line 5
    .line 6
    invoke-direct {v0, p1, p3, p2}, Ln8/l;-><init>(Lk8/d;Lk8/q;Ljava/lang/reflect/Type;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Ln8/b$a;->a:Lk8/q;

    .line 10
    .line 11
    iput-object p4, p0, Ln8/b$a;->b:Lm8/i;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic b(Ls8/a;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ln8/b$a;->e(Ls8/a;)Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic d(Ls8/c;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Ljava/util/Collection;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Ln8/b$a;->f(Ls8/c;Ljava/util/Collection;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e(Ls8/a;)Ljava/util/Collection;
    .locals 2

    .line 1
    invoke-virtual {p1}, Ls8/a;->x0()Ls8/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Ls8/b;->y:Ls8/b;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Ls8/a;->o0()V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    return-object p1

    .line 14
    :cond_0
    iget-object v0, p0, Ln8/b$a;->b:Lm8/i;

    .line 15
    .line 16
    invoke-interface {v0}, Lm8/i;->a()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Ljava/util/Collection;

    .line 21
    .line 22
    invoke-virtual {p1}, Ls8/a;->a()V

    .line 23
    .line 24
    .line 25
    :goto_0
    invoke-virtual {p1}, Ls8/a;->J()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    iget-object v1, p0, Ln8/b$a;->a:Lk8/q;

    .line 32
    .line 33
    invoke-virtual {v1, p1}, Lk8/q;->b(Ls8/a;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-virtual {p1}, Ls8/a;->o()V

    .line 42
    .line 43
    .line 44
    return-object v0
.end method

.method public f(Ls8/c;Ljava/util/Collection;)V
    .locals 2

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Ls8/c;->P()Ls8/c;

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    invoke-virtual {p1}, Ls8/c;->e()Ls8/c;

    .line 8
    .line 9
    .line 10
    invoke-interface {p2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-object v1, p0, Ln8/b$a;->a:Lk8/q;

    .line 25
    .line 26
    invoke-virtual {v1, p1, v0}, Lk8/q;->d(Ls8/c;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    invoke-virtual {p1}, Ls8/c;->o()Ls8/c;

    .line 31
    .line 32
    .line 33
    return-void
.end method
