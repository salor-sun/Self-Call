.class public final synthetic LM1/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/u$a;


# instance fields
.field public final synthetic a:LM1/b$a;

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:Z


# direct methods
.method public synthetic constructor <init>(LM1/b$a;IIZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM1/q;->a:LM1/b$a;

    iput p2, p0, LM1/q;->b:I

    iput p3, p0, LM1/q;->c:I

    iput-boolean p4, p0, LM1/q;->d:Z

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget-object v0, p0, LM1/q;->a:LM1/b$a;

    iget v1, p0, LM1/q;->b:I

    iget v2, p0, LM1/q;->c:I

    iget-boolean v3, p0, LM1/q;->d:Z

    check-cast p1, LM1/b;

    invoke-static {v0, v1, v2, v3, p1}, LM1/x0;->J0(LM1/b$a;IIZLM1/b;)V

    return-void
.end method
