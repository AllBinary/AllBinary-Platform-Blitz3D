; jpackage org.allbinary.logic.io
; jclass NullWriter extends Writer
Global NullWriter__sinit% = 0
Global NullWriter__sv_NULL_WRITER% = 0
Function NullWriter__sget_NULL_WRITER%()
    NullWriter__clinit()
    Return NullWriter__sv_NULL_WRITER
    Return 0
End Function
Function NullWriter__sset_NULL_WRITER%(v%)
    NullWriter__clinit()
    NullWriter__sv_NULL_WRITER = v
    Return v
    Return 0
End Function
Function NullWriter__clinit%()
    If (NullWriter__sinit <> 0) Then
        Return 0
    EndIf
    NullWriter__sinit = 1
    Writer__clinit()
    NullWriter__sv_NULL_WRITER = NullWriter__new_0()
    Return 0
    Return 0
End Function
Function NullWriter__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullWriter__init_0%(this%)
    Writer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullWriter__initFields(this)
    Return 0
End Function
Function NullWriter__new_0%()
    Local this%
    NullWriter__clinit()
    this = jnew(jcid_NullWriter, jsize_NullWriter)
    NullWriter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullWriter__m_write_1__pI%(this%, p_c%)
    Local l_c%
    l_c = p_c
    Return 0
    Return 0
End Function
Function NullWriter__m_write_3__pAII%(this%, p_cbuf%, p_off%, p_len%)
    Local l_cbuf%, l_off%, l_len%
    l_cbuf = p_cbuf
    l_off = p_off
    l_len = p_len
    Return 0
    Return 0
End Function
Function NullWriter__m_write_1__pS%(this%, p_str%)
    Local l_str%
    l_str = p_str
    Return 0
    Return 0
End Function
Function NullWriter__m_write_3__pSII%(this%, p_str%, p_off%, p_len%)
    Local l_str%, l_off%, l_len%
    l_str = p_str
    l_off = p_off
    l_len = p_len
    Return 0
    Return 0
End Function
Function NullWriter__m_flush_0%(this%)
    Return 0
    Return 0
End Function
Function NullWriter__m_close_0%(this%)
    Return 0
    Return 0
End Function

