; jpackage org.allbinary.logic.communication.log.config
; jclass LoggingInitInfo extends Object
Global LoggingInitInfo__sinit% = 0
Global LoggingInitInfo__sv_INITFILENAME% = 0
Function LoggingInitInfo__sget_INITFILENAME%()
    LoggingInitInfo__clinit()
    Return LoggingInitInfo__sv_INITFILENAME
    Return 0
End Function
Function LoggingInitInfo__sset_INITFILENAME%(v%)
    LoggingInitInfo__clinit()
    LoggingInitInfo__sv_INITFILENAME = v
    Return v
    Return 0
End Function
Global LoggingInitInfo__sv_PACKAGE% = 0
Function LoggingInitInfo__sget_PACKAGE%()
    LoggingInitInfo__clinit()
    Return LoggingInitInfo__sv_PACKAGE
    Return 0
End Function
Function LoggingInitInfo__sset_PACKAGE%(v%)
    LoggingInitInfo__clinit()
    LoggingInitInfo__sv_PACKAGE = v
    Return v
    Return 0
End Function
Global LoggingInitInfo__sv_logConfigInfoList% = 0
Function LoggingInitInfo__sget_logConfigInfoList%()
    LoggingInitInfo__clinit()
    Return LoggingInitInfo__sv_logConfigInfoList
    Return 0
End Function
Function LoggingInitInfo__sset_logConfigInfoList%(v%)
    LoggingInitInfo__clinit()
    LoggingInitInfo__sv_logConfigInfoList = v
    Return v
    Return 0
End Function
Global LoggingInitInfo__sv_hasRead% = 0
Function LoggingInitInfo__sget_hasRead%()
    LoggingInitInfo__clinit()
    Return LoggingInitInfo__sv_hasRead
    Return 0
End Function
Function LoggingInitInfo__sset_hasRead%(v%)
    LoggingInitInfo__clinit()
    LoggingInitInfo__sv_hasRead = v
    Return v
    Return 0
End Function
Function LoggingInitInfo__clinit%()
    If (LoggingInitInfo__sinit <> 0) Then
        Return 0
    EndIf
    LoggingInitInfo__sinit = 1
    Object__clinit()
    LoggingInitInfo__sv_INITFILENAME = jr_str(jls_20bb7edb0043ab35)
    LoggingInitInfo__sv_PACKAGE = jgetf_INIT_PATH(PATH_GLOBALS__s_getInstance_0())
    LoggingInitInfo__sv_logConfigInfoList = 0
    LoggingInitInfo__sv_hasRead = 0
    Return 0
    Return 0
End Function
Function LoggingInitInfo__initFields%(this%)
    Return 0
    Return 0
End Function
Function LoggingInitInfo__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LoggingInitInfo__initFields(this)
    Return 0
    Return 0
