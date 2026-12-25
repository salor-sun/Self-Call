.class public final synthetic LU9/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lexpo/modules/kotlin/jni/JNIFunctionBody;


# instance fields
.field public final synthetic a:LU9/r;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:LL9/c;


# direct methods
.method public synthetic constructor <init>(LU9/r;Ljava/lang/String;LL9/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LU9/q;->a:LU9/r;

    iput-object p2, p0, LU9/q;->b:Ljava/lang/String;

    iput-object p3, p0, LU9/q;->c:LL9/c;

    return-void
.end method


# virtual methods
.method public final invoke([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LU9/q;->a:LU9/r;

    iget-object v1, p0, LU9/q;->b:Ljava/lang/String;

    iget-object v2, p0, LU9/q;->c:LL9/c;

    invoke-static {v0, v1, v2, p1}, LU9/r;->m(LU9/r;Ljava/lang/String;LL9/c;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
