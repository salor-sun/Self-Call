.class public final synthetic LHa/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA7/b;


# instance fields
.field public final synthetic a:LL9/s;

.field public final synthetic b:LX7/c;

.field public final synthetic c:LHa/e;


# direct methods
.method public synthetic constructor <init>(LL9/s;LX7/c;LHa/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LHa/c;->a:LL9/s;

    iput-object p2, p0, LHa/c;->b:LX7/c;

    iput-object p3, p0, LHa/c;->c:LHa/e;

    return-void
.end method


# virtual methods
.method public final a(LA7/f;)V
    .locals 3

    .line 1
    iget-object v0, p0, LHa/c;->a:LL9/s;

    iget-object v1, p0, LHa/c;->b:LX7/c;

    iget-object v2, p0, LHa/c;->c:LHa/e;

    invoke-static {v0, v1, v2, p1}, LHa/e;->n(LL9/s;LX7/c;LHa/e;LA7/f;)V

    return-void
.end method