End Function
Function LoggingInitInfo__new_0%()
    Local this%
    LoggingInitInfo__clinit()
    this = jnew(jcid_LoggingInitInfo, jsize_LoggingInitInfo)
    LoggingInitInfo__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LoggingInitInfo__s_getDoc_0%()
    Local l_path%, l_FILEABPATH%, l_file%, l_document%
    LoggingInitInfo__clinit()
    l_path = jr_concat(URLGLOBALS__s_getWebappPath_0(), LoggingInitInfo__sget_PACKAGE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_FILEABPATH = AbPath__new_2(l_path, LoggingInitInfo__uget_INITFILENAME(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_file = AbFile__s_createAbFileFromAbPath_1__hO(l_FILEABPATH)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_document = DomDocumentHelper__s_create_1__hO(AbFileLocalInputStream__new_1(l_file))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_document
    Return 0
    Return 0
End Function
Function LoggingInitInfo__s_write_0%()
    Local jt_0%, l_e%
    LoggingInitInfo__clinit()
    Repeat
        LoggingInitInfo__sset_hasRead(0)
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
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LoggingInitInfo__s_read_0%()
    Local l_document%, l_logConfigsNodeList%, l_logConfigsNode%, l_logConfigNodeVector%, l_size%
    Local l_i%, jfirst_N71818%, l_node%, l_logConfigInfo%, jt_0%, l_e%
    LoggingInitInfo__clinit()
    Repeat
        l_document = LoggingInitInfo__s_getDoc_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_logConfigsNodeList = jm_getElementsByTagName_1__hS(l_document, jgetf_NAME(LogConfigsData__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_logConfigsNode = jm_item_1__hI(l_logConfigsNodeList, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_logConfigNodeVector = DomSearchHelper__s_getAllNodes_2__hSU(jgetf_NAME(LogConfigData__s_getInstance_0()), jm_getChildNodes_0(l_logConfigsNode))
        If (jexc <> 0) Then
            Exit
        EndIf
        LoggingInitInfo__sset_logConfigInfoList(BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_size_0(l_logConfigNodeVector)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_i = 0
        jfirst_N71818 = 1
        Repeat
            If (Not jfirst_N71818) Then
                l_i = (l_i + 1)
            EndIf
            jfirst_N71818 = 0
            If (Not (l_i < l_size)) Then
                Exit
            EndIf
            l_node = jm_get_1__hI(l_logConfigNodeVector, l_i)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_logConfigInfo = LogConfig__new_1(l_node)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hO(LoggingInitInfo__sget_logConfigInfoList(), l_logConfigInfo)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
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
Function LoggingInitInfo__s_setHasRead_1__pZ%(p_value%)
    Local l_value%
    LoggingInitInfo__clinit()
    l_value = p_value
    LoggingInitInfo__sset_hasRead(l_value)
    Return 0
    Return 0
End Function
Function LoggingInitInfo__s_updateIfNeeded_0%()
    LoggingInitInfo__clinit()
    If (LoggingInitInfo__sget_hasRead() = 0) Then
        LoggingInitInfo__s_read_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        LoggingInitInfo__sset_hasRead(1)
        If (LoggingInitInfo__sget_logConfigInfoList() = 0) Then
            jthrow(Exception__new_1(jr_str(jls_225d26d36236fc24)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function LoggingInitInfo__m_isValid_0%(this%)
    Local jt_0%, l_e%
    Repeat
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
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LoggingInitInfo__s_set_1__pO%(p_logConfigInfoVector%)
    Local l_logConfigInfoVector%
    LoggingInitInfo__clinit()
    l_logConfigInfoVector = p_logConfigInfoVector
    LoggingInitInfo__sset_logConfigInfoList(l_logConfigInfoVector)
    Return 0
    Return 0
End Function
Function LoggingInitInfo__s_get_0%()
    LoggingInitInfo__clinit()
    LoggingInitInfo__s_updateIfNeeded_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LoggingInitInfo__sget_logConfigInfoList()
    Return 0
    Return 0
End Function
Function LoggingInitInfo__s_getTypeNameList_0%()
    Local l_allLogTypeVector%, l_size%, l_index%, jfirst_N72777%, l_logConfigInfo%, l_logTypeVector%
    LoggingInitInfo__clinit()
    LoggingInitInfo__s_updateIfNeeded_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_allLogTypeVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(LoggingInitInfo__sget_logConfigInfoList())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N72777 = 1
    Repeat
        If (Not jfirst_N72777) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72777 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_logConfigInfo = jr_aget(jgetf_objectArray(LoggingInitInfo__sget_logConfigInfoList()), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_logTypeVector = jm_getTypeVector_0(l_logConfigInfo)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isEnabled_0(l_logConfigInfo) <> 0) Then
            jm_addAllList_1__hO(l_allLogTypeVector, l_logTypeVector)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_allLogTypeVector
    Return 0
    Return 0
End Function
Function LoggingInitInfo__s_getTypeList_0%()
    Local l_allLogTypeVector%, l_size%, l_index%, jfirst_N73211%, l_logConfigInfo%, l_logTypeVector%
    LoggingInitInfo__clinit()
    LoggingInitInfo__s_updateIfNeeded_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_allLogTypeVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(LoggingInitInfo__sget_logConfigInfoList())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N73211 = 1
    Repeat
        If (Not jfirst_N73211) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N73211 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_logConfigInfo = jr_aget(jgetf_objectArray(LoggingInitInfo__sget_logConfigInfoList()), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_logTypeVector = jm_getTypeVector_0(l_logConfigInfo)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isEnabled_0(l_logConfigInfo) <> 0) Then
            jm_addAllList_1__hO(l_allLogTypeVector, l_logTypeVector)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_allLogTypeVector
    Return 0
    Return 0
End Function
Function LoggingInitInfo__m_getNumberOfLogConfigs_0%(this%)
    Return jm_size_0(LoggingInitInfo__sget_logConfigInfoList())
    Return 0
    Return 0
End Function
Function LoggingInitInfo__m_toString_0%(this%)
    Local l_document%, jt_0%, l_e%
    Repeat
        l_document = LoggingInitInfo__s_getDoc_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        Return XmlDocumentHelper__s_toString_1__hO(l_document)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        Return jr_str(jls_902b0d55fddef6f8)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_20bb7edb0043ab35 "logConfig.xml"
; jstr jls_225d26d36236fc24 "Read Failed"
; jstr jls_902b0d55fddef6f8 "Error"

