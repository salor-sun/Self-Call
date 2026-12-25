.class public final synthetic LR2/S;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/N1$d;


# instance fields
.field public final synthetic a:LR2/N1;

.field public final synthetic b:I

.field public final synthetic c:LD1/A;


# direct methods
.method public synthetic constructor <init>(LR2/N1;ILD1/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/S;->a:LR2/N1;

    iput p2, p0, LR2/S;->b:I

    iput-object p3, p0, LR2/S;->c:LD1/A;

    return-void
.end method


# virtual methods
.method public final a(LR2/r;I)V
    .locals 3

    .line 1
    iget-object v0, p0, LR2/S;->a:LR2/N1;

    iget v1, p0, LR2/S;->b:I

    iget-object v2, p0, LR2/S;->c:LD1/A;

    invoke-static {v0, v1, v2, p1, p2}, LR2/N1;->N0(LR2/N1;ILD1/A;LR2/r;I)V

    return-void
.end method
