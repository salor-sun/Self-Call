.class public final synthetic LR2/E1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/m;


# instance fields
.field public final synthetic a:LR2/N1;

.field public final synthetic b:Z

.field public final synthetic c:Z

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(LR2/N1;ZZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/E1;->a:LR2/N1;

    iput-boolean p2, p0, LR2/E1;->b:Z

    iput-boolean p3, p0, LR2/E1;->c:Z

    iput p4, p0, LR2/E1;->d:I

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget-object v0, p0, LR2/E1;->a:LR2/N1;

    iget-boolean v1, p0, LR2/E1;->b:Z

    iget-boolean v2, p0, LR2/E1;->c:Z

    iget v3, p0, LR2/E1;->d:I

    check-cast p1, LR2/A$c;

    invoke-static {v0, v1, v2, v3, p1}, LR2/N1;->n2(LR2/N1;ZZILR2/A$c;)V

    return-void
.end method
