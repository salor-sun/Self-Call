.class public final LKc/d$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LKc/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "d"
.end annotation


# instance fields
.field private final q:Ljava/lang/String;

.field private final r:J

.field private final s:Ljava/util/List;

.field private final t:[J

.field final synthetic u:LKc/d;


# direct methods
.method public constructor <init>(LKc/d;Ljava/lang/String;JLjava/util/List;[J)V
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "sources"

    .line 7
    .line 8
    invoke-static {p5, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "lengths"

    .line 12
    .line 13
    invoke-static {p6, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, LKc/d$d;->u:LKc/d;

    .line 17
    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p2, p0, LKc/d$d;->q:Ljava/lang/String;

    .line 22
    .line 23
    iput-wide p3, p0, LKc/d$d;->r:J

    .line 24
    .line 25
    iput-object p5, p0, LKc/d$d;->s:Ljava/util/List;

    .line 26
    .line 27
    iput-object p6, p0, LKc/d$d;->t:[J

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final a()LKc/d$b;
    .locals 4

    .line 1
    iget-object v0, p0, LKc/d$d;->u:LKc/d;

    .line 2
    .line 3
    iget-object v1, p0, LKc/d$d;->q:Ljava/lang/String;

    .line 4
    .line 5
    iget-wide v2, p0, LKc/d$d;->r:J

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2, v3}, LKc/d;->J(Ljava/lang/String;J)LKc/d$b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final b(I)LWc/a0;
    .locals 1

    .line 1
    iget-object v0, p0, LKc/d$d;->s:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LWc/a0;

    .line 8
    .line 9
    return-object p1
.end method

.method public close()V
    .locals 2

    .line 1
    iget-object v0, p0, LKc/d$d;->s:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, LWc/a0;

    .line 18
    .line 19
    invoke-static {v1}, LIc/e;->m(Ljava/io/Closeable;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method
