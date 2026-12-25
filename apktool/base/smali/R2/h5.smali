.class public final synthetic LR2/h5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/m;


# instance fields
.field public final synthetic a:LR2/D6;

.field public final synthetic b:LD1/a0;


# direct methods
.method public synthetic constructor <init>(LR2/D6;LD1/a0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/h5;->a:LR2/D6;

    iput-object p2, p0, LR2/h5;->b:LD1/a0;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/h5;->a:LR2/D6;

    iget-object v1, p0, LR2/h5;->b:LD1/a0;

    check-cast p1, LR2/I6;

    invoke-static {v0, v1, p1}, LR2/D6;->D3(LR2/D6;LD1/a0;LR2/I6;)V

    return-void
.end method
