.class public final synthetic LR2/C4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/H4$i;


# instance fields
.field public final synthetic a:LR2/H4;

.field public final synthetic b:LS2/l;


# direct methods
.method public synthetic constructor <init>(LR2/H4;LS2/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/C4;->a:LR2/H4;

    iput-object p2, p0, LR2/C4;->b:LS2/l;

    return-void
.end method


# virtual methods
.method public final a(LR2/c3$g;)V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/C4;->a:LR2/H4;

    iget-object v1, p0, LR2/C4;->b:LS2/l;

    invoke-static {v0, v1, p1}, LR2/H4;->I(LR2/H4;LS2/l;LR2/c3$g;)V

    return-void
.end method
