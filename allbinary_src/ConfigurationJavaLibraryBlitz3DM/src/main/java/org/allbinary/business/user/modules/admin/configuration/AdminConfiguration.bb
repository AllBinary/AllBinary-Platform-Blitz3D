; jpackage org.allbinary.business.user.modules.admin.configuration
; jclass AdminConfiguration extends Object implements AdminConfigurationInterface
; jfield AdminConfiguration logUtil commonStrings contextConfigurationInterface
Global AdminConfiguration__sinit% = 0
Function AdminConfiguration__clinit%()
    If (AdminConfiguration__sinit <> 0) Then
        Return 0
    EndIf
    AdminConfiguration__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AdminConfiguration__initFields%(this%)
    AdminConfiguration__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdminConfiguration__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdminConfiguration__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdminConfiguration__initFields(this)
    jm_putF_3__hSOS(AdminConfiguration__uget_logUtil(this), jgetf_START(AdminConfiguration__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(AdminConfiguration__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdminConfiguration__uset_contextConfigurationInterface(this, jm_getInstance_1__hS(ContextConfigurationInterfaceFactory__s_getInstance_0(), AdminConfigurationData__sget_CONTEXTNAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdminConfiguration__new_0%()
    Local this%
    AdminConfiguration__clinit()
    this = jnew(jcid_AdminConfiguration, jsize_AdminConfiguration)
    AdminConfiguration__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdminConfiguration__init_1%(this%, p_request%)
    Local l_request%
    l_request = p_request
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdminConfiguration__initFields(this)
    jm_putF_3__hSOS(AdminConfiguration__uget_logUtil(this), jgetf_START(AdminConfiguration__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(AdminConfiguration__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_getFormData_1__hU(this, jm_toHashMap_0(RequestParams__new_1(l_request)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdminConfiguration__new_1%(p_request%)
    Local this%
    AdminConfiguration__clinit()
    this = jnew(jcid_AdminConfiguration, jsize_AdminConfiguration)
    AdminConfiguration__init_1(this, p_request)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdminConfiguration__init_b_1%(this%, p_storeHashMap%)
    Local l_storeHashMap%
    l_storeHashMap = p_storeHashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdminConfiguration__initFields(this)
    jm_putF_3__hSOS(AdminConfiguration__uget_logUtil(this), jgetf_START(AdminConfiguration__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(AdminConfiguration__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_getFormData_1__hO(this, l_storeHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdminConfiguration__new_b_1%(p_storeHashMap%)
    Local this%
    AdminConfiguration__clinit()
    this = jnew(jcid_AdminConfiguration, jsize_AdminConfiguration)
    AdminConfiguration__init_b_1(this, p_storeHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdminConfiguration__m_getFormData_1__pO%(this%, p_storeHashMap%)
    Local l_storeHashMap%
    l_storeHashMap = p_storeHashMap
    jm_putF_3__hSOS(AdminConfiguration__uget_logUtil(this), jgetf_START(AdminConfiguration__uget_commonStrings(this)), this, jr_str(jls_d2cc5f9cdce9cced))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setContextConfigurationInterface_1__hO(this, ContextConfiguration__new_1(l_storeHashMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdminConfiguration__m_write_0%(this%)
    Local l_contextConfigurationDomDocumentMapping%, l_cryptFileWriter%
    l_contextConfigurationDomDocumentMapping = ContextConfigurationDomDocumentMapping__new_1(jm_getContextConfigurationInterface_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_cryptFileWriter = CryptFileWriter__new_2(jgetf_UNCRYPTED_EXTENSION(ContextConfigurationData__s_getInstance_0()), jgetf_ENCRYPTED_EXTENSION(ContextConfigurationData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_write_2__hUU(l_cryptFileWriter, ContextConfigurationPathUtil__s_getAbPath_1__hS(AdminConfigurationData__sget_CONTEXTNAME()), jm_toXmlDoc_0(l_contextConfigurationDomDocumentMapping))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdminConfiguration__m_getContextConfigurationInterface_0%(this%)
    Return AdminConfiguration__uget_contextConfigurationInterface(this)
    Return 0
    Return 0
End Function
Function AdminConfiguration__m_setContextConfigurationInterface_1__pO%(this%, p_contextConfigurationInterface%)
    Local l_contextConfigurationInterface%
    l_contextConfigurationInterface = p_contextConfigurationInterface
    AdminConfiguration__uset_contextConfigurationInterface(this, l_contextConfigurationInterface)
    Return 0
    Return 0
End Function
; jstr jls_d2cc5f9cdce9cced "getFormData"

