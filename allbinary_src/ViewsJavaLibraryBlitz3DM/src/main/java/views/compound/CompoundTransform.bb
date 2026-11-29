; jpackage views.compound
; jclass CompoundTransform extends AbTransformer
; jfield CompoundTransform logUtil abeClientInformation
Global CompoundTransform__sinit% = 0
Function CompoundTransform__clinit%()
    If (CompoundTransform__sinit <> 0) Then
        Return 0
    EndIf
    CompoundTransform__sinit = 1
    AbTransformer__clinit()
    Return 0
    Return 0
End Function
Function CompoundTransform__initFields%(this%)
    CompoundTransform__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CompoundTransform__uset_abeClientInformation(this, ServiceClientInformationInterfaceFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompoundTransform__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%, l_objectConfig%, l_templateInputStream%
    l_transformInfoInterface = p_transformInfoInterface
    AbTransformer__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CompoundTransform__initFields(this)
    jm_setURIResolver_1__hO(this, StoreUriResolver__new_2(jm_getTransformInfoInterface_0(this), jm_getURIResolver_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_objectConfig = CompoundContextTransformInfoObjectConfig__new_3(CompoundTransform__uget_abeClientInformation(this), jm_getTransformInfoInterface_0(this), jm_toXmlDoc_0(jm_getObjectConfigInterface_0(jm_getTransformInfoInterface_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(CompoundTransform__uget_logUtil(this), jr_concat(jr_str(jls_e581de376eec4c2f), jm_toString_0(l_objectConfig)), this, jgetf_CONSTRUCTOR(CompoundTransform__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_templateInputStream = jm_createInputStream_0(l_objectConfig)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setInputStream_1__hO(this, l_templateInputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompoundTransform__new_1%(p_transformInfoInterface%)
    Local this%
    CompoundTransform__clinit()
    this = jnew(jcid_CompoundTransform, jsize_CompoundTransform)
    CompoundTransform__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_e581de376eec4c2f "~000AObjectConfig: ~000A"

