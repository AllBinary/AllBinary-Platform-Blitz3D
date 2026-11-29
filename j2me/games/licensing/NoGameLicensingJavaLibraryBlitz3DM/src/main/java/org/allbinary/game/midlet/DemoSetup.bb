; jpackage org.allbinary.game.midlet
; jclass DemoSetup extends Object
Global DemoSetup__sinit% = 0
Function DemoSetup__clinit%()
    If (DemoSetup__sinit <> 0) Then
        Return 0
    EndIf
    DemoSetup__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function DemoSetup__initFields%(this%)
    Return 0
    Return 0
End Function
Function DemoSetup__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DemoSetup__initFields(this)
    Return 0
End Function
Function DemoSetup__new_0%()
    Local this%
    DemoSetup__clinit()
    this = jnew(jcid_DemoSetup, jsize_DemoSetup)
    DemoSetup__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DemoSetup__m_init_1__pO%(this%, p_gameMidlet%)
    Local l_gameMidlet%
    l_gameMidlet = p_gameMidlet
    Return 0
    Return 0
End Function

