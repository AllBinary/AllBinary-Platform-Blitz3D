; jpackage org.allbinary.android
; jclass NullAndroidCanvas extends Object
Global NullAndroidCanvas__sinit% = 0
Global NullAndroidCanvas__sv_NULL_CANVAS% = 0
Function NullAndroidCanvas__sget_NULL_CANVAS%()
    NullAndroidCanvas__clinit()
    Return NullAndroidCanvas__sv_NULL_CANVAS
    Return 0
End Function
Function NullAndroidCanvas__sset_NULL_CANVAS%(v%)
    NullAndroidCanvas__clinit()
    NullAndroidCanvas__sv_NULL_CANVAS = v
    Return v
    Return 0
End Function
Global NullAndroidCanvas__sv_NULL_MEDIA_PLAYER% = 0
Function NullAndroidCanvas__sget_NULL_MEDIA_PLAYER%()
    NullAndroidCanvas__clinit()
    Return NullAndroidCanvas__sv_NULL_MEDIA_PLAYER
    Return 0
End Function
Function NullAndroidCanvas__sset_NULL_MEDIA_PLAYER%(v%)
    NullAndroidCanvas__clinit()
    NullAndroidCanvas__sv_NULL_MEDIA_PLAYER = v
    Return v
    Return 0
End Function
Function NullAndroidCanvas__clinit%()
    If (NullAndroidCanvas__sinit <> 0) Then
        Return 0
    EndIf
    NullAndroidCanvas__sinit = 1
    Object__clinit()
    NullAndroidCanvas__sv_NULL_CANVAS = Canvas__new_0()
    NullAndroidCanvas__sv_NULL_MEDIA_PLAYER = MediaPlayer__new_0()
    Return 0
    Return 0
End Function
Function NullAndroidCanvas__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullAndroidCanvas__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullAndroidCanvas__initFields(this)
    Return 0
End Function
Function NullAndroidCanvas__new_0%()
    Local this%
    NullAndroidCanvas__clinit()
    this = jnew(jcid_NullAndroidCanvas, jsize_NullAndroidCanvas)
    NullAndroidCanvas__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

