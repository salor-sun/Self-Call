.class public final synthetic LR2/p2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/u$b;


# instance fields
.field public final synthetic a:LR2/w2;


# direct methods
.method public synthetic constructor <init>(LR2/w2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/p2;->a:LR2/w2;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;LD1/r;)V
    .locals 1

    .line 1
    iget-object v0, p0, LR2/p2;->a:LR2/w2;

    check-cast p1, LD1/N$d;

    invoke-static {v0, p1, p2}, LR2/w2;->j1(LR2/w2;LD1/N$d;LD1/r;)V

    return-void
.end method
