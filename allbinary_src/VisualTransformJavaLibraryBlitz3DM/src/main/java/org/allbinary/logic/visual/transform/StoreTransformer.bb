; jpackage org.allbinary.logic.visual.transform
; jclass StoreTransformer extends BasicTransformer
Global StoreTransformer__sinit% = 0
Function StoreTransformer__clinit%()
    If (StoreTransformer__sinit <> 0) Then
        Return 0
    EndIf
    StoreTransformer__sinit = 1
    BasicTransformer__clinit()
    Return 0
    Return 0
End Function
Function StoreTransformer__initFields%(this%)
    Return 0
    Return 0
End Function
Function StoreTransformer__init_2%(this%, p_abeClientInformation%, p_transformInfoInterface%)
    Local l_abeClientInformation%, l_transformInfoInterface%
    l_abeClientInformation = p_abeClientInformation
    l_transformInfoInterface = p_transformInfoInterface
    BasicTransformer__init_2(this, l_abeClientInformation, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreTransformer__initFields(this)
    jm_setURIResolver_1__hO(this, StoreUriResolver__new_2(jm_getTransformInfoInterface_0(this), jm_getURIResolver_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreTransformer__new_2%(p_abeClientInformation%, p_transformInfoInterface%)
    Local this%
    StoreTransformer__clinit()
    this = jnew(jcid_StoreTransformer, jsize_StoreTransformer)
    StoreTransformer__init_2(this, p_abeClientInformation, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

