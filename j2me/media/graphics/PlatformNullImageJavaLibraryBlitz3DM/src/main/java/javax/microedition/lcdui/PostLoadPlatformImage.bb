; jpackage javax.microedition.lcdui
; jclass PostLoadPlatformImage extends PlatformImage
Global PostLoadPlatformImage__sinit% = 0
Global PostLoadPlatformImage__sv_instance% = 0
Function PostLoadPlatformImage__sget_instance%()
    PostLoadPlatformImage__clinit()
    Return PostLoadPlatformImage__sv_instance
    Return 0
End Function
Function PostLoadPlatformImage__sset_instance%(v%)
    PostLoadPlatformImage__clinit()
    PostLoadPlatformImage__sv_instance = v
    Return v
    Return 0
End Function
Function PostLoadPlatformImage__clinit%()
    If (PostLoadPlatformImage__sinit <> 0) Then
        Return 0
    EndIf
    PostLoadPlatformImage__sinit = 1
    PlatformImage__clinit()
    PostLoadPlatformImage__sv_instance = PostLoadPlatformImage__new_0()
    Return 0
    Return 0
End Function
Function PostLoadPlatformImage__initFields%(this%)
    Return 0
    Return 0
End Function
Function PostLoadPlatformImage__init_0%(this%)
    PlatformImage__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PostLoadPlatformImage__initFields(this)
    Return 0
End Function
Function PostLoadPlatformImage__new_0%()
    Local this%
    PostLoadPlatformImage__clinit()
    this = jnew(jcid_PostLoadPlatformImage, jsize_PostLoadPlatformImage)
    PostLoadPlatformImage__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PostLoadPlatformImage__s_getInstance_0%()
    PostLoadPlatformImage__clinit()
    Return PostLoadPlatformImage__sget_instance()
    Return 0
    Return 0
End Function

