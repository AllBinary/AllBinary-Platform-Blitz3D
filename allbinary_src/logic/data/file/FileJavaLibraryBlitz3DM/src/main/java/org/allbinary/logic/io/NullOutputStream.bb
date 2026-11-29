; jpackage org.allbinary.logic.io
; jclass NullOutputStream extends OutputStream
Global NullOutputStream__sinit% = 0
Global NullOutputStream__sv_NULL_OUTPUT_STREAM% = 0
Function NullOutputStream__sget_NULL_OUTPUT_STREAM%()
    NullOutputStream__clinit()
    Return NullOutputStream__sv_NULL_OUTPUT_STREAM
    Return 0
End Function
Function NullOutputStream__sset_NULL_OUTPUT_STREAM%(v%)
    NullOutputStream__clinit()
    NullOutputStream__sv_NULL_OUTPUT_STREAM = v
    Return v
    Return 0
End Function
Function NullOutputStream__clinit%()
    If (NullOutputStream__sinit <> 0) Then
        Return 0
    EndIf
    NullOutputStream__sinit = 1
    OutputStream__clinit()
    NullOutputStream__sv_NULL_OUTPUT_STREAM = NullOutputStream__new_0()
    Return 0
    Return 0
End Function
Function NullOutputStream__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullOutputStream__init_0%(this%)
    OutputStream__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullOutputStream__initFields(this)
    Return 0
End Function
Function NullOutputStream__new_0%()
    Local this%
    NullOutputStream__clinit()
    this = jnew(jcid_NullOutputStream, jsize_NullOutputStream)
    NullOutputStream__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullOutputStream__m_write_1__pI%(this%, p_b%)
    Local l_b%
    l_b = p_b
    Return 0
    Return 0
End Function
Function NullOutputStream__m_write_3__pAII%(this%, p_b%, p_off%, p_len%)
    Local l_b%, l_off%, l_len%
    l_b = p_b
    l_off = p_off
    l_len = p_len
    Return 0
    Return 0
End Function
Function NullOutputStream__m_close_0%(this%)
    Return 0
    Return 0
End Function

