.class public final synthetic LM1/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/u$a;


# instance fields
.field public final synthetic a:LM1/b$a;

.field public final synthetic b:Z

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(LM1/b$a;ZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM1/f;->a:LM1/b$a;

    iput-boolean p2, p0, LM1/f;->b:Z

    iput p3, p0, LM1/f;->c:I

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, LM1/f;->a:LM1/b$a;

    iget-boolean v1, p0, LM1/f;->b:Z

    iget v2, p0, LM1/f;->c:I

    check-cast p1, LM1/b;

    invoke-static {v0, v1, v2, p1}, LM1/x0;->M1(LM1/b$a;ZILM1/b;)V

    return-void
.end method
