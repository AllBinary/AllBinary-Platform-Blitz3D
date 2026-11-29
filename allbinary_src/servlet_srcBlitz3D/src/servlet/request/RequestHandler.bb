; jpackage servlet.request
; jclass RequestHandler extends HttpServlet
; jfield RequestHandler logUtil
Global RequestHandler__sinit% = 0
Function RequestHandler__clinit%()
    If (RequestHandler__sinit <> 0) Then
        Return 0
    EndIf
    RequestHandler__sinit = 1
    HttpServlet__clinit()
    Return 0
    Return 0
End Function
Function RequestHandler__initFields%(this%)
    RequestHandler__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RequestHandler__init_0%(this%)
    HttpServlet__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RequestHandler__initFields(this)
    Return 0
End Function
Function RequestHandler__new_0%()
    Local this%
    RequestHandler__clinit()
    this = jnew(jcid_RequestHandler, jsize_RequestHandler)
    RequestHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RequestHandler__m_init_1__pO%(this%, p_config%)
    Local l_config%
    l_config = p_config
    HttpServlet__m_init_1__hO(this, l_config)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RequestHandler__m_destroy_0%(this%)
    Return 0
    Return 0
End Function
Function RequestHandler__m_processRequest_2__pOO%(this%, p_request%, p_response%)
    Local l_request%, l_response%, l_out%, l_workflowInterface%, jt_0%, l_e%, jt_1%
    l_request = p_request
    l_response = p_response
    Repeat
        jm_setContentType_1__hS(l_response, jr_str(jls_6ffaad09c30216c3))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_out = jm_getWriter_0(l_response)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_workflowInterface = RequestWorkFlowFactory__s_getInstance_4__hOOUU(l_request, l_response, jm_getServletConfig_0(this), jm_getServletContext_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_workflowInterface <> 0) Then
            jm_print_1__hU(l_out, jm_process_0(l_workflowInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_flush_0(l_out)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_close_0(l_out)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SERVLETERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(RequestHandler__uget_logUtil(this), jr_str(jls_16db1aa8b635288d), this, jr_str(jls_b01a53067920eb75), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_sendRedirect_1__hU(l_response, jgetf_LICENSEERRORPAGE(jgetf_URLGLOBALS(jgetf_globals(RequestHandler__uget_abcs(this)))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SERVLETERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(RequestHandler__uget_logUtil(this), jr_str(jls_a378282d7068e4f7), this, jr_str(jls_b01a53067920eb75), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            jm_sendRedirect_1__hU(l_response, jgetf_ERRORPAGE(jgetf_URLGLOBALS(jgetf_globals(RequestHandler__uget_abcs(this)))))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RequestHandler__m_doGet_2__pOO%(this%, p_request%, p_response%)
    Local l_request%, l_response%
    l_request = p_request
    l_response = p_response
    jm_processRequest_2__hOO(this, l_request, l_response)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RequestHandler__m_doPost_2__pOO%(this%, p_request%, p_response%)
    Local l_request%, l_response%
    l_request = p_request
    l_response = p_response
    jm_processRequest_2__hOO(this, l_request, l_response)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RequestHandler__m_getServletInfo_0%(this%)
    Return jr_str(jls_21f903e80a439ec1)
    Return 0
    Return 0
End Function
; jstr jls_16db1aa8b635288d "Servlet LicensingException"
; jstr jls_21f903e80a439ec1 "WorkFlow Request Handler"
; jstr jls_6ffaad09c30216c3 "text/html"
; jstr jls_a378282d7068e4f7 "Servlet Exception"
; jstr jls_b01a53067920eb75 "processRequest()"

