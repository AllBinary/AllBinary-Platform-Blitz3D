; jclass AppTest extends Object
Global AppTest__sinit% = 0
Function AppTest__clinit%()
    If (AppTest__sinit <> 0) Then
        Return 0
    EndIf
    AppTest__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AppTest__initFields%(this%)
    Return 0
    Return 0
End Function
Function AppTest__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AppTest__initFields(this)
    Return 0
End Function
Function AppTest__new_0%()
    Local this%
    AppTest__clinit()
    this = jnew(jcid_AppTest, jsize_AppTest)
    AppTest__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AppTest__m_testAddition_0%(this%)
    Assertions__s_assertEquals_2__hII(2, (1 + 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AppTest__m_testStringEquality_0%(this%)
    Local l_expected%, l_actual%
    l_expected = jr_str(jls_ed076287532e8636)
    l_actual = jr_str(jls_ed076287532e8636)
    Assertions__s_assertEquals_2__hSS(l_expected, l_actual)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AppTest__m_testBooleanAssertions_0%(this%)
    Assertions__s_assertTrue_1__hZ(1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Assertions__s_assertFalse_1__hZ(0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_ed076287532e8636 "Hello World!"

