.class public final synthetic LR2/x5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/m;


# instance fields
.field public final synthetic a:LR2/D6;

.field public final synthetic b:LR2/c3$g;


# direct methods
.method public synthetic constructor <init>(LR2/D6;LR2/c3$g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/x5;->a:LR2/D6;

    iput-object p2, p0, LR2/x5;->b:LR2/c3$g;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/x5;->a:LR2/D6;

    iget-object v1, p0, LR2/x5;->b:LR2/c3$g;

    check-cast p1, LR2/I6;

    invoke-static {v0, v1, p1}, LR2/D6;->C3(LR2/D6;LR2/c3$g;LR2/I6;)V

    return-void
.end method
