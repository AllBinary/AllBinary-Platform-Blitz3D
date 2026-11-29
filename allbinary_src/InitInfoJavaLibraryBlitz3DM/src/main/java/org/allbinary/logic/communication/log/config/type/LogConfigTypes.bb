; jpackage org.allbinary.logic.communication.log.config.type
; jclass LogConfigTypes extends Object
Global LogConfigTypes__sinit% = 0
Global LogConfigTypes__sv_JSP_ERROR_NO_FUNCTION% = 0
Function LogConfigTypes__sget_JSP_ERROR_NO_FUNCTION%()
    LogConfigTypes__clinit()
    Return LogConfigTypes__sv_JSP_ERROR_NO_FUNCTION
    Return 0
End Function
Function LogConfigTypes__sset_JSP_ERROR_NO_FUNCTION%(v%)
    LogConfigTypes__clinit()
    LogConfigTypes__sv_JSP_ERROR_NO_FUNCTION = v
    Return v
    Return 0
End Function
Global LogConfigTypes__sv_LOGGING% = 0
Function LogConfigTypes__sget_LOGGING%()
    LogConfigTypes__clinit()
    Return LogConfigTypes__sv_LOGGING
    Return 0
End Function
Function LogConfigTypes__sset_LOGGING%(v%)
    LogConfigTypes__clinit()
    LogConfigTypes__sv_LOGGING = v
    Return v
    Return 0
End Function
Function LogConfigTypes__clinit%()
    If (LogConfigTypes__sinit <> 0) Then
        Return 0
    EndIf
    LogConfigTypes__sinit = 1
    Object__clinit()
    LogConfigTypes__sv_JSP_ERROR_NO_FUNCTION = jr_str(jls_81686c719f8642a1)
    LogConfigTypes__sv_LOGGING = BasicArrayListD__new_0()
    LogConfigTypes__s_init_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogConfigTypes__initFields%(this%)
    Return 0
    Return 0
End Function
Function LogConfigTypes__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfigTypes__initFields(this)
    Return 0
    Return 0
End Function
Function LogConfigTypes__new_0%()
    Local this%
    LogConfigTypes__clinit()
    this = jnew(jcid_LogConfigTypes, jsize_LogConfigTypes)
    LogConfigTypes__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LogConfigTypes__s_init_0%()
    Local l_loggingInitInfo%, l_logConfigTypeVector%, jt_0%, l_e%
    LogConfigTypes__clinit()
    Repeat
        PreLogUtil__s_put_3__hSSS(jr_str(jls_ea4b91eb55512651), jr_str(jls_44fda743553bed8f), jr_str(jls_e67906ab4373125a))
        If (jexc <> 0) Then
            Exit
        EndIf
        LogConfigTypeFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_loggingInitInfo = LoggingInitInfo__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_logConfigTypeVector = jm_getTypeList_0(l_loggingInitInfo)
        If (jexc <> 0) Then
            Exit
        EndIf
        PreLogUtil__s_put_3__hSSS(jr_concat(jr_str(jls_620e8525dee5122e), jr_strOfLong(jm_getNumberOfLogConfigs_0(l_loggingInitInfo))), jr_str(jls_44fda743553bed8f), jr_str(jls_e67906ab4373125a))
        If (jexc <> 0) Then
            Exit
        EndIf
        PreLogUtil__s_put_3__hSSS(jr_concat(jr_str(jls_c18f66932283f2e3), jr_strOfLong(jm_size_0(l_logConfigTypeVector))), jr_str(jls_44fda743553bed8f), jr_str(jls_e67906ab4373125a))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addAllList_1__hO(LogConfigTypes__sget_LOGGING(), l_logConfigTypeVector)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_NETBEANS_MODULE(LogConfigTypeFactory__s_getInstance_0()))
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
        PreLogUtil__s_putSE_4__hSSSU(jr_str(jls_93fd9cce58da24c5), jr_str(jls_44fda743553bed8f), jr_str(jls_e67906ab4373125a), l_e)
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
Function LogConfigTypes__s_getInstance_1__pO%(p_node%)
    Local l_node%, l_nameValueNode%, l_name%, l_descriptionValueNode%, l_description%, l_availableLogConfigTypes%
    Local l_size%, l_logConfigType%, l_index%, jfirst_N69269%
    LogConfigTypes__clinit()
    l_node = p_node
    l_nameValueNode = DomSearchHelper__s_getNode_2__hSU(jgetf_NAME(LogConfigTypeData__s_getInstance_0()), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_name = DomNodeHelper__s_getTextNodeValue_1__hO(l_nameValueNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_descriptionValueNode = DomSearchHelper__s_getNodeNoThrow_2__hSU(jgetf_DESCRIPTION(LogConfigTypeData__s_getInstance_0()), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_descriptionValueNode <> 0) Then
        l_description = DomNodeHelper__s_getTextNodeValue_1__hO(l_descriptionValueNode)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_availableLogConfigTypes = LogConfigType__sget_availableLogConfigTypes()
    l_size = jm_size_0(l_availableLogConfigTypes)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_logConfigType = 0
    l_index = 0
    jfirst_N69269 = 1
    Repeat
        If (Not jfirst_N69269) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69269 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_logConfigType = jm_get_1__hI(l_availableLogConfigTypes, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(jm_getName_0(l_logConfigType), l_name) = 0) Then
            Return l_logConfigType
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jthrow(Exception__new_1(jr_concat(jr_str(jls_132390c206f6e1fe), l_name)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_132390c206f6e1fe "No Such LogConfigType: "
; jstr jls_44fda743553bed8f "LogConfigTypes"
; jstr jls_620e8525dee5122e "Number Of Log Configs: "
; jstr jls_81686c719f8642a1 "in JSP Not In Function"
; jstr jls_93fd9cce58da24c5 "Unable to initialize LogConfigTypes"
; jstr jls_c18f66932283f2e3 "Number Of Log Config Type Names: "
; jstr jls_e67906ab4373125a "init()"
; jstr jls_ea4b91eb55512651 "Initialize LogconfigTypes"

