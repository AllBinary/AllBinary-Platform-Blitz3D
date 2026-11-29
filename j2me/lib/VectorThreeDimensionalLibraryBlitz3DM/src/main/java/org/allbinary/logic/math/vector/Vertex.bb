; jpackage org.allbinary.logic.math.vector
; jclass Vertex extends Object
; jfield Vertex x y z
Global Vertex__sinit% = 0
Function Vertex__clinit%()
    If (Vertex__sinit <> 0) Then
        Return 0
    EndIf
    Vertex__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Vertex__initFields%(this%)
    Vertex__uset_x(this, BasicDecimal__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Vertex__uset_y(this, BasicDecimal__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Vertex__uset_z(this, BasicDecimal__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Vertex__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Vertex__initFields(this)
    Return 0
    Return 0
End Function
Function Vertex__new_0%()
    Local this%
    Vertex__clinit()
    this = jnew(jcid_Vertex, jsize_Vertex)
    Vertex__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Vertex__m_toString_0%(this%)
    Local l_stringBuffer%, l_positionStrings%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_positionStrings = PositionStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_X_LABEL(l_positionStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(Vertex__uget_x(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_Y_LABEL(l_positionStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(Vertex__uget_y(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_Z_LABEL(l_positionStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(Vertex__uget_z(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function

