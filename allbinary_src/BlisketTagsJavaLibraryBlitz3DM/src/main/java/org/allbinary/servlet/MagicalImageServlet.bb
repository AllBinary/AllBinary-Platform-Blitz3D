; jpackage org.allbinary.servlet
; jclass MagicalImageServlet extends HttpServlet
; jfield MagicalImageServlet logUtil commonStrings
Global MagicalImageServlet__sinit% = 0
Function MagicalImageServlet__clinit%()
    If (MagicalImageServlet__sinit <> 0) Then
        Return 0
    EndIf
    MagicalImageServlet__sinit = 1
    HttpServlet__clinit()
    Return 0
    Return 0
End Function
Function MagicalImageServlet__initFields%(this%)
    MagicalImageServlet__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MagicalImageServlet__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MagicalImageServlet__init_0%(this%)
    HttpServlet__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MagicalImageServlet__initFields(this)
    Return 0
End Function
Function MagicalImageServlet__new_0%()
    Local this%
    MagicalImageServlet__clinit()
    this = jnew(jcid_MagicalImageServlet, jsize_MagicalImageServlet)
    MagicalImageServlet__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MagicalImageServlet__m_processRequest_2__pOO%(this%, p_request%, p_response%)
    Local l_request%, l_response%, l_inputStream%, l_requestURI%, l_file%, l_outputStream%, l_byteArray%
    Local jt_0%, l_e%, jsave_N71279%
    l_request = p_request
    l_response = p_response
    l_inputStream = 0
    Repeat
        jm_init_1__hO(BlisketServletUtil__s_getInstance_0(), l_request)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_requestURI = jm_getRequestURI_0(l_request)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_file = AbFile__s_createAbFile_1__hS(jr_concat(URLGLOBALS__s_getWebappPath_0(), l_requestURI))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_inputStream = jm_getFileAnyWhere_1__hO(CloudStreamUtil__s_getInstance_0(), l_file)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_outputStream = ByteArrayOutputStream__new_1(8000)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_byteArray = jm_getByteArray_3__hOOA(StreamUtil__s_getInstance_0(), l_inputStream, l_outputStream, jr_newArray(16384))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setContentType_1__hS(l_response, jr_str(jls_47e34d33c46312e2))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_write_1__hA(jm_getOutputStream_0(l_response), l_byteArray)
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(MagicalImageServlet__uget_logUtil(this), jgetf_EXCEPTION(MagicalImageServlet__uget_commonStrings(this)), this, jr_str(jls_b01a53067920eb75), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    jsave_N71279 = jexc
    jexc = 0
    jm_close_1__hU(StreamUtil__s_getInstance_0(), jm_getOutputStream_0(l_response))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_close_1__hO(StreamUtil__s_getInstance_0(), l_inputStream) = 0) Then
        jm_sendError_1__hU(l_response, HttpServletResponse__sget_SC_NOT_FOUND())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N71279
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MagicalImageServlet__m_doGet_2__pOO%(this%, p_request%, p_response%)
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
Function MagicalImageServlet__m_doPost_2__pOO%(this%, p_request%, p_response%)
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
Function MagicalImageServlet__m_getServletInfo_0%(this%)
    Return jr_str(jls_2a4067bd92ffa331)
    Return 0
    Return 0
End Function
; jstr jls_2a4067bd92ffa331 "Serves Up Image From Local or Cloud"
; jstr jls_47e34d33c46312e2 "image/jpeg;charset=utf-8"
; jstr jls_b01a53067920eb75 "processRequest()"

