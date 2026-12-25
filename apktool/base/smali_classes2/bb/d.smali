.class public abstract Lbb/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lib/c;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lbb/d$a;
    }
.end annotation


# static fields
.field public static final w:Ljava/lang/Object;


# instance fields
.field private transient q:Lib/c;

.field protected final r:Ljava/lang/Object;

.field private final s:Ljava/lang/Class;

.field private final t:Ljava/lang/String;

.field private final u:Ljava/lang/String;

.field private final v:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Lbb/d$a;->a()Lbb/d$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lbb/d;->w:Ljava/lang/Object;

    .line 6
    .line 7
    return-void
.end method

.method protected constructor <init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lbb/d;->r:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, Lbb/d;->s:Ljava/lang/Class;

    .line 7
    .line 8
    iput-object p3, p0, Lbb/d;->t:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lbb/d;->u:Ljava/lang/String;

    .line 11
    .line 12
    iput-boolean p5, p0, Lbb/d;->v:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method protected abstract D()Lib/c;
.end method

.method public E()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lbb/d;->r:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public F()Lib/f;
    .locals 2

    .line 1
    iget-object v0, p0, Lbb/d;->s:Ljava/lang/Class;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    iget-boolean v1, p0, Lbb/d;->v:Z

    .line 8
    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    invoke-static {v0}, Lbb/E;->c(Ljava/lang/Class;)Lib/f;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0

    .line 16
    :cond_1
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method protected G()Lib/c;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lbb/d;->o()Lib/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eq v0, p0, :cond_0

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    new-instance v0, LZa/b;

    .line 9
    .line 10
    invoke-direct {v0}, LZa/b;-><init>()V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public H()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lbb/d;->u:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()Ljava/util/List;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lbb/d;->G()Lib/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lib/c;->b()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public e()Lib/n;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lbb/d;->G()Lib/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lib/c;->e()Lib/n;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public getAnnotations()Ljava/util/List;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lbb/d;->G()Lib/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lib/b;->getAnnotations()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lbb/d;->t:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public o()Lib/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lbb/d;->q:Lib/c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lbb/d;->D()Lib/c;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lbb/d;->q:Lib/c;

    .line 10
    .line 11
    :cond_0
    return-object v0
.end method

.method public u(Ljava/util/Map;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lbb/d;->G()Lib/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Lib/c;->u(Ljava/util/Map;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
