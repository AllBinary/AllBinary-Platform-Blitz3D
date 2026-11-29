; jpackage org.allbinary.input.automation.actions.script.condition.processors.input
; jclass KeyCharDefaultComboBoxModelFactory extends Object
Global KeyCharDefaultComboBoxModelFactory__sinit% = 0
Function KeyCharDefaultComboBoxModelFactory__clinit%()
    If (KeyCharDefaultComboBoxModelFactory__sinit <> 0) Then
        Return 0
    EndIf
    KeyCharDefaultComboBoxModelFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function KeyCharDefaultComboBoxModelFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function KeyCharDefaultComboBoxModelFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyCharDefaultComboBoxModelFactory__initFields(this)
    Return 0
    Return 0
End Function
Function KeyCharDefaultComboBoxModelFactory__new_0%()
    Local this%
    KeyCharDefaultComboBoxModelFactory__clinit()
    this = jnew(jcid_KeyCharDefaultComboBoxModelFactory, jsize_KeyCharDefaultComboBoxModelFactory)
    KeyCharDefaultComboBoxModelFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function KeyCharDefaultComboBoxModelFactory__s_getInstance_0%()
    Local l_defaultComboBoxModel%, l_keyArray%, l_index%, jfirst_N66921%, l_nextKey%, l_keyStroke%
    Local l_keyChar%
    KeyCharDefaultComboBoxModelFactory__clinit()
    l_defaultComboBoxModel = DefaultComboBoxModel__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keyArray = KeySingletonFactory__s_getArray_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N66921 = 1
    Repeat
        If (Not jfirst_N66921) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N66921 = 0
        If (Not (l_index < jr_alen(l_keyArray))) Then
            Exit
        EndIf
        l_nextKey = jr_aget(l_keyArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_keyStroke = KeyStroke__s_getKeyStroke_2__hII(jm_intValue_0(l_nextKey), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_keyChar = KeyStrokeMap__s_getChar_1__hO(l_keyStroke)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addElement_1__hS(l_defaultComboBoxModel, jr_strOfChar(l_keyChar))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_defaultComboBoxModel
    Return 0
    Return 0
End Function

