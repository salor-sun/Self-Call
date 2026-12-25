.class public final synthetic LR2/P1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/N1$d;


# instance fields
.field public final synthetic a:LR2/N1$f;


# direct methods
.method public synthetic constructor <init>(LR2/N1$f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/P1;->a:LR2/N1$f;

    return-void
.end method


# virtual methods
.method public final a(LR2/r;I)V
    .locals 1

    .line 1
    iget-object v0, p0, LR2/P1;->a:LR2/N1$f;

    invoke-static {v0, p1, p2}, LR2/N1$f;->b(LR2/N1$f;LR2/r;I)V

    return-void
.end method
