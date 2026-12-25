.class public abstract synthetic Lexpo/modules/medialibrary/next/permissions/enums/GranularPermission$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lexpo/modules/medialibrary/next/permissions/enums/GranularPermission;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "a"
.end annotation


# static fields
.field public static final synthetic a:[I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    invoke-static {}, Lexpo/modules/medialibrary/next/permissions/enums/GranularPermission;->values()[Lexpo/modules/medialibrary/next/permissions/enums/GranularPermission;

    move-result-object v0

    array-length v0, v0

    new-array v0, v0, [I

    :try_start_0
    sget-object v1, Lexpo/modules/medialibrary/next/permissions/enums/GranularPermission;->AUDIO:Lexpo/modules/medialibrary/next/permissions/enums/GranularPermission;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x1

    aput v2, v0, v1
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :try_start_1
    sget-object v1, Lexpo/modules/medialibrary/next/permissions/enums/GranularPermission;->PHOTO:Lexpo/modules/medialibrary/next/permissions/enums/GranularPermission;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x2

    aput v2, v0, v1
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :try_start_2
    sget-object v1, Lexpo/modules/medialibrary/next/permissions/enums/GranularPermission;->VIDEO:Lexpo/modules/medialibrary/next/permissions/enums/GranularPermission;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x3

    aput v2, v0, v1
    :try_end_2
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2 .. :try_end_2} :catch_2

    :catch_2
    sput-object v0, Lexpo/modules/medialibrary/next/permissions/enums/GranularPermission$a;->a:[I

    return-void
.end method
