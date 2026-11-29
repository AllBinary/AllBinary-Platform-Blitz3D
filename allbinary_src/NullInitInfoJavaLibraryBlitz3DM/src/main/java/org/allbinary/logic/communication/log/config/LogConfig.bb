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
Function LogConfig__m_getTypeVector_0%(this%)
    Local l_logKeyVector%
    l_logKeyVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_logKeyVector
    Return 0
    Return 0
End Function

