; jpackage org.allbinary.graphics
; jclass ScreenEmptyListener extends Object implements ScreenListenerInterface
Global ScreenEmptyListener__sinit% = 0
Function ScreenEmptyListener__clinit%()
    If (ScreenEmptyListener__sinit <> 0) Then
        Return 0
    EndIf
    ScreenEmptyListener__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ScreenEmptyListener__initFields%(this%)
    Return 0
    Return 0
End Function
Function ScreenEmptyListener__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ScreenEmptyListener__initFields(this)
    Return 0
End Function
Function ScreenEmptyListener__new_0%()
    Local this%
    ScreenEmptyListener__clinit()
    this = jnew(jcid_ScreenEmptyListener, jsize_ScreenEmptyListener)
    ScreenEmptyListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScreenEmptyListener__m_onFullScreen_1__pZ%(this%, p_isFullScreen%)
    Local l_isFullScreen%
    l_isFullScreen = p_isFullScreen
    Return 0
    Return 0
End Function
Function ScreenEmptyListener__m_onFullScreenDisplay_0%(this%)
    Return 0
    Return 0
End Function

