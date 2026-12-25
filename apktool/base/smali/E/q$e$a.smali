.class final LE/q$e$a;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/q$e;->t(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Lab/a;


# direct methods
.method constructor <init>(Lab/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/q$e$a;->r:Lab/a;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(J)V
    .locals 0

    .line 1
    iget-object p1, p0, LE/q$e$a;->r:Lab/a;

    .line 2
    .line 3
    invoke-interface {p1}, Lab/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, LZ/e;

    .line 2
    .line 3
    invoke-virtual {p1}, LZ/e;->t()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    invoke-virtual {p0, v0, v1}, LE/q$e$a;->a(J)V

    .line 8
    .line 9
    .line 10
    sget-object p1, LMa/D;->a:LMa/D;

    .line 11
    .line 12
    return-object p1
.end method
