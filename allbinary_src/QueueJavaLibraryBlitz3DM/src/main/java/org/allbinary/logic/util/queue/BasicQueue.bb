; jpackage org.allbinary.logic.util.queue
; jclass BasicQueue extends Object
; jfield BasicQueue queueVector
Global BasicQueue__sinit% = 0
Function BasicQueue__clinit%()
    If (BasicQueue__sinit <> 0) Then
        Return 0
    EndIf
    BasicQueue__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicQueue__initFields%(this%)
    BasicQueue__uset_queueVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicQueue__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicQueue__initFields(this)
    Return 0
    Return 0
End Function
Function BasicQueue__new_0%()
    Local this%
    BasicQueue__clinit()
    this = jnew(jcid_BasicQueue, jsize_BasicQueue)
    BasicQueue__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicQueue__m_offer_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    jm_add_1__hO(BasicQueue__uget_queueVector(this), l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function BasicQueue__m_remove_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    jm_remove_1__hO(BasicQueue__uget_queueVector(this), l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicQueue__m_removeLast_0%(this%)
    Local l_anyType%
    l_anyType = jm_get_1__hI(BasicQueue__uget_queueVector(this), (jm_size_0(BasicQueue__uget_queueVector(this)) - 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_remove_1__hO(BasicQueue__uget_queueVector(this), l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_anyType
    Return 0
    Return 0
End Function

