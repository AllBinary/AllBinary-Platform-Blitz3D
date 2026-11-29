; jpackage org.allbinary.servlet.file
; jclass UploadFileServlet extends HttpServlet
; jfield UploadFileServlet logUtil commonStrings requestHashMap fileName
Global UploadFileServlet__sinit% = 0
Function UploadFileServlet__clinit%()
    If (UploadFileServlet__sinit <> 0) Then
        Return 0
    EndIf
    UploadFileServlet__sinit = 1
    HttpServlet__clinit()
    Return 0
    Return 0
End Function
Function UploadFileServlet__initFields%(this%)
    UploadFileServlet__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UploadFileServlet__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UploadFileServlet__init_0%(this%)
    HttpServlet__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return UploadFileServlet__initFields(this)
    Return 0
End Function
Function UploadFileServlet__new_0%()
    Local this%
    UploadFileServlet__clinit()
    this = jnew(jcid_UploadFileServlet, jsize_UploadFileServlet)
    UploadFileServlet__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UploadFileServlet__m_processRequest_2__pOO%(this%, p_request%, p_response%)
    Local l_request%, l_response%, l_isError%, l_inputStream%, l_filePath%, l_hashMap%, l_authenticationHelper%
    Local jt_0%, l_e%, jsave_N73397%
    l_request = p_request
    l_response = p_response
    l_isError = 0
    l_inputStream = 0
    Repeat
        jm_init_1__hO(BlisketServletUtil__s_getInstance_0(), l_request)
        If (jexc <> 0) Then
            Exit
        EndIf
        UploadFileServlet__uset_requestHashMap(this, jm_toHashMap_0(MultipartRequestParams__new_1(l_request)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_filePath = jm_get_1__hS(UploadFileServlet__uget_requestHashMap(this), jgetf_UPLOAD_TO_FILE_PATH(FileUploadData__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_filePath = 0) Then
            l_isError = 1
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
                jm_saveFile_1__hS(this, l_filePath)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setContentType_1__hS(l_response, jr_str(jls_46849f4a4904cf0d))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_write_1__hU(jm_getOutputStream_0(l_response), jm_getBytes_0(jr_str(jls_36f919521848d86b)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                l_isError = 1
                jm_sendError_2__hUS(l_response, HttpServletResponse__sget_SC_UNAUTHORIZED(), jr_str(jls_e3b637b196b1b129))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Else
            l_isError = 1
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
            jm_put_4__hSOSU(UploadFileServlet__uget_logUtil(this), jgetf_EXCEPTION(UploadFileServlet__uget_commonStrings(this)), this, jr_str(jls_b01a53067920eb75), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        l_isError = 1
        jm_sendError_1__hU(l_response, HttpServletResponse__sget_SC_NOT_FOUND())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jsave_N73397 = jexc
    jexc = 0
    If (l_isError = 0) Then
        jm_close_1__hU(StreamUtil__s_getInstance_0(), jm_getOutputStream_0(l_response))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_close_1__hO(StreamUtil__s_getInstance_0(), l_inputStream) = 0) Then
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N73397
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UploadFileServlet__m_saveFile_1__pS%(this%, p_filePath%)
    Local l_filePath%, l_fileOutputStream%, l_fileItem%, jt_0%, jt_1%, l_file%, l_stringBuffer%
    Local l_byteArray%, jsave_N74590%
    l_filePath = p_filePath
    l_fileOutputStream = 0
    Repeat
        l_fileItem = jm_get_1__hS(UploadFileServlet__uget_requestHashMap(this), jgetf_FILE_DATA(FileUploadData__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (l_fileItem <> 0)
        If jt_0 Then
            jt_0 = (jm_getSize_0(l_fileItem) > 1)
        EndIf
        If jt_0 Then
            UploadFileServlet__uset_fileName(this, jm_generateFileName_1__hS(HttpRequestUtil__s_getInstance_0(), jm_getName_0(l_fileItem)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_1 = (jm_endsWith_1__hS(l_filePath, jr_str(jls_6666cd76f9695646)) <> 0)
            If Not jt_1 Then
                jt_1 = (jm_endsWith_1__hS(l_filePath, jr_str(jls_28d397e87306b863)) <> 0)
            EndIf
            If jt_1 Then
                l_filePath = jr_concat(l_filePath, UploadFileServlet__uget_fileName(this))
            EndIf
            l_file = AbFile__s_createAbFile_1__hS(jr_concat(URLGLOBALS__s_getWebappPath_0(), l_filePath))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                l_stringBuffer = StringMaker__new_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_c07d0e1ef596cbb0))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, UploadFileServlet__uget_fileName(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_940bc0d11372b5d0))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jm_getPath_0(l_file))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(UploadFileServlet__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_3a60e14cd06d3196))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            HttpFileUploadUtil__s_log_1__hO(l_fileItem)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_byteArray = jm_get_0(l_fileItem)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_isFile_0(l_file) <> 0) Then
                jm_delete_0(l_file)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_createNewFile_0(l_file)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_fileOutputStream = AbFileOutputStream__s_createFromAbFile_1__hO(l_file)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_write_1__hA(l_fileOutputStream, l_byteArray)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    jsave_N74590 = jexc
    jexc = 0
    If (l_fileOutputStream <> 0) Then
        jm_close_0(l_fileOutputStream)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N74590
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UploadFileServlet__m_doGet_2__pOO%(this%, p_request%, p_response%)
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
Function UploadFileServlet__m_doPost_2__pOO%(this%, p_request%, p_response%)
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
Function UploadFileServlet__m_getServletInfo_0%(this%)
    Return jr_str(jls_4965af55c2023322)
    Return 0
    Return 0
End Function
; jstr jls_28d397e87306b863 "\"
; jstr jls_36f919521848d86b "OK!"
; jstr jls_3a60e14cd06d3196 "saveFile()"
; jstr jls_46849f4a4904cf0d "text/plain"
; jstr jls_4965af55c2023322 "Upload Cloud Files"
; jstr jls_6666cd76f9695646 "/"
; jstr jls_940bc0d11372b5d0 " New File: "
; jstr jls_a48df38ec86b366b "Please Login"
; jstr jls_b01a53067920eb75 "processRequest()"
; jstr jls_c07d0e1ef596cbb0 "Uploaded File: "
; jstr jls_e3b637b196b1b129 "You are not Authorized"

