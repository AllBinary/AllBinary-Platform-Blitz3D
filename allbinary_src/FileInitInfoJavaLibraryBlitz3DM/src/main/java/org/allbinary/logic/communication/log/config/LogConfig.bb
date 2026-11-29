; jpackage org.allbinary.logic.communication.log.config
; jclass LogConfig extends Object
; jfield LogConfig isEnabled name description path fileName
Global LogConfig__sinit% = 0
Function LogConfig__clinit%()
    If (LogConfig__sinit <> 0) Then
        Return 0
    EndIf
    LogConfig__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LogConfig__initFields%(this%)
    Return 0
    Return 0
End Function
Function LogConfig__init_4%(this%, p_aName%, p_aDescription%, p_aPath%, p_aFileName%)
    Local l_aName%, l_aDescription%, l_aPath%, l_aFileName%
    l_aName = p_aName
    l_aDescription = p_aDescription
    l_aPath = p_aPath
    l_aFileName = p_aFileName
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfig__initFields(this)
    LogConfig__uset_isEnabled(this, 0)
    LogConfig__uset_name(this, l_aName)
    LogConfig__uset_description(this, l_aDescription)
    LogConfig__uset_path(this, l_aPath)
    LogConfig__uset_fileName(this, l_aFileName)
    Return 0
    Return 0
End Function
Function LogConfig__new_4%(p_aName%, p_aDescription%, p_aPath%, p_aFileName%)
    Local this%
    LogConfig__clinit()
    this = jnew(jcid_LogConfig, jsize_LogConfig)
    LogConfig__init_4(this, p_aName, p_aDescription, p_aPath, p_aFileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LogConfig__init_1%(this%, p_node%)
    Local l_node%, l_enabledValueNode%, l_isEnabledString%, l_logConfigData%, l_nameValueNode%
    Local l_descriptionValueNode%, l_fileValueNode%
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfig__initFields(this)
    l_enabledValueNode = DomSearchHelper__s_getNode_2__hSU(jgetf_ENABLE(EntryData__s_getInstance_0()), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_isEnabledString = DomNodeHelper__s_getTextNodeValue_1__hO(l_enabledValueNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfig__uset_isEnabled(this, jm_getFromString_1__hS(BooleanUtil__s_getInstance_0(), l_isEnabledString))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_logConfigData = LogConfigData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nameValueNode = DomSearchHelper__s_getNode_2__hSU(jgetf_NAME(l_logConfigData), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfig__uset_name(this, DomNodeHelper__s_getTextNodeValue_1__hO(l_nameValueNode))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_descriptionValueNode = DomSearchHelper__s_getNode_2__hSU(jgetf_DESCRIPTION(l_logConfigData), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfig__uset_description(this, DomNodeHelper__s_getTextNodeValue_1__hO(l_descriptionValueNode))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_fileValueNode = DomSearchHelper__s_getNode_2__hSU(jgetf_FILE(l_logConfigData), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfig__uset_fileName(this, DomNodeHelper__s_getTextNodeValue_1__hO(l_fileValueNode))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogConfig__new_1%(p_node%)
    Local this%
    LogConfig__clinit()
    this = jnew(jcid_LogConfig, jsize_LogConfig)
    LogConfig__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LogConfig__m_getName_0%(this%)
    Return LogConfig__uget_name(this)
    Return 0
    Return 0
End Function
Function LogConfig__m_isEnabled_0%(this%)
    Return LogConfig__uget_isEnabled(this)
    Return 0
    Return 0
End Function
Function LogConfig__m_enable_0%(this%)
    LogConfig__uset_isEnabled(this, 1)
    Return 0
    Return 0
End Function
Function LogConfig__m_disable_0%(this%)
    LogConfig__uset_isEnabled(this, 0)
    Return 0
    Return 0
End Function
Function LogConfig__m_getDescription_0%(this%)
    Return LogConfig__uget_description(this)
    Return 0
    Return 0
End Function
Function LogConfig__m_getFileName_0%(this%)
    Return LogConfig__uget_fileName(this)
    Return 0
    Return 0
End Function
Function LogConfig__m_setName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    LogConfig__uset_name(this, l_value)
    Return 0
    Return 0
End Function
Function LogConfig__m_setDescription_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    LogConfig__uset_description(this, l_value)
    Return 0
    Return 0
End Function
Function LogConfig__m_setPath_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    LogConfig__uset_path(this, l_value)
    Return 0
    Return 0
End Function
Function LogConfig__m_setFileName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    LogConfig__uset_fileName(this, l_value)
    Return 0
    Return 0
End Function
Function LogConfig__m_getDoc_0%(this%)
    Local l_stringBuffer%, l_file%, l_document%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, URLGLOBALS__s_getWebappPath_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_INIT_PATH(PATH_GLOBALS__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(l_stringBuffer, jr_strOf(jm_getFileName_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_file = AbFile__s_createAbFile_1__hS(jm_toString_0(l_stringBuffer))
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
Function LogConfig__m_getTypeVector_0%(this%)
    Local l_logKeyVector%, l_document%, l_logConfigTypesNodeList%, l_logConfigTypesNode%, l_logConfigTypeNodeVector%
    Local l_size%, l_i%, jfirst_N73083%, l_node%, l_logType%
    l_logKeyVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_document = jm_getDoc_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_logConfigTypesNodeList = jm_getElementsByTagName_1__hS(l_document, jgetf_NAME(LogConfigTypesData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_logConfigTypesNode = jm_item_1__hI(l_logConfigTypesNodeList, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_logConfigTypeNodeVector = DomSearchHelper__s_getAllNodes_2__hSU(jgetf_NAME(LogConfigTypeData__s_getInstance_0()), jm_getChildNodes_0(l_logConfigTypesNode))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_logConfigTypeNodeVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N73083 = 1
    Repeat
        If (Not jfirst_N73083) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N73083 = 0
        If (Not (l_i < l_size)) Then
            Exit
        EndIf
        l_node = jm_get_1__hI(l_logConfigTypeNodeVector, l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_logType = LogConfigTypes__s_getInstance_1__hO(l_node)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(l_logKeyVector, l_logType)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_logKeyVector
    Return 0
    Return 0
End Function

