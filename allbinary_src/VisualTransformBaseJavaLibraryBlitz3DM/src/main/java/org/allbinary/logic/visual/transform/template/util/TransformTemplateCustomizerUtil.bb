; jpackage org.allbinary.logic.visual.transform.template.util
; jclass TransformTemplateCustomizerUtil extends Object
; jfield TransformTemplateCustomizerUtil logUtil CUSTOMIZER_NAME BODY_VIEWNAMEKEY TITLE_VIEWNAMEKEY GLOBALS_NEW GLOBALS_INSERT GLOBALS_DELETE GLOBALS_EDIT GLOBALS_UPDATE
Global TransformTemplateCustomizerUtil__sinit% = 0
Global TransformTemplateCustomizerUtil__sv_instance% = 0
Function TransformTemplateCustomizerUtil__sget_instance%()
    TransformTemplateCustomizerUtil__clinit()
    Return TransformTemplateCustomizerUtil__sv_instance
    Return 0
End Function
Function TransformTemplateCustomizerUtil__sset_instance%(v%)
    TransformTemplateCustomizerUtil__clinit()
    TransformTemplateCustomizerUtil__sv_instance = v
    Return v
    Return 0
End Function
Function TransformTemplateCustomizerUtil__clinit%()
    If (TransformTemplateCustomizerUtil__sinit <> 0) Then
        Return 0
    EndIf
    TransformTemplateCustomizerUtil__sinit = 1
    Object__clinit()
    TransformTemplateCustomizerUtil__sv_instance = TransformTemplateCustomizerUtil__new_0()
    Return 0
    Return 0
End Function
Function TransformTemplateCustomizerUtil__initFields%(this%)
    TransformTemplateCustomizerUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformTemplateCustomizerUtil__s_getInstance_0%()
    TransformTemplateCustomizerUtil__clinit()
    Return TransformTemplateCustomizerUtil__sget_instance()
    Return 0
    Return 0
