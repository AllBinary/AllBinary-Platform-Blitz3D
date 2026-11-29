; jpackage org.allbinary.graphics
; jclass ResizableListenerHandler extends Object
Global ResizableListenerHandler__sinit% = 0
Global ResizableListenerHandler__sv_instance% = 0
Function ResizableListenerHandler__sget_instance%()
    ResizableListenerHandler__clinit()
    Return ResizableListenerHandler__sv_instance
    Return 0
End Function
Function ResizableListenerHandler__sset_instance%(v%)
    ResizableListenerHandler__clinit()
    ResizableListenerHandler__sv_instance = v
    Return v
    Return 0
End Function
Function ResizableListenerHandler__clinit%()
    If (ResizableListenerHandler__sinit <> 0) Then
        Return 0
    EndIf
    ResizableListenerHandler__sinit = 1
    Object__clinit()
    ResizableListenerHandler__sv_instance = ResizableListenerHandler__new_0()
    Return 0
    Return 0
End Function
Function ResizableListenerHandler__initFields%(this%)
    Return 0
    Return 0
End Function
Function ResizableListenerHandler__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ResizableListenerHandler__initFields(this)
    Return 0
End Function
Function ResizableListenerHandler__new_0%()
    Local this%
    ResizableListenerHandler__clinit()
    this = jnew(jcid_ResizableListenerHandler, jsize_ResizableListenerHandler)
    ResizableListenerHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ResizableListenerHandler__s_getInstance_0%()
    ResizableListenerHandler__clinit()
    Return ResizableListenerHandler__sget_instance()
    Return 0
    Return 0
End Function
Function ResizableListenerHandler__m_setListener_1__pO%(this%, p_resizableListenerInterface%)
    Local l_resizableListenerInterface%
    l_resizableListenerInterface = p_resizableListenerInterface
    Return 0
    Return 0
End Function
Function ResizableListenerHandler__m_fire_1__pZ%(this%, p_isFullScreen%)
    Local l_isFullScreen%
    l_isFullScreen = p_isFullScreen
    Return 0
    Return 0
End Function
Function ResizableListenerHandler__m_fireEvent_1__pZ%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Return 0
    Return 0
End Function

