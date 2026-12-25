.class public final synthetic LR2/G4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/H4$a;

.field public final synthetic r:LR2/c3$i;

.field public final synthetic s:Z

.field public final synthetic t:LR2/c3$g;


# direct methods
.method public synthetic constructor <init>(LR2/H4$a;LR2/c3$i;ZLR2/c3$g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/G4;->q:LR2/H4$a;

    iput-object p2, p0, LR2/G4;->r:LR2/c3$i;

    iput-boolean p3, p0, LR2/G4;->s:Z

    iput-object p4, p0, LR2/G4;->t:LR2/c3$g;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LR2/G4;->q:LR2/H4$a;

    iget-object v1, p0, LR2/G4;->r:LR2/c3$i;

    iget-boolean v2, p0, LR2/G4;->s:Z

    iget-object v3, p0, LR2/G4;->t:LR2/c3$g;

    invoke-static {v0, v1, v2, v3}, LR2/H4$a;->c(LR2/H4$a;LR2/c3$i;ZLR2/c3$g;)V

    return-void
.end method
