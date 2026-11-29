; jpackage org.allbinary.game.layer.geological.resources
; jclass GeologicalResource extends Object
; jfield GeologicalResource total initTotal
Global GeologicalResource__sinit% = 0
Function GeologicalResource__clinit%()
    If (GeologicalResource__sinit <> 0) Then
        Return 0
    EndIf
    GeologicalResource__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GeologicalResource__initFields%(this%)
    Return 0
    Return 0
End Function
Function GeologicalResource__init_1%(this%, p_initTotal%)
    Local l_initTotal%
    l_initTotal = p_initTotal
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeologicalResource__initFields(this)
    GeologicalResource__uset_initTotal(this, l_initTotal)
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeologicalResource__new_1%(p_initTotal%)
    Local this%
    GeologicalResource__clinit()
    this = jnew(jcid_GeologicalResource, jsize_GeologicalResource)
    GeologicalResource__init_1(this, p_initTotal)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GeologicalResource__m_init_0%(this%)
    jm_setTotal_1__hI(this, GeologicalResource__uget_initTotal(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeologicalResource__m_add_1__pI%(this%, p_value%)
    Local l_value%, l_max%
    l_value = p_value
    l_max = Integer__sget_MAX_VALUE()
    If ((jm_getTotal_0(this) + l_value) > l_max) Then
        jm_setTotal_1__hI(this, l_max)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setTotal_1__hI(this, (jm_getTotal_0(this) + l_value))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GeologicalResource__m_remove_1__pI%(this%, p_value%)
    Local l_value%
    l_value = p_value
    If ((jm_getTotal_0(this) - l_value) < 0) Then
        jm_setTotal_1__hI(this, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setTotal_1__hI(this, (jm_getTotal_0(this) - l_value))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GeologicalResource__m_getTotal_0%(this%)
    Return GeologicalResource__uget_total(this)
    Return 0
    Return 0
End Function
Function GeologicalResource__m_setTotal_1__pI%(this%, p_total%)
    Local l_total%
    l_total = p_total
    GeologicalResource__uset_total(this, l_total)
    Return 0
    Return 0
End Function

