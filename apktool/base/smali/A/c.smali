.class public abstract LA/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:LA/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LA/c$a;

    .line 2
    .line 3
    invoke-direct {v0}, LA/c$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LA/c;->a:LA/b;

    .line 7
    .line 8
    return-void
.end method

.method public static final a(I)LA/b;
    .locals 1

    .line 1
    new-instance v0, LA/e;

    .line 2
    .line 3
    int-to-float p0, p0

    .line 4
    invoke-direct {v0, p0}, LA/e;-><init>(F)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public static final b(F)LA/b;
    .locals 2

    .line 1
    new-instance v0, LA/d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LA/d;-><init>(FLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method