End Function
Function TransformTemplateCustomizerUtil__init_0%(this%)
    Local l_commonStrings%, l_SPACE%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformTemplateCustomizerUtil__initFields(this)
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_SPACE = jgetf_SPACE(CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformTemplateCustomizerUtil__uset_CUSTOMIZER_NAME(this, jr_concat(l_SPACE, CustomizerTransformInfoData__sget_NAME()))
    TransformTemplateCustomizerUtil__uset_BODY_VIEWNAMEKEY(this, jr_concat(l_SPACE, jgetf_VIEWNAMEKEY(BodyData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformTemplateCustomizerUtil__uset_TITLE_VIEWNAMEKEY(this, jr_concat(l_SPACE, jgetf_VIEWNAMEKEY(TitleData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformTemplateCustomizerUtil__uset_GLOBALS_NEW(this, jr_concat(GLOBALS2__sget_NEW(), l_SPACE))
    TransformTemplateCustomizerUtil__uset_GLOBALS_INSERT(this, jr_concat(jgetf_INSERT(l_commonStrings), l_SPACE))
    TransformTemplateCustomizerUtil__uset_GLOBALS_DELETE(this, jr_concat(jgetf_DELETE(l_commonStrings), l_SPACE))
    TransformTemplateCustomizerUtil__uset_GLOBALS_EDIT(this, jr_concat(GLOBALS2__sget_EDIT(), l_SPACE))
    TransformTemplateCustomizerUtil__uset_GLOBALS_UPDATE(this, jr_concat(jgetf_UPDATE(l_commonStrings), l_SPACE))
    Return 0
    Return 0
End Function
Function TransformTemplateCustomizerUtil__new_0%()
    Local this%
    TransformTemplateCustomizerUtil__clinit()
    this = jnew(jcid_TransformTemplateCustomizerUtil, jsize_TransformTemplateCustomizerUtil)
    TransformTemplateCustomizerUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformTemplateCustomizerUtil__m_getPageNameHack_2__pSS%(this%, p_viewName%, p_storeName%)
    Local l_viewName%, l_storeName%, l_SPACE%, l_ONE_EMPTY_STRING_ARRAY%, l_hashMap%, jt_0%
    Local jt_1%, jt_2%, jt_3%, jt_4%, jt_5%, jt_6%, jt_7%, jt_8%, jt_9%, jt_10%, jt_11%, jt_12%
    Local jt_13%, jt_14%, jt_15%, jt_16%, jt_17%, jt_18%, jt_19%, l_replace%, l_rootViewName%
    l_viewName = p_viewName
    l_storeName = p_storeName
    l_SPACE = jgetf_SPACE(CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_ONE_EMPTY_STRING_ARRAY = jgetf_ONE_EMPTY_STRING_ARRAY(StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = l_hashMap
    jt_0 = jr_newArray(1)
    jr_aput(jt_0, 0, jr_concat(l_viewName, l_SPACE))
    jm_put_2__hAA(jt_1, jt_0, l_ONE_EMPTY_STRING_ARRAY)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_3 = l_hashMap
    jt_2 = jr_newArray(1)
    jr_aput(jt_2, 0, jr_concat(l_storeName, l_SPACE))
    jm_put_2__hAA(jt_3, jt_2, l_ONE_EMPTY_STRING_ARRAY)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_5 = l_hashMap
    jt_4 = jr_newArray(1)
    jr_aput(jt_4, 0, TransformTemplateCustomizerUtil__uget_CUSTOMIZER_NAME(this))
    jm_put_2__hAA(jt_5, jt_4, l_ONE_EMPTY_STRING_ARRAY)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_7 = l_hashMap
    jt_6 = jr_newArray(1)
    jr_aput(jt_6, 0, TransformTemplateCustomizerUtil__uget_BODY_VIEWNAMEKEY(this))
    jm_put_2__hAA(jt_7, jt_6, l_ONE_EMPTY_STRING_ARRAY)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_9 = l_hashMap
    jt_8 = jr_newArray(1)
    jr_aput(jt_8, 0, TransformTemplateCustomizerUtil__uget_TITLE_VIEWNAMEKEY(this))
    jm_put_2__hAA(jt_9, jt_8, l_ONE_EMPTY_STRING_ARRAY)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_11 = l_hashMap
    jt_10 = jr_newArray(1)
    jr_aput(jt_10, 0, TransformTemplateCustomizerUtil__uget_GLOBALS_NEW(this))
    jm_put_2__hAA(jt_11, jt_10, l_ONE_EMPTY_STRING_ARRAY)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_13 = l_hashMap
    jt_12 = jr_newArray(1)
    jr_aput(jt_12, 0, TransformTemplateCustomizerUtil__uget_GLOBALS_INSERT(this))
    jm_put_2__hAA(jt_13, jt_12, l_ONE_EMPTY_STRING_ARRAY)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_15 = l_hashMap
    jt_14 = jr_newArray(1)
    jr_aput(jt_14, 0, TransformTemplateCustomizerUtil__uget_GLOBALS_DELETE(this))
    jm_put_2__hAA(jt_15, jt_14, l_ONE_EMPTY_STRING_ARRAY)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_17 = l_hashMap
    jt_16 = jr_newArray(1)
    jr_aput(jt_16, 0, TransformTemplateCustomizerUtil__uget_GLOBALS_EDIT(this))
    jm_put_2__hAA(jt_17, jt_16, l_ONE_EMPTY_STRING_ARRAY)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_19 = l_hashMap
    jt_18 = jr_newArray(1)
    jr_aput(jt_18, 0, TransformTemplateCustomizerUtil__uget_GLOBALS_UPDATE(this))
    jm_put_2__hAA(jt_19, jt_18, l_ONE_EMPTY_STRING_ARRAY)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_replace = 0
    l_rootViewName = jm_all_1__hS(l_replace, l_viewName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(TransformTemplateCustomizerUtil__uget_logUtil(this), jr_concat(jr_str(jls_3e3113bfa9bc8db5), l_rootViewName), this, jr_str(jls_1efb253404441e6a))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_rootViewName
    Return 0
    Return 0
End Function
; jstr jls_1efb253404441e6a "getPageNameHack"
; jstr jls_3e3113bfa9bc8db5 "RootViewName for ObjectConfig: "

