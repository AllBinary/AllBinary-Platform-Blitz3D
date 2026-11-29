; jpackage org.allbinary.game.identification
; jclass Group extends Object implements GroupInterface
; jfield Group name teamId string
Global Group__sinit% = 0
Function Group__clinit%()
    If (Group__sinit <> 0) Then
        Return 0
    EndIf
    Group__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Group__initFields%(this%)
    Group__uset_name(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Group__uset_string(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Group__init_2%(this%, p_teamName%, p_teamId%)
    Local l_teamName%, l_teamId%
    l_teamName = p_teamName
    l_teamId = p_teamId
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Group__initFields(this)
    Group__uset_teamId(this, l_teamId)
    jm_setName_1__hS(this, l_teamName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Group__new_2%(p_teamName%, p_teamId%)
    Local this%
    Group__clinit()
    this = jnew(jcid_Group, jsize_Group)
    Group__init_2(this, p_teamName, p_teamId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Group__m_getGroupName_0%(this%)
    Return Group__uget_name(this)
    Return 0
    Return 0
End Function
Function Group__m_setName_1__pS%(this%, p_name%)
    Local l_name%, l_groupCommonFactory%, l_stringBuffer%
    l_name = p_name
    Group__uset_name(this, l_name)
    l_groupCommonFactory = GroupCommonFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_GROUP_NAME_LABEL(l_groupCommonFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, Group__uget_name(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_ID_LABEL(l_groupCommonFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendshort_1__hI(l_stringBuffer, Group__uget_teamId(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Group__uset_string(this, jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Group__m_getGroupId_0%(this%)
    Return Group__uget_teamId(this)
    Return 0
    Return 0
End Function
Function Group__m_toString_0%(this%)
    Return Group__uget_string(this)
    Return 0
    Return 0
End Function

