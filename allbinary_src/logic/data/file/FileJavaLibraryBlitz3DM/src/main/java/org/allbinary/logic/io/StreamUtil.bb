; jpackage org.allbinary.logic.io
; jclass StreamUtil extends Object
; jfield StreamUtil logUtil
Global StreamUtil__sinit% = 0
Global StreamUtil__sv_instance% = 0
Function StreamUtil__sget_instance%()
    StreamUtil__clinit()
    Return StreamUtil__sv_instance
    Return 0
End Function
Function StreamUtil__sset_instance%(v%)
    StreamUtil__clinit()
    StreamUtil__sv_instance = v
    Return v
    Return 0
End Function
Function StreamUtil__clinit%()
    If (StreamUtil__sinit <> 0) Then
        Return 0
    EndIf
    StreamUtil__sinit = 1
    Object__clinit()
    StreamUtil__sv_instance = StreamUtil__new_0()
    Return 0
    Return 0
End Function
Function StreamUtil__initFields%(this%)
    StreamUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StreamUtil__s_getInstance_0%()
    StreamUtil__clinit()
    Return StreamUtil__sget_instance()
    Return 0
    Return 0
End Function
Function StreamUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreamUtil__initFields(this)
    Return 0
    Return 0
End Function
Function StreamUtil__new_0%()
    Local this%
    StreamUtil__clinit()
    this = jnew(jcid_StreamUtil, jsize_StreamUtil)
    StreamUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StreamUtil__m_get_3__pOOA%(this%, p_inputStream%, p_outputStream%, p_buffer%)
    Local l_inputStream%, l_outputStream%, l_buffer%, l_len%
    l_inputStream = p_inputStream
    l_outputStream = p_outputStream
    l_buffer = p_buffer
    l_len = 0
    While (1 <> 0)
        l_len = jm_read_3__hAII(l_inputStream, l_buffer, 0, jr_alen(l_buffer))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_len <> ($FFFFFFFF)) Then
        Else
            Exit
        EndIf
        jm_write_3__hAII(l_outputStream, l_buffer, 0, l_len)
        If (jexc <> 0) Then
            Exit
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_outputStream
    Return 0
    Return 0
End Function
Function StreamUtil__m_getByteArray_3__pOOA%(this%, p_inputStream%, p_outputStream2%, p_byteArray%)
    Local l_inputStream%, l_outputStream2%, l_byteArray%, l_outputStream%, jt_0%, l_e%, jsave_N69233%
    l_inputStream = p_inputStream
    l_outputStream2 = p_outputStream2
    l_byteArray = p_byteArray
    l_outputStream = l_outputStream2
    Repeat
        jm_get_3__hOOA(this, l_inputStream, l_outputStream, l_byteArray)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_toByteArray_0(l_outputStream)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jsave_N69233 = jexc
    jexc = 0
    jm_close_1__hO__xByteArrayOutputStream(this, l_outputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N69233
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StreamUtil__m_close_1__pO%(this%, p_closeable%)
    Local l_closeable%, jt_0%, l_e%, l_commonStrings%
    l_closeable = p_closeable
    Repeat
        If (l_closeable <> 0) Then
            jm_close_0(l_closeable)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return 1
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(StreamUtil__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_CLOSE(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

