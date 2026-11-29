; jpackage org.allbinary.logic.java
; jclass PrimitiveArrayToString extends Object
Global PrimitiveArrayToString__sinit% = 0
Function PrimitiveArrayToString__clinit%()
    If (PrimitiveArrayToString__sinit <> 0) Then
        Return 0
    EndIf
    PrimitiveArrayToString__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PrimitiveArrayToString__initFields%(this%)
    Return 0
    Return 0
End Function
Function PrimitiveArrayToString__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PrimitiveArrayToString__initFields(this)
    Return 0
End Function
Function PrimitiveArrayToString__new_0%()
    Local this%
    PrimitiveArrayToString__clinit()
    this = jnew(jcid_PrimitiveArrayToString, jsize_PrimitiveArrayToString)
    PrimitiveArrayToString__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PrimitiveArrayToString__s_toString_1__pA%(p_floats%)
    Local l_floats%, l_stringBuffer%, l_index%, jfirst_N66068%
    PrimitiveArrayToString__clinit()
    l_floats = p_floats
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N66068 = 1
    Repeat
        If (Not jfirst_N66068) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N66068 = 0
        If (Not (l_index < jr_alen(l_floats))) Then
            Exit
        EndIf
        jm_appendfloat_1__hD(l_stringBuffer, jr_aget(l_floats, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function

