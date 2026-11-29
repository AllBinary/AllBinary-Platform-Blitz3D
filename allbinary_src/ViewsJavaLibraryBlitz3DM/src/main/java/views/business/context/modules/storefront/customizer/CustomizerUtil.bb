; jpackage views.business.context.modules.storefront.customizer
; jclass CustomizerUtil extends Object
; jfield CustomizerUtil logUtil
Global CustomizerUtil__sinit% = 0
Global CustomizerUtil__sv_instance% = 0
Function CustomizerUtil__sget_instance%()
    CustomizerUtil__clinit()
    Return CustomizerUtil__sv_instance
    Return 0
End Function
Function CustomizerUtil__sset_instance%(v%)
    CustomizerUtil__clinit()
    CustomizerUtil__sv_instance = v
    Return v
    Return 0
End Function
Function CustomizerUtil__clinit%()
    If (CustomizerUtil__sinit <> 0) Then
        Return 0
    EndIf
    CustomizerUtil__sinit = 1
    Object__clinit()
    CustomizerUtil__sv_instance = CustomizerUtil__new_0()
    Return 0
    Return 0
End Function
Function CustomizerUtil__initFields%(this%)
    CustomizerUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomizerUtil__s_getInstance_0%()
    CustomizerUtil__clinit()
    Return CustomizerUtil__sget_instance()
    Return 0
    Return 0
End Function
Function CustomizerUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomizerUtil__initFields(this)
    Return 0
    Return 0
