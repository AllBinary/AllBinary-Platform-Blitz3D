; jpackage org.allbinary.logic.communication.http
; jclass AcceptableResponseGenerator extends Object
; jfield AcceptableResponseGenerator logUtil
Global AcceptableResponseGenerator__sinit% = 0
Global AcceptableResponseGenerator__sv_instance% = 0
Function AcceptableResponseGenerator__sget_instance%()
    AcceptableResponseGenerator__clinit()
    Return AcceptableResponseGenerator__sv_instance
    Return 0
End Function
Function AcceptableResponseGenerator__sset_instance%(v%)
    AcceptableResponseGenerator__clinit()
    AcceptableResponseGenerator__sv_instance = v
    Return v
    Return 0
End Function
Function AcceptableResponseGenerator__clinit%()
    If (AcceptableResponseGenerator__sinit <> 0) Then
        Return 0
    EndIf
    AcceptableResponseGenerator__sinit = 1
    Object__clinit()
    AcceptableResponseGenerator__sv_instance = AcceptableResponseGenerator__new_0()
    Return 0
    Return 0
End Function
Function AcceptableResponseGenerator__initFields%(this%)
    AcceptableResponseGenerator__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AcceptableResponseGenerator__s_getInstance_0%()
    AcceptableResponseGenerator__clinit()
    Return AcceptableResponseGenerator__sget_instance()
    Return 0
    Return 0
End Function
Function AcceptableResponseGenerator__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AcceptableResponseGenerator__initFields(this)
    Return 0
    Return 0
End Function
Function AcceptableResponseGenerator__new_0%()
    Local this%
    AcceptableResponseGenerator__clinit()
    this = jnew(jcid_AcceptableResponseGenerator, jsize_AcceptableResponseGenerator)
    AcceptableResponseGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AcceptableResponseGenerator__m_get_1__pO%(this%, p_httpServletRequest%)
    Local l_httpServletRequest%, l_commonStrings%, l_acceptableResponseUtil%, l_acceptable%
    Local l_result%, l_size%, l_index%, jfirst_N68742%, jt_0%, l_e%
    l_httpServletRequest = p_httpServletRequest
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_acceptableResponseUtil = AcceptableResponseUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_acceptable = jm_getHeader_1__hS(l_httpServletRequest, jr_str(jls_4abe77c201ff1166))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_getTagName_1__hI(l_acceptableResponseUtil, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTP(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AcceptableResponseGenerator__uget_logUtil(this), jr_concat(jr_str(jls_01d028bf2d5ee9a3), l_acceptable), this, jgetf_GET(l_commonStrings))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (l_acceptable <> 0) Then
            l_size = jm_size_0(l_acceptableResponseUtil)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index = 0
            jfirst_N68742 = 1
            Repeat
                If (Not jfirst_N68742) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N68742 = 0
                If (Not (l_index < l_size)) Then
                    Exit
                EndIf
                If (jm_compareTo_1__hU(l_acceptable, jm_get_1__hI(l_acceptableResponseUtil, l_index)) = 0) Then
                    l_result = jm_getTagName_1__hI(l_acceptableResponseUtil, l_index)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTP(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AcceptableResponseGenerator__uget_logUtil(this), jr_concat(jr_str(jls_cce296e76532d584), l_result), this, jgetf_GET(l_commonStrings))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_result
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AcceptableResponseGenerator__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET(l_commonStrings), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_01d028bf2d5ee9a3 "Request Type: "
; jstr jls_4abe77c201ff1166 "accept"
; jstr jls_cce296e76532d584 "Response Type: "

