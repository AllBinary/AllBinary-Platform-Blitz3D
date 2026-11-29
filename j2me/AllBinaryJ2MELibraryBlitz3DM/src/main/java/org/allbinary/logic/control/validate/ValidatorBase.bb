; jpackage org.allbinary.logic.control.validate
; jclass ValidatorBase extends Object implements ValidatorBaseInterface
Global ValidatorBase__sinit% = 0
Global ValidatorBase__sv_instance% = 0
Function ValidatorBase__sget_instance%()
    ValidatorBase__clinit()
    Return ValidatorBase__sv_instance
    Return 0
End Function
Function ValidatorBase__sset_instance%(v%)
    ValidatorBase__clinit()
    ValidatorBase__sv_instance = v
    Return v
    Return 0
End Function
Function ValidatorBase__clinit%()
    If (ValidatorBase__sinit <> 0) Then
        Return 0
    EndIf
    ValidatorBase__sinit = 1
    Object__clinit()
    ValidatorBase__sv_instance = ValidatorBase__new_0()
    Return 0
    Return 0
End Function
Function ValidatorBase__initFields%(this%)
    Return 0
    Return 0
End Function
Function ValidatorBase__s_getInstance_0%()
    ValidatorBase__clinit()
    Return ValidatorBase__sget_instance()
    Return 0
    Return 0
End Function
Function ValidatorBase__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ValidatorBase__initFields(this)
    Return 0
    Return 0
End Function
Function ValidatorBase__new_0%()
    Local this%
    ValidatorBase__clinit()
    this = jnew(jcid_ValidatorBase, jsize_ValidatorBase)
    ValidatorBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ValidatorBase__m_isValid_0%(this%)
    Return jgetf_TRUE(BooleanFactory__s_getInstance_0())
    Return 0
    Return 0
End Function
Function ValidatorBase__m_validationInfo_0%(this%)
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function ValidatorBase__m_toHashtable_0%(this%)
    Return jgetf_NULL_TABLE(StdUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function ValidatorBase__m_toList_0%(this%)
    Return jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0())
    Return 0
    Return 0
End Function

