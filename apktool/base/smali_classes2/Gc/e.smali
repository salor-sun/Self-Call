.class public final synthetic LGc/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:LGc/f;

.field public final synthetic r:LGc/f$a;


# direct methods
.method public synthetic constructor <init>(LGc/f;LGc/f$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LGc/e;->q:LGc/f;

    iput-object p2, p0, LGc/e;->r:LGc/f$a;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LGc/e;->q:LGc/f;

    iget-object v1, p0, LGc/e;->r:LGc/f$a;

    check-cast p1, Ljava/lang/Throwable;

    invoke-static {v0, v1, p1}, LGc/f$a;->e(LGc/f;LGc/f$a;Ljava/lang/Throwable;)LMa/D;

    move-result-object p1

    return-object p1
.end method
