.class public final synthetic LR2/x2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/m;


# instance fields
.field public final synthetic a:LR2/w2$c;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(LR2/w2$c;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/x2;->a:LR2/w2$c;

    iput-boolean p2, p0, LR2/x2;->b:Z

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/x2;->a:LR2/w2$c;

    iget-boolean v1, p0, LR2/x2;->b:Z

    check-cast p1, LR2/A$c;

    invoke-static {v0, v1, p1}, LR2/w2$c;->q(LR2/w2$c;ZLR2/A$c;)V

    return-void
.end method
