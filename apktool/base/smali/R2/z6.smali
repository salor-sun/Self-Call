.class public final synthetic LR2/z6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/D3;

.field public final synthetic r:LR2/D6$d;

.field public final synthetic s:LR2/c3$i;


# direct methods
.method public synthetic constructor <init>(LR2/D3;LR2/D6$d;LR2/c3$i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/z6;->q:LR2/D3;

    iput-object p2, p0, LR2/z6;->r:LR2/D6$d;

    iput-object p3, p0, LR2/z6;->s:LR2/c3$i;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LR2/z6;->q:LR2/D3;

    iget-object v1, p0, LR2/z6;->r:LR2/D6$d;

    iget-object v2, p0, LR2/z6;->s:LR2/c3$i;

    invoke-static {v0, v1, v2}, LR2/D6;->y2(LR2/D3;LR2/D6$d;LR2/c3$i;)V

    return-void
.end method
