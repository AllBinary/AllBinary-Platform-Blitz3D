; jpackage org.allbinary.input.automation.actions.script.condition.processors.input
; jclass InputAutomationTypeDefaultComboBoxModelFactory extends Object
Global InputAutomationTypeDefaultComboBoxModelFactory__sinit% = 0
Function InputAutomationTypeDefaultComboBoxModelFactory__clinit%()
    If (InputAutomationTypeDefaultComboBoxModelFactory__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationTypeDefaultComboBoxModelFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InputAutomationTypeDefaultComboBoxModelFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationTypeDefaultComboBoxModelFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationTypeDefaultComboBoxModelFactory__initFields(this)
    Return 0
    Return 0
End Function
Function InputAutomationTypeDefaultComboBoxModelFactory__new_0%()
    Local this%
    InputAutomationTypeDefaultComboBoxModelFactory__clinit()
    this = jnew(jcid_InputAutomationTypeDefaultComboBoxModelFactory, jsize_InputAutomationTypeDefaultComboBoxModelFactory)
    InputAutomationTypeDefaultComboBoxModelFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationTypeDefaultComboBoxModelFactory__s_getInstance_0%()
    Local l_defaultComboBoxModel%, l_set%, l_nameArray%, l_size%, l_index%, jfirst_N67200%
    InputAutomationTypeDefaultComboBoxModelFactory__clinit()
    l_defaultComboBoxModel = DefaultComboBoxModel__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_set = jm_keySet_0(jm_get_0(InputRobotFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nameArray = jm_toArray_0(l_set)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_nameArray)
    l_index = 0
    jfirst_N67200 = 1
    Repeat
        If (Not jfirst_N67200) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67200 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_addElement_1__hO(l_defaultComboBoxModel, jr_aget(l_nameArray, l_index))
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

