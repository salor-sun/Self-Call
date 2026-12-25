.class public final synthetic LR2/I3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/D3$e;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LR2/I6;


# direct methods
.method public synthetic constructor <init>(ILR2/I6;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LR2/I3;->a:I

    iput-object p2, p0, LR2/I3;->b:LR2/I6;

    return-void
.end method


# virtual methods
.method public final a(LR2/c3$f;I)V
    .locals 2

    .line 1
    iget v0, p0, LR2/I3;->a:I

    iget-object v1, p0, LR2/I3;->b:LR2/I6;

    invoke-static {v0, v1, p1, p2}, LR2/D3$d;->z0(ILR2/I6;LR2/c3$f;I)V

    return-void
.end method
