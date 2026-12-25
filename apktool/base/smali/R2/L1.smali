.class public final synthetic LR2/L1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/u$a;


# instance fields
.field public final synthetic a:LR2/N1;


# direct methods
.method public synthetic constructor <init>(LR2/N1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/L1;->a:LR2/N1;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LR2/L1;->a:LR2/N1;

    check-cast p1, LD1/N$d;

    invoke-static {v0, p1}, LR2/N1;->D2(LR2/N1;LD1/N$d;)V

    return-void
.end method
