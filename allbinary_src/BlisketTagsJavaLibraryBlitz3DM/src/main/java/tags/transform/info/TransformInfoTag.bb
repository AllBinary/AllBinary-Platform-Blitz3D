; jpackage tags.transform.info
; jclass TransformInfoTag extends ModifyTag
; jfield TransformInfoTag logUtil name storeName objectFile anyType objectConfigFile objectConfig templateFile template dataFile data type
Global TransformInfoTag__sinit% = 0
Function TransformInfoTag__clinit%()
    If (TransformInfoTag__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoTag__sinit = 1
    ModifyTag__clinit()
    Return 0
    Return 0
End Function
Function TransformInfoTag__initFields%(this%)
    TransformInfoTag__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoTag__init_0%(this%)
    ModifyTag__init_1(this, TransformInfoRequestHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoTag__initFields(this)
    Return 0
    Return 0
End Function
Function TransformInfoTag__new_0%()
    Local this%
    TransformInfoTag__clinit()
    this = jnew(jcid_TransformInfoTag, jsize_TransformInfoTag)
    TransformInfoTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoTag__init_1%(this%, p_tagHelperFactoryInterface%)
    Local l_tagHelperFactoryInterface%
    l_tagHelperFactoryInterface = p_tagHelperFactoryInterface
    ModifyTag__init_1(this, l_tagHelperFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoTag__initFields(this)
    Return 0
    Return 0
End Function
Function TransformInfoTag__new_1%(p_tagHelperFactoryInterface%)
    Local this%
    TransformInfoTag__clinit()
    this = jnew(jcid_TransformInfoTag, jsize_TransformInfoTag)
    TransformInfoTag__init_1(this, p_tagHelperFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoTag__m_setName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TransformInfoTag__uset_name(this, l_value)
    jm_put_2__hSS(jm_getPropertiesHashMap_0(this), jgetf_NAME(TransformInfoData__s_getInstance_0()), TransformInfoTag__uget_name(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoTag__m_setStoreName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TransformInfoTag__uset_storeName(this, l_value)
    jm_put_2__hSS(jm_getPropertiesHashMap_0(this), jgetf_NAME(StoreFrontData__s_getInstance_0()), TransformInfoTag__uget_storeName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoTag__m_setObjectFile_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TransformInfoTag__uset_objectFile(this, l_value)
    jm_put_2__hSS(jm_getPropertiesHashMap_0(this), jgetf_OBJECTFILENAME(TransformInfoData__s_getInstance_0()), TransformInfoTag__uget_objectFile(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoTag__m_setObject_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TransformInfoTag__uset_anyType(this, l_value)
    jm_put_2__hSS(jm_getPropertiesHashMap_0(this), jgetf_OBJECT(TransformInfoData__s_getInstance_0()), TransformInfoTag__uget_anyType(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoTag__m_setTemplateFile_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TransformInfoTag__uset_templateFile(this, l_value)
    jm_put_2__hSS(jm_getPropertiesHashMap_0(this), jgetf_TEMPLATEFILENAME(TransformInfoData__s_getInstance_0()), TransformInfoTag__uget_templateFile(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoTag__m_setTemplate_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TransformInfoTag__uset_template(this, l_value)
    jm_put_2__hSS(jm_getPropertiesHashMap_0(this), jgetf_TEMPLATE(TransformInfoData__s_getInstance_0()), TransformInfoTag__uget_template(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoTag__m_setDataFile_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TransformInfoTag__uset_dataFile(this, l_value)
    jm_put_2__hSS(jm_getPropertiesHashMap_0(this), jgetf_DATAFILENAME(TransformInfoData__s_getInstance_0()), TransformInfoTag__uget_dataFile(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoTag__m_setData_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TransformInfoTag__uset_data(this, l_value)
    jm_put_2__hSS(jm_getPropertiesHashMap_0(this), jgetf_DATA(TransformInfoData__s_getInstance_0()), TransformInfoTag__uget_data(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoTag__m_setObjectConfigFile_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TransformInfoTag__uset_objectConfigFile(this, l_value)
    jm_put_2__hSS(jm_getPropertiesHashMap_0(this), jgetf_OBJECTCONFIGFILENAME(TransformInfoData__s_getInstance_0()), TransformInfoTag__uget_objectConfigFile(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoTag__m_setObjectConfig_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TransformInfoTag__uset_objectConfig(this, l_value)
    jm_put_2__hSS(jm_getPropertiesHashMap_0(this), jgetf_OBJECTCONFIG(TransformInfoData__s_getInstance_0()), TransformInfoTag__uget_objectConfig(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoTag__m_setType_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TransformInfoTag__uset_type(this, l_value)
    jm_put_2__hSS(jm_getPropertiesHashMap_0(this), jgetf_NAME(OutputTypeData__s_getInstance_0()), TransformInfoTag__uget_type(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(TransformInfoTag__uget_logUtil(this), jr_concat(jr_str(jls_5b47c4f60ded7a27), TransformInfoTag__uget_type(this)), this, jr_str(jls_f51810adfc3473ac))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoTag__m_getName_0%(this%)
    Return TransformInfoTag__uget_name(this)
    Return 0
    Return 0
End Function
Function TransformInfoTag__m_getObjectFile_0%(this%)
    Return TransformInfoTag__uget_objectFile(this)
    Return 0
    Return 0
End Function
Function TransformInfoTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%
    Repeat
        Return ModifyTag__m_doStartTag_0(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagRedirect_2__hUU(TransformInfoTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return TransformInfoTag__uget_SKIP_BODY(this)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_5b47c4f60ded7a27 "TransformInfoTag type set: "
; jstr jls_f51810adfc3473ac "setType"

