; jpackage org.allbinary.game.identification
; jclass CompositeGroup extends Object
; jfield CompositeGroup logUtil groupInterface list
Global CompositeGroup__sinit% = 0
Function CompositeGroup__clinit%()
    If (CompositeGroup__sinit <> 0) Then
        Return 0
    EndIf
    CompositeGroup__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CompositeGroup__initFields%(this%)
    CompositeGroup__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CompositeGroup__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompositeGroup__init_1%(this%, p_groupInterface%)
    Local l_groupInterface%
    l_groupInterface = p_groupInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CompositeGroup__initFields(this)
    CompositeGroup__uset_groupInterface(this, l_groupInterface)
    Return 0
    Return 0
End Function
Function CompositeGroup__new_1%(p_groupInterface%)
    Local this%
    CompositeGroup__clinit()
    this = jnew(jcid_CompositeGroup, jsize_CompositeGroup)
    CompositeGroup__init_1(this, p_groupInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CompositeGroup__m_clear_0%(this%)
    jm_clear_0(CompositeGroup__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompositeGroup__m_add_1__pO%(this%, p_groupInterface%)
    Local l_groupInterface%, l_commonStrings%, l_groupCommonFactory%, l_stringBuffer%
    l_groupInterface = p_groupInterface
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_groupCommonFactory = GroupCommonFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_ADDING_LABEL(l_groupCommonFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(l_groupInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_TO_LABEL(l_groupCommonFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(StringUtil__s_getInstance_0(), CompositeGroup__uget_groupInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(CompositeGroup__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_ADD(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xGroup(CompositeGroup__uget_list(this), l_groupInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompositeGroup__m_isInGroup_1__pO%(this%, p_groupInterface%)
    Local l_groupInterface%
    l_groupInterface = p_groupInterface
    If (jm_contains_1__hO__xGroup(CompositeGroup__uget_list(this), l_groupInterface) <> 0) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompositeGroup__m_getGroup_0%(this%)
    Return CompositeGroup__uget_groupInterface(this)
    Return 0
    Return 0
End Function

