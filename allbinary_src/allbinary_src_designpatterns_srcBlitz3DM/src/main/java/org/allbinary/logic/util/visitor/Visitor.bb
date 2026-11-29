; jpackage org.allbinary.logic.util.visitor
; jclass Visitor extends Object implements VisitorInterface
; jfield Visitor nullUtil
Global Visitor__sinit% = 0
Global Visitor__sv_instance% = 0
Function Visitor__sget_instance%()
    Visitor__clinit()
    Return Visitor__sv_instance
    Return 0
End Function
Function Visitor__sset_instance%(v%)
    Visitor__clinit()
    Visitor__sv_instance = v
    Return v
    Return 0
End Function
Function Visitor__clinit%()
    If (Visitor__sinit <> 0) Then
        Return 0
    EndIf
    Visitor__sinit = 1
    Object__clinit()
    Visitor__sv_instance = Visitor__new_0()
    Return 0
    Return 0
End Function
Function Visitor__initFields%(this%)
    Visitor__uset_nullUtil(this, NullUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Visitor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return Visitor__initFields(this)
    Return 0
End Function
Function Visitor__new_0%()
    Local this%
    Visitor__clinit()
    this = jnew(jcid_Visitor, jsize_Visitor)
    Visitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Visitor__m_visit_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    Return jgetf_NULL_OBJECT(Visitor__uget_nullUtil(this))
    Return 0
    Return 0
End Function
Function Visitor__s_getInstance_0%()
    Visitor__clinit()
    Return Visitor__sget_instance()
    Return 0
    Return 0
End Function

