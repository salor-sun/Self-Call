.class public final synthetic LU9/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Lexpo/modules/kotlin/jni/PromiseImpl;

.field public final synthetic r:LU9/e;

.field public final synthetic s:Ljava/lang/String;

.field public final synthetic t:[Ljava/lang/Object;

.field public final synthetic u:LL9/c;


# direct methods
.method public synthetic constructor <init>(Lexpo/modules/kotlin/jni/PromiseImpl;LU9/e;Ljava/lang/String;[Ljava/lang/Object;LL9/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LU9/d;->q:Lexpo/modules/kotlin/jni/PromiseImpl;

    iput-object p2, p0, LU9/d;->r:LU9/e;

    iput-object p3, p0, LU9/d;->s:Ljava/lang/String;

    iput-object p4, p0, LU9/d;->t:[Ljava/lang/Object;

    iput-object p5, p0, LU9/d;->u:LL9/c;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, LU9/d;->q:Lexpo/modules/kotlin/jni/PromiseImpl;

    iget-object v1, p0, LU9/d;->r:LU9/e;

    iget-object v2, p0, LU9/d;->s:Ljava/lang/String;

    iget-object v3, p0, LU9/d;->t:[Ljava/lang/Object;

    iget-object v4, p0, LU9/d;->u:LL9/c;

    invoke-static {v0, v1, v2, v3, v4}, LU9/e;->o(Lexpo/modules/kotlin/jni/PromiseImpl;LU9/e;Ljava/lang/String;[Ljava/lang/Object;LL9/c;)LMa/D;

    move-result-object v0

    return-object v0
.end method