End Function
Function CustomizerUtil__new_0%()
    Local this%
    CustomizerUtil__clinit()
    this = jnew(jcid_CustomizerUtil, jsize_CustomizerUtil)
    CustomizerUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomizerUtil__m_getTransformInfoInterfaceToCustomize_2__pOO%(this%, p_customizerTransformInfoInterface%, p_transformInfoInterface%)
    Local l_customizerTransformInfoInterface%, l_transformInfoInterface%, l_transformInfoEntityInterface%
    Local l_viewName%, l_httpTransformInfoInterface%, l_customizedTransformInfoInterface%
    l_customizerTransformInfoInterface = p_customizerTransformInfoInterface
    l_transformInfoInterface = p_transformInfoInterface
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(CustomizerUtil__uget_logUtil(this), jr_concat(jr_str(jls_a3719120b49eb653), jm_getName_0(l_customizerTransformInfoInterface)), this, jr_str(jls_978189b6b0e64b7a))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_transformInfoEntityInterface = TransformInfoEntityBuilder__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_viewName = jm_getName_0(l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_httpTransformInfoInterface = l_customizerTransformInfoInterface
    l_customizedTransformInfoInterface = jm_get_3__hSUU(l_transformInfoEntityInterface, l_viewName, jm_getPropertiesHashMap_0(l_httpTransformInfoInterface), jm_getPageContext_0(l_httpTransformInfoInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_customizedTransformInfoInterface
    Return 0
    Return 0
End Function
Function CustomizerUtil__m_getTransformInfoObjectConfigComponentNodesToCustomize_2__pOO%(this%, p_customizerTransformInfoInterface%, p_transformInfoInterface%)
    Local l_customizerTransformInfoInterface%, l_transformInfoInterface%, l_transformInfoEntityInterface%
    Local l_viewName%, l_httpTransformInfoInterface%, l_customizedTransformInfoInterface%
    l_customizerTransformInfoInterface = p_customizerTransformInfoInterface
    l_transformInfoInterface = p_transformInfoInterface
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(CustomizerUtil__uget_logUtil(this), jr_concat(jr_str(jls_a3719120b49eb653), jm_getName_0(l_customizerTransformInfoInterface)), this, jr_str(jls_32164ea899f759d2))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_transformInfoEntityInterface = TransformInfoEntityBuilder__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_viewName = jm_getName_0(l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_httpTransformInfoInterface = l_customizerTransformInfoInterface
    l_customizedTransformInfoInterface = jm_get_3__hSUU(l_transformInfoEntityInterface, l_viewName, jm_getPropertiesHashMap_0(l_httpTransformInfoInterface), jm_getPageContext_0(l_httpTransformInfoInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getTransformInfoObjectConfigComponentNodes_1__hO(this, l_customizedTransformInfoInterface)
    Return 0
    Return 0
End Function
Function CustomizerUtil__m_getTransformInfoObjectConfigComponentNodes_1__pO%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%, l_transformInfoObjectConfigInterface%
    l_transformInfoInterface = p_transformInfoInterface
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(CustomizerUtil__uget_logUtil(this), jr_concat(jr_str(jls_a3719120b49eb653), jm_getName_0(l_transformInfoInterface)), this, jr_str(jls_1b7f152730a5a15f))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_transformInfoObjectConfigInterface = jm_getObjectConfigInterface_0(l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getTransforms_0(l_transformInfoObjectConfigInterface)
    Return 0
    Return 0
End Function
Function CustomizerUtil__m_getTransformInfoObjectConfigGroupComponentNodes_1__pO%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%, l_transformInfoObjectConfigInterface%
    l_transformInfoInterface = p_transformInfoInterface
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(CustomizerUtil__uget_logUtil(this), jr_concat(jr_str(jls_a3719120b49eb653), jm_getName_0(l_transformInfoInterface)), this, jr_str(jls_1b7f152730a5a15f))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_transformInfoObjectConfigInterface = jm_getObjectConfigInterface_0(l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getGroupTransforms_0(l_transformInfoObjectConfigInterface)
    Return 0
    Return 0
End Function
Function CustomizerUtil__m_insert_2__pOO%(this%, p_transformInfoInterface%, p_domNodeInterface%)
    Local l_transformInfoInterface%, l_domNodeInterface%, l_transformInfoEntityInterface%, l_allViewsToBeModified%
    Local l_document%, l_documentString%, l_stringBuffer%, l_size%, l_index%, jfirst_N75553%
    Local l_transformInfo%, l_viewNameOfViewToBeModified%, l_httpTransformInfoInterface%, l_specifiedTransformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    l_domNodeInterface = p_domNodeInterface
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(CustomizerUtil__uget_logUtil(this), jr_concat(jr_str(jls_a3719120b49eb653), jm_getName_0(l_transformInfoInterface)), this, jr_str(jls_ea737e664d79da12))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_transformInfoEntityInterface = TransformInfoEntityBuilder__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_allViewsToBeModified = jm_getTransformInfoObjectConfigGroupComponentNodes_1__hO(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_document = DomDocumentHelper__s_create_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_document, jm_toXmlNode_1__hO(l_domNodeInterface, l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_documentString = XmlDocumentHelper__s_toString_1__hO(l_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_append_1__hS(l_stringBuffer, jr_str(jls_1a3d8383434af015))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, jm_size_0(l_allViewsToBeModified))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_3e54b4ba8fe7edcf))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, l_documentString)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(CustomizerUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_ea737e664d79da12))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_setData_1__hS(l_transformInfoInterface, l_documentString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_allViewsToBeModified)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N75553 = 1
    Repeat
        If (Not jfirst_N75553) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N75553 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_transformInfo = jm_get_1__hI(l_allViewsToBeModified, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_viewNameOfViewToBeModified = jm_getName_0(l_transformInfo)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getName_0(l_transformInfoInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_4b167ae7f51c89d5))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_viewNameOfViewToBeModified)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(CustomizerUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_ea737e664d79da12))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_httpTransformInfoInterface = l_transformInfoInterface
        l_specifiedTransformInfoInterface = jm_get_3__hSUU(l_transformInfoEntityInterface, l_viewNameOfViewToBeModified, jm_getPropertiesHashMap_0(l_httpTransformInfoInterface), jm_getPageContext_0(l_httpTransformInfoInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_specifiedTransformInfoInterface = 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jm_getName_0(l_transformInfoInterface))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_ba58de5f3059b01b))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, l_viewNameOfViewToBeModified)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_e99167a44dc9817d))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(CustomizerUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_ea737e664d79da12))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Else
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(CustomizerUtil__uget_logUtil(this), jr_concat(jr_concat(jm_getName_0(l_transformInfoInterface), jr_str(jls_1ab802d6e1c8bb99)), l_viewNameOfViewToBeModified), this, jr_str(jls_ea737e664d79da12))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, l_viewNameOfViewToBeModified)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_9606d816ec2a5c74))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jm_toString_0(jm_getDataFilePath_0(l_specifiedTransformInfoInterface)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_b41285f151e1a966))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, l_documentString)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(CustomizerUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_ea737e664d79da12))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_write_2__hOS(this, l_specifiedTransformInfoInterface, l_documentString)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomizerUtil__m_write_2__pOS%(this%, p_specifiedTransformInfoInterface%, p_documentString%)
    Local l_specifiedTransformInfoInterface%, l_documentString%, l_transformInfoEntityInterface%
    l_specifiedTransformInfoInterface = p_specifiedTransformInfoInterface
    l_documentString = p_documentString
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(CustomizerUtil__uget_logUtil(this), jr_concat(jr_str(jls_a3719120b49eb653), jm_getName_0(l_specifiedTransformInfoInterface)), this, jr_str(jls_073d3eabcd3870d3))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_transformInfoEntityInterface = TransformInfoEntityBuilder__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setData_1__hS(l_specifiedTransformInfoInterface, l_documentString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_1__hU(l_transformInfoEntityInterface, jm_toHashMap_0(l_specifiedTransformInfoInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomizerUtil__m_getViewDataForComponentsInObjectConfig_1__pO%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%, l_transformInfoObjectConfigInterface%, l_allViewsToBeModified%
    Local l_transformInfoEntityInterface%, l_size%, l_index%, jfirst_N77610%, l_nextTransformInfoInterface%
    Local l_viewNameOfViewToBeModified%, l_httpTransformInfoInterface%, l_specifiedTransformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(CustomizerUtil__uget_logUtil(this), jr_concat(jr_str(jls_a3719120b49eb653), jm_getName_0(l_transformInfoInterface)), this, jr_str(jls_0b21c4b83db8ca9b))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_transformInfoObjectConfigInterface = jm_getObjectConfigInterface_0(l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_allViewsToBeModified = jm_getGroupTransforms_0(l_transformInfoObjectConfigInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_transformInfoEntityInterface = TransformInfoEntityBuilder__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_allViewsToBeModified)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N77610 = 1
    Repeat
        If (Not jfirst_N77610) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N77610 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_nextTransformInfoInterface = jm_get_1__hI(l_allViewsToBeModified, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_viewNameOfViewToBeModified = jm_getName_0(l_nextTransformInfoInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_httpTransformInfoInterface = l_transformInfoInterface
        l_specifiedTransformInfoInterface = jm_get_3__hSUU(l_transformInfoEntityInterface, l_viewNameOfViewToBeModified, jm_getPropertiesHashMap_0(l_httpTransformInfoInterface), jm_getPageContext_0(l_httpTransformInfoInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_getDataDocument_0(l_specifiedTransformInfoInterface)
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jthrow(Exception__new_1(jr_str(jls_ddbec4c851808ffb)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_073d3eabcd3870d3 "write()"
; jstr jls_0b21c4b83db8ca9b "getViewDataForComponentsInObjectConfig()"
; jstr jls_1a3d8383434af015 "Total Views For Modification: "
; jstr jls_1ab802d6e1c8bb99 " is adding data to view: "
; jstr jls_1b7f152730a5a15f "getTransformInfoObjectConfigComponentNodes()"
; jstr jls_32164ea899f759d2 "getTransformInfoObjectConfigComponentNodesToCustomize()"
; jstr jls_3e54b4ba8fe7edcf " New Xml/Data: "
; jstr jls_4b167ae7f51c89d5 " is modifying view: "
; jstr jls_9606d816ec2a5c74 " is changing data in "
; jstr jls_978189b6b0e64b7a "getTransformInfoInterfaceToCustomize()"
; jstr jls_a3719120b49eb653 "View Name: "
; jstr jls_b41285f151e1a966 " to the following data:~000A"
; jstr jls_ba58de5f3059b01b " is unable to add data to view: "
; jstr jls_ddbec4c851808ffb "No Components Specified in ObjectConfig"
; jstr jls_e99167a44dc9817d " since it does not exist"
; jstr jls_ea737e664d79da12 "insert()"

