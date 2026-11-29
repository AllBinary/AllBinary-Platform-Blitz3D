; jpackage org.allbinary.data.tree.dom
; jclass ToDomHelper extends Object
Global ToDomHelper__sinit% = 0
Function ToDomHelper__clinit%()
    If (ToDomHelper__sinit <> 0) Then
        Return 0
    EndIf
    ToDomHelper__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ToDomHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function ToDomHelper__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ToDomHelper__initFields(this)
    Return 0
    Return 0
End Function
Function ToDomHelper__new_0%()
    Local this%
    ToDomHelper__clinit()
    this = jnew(jcid_ToDomHelper, jsize_ToDomHelper)
    ToDomHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ToDomHelper__s_convertNull_1__pS%(p_value%)
    Local l_value%
    ToDomHelper__clinit()
    l_value = p_value
    If (l_value = 0) Then
        l_value = jgetf_NULL_STRING(StringUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_value
    Return 0
    Return 0
End Function

