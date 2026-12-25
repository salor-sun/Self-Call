.class public final synthetic LGc/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/o;


# instance fields
.field public final synthetic q:LGc/j;


# direct methods
.method public synthetic constructor <init>(LGc/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LGc/i;->q:LGc/j;

    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LGc/i;->q:LGc/j;

    check-cast p1, Ljava/lang/Throwable;

    check-cast p2, LMa/D;

    check-cast p3, LQa/i;

    invoke-static {v0, p1, p2, p3}, LGc/j;->f(LGc/j;Ljava/lang/Throwable;LMa/D;LQa/i;)LMa/D;

    move-result-object p1

    return-object p1
.end method
