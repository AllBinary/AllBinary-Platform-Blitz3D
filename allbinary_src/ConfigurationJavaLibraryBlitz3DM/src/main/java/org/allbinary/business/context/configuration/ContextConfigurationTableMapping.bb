; jpackage org.allbinary.business.context.configuration
; jclass ContextConfigurationTableMapping extends Object implements TableMappingInterface
; jfield ContextConfigurationTableMapping contextConfigurationInterface
Global ContextConfigurationTableMapping__sinit% = 0
Function ContextConfigurationTableMapping__clinit%()
    If (ContextConfigurationTableMapping__sinit <> 0) Then
        Return 0
    EndIf
    ContextConfigurationTableMapping__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ContextConfigurationTableMapping__initFields%(this%)
    Return 0
    Return 0
End Function
Function ContextConfigurationTableMapping__init_1%(this%, p_contextConfigurationInterface%)
    Local l_contextConfigurationInterface%
    l_contextConfigurationInterface = p_contextConfigurationInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ContextConfigurationTableMapping__initFields(this)
    ContextConfigurationTableMapping__uset_contextConfigurationInterface(this, l_contextConfigurationInterface)
    Return 0
    Return 0
End Function
Function ContextConfigurationTableMapping__new_1%(p_contextConfigurationInterface%)
    Local this%
    ContextConfigurationTableMapping__clinit()
    this = jnew(jcid_ContextConfigurationTableMapping, jsize_ContextConfigurationTableMapping)
    ContextConfigurationTableMapping__init_1(this, p_contextConfigurationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ContextConfigurationTableMapping__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function ContextConfigurationTableMapping__m_getKey_0%(this%)
    Return jgetf_NAME(ContextConfigurationData__s_getInstance_0())
    Return 0
    Return 0
End Function
Function ContextConfigurationTableMapping__m_toVector_0%(this%)
    Local l_vector%
    l_vector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_vector
    Return 0
    Return 0
End Function

