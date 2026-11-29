; jpackage org.allbinary.servlet.file
; jclass DownloadFileServlet extends HttpServlet
; jfield DownloadFileServlet logUtil commonStrings DOWNLOAD DEFAULT_BUFFER_SIZE
Global DownloadFileServlet__sinit% = 0
Function DownloadFileServlet__clinit%()
    If (DownloadFileServlet__sinit <> 0) Then
        Return 0
    EndIf
    DownloadFileServlet__sinit = 1
    HttpServlet__clinit()
    Return 0
    Return 0
End Function
Function DownloadFileServlet__initFields%(this%)
    DownloadFileServlet__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadFileServlet__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadFileServlet__uset_DOWNLOAD(this, jr_str(jls_fd456406745d816a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadFileServlet__uset_DEFAULT_BUFFER_SIZE(this, 16384)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DownloadFileServlet__init_0%(this%)
    HttpServlet__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DownloadFileServlet__initFields(this)
    Return 0
End Function
Function DownloadFileServlet__new_0%()
    Local this%
    DownloadFileServlet__clinit()
    this = jnew(jcid_DownloadFileServlet, jsize_DownloadFileServlet)
    DownloadFileServlet__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DownloadFileServlet__m_processRequest_2__pOO%(this%, p_request%, p_response%)
    Local l_request%, l_response%, l_inputStream%, l_requestPath%, l_beginIndex%, l_filePath%
    Local l_file%, l_hashMap%, l_authenticationHelper%, l_contentType%, l_stringBuffer%, jt_0%
    Local l_e%, jsave_N72801%
    l_request = p_request
    l_response = p_response
    l_inputStream = 0
    Repeat
        jm_init_1__hO(BlisketServletUtil__s_getInstance_0(), l_request)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_requestPath = jm_getRequestURI_0(l_request)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_requestPath = 0) Then
            jm_sendError_1__hU(l_response, HttpServletResponse__sget_SC_NOT_FOUND())
            If (jexc <> 0) Then
                Exit
            EndIf
            Return 0
        EndIf
        l_beginIndex = jm_indexOf_1__hS(l_requestPath, DownloadFileServlet__uget_DOWNLOAD(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_filePath = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_beginIndex >= 0) Then
            l_filePath = jm_substring_1__hI(l_requestPath, (l_beginIndex + jm_length_0(DownloadFileServlet__uget_DOWNLOAD(this))))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_sendError_1__hU(l_response, HttpServletResponse__sget_SC_NOT_FOUND())
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_file = AbFile__s_createAbFile_1__hS(jr_concat(URLGLOBALS__s_getWebappPath_0(), l_filePath))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_exists_0(l_file) = 0) Then
            jm_sendError_1__hU(l_response, HttpServletResponse__sget_SC_NOT_FOUND())
            If (jexc <> 0) Then
                Exit
            EndIf
            Return 0
        EndIf
        l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_authenticationHelper = jm_getInstance_2__hOO(AuthenticationHelperFactory__new_0(), l_hashMap, l_request)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isAuthenticated_0(l_authenticationHelper) <> 0) Then
            If (jm_isAuthorized_2__hOS(AuthenticationHelperUtil__s_getInstance_0(), l_authenticationHelper, l_filePath) <> 0) Then
                l_inputStream = jm_getFile_1__hO(CloudStreamUtil__s_getInstance_0(), l_file)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_contentType = jm_getMimeType_1__hS(DownloadFileServlet__u_getServletContext_0(this), jm_getName_0(l_file))
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (l_contentType = 0) Then
                    l_contentType = jr_str(jls_fe7a824e702dbb28)
                EndIf
                jm_reset_0(l_response)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setBufferSize_1__hI(l_response, DownloadFileServlet__uget_DEFAULT_BUFFER_SIZE(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setContentType_1__hS(l_response, l_contentType)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setHeader_2__hSS(l_response, jr_str(jls_850985cd851d0fe4), jr_strOfLong(jm_length_0(l_file)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_stringBuffer = StringMaker__new_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_98ccfc0bfc793128))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jm_getName_0(l_file))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jgetf_QUOTE(CommonSeps__s_getInstance_0()))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setHeader_2__hSS(l_response, jr_str(jls_c76fb3291cd7ba54), jm_toString_0(l_stringBuffer))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_get_3__hOUA(StreamUtil__s_getInstance_0(), l_inputStream, jm_getOutputStream_0(l_response), jr_newArray(16348))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jm_sendError_2__hUS(l_response, HttpServletResponse__sget_SC_UNAUTHORIZED(), jr_str(jls_e3b637b196b1b129))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Else
            jm_sendError_2__hUS(l_response, HttpServletResponse__sget_SC_UNAUTHORIZED(), jr_str(jls_a48df38ec86b366b))
            If (jexc <> 0) Then
                Exit
            EndIf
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(DownloadFileServlet__uget_logUtil(this), jgetf_EXCEPTION(DownloadFileServlet__uget_commonStrings(this)), this, jr_str(jls_b01a53067920eb75), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_sendError_1__hU(l_response, HttpServletResponse__sget_SC_NOT_FOUND())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jsave_N72801 = jexc
    jexc = 0
    jm_close_1__hU(StreamUtil__s_getInstance_0(), jm_getOutputStream_0(l_response))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_close_1__hO(StreamUtil__s_getInstance_0(), l_inputStream) = 0) Then
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N72801
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DownloadFileServlet__m_doGet_2__pOO%(this%, p_request%, p_response%)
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
Function DownloadFileServlet__m_doPost_2__pOO%(this%, p_request%, p_response%)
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
Function DownloadFileServlet__m_getServletInfo_0%(this%)
    Return jr_str(jls_ea16e2ce1d49df61)
    Return 0
    Return 0
End Function
; jstr jls_850985cd851d0fe4 "Content-Length"
; jstr jls_98ccfc0bfc793128 "attachment; filename=~0022"
; jstr jls_a48df38ec86b366b "Please Login"
; jstr jls_b01a53067920eb75 "processRequest()"
; jstr jls_c76fb3291cd7ba54 "Content-Disposition"
; jstr jls_e3b637b196b1b129 "You are not Authorized"
; jstr jls_ea16e2ce1d49df61 "Serves Up Cloud Files"
; jstr jls_fd456406745d816a "download"
; jstr jls_fe7a824e702dbb28 "application/octet-stream"

