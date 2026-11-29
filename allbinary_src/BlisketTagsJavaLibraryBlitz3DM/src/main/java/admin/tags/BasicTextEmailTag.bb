; jpackage admin.tags
; jclass BasicTextEmailTag extends CustomTagSupport
; jfield BasicTextEmailTag logUtil subject body
Global BasicTextEmailTag__sinit% = 0
Function BasicTextEmailTag__clinit%()
    If (BasicTextEmailTag__sinit <> 0) Then
        Return 0
    EndIf
    BasicTextEmailTag__sinit = 1
    CustomTagSupport__clinit()
    Return 0
    Return 0
End Function
Function BasicTextEmailTag__initFields%(this%)
    BasicTextEmailTag__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicTextEmailTag__init_0%(this%)
    CustomTagSupport__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTextEmailTag__initFields(this)
    Return 0
    Return 0
End Function
Function BasicTextEmailTag__new_0%()
    Local this%
    BasicTextEmailTag__clinit()
    this = jnew(jcid_BasicTextEmailTag, jsize_BasicTextEmailTag)
    BasicTextEmailTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicTextEmailTag__m_setSubject_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    BasicTextEmailTag__uset_subject(this, l_value)
    Return 0
    Return 0
End Function
Function BasicTextEmailTag__m_setBody_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    BasicTextEmailTag__uset_body(this, l_value)
    Return 0
    Return 0
End Function
Function BasicTextEmailTag__m_send_0%(this%)
    Local l_propertiesHashMap%, l_anyType%, l_method%, jt_0%, l_e%, l_error%
    Repeat
        l_propertiesHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_propertiesHashMap, jr_str(jls_c7892ebbb1398866), BasicTextEmailTag__uget_subject(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_propertiesHashMap, jr_str(jls_ac101b32dda4448c), BasicTextEmailTag__uget_body(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_anyType = jm_getInstance_2__hOU(BasicTextEmailHelperFactory__new_0(), l_propertiesHashMap, BasicTextEmailTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(jr_classNameOf(l_anyType), jr_str(jls_2541d938b0a58946), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_invoke_2__hON(l_method, l_anyType, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jr_str(jls_54d0d6b217ae79f3)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_051ca1bde70a56dc)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(BasicTextEmailTag__uget_logUtil(this), jgetf_EXCEPTION(BasicTextEmailTag__uget_commonStrings(this)), this, jr_str(jls_0e520bfa7de8ea4f), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicTextEmailTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_print_1(jm_getOut_0(BasicTextEmailTag__uget_pageContext(this)), jr_strOf(jm_send_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return BasicTextEmailTag__uget_SKIP_BODY(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagRedirect_2__hUU(BasicTextEmailTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return BasicTextEmailTag__uget_SKIP_BODY(this)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_051ca1bde70a56dc "Failed to Send Email."
; jstr jls_0e520bfa7de8ea4f "send()"
; jstr jls_2541d938b0a58946 "send"
; jstr jls_54d0d6b217ae79f3 "Email Sent"
; jstr jls_ac101b32dda4448c "Body"
; jstr jls_c7892ebbb1398866 "Subject"

