; jpackage org.allbinary.game.rts.technology.event
; jclass TechEventHandler extends BasicEventHandler
Global TechEventHandler__sinit% = 0
Global TechEventHandler__sv_eventHandler% = 0
Function TechEventHandler__sget_eventHandler%()
    TechEventHandler__clinit()
    Return TechEventHandler__sv_eventHandler
    Return 0
End Function
Function TechEventHandler__sset_eventHandler%(v%)
    TechEventHandler__clinit()
    TechEventHandler__sv_eventHandler = v
    Return v
    Return 0
End Function
Function TechEventHandler__clinit%()
    If (TechEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    TechEventHandler__sinit = 1
    BasicEventHandler__clinit()
    TechEventHandler__sv_eventHandler = TechEventHandler__new_0()
    Return 0
    Return 0
End Function
Function TechEventHandler__initFields%(this%)
    Return 0
    Return 0
End Function
Function TechEventHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TechEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function TechEventHandler__new_0%()
    Local this%
    TechEventHandler__clinit()
    this = jnew(jcid_TechEventHandler, jsize_TechEventHandler)
    TechEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TechEventHandler__s_getInstance_0%()
    TechEventHandler__clinit()
    Return TechEventHandler__sget_eventHandler()
    Return 0
    Return 0
End Function
Function TechEventHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_techEventListenerInterface%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    l_techEventListenerInterface = (l_eventListenerInterface)
    jm_onTechEvent_1__hO__xAllBinaryEventObject(l_techEventListenerInterface, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

