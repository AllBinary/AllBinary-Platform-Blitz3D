; jpackage views.business.context.modules.storefront.customizer.generic.page
; jclass PageValidationView extends PageView implements ValidationComponentInterface
; jfield PageValidationView logUtil
Global PageValidationView__sinit% = 0
Function PageValidationView__clinit%()
    If (PageValidationView__sinit <> 0) Then
        Return 0
    EndIf
    PageValidationView__sinit = 1
    PageView__clinit()
    Return 0
    Return 0
End Function
Function PageValidationView__initFields%(this%)
    PageValidationView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PageValidationView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    PageView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PageValidationView__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(PageValidationView__uget_logUtil(this), jr_concat(jr_str(jls_a3719120b49eb653), jm_getName_0(l_transformInfoInterface)), this, jr_str(jls_a4768a30ac5a4dbf))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function PageValidationView__new_1%(p_transformInfoInterface%)
    Local this%
    PageValidationView__clinit()
    this = jnew(jcid_PageValidationView, jsize_PageValidationView)
    PageValidationView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PageValidationView__m_isValid_0%(this%)
    Local l_isValid%, l_transformInfoEntityInterface%, l_pageObjectConfigInterface%, l_allViewsToBeModifiedVector%
    Local l_size%, l_index%, jfirst_N75764%, l_transformInfoInterface%, l_viewNameOfViewToBeModified%
    Local l_stringBuffer%, l_httpTransformInfoInterface%, l_specifiedTransformInfoInterface%
    Local l_hashMap%, l_title%, l_pageValidation%, l_document%, l_documentString%, jt_0%, l_e%
    Repeat
        l_isValid = 1
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(PageValidationView__uget_logUtil(this), jgetf_START(PageValidationView__uget_commonStrings(this)), this, jgetf_IS_VALID(PageValidationView__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_transformInfoEntityInterface = TransformInfoEntityBuilder__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_pageObjectConfigInterface = jm_getObjectConfigInterface_0(jm_getTransformInfoInterface_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_allViewsToBeModifiedVector = jm_getGroupTransforms_0(l_pageObjectConfigInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(PageValidationView__uget_logUtil(this), jr_concat(jr_str(jls_b8cfc1f2e0cfbd0a), jr_strOfLong(jm_size_0(l_allViewsToBeModifiedVector))), this, jr_str(jls_5b46f3c47f213cad))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_size = jm_size_0(l_allViewsToBeModifiedVector)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N75764 = 1
        Repeat
            If (Not jfirst_N75764) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N75764 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_transformInfoInterface = jm_get_1__hI(l_allViewsToBeModifiedVector, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_viewNameOfViewToBeModified = jm_getName_0(l_transformInfoInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                l_stringBuffer = StringMaker__new_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jm_getName_0(jm_getTransformInfoInterface_0(this)))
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
                jm_putF_3__hSOS(PageValidationView__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_ea737e664d79da12))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_httpTransformInfoInterface = jm_getTransformInfoInterface_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_specifiedTransformInfoInterface = jm_get_3__hSUU(l_transformInfoEntityInterface, l_viewNameOfViewToBeModified, jm_getPropertiesHashMap_0(l_httpTransformInfoInterface), jm_getPageContext_0(l_httpTransformInfoInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                l_stringBuffer = StringMaker__new_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jm_getName_0(jm_getTransformInfoInterface_0(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_1ab802d6e1c8bb99))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, l_viewNameOfViewToBeModified)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(PageValidationView__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_ea737e664d79da12))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            l_title = jm_substring_1__hI(jm_getName_0(l_specifiedTransformInfoInterface), jm_length_0(jm_getStoreName_0(jm_getTransformInfoInterface_0(this))))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_compareTo_1__hS(l_title, jr_str(jls_6a992d5529f459a4)) = 0) Then
                jm_put_2__hSS(l_hashMap, jgetf_TEXT(TitleData__s_getInstance_0()), jr_concat(jm_getStoreName_0(jm_getTransformInfoInterface_0(this)), jr_str(jls_d102c846a3eaf65c)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jm_put_2__hSS(l_hashMap, jgetf_TEXT(TitleData__s_getInstance_0()), jr_concat(jr_concat(jm_getStoreName_0(jm_getTransformInfoInterface_0(this)), jr_str(jls_64c4f363a405efa2)), l_title))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_pageValidation = PageValidation__new_1(l_hashMap)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_isValid_0(l_pageValidation) = 0) Then
                l_isValid = 0
            EndIf
            If (l_isValid = 1) Then
                l_document = DomDocumentHelper__s_create_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_appendChild_1__hU(l_document, jm_toXmlNode_1__hO(l_pageValidation, l_document))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_documentString = XmlDocumentHelper__s_toString_1__hO(l_document)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    l_stringBuffer = StringMaker__new_0()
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
                    jm_putF_3__hSOS(PageValidationView__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_IS_VALID(PageValidationView__uget_commonStrings(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                jm_write_2__hOS(CustomizerUtil__s_getInstance_0(), l_specifiedTransformInfoInterface, l_documentString)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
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
            jm_put_4__hSOSU(PageValidationView__uget_logUtil(this), jr_str(jls_fa7c2c1185ef4b84), this, jgetf_IS_VALID(PageValidationView__uget_commonStrings(this)), l_e)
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
Function PageValidationView__m_validationInfo_0%(this%)
    Local l_stringBuffer%, l_transformInfoEntityInterface%, l_objectConfig%, l_httpTransformInfoInterface%
    Local l_allViewsToBeModifiedVector%, l_size%, l_index%, jfirst_N78122%, l_transformInfoInterface%
    Local l_viewNameOfViewToBeModified%, l_specifiedTransformInfoInterface%, l_hashMap%, l_title%
    Local l_pageValidation%, jt_0%, l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_transformInfoEntityInterface = TransformInfoEntityBuilder__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_objectConfig = jm_getObjectConfigInterface_0(jm_getTransformInfoInterface_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_httpTransformInfoInterface = jm_getTransformInfoInterface_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_allViewsToBeModifiedVector = jm_getGroupTransforms_0(l_objectConfig)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_size_0(l_allViewsToBeModifiedVector)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N78122 = 1
        Repeat
            If (Not jfirst_N78122) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N78122 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_transformInfoInterface = jm_get_1__hI(l_allViewsToBeModifiedVector, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_viewNameOfViewToBeModified = jm_getName_0(l_transformInfoInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_specifiedTransformInfoInterface = jm_get_3__hSUU(l_transformInfoEntityInterface, l_viewNameOfViewToBeModified, jm_getPropertiesHashMap_0(l_httpTransformInfoInterface), jm_getPageContext_0(l_httpTransformInfoInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            l_title = jm_substring_1__hI(jm_getName_0(l_specifiedTransformInfoInterface), jm_length_0(jm_getStoreName_0(jm_getTransformInfoInterface_0(this))))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_compareTo_1__hS(l_title, jr_str(jls_6a992d5529f459a4)) = 0) Then
                jm_put_2__hSS(l_hashMap, jgetf_TEXT(TitleData__s_getInstance_0()), jr_concat(jm_getStoreName_0(jm_getTransformInfoInterface_0(this)), jr_str(jls_d102c846a3eaf65c)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jm_put_2__hSS(l_hashMap, jgetf_TEXT(TitleData__s_getInstance_0()), jr_concat(jr_concat(jm_getStoreName_0(jm_getTransformInfoInterface_0(this)), jr_str(jls_64c4f363a405efa2)), l_title))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_pageValidation = PageValidation__new_1(l_hashMap)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_isValid_0(l_pageValidation) = 0) Then
                jm_append_1__hS(l_stringBuffer, jr_concat(jr_str(jls_d622f598b2145885), jm_getName_0(l_specifiedTransformInfoInterface)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_concat(jr_str(jls_24a628373653aee8), jr_strOf(l_hashMap)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_concat(jr_str(jls_c0275623e82c1bfd), jr_strOf(jm_validationInfo_0(l_pageValidation))))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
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
            jm_put_4__hSOSU(PageValidationView__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jr_str(jls_5edb4c1fa24e2883)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PageValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function PageValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function PageValidationView__m_getTransformInfoInterface_0%(this%)
    Return PageView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_1ab802d6e1c8bb99 " is adding data to view: "
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_24a628373653aee8 "PageValidation:"
; jstr jls_4b167ae7f51c89d5 " is modifying view: "
; jstr jls_5b46f3c47f213cad "get(transformInfoInterface)"
; jstr jls_5edb4c1fa24e2883 "An auto generated page name was invalid."
; jstr jls_64c4f363a405efa2 " -"
; jstr jls_6a992d5529f459a4 "index"
; jstr jls_9606d816ec2a5c74 " is changing data in "
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_a3719120b49eb653 "View Name: "
; jstr jls_a4768a30ac5a4dbf "PageViewValidation()"
; jstr jls_b41285f151e1a966 " to the following data:~000A"
; jstr jls_b8cfc1f2e0cfbd0a "Views To Be Modified: "
; jstr jls_c0275623e82c1bfd "PageValidation Info:"
; jstr jls_d102c846a3eaf65c " - Home Page"
; jstr jls_d622f598b2145885 "TransformInfo Name for PageValidation:"
; jstr jls_ea737e664d79da12 "insert()"
; jstr jls_fa7c2c1185ef4b84 "Failed to validate"

