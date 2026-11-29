; jpackage org.allbinary.logic.util.event
; jclass AllBinaryEventObject extends Object
; jfield AllBinaryEventObject source
Global AllBinaryEventObject__sinit% = 0
Global AllBinaryEventObject__sv_NULL_EVENT% = 0
Function AllBinaryEventObject__sget_NULL_EVENT%()
    AllBinaryEventObject__clinit()
    Return AllBinaryEventObject__sv_NULL_EVENT
    Return 0
End Function
Function AllBinaryEventObject__sset_NULL_EVENT%(v%)
    AllBinaryEventObject__clinit()
    AllBinaryEventObject__sv_NULL_EVENT = v
    Return v
    Return 0
End Function
Function AllBinaryEventObject__clinit%()
    If (AllBinaryEventObject__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryEventObject__sinit = 1
    Object__clinit()
    AllBinaryEventObject__sv_NULL_EVENT = AllBinaryEventObject__new_1(jgetf_NULL_OBJECT(NullUtil__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function AllBinaryEventObject__initFields%(this%)
    Return 0
    Return 0
End Function
Function AllBinaryEventObject__init_1%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryEventObject__initFields(this)
    AllBinaryEventObject__uset_source(this, l_anyType)
    Return 0
    Return 0
End Function
Function AllBinaryEventObject__new_1%(p_anyType%)
    Local this%
    AllBinaryEventObject__clinit()
    this = jnew(jcid_AllBinaryEventObject, jsize_AllBinaryEventObject)
    AllBinaryEventObject__init_1(this, p_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryEventObject__m_getSource_0%(this%)
    Return AllBinaryEventObject__uget_source(this)
    Return 0
    Return 0
End Function
Function AllBinaryEventObject__m_setSource_1__pO%(this%, p_source%)
    Local l_source%
    l_source = p_source
    AllBinaryEventObject__uset_source(this, l_source)
    Return 0
    Return 0
End Function

