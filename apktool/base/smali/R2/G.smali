.class public final synthetic LR2/G;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/m;


# instance fields
.field public final synthetic a:LR2/N1;


# direct methods
.method public synthetic constructor <init>(LR2/N1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/G;->a:LR2/N1;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LR2/G;->a:LR2/N1;

    check-cast p1, LR2/A$c;

    invoke-static {v0, p1}, LR2/N1;->w1(LR2/N1;LR2/A$c;)V

    return-void
.end method
