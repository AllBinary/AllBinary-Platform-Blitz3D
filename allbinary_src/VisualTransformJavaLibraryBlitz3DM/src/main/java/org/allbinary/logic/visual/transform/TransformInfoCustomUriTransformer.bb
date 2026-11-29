; jpackage org.allbinary.logic.visual.transform
; jclass TransformInfoCustomUriTransformer extends BasicTransformer
Global TransformInfoCustomUriTransformer__sinit% = 0
Function TransformInfoCustomUriTransformer__clinit%()
    If (TransformInfoCustomUriTransformer__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoCustomUriTransformer__sinit = 1
    BasicTransformer__clinit()
    Return 0
    Return 0
End Function
Function TransformInfoCustomUriTransformer__initFields%(this%)
    Return 0
    Return 0
End Function
Function TransformInfoCustomUriTransformer__init_2%(this%, p_abeClientInformation%, p_transformInfoInterface%)
    Local l_abeClientInformation%, l_transformInfoInterface%, l_transformInfoObjectConfigInterface%
    l_abeClientInformation = p_abeClientInformation
    l_transformInfoInterface = p_transformInfoInterface
    BasicTransformer__init_2(this, l_abeClientInformation, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoCustomUriTransformer__initFields(this)
    l_transformInfoObjectConfigInterface = jm_getInstance_2__hOO(TransformInfoObjectConfigAndManipulatorFactory__s_getInstance_0(), l_abeClientInformation, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setURIResolver_1__hO(this, CustomUriResolver__new_2(jm_getImportUriPath_0(l_transformInfoObjectConfigInterface), jm_getURIResolver_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoCustomUriTransformer__new_2%(p_abeClientInformation%, p_transformInfoInterface%)
    Local this%
    TransformInfoCustomUriTransformer__clinit()
    this = jnew(jcid_TransformInfoCustomUriTransformer, jsize_TransformInfoCustomUriTransformer)
    TransformInfoCustomUriTransformer__init_2(this, p_abeClientInformation, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

