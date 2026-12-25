.class public final synthetic LN1/O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LN1/z$d;

.field public final synthetic r:LN1/z$a;


# direct methods
.method public synthetic constructor <init>(LN1/z$d;LN1/z$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN1/O;->q:LN1/z$d;

    iput-object p2, p0, LN1/O;->r:LN1/z$a;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LN1/O;->q:LN1/z$d;

    iget-object v1, p0, LN1/O;->r:LN1/z$a;

    invoke-static {v0, v1}, LN1/P;->C(LN1/z$d;LN1/z$a;)V

    return-void
.end method
