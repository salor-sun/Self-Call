.class public final synthetic LR2/s6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/D6$e;

.field public final synthetic r:LR2/D3;

.field public final synthetic s:LR2/c3$g;

.field public final synthetic t:I


# direct methods
.method public synthetic constructor <init>(LR2/D6$e;LR2/D3;LR2/c3$g;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/s6;->q:LR2/D6$e;

    iput-object p2, p0, LR2/s6;->r:LR2/D3;

    iput-object p3, p0, LR2/s6;->s:LR2/c3$g;

    iput p4, p0, LR2/s6;->t:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LR2/s6;->q:LR2/D6$e;

    iget-object v1, p0, LR2/s6;->r:LR2/D3;

    iget-object v2, p0, LR2/s6;->s:LR2/c3$g;

    iget v3, p0, LR2/s6;->t:I

    invoke-static {v0, v1, v2, v3}, LR2/D6;->z3(LR2/D6$e;LR2/D3;LR2/c3$g;I)V

    return-void
.end method
