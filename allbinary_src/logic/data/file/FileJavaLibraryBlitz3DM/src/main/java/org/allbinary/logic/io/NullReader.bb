; jpackage org.allbinary.logic.io
; jclass NullReader extends Reader
Global NullReader__sinit% = 0
Global NullReader__sv_NULL_READER% = 0
Function NullReader__sget_NULL_READER%()
    NullReader__clinit()
    Return NullReader__sv_NULL_READER
    Return 0
End Function
Function NullReader__sset_NULL_READER%(v%)
    NullReader__clinit()
    NullReader__sv_NULL_READER = v
    Return v
    Return 0
End Function
Function NullReader__clinit%()
    If (NullReader__sinit <> 0) Then
        Return 0
    EndIf
    NullReader__sinit = 1
    Reader__clinit()
    NullReader__sv_NULL_READER = NullReader__new_0()
    Return 0
    Return 0
End Function
Function NullReader__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullReader__init_0%(this%)
    Reader__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullReader__initFields(this)
    Return 0
End Function
Function NullReader__new_0%()
    Local this%
    NullReader__clinit()
    this = jnew(jcid_NullReader, jsize_NullReader)
    NullReader__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullReader__m_read_0%(this%)
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function
Function NullReader__m_read_3__pAII%(this%, p_cbuf%, p_off%, p_len%)
    Local l_cbuf%, l_off%, l_len%
    l_cbuf = p_cbuf
    l_off = p_off
    l_len = p_len
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function
Function NullReader__m_ready_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NullReader__m_skip_1__pL%(this%, p_n%)
    Local l_n%
    l_n = p_n
    Return 0
    Return 0
    Return 0
End Function
Function NullReader__m_close_0%(this%)
    Return 0
    Return 0
End Function

