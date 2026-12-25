.class public final synthetic LM1/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/u$a;


# instance fields
.field public final synthetic a:LM1/b$a;

.field public final synthetic b:LD1/M;


# direct methods
.method public synthetic constructor <init>(LM1/b$a;LD1/M;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM1/c;->a:LM1/b$a;

    iput-object p2, p0, LM1/c;->b:LD1/M;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, LM1/c;->a:LM1/b$a;

    iget-object v1, p0, LM1/c;->b:LD1/M;

    check-cast p1, LM1/b;

    invoke-static {v0, v1, p1}, LM1/x0;->g1(LM1/b$a;LD1/M;LM1/b;)V

    return-void
.end method
