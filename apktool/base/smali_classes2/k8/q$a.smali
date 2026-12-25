.class Lk8/q$a;
.super Lk8/q;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk8/q;->a()Lk8/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lk8/q;


# direct methods
.method constructor <init>(Lk8/q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lk8/q$a;->a:Lk8/q;

    .line 2
    .line 3
    invoke-direct {p0}, Lk8/q;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public b(Ls8/a;)Ljava/lang/Object;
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
    iget-object v0, p0, Lk8/q$a;->a:Lk8/q;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lk8/q;->b(Ls8/a;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public d(Ls8/c;Ljava/lang/Object;)V
    .locals 1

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
    iget-object v0, p0, Lk8/q$a;->a:Lk8/q;

    .line 8
    .line 9
    invoke-virtual {v0, p1, p2}, Lk8/q;->d(Ls8/c;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
