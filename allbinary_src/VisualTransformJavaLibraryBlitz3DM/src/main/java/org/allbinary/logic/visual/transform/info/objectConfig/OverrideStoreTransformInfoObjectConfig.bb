; jpackage org.allbinary.logic.visual.transform.info.objectConfig
; jclass OverrideStoreTransformInfoObjectConfig extends GenericStoreTransformInfoObjectConfig
Global OverrideStoreTransformInfoObjectConfig__sinit% = 0
Function OverrideStoreTransformInfoObjectConfig__clinit%()
    If (OverrideStoreTransformInfoObjectConfig__sinit <> 0) Then
        Return 0
    EndIf
    OverrideStoreTransformInfoObjectConfig__sinit = 1
    GenericStoreTransformInfoObjectConfig__clinit()
    Return 0
    Return 0
End Function
Function OverrideStoreTransformInfoObjectConfig__initFields%(this%)
    Return 0
    Return 0
End Function
Function OverrideStoreTransformInfoObjectConfig__init_2%(this%, p_abeClientInformation%, p_transformInfoInterface%)
    Local l_abeClientInformation%, l_transformInfoInterface%
    l_abeClientInformation = p_abeClientInformation
    l_transformInfoInterface = p_transformInfoInterface
    GenericStoreTransformInfoObjectConfig__init_2(this, l_abeClientInformation, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OverrideStoreTransformInfoObjectConfig__initFields(this)
    Return 0
    Return 0
End Function
Function OverrideStoreTransformInfoObjectConfig__new_2%(p_abeClientInformation%, p_transformInfoInterface%)
    Local this%
    OverrideStoreTransformInfoObjectConfig__clinit()
    this = jnew(jcid_OverrideStoreTransformInfoObjectConfig, jsize_OverrideStoreTransformInfoObjectConfig)
    OverrideStoreTransformInfoObjectConfig__init_2(this, p_abeClientInformation, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OverrideStoreTransformInfoObjectConfig__init_3%(this%, p_abeClientInformation%, p_transformInfoInterface%, p_document%)
    Local l_abeClientInformation%, l_transformInfoInterface%, l_document%
    l_abeClientInformation = p_abeClientInformation
    l_transformInfoInterface = p_transformInfoInterface
    l_document = p_document
    GenericStoreTransformInfoObjectConfig__init_3(this, l_abeClientInformation, l_transformInfoInterface, l_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OverrideStoreTransformInfoObjectConfig__initFields(this)
    jm_setDocument_1__hO(this, jm_generate_1__hU(this, jm_toXmlDoc_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OverrideStoreTransformInfoObjectConfig__new_3%(p_abeClientInformation%, p_transformInfoInterface%, p_document%)
    Local this%
    OverrideStoreTransformInfoObjectConfig__clinit()
    this = jnew(jcid_OverrideStoreTransformInfoObjectConfig, jsize_OverrideStoreTransformInfoObjectConfig)
    OverrideStoreTransformInfoObjectConfig__init_3(this, p_abeClientInformation, p_transformInfoInterface, p_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OverrideStoreTransformInfoObjectConfig__init_4%(this%, p_abeClientInformation%, p_transformInfoInterface%, p_name%, p_type%)
    Local l_abeClientInformation%, l_transformInfoInterface%, l_name%, l_type%
    l_abeClientInformation = p_abeClientInformation
    l_transformInfoInterface = p_transformInfoInterface
    l_name = p_name
    l_type = p_type
    GenericStoreTransformInfoObjectConfig__init_4(this, l_abeClientInformation, l_transformInfoInterface, l_name, l_type)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OverrideStoreTransformInfoObjectConfig__initFields(this)
    jm_setDocument_1__hO(this, jm_generate_1__hU(this, jm_toXmlDoc_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OverrideStoreTransformInfoObjectConfig__new_4%(p_abeClientInformation%, p_transformInfoInterface%, p_name%, p_type%)
    Local this%
    OverrideStoreTransformInfoObjectConfig__clinit()
    this = jnew(jcid_OverrideStoreTransformInfoObjectConfig, jsize_OverrideStoreTransformInfoObjectConfig)
    OverrideStoreTransformInfoObjectConfig__init_4(this, p_abeClientInformation, p_transformInfoInterface, p_name, p_type)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OverrideStoreTransformInfoObjectConfig__m_generate_1__pO%(this%, p_objectConfigDocument%)
    Local l_objectConfigDocument%, l_newObjectConfigDocument%
    l_objectConfigDocument = p_objectConfigDocument
    l_newObjectConfigDocument = GenericStoreTransformInfoObjectConfig__m_generate_1__hO(this, l_objectConfigDocument)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_newObjectConfigDocument
    Return 0
    Return 0
End Function

