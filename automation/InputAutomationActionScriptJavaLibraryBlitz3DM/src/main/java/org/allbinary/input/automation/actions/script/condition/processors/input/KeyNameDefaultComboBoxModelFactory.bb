; jpackage org.allbinary.input.automation.actions.script.condition.processors.input
; jclass KeyNameDefaultComboBoxModelFactory extends Object
Global KeyNameDefaultComboBoxModelFactory__sinit% = 0
Function KeyNameDefaultComboBoxModelFactory__clinit%()
    If (KeyNameDefaultComboBoxModelFactory__sinit <> 0) Then
        Return 0
    EndIf
    KeyNameDefaultComboBoxModelFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function KeyNameDefaultComboBoxModelFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function KeyNameDefaultComboBoxModelFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyNameDefaultComboBoxModelFactory__initFields(this)
    Return 0
    Return 0
End Function
Function KeyNameDefaultComboBoxModelFactory__new_0%()
    Local this%
    KeyNameDefaultComboBoxModelFactory__clinit()
    this = jnew(jcid_KeyNameDefaultComboBoxModelFactory, jsize_KeyNameDefaultComboBoxModelFactory)
    KeyNameDefaultComboBoxModelFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function KeyNameDefaultComboBoxModelFactory__s_getInstance_0%()
    Local l_defaultComboBoxModel%, l_keyArray%, l_index%, jfirst_N66702%, l_keyAsString%
    KeyNameDefaultComboBoxModelFactory__clinit()
    l_defaultComboBoxModel = DefaultComboBoxModel__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keyArray = KeySingletonFactory__s_getArray_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N66702 = 1
    Repeat
        If (Not jfirst_N66702) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N66702 = 0
        If (Not (l_index < jr_alen(l_keyArray))) Then
            Exit
        EndIf
        l_keyAsString = AwtKeyEvent__s_getKeyText_1__hO(jr_aget(l_keyArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addElement_1__hS(l_defaultComboBoxModel, l_keyAsString)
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

