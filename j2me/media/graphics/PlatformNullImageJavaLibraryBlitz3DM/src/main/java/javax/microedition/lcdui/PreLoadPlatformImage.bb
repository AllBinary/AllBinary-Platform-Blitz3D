; jpackage javax.microedition.lcdui
; jclass PreLoadPlatformImage extends PlatformImage
Global PreLoadPlatformImage__sinit% = 0
Global PreLoadPlatformImage__sv_instance% = 0
Function PreLoadPlatformImage__sget_instance%()
    PreLoadPlatformImage__clinit()
    Return PreLoadPlatformImage__sv_instance
    Return 0
End Function
Function PreLoadPlatformImage__sset_instance%(v%)
    PreLoadPlatformImage__clinit()
    PreLoadPlatformImage__sv_instance = v
    Return v
    Return 0
End Function
Function PreLoadPlatformImage__clinit%()
    If (PreLoadPlatformImage__sinit <> 0) Then
        Return 0
    EndIf
    PreLoadPlatformImage__sinit = 1
    PlatformImage__clinit()
    PreLoadPlatformImage__sv_instance = PreLoadPlatformImage__new_0()
    Return 0
    Return 0
End Function
Function PreLoadPlatformImage__initFields%(this%)
    Return 0
    Return 0
End Function
Function PreLoadPlatformImage__init_0%(this%)
    PlatformImage__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PreLoadPlatformImage__initFields(this)
    Return 0
End Function
Function PreLoadPlatformImage__new_0%()
    Local this%
    PreLoadPlatformImage__clinit()
    this = jnew(jcid_PreLoadPlatformImage, jsize_PreLoadPlatformImage)
    PreLoadPlatformImage__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PreLoadPlatformImage__s_getInstance_0%()
    PreLoadPlatformImage__clinit()
    Return PreLoadPlatformImage__sget_instance()
    Return 0
    Return 0
End Function

