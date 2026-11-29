; jpackage org.allbinary.input.automation.actions.script
; jclass JTreeInterfaceFactory extends Object
; jfield JTreeInterfaceFactory jTreeInterface
Global JTreeInterfaceFactory__sinit% = 0
Global JTreeInterfaceFactory__sv_instance% = 0
Function JTreeInterfaceFactory__sget_instance%()
    JTreeInterfaceFactory__clinit()
    Return JTreeInterfaceFactory__sv_instance
    Return 0
End Function
Function JTreeInterfaceFactory__sset_instance%(v%)
    JTreeInterfaceFactory__clinit()
    JTreeInterfaceFactory__sv_instance = v
    Return v
    Return 0
End Function
Function JTreeInterfaceFactory__clinit%()
    If (JTreeInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    JTreeInterfaceFactory__sinit = 1
    Object__clinit()
    JTreeInterfaceFactory__sv_instance = JTreeInterfaceFactory__new_0()
    Return 0
    Return 0
End Function
Function JTreeInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function JTreeInterfaceFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return JTreeInterfaceFactory__initFields(this)
    Return 0
End Function
Function JTreeInterfaceFactory__new_0%()
    Local this%
    JTreeInterfaceFactory__clinit()
    this = jnew(jcid_JTreeInterfaceFactory, jsize_JTreeInterfaceFactory)
    JTreeInterfaceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function JTreeInterfaceFactory__s_getInstance_0%()
    JTreeInterfaceFactory__clinit()
    Return JTreeInterfaceFactory__sget_instance()
    Return 0
    Return 0
End Function
Function JTreeInterfaceFactory__m_set_1__pO%(this%, p_jTreeInterface%)
    Local l_jTreeInterface%
    l_jTreeInterface = p_jTreeInterface
    JTreeInterfaceFactory__uset_jTreeInterface(this, l_jTreeInterface)
    Return 0
    Return 0
End Function
Function JTreeInterfaceFactory__m_getJTreeInterface_0%(this%)
    Return JTreeInterfaceFactory__uget_jTreeInterface(this)
    Return 0
    Return 0
End Function

