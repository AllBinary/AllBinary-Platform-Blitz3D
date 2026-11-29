; jpackage org.allbinary.graphics.color
; jclass BasicColorArrayIndexer extends Object
; jfield BasicColorArrayIndexer basicColorArray circularIndexUtil
Global BasicColorArrayIndexer__sinit% = 0
Function BasicColorArrayIndexer__clinit%()
    If (BasicColorArrayIndexer__sinit <> 0) Then
        Return 0
    EndIf
    BasicColorArrayIndexer__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicColorArrayIndexer__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicColorArrayIndexer__init_1%(this%, p_basicColorArray%)
    Local l_basicColorArray%
    l_basicColorArray = p_basicColorArray
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorArrayIndexer__initFields(this)
    BasicColorArrayIndexer__uset_basicColorArray(this, l_basicColorArray)
    BasicColorArrayIndexer__uset_circularIndexUtil(this, CircularIndexUtil__s_createInstance_1__hI(jr_alen(BasicColorArrayIndexer__uget_basicColorArray(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicColorArrayIndexer__new_1%(p_basicColorArray%)
    Local this%
    BasicColorArrayIndexer__clinit()
    this = jnew(jcid_BasicColorArrayIndexer, jsize_BasicColorArrayIndexer)
    BasicColorArrayIndexer__init_1(this, p_basicColorArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicColorArrayIndexer__m_next_0%(this%)
    jm_next_0(BasicColorArrayIndexer__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicColorArrayIndexer__m_get_0%(this%)
    Return jr_aget(BasicColorArrayIndexer__uget_basicColorArray(this), jm_getIndex_0(BasicColorArrayIndexer__uget_circularIndexUtil(this)))
    Return 0
    Return 0
End Function
Function BasicColorArrayIndexer__m_getBasicColorArray_0%(this%)
    Return BasicColorArrayIndexer__uget_basicColorArray(this)
    Return 0
    Return 0
End Function

