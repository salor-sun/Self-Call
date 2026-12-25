.class public final synthetic LR2/L;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/N1$d;


# instance fields
.field public final synthetic a:LR2/N1;

.field public final synthetic b:LD1/A;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(LR2/N1;LD1/A;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/L;->a:LR2/N1;

    iput-object p2, p0, LR2/L;->b:LD1/A;

    iput-boolean p3, p0, LR2/L;->c:Z

    return-void
.end method


# virtual methods
.method public final a(LR2/r;I)V
    .locals 3

    .line 1
    iget-object v0, p0, LR2/L;->a:LR2/N1;

    iget-object v1, p0, LR2/L;->b:LD1/A;

    iget-boolean v2, p0, LR2/L;->c:Z

    invoke-static {v0, v1, v2, p1, p2}, LR2/N1;->w2(LR2/N1;LD1/A;ZLR2/r;I)V

    return-void
.end method
