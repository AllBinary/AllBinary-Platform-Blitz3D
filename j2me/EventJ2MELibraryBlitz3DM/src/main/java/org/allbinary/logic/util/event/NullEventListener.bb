; jpackage org.allbinary.logic.util.event
; jclass NullEventListener extends Object implements EventListenerInterface
Global NullEventListener__sinit% = 0
Global NullEventListener__sv_NULL_EVENT_LISTENER% = 0
Function NullEventListener__sget_NULL_EVENT_LISTENER%()
    NullEventListener__clinit()
    Return NullEventListener__sv_NULL_EVENT_LISTENER
    Return 0
End Function
Function NullEventListener__sset_NULL_EVENT_LISTENER%(v%)
    NullEventListener__clinit()
    NullEventListener__sv_NULL_EVENT_LISTENER = v
    Return v
    Return 0
End Function
Function NullEventListener__clinit%()
    If (NullEventListener__sinit <> 0) Then
        Return 0
    EndIf
    NullEventListener__sinit = 1
    Object__clinit()
    NullEventListener__sv_NULL_EVENT_LISTENER = NullEventListener__new_0()
    Return 0
    Return 0
End Function
Function NullEventListener__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullEventListener__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullEventListener__initFields(this)
    Return 0
End Function
Function NullEventListener__new_0%()
    Local this%
    NullEventListener__clinit()
    this = jnew(jcid_NullEventListener, jsize_NullEventListener)
    NullEventListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullEventListener__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    Return 0
    Return 0
End Function

