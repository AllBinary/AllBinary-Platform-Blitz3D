; jpackage views.compound.objectConfig
; jclass CompoundContextTransformInfoObjectConfig extends GenericStoreTransformInfoObjectConfig
; jfield CompoundContextTransformInfoObjectConfig logUtil
Global CompoundContextTransformInfoObjectConfig__sinit% = 0
Function CompoundContextTransformInfoObjectConfig__clinit%()
    If (CompoundContextTransformInfoObjectConfig__sinit <> 0) Then
        Return 0
    EndIf
    CompoundContextTransformInfoObjectConfig__sinit = 1
    GenericStoreTransformInfoObjectConfig__clinit()
    Return 0
    Return 0
End Function
Function CompoundContextTransformInfoObjectConfig__initFields%(this%)
    CompoundContextTransformInfoObjectConfig__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompoundContextTransformInfoObjectConfig__init_2%(this%, p_abeClientInformation%, p_transformInfoInterface%)
    Local l_abeClientInformation%, l_transformInfoInterface%
    l_abeClientInformation = p_abeClientInformation
    l_transformInfoInterface = p_transformInfoInterface
    GenericStoreTransformInfoObjectConfig__init_2(this, l_abeClientInformation, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CompoundContextTransformInfoObjectConfig__initFields(this)
    Return 0
    Return 0
End Function
Function CompoundContextTransformInfoObjectConfig__new_2%(p_abeClientInformation%, p_transformInfoInterface%)
    Local this%
    CompoundContextTransformInfoObjectConfig__clinit()
    this = jnew(jcid_CompoundContextTransformInfoObjectConfig, jsize_CompoundContextTransformInfoObjectConfig)
    CompoundContextTransformInfoObjectConfig__init_2(this, p_abeClientInformation, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CompoundContextTransformInfoObjectConfig__init_3%(this%, p_abeClientInformation%, p_transformInfoInterface%, p_document%)
    Local l_abeClientInformation%, l_transformInfoInterface%, l_document%
    l_abeClientInformation = p_abeClientInformation
    l_transformInfoInterface = p_transformInfoInterface
    l_document = p_document
    GenericStoreTransformInfoObjectConfig__init_3(this, l_abeClientInformation, l_transformInfoInterface, l_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CompoundContextTransformInfoObjectConfig__initFields(this)
    jm_setDocument_1__hU(this, jm_generate_1__hU(this, jm_toXmlDoc_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompoundContextTransformInfoObjectConfig__new_3%(p_abeClientInformation%, p_transformInfoInterface%, p_document%)
    Local this%
    CompoundContextTransformInfoObjectConfig__clinit()
    this = jnew(jcid_CompoundContextTransformInfoObjectConfig, jsize_CompoundContextTransformInfoObjectConfig)
    CompoundContextTransformInfoObjectConfig__init_3(this, p_abeClientInformation, p_transformInfoInterface, p_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CompoundContextTransformInfoObjectConfig__init_4%(this%, p_abeClientInformation%, p_transformInfoInterface%, p_name%, p_type%)
    Local l_abeClientInformation%, l_transformInfoInterface%, l_name%, l_type%
    l_abeClientInformation = p_abeClientInformation
    l_transformInfoInterface = p_transformInfoInterface
    l_name = p_name
    l_type = p_type
    GenericStoreTransformInfoObjectConfig__init_4(this, l_abeClientInformation, l_transformInfoInterface, l_name, l_type)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CompoundContextTransformInfoObjectConfig__initFields(this)
    jm_setDocument_1__hU(this, jm_generate_1__hU(this, jm_toXmlDoc_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompoundContextTransformInfoObjectConfig__new_4%(p_abeClientInformation%, p_transformInfoInterface%, p_name%, p_type%)
    Local this%
    CompoundContextTransformInfoObjectConfig__clinit()
    this = jnew(jcid_CompoundContextTransformInfoObjectConfig, jsize_CompoundContextTransformInfoObjectConfig)
    CompoundContextTransformInfoObjectConfig__init_4(this, p_abeClientInformation, p_transformInfoInterface, p_name, p_type)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CompoundContextTransformInfoObjectConfig__m_get_0%(this%)
    Local l_storeName%, l_httpTransformInfoInterface%, l_templateNameOverride%, l_stringBuffer%
    Local l_rootComponentInterface%, l_viewVector%, l_rootView%, l_startXMLHeader%, l_endXMLHeader%
    Local l_size%, l_index%, jfirst_N73973%, l_objectConfigTransformInfoDomNode%, l_templateKey%
    Local l_componentInterface%, l_replacementViewString%, l_templateValue%, l_replace%
    l_storeName = jm_getStoreName_0(jm_getTransformInfoInterface_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_httpTransformInfoInterface = jm_getTransformInfoInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_templateNameOverride = jm_getNonNull_1__hO(StringUtil__s_getInstance_0(), jm_get_1__hS(jm_getPropertiesHashMap_0(l_httpTransformInfoInterface), jgetf_PARTIAL(TransformInfoData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_storeName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_templateNameOverride)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, RootTransformInfoData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rootComponentInterface = jm_getInstance_3__hUSU(TransformFactory__s_getInstance_0(), CompoundContextTransformInfoObjectConfig__uget_abeClientInformation(this), jm_toString_0(l_stringBuffer), jm_getTransformInfoInterface_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_viewVector = jm_getTransformDomNodes_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(CompoundContextTransformInfoObjectConfig__uget_logUtil(this), jr_concat(jr_str(jls_9199750db8640ae0), jr_strOfLong(jm_size_0(l_viewVector))), this, jr_str(jls_5b46f3c47f213cad))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_rootView = jm_view_0(l_rootComponentInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_startXMLHeader = jr_str(jls_fc140bec4375147f)
    l_endXMLHeader = jr_str(jls_782d6632796cf26a)
    l_size = jm_size_0(l_viewVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N73973 = 1
    Repeat
        If (Not jfirst_N73973) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N73973 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_objectConfigTransformInfoDomNode = jm_get_1__hI(l_viewVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_templateKey = jm_getReplaceKey_0(l_objectConfigTransformInfoDomNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_componentInterface = jm_getInstance_3__hUSU(TransformFactory__s_getInstance_0(), CompoundContextTransformInfoObjectConfig__uget_abeClientInformation(this), jm_getName_0(jm_getTransformInfoInterface_0(l_objectConfigTransformInfoDomNode)), jm_getTransformInfoInterface_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_replacementViewString = jm_view_0(l_componentInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_replacementViewString = DocumentToNode__s_convertDocumentToNodeString_1__hS(l_replacementViewString)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_startXMLHeader)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_replacementViewString)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_endXMLHeader)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_templateValue = jm_toString_0(l_stringBuffer)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_d7aae15b6eea0059))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_templateKey)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_8d002072094958c2))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_templateValue)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(CompoundContextTransformInfoObjectConfig__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_712109514c51d857))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_replace = Replace__new_2(l_templateKey, l_templateValue)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_rootView = jm_all_1__hS(l_replace, l_rootView)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(CompoundContextTransformInfoObjectConfig__uget_logUtil(this), jr_concat(jr_str(jls_f4cf64b27e84ef24), l_rootView), this, jr_str(jls_712109514c51d857))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_rootView
    Return 0
    Return 0
End Function
Function CompoundContextTransformInfoObjectConfig__m_createInputStream_0%(this%)
    Local l_completeTemplateViewBytes%, l_bais%
    l_completeTemplateViewBytes = jm_getBytes_0(jm_get_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bais = ByteArrayInputStream__new_1(l_completeTemplateViewBytes)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(CompoundContextTransformInfoObjectConfig__uget_logUtil(this), jr_concat(jr_str(jls_f901220202345635), jm_toString_0(jr_newString1(l_completeTemplateViewBytes))), this, jr_str(jls_aa116f83c87325e0))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_bais
    Return 0
    Return 0
End Function
; jstr jls_5b46f3c47f213cad "get(transformInfoInterface)"
; jstr jls_712109514c51d857 "get()"
; jstr jls_782d6632796cf26a "]]></xsl:text>"
; jstr jls_8d002072094958c2 " with "
; jstr jls_9199750db8640ae0 "Root View Called with: "
; jstr jls_aa116f83c87325e0 "createInputStream()"
; jstr jls_d7aae15b6eea0059 "Replacing: "
; jstr jls_f4cf64b27e84ef24 "End: Result of a compound view: "
; jstr jls_f901220202345635 "Template: "
; jstr jls_fc140bec4375147f "<xsl:text disable-output-escaping=~0022yes~0022 ><![CDATA["

