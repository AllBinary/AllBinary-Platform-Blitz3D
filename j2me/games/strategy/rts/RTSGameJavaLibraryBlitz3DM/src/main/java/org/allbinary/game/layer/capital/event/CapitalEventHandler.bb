; jpackage org.allbinary.game.layer.capital.event
; jclass CapitalEventHandler extends BasicEventHandler
Global CapitalEventHandler__sinit% = 0
Function CapitalEventHandler__clinit%()
    If (CapitalEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    CapitalEventHandler__sinit = 1
    BasicEventHandler__clinit()
    Return 0
    Return 0
End Function
Function CapitalEventHandler__initFields%(this%)
    Return 0
    Return 0
End Function
Function CapitalEventHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CapitalEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function CapitalEventHandler__new_0%()
    Local this%
    CapitalEventHandler__clinit()
    this = jnew(jcid_CapitalEventHandler, jsize_CapitalEventHandler)
    CapitalEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CapitalEventHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_capitalEventListenerInterface%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    l_capitalEventListenerInterface = (l_eventListenerInterface)
    jm_onCapitalChangeEvent_1__hO__xCapitalEvent(l_capitalEventListenerInterface, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

