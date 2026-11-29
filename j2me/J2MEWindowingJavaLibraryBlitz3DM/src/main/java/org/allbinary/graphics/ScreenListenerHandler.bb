; jpackage org.allbinary.graphics
; jclass ScreenListenerHandler extends Object
; jfield ScreenListenerHandler screenListenerInterface
Global ScreenListenerHandler__sinit% = 0
Global ScreenListenerHandler__sv_instance% = 0
Function ScreenListenerHandler__sget_instance%()
    ScreenListenerHandler__clinit()
    Return ScreenListenerHandler__sv_instance
    Return 0
End Function
Function ScreenListenerHandler__sset_instance%(v%)
    ScreenListenerHandler__clinit()
    ScreenListenerHandler__sv_instance = v
    Return v
    Return 0
End Function
Function ScreenListenerHandler__clinit%()
    If (ScreenListenerHandler__sinit <> 0) Then
        Return 0
    EndIf
    ScreenListenerHandler__sinit = 1
    Object__clinit()
    ScreenListenerHandler__sv_instance = ScreenListenerHandler__new_0()
    Return 0
    Return 0
End Function
Function ScreenListenerHandler__initFields%(this%)
    ScreenListenerHandler__uset_screenListenerInterface(this, ScreenEmptyListener__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ScreenListenerHandler__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ScreenListenerHandler__initFields(this)
    Return 0
End Function
Function ScreenListenerHandler__new_0%()
    Local this%
    ScreenListenerHandler__clinit()
    this = jnew(jcid_ScreenListenerHandler, jsize_ScreenListenerHandler)
    ScreenListenerHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScreenListenerHandler__s_getInstance_0%()
    ScreenListenerHandler__clinit()
    Return ScreenListenerHandler__sget_instance()
    Return 0
    Return 0
End Function
Function ScreenListenerHandler__m_setListener_1__pO%(this%, p_screenListenerInterface%)
    Local l_screenListenerInterface%
    l_screenListenerInterface = p_screenListenerInterface
    ScreenListenerHandler__uset_screenListenerInterface(this, l_screenListenerInterface)
    Return 0
    Return 0
End Function
Function ScreenListenerHandler__m_fireWithState_1__pZ%(this%, p_isFullScreen%)
    Local l_isFullScreen%
    l_isFullScreen = p_isFullScreen
    jm_onFullScreen_1__hZ(ScreenListenerHandler__uget_screenListenerInterface(this), l_isFullScreen)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ScreenListenerHandler__m_fire_0%(this%)
    jm_onFullScreenDisplay_0(ScreenListenerHandler__uget_screenListenerInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

