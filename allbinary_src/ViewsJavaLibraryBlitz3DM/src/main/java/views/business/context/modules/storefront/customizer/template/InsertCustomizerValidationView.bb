; jpackage views.business.context.modules.storefront.customizer.template
; jclass InsertCustomizerValidationView extends HttpStoreComponentView implements ValidationComponentInterface
; jfield InsertCustomizerValidationView logUtil viewName
Global InsertCustomizerValidationView__sinit% = 0
Function InsertCustomizerValidationView__clinit%()
    If (InsertCustomizerValidationView__sinit <> 0) Then
        Return 0
    EndIf
    InsertCustomizerValidationView__sinit = 1
    HttpStoreComponentView__clinit()
    Return 0
    Return 0
End Function
Function InsertCustomizerValidationView__initFields%(this%)
    InsertCustomizerValidationView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InsertCustomizerValidationView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%, l_requestHashMap%
    l_transformInfoInterface = p_transformInfoInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InsertCustomizerValidationView__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(InsertCustomizerValidationView__uget_logUtil(this), jr_concat(jr_str(jls_a3719120b49eb653), jm_getName_0(l_transformInfoInterface)), this, jgetf_CONSTRUCTOR(InsertCustomizerValidationView__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_requestHashMap = jm_toHashMap_0(RequestParams__new_1(jm_getPageContext_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InsertCustomizerValidationView__uset_viewName(this, jm_get_1__hS(l_requestHashMap, jgetf_NAME(TransformInfoData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InsertCustomizerValidationView__new_1%(p_transformInfoInterface%)
    Local this%
    InsertCustomizerValidationView__clinit()
    this = jnew(jcid_InsertCustomizerValidationView, jsize_InsertCustomizerValidationView)
    InsertCustomizerValidationView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InsertCustomizerValidationView__m_isValid_0%(this%)
    Local l_isValid%, l_objectConfig%, l_componentVector%, l_size%, l_stringBuffer%, l_index%
    Local jfirst_N73667%, l_transformInfo%, l_transformInfoName%, l_componentInterface%, l_templateViewObjectConfig%
    Local l_storeName%, l_endIndex%, l_storePrepend%, l_viewNamePostfix%, l_newViewNameStringBuffer%
    Local l_commonSeps%, l_transformInfosData%, l_newViewName%, l_updatedTransformInfoHashMap%
    Local jt_0%, l_e%
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(InsertCustomizerValidationView__uget_logUtil(this), jr_str(jls_dd9b41de3aab247d), this, jgetf_IS_VALID(InsertCustomizerValidationView__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_isValid = 1
        If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), InsertCustomizerValidationView__uget_viewName(this)) <> 0) Then
            l_isValid = 0
        Else
            l_objectConfig = NoTemplateTransformInfoObjectConfig__new_2(jm_getTransformInfoInterface_0(this), jm_toXmlDoc_0(jm_getObjectConfigInterface_0(jm_getTransformInfoInterface_0(this))))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_componentVector = jm_getGroupTransforms_0(l_objectConfig)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_size = jm_size_0(l_componentVector)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                l_stringBuffer = StringMaker__new_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_df38768bfd2c4903))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_appendint_1__hI(l_stringBuffer, jm_size_0(l_componentVector))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_5dc907009e1b2739))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(InsertCustomizerValidationView__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_IS_VALID(InsertCustomizerValidationView__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_index = 0
            jfirst_N73667 = 1
            Repeat
                If (Not jfirst_N73667) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N73667 = 0
                If (Not (l_index < l_size)) Then
                    Exit
                EndIf
                l_transformInfo = jm_get_1__hI(l_componentVector, l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_transformInfoName = jm_getName_0(l_transformInfo)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_putF_3__hSOS(InsertCustomizerValidationView__uget_logUtil(this), jr_concat(jr_str(jls_6f95fceb2bf98158), l_transformInfoName), this, jgetf_IS_VALID(InsertCustomizerValidationView__uget_commonStrings(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                l_componentInterface = jm_getInstance_3__hUSO(TransformFactory__s_getInstance_0(), InsertCustomizerValidationView__uget_abeClientInformation(this), l_transformInfoName, jm_getTransformInfoInterface_0(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_templateViewObjectConfig = InsertTemplateCustomizerTransformInfoObjectConfig__new_2(jm_getTransformInfoInterface_0(l_componentInterface), jm_toXmlDoc_0(jm_getObjectConfigInterface_0(jm_getTransformInfoInterface_0(l_componentInterface))))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_storeName = jm_getStoreName_0(jm_getTransformInfoInterface_0(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_endIndex = (jm_indexOf_1__hS(InsertCustomizerValidationView__uget_viewName(this), l_storeName) + jm_length_0(l_storeName))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_storePrepend = jm_substring_2__hII(InsertCustomizerValidationView__uget_viewName(this), 0, l_endIndex)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_viewNamePostfix = jm_substring_2__hII(InsertCustomizerValidationView__uget_viewName(this), l_endIndex, jm_length_0(InsertCustomizerValidationView__uget_viewName(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_newViewNameStringBuffer = StringMaker__new_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_newViewNameStringBuffer, l_storePrepend)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_commonSeps = CommonSeps__s_getInstance_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_transformInfosData = TransformInfosData__s_getInstance_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_indexOf_1__hS(l_transformInfoName, jgetf_SMALL_PREVIEW(l_transformInfosData)) >= 0) Then
                    jm_append_1__hS(l_newViewNameStringBuffer, jgetf_SPACE(l_commonSeps))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_newViewNameStringBuffer, jgetf_SMALL_PREVIEW(l_transformInfosData))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                ElseIf (jm_indexOf_1__hS(l_transformInfoName, jgetf_PREVIEW(l_transformInfosData)) >= 0) Then
                    jm_append_1__hS(l_newViewNameStringBuffer, jgetf_SPACE(l_commonSeps))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_newViewNameStringBuffer, jgetf_PREVIEW(l_transformInfosData))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                jm_append_1__hS(l_newViewNameStringBuffer, jgetf_SPACE(l_commonSeps))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_newViewNameStringBuffer, l_viewNamePostfix)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_indexOf_1__hS(l_transformInfoName, GeneratorTransformInfoData__sget_NAME()) >= 0) Then
                    jm_append_1__hS(l_newViewNameStringBuffer, jgetf_SPACE(l_commonSeps))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_newViewNameStringBuffer, GeneratorTransformInfoData__sget_NAME())
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                l_newViewName = jm_toString_0(l_newViewNameStringBuffer)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    l_stringBuffer = StringMaker__new_0()
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_aa778a5c6f25bfea))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, l_transformInfoName)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_a0114586f483e49b))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, l_newViewName)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_putF_3__hSOS(InsertCustomizerValidationView__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_IS_VALID(InsertCustomizerValidationView__uget_commonStrings(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                jm_set_1__hS(l_templateViewObjectConfig, l_newViewName)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    l_stringBuffer = StringMaker__new_0()
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_aa778a5c6f25bfea))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, l_transformInfoName)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_78bee23a8f6d8e9f))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jm_toString_0(l_templateViewObjectConfig))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_putF_3__hSOS(InsertCustomizerValidationView__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_IS_VALID(InsertCustomizerValidationView__uget_commonStrings(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                jm_setObjectConfigInterface_1__hO(jm_getTransformInfoInterface_0(l_componentInterface), l_templateViewObjectConfig)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_updatedTransformInfoHashMap = jm_toHashMap_0(jm_getTransformInfoInterface_0(l_componentInterface))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_update_1__hO(TransformInfoEntityBuilder__s_getInstance_0(), l_updatedTransformInfoHashMap)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_isValid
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
            jm_put_4__hSOSU(InsertCustomizerValidationView__uget_logUtil(this), jr_str(jls_fa7c2c1185ef4b84), this, jgetf_IS_VALID(InsertCustomizerValidationView__uget_commonStrings(this)), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InsertCustomizerValidationView__m_validationInfo_0%(this%)
    Local l_stringBuffer%, jt_0%, l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_710bd5e17fe0aaf1))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_toString_0(l_stringBuffer)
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
            jm_put_4__hSOSU(InsertCustomizerValidationView__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jr_str(jls_159b8b9cf207cd12)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InsertCustomizerValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function InsertCustomizerValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function InsertCustomizerValidationView__m_view_0%(this%)
    Return jm_view_1__hO(ValidationOnlyTempUtil__s_getInstance_0(), this)
    Return 0
    Return 0
End Function
Function InsertCustomizerValidationView__m_getTransformInfoInterface_0%(this%)
    Return HttpStoreComponentView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_159b8b9cf207cd12 "Error Getting Validation Info"
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_5dc907009e1b2739 " Components"
; jstr jls_6f95fceb2bf98158 "Setting Template Component with ViewName: "
; jstr jls_710bd5e17fe0aaf1 "Error: Template Name Is Empty."
; jstr jls_78bee23a8f6d8e9f "~000A with ObjectConfig: "
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_a0114586f483e49b "~000A Now Pointing To View Name: "
; jstr jls_a3719120b49eb653 "View Name: "
; jstr jls_aa778a5c6f25bfea "Template Component: "
; jstr jls_dd9b41de3aab247d "Started Validation"
; jstr jls_df38768bfd2c4903 "Pointing "
; jstr jls_fa7c2c1185ef4b84 "Failed to validate"

