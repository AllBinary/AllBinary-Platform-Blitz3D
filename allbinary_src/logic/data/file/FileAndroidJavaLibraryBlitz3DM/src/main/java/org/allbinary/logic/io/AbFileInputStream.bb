; jpackage org.allbinary.logic.io
; jclass AbFileInputStream extends InputStream
; jfield AbFileInputStream fileInputStream
Global AbFileInputStream__sinit% = 0
Function AbFileInputStream__clinit%()
    If (AbFileInputStream__sinit <> 0) Then
        Return 0
    EndIf
    AbFileInputStream__sinit = 1
    InputStream__clinit()
    Return 0
    Return 0
End Function
Function AbFileInputStream__initFields%(this%)
    Return 0
    Return 0
End Function
Function AbFileInputStream__init_1%(this%, p_fileInputStream%)
    Local l_fileInputStream%
    l_fileInputStream = p_fileInputStream
    InputStream__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbFileInputStream__initFields(this)
    AbFileInputStream__uset_fileInputStream(this, l_fileInputStream)
    Return 0
    Return 0
End Function
Function AbFileInputStream__new_1%(p_fileInputStream%)
    Local this%
    AbFileInputStream__clinit()
    this = jnew(jcid_AbFileInputStream, jsize_AbFileInputStream)
    AbFileInputStream__init_1(this, p_fileInputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbFileInputStream__m_mark_1__pI%(this%, p_readlimit%)
    Local l_readlimit%
    l_readlimit = p_readlimit
    jm_mark_1__hI(AbFileInputStream__uget_fileInputStream(this), l_readlimit)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbFileInputStream__m_markSupported_0%(this%)
    Return jm_markSupported_0(AbFileInputStream__uget_fileInputStream(this))
    Return 0
    Return 0
End Function
Function AbFileInputStream__m_reset_0%(this%)
    jm_reset_0(AbFileInputStream__uget_fileInputStream(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbFileInputStream__m_available_0%(this%)
    Return jm_available_0(AbFileInputStream__uget_fileInputStream(this))
    Return 0
    Return 0
End Function
Function AbFileInputStream__m_close_0%(this%)
    jm_close_0(AbFileInputStream__uget_fileInputStream(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbFileInputStream__m_getChannel_0%(this%)
    Return jm_getChannel_0(AbFileInputStream__uget_fileInputStream(this))
    Return 0
    Return 0
End Function
Function AbFileInputStream__m_read_0%(this%)
    Return jm_read_0(AbFileInputStream__uget_fileInputStream(this))
    Return 0
    Return 0
End Function
Function AbFileInputStream__m_read_1__pA%(this%, p_b%)
    Local l_b%
    l_b = p_b
    Return jm_read_1__hA(AbFileInputStream__uget_fileInputStream(this), l_b)
    Return 0
    Return 0
End Function
Function AbFileInputStream__m_read_3__pAII%(this%, p_buffer%, p_offset%, p_count%)
    Local l_buffer%, l_offset%, l_count%
    l_buffer = p_buffer
    l_offset = p_offset
    l_count = p_count
    Return jm_read_3__hAII(AbFileInputStream__uget_fileInputStream(this), l_buffer, l_offset, l_count)
    Return 0
    Return 0
End Function
Function AbFileInputStream__m_skip_1__pL%(this%, p_n%)
    Local l_n%
    l_n = p_n
    Return jm_skip_1__hL(AbFileInputStream__uget_fileInputStream(this), l_n)
    Return 0
    Return 0
End Function

