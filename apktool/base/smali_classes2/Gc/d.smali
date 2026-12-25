.class public final synthetic LGc/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/o;


# instance fields
.field public final synthetic q:LGc/f;

.field public final synthetic r:LGc/f$a;


# direct methods
.method public synthetic constructor <init>(LGc/f;LGc/f$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LGc/d;->q:LGc/f;

    iput-object p2, p0, LGc/d;->r:LGc/f$a;

    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LGc/d;->q:LGc/f;

    iget-object v1, p0, LGc/d;->r:LGc/f$a;

    check-cast p1, Ljava/lang/Throwable;

    check-cast p2, LMa/D;

    check-cast p3, LQa/i;

    invoke-static {v0, v1, p1, p2, p3}, LGc/f$a;->d(LGc/f;LGc/f$a;Ljava/lang/Throwable;LMa/D;LQa/i;)LMa/D;

    move-result-object p1

    return-object p1
.end method
