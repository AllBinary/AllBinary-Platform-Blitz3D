; jpackage org.allbinary.game
; jclass PlayerType extends Object
; jfield PlayerType id name
Global PlayerType__sinit% = 0
Function PlayerType__clinit%()
    If (PlayerType__sinit <> 0) Then
        Return 0
    EndIf
    PlayerType__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PlayerType__initFields%(this%)
    PlayerType__uset_name(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerType__init_2%(this%, p_name%, p_value%)
    Local l_name%, l_value%
    l_name = p_name
    l_value = p_value
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerType__initFields(this)
    PlayerType__uset_name(this, l_name)
    PlayerType__uset_id(this, l_value)
    Return 0
    Return 0
End Function
Function PlayerType__new_2%(p_name%, p_value%)
    Local this%
    PlayerType__clinit()
    this = jnew(jcid_PlayerType, jsize_PlayerType)
    PlayerType__init_2(this, p_name, p_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PlayerType__m_getId_0%(this%)
    Return PlayerType__uget_id(this)
    Return 0
    Return 0
End Function
Function PlayerType__m_getName_0%(this%)
    Return PlayerType__uget_name(this)
    Return 0
    Return 0
End Function
Function PlayerType__m_toString_0%(this%)
    Return jm_getName_0(this)
    Return 0
    Return 0
End Function

