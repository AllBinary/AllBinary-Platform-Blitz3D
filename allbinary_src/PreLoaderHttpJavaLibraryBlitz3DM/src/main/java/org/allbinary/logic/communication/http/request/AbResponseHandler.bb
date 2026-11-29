; jpackage org.allbinary.logic.communication.http.request
; jclass AbResponseHandler extends Object
; jfield AbResponseHandler logUtil
Global AbResponseHandler__sinit% = 0
Function AbResponseHandler__clinit%()
    If (AbResponseHandler__sinit <> 0) Then
        Return 0
    EndIf
    AbResponseHandler__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AbResponseHandler__initFields%(this%)
    AbResponseHandler__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbResponseHandler__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbResponseHandler__initFields(this)
    Return 0
    Return 0
End Function
Function AbResponseHandler__new_0%()
    Local this%
    AbResponseHandler__clinit()
    this = jnew(jcid_AbResponseHandler, jsize_AbResponseHandler)
    AbResponseHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbResponseHandler__s_sendJspTagRedirect_2__pOO%(p_pageContext%, p_e%)
    Local l_pageContext%, l_e%, l_logUtil%, jt_0%, l_e2%
    AbResponseHandler__clinit()
    l_pageContext = p_pageContext
    l_e = p_e
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSSSO(l_logUtil, jr_str(jls_b5a43fe5556da4db), jr_str(jls_afe0fb4dff88e8ee), jr_str(jls_10e3f31f80f97bcc), l_e)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        AbResponseHandler__s_sendRedirect_2__hOS(l_pageContext, jgetf_ERRORPAGE(FREEBLISKET_PATH_GLOBALS__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e2 = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_LICENSINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSSSO(l_logUtil, jr_str(jls_a91e5583b0849bcf), jr_str(jls_afe0fb4dff88e8ee), jr_str(jls_4ce10d549f05c93b), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(JspTagException__new_0())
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
Function AbResponseHandler__s_sendServletRedirect_2__pOO%(p_pageContext%, p_e%)
    Local l_pageContext%, l_e%, l_logUtil%, jt_0%, l_e2%
    AbResponseHandler__clinit()
    l_pageContext = p_pageContext
    l_e = p_e
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSSSO(l_logUtil, jr_str(jls_b5a43fe5556da4db), jr_str(jls_afe0fb4dff88e8ee), jr_str(jls_10e3f31f80f97bcc), l_e)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        AbResponseHandler__s_sendRedirect_2__hOS(l_pageContext, jgetf_ERRORPAGE(FREEBLISKET_PATH_GLOBALS__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e2 = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_LICENSINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSSSO(l_logUtil, jr_str(jls_a91e5583b0849bcf), jr_str(jls_afe0fb4dff88e8ee), jr_str(jls_4ce10d549f05c93b), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(ServletException__new_0())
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
Function AbResponseHandler__s_sendJspTagLicensingRedirect_2__pOO%(p_pageContext%, p_e%)
    Local l_pageContext%, l_e%, l_logUtil%, jt_0%, l_e2%
    AbResponseHandler__clinit()
    l_pageContext = p_pageContext
    l_e = p_e
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSSSO(l_logUtil, jr_str(jls_9b82c07c93360815), jr_str(jls_afe0fb4dff88e8ee), jr_str(jls_73bdd5c9e201de55), l_e)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        AbResponseHandler__s_sendRedirect_2__hOS(l_pageContext, jgetf_LICENSEERRORPAGE(FREEBLISKET_PATH_GLOBALS__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e2 = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_LICENSINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSSSO(l_logUtil, jr_str(jls_a91e5583b0849bcf), jr_str(jls_afe0fb4dff88e8ee), jr_str(jls_59cb2a4ce7233029), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(JspTagException__new_0())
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
Function AbResponseHandler__s_sendServletLicensingRedirect_2__pOO%(p_pageContext%, p_e%)
    Local l_pageContext%, l_e%, l_logUtil%, jt_0%, l_e2%
    AbResponseHandler__clinit()
    l_pageContext = p_pageContext
    l_e = p_e
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSSSO(l_logUtil, jr_str(jls_9b82c07c93360815), jr_str(jls_afe0fb4dff88e8ee), jr_str(jls_8f76b4765488bdbd), l_e)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        AbResponseHandler__s_sendRedirect_2__hOS(l_pageContext, jgetf_LICENSEERRORPAGE(FREEBLISKET_PATH_GLOBALS__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e2 = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_LICENSINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSSSO(l_logUtil, jr_str(jls_a91e5583b0849bcf), jr_str(jls_afe0fb4dff88e8ee), jr_str(jls_6b5fb215528645ee), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(ServletException__new_0())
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
Function AbResponseHandler__s_sendRedirect_2__pOS%(p_pageContext%, p_page%)
    Local l_pageContext%, l_page%, l_request%, l_response%, l_requestDispatcher%, jt_0%, l_e%
    AbResponseHandler__clinit()
    l_pageContext = p_pageContext
    l_page = p_page
    l_request = jm_getRequest_0(l_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_response = jm_getResponse_0(l_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_requestDispatcher = jm_getRequestDispatcher_1__hS(l_request, l_page)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isCommitted_0(l_response) <> 0) Then
        jm_sendRedirect_1__hS(l_response, l_page)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        Repeat
            jm_forward_2__hOO(l_requestDispatcher, l_request, l_response)
            If (jexc <> 0) Then
                Exit
            EndIf
            Exit
        Forever
        jt_0 = (jexc <> 0)
        If jt_0 Then
            jt_0 = (jr_catch(jcid_Exception))
        EndIf
        If jt_0 Then
            l_e = jexc
            jexc = 0
            jm_print_1__hS(jm_getOut_0(l_pageContext), jr_concat(jr_str(jls_f97d2eb0a6698789), l_page))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_10e3f31f80f97bcc "sendJspRedirect()"
; jstr jls_4ce10d549f05c93b "sendJspRedirect"
; jstr jls_59cb2a4ce7233029 "sendJspTagLicensingRedirect"
; jstr jls_6b5fb215528645ee "sendServletLicensingRedirect"
; jstr jls_73bdd5c9e201de55 "sendJspTagLicensingRedirect()"
; jstr jls_8f76b4765488bdbd "sendServletLicensingRedirect()"
; jstr jls_9b82c07c93360815 "Licensing Exception"
; jstr jls_a91e5583b0849bcf "Exception in Redirect Handling"
; jstr jls_afe0fb4dff88e8ee "AbResponseHandler"
; jstr jls_b5a43fe5556da4db "Jsp Tag Exception"
; jstr jls_f97d2eb0a6698789 "Error: "

