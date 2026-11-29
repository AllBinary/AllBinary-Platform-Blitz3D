; jpackage org.allbinary.graphics.form
; jclass ScreenInfo extends Object
; jfield ScreenInfo SMALL_WIDTH SMALL_HEIGHT MEDIUM_WIDTH MEDIUM_HEIGHT
Global ScreenInfo__sinit% = 0
Global ScreenInfo__sv_instance% = 0
Function ScreenInfo__sget_instance%()
    ScreenInfo__clinit()
    Return ScreenInfo__sv_instance
    Return 0
End Function
Function ScreenInfo__sset_instance%(v%)
    ScreenInfo__clinit()
    ScreenInfo__sv_instance = v
    Return v
    Return 0
End Function
Function ScreenInfo__clinit%()
    If (ScreenInfo__sinit <> 0) Then
        Return 0
    EndIf
    ScreenInfo__sinit = 1
    Object__clinit()
    ScreenInfo__sv_instance = ScreenInfo__new_0()
    Return 0
    Return 0
End Function
Function ScreenInfo__initFields%(this%)
    ScreenInfo__uset_SMALL_WIDTH(this, 320)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScreenInfo__uset_SMALL_HEIGHT(this, 240)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScreenInfo__uset_MEDIUM_WIDTH(this, 800)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScreenInfo__uset_MEDIUM_HEIGHT(this, 600)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ScreenInfo__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ScreenInfo__initFields(this)
    Return 0
End Function
Function ScreenInfo__new_0%()
    Local this%
    ScreenInfo__clinit()
    this = jnew(jcid_ScreenInfo, jsize_ScreenInfo)
    ScreenInfo__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScreenInfo__s_getInstance_0%()
    ScreenInfo__clinit()
    Return ScreenInfo__sget_instance()
    Return 0
    Return 0
End Function

