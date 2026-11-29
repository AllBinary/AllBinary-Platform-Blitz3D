; jpackage org.allbinary.logic.visual.transform
; jclass ContextTransformer extends BasicTransformer
Global ContextTransformer__sinit% = 0
Function ContextTransformer__clinit%()
    If (ContextTransformer__sinit <> 0) Then
        Return 0
    EndIf
    ContextTransformer__sinit = 1
    BasicTransformer__clinit()
    Return 0
    Return 0
End Function
Function ContextTransformer__initFields%(this%)
    Return 0
    Return 0
End Function
Function ContextTransformer__init_2%(this%, p_abeClientInformation%, p_transformInfoInterface%)
    Local l_abeClientInformation%, l_transformInfoInterface%
    l_abeClientInformation = p_abeClientInformation
    l_transformInfoInterface = p_transformInfoInterface
    BasicTransformer__init_2(this, l_abeClientInformation, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ContextTransformer__initFields(this)
    jm_setURIResolver_1__hO(this, ContextUriResolver__new_1(jm_getURIResolver_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ContextTransformer__new_2%(p_abeClientInformation%, p_transformInfoInterface%)
    Local this%
    ContextTransformer__clinit()
    this = jnew(jcid_ContextTransformer, jsize_ContextTransformer)
    ContextTransformer__init_2(this, p_abeClientInformation, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

