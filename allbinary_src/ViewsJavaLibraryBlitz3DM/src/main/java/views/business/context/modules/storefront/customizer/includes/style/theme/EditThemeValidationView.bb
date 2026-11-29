; jpackage views.business.context.modules.storefront.customizer.includes.style.theme
; jclass EditThemeValidationView extends ThemeCustomizerView implements ValidationComponentInterface
; jfield EditThemeValidationView logUtil
Global EditThemeValidationView__sinit% = 0
Function EditThemeValidationView__clinit%()
    If (EditThemeValidationView__sinit <> 0) Then
        Return 0
    EndIf
    EditThemeValidationView__sinit = 1
    ThemeCustomizerView__clinit()
    Return 0
    Return 0
End Function
Function EditThemeValidationView__initFields%(this%)
    EditThemeValidationView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function EditThemeValidationView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    ThemeCustomizerView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EditThemeValidationView__initFields(this)
    Return 0
    Return 0
End Function
Function EditThemeValidationView__new_1%(p_transformInfoInterface%)
    Local this%
    EditThemeValidationView__clinit()
    this = jnew(jcid_EditThemeValidationView, jsize_EditThemeValidationView)
    EditThemeValidationView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EditThemeValidationView__m_isValid_0%(this%)
    Local l_isValid%, l_categoryFactoryInterface%, l_categoryLoaderInterface%, l_rootStoreThemeCategoryInterface%
    Local l_storeThemeCategoryInterface%, l_domNodeInterface%, l_document%, l_documentString%
    Local jt_0%, l_e%
    Repeat
        l_isValid = 1
        l_categoryFactoryInterface = StoreThemeCategoryFactory__new_1(jm_getTransformInfoInterface_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_categoryLoaderInterface = CategoryLoaderFactory__s_getInstance_1__hO(l_categoryFactoryInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_rootStoreThemeCategoryInterface = jm_getRootInstance_0(l_categoryFactoryInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_storeThemeCategoryInterface = jm_getAll_1__hO(l_categoryLoaderInterface, l_rootStoreThemeCategoryInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        EditThemeValidationView__uset_validationInterface(this, StoreThemeCategoryPathValidationView__new_1(l_storeThemeCategoryInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_isValid = jm_isValid_0(EditThemeValidationView__uget_validationInterface(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_domNodeInterface = EditThemeValidationView__uget_validationInterface(this)
        l_document = DomDocumentHelper__s_create_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_document, jm_toXmlNode_1__hO(l_domNodeInterface, l_document))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_documentString = XmlDocumentHelper__s_toString_1__hO(l_document)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(EditThemeValidationView__uget_logUtil(this), jr_concat(jr_str(jls_ac5820f2331abe2e), l_documentString), this, jgetf_CONSTRUCTOR(EditThemeValidationView__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_setData_1__hS(jm_getTransformInfoInterface_0(this), l_documentString)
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
            jm_put_4__hSOSU(EditThemeValidationView__uget_logUtil(this), jr_str(jls_fa7c2c1185ef4b84), this, jgetf_IS_VALID(EditThemeValidationView__uget_commonStrings(this)), l_e)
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
Function EditThemeValidationView__m_validationInfo_0%(this%)
    Local l_stringBuffer%, jt_0%, l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hU(l_stringBuffer, jm_validationInfo_0(EditThemeValidationView__uget_validationInterface(this)))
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
            jm_put_4__hSOSU(EditThemeValidationView__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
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
Function EditThemeValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function EditThemeValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function EditThemeValidationView__m_getTransformInfoInterface_0%(this%)
    Return ThemeCustomizerView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_159b8b9cf207cd12 "Error Getting Validation Info"
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_ac5820f2331abe2e "Setting Data: "
; jstr jls_fa7c2c1185ef4b84 "Failed to validate"

