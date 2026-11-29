; jpackage org.allbinary.graphics.j2me.workarea.tools
; jclass Points extends Object implements PointsInterface
; jfield Points pointVector
Global Points__sinit% = 0
Function Points__clinit%()
    If (Points__sinit <> 0) Then
        Return 0
    EndIf
    Points__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Points__initFields%(this%)
    Return 0
    Return 0
End Function
Function Points__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Points__initFields(this)
    Points__uset_pointVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Points__new_0%()
    Local this%
    Points__clinit()
    this = jnew(jcid_Points, jsize_Points)
    Points__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Points__m_init_0%(this%)
    jm_clear_0(Points__uget_pointVector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Points__m_getPoints_0%(this%)
    Return Points__uget_pointVector(this)
    Return 0
    Return 0
End Function
Function Points__m_addPoints_1__pO%(this%, p_vector%)
    Local l_vector%
    l_vector = p_vector
    jm_addAll2_1__hO(Points__uget_pointVector(this), l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Points__m_isValid_0%(this%)
    If (jm_size_0(Points__uget_pointVector(this)) > 1) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Points__m_getSize_0%(this%)
    Return jm_size_0(Points__uget_pointVector(this))
    Return 0
    Return 0
End Function

