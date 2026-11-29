; jpackage org.allbinary.game.input
; jclass TestInputExample extends Object implements TestInputInterface
; jfield TestInputExample testValue
Global TestInputExample__sinit% = 0
Function TestInputExample__clinit%()
    If (TestInputExample__sinit <> 0) Then
        Return 0
    EndIf
    TestInputExample__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TestInputExample__initFields%(this%)
    Return 0
    Return 0
End Function
Function TestInputExample__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TestInputExample__initFields(this)
    Return 0
End Function
Function TestInputExample__new_0%()
    Local this%
    TestInputExample__clinit()
    this = jnew(jcid_TestInputExample, jsize_TestInputExample)
    TestInputExample__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TestInputExample__m_up_0%(this%)
    Return 0
    Return 0
End Function
Function TestInputExample__m_down_0%(this%)
    Return 0
    Return 0
End Function
Function TestInputExample__m_left_0%(this%)
    TestInputExample__uset_testValue(this, (TestInputExample__uget_testValue(this) + 1))
    Return 0
    Return 0
End Function
Function TestInputExample__m_right_0%(this%)
    TestInputExample__uset_testValue(this, (TestInputExample__uget_testValue(this) - 1))
    Return 0
    Return 0
End Function
Function TestInputExample__m_strafeLeft_0%(this%)
    Return 0
    Return 0
End Function
Function TestInputExample__m_strafeRight_0%(this%)
    Return 0
    Return 0
End Function
Function TestInputExample__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function
Function TestInputExample__m_paintThreed_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function

