; jpackage org.allbinary.game.midlet
; jclass DemoGameMidletEvent extends AllBinaryEventObject
; jfield DemoGameMidletEvent demoGameMidletState
Global DemoGameMidletEvent__sinit% = 0
Function DemoGameMidletEvent__clinit%()
    If (DemoGameMidletEvent__sinit <> 0) Then
        Return 0
    EndIf
    DemoGameMidletEvent__sinit = 1
    AllBinaryEventObject__clinit()
    Return 0
    Return 0
End Function
Function DemoGameMidletEvent__initFields%(this%)
    Return 0
    Return 0
End Function
Function DemoGameMidletEvent__init_2%(this%, p_anyType%, p_demoGameMidletState%)
    Local l_anyType%, l_demoGameMidletState%
    l_anyType = p_anyType
    l_demoGameMidletState = p_demoGameMidletState
    AllBinaryEventObject__init_1(this, l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoGameMidletEvent__initFields(this)
    DemoGameMidletEvent__uset_demoGameMidletState(this, l_demoGameMidletState)
    Return 0
    Return 0
End Function
Function DemoGameMidletEvent__new_2%(p_anyType%, p_demoGameMidletState%)
    Local this%
    DemoGameMidletEvent__clinit()
    this = jnew(jcid_DemoGameMidletEvent, jsize_DemoGameMidletEvent)
    DemoGameMidletEvent__init_2(this, p_anyType, p_demoGameMidletState)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DemoGameMidletEvent__m_init_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    jm_setSource_1__hO__xAny(this, l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoGameMidletEvent__m_setDemoGameMidletState_1__pO%(this%, p_demoGameMidletState%)
    Local l_demoGameMidletState%
    l_demoGameMidletState = p_demoGameMidletState
    DemoGameMidletEvent__uset_demoGameMidletState(this, l_demoGameMidletState)
    Return 0
    Return 0
End Function
Function DemoGameMidletEvent__m_getDemoGameMidletState_0%(this%)
    Return DemoGameMidletEvent__uget_demoGameMidletState(this)
    Return 0
    Return 0
End Function

