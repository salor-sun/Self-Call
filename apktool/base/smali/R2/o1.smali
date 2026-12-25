.class public final synthetic LR2/o1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/u$a;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LR2/o1;->a:I

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, LR2/o1;->a:I

    check-cast p1, LD1/N$d;

    invoke-static {v0, p1}, LR2/N1;->q1(ILD1/N$d;)V

    return-void
.end method
