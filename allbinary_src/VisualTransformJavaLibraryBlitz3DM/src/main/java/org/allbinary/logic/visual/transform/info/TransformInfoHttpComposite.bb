; jpackage org.allbinary.logic.visual.transform.info
; jclass TransformInfoHttpComposite extends Object
; jfield TransformInfoHttpComposite logUtil commonStrings transformInfoInterface
Global TransformInfoHttpComposite__sinit% = 0
Function TransformInfoHttpComposite__clinit%()
    If (TransformInfoHttpComposite__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoHttpComposite__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TransformInfoHttpComposite__initFields%(this%)
    TransformInfoHttpComposite__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoHttpComposite__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoHttpComposite__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoHttpComposite__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(TransformInfoHttpComposite__uget_logUtil(this), jr_concat(jr_str(jls_a3719120b49eb653), jm_getName_0(l_transformInfoInterface)), this, jgetf_CONSTRUCTOR(TransformInfoHttpComposite__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    TransformInfoHttpComposite__uset_transformInfoInterface(this, l_transformInfoInterface)
    Return 0
    Return 0
End Function
Function TransformInfoHttpComposite__new_1%(p_transformInfoInterface%)
    Local this%
    TransformInfoHttpComposite__clinit()
    this = jnew(jcid_TransformInfoHttpComposite, jsize_TransformInfoHttpComposite)
    TransformInfoHttpComposite__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoHttpComposite__m_getTransformInfoInterface_0%(this%)
    Return TransformInfoHttpComposite__uget_transformInfoInterface(this)
    Return 0
    Return 0
End Function
Function TransformInfoHttpComposite__m_getWeblisketSession_0%(this%)
    Return WeblisketSession__new_2(jm_getPropertiesHashMap_0(this), jm_getPageContext_0(this))
    Return 0
    Return 0
End Function
Function TransformInfoHttpComposite__m_getPageContext_0%(this%)
    Return jm_getPageContext_0(TransformInfoHttpComposite__uget_transformInfoInterface(this))
    Return 0
    Return 0
End Function
Function TransformInfoHttpComposite__m_getPropertiesHashMap_0%(this%)
    Return jm_getPropertiesHashMap_0(TransformInfoHttpComposite__uget_transformInfoInterface(this))
    Return 0
    Return 0
End Function
; jstr jls_a3719120b49eb653 "View Name: "

